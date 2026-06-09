package org.example.burda;

public class Player {
    private int coins;
    private String name;

    Player(String name, int coins){
        this.name = name;
        this.coins = coins;
    }

    public boolean pay(int amount){
        if (coins >= amount) {
            coins -= amount;
            return true;
        }
        return false;
    }

    public void addCoins(int amount){
        coins+= amount;
    }

    public int getCoins(){
        return coins;
    }
}
