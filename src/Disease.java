/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Asus
 */
public class Disease extends Effect {
    private String scope;
    private Effect sideEffect;
    
    public Disease(String n, int boost, String s, Effect e) {
        super(n, boost);
        
        scope = s;
        sideEffect = e;
    }
    
    public String getScope() {
        return scope;
    }
    
    public Effect getSideEffect() {
        return sideEffect;
    }
}
