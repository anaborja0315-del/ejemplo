
package ana_borja;


public class Ana_borja {
   public Ana_borja(){
   }
   
   public static double eqLibras(double onzas){
   double libra = onzas/16;
   return libra;
   }
   
   public static double eqKilogramos(double onzas){
   double libra = onzas/16;
   double gramos = (libra * 453.59);
   double kilogramos = gramos /1000;
   return kilogramos;
   }
   
   public static double eqTonelada(double onzas){
   double libra = onzas/16;
   double gramos = (libra * 453.59);
   double kilogramos = gramos /1000;
   double tonelada = kilogramos /1000;
   return tonelada;
   }
    
}
