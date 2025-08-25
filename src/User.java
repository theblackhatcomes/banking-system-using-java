public class User {
    private String username ;
    private String password ;
    // the constructor :
    public User(String username,String password){
        this.username = username;
        this.password = password;
    }
    String getUsername(){
        return username;
    }
    public void setUsernme(String username){
        this.username = username;
    }
    String getPassword(){
        return password;
    }
    public void setPassword(String password){
        this.password = password;
    }

}
