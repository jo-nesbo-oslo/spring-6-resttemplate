package guru.springframework.spring6resttemplate.client.strategy;

import org.springframework.web.util.UriComponentsBuilder;


public class BeerNameParamStrategy implements QueryParamStrategy {
    private final String beerName;

    public BeerNameParamStrategy(String beerName) {
        this.beerName = beerName;
    }

    @Override
    public void apply(UriComponentsBuilder uriComponentsBuilder) {
        if (beerName != null) {
            uriComponentsBuilder.queryParam("beerName", beerName);
        }
    }
}
