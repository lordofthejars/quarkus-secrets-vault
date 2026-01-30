package org.acme;

import io.quarkus.rest.client.reactive.ClientQueryParam;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import org.jboss.resteasy.reactive.RestQuery;

import java.util.List;

@RegisterRestClient(baseUri = "https://api.thecatapi.com/")
public interface TheCatService {

    @GET
    @Path("v1/images/search")
    @ClientQueryParam(name = "limit", value = "10")
    List<CatImage> searchImages(@QueryParam("api_key") String apiKey);

}
