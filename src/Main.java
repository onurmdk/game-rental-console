import static java.lang.Double.parseDouble;
import static java.lang.Integer.parseInt;

void main() {
    Scanner scanner = new Scanner(System.in);
    GameLibrary games = new GameLibrary();

    int selectedGame, selectedGameIndex, minDay, maxDay, selectedOption = 0;
    double rentFeePerDay;
    int isRunning = 0, isLogin = -1;
    ArrayList<Listing> listings= new ArrayList<>();
    AllUsers allUsers = new AllUsers();
    String username,password;

    while(isRunning != -1){
        System.out.println("================MENU================");
        System.out.println("1. Login");
        System.out.println("2. Register");
        System.out.println("3. Quit");

        try {
            String selectedOptionInt = scanner.nextLine();

            selectedOption = parseInt(selectedOptionInt);

            switch (selectedOption){
                case 1:
                    System.out.println("Username: ");
                    username = scanner.nextLine();
                    System.out.println("Password: ");
                    password = scanner.nextLine();
                    if (allUsers.login(username, password)){
                        System.out.println("Logged in");
                        isLogin = 0;
                        isRunning = -1;
                    }
                    else{
                        System.out.println("Login failed. Check informations.");
                    }
                    break;
                case 2:
                    System.out.println("Username: ");
                    username = scanner.nextLine();
                    System.out.println("Password: ");
                    password = scanner.nextLine();

                    if (allUsers.register(username,password)){
                        System.out.println("Welcome! You are signed in ");
                        isLogin = 0;
                        isRunning = -1;
                    }
                    break;
                case 3:
                    System.out.println("exit");
                    isRunning = -1;
                    break;
                default:
                    System.out.println("gecersiz");
                    break;
            }
        }
        catch (IllegalArgumentException | InputMismatchException e){
            System.out.println("Enter a valid value.");
        }

        while(isLogin != -1){
            System.out.println("================MENU================");
            System.out.println("1. Create new listing");
            System.out.println("2. All listings");
            System.out.println("3. Log out");
            System.out.println("4. Quit");

            try {
                String selectedOptionInt = scanner.nextLine();

                selectedOption = parseInt(selectedOptionInt);

                switch (selectedOption){
                    case 1:
                        System.out.println("Select a game.");

                        games.allGames();

                        String selectedGameS = scanner.nextLine();

                        selectedGame = parseInt(selectedGameS);

                        selectedGameIndex = selectedGame - 1;

                        System.out.print(selectedGame + ". " );
                        System.out.println(games.selectGame(selectedGameIndex).getName());

                        System.out.println("Enter a fee per day.");
                        String rentFeePerDayS = scanner.nextLine();
                        rentFeePerDay = parseDouble(rentFeePerDayS);

                        System.out.println("Enter a Minimum day");
                        String minDayS = scanner.nextLine();
                        minDay = parseInt(minDayS);

                        System.out.println("Enter a Maximum day");
                        String maxDayS = scanner.nextLine();
                        maxDay = parseInt(maxDayS);

                        listings.add(new Listing(minDay,maxDay,rentFeePerDay,games.selectGame(selectedGameIndex)));

                        System.out.println("Created.");

                        break;
                    case 2:
                        if (listings.isEmpty()){
                            System.out.println("List is empty.");
                            break;
                        }
                        for (Listing listing : listings){
                            listing.showList();
                            System.out.println("==========================");
                        }
                        break;
                    case 3:
                        System.out.println("Logging out.");
                        isLogin = -1;
                        isRunning = 0;
                        break;
                    case 4:
                        System.out.println("quit");
                        isLogin = -1;
                        break;
                    default:
                        System.out.println("invalid value");
                        break;
                }
            }
            catch (IllegalArgumentException | InputMismatchException e){
                System.out.println("Enter a valid value.");
            }
        }
    }



}
