public class TeuersterGegenstand {
    public static int findeTeuersten(int[] tastaturen, int[] usbLaufwerke) {
        int max = tastaturen[0];
        for (int preis : tastaturen) {
            if (preis > max) {
                max = preis;
            }
        }
        for (int preis : usbLaufwerke) {
            if (preis > max) {
                max = preis;
            }
        }
        return max;
    }
}
