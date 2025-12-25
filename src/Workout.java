public class Workout {
    private Activity activity;
    private int minutes;
    public Workout(Activity activity, int minutes) {
        this.activity = activity;
        this.minutes = minutes;
    }
    public double totalCalories() {
        return activity.caloriesPerMinute() * minutes;
    }
    public int getMinutes() {
        return minutes;
    }
    public Activity getActivity() {
        return activity;
    }
    public String toString() {
        return activity.getName() + ", " + minutes +
                " min, " + totalCalories() + " kcal";
    }
}