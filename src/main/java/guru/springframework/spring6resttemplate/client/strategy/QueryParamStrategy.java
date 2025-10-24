package guru.springframework.spring6resttemplate.client.strategy;

import org.springframework.web.util.UriComponentsBuilder;

public interface QueryParamStrategy {

    void apply(UriComponentsBuilder uriComponentsBuilder);
}
