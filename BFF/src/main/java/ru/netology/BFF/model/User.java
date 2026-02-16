package ru.netology.BFF.model;

import java.util.List;

public class User {
    protected Long id;
    protected String userAddress;
    protected Long userNumber;
    protected String userEmail;
    protected String firstName;
    protected String secondName;
    protected String thirdName;

    public User(){};

    public User(Long id, String userAddress, Long userNumber, String userEmail,
                String firstName, String secondName, String thirdName){
        this.id = id;
        this.userAddress = userAddress;
        this.userEmail = userEmail;
        this.firstName = firstName;
        this.secondName = secondName;
        this.thirdName = thirdName;
        this.userNumber = userNumber;
    };

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getUserAddress() {
        return userAddress;
    }

    public void setUserAddress(String userAddress) {
        this.userAddress = userAddress;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getSecondName() {
        return secondName;
    }

    public void setSecondName(String secondName) {
        this.secondName = secondName;
    }

    public String getThirdName() {
        return thirdName;
    }

    public void setThirdName(String thirdName) {
        this.thirdName = thirdName;
    }

    public long getUserNumber() {
        return userNumber;
    }

    public void setUserNumber(long userNumber) {
        this.userNumber = userNumber;
    }
}
