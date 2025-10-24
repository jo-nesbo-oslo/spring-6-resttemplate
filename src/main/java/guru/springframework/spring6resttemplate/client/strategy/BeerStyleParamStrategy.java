package guru.springframework.spring6resttemplate.client.strategy;

import guru.springframework.spring6resttemplate.model.BeerStyle;
import org.springframework.web.util.UriComponentsBuilder;


public class BeerStyleParamStrategy implements QueryParamStrategy {
    private final BeerStyle beerStyle;

    public BeerStyleParamStrategy(BeerStyle beerStyle) {
        this.beerStyle = beerStyle;
    }

    @Override
    public void apply(UriComponentsBuilder uriComponentsBuilder) {
        if (beerStyle != null) {
            uriComponentsBuilder.queryParam("beerStyle", beerStyle);
        }
    }
}
