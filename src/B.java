public class B extends A {
    public B() {
        System.out.print("B ");
    }

    @Override
    public void hi() {
        super.hi();
        System.out.print("b ");
    }
}
