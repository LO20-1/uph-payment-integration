package valid.uph.webapp.model.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;


/**
 * A custom response wrapper for paginated data in Spring applications.
 * It extends {@link PageImpl} to provide additional serialization logic for pagination details
 * while ignoring internal pagination properties during JSON serialization.
 *
 * @param <T> the type of the content in the page response
 */
@JsonIgnoreProperties({
    "pageable",
    "number",
    "numberOfElements",
    "first",
    "last",
    "empty"
})
public class BasePageResponse<T> extends PageImpl<T> {

    /**
     * Constructor to initialize the BasePageResponse with the provided content,
     * total elements, total pages, page number, size, and sort order.
     *
     * @param content the list of content (data) to be included in the page
     * @param totalElements the total number of elements across all pages
     * @param totalPages the total number of pages
     * @param page the current page number
     * @param size the size of each page
     * @param sort the list of sorting information in the format "property,direction"
     */
    @JsonCreator
    public BasePageResponse(@JsonProperty("content") final List<T> content,
            @JsonProperty("totalElements") final long totalElements,
            @JsonProperty("totalPages") final int totalPages,
            @JsonProperty("page") final int page,
            @JsonProperty("size") final int size,
            @JsonProperty("sort") final List<String> sort) {
        super(content, PageRequest.of(page, size, Sort.by(
                sort.stream()
                        .map(el -> el.split(","))
                        .map(ar -> new Sort.Order(Sort.Direction.fromString(ar[1]), ar[0]))
                        .toList())),
                totalElements);
    }

    public BasePageResponse(final List<T> content,
                            final Pageable pageable, final long totalElements) {
        super(content, pageable, totalElements);
    }

    public int getPage() {
        return getNumber();
    }

    /**
     * Returns the list of sort information in a string format (e.g., "property,direction").
     * This method transforms the {@link Sort} object
     * into a list of strings suitable for JSON serialization.
     *
     * @return a list of strings representing the sort information
     */
    @JsonProperty("sort")
    public List<String> getSortList() {
        return getSort().stream()
                .map(order -> order.getProperty() + "," + order.getDirection().name())
                .toList();
    }

    public static <T> BasePageResponse<T> build(Page<T> page) {
        List<T> list = page.stream().toList();
        return new BasePageResponse<>(list, page.getPageable(), page.getTotalElements());
    }

}