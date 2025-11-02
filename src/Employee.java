public abstract class Employee implements Trainable {
    protected String name;

    public Employee(String name){
        this.name = name;
    }

    public void getProfile(){
        System.out.println("Profile for " + this.name);
    }

//    child class have responsibility to implement this class
    public abstract void calculatePay();
}
