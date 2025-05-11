package General;

public class Pair<T,V> implements Comparable<Pair<T,V>> {
    private T first;
    private V second;

    public Pair(T first, V second) {
        this.first = first;
        this.second = second;
    }

    public T getFirst() {
        return first;
    }

    public V getSecond() {
        return second;
    }

    @Override
    public int compareTo(Pair<T, V> o) {
        if (this.first instanceof Comparable && o.first instanceof Comparable) {
            int firstComparison = ((Comparable<T>) this.first).compareTo(o.first);
            if (firstComparison != 0) {
                return firstComparison;
            }
        }
        if (this.second instanceof Comparable && o.second instanceof Comparable) {
            return ((Comparable<V>) this.second).compareTo(o.second);
        }
        return 0;
    }
}
