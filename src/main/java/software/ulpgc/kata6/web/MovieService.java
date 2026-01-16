package software.ulpgc.kata6.web;

import software.ulpgc.kata6.architecture.Histogram;
import software.ulpgc.kata6.architecture.Movie;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

public class MovieService {
    private final List<Movie> movies;
    public MovieService(List<Movie> movies) {
        this.movies = movies;
    }
    public Histogram calculate(String field, String fromStr, String toStr) {
        Map<String, String> labels = new HashMap<>();
        labels.put("title", "Stats for " + field);
        labels.put("x", field);
        labels.put("legend", "Count");
        Histogram histogram = new Histogram(labels);
        filter (fromStr, toStr).forEach(m->histogram.addTo(m.year()));
        return histogram;
    }
    private List<Movie> filter (String fromStr, String toStr) {
        if (fromStr == null && toStr == null) {
            return movies;
        }
        int from = fromStr != null ? Integer.parseInt(fromStr) : Integer.MIN_VALUE;
        int to = toStr != null ? Integer.parseInt(toStr) : Integer.MAX_VALUE;
        return movies.stream()
                .filter(m->m.year() >= from && m.year() <=to)
                .collect(Collectors.toList());
    }
}
