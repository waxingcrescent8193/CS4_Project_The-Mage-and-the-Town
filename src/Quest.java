/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Asus
 */
public class Quest implements Interactable {
    protected String questName;
    protected boolean active;
    protected boolean complete;
    protected String target;
    protected String details;
    
    public Quest(String n, String t, String d) {
        questName = n;
        active = false;
        complete = false;
        target = t;
        details = d;
    }
    
    public String getQuestName() {
        return questName;
    }
    
    public boolean getActive() {
        return active;
    }
 
    public void setComplete() {
        complete = true;
    }
    
    public boolean getComplete() {
        return complete;
    }
    
    public String getTarget() {
        return target;
    }
    
    public String getDetails() {
        return details;
    }
    
    public void assignQuest() {
        if(!active) 
            active = true;
    }
    
    public void questCompleted() {
        complete = true;
        active = false;
    }
    
    public void interact() {
        //quest details will be displayed
    }
}
