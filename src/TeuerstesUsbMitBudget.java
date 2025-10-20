public class TeuerstesUsbMitBudget {
    public static int findeTeuerstesUsb(int[] usbLaufwerke, int budget) {
        int max = -1;
        for (int preis : usbLaufwerke) {
            if (preis <= budget && preis > max) {
                max = preis;
            }
        }
        return max;
    }
}
