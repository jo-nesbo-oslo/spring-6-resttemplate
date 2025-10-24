package guru.springframework.spring6resttemplate.client.chainresponsability;

import guru.springframework.spring6resttemplate.model.BeerStyle;

public class QueryParamChainFactory {
    private QueryParamChainFactory() {
        // Utility class — prevent instantiation
    }

    public static QueryParamHandler createChain(String beerName, BeerStyle beerStyle,
                                                Boolean showInventory, Integer pageNumber, Integer pageSize) {

        // Build the chain in order
        QueryParamHandler head = new BeerNameHandler(beerName);
        QueryParamHandler current = head;

        current = current.linkWith(new BeerStyleHandler(beerStyle));
        current = current.linkWith(new ShowInventoryHandler(showInventory));
        current = current.linkWith(new PageNumberHandler(pageNumber));
        current = current.linkWith(new PageSizeHandler(pageSize));

        return head;
    }
}
