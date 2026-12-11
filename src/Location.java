/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Asus
 */

import java.util.ArrayList;
        
public class Location implements Interactable {
    private String name;
    private ArrayList<Location> areas = new ArrayList<Location>();  
    private ArrayList<Ingredient> loot = new ArrayList<Ingredient>();
    
    public Location(String n) {
        name = n;
    }
    
    public String getName() {
        return name;
    }
    
    public ArrayList getAreas() {
        return areas;
    }
    
    public ArrayList getLoot() {
        return loot;
    }
    
    public void generateLoot() {
        System.out.println("This function generates the index numbers of ingredients, which then adds them to the loot array");
    }
    
    public void generateEncounter() {
        System.out.println("This function generates numbers in relation to various game encounters that may occur");
    }
    
    public void interact() {
        //player will be transported to the location
    }
}
