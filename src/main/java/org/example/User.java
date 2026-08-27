package org.example;

public class User{
    private String login;
    private String password;
    private Role role;
    private Integer rentedVehicleId;

    public User(String login, String password, Role role, Integer rentedVehicleId){
        this.login = login;
        this.password = password;
        this.role = role;
        this.rentedVehicleId = rentedVehicleId;
    }

    public String getLogin(){
        return login;
    }
    public String getPassword(){
        return password;
    }
    public Role getRole(){
        return role;
    }
    public Integer getRentedVehicleId(){
        return rentedVehicleId;
    }

    public void setRentedVehicleId(Integer rentedVehicleId){
        this.rentedVehicleId = rentedVehicleId;
    }

    public User copy() {
        return new User(login, password, role, rentedVehicleId);
    }
}