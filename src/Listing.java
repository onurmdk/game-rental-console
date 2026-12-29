public class Listing {
    private int maxDay;
    private int minDay;
    private double rentFeePerDay;
    private Game game;

    public Listing(int minDay, int maxDay, double rentFeePerDay, Game game) {
        if (minDay <= 0){
            throw new IllegalArgumentException("Minimum days must be at least 1.");
        }
        if (minDay > maxDay){
            throw new IllegalArgumentException("Maximum days cannot be less than minimum days.");
        }
        if (rentFeePerDay <= 0){
            throw new IllegalArgumentException("Fee must be greater than 0.");
        }
        this.maxDay = maxDay;
        this.minDay = minDay;
        this.rentFeePerDay = rentFeePerDay;
        this.game = game;
    }

    public void printDetails(){
        System.out.println("Game: " + game.getName() + "\nRental period (days): " + minDay + " - " + maxDay + "\nDaily fee: " + rentFeePerDay);
    }
}
