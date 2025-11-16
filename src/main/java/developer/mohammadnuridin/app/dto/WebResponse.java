package developer.mohammadnuridin.app.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class WebResponse<T> {

    private T data;

    private List<String> errors;

//    private PagingResponse paging;
}
