/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package engine;

/**
 *
 * @author anegm
 */
public class Electronic implements Engine{

    private int Electronicspeed = 0;
    
    @Override
    public void Increase() {
        Electronicspeed++;
        System.out.println("Electronic engine speed  increase too : " + Electronicspeed);
        
    }

    @Override
    public void Decrease() {
        if(Electronicspeed>0)
        {
        Electronicspeed--;
        System.out.println("Electronic engine speed decresee to : " + Electronicspeed);
        }
       
    }

    @Override
    public void updateSpeed(int carSpeed) {
       
    }
    
}
