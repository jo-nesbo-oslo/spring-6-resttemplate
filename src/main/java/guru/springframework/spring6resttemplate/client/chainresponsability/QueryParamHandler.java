package guru.springframework.spring6resttemplate.client.chainresponsability;

import org.springframework.web.util.UriComponentsBuilder;

public abstract class QueryParamHandler {

    protected QueryParamHandler next;

    public QueryParamHandler linkWith(QueryParamHandler next) {
        this.next = next;
        return next;
    }

    public void handle(UriComponentsBuilder builder) {
        apply(builder);
        if (next != null) {
            next.handle(builder);
        }
    }

    protected abstract void apply(UriComponentsBuilder builder);
}

