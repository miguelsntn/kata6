package software.ulpgc.kata6.web;
import java.util.Map;

public record MovieStats(String title, Map<String, Long> data, Summary summary) {
    public record Summary (long total, int minYear, int maxYear, double average) {

    }
}
