import java.util.ArrayList;

public class AllUsers {
    private ArrayList<User> users = new ArrayList<>();

    public void register(String username, String password){

        for(User user : users){
            if (username.equals(user.getUsername())){
                throw new IllegalArgumentException("This username is used.");
            }
        }
        users.add(new User(username, password));
    }

    public ArrayList<User> getUsers() {
        return users;
    }

}
