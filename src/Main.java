import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Developer anya = new Developer("Anya");
        Manager bob = new Manager("Bob");

        List<Employee> employee = new ArrayList<>();

        employee.add(anya);
        employee.add(bob);

        for(Employee emp : employee){
            emp.getProfile();
            emp.calculatePay();
            emp.attendTraining("Security Basics");
            emp.signOffSheet();

            System.out.println();

            if(emp instanceof Managable){
                Managable empDownCast = (Managable) emp;
                empDownCast.approveTimeOff();
                empDownCast.conductReview(anya);
            }
        }

    }
}