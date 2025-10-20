public class Main {
    public static void main(String[] args) {
        int[] tastaturen = {40, 35, 70, 15, 45};
        int[] usbLaufwerke = {20, 15, 40, 15};
        int budget = 60;

        System.out.println("1. Billigste Tastatur: " + BilligsteTastatur.findeBilligste(tastaturen));
        System.out.println("2. Teuerster Gegenstand: " + TeuersterGegenstand.findeTeuersten(tastaturen, usbLaufwerke));
        System.out.println("3. Teuerstes USB-Laufwerk, das Markus kaufen kann: " + TeuerstesUsbMitBudget.findeTeuerstesUsb(usbLaufwerke, budget));
        System.out.println("4. Maximal ausgegebener Betrag: " + MaximalAusgegeben.berechneMaxSumme(tastaturen, usbLaufwerke, budget));
    }
}
