package com.company.secrets.repos;

import jakarta.persistence.*;

@Entity

public class User {

    @Id
    private Long id;

    private String hash;
    private String salt;
    private String algorithm;
    private int iterations;
    private String version;


    public User( Long id,String hash, String salt, String algorithm, int iterations, String version) {
        this.id = id;
        this.hash = hash;
        this.salt = salt;
        this.algorithm = algorithm;
        this.iterations = iterations;
        this.version = version;
    }

    public User() {

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getHash() {
        return hash;
    }

    public void setHash(String hash) {
        this.hash = hash;
    }

    public String getSalt() {
        return salt;
    }

    public void setSalt(String salt) {
        this.salt = salt;
    }

    public String getAlgorithm() {
        return algorithm;
    }

    public void setAlgorithm(String algorithm) {
        this.algorithm = algorithm;
    }

    public int getIterations() {
        return iterations;
    }

    public void setIterations(int iterations) {
        this.iterations = iterations;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    // getters & setters
}
