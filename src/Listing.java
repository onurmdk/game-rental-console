public class Listing {
    private int maxDay;
    private int minDay;
    private double rentFeePerDay;
    private Game game;

    public Listing(int maxDay, int minDay, double rentFeePerDay, Game game) {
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
}
