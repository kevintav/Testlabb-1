public class DMSConversion {
    public static double dmsToDecimalSeconds(int degrees, int minutes, int seconds) {
        return degrees + minutes / 60.0 + seconds / 3600.0;
    }

    public static int[] decimalToDMS(double d) {
        int deg = (int) d;
        int min = (int) ((d - deg) * 60);
        int sec = (int) Math.round((((d - deg) * 60) - min) * 60);
        return new int[]{deg, min, sec};
    }
}
