public class Manager extends Employee implements Managable{

    public Manager(String name){
        super(name);
    }

    @Override
    public void calculatePay() {
        System.out.println("Calculating Manager salary + stock options.");
    }

    @Override
    public void attendTraining(String courseName) {
        System.out.println("Manager " + super.name + " attending " + courseName + " at seminar.");
    }

    @Override
    public void conductReview(Employee emp) {
        System.out.println(super.name + " is conducting review for " + emp.name);
    }

    @Override
    public void approveTimeOff() {
        System.out.println("Approving time off requests.");
    }
}
