package valid.uph.webapp.specification;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.criteria.*;
import valid.uph.webapp.model.request.FilterCriteria;

import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Component
public class SpecificationBuilder<T> {

    private static final DateTimeFormatter DATE_TIME_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public Specification<T> build(List<FilterCriteria> filters) {
        return (Root<T> root, CriteriaQuery<?> query, CriteriaBuilder cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            for (FilterCriteria filter : filters) {
                Path<?> fieldPath = resolvePath(root, filter.getField());
                Class<?> fieldType = fieldPath.getJavaType();
                Object value = filter.getValue();

                // Auto-convert String values to correct Java type
                if (value instanceof String) {
                    String valStr = (String) value;
                    if (fieldType.equals(LocalDateTime.class)) {
                        value = LocalDateTime.parse(valStr, DATE_TIME_FORMATTER);
                    } else if (fieldType.equals(LocalDate.class)) {
                        value = LocalDate.parse(valStr, DATE_FORMATTER);
                    } else if (fieldType.equals(Integer.class)) {
                        value = Integer.valueOf(valStr);
                    } else if (fieldType.equals(Long.class)) {
                        value = Long.valueOf(valStr);
                    } else if (fieldType.equals(Double.class)) {
                        value = Double.valueOf(valStr);
                    } else if (fieldType.equals(BigDecimal.class)) {
                        value = new BigDecimal(valStr);
                    } else if (fieldType.equals(Boolean.class)) {
                        value = Boolean.valueOf(valStr);
                    }
                }

                switch (filter.getOperator().toLowerCase()) {
                    case "eq":
                        predicates.add(cb.equal(fieldPath, value));
                        break;
                    case "ne":
                        predicates.add(cb.notEqual(fieldPath, value));
                        break;
                    case "contains":
                        if (fieldType.equals(String.class)) {
                            predicates.add(cb.like(cb.lower(fieldPath.as(String.class)), "%" + value.toString().toLowerCase() + "%"));
                        }
                        break;
                    case "lte":
                        predicates.add(cb.lessThanOrEqualTo(fieldPath.as(Comparable.class), (Comparable) value));
                        break;
                    case "gte":
                        predicates.add(cb.greaterThanOrEqualTo(fieldPath.as(Comparable.class), (Comparable) value));
                        break;
                    default:
                        throw new IllegalArgumentException("Unsupported operator: " + filter.getOperator());
                }
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }

    /**
     * Resolves a field path, supporting dot notation and @EmbeddedId navigation.
     */
    private Path<?> resolvePath(Root<?> root, String field) {
        // Dot notation direct navigation
        if (field.contains(".")) {
            String[] parts = field.split("\\.");
            Path<?> path = root.get(parts[0]);
            for (int i = 1; i < parts.length; i++) {
                path = path.get(parts[i]);
            }
            return path;
        }

        // Try direct field
        try {
            return root.get(field);
        } catch (IllegalArgumentException ex) {
            // Try EmbeddedId mapping
            Optional<Field> embeddedIdField = Arrays.stream(root.getJavaType().getDeclaredFields())
                    .filter(f -> f.isAnnotationPresent(EmbeddedId.class))
                    .findFirst();

            if (embeddedIdField.isPresent()) {
                return root.get(embeddedIdField.get().getName()).get(field);
            }

            throw ex; // rethrow if no match
        }
    }
}
