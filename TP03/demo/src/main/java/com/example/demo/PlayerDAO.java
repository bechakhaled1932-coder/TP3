package com.example.demo;

import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class PlayerDAO {
    private final Map<Integer,Player> players = new HashMap<>();



    public void insertPlayer(Player p){
        players.put(p.getId() , p);

    }
    insertPlayer(Player p);

    public Player getPlayer(int id){
        return players.get(id) ;
    }

    public void removePlayer(int id){
        players.remove(id);
    }
}
