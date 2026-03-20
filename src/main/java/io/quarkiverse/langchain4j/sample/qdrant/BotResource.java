package io.quarkiverse.langchain4j.sample.qdrant;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import org.jboss.resteasy.reactive.RestQuery;

@Path("/bot")
public class BotResource {

    @Inject
    Bot bot;

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String chat(@RestQuery String message) {
        return bot.chat(message);
    }
}
