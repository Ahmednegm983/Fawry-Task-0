/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
/*
انا عندى كدا مصنع بيعمل عربيات كل عربيه فيها ماتور(بنزين - كهرباء - او خليط بينهم ) تمام كدا
العربيه فيها خصائص زى تبدأ من0 
و تقف لازم تكون السرعه 0 
و الفرامل بتنزل السرعه 20 
و البنزين بيزود 20 ل 200 
الماتور بيزود السرعه ب 1 كم فى الساعه و يقلل 1 كم فى الساعه
الخليط بيبدأ ب الكهرابء تحت 50 و بعد كدا يقلب على البنزين 
المصنع بقا بيعمل عربيات بالنبسه الى المجرك الى تختاره
*/

package com.mycompany.fawrytask1;

import com.mycompany.fawrytask1.Entity.Cars;
import factory.CarsFactory;

/**
 *
 * @author anegm
 */
public class Fawrytask1 {

    public static void main(String[] args) {
        
       Cars cargas = CarsFactory.createCar("gas");
       Cars carelec=CarsFactory.createCar("electric");
       Cars careHYB=CarsFactory.createCar("hybrid");
       ////////////////////////////////
       cargas.start();
       cargas.accelerate();
       cargas.accelerate();
       cargas.accelerate();
       cargas.accelerate();
       
       cargas.brake();
       cargas.brake();
       
       cargas.stop();
       
       cargas.brake();
       cargas.brake();
       
       cargas.stop();
       
        System.out.println("///////////////////////");
       ///////////////////

       carelec.start();
       
       carelec.accelerate();
       carelec.accelerate();
       
       carelec.brake();
       
       carelec.stop();
       
       carelec.brake();
       
       carelec.stop();
       
       ////////////////////////////
       System.out.println("///////////////////////");
       
       careHYB.start();
       
       careHYB.accelerate();
       
       careHYB.stop();
       
       careHYB.accelerate();
       careHYB.accelerate();
       careHYB.accelerate();
       careHYB.accelerate();
       careHYB.accelerate();
       careHYB.accelerate();
       
       careHYB.stop();
       
       careHYB.brake();
       careHYB.brake();
       careHYB.brake();
       careHYB.brake();
       careHYB.brake();
       careHYB.brake();
       careHYB.brake();
       
       careHYB.stop();
       
    }
}
