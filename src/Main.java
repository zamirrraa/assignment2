import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) {

        User aigerim = new User("Айгерим");

        Activity run = new CardioExercise("Бег", 10);
        Activity walk = new CardioExercise("Ходьба", 4);
        Activity bike = new CardioExercise("Велосипед", 8);

        ArrayList<Workout> workouts = new ArrayList<>();
        workouts.add(new Workout(run, 20));
        workouts.add(new Workout(walk, 40));
        workouts.add(new Workout(bike, 30));

        System.out.println("Все тренировки:");
        for (Workout w : workouts)
            System.out.println(w);

        System.out.println("\nФильтрация (больше 200 ккал):");
        for (Workout w : workouts)
            if (w.totalCalories() > 200)
                System.out.println(w);

        System.out.println("\nПоиск (Бег):");
        for (Workout w : workouts)
            if (w.getActivity().getName().equals("Бег"))
                System.out.println(w);

        Collections.sort(workouts, Comparator.comparingDouble(Workout::totalCalories));

        System.out.println("\nСортировка по калориям:");
        for (Workout w : workouts)
            System.out.println(w);
    }
}
