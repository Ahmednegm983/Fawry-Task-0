/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package engine;
/*
هنا دا شغال الاتنين مع بعض هستورد الاتنين و اشتغل بيهم
*/
/**
 *
 * @author anegm
 */
public class Hybrid implements Engine{
    
    private Gasoline gas = new Gasoline();
    private Electronic electric = new Electronic();
    private Engine HybridMixType;
    
    @Override
    public void updateSpeed(int carSpeed) {
        if(carSpeed<50)
        {
            HybridMixType=electric;
            System.out.println("am Using Electric now ");
        }
        else if(carSpeed>=50)
        {
            HybridMixType=gas;
            System.out.println("am Using Gass now ");
        }
        
    }
    
    @Override
    public void Increase() {
        if(HybridMixType!=null)
        {
            HybridMixType.Increase();
            System.out.println("Hybrid increasee speed now increase to ");
        }
       
    }

    @Override
    public void Decrease() {
        if(HybridMixType !=null)
        {
            HybridMixType.Decrease();
            System.out.println("Hybrid Decrease speed now decrese too");
        }
       
    }

    
}
