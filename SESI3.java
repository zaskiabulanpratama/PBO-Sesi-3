import javax.swing.JOptionPane;

public class NilaiMahasiswaGUI {
    public static void main(String[] args) {

        int jumlah = Integer.parseInt(
            JOptionPane.showInputDialog("Masukkan jumlah mahasiswa:")
        );

        String hasil = "";
        int total = 0;

        int lulus = 0, tidakLulus = 0;
        int A = 0, B = 0, C = 0, D = 0, E = 0;

        String listLulus = "", listTidak = "";

        for (int i = 0; i < jumlah; i++) {

            String nim = JOptionPane.showInputDialog("NIM:");
            String nama = JOptionPane.showInputDialog("Nama:");
            int nilai = Integer.parseInt(
                JOptionPane.showInputDialog("Nilai:")
            );

            String grade = "";

            if (nilai >= 80 && nilai <= 100) {
                grade = "A"; A++; lulus++; listLulus += nama + ", ";
            } else if (nilai >= 70) {
                grade = "B"; B++; lulus++; listLulus += nama + ", ";
            } else if (nilai >= 60) {
                grade = "C"; C++; lulus++; listLulus += nama + ", ";
            } else if (nilai >= 50) {
                grade = "D"; D++; tidakLulus++; listTidak += nama + ", ";
            } else if (nilai >= 0) {
                grade = "E"; E++; tidakLulus++; listTidak += nama + ", ";
            } else {
                grade = "Input salah";
            }

            total += nilai;

            hasil += "NIM : " + nim + "\n";
            hasil += "Nama : " + nama + "\n";
            hasil += "Nilai : " + nilai + "\n";
            hasil += "Grade : " + grade + "\n";
            hasil += "=================================\n";
        }

        double rata = (double) total / jumlah;

        hasil += "\nJumlah Mahasiswa : " + jumlah + "\n";
        hasil += "Jumlah Lulus : " + lulus + " yaitu " + listLulus + "\n";
        hasil += "Jumlah Tidak Lulus : " + tidakLulus + " yaitu " + listTidak + "\n";
        hasil += "Jumlah A : " + A + "\n";
        hasil += "Jumlah B : " + B + "\n";
        hasil += "Jumlah C : " + C + "\n";
        hasil += "Jumlah D : " + D + "\n";
        hasil += "Jumlah E : " + E + "\n";
        hasil += "Rata-rata : " + rata;

        JOptionPane.showMessageDialog(null, hasil);
    }
}
