package com.bikrantj.ratelimiter.client;


public class User {
     private String id;
    private UserTier tier;

    public User(String id, UserTier tier) {
        this.id = id;
        this.tier = tier;
    }

    public String getId() {
        return this.id;
    }

    public UserTier getTier() {
        return this.tier;
    }
}
