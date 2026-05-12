package com.suryashakti.model;
public class User {
    private String name,email,password,phone,state,city;
    private double panelSize;private String installationDate;private boolean loggedIn;
    public User(){}
    public User(String name,String email,String password,String phone,String state,String city){
        this.name=name;this.email=email;this.password=password;this.phone=phone;this.state=state;this.city=city;
        this.panelSize=5.0;this.installationDate=java.time.LocalDate.now().toString();this.loggedIn=true;}
    public String getName(){return name;}public String getEmail(){return email;}public String getPassword(){return password;}
    public String getPhone(){return phone;}public String getState(){return state;}public String getCity(){return city;}
    public boolean isLoggedIn(){return loggedIn;}
}