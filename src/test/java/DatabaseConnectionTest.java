import com.mazur.database.ConnectionFactory;
import com.mazur.model.Exercise;
import com.mazur.model.enums.MuscleGroup;
import com.mazur.model.enums.TrackingType;
import com.mazur.repository.repository_impl.JDBCExerciseRepository;
import com.mazur.repository.repository_impl.JDBCWorkoutRepository;
import com.mazur.ui.ConsoleUI;

public class DatabaseConnectionTest {
    static void main(String[] args) {
        ConnectionFactory factory = new ConnectionFactory();
        JDBCExerciseRepository repo = new JDBCExerciseRepository(factory);
        JDBCWorkoutRepository repo1 = new JDBCWorkoutRepository(factory);
//        repo.findAll().forEach(System.out::println);
//        System.out.println(repo.save(new Exercise(1,"Alo", MuscleGroup.CHEST, TrackingType.DURATION)));
        ConsoleUI ui = new ConsoleUI();
        ui.printWorkouts(repo1.findAll());
    }

}
