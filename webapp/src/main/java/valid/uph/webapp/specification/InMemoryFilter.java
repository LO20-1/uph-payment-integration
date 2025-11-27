package valid.uph.webapp.specification;

import valid.uph.webapp.model.request.FilterCriteria;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class InMemoryFilter<T> {

    private final List<FilterCriteria> filters;

    public InMemoryFilter(List<FilterCriteria> filters) {
        this.filters = filters;
    }

    public Predicate<T> buildPredicate() {
        List<Predicate<T>> predicates = new ArrayList<>();
        
        for (FilterCriteria filter : filters) {
            predicates.add(item -> {
                try {
                    // Dynamically get the getter method (e.g., "field" -> "getField")
                    String getterName = "get" + filter.getField().substring(0, 1).toUpperCase() + filter.getField().substring(1);
                    Method getter = item.getClass().getMethod(getterName);
                    Object fieldValue = getter.invoke(item);
                    
                    // Convert criteria value to match field type
                    Object criteriaValue = convertValue(getter.getReturnType(), filter.getValue());

                    // Apply operator
                    switch (filter.getOperator().toLowerCase()) {
                        case "eq":
                            if (fieldValue == null || criteriaValue == null) return false;
                            if (fieldValue instanceof BigDecimal && criteriaValue instanceof BigDecimal) {
                                return ((BigDecimal) fieldValue).compareTo((BigDecimal) criteriaValue) == 0;
                            }
                            return fieldValue.equals(criteriaValue);
                        case "ne":
                            if (fieldValue == null || criteriaValue == null) return true;
                            if (fieldValue instanceof BigDecimal && criteriaValue instanceof BigDecimal) {
                                return ((BigDecimal) fieldValue).compareTo((BigDecimal) criteriaValue) != 0;
                            }
                            return !fieldValue.equals(criteriaValue);
                        case "contains":
                            if (fieldValue instanceof String && criteriaValue instanceof String) {
                                return ((String) fieldValue).toLowerCase().contains(((String) criteriaValue).toLowerCase());
                            }
                            return false;
                        case "lte":
                            if (fieldValue == null || criteriaValue == null) return false;
                            if (fieldValue instanceof Comparable && criteriaValue instanceof Comparable) {
                                return ((Comparable) fieldValue).compareTo(criteriaValue) <= 0;
                            }
                            return false;
                        case "gte":
                            if (fieldValue == null || criteriaValue == null) return false;
                            if (fieldValue instanceof Comparable && criteriaValue instanceof Comparable) {
                                return ((Comparable) fieldValue).compareTo(criteriaValue) >= 0;
                            }
                            return false;
                        default:
                            throw new IllegalArgumentException("Unsupported operator: " + filter.getOperator());
                    }
                } catch (Exception e) {
                    throw new RuntimeException("Error applying filter on field: " + filter.getField(), e);
                }
            });
        }

        // Combine all predicates with AND
        return item -> predicates.stream().allMatch(p -> p.test(item));
    }

   private Object convertValue(Class<?> fieldType, Object rawValue) {
        if (rawValue == null) return null;

        // If already correct type, just return it
        if (fieldType.isAssignableFrom(rawValue.getClass())) {
            return rawValue;
        }

        // Always convert from String for parsing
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

}