import java.util.ArrayList;

public class Listing {
    private int maxDay;
    private int minDay;
    private double rentFeePerDay;
    private Game game;

    public Listing(int minDay, int maxDay, double rentFeePerDay, Game game) {
        if (minDay <= 0){
            throw new IllegalArgumentException("Invalid Minimum Day.");
        }
        if (minDay > maxDay){
            throw new IllegalArgumentException("Invalid day.");
        }
        if (rentFeePerDay <= 0){
            throw new IllegalArgumentException("Invalid Fee.");
        }
        this.maxDay = maxDay;
        this.minDay = minDay;
        this.rentFeePerDay = rentFeePerDay;
        this.game = game;
    }

    public void showList(){
        System.out.println("Game: " + game.getName() + "\nMinimum and Maximum Day: " + minDay + " - " + maxDay + "\nFee per Day: " + rentFeePerDay);
    }
//    public void allList(ArrayList<Listing> list){
//        for (Listing listing : list){
//            System.out.println("Game: " + game.getName() + "\nMinimum and Maximum Day: " + minDay + " - " + maxDay + "\nFee per Day: " + rentFeePerDay);
//        }
//    }
}
