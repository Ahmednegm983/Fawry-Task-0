/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factory;

import com.mycompany.fawrytask1.Entity.Cars;
import engine.Electronic;
import engine.Engine;
import engine.Gasoline;
import engine.Hybrid;

/**
 *
 * @author anegm
 */
public class CarsFactory {
    
    //الى هو بيكريت عربيه جديده
    public static Cars createCar(String type) 
    {
        switch (type.toLowerCase()) {
            case "gas":
                return new Cars(new Gasoline());
                
            case "electric":
                return new Cars(new Electronic());
                
            case "hybrid":
                return new Cars(new Hybrid());
                
            default:
                System.out.println("Invalid engine type");
                return null;
        }
        
    }
    
    //دا بيغير الماتور على حسب المطلوووب
    public static void changeEngine(Cars car, Engine newEngine) {
        car.selectEngine(newEngine);
    }
}
