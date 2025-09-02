package org.gevindusaved;

public class Dev {

    //    private Laptop laptop;
    private Computer comp;


//    int age;

//    public Dev(int age) {
//        this.age = age;
//        System.out.println("Dev 1 Constructor");
//    }

//    public Dev(Laptop laptop) {
//        this.laptop = laptop;
//        System.out.println("Dev 12 Constructor");
//    }

//    public int getAge() {
//        return age;
//    }
//
//    public void setAge(int age) {
//        this.age = age;
//    }

//    public Laptop getLaptop() {
//        return laptop;
//    }
//
//    public void setLaptop(Laptop laptop) {
//        this.laptop = laptop;
//    }

    public Computer getComp() {
        return comp;
    }

    public void setComp(Computer comp) {
        this.comp = comp;
    }

    public Dev() {
        System.out.println("Dev Constructor");
    }

    public void build() {
        System.out.println("Inside build method");
        comp.compile();  // This should print "Compiling! in Laptop"
    }

    //laptop.compile();
}
