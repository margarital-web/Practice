public class LimitedCounter extends Counter {
    private int limit;
    public LimitedCounter(int start, int limit) {
        this.limit = limit;
    }
    @Override
    void Increment() {
        if (value < limit) {
            super.increment();
        }
    }
    @Override
    public String toString() {
        return super.toString() + " of " + limit;
    }
}
