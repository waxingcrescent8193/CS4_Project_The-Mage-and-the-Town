/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Asus
 */

import java.util.ArrayList;

public class Mage extends Character {
    private float mana;
    private float exp;
    private int lvl;
    private ArrayList<Patient> patients = new ArrayList<Patient>();
    private Location location;
    
    public Mage(String n, char s, int a, int health, Location currentLoc) {
        super(n, s, a, 0.0, health);
        mana = 0;
        exp = 0;
        lvl = 1;
        location = currentLoc;
    }
    
    public float getMana() {
        return mana;
    }
    
    public float getExp() {
        return exp;
    }
    
    public int getLevel() {
        return lvl;
    }
    
    public int getPatients() {
        return patients.size();
    }
    
    public Patient getPatient(int i) {
        return patients.get(i);
    }
    
    public Location getCurrentLocation () {
        return location;
    }
    
    private void levelUp() {
        if(exp > lvl*100) {
            exp = 0;
            lvl++;
        }
    }
}
