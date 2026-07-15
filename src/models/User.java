package models;

public class User {
    private String userName;
    private String email;
    private String password;
    private String role;
    private String id;

    public User(String inputName, String inputEmail, String inputPassword) {
        this.userName = inputName;
        this.email = inputEmail;
        this.password = inputPassword;
    }


    public String getUserName(){
        return userName;
    }


    public String getEmail() {
        return email;
    }


    public String getPassword() {
        return password;
    }


    public String getRole() {
        return role;
    }


    public String getId() {
        return id;
    }






    public void setUserName(String userName){
        if(userName.isEmpty()){
            throw new IllegalArgumentException("Username cannot be empty");
        }
        else{
            this.userName = userName;
        }
    }


    public void setEmail(String email){
        if(email.isEmpty()){
            throw new IllegalArgumentException("email is required");
        }else{

            this.email = email;
        }

    }



    public void setPassword(String password){
        if(password.isEmpty()){
            throw new IllegalArgumentException("password is required");

        }else{
            this.password = password;
        }


    }


    public void setRole(String role){
        if(role.isEmpty()){
            throw new IllegalArgumentException("Role: USER, ADMIN, MANAGER");
        }else {
            this.role = role;
        }
    }



    public void setId(String userId){
        this.id = userId;
    }

}





