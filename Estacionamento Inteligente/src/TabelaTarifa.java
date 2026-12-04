public class TabelaTarifa {
    private static final double TR_15MIN = 20.0;
    private static final double TR_30MIN = 40.0;
    private static final double TR_1h = 60.0;
    private static final double TR_AH = 100.0;
    
    public static double valorBase(int min) {
        if (min <= 15) {
            return TR_15MIN;
        } else if (min <= 30) {
            return TR_30MIN;
        } else if (min <= 60) {
            return TR_1h;
        } else {
            return TR_AH;
        }
    }
}
