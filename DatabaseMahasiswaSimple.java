import java.util.Scanner;

class Node {
    String nim, nama, jurusan;
    Node next;
    
    Node(String nim, String nama, String jurusan) {
        this.nim = nim;
        this.nama = nama;
        this.jurusan = jurusan;
        this.next = null;
    }
}

public class DatabaseMahasiswaSimple {
    private Node head = null;
    private int size = 0;
    private final int MAX_SIZE = 5;
    private Scanner sc = new Scanner(System.in);
    
    private boolean validasiInput(String input, String tipe, int maxLength) {
        if (input == null || input.trim().isEmpty() || input.length() > maxLength) {
            System.out.println(tipe + " tidak valid! Maksimal " + maxLength + " karakter.");
            return false;
        }
        
        if (tipe.equals("NIM")) {
            for (char c : input.toCharArray()) {
                if (!Character.isDigit(c)) {
                    System.out.println("NIM harus berisi angka saja!");
                    return false;
                }
            }
        }
        return true;
    }
    
    private void tambahData() {
        if (size >= MAX_SIZE) {
            System.out.println("Database penuh! Maksimal " + MAX_SIZE + " data.");
            return;
        }
        
        System.out.println("\nTAMBAH DATA MAHASISWA");
        
        String nim;
        do {
            System.out.print("NIM (10 digit): ");
            nim = sc.nextLine();
        } while (!validasiInput(nim, "NIM", 10));
        
        String nama;
        do {
            System.out.print("Nama: ");
            nama = sc.nextLine();
        } while (!validasiInput(nama, "Nama", 30));
        
        String jurusan;
        do {
            System.out.print("Jurusan: ");
            jurusan = sc.nextLine();
        } while (!validasiInput(jurusan, "Jurusan", 50));
        
        Node newNode = new Node(nim, nama, jurusan);
        newNode.next = head;
        head = newNode;
        size++;
        
        System.out.println("Data berhasil ditambahkan!");
    }
    
    private void tampilkanData() {
        if (head == null) {
            System.out.println("\nDatabase kosong!");
            return;
        }
        
        Node[] arr = new Node[size];
        Node current = head;
        
        for (int i = 0; i < size; i++) {
            arr[i] = current;
            current = current.next;
        }
        
        for (int i = 0; i < size - 1; i++) {
            for (int j = 0; j < size - i - 1; j++) {
                if (arr[j].nim.compareTo(arr[j + 1].nim) > 0) {
                    Node temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        
        System.out.println("\nDAFTAR MAHASISWA (Urut NIM):");
        System.out.println("============================================================");
        System.out.printf("%-12s %-25s %-30s\n", "NIM", "NAMA", "JURUSAN");
        System.out.println("============================================================");
        
        for (Node node : arr) {
            System.out.printf("%-12s %-25s %-30s\n", node.nim, node.nama, node.jurusan);
        }
        System.out.println("Total: " + size + " data\n");
    }
    
    private void hapusSemuaData() {
        if (head == null) {
            System.out.println("\nDatabase sudah kosong!");
            return;
        }
        
        head = null;
        System.out.println("\n" + size + " data berhasil dihapus!");
        size = 0;
    }
    
    public void jalankan() {
        System.out.println("PROGRAM DATABASE MAHASISWA");
        System.out.println("==========================\n");
        
        while (true) {
            System.out.println("Menu:");
            System.out.println("1. Tambah Data");
            System.out.println("2. Tampilkan Data");
            System.out.println("3. Hapus Semua Data");
            System.out.println("4. Keluar");
            System.out.print("Pilih: ");
            
            int pilihan;
            try {
                pilihan = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Input tidak valid!\n");
                continue;
            }
            
            switch (pilihan) {
                case 1: tambahData(); break;
                case 2: tampilkanData(); break;
                case 3: hapusSemuaData(); break;
                case 4: 
                    System.out.println("Program selesai.");
                    return;
                default: 
                    System.out.println("Pilihan tidak valid!");
            }
            System.out.println();
        }
    }
    
    public static void main(String[] args) {
        DatabaseMahasiswaSimple program = new DatabaseMahasiswaSimple();
        program.jalankan();
    }
}