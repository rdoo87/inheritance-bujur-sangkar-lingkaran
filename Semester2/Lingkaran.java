package Semester2;
class Lingkaran extends bidangDuaDimensi {
    private double jariJari;
            
    public Lingkaran (String nama, double jariJari){
         super(nama);
         this.jariJari = jariJari;
     }
     
    public double luas(){
    return Math.PI * jariJari * jariJari;
    } 
}
