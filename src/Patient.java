/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Asus
 */
public class Patient extends Character{
    protected Disease problem;
    
    public Patient(String n, char s, int a, double b, int health, Disease p) {
        super(n, s, a, b, health);
        problem = p;
    }
    
    public Disease getDisease() {
        return problem;
    }
    
    public void newStrain(Disease s) {
        problem = s;
        s.setBoost(2);
    }
            
    public boolean heal(Potion p) {
        System.out.println("This will administer the potion"
                + "and tell the player if they used the correct potion");
        
        return true;
    }
    
    public void recover() {
        problem = null;
    }
}
