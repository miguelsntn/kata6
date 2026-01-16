package software.ulpgc.kata6.web;

import software.ulpgc.kata6.architecture.Histogram;
import java.util.HashMap;
import java.util.Map;

public class JsonAdapter {
    public MovieStats adapt(Histogram histogram) {
        Map<String, Long> data = new HashMap<>();
        long total = 0;
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for (Integer bin : histogram) {
            long count = histogram.count(bin);
            data.put(String.valueOf(bin), count);
            total += count;
            if(bin < min) min = bin;
            if(bin > max) max = bin;
        }
        if (data.isEmpty()) {
            min = 0; max = 0;
        }
        double avg = data.isEmpty() ? 0:(double) total / data.size();
        int visualMin = (min>0) ? min - 1:0;
        int visualMax = max + 1;
        return new MovieStats(histogram.title(), data, new MovieStats.Summary(total, visualMin, visualMax, String.format("%.2f", avg) != null?avg : 0));
    }
}
