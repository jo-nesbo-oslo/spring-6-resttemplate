package guru.springframework.spring6resttemplate.client.strategy;

import org.springframework.web.util.UriComponentsBuilder;


public class PageNumberParamStrategy implements QueryParamStrategy {
    private final Integer pageNumber;

    public PageNumberParamStrategy(Integer pageNumber) {
        this.pageNumber = pageNumber;
    }

    @Override
    public void apply(UriComponentsBuilder uriComponentsBuilder) {
        if (pageNumber != null) {
            uriComponentsBuilder.queryParam("pageNumber", pageNumber);
        }
    }
}
