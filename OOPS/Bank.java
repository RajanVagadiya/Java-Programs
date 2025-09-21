package OOPS;

public abstract class Bank {
    String name;

    abstract void readData();
    abstract void writeData();
}

class admin extends Bank{
    void readData() {
        System.out.println("Reading data from admin class");
    }
    void writeData() {
        System.out.println("Writing data from admin class");
    }
}

class marketing extends Bank{
    @Override
    void readData() {
        System.out.println("Reading data from marketing class");
    }
    @Override
    void writeData() {
        System.out.println("Writing data from marketing class");
    }
}
