package services;

import models.Stocks;
import models.User;
import utils.IdGenerator;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserService {

    private final IdGenerator idGenerator = new IdGenerator();

    private Map<String, User> userMap = new HashMap<>();

    private List<User> usersList = new ArrayList<>();


    public void registerUser(User user) {
        String userId = idGenerator.generateUserCounter();

        user.setId(userId);

        if (userMap.containsKey(user.getEmail())) {
            throw new IllegalArgumentException("email is registered already");
        }

        usersList.add(user);

        userMap.put(user.getEmail(), user);


        System.out.println("user sucessfully registered");


    }


    public User userLogin(String email, String password) {

        User user = userMap.get(email);

        if (user == null) {
            throw new IllegalArgumentException("user or password does not exist");

        }

        if (!user.getPassword().contains(password)) {
            throw new IllegalArgumentException("password is incorrect");

        }


        System.out.println("login sucessfully");

        return user;

    }


    public void updateUser(String userId, String userName, String password) {

        if (!userMap.containsKey(userId)) {
            throw new IllegalArgumentException("user not found");
        }

        User user = userMap.get(userId);
        user.setUserName(userName);
        user.setPassword(password);


        System.out.println("updated");
    }


    public void removeUser(String userId) {
        if (!userMap.containsKey(userId)) {
            throw new IllegalArgumentException("user not found");
        }

        User user = userMap.remove(userId);

        usersList.remove(userId);

        System.out.println("user remove successfully");
    }


   public void viewUser(){

        if(usersList.isEmpty()){
            System.out.println("user not found");
            return;
        }
        for(User user: usersList){
            System.out.println(user);
        }

    }


    public void findUserById(String userId){

        if(!userMap.containsKey(userId)){
            System.out.println("user not found ");
            return;
        }

        User user = userMap.get(userId);

        System.out.println(user);

    }





}
