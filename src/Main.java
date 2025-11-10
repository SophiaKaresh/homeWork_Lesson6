import java.util.ArrayList;
import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        //vytvoření pole s 5ti produkty
        int[] stockLevels = {20, 50, 100, 250, 500}; //vložení 5ti hodnot do pole

        //výpis počtu kusů každého produktu s jeho pozicí v poli
        for (int i = 0; i < stockLevels.length; i++) {
            System.out.println("Produkt " + (i + 1) + " má " + stockLevels[i] + " kusů skladem.");
        }


        //výpočet celkového počtu kusů na skladě
        int totalStock = 0;
        for (int i = 0; i < stockLevels.length; i++) {
            totalStock += stockLevels[i];
        }
        System.out.println("\nCelkový počet kusů na skladě je: " + totalStock);

        //vytvoření Arraylistu s 5ti produkty
        ArrayList<String> productNames = new ArrayList<>();
        productNames.add("Laptop");
        productNames.add("Telefon");
        productNames.add("Monitor");
        productNames.add("Klávesnice");
        productNames.add("Myš");

        //přidání dalšího produktu do seznamu
        productNames.add("Sluchátka");

        //výpis všech názvů produktů spolu s pozicí v seznamu
        for (int i = 0; i < productNames.size(); i++) {
            System.out.println("\nProdukt na pozici " + (i + 1) + " je: " + productNames.get(i));
        }

        //nalezení Monitoru v seznamu a následné odstranění + výpis aktuálního seznamu produktů
        if (productNames.contains("Monitor")) {
            productNames.remove("Monitor");
        } else {
            System.out.println("\nProdukt 'Monitor' nebyl nalezen");
        }

        System.out.println("\n\nAktuální seznam produktů po odstranění je:");
        for (int i = 0; i < productNames.size(); i++) {
            System.out.println("\nProdukt na pozici " + (i + 1) + " je " + productNames.get(i));
        }

        //nalezení produktu
        findProduct(productNames,"Telefon");

        //aktualizace skladu - klávesnice na 17ks
        updateStock(stockLevels,3,17);


        //umožnění zadavateli zadat jméno produktu
        Scanner scanner = new Scanner(System.in);
        System.out.println("\nZadej název produktu: ");
        String userInput = scanner.nextLine();

        //zjištění dostupnosti dle uživatelského inputu
        checkAvailability(productNames, stockLevels,userInput);
    }

    //metoda pro nalezení projektu - název produktu jako parametr a výpis na které pozici se nachází
    public static void findProduct(ArrayList<String> productNames, String productName){
        int index = productNames.indexOf(productName);
        if (index != -1){
            System.out.println("\nProdukt -- " + productName + " -- je na pozici " + (index + 1));
        } else {
            System.out.println("\nProdukt -- " + productName + " -- není v seznamu produktů." );
        }
    }

    // metoda pro aktualizaci počtu kusů na skladě
    public static void updateStock(int[] stockLevels, int index, int newStock){
        if (index >=0 && index < stockLevels.length){
            stockLevels[index] = newStock;
            System.out.println("\nPočet kusů pro produkt na pozici " + (index + 1) +
                    " byl aktualizován na: " + newStock);
        } else {
            System.out.println("\nNeplatný index produktu.");
        }
    }

    //metoda pro zjištění uživatele, zda je produkt skladem
    public static void checkAvailability(ArrayList<String>productNames,int[]stockLevels, String productName){
        int index = productNames.indexOf(productName);
        if(index != -1){
            int quantity = stockLevels[index];
            if(quantity > 0){
                System.out.println("\nProdukt -- " + productName + " --- je skladem (" +
                        quantity + " ks).");
            } else {
                System.out.println("\nProdukt -- " + productName + " -- je momentálně vyprodán.");
            }
        } else {
            System.out.println("\nProdukt --" + productName + " -- nebyl nalezen." );
        }
    }
}