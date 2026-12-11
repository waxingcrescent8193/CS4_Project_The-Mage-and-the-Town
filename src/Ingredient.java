/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Asus
 */
public class Ingredient {
    private String name;
    private float price;
    private Effect sideEffect;
    private int qualityLvl;
    private String category;
    
    public Ingredient(String n, float p, Effect e, int lvl, String categ){
        name = n;
        price = p;
        sideEffect = e;
        qualityLvl = lvl;
        category = categ;
    }
    
    public String getName() {
        return name;
    }
    
    public float getPrice() {
        return price;
    }
    
    public Effect getsideEffect() {
        return sideEffect;
    }
    
    public int getLevel() {
       return qualityLvl;
    }
    
    public String getCategory() {
        return category;
    }
}
