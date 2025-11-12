import java.util.ArrayList;
import java.util.Scanner;

public class Buku {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> buku = new ArrayList<>();

        while(true) {
            System.out.println("\n1. Tambah Buku\n2. Lihat Buku\n3. Keluar");
            System.out.print("Pilih: ");
            int p = sc.nextInt(); sc.nextLine();

            if(p == 1) {
                System.out.print("Judul buku: ");
                buku.add(sc.nextLine());
            } else if(p == 2) {
                System.out.println("Daftar Buku:");
                for(int i=0;i<buku.size();i++)
                    System.out.println((i+1)+". "+buku.get(i));
            } else break;
        }
        sc.close();
    }
}
