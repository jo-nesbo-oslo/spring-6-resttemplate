package guru.springframework.spring6resttemplate.client.strategy;

import org.springframework.web.util.UriComponentsBuilder;


public class ShowInventoryParamStrategy implements QueryParamStrategy {
    private final Boolean showinventory;

    public ShowInventoryParamStrategy(Boolean showinventory) {
        this.showinventory = showinventory;
    }

    @Override
    public void apply(UriComponentsBuilder uriComponentsBuilder) {
        if (showinventory != null) {
            uriComponentsBuilder.queryParam("showinventory", showinventory);
        }
    }
}
