/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
public class balok extends BalokKubus{
    double p, l, t;
    
    balok(double p, double l, double t){
        this.p = p;
        this.l = l;
        this.t = t;
    }
    
    double volume(){
        return p*l*t;
    }
    
    double luas(){
        return 2 * ((p*l) + (p*t) + (l*t));
    }
}
