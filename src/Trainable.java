public interface Trainable {

    void attendTraining(String courseName);

    default void signOffSheet(){
        System.out.println("Signing the training sheet.");
    }
}
