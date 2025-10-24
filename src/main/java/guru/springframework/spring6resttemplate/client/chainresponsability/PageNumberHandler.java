package guru.springframework.spring6resttemplate.client.chainresponsability;

import org.springframework.web.util.UriComponentsBuilder;

public class PageNumberHandler extends QueryParamHandler {

    private final Integer pageNumber;

    public PageNumberHandler(Integer pageNumber) {
        this.pageNumber = pageNumber;
    }

    @Override
    protected void apply(UriComponentsBuilder builder) {
        if (pageNumber != null) {
            builder.queryParam("pageNumber", pageNumber);
        }
    }
}

