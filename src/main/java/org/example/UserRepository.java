package org.example;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class UserRepository implements IUserRepository {
    private List<User> listaUserow = new ArrayList<>();
    private final String nazwa_pliku = "users.csv";

    public UserRepository() {
        load();
    }

    @Override
    public User getUser(String login){
        for (User x : listaUserow){
            if(x.getLogin().equals(login)){
                return x.copy();
            }
        }
        return null;
    }

    @Override
    public List<User> getUsers(){
        List<User> kopiaUserow = new ArrayList<>();
        for (User x : listaUserow){
            kopiaUserow.add(x.copy());
        }
        return kopiaUserow;
    }

    @Override
    public void update(User user){
        for(int i = 0; i < listaUserow.size(); i++){
            if(listaUserow.get(i).getLogin().equals(user.getLogin())){
                listaUserow.set(i, user.copy());
                save();
                return;
            }
        }
    }


    public void save(){
        try(PrintWriter writer = new PrintWriter(new FileWriter(nazwa_pliku))){
            for(User x : listaUserow){
                String wypozyczoneId;
                if(x.getRentedVehicleId() == null){
                    wypozyczoneId = "null";
                }else{
                    wypozyczoneId = String.valueOf(x.getRentedVehicleId());
                }
                writer.println(x.getLogin() + ";" + x.getPassword() + ";" + x.getRole() + ";" + wypozyczoneId);
            }
        }catch(IOException e){
            System.out.println("Błąd: " + e.getMessage());
        }
    }


    public void load(){
        listaUserow.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(nazwa_pliku))){
            String linijka;
            while ((linijka = reader.readLine()) != null) {
                
                linijka = linijka.trim().replace("\uFEFF", ""); // naprawa bledu z brakiem wczytywania pierwszej osoby

                if(linijka.isEmpty()){
                    continue;
                }

                String[] wyraz = linijka.split(";");
                if(wyraz.length == 4){
                    String login = wyraz[0];
                    String password = wyraz[1];
                    Role role = Role.valueOf(wyraz[2]);
                    Integer wypozyczoneId;
                    if(wyraz[3].equals("null")){
                        wypozyczoneId = null;
                    }else{
                        wypozyczoneId = Integer.parseInt(wyraz[3]);
                    }
                    listaUserow.add(new User(login, password, role, wypozyczoneId));
                }
            }
        }catch (FileNotFoundException e){
            System.out.println("Błąd: nie znaleziono pliku");
        }catch(Exception e){
            System.out.println("Błąd: błędny odczyt pliku użytkowników");
        }
    }

    @Override
    public boolean addUser(User user){
        for(User x : listaUserow){
            if(x.getLogin().equals(user.getLogin())){
                return false;
            }
        }
        listaUserow.add(user);
        save();
        return true;
    }

    @Override
    public boolean removeUser(String login){
        for(int i = 0; i < listaUserow.size(); i++){
            if(listaUserow.get(i).getLogin().equals(login)){
                listaUserow.remove(i);
                save();
                return true;
            }
        }
        return false;
    }

}