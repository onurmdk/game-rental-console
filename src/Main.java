void main() {
    Scanner scanner = new Scanner(System.in);
    GameLibrary games = new GameLibrary();

    System.out.println("Select a game.");
    games.allGames();
    int selectedGame = scanner.nextInt();
    int selectedGameIndex = selectedGame - 1;
    System.out.print(selectedGame + ". " );
    System.out.println(games.selectGame(selectedGameIndex).getName());

}
