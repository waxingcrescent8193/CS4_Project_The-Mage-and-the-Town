/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Asus
 */
public class Character implements Interactable {
    protected String name;
    protected char sex;
    protected int age;
    protected double bal;
    protected int hp;
    
    public String getName() {
        return name;
    }
    
    public char getSex() {
        return sex;
    }
    
    public int getAge() {
        return age;
    }
    
    public double getBalance() {
        return bal;
    }
    
    public int getHP() {
        return hp;
    }
    
    public void setHP(int p) {
        hp += p;
    }
    
    public Character(String n, char s, int a, double b, int health) {
        name = n;
        sex = s;
        age = a;
        bal = b;
        hp = health;
    }
    
    public void interact() {
        //talk to character
    }
}
