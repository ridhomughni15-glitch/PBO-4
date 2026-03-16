/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
public class demoBalokKubus {
    public static void main(String[] args) {
        balok b = new balok(4, 5, 6);
        kubus k = new kubus (7);
        
        System.out.println("BALOK");
        System.out.println("Volume: " + b.volume());
        System.out.println("Luas: " + b.luas());
        
        System.out.println("KUBUS");
        System.out.println("Volume: " + k.volume());
        System.out.println("Luas: " + k.luas());
    }
}
