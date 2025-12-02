package com.se450_assignement.project.managers;

import com.se450_assignement.project.dtos.TradableDTO;
import com.se450_assignement.project.entities.users.User;
import com.se450_assignement.project.exceptions.DataValidationException;

import java.util.Map;
import java.util.TreeMap;

public class UserManager {

    private static volatile UserManager userManagerInstance;
    private TreeMap<String, User> allUsers;

    private UserManager() {
        this.allUsers = new TreeMap<>();
    }

    public static UserManager getInstance() {
        if (userManagerInstance == null) {
            synchronized (UserManager.class) {
                if (userManagerInstance == null) {
                    userManagerInstance = new UserManager();
                }
            }
        }
        return userManagerInstance;
    }

    public void init(String[] usersIn) throws DataValidationException {
        if (usersIn == null) throw new DataValidationException("Null userId Array is passed");

        for (String userIdIn : usersIn) {
            if (userIdIn == null) throw new DataValidationException("cannot create user with null id");
            allUsers.put(userIdIn, new User(userIdIn));
        }
    }

    public void updateTradable(String userId, TradableDTO o) throws DataValidationException {
        if (userId == null) {
            throw new DataValidationException("User id is null");
        }

        User currUser = allUsers.get(userId);
        if (currUser == null) {
            throw new DataValidationException("No user with id " + userId + " found.");
        }

        currUser.updateTradable(o);

    }

    @Override
    public String toString() {
        StringBuilder strb = new StringBuilder();

        for (Map.Entry<String, User> userEntry : allUsers.entrySet()) {
            User user = userEntry.getValue();
            strb.append(user.toString());
            strb.append("\n");
        }
        return strb.toString();
    }


    public User getUser(String userId) throws DataValidationException {
        if (!allUsers.containsKey(userId))
            throw new DataValidationException("User with doesnt exist with id " + userId);
        return allUsers.get(userId);
    }
}
