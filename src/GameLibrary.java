public class GameLibrary {
    private Game[] games = new Game[] {new Game("FC26"),new Game("GTA VI"),new Game("God of War"),new Game("The Last of Us"),new Game("Ghost of Tsushima")};

    public void printGames() {
        for (int i = 0; i < games.length; i++){
            System.out.println( i+1 + ". " + games[i].getName());
        }
    }
    public Game getGame(int index){
        if (index>=0 && index< games.length){
            return games[index];
        }
        else {
            throw new IllegalArgumentException("Invalid game number.");
        }
    }
}
