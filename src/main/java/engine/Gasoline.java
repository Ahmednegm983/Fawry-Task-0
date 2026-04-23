/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package engine;

/**
 *
 * @author anegm
 */
public class Gasoline implements Engine{

    private int Gasolinespeed = 0;
    
    @Override
    public void Increase() {
        
        Gasolinespeed++;
        System.out.println("Gas engine speed increase to : " + Gasolinespeed);
       
    }

    @Override
    public void Decrease() {
        if (Gasolinespeed > 0)
        {
            Gasolinespeed--;
            System.out.println("Gas engine speed Descrese to : " + Gasolinespeed);
        }
       
    }

    @Override
    public void updateSpeed(int carSpeed) {
      
    }
    
}
