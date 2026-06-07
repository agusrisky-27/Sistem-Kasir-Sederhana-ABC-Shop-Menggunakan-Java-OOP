/* 
=======================================================
 ANALISA SOAL (Jawaban nomor 2 poin a dalam bentuk komentar)
=======================================================
Kasus: Vanesa berbelanja di aplikasi ABC Shop.

KEBUTUHAN SISTEM:
1. Registrasi user agar dapat bertransaksi.
2. User menginput jumlah barang, nama barang, harga dan jumlah item.
3. Biaya ongkir = Rp 5.000 per 2 km sesuai input jarak.
4. Total belanja + ongkir lalu diberikan diskon bertingkat:
      > 100.000 → diskon 1%
      > 300.000 → diskon 2%
      > 1.000.000 → diskon 4%
5. Setelah diskon → dikenakan PPN 11%.
6. User memilih metode pembayaran: Virtual Account atau Gopay.

IDENTIFIKASI OOP:
- Class     : User, Customer, Item, Shipping, Cart, Payment
- Object    : Dibuat di Main
- Interface : PaymentMethod
- Abstract  : Class User
- Static    : PPN
- Final     : namaToko

=======================================================
*/

import java.util.Scanner;

interface PaymentMethod {
    void pay(double total);
}

abstract class User {
    String nama;
    String alamat;
    public User(String nama, String alamat) {
        this.nama = nama;
        this.alamat = alamat;
    }
    abstract void registrasi();
}

class Customer extends User {
    public Customer(String nama, String alamat) {
        super(nama, alamat);
    }
    @Override
    public void registrasi() {
        System.out.println("Registrasi berhasil untuk: " + nama + ", alamat: " + alamat);
    }
}

class Item {
    String namaBarang;
    double harga;
    public Item(String namaBarang, double harga) {
        this.namaBarang = namaBarang;
        this.harga = harga;
    }
}

class Shipping {
    private double jarakKm;
    private final int biayaPer2km = 5000;
    public Shipping(double jarakKm) {
        this.jarakKm = jarakKm;
    }
    public double hitungOngkir() {
        return (Math.ceil(jarakKm / 2)) * biayaPer2km;
    }
}

class Cart {
    private double totalBelanja = 0;
    public void tambahItem(Item item, int jumlah) {
        totalBelanja += item.harga * jumlah;
    }
    public double getTotalBelanja() {
        return totalBelanja;
    }
}

class Payment {
    static final double PPN = 0.11;
    public final String namaToko = "ABC Shop";
    public double hitungDiskon(double total) {
        if (total > 1_000_000) return total * 0.04;
        else if (total > 300_000) return total * 0.02;
        else if (total > 100_000) return total * 0.01;
        return 0;
    }
    public double hitungPPN(double total) {
        return total * PPN;
    }
}

class VirtualAccount implements PaymentMethod {
    @Override
    public void pay(double total) {
        System.out.println("Pembayaran melalui Virtual Account berhasil sebesar Rp " + total);
    }
}

class Gopay implements PaymentMethod {
    @Override
    public void pay(double total) {
        System.out.println("Pembayaran melalui Gopay berhasil sebesar Rp " + total);
    }
}

public class BB244_240040110 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Input data customer
        System.out.print("Masukkan nama customer: ");
        String nama = input.nextLine();
        System.out.print("Masukkan alamat customer: ");
        String alamat = input.nextLine();
        Customer user = new Customer(nama, alamat);
        user.registrasi();

        // Input jarak
        System.out.print("Masukkan jarak ke toko (km): ");
        double jarak = input.nextDouble();

        Shipping shipping = new Shipping(jarak);
        double ongkir = shipping.hitungOngkir();

        Cart cart = new Cart();

        // Input item
        System.out.print("Masukkan total item yang ingin dibeli: ");
        int totalItem = input.nextInt();
        input.nextLine(); // buffer enter

        for (int i = 1; i <= totalItem; i++) {
            System.out.println("\n=== Input Barang ke-" + i + " ===");
            System.out.print("Nama barang: ");
            String namaBarang = input.nextLine();
            System.out.print("Harga barang: ");
            double hargaBarang = input.nextDouble();
            System.out.print("Jumlah dibeli: ");
            int jumlah = input.nextInt();
            input.nextLine(); // buffer

            cart.tambahItem(new Item(namaBarang, hargaBarang), jumlah);
        }

        double totalBelanja = cart.getTotalBelanja();
        Payment pembayaran = new Payment();
        double diskon = pembayaran.hitungDiskon(totalBelanja);
        double totalSetelahDiskon = totalBelanja + ongkir - diskon;
        double ppn = pembayaran.hitungPPN(totalSetelahDiskon);
        double totalBayar = totalSetelahDiskon + ppn;

        // Output hasil
        System.out.println("\n===== STRUK PEMBELIAN " + pembayaran.namaToko + " =====");
        System.out.println("Nama Customer    : " + nama);
        System.out.println("Total Belanja    : Rp " + totalBelanja);
        System.out.println("Ongkos Kirim     : Rp " + ongkir);
        System.out.println("Diskon           : Rp " + diskon);
        System.out.println("PPN 11%          : Rp " + ppn);
        System.out.println("TOTAL BAYAR      : Rp " + totalBayar);

        // Pilih metode pembayaran
        System.out.print("\nPilih metode pembayaran (1 = VA / 2 = Gopay): ");
        int pilih = input.nextInt();
        PaymentMethod metode = (pilih == 1) ? new VirtualAccount() : new Gopay();
        metode.pay(totalBayar);

        input.close();
    }
}
