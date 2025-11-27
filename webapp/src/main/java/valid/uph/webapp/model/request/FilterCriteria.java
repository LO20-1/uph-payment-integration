package valid.uph.webapp.model.request;

import lombok.Data;

@Data
public class FilterCriteria {
    private String field;
    private String operator;
    private Object value;
}

