public class SoalArray2 {
    public static void main(String[] args) {
        String[] pelajaran = {"Matematika", "Bahasa indonesia", "Bahasa Inggris", "IPA", "IPS", "PJOK"};
        System.out.println("Daftar Mata Pelajaran:");
        for (int i = 0; i < pelajaran.length; i++){
            System.out.println((i + 1) + "." + pelajaran[i]);
            
        }
    }
}
