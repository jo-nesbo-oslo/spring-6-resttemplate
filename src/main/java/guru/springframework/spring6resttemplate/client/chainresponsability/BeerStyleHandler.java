package guru.springframework.spring6resttemplate.client.chainresponsability;

import guru.springframework.spring6resttemplate.model.BeerStyle;
import org.springframework.web.util.UriComponentsBuilder;

public class BeerStyleHandler extends QueryParamHandler {

    private final BeerStyle beerStyle;

    public BeerStyleHandler(BeerStyle beerStyle) {
        this.beerStyle = beerStyle;
    }

    @Override
    protected void apply(UriComponentsBuilder builder) {
        if (beerStyle != null) {
            builder.queryParam("beerStyle", beerStyle);
        }
    }
}

