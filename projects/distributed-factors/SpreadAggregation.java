import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

class SpreadAggregation {
    // Prices are integers in units of one price tick.
    record Quote(String time, int bidTicks, int askTicks) {}

    record Partial(long spreadSum, long observations) {
        Partial combine(Partial other) {
            return new Partial(spreadSum + other.spreadSum, observations + other.observations);
        }
    }

    static Map<String, Partial> aggregatePartition(List<Quote> partition) {
        Map<String, Partial> sums = new TreeMap<>();
        for (Quote quote : partition) {
            long spread = (long) quote.askTicks() - quote.bidTicks();
            sums.merge(quote.time(), new Partial(spread, 1), Partial::combine);
        }
        return sums;
    }

    public static void main(String[] args) {
        var partitions = List.of(
            List.of(new Quote("09:30:00", 100, 102), new Quote("09:30:00", 201, 205),
                    new Quote("09:30:03", 101, 104)),
            List.of(new Quote("09:30:00", 315, 324), new Quote("09:30:03", 212, 217))
        );
        Map<String, Partial> totals = new TreeMap<>();
        for (var partition : partitions) {
            aggregatePartition(partition).forEach(
                (time, partial) -> totals.merge(time, partial, Partial::combine));
        }
        System.out.println("time,observations,mean_spread_ticks");
        totals.forEach((time, total) -> System.out.printf(Locale.ROOT, "%s,%d,%.2f%n",
            time, total.observations(), (double) total.spreadSum() / total.observations()));
    }
}
