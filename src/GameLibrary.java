public class GameLibrary {
    private Game[] games = new Game[] {new Game("FC26"),new Game("GTA VI"),new Game("God of War"),new Game("The Last of Us"),new Game("Ghost of Tsushima")};

    public GameLibrary() {
        this.games = games;
    }

    public void allGames() {
        for (int i = 0; i < games.length; i++){
            System.out.println( i+1 + ". " + games[i].getName());
        }
    }
    public Game selectGame(int index){
        if (index>=0 && index< games.length){
            return games[index];
        }
//        else if (index instanceof String) {
//            throw new IllegalArgumentException("Invalid char");
//        }
        else {
            throw new IllegalArgumentException("Invalid number");
        }
    }
}
