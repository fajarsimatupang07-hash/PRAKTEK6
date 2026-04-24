public class MainHub {
    public static void main(String[] args) {
        // Instansiasi dan Simpan dalam wadah SmartDevice (Upcasting)
        SmartDevice lampu = new SmartLamp("192.168.1.10");

        // Panggil method turnOn()
        lampu.turnOn();

        // Proses Downcasting agar bisa mengakses method connectWifi()
        // Downcasting mengubah tipe referensi lampu (SmartDevice) kembali ke tipe aslinya (SmartLamp) agar method spesifik interface Connectable bisa dipanggil.
        ((SmartLamp) lampu).connectWifi();
    }
}
