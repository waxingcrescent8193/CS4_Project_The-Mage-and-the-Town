/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Asus
 */
public class Effect {
    protected String name;
    protected int healthBoost;
    boolean changeEffect;
    
    public Effect(String n, int boost) {
        name = n;
        healthBoost = boost;
        changeEffect = false;
    }
    
    public String getName() {
        return name;
    }
    
    public void setBoost(float factor) {
        healthBoost *= factor;
    }
    
    public int getBoost() {
        return healthBoost;
    }
    
    public boolean getChangeEffect() {
        return changeEffect;
    }
    
    public void changeEffect() {
        if(changeEffect)
            changeEffect = false;
        
        else
            changeEffect = true;
    }
    
    public void inflict(Character c) {
        if(changeEffect)
            c.setHP(-healthBoost);
        
        else
            c.setHP(healthBoost);
    } 
}
