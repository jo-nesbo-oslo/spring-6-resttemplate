package guru.springframework.spring6resttemplate.client.chainresponsability;

import org.springframework.web.util.UriComponentsBuilder;

public class BeerNameHandler extends QueryParamHandler {

    private final String beerName;

    public BeerNameHandler(String beerName) {
        this.beerName = beerName;
    }

    @Override
    protected void apply(UriComponentsBuilder builder) {
        if (beerName != null) {
            builder.queryParam("beerName", beerName);
        }
    }
}

