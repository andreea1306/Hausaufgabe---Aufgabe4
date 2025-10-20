public class Main {
    public static void main(String[] args) {
        int[] tastaturen = {40, 35, 70, 15, 45};
        int[] usbLaufwerke = {20, 15, 40, 15};
        int budget = 60;

        System.out.println("1. Billigste Tastatur: " + BilligsteTastatur.findeBilligste(tastaturen));
        System.out.println("2. Teuerster Gegenstand: " + TeuersterGegenstand.findeTeuersten(tastaturen, usbLaufwerke));
    }
}
