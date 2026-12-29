public class User {
    private String username;
    private String password;

    public User(String username, String password) {
        if (username.isBlank() || password.isBlank()){
            throw new IllegalArgumentException("Please fill in all required fields.");
        }
//        else if (username users check) {}

        else{
            this.username = username;
            this.password = password;
        }
    }

    public String getUsername() {
        return username;
    }

    public void setPassword(String password,String newPassword) {
        if (!this.password.equals(password)){
            throw new IllegalArgumentException("Incorrect password");
        } else if (newPassword.isBlank()) {
            throw new IllegalArgumentException("Please fill in all required fields.");
        } else{
            this.password = newPassword;
        }
    }
}
