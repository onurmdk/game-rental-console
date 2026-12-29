public class User {
    private String username;
    private String password;

    public User(String username, String password) {
        if (username.isBlank() || password.isBlank()){
            throw new IllegalArgumentException("Please fill in all required fields.");
        }
        else{
            this.username = username;
            this.password = password;
        }
    }

    public boolean checkPassword(String password){
        if (!this.password.equals(password)){
            return false;
        }
        else{
            return true;
        }
    }

    public String getUsername() {
        return username;
    }

    public void changePassword(String currentPassword,String newPassword) {
        if (!this.password.equals(currentPassword)){
            throw new IllegalArgumentException("Incorrect password");
        } else if (newPassword.isBlank()) {
            throw new IllegalArgumentException("Please fill in all required fields.");
        } else{
            this.password = newPassword;
        }
    }
}
