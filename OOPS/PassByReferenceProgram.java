package OOPS;

class First {
    int a;
    int b;

    First(int x, int y) {
        a = x;
        b = y;
    }
}

public class PassByReferenceProgram {
    static void swap(First ob) {
        int temp;
        temp = ob.a;
        ob.a = ob.b;
        ob.b = temp;
    }

    public static void main(String args[]) {
        First ob = new First(10, 20);
        System.out.println("Before SWAP");
        System.out.println("a=" + ob.a + "b=" + ob.b);
        swap(ob); // ! Pass the object instead of value
        System.out.println("After SWAP");
        System.out.println("a=" + ob.a + "b=" + ob.b);
    }
}
