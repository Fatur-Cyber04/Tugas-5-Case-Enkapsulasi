import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== SIMULASI SISTEM KAMPUS ===");
        
        System.out.println("\n[ Input Data Dosen ]");
        System.out.print("Masukkan Nama Dosen: ");
        String teacherName = scanner.nextLine();
        System.out.print("Masukkan Alamat Dosen: ");
        String teacherAddress = scanner.nextLine();
        
        Teacher teacher = new Teacher(teacherName, teacherAddress);
        System.out.println("Dibuat: " + teacher.toString());

        System.out.print("Berapa mata kuliah yang ingin ditambahkan untuk Dosen ini? ");
        int tCoursesCount = scanner.nextInt();
        scanner.nextLine(); 

        for (int i = 0; i < tCoursesCount; i++) {
            System.out.print("Masukkan nama mata kuliah ke-" + (i + 1) + ": ");
            String tCourse = scanner.nextLine();
            if (teacher.addCourse(tCourse)) {
                System.out.println("-> Berhasil menambahkan " + tCourse);
            } else {
                System.out.println("-> Gagal! Mata kuliah " + tCourse + " sudah ada.");
            }
        }

        System.out.println("\n[ Input Data Mahasiswa ]");
        System.out.print("Masukkan Nama Mahasiswa: ");
        String studentName = scanner.nextLine();
        System.out.print("Masukkan Alamat Mahasiswa: ");
        String studentAddress = scanner.nextLine();

        Student student = new Student(studentName, studentAddress);
        System.out.println("Dibuat: " + student.toString());

        System.out.print("Berapa nilai mata kuliah yang ingin diinput? ");
        int sCoursesCount = scanner.nextInt();
        scanner.nextLine(); 

        for (int i = 0; i < sCoursesCount; i++) {
            System.out.print("Nama mata kuliah ke-" + (i + 1) + ": ");
            String sCourse = scanner.nextLine();
            System.out.print("Nilai untuk " + sCourse + ": ");
            int grade = scanner.nextInt();
            scanner.nextLine(); 
            
            student.addCourseGrade(sCourse, grade);
        }

        System.out.println("\n=== HASIL REKAPITULASI ===");
        System.out.println(teacher.toString());
        
        System.out.println(student.toString());
        student.printGrades();
        System.out.println("Rata-rata Nilai: " + student.getAverageGrade());

        scanner.close();
    }
}