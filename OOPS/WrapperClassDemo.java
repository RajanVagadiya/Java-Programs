package OOPS;

public class WrapperClassDemo {
    public static void main(String[] args) {
        System.out.println("Convert int into object");
        int a = 44;
        // ! Autoboxing
        Integer i = Integer.valueOf(a);
        System.out.println("Converted into object type : " + i);
        // ! Unboxing
        Integer m = new Integer(23);
        int b = m.intValue();
        System.out.println("Converted into primitive type : " + b);
    }
}
