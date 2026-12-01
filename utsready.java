import java.util.Scanner;
public class utsready {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);

        String rincianpesanan = "";
        String keteranganHari = "";
        String Hari = "";
        int totalharga = 0;

        System.out.println("===========================");
        System.out.println("\tUISI CINEMA");
        System.out.println("===========================");

        System.out.print("Nama Pemesan : ");
        String namapemesan = in.nextLine();

        System.out.println("\n====== FILM HARI INI ======");
        System.out.println("1. Laskar Teknologi");
        System.out.println("2. Kode Rahasia");
        System.out.println("3. Jejak Algoritma");

        System.out.print("\nPilih film (1-3) : ");
        for (int i=1; i<=99; i++){
            int pilihan = in.nextInt();
            String namafilm = "";
            int hargatiket = 0;
            switch (pilihan){
                case 1:
                    namafilm = "Laskar Teknologi";
                    hargatiket = 40000;
                    break;
                case 2:
                    namafilm = "Kode Rahasia";
                    hargatiket = 40000;
                    break;
                case 3:
                    namafilm = "Jejak Algoritma";
                    hargatiket = 40000;
                    break;
                default:
                    System.out.println("Pilihan tidak valid, masukkan nomer (1-3)");
                    continue;
            }
            System.out.print("\nHari (Senin-Minggu) : ");
            String hari = in.nextLine();
            in.nextLine(); 
            int hargaTiket = 0;
            
            switch (hari.toLowerCase()){
                case "senin":
                case "selasa":
                case "rabu":
                case "kamis":
                case "jumat":
                    keteranganHari = "tarif hari kerja";
                    hargaTiket = 40000;
                    break;
                case "sabtu":
                case "minggu":
                    keteranganHari = "tarif akhir pekan";
                    hargaTiket = 50000;
                    break;
                default:
                   keteranganHari = "tarif normal";
                    hargatiket = 40000;
                    break;
            }

            System.out.print("\nJumlah tiket : ");
            int jumlahTiket = in.nextInt();
            in.nextLine();
            
            if (jumlahTiket > 6) {
                System.out.println("Maksimal 6 tiket per transaksi." );
             } else if (jumlahTiket <= 0) {
                System.out.println("Minimal pembelian 1 tiket.");
            } else {
                break;
            }
            
            System.out.print("\nKursi VIP? (yes/no) : ");
            String kursiVIP = in.nextLine();
            String jenisKursi = "";
            
            if  (kursiVIP.equals("yes"))
                jenisKursi = "yes";
                hargaTiket += 15000;
                System.out.println("[dialog kursi : VIP dipilih]");
            

            System.out.print("\nTambah Popcorn? (yes/no) : ");
            String tambahPopcorn = in.nextLine();
          
            System.out.print("\nTambah Minuman? (yes/no) : ");
            String tambahMinuman = in.nextLine();  
            
            System.out.print("\n---------------------------------\n");
            System.out.println("\tTIKET BIOSKOP");
            System.out.print("---------------------------------\n");
            System.out.println("Pemesan     : " + namapemesan);
            System.out.println("Film        : " + namafilm);
            System.out.println("Hari        : " + hari);
            System.out.println("Kursi       : " + kursiVIP);
            System.out.println("---------------------------------");
            System.out.println("Tiket       : " + jumlahTiket + " x Rp" + hargaTiket + " = Rp" + (jumlahTiket * hargaTiket));
            System.out.println("Diskon      : Rp" + 0);
            System.out.println("Popcorn     : " + tambahPopcorn);
            System.out.println("Minuman     : " + tambahMinuman);
            System.out.println("---------------------------------");    
            System.out.println("Total Bayar : Rp" + totalharga);
            System.out.println("Uang Bayar  : Rp" + 0);
            System.out.println("Kembalian   : Rp" + 0);
            System.out.println("---------------------------------");
            System.out.println("Selamat Menonton di UISI CINEMA!");

        }
    }
}



            
   

   