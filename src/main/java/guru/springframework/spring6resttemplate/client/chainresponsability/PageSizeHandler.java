package guru.springframework.spring6resttemplate.client.chainresponsability;

import org.springframework.web.util.UriComponentsBuilder;

public class PageSizeHandler extends QueryParamHandler {

    private final Integer pageSize;

    public PageSizeHandler(Integer pageSize) {
        this.pageSize = pageSize;
    }

    @Override
    protected void apply(UriComponentsBuilder builder) {
        if (pageSize != null) {
            builder.queryParam("pageSize", pageSize);
        }
    }
}

