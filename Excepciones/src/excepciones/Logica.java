package excepciones;

public class Logica {
  
    public static double divCero (int numEleg) {
        int denom = 0;
        return numEleg/denom;
    }
    
    public static Object objErr (Object object) {
        return object.toString();
    }
}
