// задание 3-4
import java.util.List;
import java.util.function.Function;

public final class CollectUt {
    private CollectUt() {}

    public static <T, P> P collect(
            List<T> list,
            Function<List<T>, P> collectorFunction) {
        return collectorFunction.apply(list);
    }
}
