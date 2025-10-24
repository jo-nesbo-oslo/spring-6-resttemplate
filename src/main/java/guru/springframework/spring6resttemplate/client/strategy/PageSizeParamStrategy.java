package guru.springframework.spring6resttemplate.client.strategy;

import org.springframework.web.util.UriComponentsBuilder;


public class PageSizeParamStrategy implements QueryParamStrategy {
    private final Integer pageSize;

    public PageSizeParamStrategy(Integer pageSize) {
        this.pageSize = pageSize;
    }

    @Override
    public void apply(UriComponentsBuilder uriComponentsBuilder) {
        if (pageSize != null) {
            uriComponentsBuilder.queryParam("pageSize", pageSize);
        }
    }
}
