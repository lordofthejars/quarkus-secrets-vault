package org.acme;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.jboss.logging.Logger;

import java.util.List;

@Path("/cats")
public class CatImageResource {

    @RestClient
    TheCatService catService;

    @ConfigProperty(name = "cat-apikey")
    String apiKey; // "sk-test-9f8c7a6b5d4e3c2a1f00000000000000"

    @Inject
    Logger logger;

    @GET
    public List<String> hello() {

        logger.infof("Gets Cat images using %s key", apiKey);

        return catService
                .searchImages(apiKey)
                .stream()
                .map(CatImage::url)
                .toList();
    }
}
