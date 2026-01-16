package software.ulpgc.kata6.web;

import io.javalin.http.Context;
import io.javalin.http.Handler;
import org.jetbrains.annotations.NotNull;
import software.ulpgc.kata6.architecture.Histogram;

public class MovieHandler implements Handler {
    private final MovieService service;
    private final JsonAdapter adapter;
    public MovieHandler(MovieService service) {
        this.service = service;
        this.adapter = new JsonAdapter();
    }
    @Override
    public void handle(@NotNull Context ctx){
        String field = ctx.queryParam("field");
        String from = ctx.queryParam("from");
        String to = ctx.queryParam("to");
        if (field == null) field = "year";
        Histogram histogram = service.calculate(field, from, to);
        MovieStats stats = adapter.adapt(histogram);
        ctx.json(stats);
    }
}
