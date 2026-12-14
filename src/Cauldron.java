/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Asus
 */

import java.util.ArrayList;

public class Cauldron implements Purchasable {
    private String name;
    private Ingredient material;
    private Ingredient base;
    private Ingredient[] contents;
    
    public Cauldron(String n, Ingredient m, Ingredient b, int capacity) {
        name = n;
        material = m;
        base = b;
        contents = new Ingredient[capacity];
    }
    
    public String getName() {
        return name;
    }
    
    public Ingredient getMaterial() {
        return material;
    }
    
    public Ingredient getBase() {
        return base;
    }
    
    public Ingredient[] getContents() {
        return contents;
    }
    
    public Ingredient getIngredient(int i) {
        return contents[i];
    }
    
    public void synthesize(Potion target){
        System.out.println("This function will compare the current recipe to the potion the player wants to make. If it doesn't match it will output either a notification or make a trash potion or a variant of another potion");
    }
    
    public void qualityBuff() {
        System.out.println("Adds all the quality of the ingredients and gets a quality ratio from the cauldron, then multiplies that");
    }
    
    public void determinePrice() {
        System.out.println("Adds the prices of all ingredients then averages it OR multiplies by some factor that depends on the quality ratio");
    }
    
    public void buy(int q, float r, double bal) {
        bal -= q*r;
        //adds item to inventory
    }
    
    public void sell(int q, float r, double bal) {
        bal += q*r;
        //removes item from inventory
    }
}
