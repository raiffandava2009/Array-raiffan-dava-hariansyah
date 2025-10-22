public class Array2{
    public static void main(String[] args) {
        String[] mataPelajaran = {"Produktif RPL","Bahasa Indonesia","IPAS","Bahasa Jawa","Bahasa Inggris","Seni Budaya"};
        System.out.println("\n mapel kelas X RPL 5");
        
        for (int i = 0; i < mataPelajaran.length; i++) {
            System.out.println((i + 1) + ". " + mataPelajaran[i]);
        }
    }
}