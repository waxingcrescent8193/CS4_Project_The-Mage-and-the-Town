/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Asus
 */

import java.util.ArrayList;

public class Potion {
    protected String name;
    protected int idx;
    protected float price;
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
    
    public int getQuality() {
        return qualityLvl;
    }
    
    public boolean getConsumability() {
        return consumability;
    }
    
    public ArrayList getRecipe() {
        return ingredients;
    }
}
