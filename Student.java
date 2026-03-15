public class Student {
    private String name;
    private String address;
    private int age;
    private double mathGrade;
    private double englishGrade;
    private double scienceGrade;
    private static int jumlahObjek = 0;
    
    public Student(){
        name = "";
        address = "";
        age = 0;
        jumlahObjek++;
    }
    public Student(String n, String a, int ag) {
        name = n;
        address = a;
        age = ag;
        jumlahObjek++;
    }
    public Student(String name, String address, int age, int math, int science, int english) {
        this.name = name;
        this.address = address;
        this.age = age;
        this.mathGrade = math;
        this.scienceGrade = science;
        this.englishGrade = english;
        jumlahObjek++;
    }
    public void setName(String n){
        name = n;
    }
    public void setAddress(String a){
        address = a;
    }
    public void setAge(int ag){
        age = ag;
    }
    public void setMath(int math){
        mathGrade = math;
    }
    public void setEnglish(int english){
        englishGrade = english;
    }
    public void setScience(int science){
        scienceGrade = science;
    }
    private double getAverage(){
        double result = 0;
        result = (mathGrade+scienceGrade+englishGrade)/3;
        return result;
    }
    public boolean statusAkhir(){
        return getAverage() <= 60;
    }
    public void displayMessage(){
        System.out.println("Siswa dengan nama "+name);
        System.out.println("beralamat di "+address);
        System.out.println("berumur "+age);
        System.out.println("mempunyai nilai rata-rata "+getAverage());
        System.out.println("Status: " + (statusAkhir() ? "Remidi" : "Lolos"));
    }
    public static void jumlahObjek(){
        System.out.println("Jumlah objek Student yang dibuat: " + jumlahObjek);
    }
}