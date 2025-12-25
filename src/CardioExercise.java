import java.util.Objects;

public class CardioExercise extends Activity {
    private double kcal;
    public CardioExercise(String name, double kcal) {
        super(name);
        this.kcal = kcal;
    }
    public double caloriesPerMinute() {
        return kcal;
    }
    public String toString() {
        return "Cardio: " + name + ", " + kcal + " kcal/min";
    }
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CardioExercise)) return false;
        CardioExercise that = (CardioExercise) o;
        return Double.compare(that.kcal, kcal) == 0 && name.equals(that.name);
    }
    public int hashCode() {
        return Objects.hash(name, kcal);
    }
}
