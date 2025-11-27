package valid.uph.webapp.specification;

import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.criteria.*;
import lombok.extern.slf4j.Slf4j;
import valid.uph.webapp.model.request.FilterCriteria;

import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Slf4j
public class GenericSpecification<T> implements Specification<T> {

    private final List<FilterCriteria> filters;

    public GenericSpecification(List<FilterCriteria> filters) {
        this.filters = filters;
    }

    @Override
    public Predicate toPredicate(Root<T> root, CriteriaQuery<?> query, CriteriaBuilder cb) {
        List<Predicate> predicates = new ArrayList<>();

        for (FilterCriteria filter : filters) {
            Path<?> path = resolvePath(root, filter.getField());
            Class<?> fieldType = path.getJavaType();
            Object value = convertValue(fieldType, filter.getValue());

            switch (filter.getOperator().toLowerCase()) {
                case "eq":
                    if (fieldType == BigDecimal.class) {
                        predicates.add(cb.equal(
                            cb.function("SIGN", Integer.class,
                                cb.function("COMPARE", Integer.class, path, cb.literal(value))
                            ), 0
                        ));
                    } else {
                        predicates.add(cb.equal(path, value));
                    }
                    break;

                case "ne":
                    if (fieldType == BigDecimal.class) {
                        predicates.add(cb.notEqual(
                            cb.function("SIGN", Integer.class,
                                cb.function("COMPARE", Integer.class, path, cb.literal(value))
                            ), 0
                        ));
                    } else {
                        predicates.add(cb.notEqual(path, value));
                    }
                    break;

                case "contains":
                    if (fieldType.equals(String.class)) {
                        predicates.add(cb.like(cb.lower((Path<String>) path),
                                "%" + value.toString().toLowerCase() + "%"));
                    }
                    break;

                case "lte":
                    predicates.add(cb.lessThanOrEqualTo((Path<Comparable>) path, (Comparable) value));
                    break;

                case "gte":
                    predicates.add(cb.greaterThanOrEqualTo((Path<Comparable>) path, (Comparable) value));
                    break;

                default:
                    throw new IllegalArgumentException("Unsupported operator: " + filter.getOperator());
            }
        }

        return cb.and(predicates.toArray(new Predicate[0]));
    }

    private Object convertValue(Class<?> fieldType, Object rawValue) {
        if (rawValue == null) return null;

        if (fieldType.isAssignableFrom(rawValue.getClass())) {
            return rawValue;
        }

        String valStr = rawValue.toString().trim();
        if (valStr.isEmpty()) return null;

        if (fieldType.equals(String.class)) {
            return valStr;
        } else if (fieldType.equals(LocalDateTime.class)) {
            return LocalDateTime.parse(valStr, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        } else if (fieldType.equals(LocalDate.class)) {
            return LocalDate.parse(valStr, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        } else if (fieldType.equals(Boolean.class) || fieldType.equals(boolean.class)) {
            return Boolean.valueOf(valStr);
        } else if (fieldType.equals(Integer.class) || fieldType.equals(int.class)) {
            return Integer.valueOf(valStr);
        } else if (fieldType.equals(Long.class) || fieldType.equals(long.class)) {
            return Long.valueOf(valStr);
        } else if (fieldType.equals(Double.class) || fieldType.equals(double.class)) {
            return Double.valueOf(valStr);
        } else if (fieldType.equals(BigDecimal.class)) {
            return new BigDecimal(valStr);
        }

        throw new IllegalArgumentException("Unsupported field type: " + fieldType);
    }

    private Path<?> resolvePath(Root<?> root, String field) {
        // If dot notation exists, navigate directly
        if (field.contains(".")) {
            String[] parts = field.split("\\.");
            Path<?> path = root.get(parts[0]);
            for (int i = 1; i < parts.length; i++) {
                path = path.get(parts[i]);
            }
            return path;
        }

        // Try direct access first
        try {
            return root.get(field);
        } catch (IllegalArgumentException ex) {
            // If not found, check for @EmbeddedId
            Optional<Field> embeddedIdField = Arrays.stream(root.getJavaType().getDeclaredFields())
                    .filter(f -> f.isAnnotationPresent(EmbeddedId.class))
                    .findFirst();

            if (embeddedIdField.isPresent()) {
                return root.get(embeddedIdField.get().getName()).get(field);
            }

            throw ex;
        }
    }
}
