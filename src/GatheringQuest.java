/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Asus
 */
public class GatheringQuest extends Quest {
    private Ingredient item;
    private int quantity;
    
    public GatheringQuest(String n, String t, String d, Ingredient i, int num) {
        super(n, t, d);
        item = i;
        quantity = num;
    }
    
    private void progressCheck(int i) {
        if(i < quantity)
            complete = true;
    }
}
