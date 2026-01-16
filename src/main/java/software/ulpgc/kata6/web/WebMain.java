package software.ulpgc.kata6.web;

import io.javalin.Javalin;
import software.ulpgc.kata6.application.DatabaseStore;
import software.ulpgc.kata6.architecture.Movie;
import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

public class WebMain {
    public static void main(String[] args) throws SQLException {
        File dbFile = new File("movies.db");
        try (Connection connection = DriverManager.getConnection("jdbc:sqlite:"+dbFile.getAbsolutePath())) {
            DatabaseStore store = new DatabaseStore(connection);
            List<Movie> movies = store.movies().collect(Collectors.toList());
            MovieService service = new MovieService(movies);
            MovieHandler handler = new MovieHandler(service);
            Javalin app = Javalin.create(config->config.router.ignoreTrailingSlashes = true);
            app.get("/stats", handler);
            app.start(7001);
            System.out.println("Running at: http://localhost:7001/stats?field=year&from=1995&to=2025");
        }
    }
}
