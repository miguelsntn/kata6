package software.ulpgc.kata6.application;

import software.ulpgc.kata6.architecture.Histogram;
import software.ulpgc.kata6.architecture.HistogramBuilder;
import software.ulpgc.kata6.architecture.Movie;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.stream.Stream;

public class Main {
    private static final File database = new File("movies.db");
    public static void main(String[] args) throws SQLException {
        try (Connection connection = DriverManager.getConnection("jdbc:sqlite:" + database.getAbsolutePath())) {
            connection.setAutoCommit(false);
            importDatabaseIfRequiredWith(connection);
            Display.create().show(histogramOf(filter(moviesIn(connection))));
        }

    }

    private static Stream<Movie> filter(Stream<Movie> movies) {
        return movies
                .filter(m->m.year() >= 1900)
                .filter(m->m.year() <= 2025);

    }

    private static Histogram histogramOf(Stream<Movie> movies) {
        return HistogramBuilder.with(movies)
                .title("Movies per year")
                .x("Year")
                .y("Count")
                .legend("Movies")
                .build(Movie::year);
    }

    private static void importDatabaseIfRequiredWith(Connection connection) {
        if (database.length() > 0) return;
        new DatabaseRecorder(connection).record(new RemoteStore(Main::fromTsv).movies());
    }

    private static Stream<Movie> moviesIn(Connection connection) {
        return new DatabaseStore(connection).movies();
    }

    private static Movie fromTsv(String s) {
        return fromTsv(s.split("\t"));
    }

    private static Movie fromTsv(String[] split) {
        return new Movie(
                split[2],
                toInt(split[5]),
                toInt(split[7])
        );
    }

    private static int toInt(String s) {
        if (s.equals("\\N")) return -1;
        return Integer.parseInt(s);
    }
}
