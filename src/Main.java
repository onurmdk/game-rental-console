import static java.lang.Double.parseDouble;
import static java.lang.Integer.parseInt;

void main() {
    Scanner scanner = new Scanner(System.in);
    GameLibrary gameLibrary = new GameLibrary();

    int gameNumber, gameIndex, minDay, maxDay, selectedOption = 0;
    double rentFeePerDay;
    boolean isRunning = true, isLoggedIn = false;
    ArrayList<Listing> listings= new ArrayList<>();
    UserRegistry userRegistry = new UserRegistry();
    String username,password;

    while(isRunning){
        System.out.println("================MENU================");
        System.out.println("1. Login");
        System.out.println("2. Register");
        System.out.println("3. Quit");

        try {
            String optionInput = scanner.nextLine();

            selectedOption = parseInt(optionInput);

            switch (selectedOption){
                case 1:
                    System.out.println("Username: ");
                    username = scanner.nextLine();
                    System.out.println("Password: ");
                    password = scanner.nextLine();
                    if (userRegistry.login(username, password)){
                        System.out.println("Logged in");
                        isLoggedIn = true;
                    }
                    else{
                        System.out.println("Login failed. Check your username and password.");
                    }
                    break;
                case 2:
                    System.out.println("Username: ");
                    username = scanner.nextLine();
                    System.out.println("Password: ");
                    password = scanner.nextLine();

                    if (userRegistry.register(username,password)){
                        System.out.println("Registration successful. You are now logged in.");
                        isLoggedIn = true;
                    }
                    break;
                case 3:
                    System.out.println("Goodbye!");
                    isRunning = false;
                    break;
                default:
                    System.out.println("Invalid option.");
                    break;
            }
        }
        catch (NumberFormatException e){
            System.out.println("Invalid input.");
        }
        catch (IllegalArgumentException | InputMismatchException e){
            System.out.println(e.getMessage());
        }

        while(isLoggedIn){
            System.out.println("================MENU================");
            System.out.println("1. Create new listing");
            System.out.println("2. All listings");
            System.out.println("3. Log out");
            System.out.println("4. Quit");

            try {
                String optionInput = scanner.nextLine();

                selectedOption = parseInt(optionInput);

                switch (selectedOption){
                    case 1:
                        System.out.println("Select a game:");

                        gameLibrary.printGames();

                        String gameInput = scanner.nextLine();

                        gameNumber = parseInt(gameInput);

                        gameIndex = gameNumber - 1;

                        System.out.print(gameNumber + ". " );
                        System.out.println(gameLibrary.getGame(gameIndex).getName());

                        System.out.println("Enter the daily rental fee:");
                        String feeInput = scanner.nextLine();
                        rentFeePerDay = parseDouble(feeInput);

                        System.out.println("Enter the minimum number of days:");
                        String minDaysInput = scanner.nextLine();
                        minDay = parseInt(minDaysInput);

                        System.out.println("Enter the maximum number of days:");
                        String maxDaysInput = scanner.nextLine();
                        maxDay = parseInt(maxDaysInput);

                        listings.add(new Listing(minDay,maxDay,rentFeePerDay,gameLibrary.getGame(gameIndex)));

                        System.out.println("Listing created.");

                        break;
                    case 2:
                        if (listings.isEmpty()){
                            System.out.println("There are no listings yet.");
                            break;
                        }
                        for (Listing listing : listings){
                            listing.printDetails();
                            System.out.println("==========================");
                        }
                        break;
                    case 3:
                        System.out.println("Logging out.");
                        isLoggedIn = false;
                        break;
                    case 4:
                        System.out.println("Goodbye!");
                        isLoggedIn = false;
                        isRunning = false;
                        break;
                    default:
                        System.out.println("Invalid option.");
                        break;
                }
            }
            catch (NumberFormatException e){
                System.out.println("Invalid input.");
            }
            catch (IllegalArgumentException | InputMismatchException e){
                System.out.println(e.getMessage());
            }
        }
    }



}
