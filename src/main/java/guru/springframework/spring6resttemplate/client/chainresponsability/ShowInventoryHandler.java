package guru.springframework.spring6resttemplate.client.chainresponsability;

import org.springframework.web.util.UriComponentsBuilder;

public class ShowInventoryHandler extends QueryParamHandler {

    private final Boolean showInventory;

    public ShowInventoryHandler(Boolean showInventory) {
        this.showInventory = showInventory;
    }

    @Override
    protected void apply(UriComponentsBuilder builder) {
        if (showInventory != null) {
            builder.queryParam("showInventory", showInventory);
        }
    }
}

