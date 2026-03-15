import java.util.Scanner;

public class MainStudent {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Masukkan jumlah siswa: ");
        int jumlahSiswa = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        Student[] siswa = new Student[jumlahSiswa];
        
        for (int i = 0; i < jumlahSiswa; i++) {
            System.out.println("Masukkan data siswa ke-" + (i+1) + ":");
            
            System.out.print("Nama: ");
            String nama = scanner.nextLine();
            
            System.out.print("Alamat: ");
            String alamat = scanner.nextLine();
            
            System.out.print("Umur: ");
            int umur = scanner.nextInt();
            
            System.out.print("Nilai Matematika: ");
            int math = scanner.nextInt();
            
            System.out.print("Nilai Sains: ");
            int science = scanner.nextInt();
            
            System.out.print("Nilai Bahasa Inggris: ");
            int english = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            siswa[i] = new Student(nama, alamat, umur, math, science, english);
            
            System.out.println("===================");
            siswa[i].displayMessage();
            System.out.println("===================");
        }
        
        Student.jumlahObjek();
        
        scanner.close();
    }
}
