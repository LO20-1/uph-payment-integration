package valid.uph.payment.entity;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Composite Primary Key class for InquiryDetailOcs.
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
public class InquiryDetailOcsId implements Serializable {
    private String inquiryId;
    private String studentId;
    private String kdPiut;
    private LocalDateTime dueDate;

    public InquiryDetailOcsId(String inquiryId, String studentId, String kdPiut,
                              LocalDateTime dueDate) {
        this.inquiryId = inquiryId;
        this.studentId = studentId;
        this.kdPiut = kdPiut;
        this.dueDate = dueDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        InquiryDetailOcsId that = (InquiryDetailOcsId) o;
        return Objects.equals(inquiryId, that.inquiryId) &&
            Objects.equals(studentId, that.studentId) &&
            Objects.equals(kdPiut, that.kdPiut) &&
            Objects.equals(dueDate, that.dueDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(inquiryId, studentId, kdPiut, dueDate);
    }
}
