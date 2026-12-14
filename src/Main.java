/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Asus
 */
public class Main {
    public static void main(String[] args) {
        
        //Use Case Scenario 1: Treat a Patient
        Ingredient water = new Ingredient("Water", 25, null, 10, "Liquid");
        
        Location apothecary = new Location("Apothecary");
        Mage jasper = new Mage("Jasper", 'm', 26, 50, apothecary);
        
        Effect insanity = new Effect("Insanity", -20);
        Disease schizophrenia = new Disease("Schizophrenia", -30, "Mental", insanity);
        Patient pt1 = new Patient("Charles", 'm', 57, 300, 100, schizophrenia);
        
        System.out.println("Good day, Mage! I am currently ill of " + schizophrenia.getName());
        
        Ingredient brass = new Ingredient("Brass", 450, null, 30, "Metal");
        Cauldron cd = new Cauldron("Old Cauldron", brass, water, 5);
        Ingredient rabbitsFoot = new Ingredient("Rabbit’s Foot", 67, null, 2, "Animal");
        Ingredient beanStalk = new Ingredient("Bean Stalk Seed", 5, null, 1, "Plant");

        rabbitsFoot.buy(2, 1, jasper.getBalance());
        beanStalk.buy(10, 2, jasper.getBalance());
        
        System.out.println("Mage brews potion here (function TBA)");
        
        //Use Case Scenario 2: A Gathering Quest
        GatheringQuest gq1 = new GatheringQuest("First Day of Luck!", "Rabbit's Foot", "Obtain a rabbit's foot.", rabbitsFoot, 1);
        
        gq1.assignQuest();
        
        Location ignis = new Location("Ignis Volacno");
        ignis.generateLoot();
        
        System.out.println("Jasper obtains a rabbit's foot after a few hours of exploring the outskirts of the volacno");
        
        gq1.questCompleted();
    }
}
