void main() {
    Scanner scanner = new Scanner(System.in);
    GameLibrary games = new GameLibrary();

    int selectedGame, selectedGameIndex, minDay, maxDay;
    double rentFeePerDay;
    int isRunning = 0;

    while(isRunning!=-1){
        System.out.println("================MENU================");
        System.out.println("1. Create new listing");
        System.out.println("2. All listings");
        System.out.println("3. Quit");

        int selectedOption = scanner.nextInt();

        switch (selectedOption){
            case 1:
                System.out.println("Select a game.");
                games.allGames();
                selectedGame = scanner.nextInt();
                selectedGameIndex = selectedGame - 1;
                System.out.print(selectedGame + ". " );
                System.out.println(games.selectGame(selectedGameIndex).getName());

                System.out.println("Enter a fee per day.");
                rentFeePerDay = scanner.nextDouble();

                System.out.println("Enter a Minimum day");
                minDay = scanner.nextInt();

                System.out.println("Enter a Maximum day");
                maxDay = scanner.nextInt();

                Listing list1 = new Listing(minDay,maxDay,rentFeePerDay,games.selectGame(selectedGameIndex));
                list1.showList();

                System.out.println("Created");

                break;
            case 2:
                System.out.println("all");
                break;
            case 3:
                System.out.println("quit");
                isRunning = -1;
                break;
            default:
                System.out.println("invalid value");
                break;
        }


    }
}
