package org.example;

import org.apache.commons.codec.digest.DigestUtils;

public class Authentication{

    private final IUserRepository Userrepozytorium;

    public Authentication(IUserRepository Userrepozytorium){
        this.Userrepozytorium = Userrepozytorium;
    }

    public static String hashPassword(String haslo){
        return DigestUtils.sha256Hex(haslo);
    }

    public User login(String login, String haslo){
        User user = Userrepozytorium.getUser(login);

        if(user != null){

            String hashhaslo = hashPassword(haslo);

            if(user.getPassword().equals(hashhaslo)){
                return user;
            }
        }
        return null;
    }


}