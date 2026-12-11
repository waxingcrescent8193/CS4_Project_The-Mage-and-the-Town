/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Asus
 */

import java.util.ArrayList;

public class Potion implements Consumable, Purchasable {
    protected String name;
    protected int idx;
    protected float price;
    protected Effect effect;
    protected int qualityLvl;
    protected boolean consumability;
    protected ArrayList<Ingredient> ingredients = new ArrayList<Ingredient>();
    
    public Potion(String n, int i, float p, int l, boolean c) {
        name = n;
        idx = i;
        price = p;
        qualityLvl = l;
        consumability = c;
    }
    
    public String getName() {
        return name;
    }
    
    public int getIndex() {
        return idx;
    }
    public float getPrice() {
        return price;
    }
    
    public Effect getEffect(){
        return effect;
    }
    
    public int getQuality() {
        return qualityLvl;
    }
    
    public boolean getConsumability() {
        return consumability;
    }
    
    public ArrayList getRecipe() {
        return ingredients;
    }
    
    public void consume(Character c) {
        effect.inflict(c);
        // subtracts the item from inventory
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
