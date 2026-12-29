import java.util.ArrayList;

public class AllUsers {
    private ArrayList<User> users = new ArrayList<>();

    public boolean register(String username, String password){
        for(User user : users){
            if (username.equals(user.getUsername())){
                System.out.println("This username all ready taken.");
                return false;
            }
        }
        users.add(new User(username, password));
        return true;
    }

    public boolean login(String username, String password){
        for (User user : users){
            if (username.equals(user.getUsername())){
                if (user.checkPassword(password)){
                    return true;
                }
            }
        }
        return false;
    }

    public ArrayList<User> getUsers() {
        return users;
    }

}
