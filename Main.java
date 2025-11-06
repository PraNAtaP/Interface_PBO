public class Main {
    public static void main(String[] args) {
        Kipas kipas = new Kipas("Angin", 250000.0, "Putih", "Miyako");
        TV tv = new TV("LED", 10, 3500000.0, "Hitam", "Samsung");
        Kulkas kulkas = new Kulkas(2, 5000000.0, "Silver", "LG");
        SmartFridge smartFridge = new SmartFridge(20, 2, 8000000.0, "Stainless Steel", "Polytron");

        System.out.println(kipas.getInfo());
        System.out.println(tv.getInfo());
        System.out.println(kulkas.getInfo());
        System.out.println(smartFridge.getInfo());

        tv.naikkanVolume(5);
        System.out.println("Volume TV setelah dinaikkan: " + tv.getVolume());

        smartFridge.turunkanVolume(3);
        System.out.println("Volume SmartFridge setelah diturunkan: " + smartFridge.getVolume());
    }
}