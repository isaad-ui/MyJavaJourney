public class measuremnt {
    final String[] SI_UNITS = {"s","m","kg","A", "k"};
    final String[] IMPERIAL_UNITS = {"ft","ib","F"} ;

    final double ft2m = 0.3048;
    final double ib2kg = 0.4536;
    String node;
    double value;
    String unit;

    boolean isSI(String unit){
        for (String u : SI_UNITS) {
            if (u.equals(unit)){
                return true;
            }
        }
        return false;
    }

}
