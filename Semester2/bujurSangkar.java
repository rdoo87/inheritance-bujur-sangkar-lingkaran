package Semester2;

class BujurSangkar extends bidangDuaDimensi {
    private double sisi;
    
    public BujurSangkar(String nama, double sisi){
        super(nama);
        this.sisi=sisi;
    }
    public double luas(){
    return sisi * sisi;
    }
}
