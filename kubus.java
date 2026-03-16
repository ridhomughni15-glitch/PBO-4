/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
public class kubus extends BalokKubus{
    double s;
    
    kubus (double s){
        this.s = s;
    }
    
    double volume(){
        return s*s*s;
    }
    
    double luas(){
        return 6*s*s;
    }
}
