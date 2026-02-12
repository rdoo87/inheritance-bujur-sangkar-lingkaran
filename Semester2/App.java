
package Semester2;
public class App {
    public static void main(String[] args) {
        
        BujurSangkar a = new BujurSangkar ("Bujur Sangkar",4);
        a.info();
        System.out.println("Luas = " + a.luas());
        
        Lingkaran b = new Lingkaran ("Lingkaran", 3);
        b.info();
        System.out.println("Luas = " + b.luas());
    }
}
