public class NumberStack {
    private final intList list = new intList();
    public void push(int x) {
        list.add(x);
    }
    public int pop() {
        return list.removeLast();
    }
    public int peek() {
        return list.get(list.size() - 1);
    }
    public int size() {
        return list.size();
    }
}