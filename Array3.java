public class Array3 {
    public static void main(String[] args) {
        String[] namaHewan = {"Kucing","Anjing","Ikan","Kelinci","Bebek"};
        System.out.println("nama hewan lebih 4 huruf");
        for (int i = 0; i < namaHewan.length; i++) {
            if (namaHewan[i].length() > 4) {
                System.out.println(namaHewan[i]);
            }
        }
    }
}