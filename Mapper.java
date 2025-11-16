// интерфейс 3-1
@FunctionalInterface
public interface Mapper<T, P> {
    P apply(T t);
}