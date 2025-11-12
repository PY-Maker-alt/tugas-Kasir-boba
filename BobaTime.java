import java.util.Scanner;

public class BobaTime {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int duit = 100000;
        int harga = 20000;
        double diskon = 0;

        System.out.println("=== SELAMAT DATANG DI TOKO BOBA TIME ===");
        System.out.println("Menu Boba Hari Ini:");
        System.out.println("1. Brown Sugar Boba");
        System.out.println("2. Matcha Latte Boba");
        System.out.println("3. Taro Milk Boba");
        System.out.println("4. Thai Tea Boba");
        System.out.println("");

        System.out.print("Masukkan nomor minuman yang ingin dibeli: ");
        String pilihan = input.nextLine();

        String minuman = "";
        switch (pilihan) {
            case "1":
                minuman = "Brown Sugar Boba";
                break;
            case "2":
                minuman = "Matcha Latte Boba";
                break;
            case "3":
                minuman = "Taro Milk Boba";
                break;
            case "4":
                minuman = "Thai Tea Boba";
                break;
            default:
                System.out.println("Pilihan tidak valid!");
                return;
        }

        System.out.print("Masukkan jumlah gelas yang ingin dibeli: ");
        int jumlah = input.nextInt();
        input.nextLine();

        // Hitung diskon
        if (jumlah >= 5) {
            diskon = 0.10; // 10%
        } else if (jumlah >= 1) {
            diskon = 0.05; // 5%
        }

        double total = harga * jumlah;
        double totalDiskon = total * diskon;
        double totalBayar = total - totalDiskon;

        System.out.print("Masukkan nama Anda: ");
        String nama = input.nextLine();

        System.out.println("Metode pembayaran:");
        System.out.println("cash, debit, e-Wallet, credit");
        String metode = input.nextLine();

        System.out.println("\n=== STRUK PEMBELIAN BOBA TIME ===");
        System.out.println("Nama pelanggan : " + nama);
        System.out.println("Minuman yang dibeli : " + minuman);
        System.out.println("Jumlah gelas : " + jumlah);
        System.out.println("Harga per gelas : Rp" + harga);
        System.out.println("Diskon : " + (diskon * 100) + "%");
        System.out.println("Total harga sebelum diskon : Rp" + total);
        System.out.println("Total diskon : Rp" + totalDiskon);
        System.out.println("Total bayar : Rp" + totalBayar);
        System.out.println("Sisa uang anda : Rp" + (duit - totalBayar));
        System.out.println("Metode pembayaran : " + metode);
        System.out.println("===============================");
        System.out.println("Terima kasih telah membeli di BOBA TIME!");
    }
}
