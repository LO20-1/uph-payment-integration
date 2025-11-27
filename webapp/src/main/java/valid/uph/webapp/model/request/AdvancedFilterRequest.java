package valid.uph.webapp.model.request;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AdvancedFilterRequest {
    private List<FilterCriteria> filters;
    private List<String> sort;
}
