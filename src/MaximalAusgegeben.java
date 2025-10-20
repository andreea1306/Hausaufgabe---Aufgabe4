public class MaximalAusgegeben {
    public static int berechneMaxSumme(int[] tastaturen, int[] usbLaufwerke, int budget) {
        int maxSumme = -1;
        for (int t : tastaturen) {
            for (int u : usbLaufwerke) {
                int summe = t + u;
                if (summe <= budget && summe > maxSumme) {
                    maxSumme = summe;
                }
            }
        }
        return maxSumme;
    }
}
