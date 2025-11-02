public class Developer extends Employee{

    public Developer(String name){
        super(name);
    }

    @Override
    public void calculatePay() {
        System.out.println("Calculating Developer salary + bonus.");
    }

    @Override
    public void attendTraining(String courseName) {
        System.out.println("Developer " + super.name + " attending " + courseName + " Lecture" );
    }
}
