public class Tiket { 
 private String namaPenumpang = "Anonim"; 
 private String tujuan = "Jakarta"; 
 private int jarakTempuh = 750; 
 private double hargaTiket = 250000;
    
 public void pesan() {}

 public void pesan(String n, String t) { 
    this.namaPenumpang = n; 
    this.tujuan = t; 
    this.jarakTempuh = 90; this.hargaTiket = 55000; 
 } 

 public void pesan(String n, String t, int j, double h) { 
    this.namaPenumpang = n; 
    this.tujuan = t; 
    this.jarakTempuh = j; this.hargaTiket = h; 
 } 

//ditambahkannya method overload yang menerima parameter nama penumpang dan jarak tempouh
 public void pesan(String n, int j) {
    this.namaPenumpang = n; 
    this.jarakTempuh = j;
 }

//ditambahkannya method overlaod yang menerima parameter jarak tempuh dan nama penumpang (tapi beda urutan)
 public void pesan(int j, String n) {
    this.namaPenumpang = n; 
    this.jarakTempuh = j;
 }
 
 public void tampil() { 
    System.out.println("Nama Penumpang: " + this.namaPenumpang); 
    System.out.println("Tujuan: " + this.tujuan); 
    System.out.println("Jarak Tempuh: " + this.jarakTempuh); 
    System.out.println("Harga Tiket: " + this.hargaTiket); 
    System.out.println("--------------------"); 
 } 
}