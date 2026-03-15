public class Rasional{
    private int pembilang, penyebut;
    public Rasional(){
        pembilang=0;
        penyebut=0;
    }
    public Rasional(int pbl, int pyb){
        pembilang=pbl;
        penyebut=pyb;
    }
        //mengecek suatu bilangan adalah rasional atau bukan
    public boolean isRasional(){
        return (penyebut!= 0);
    }
        //menyederhanakan bilangan rasional
    public void Sederhana(){
        int temp, A, B;
        if (penyebut ==0){
            return;
        }
        A = (pembilang<penyebut) ? penyebut:pembilang;
        B = (pembilang<penyebut) ? pembilang:penyebut;

        for (; B != 0; ) {
        temp= A % B;
        A = B;
        B = temp;
        }
        pembilang /=A;
        penyebut /=A;
        if (penyebut < 0) {
            pembilang = -pembilang;
            penyebut = -penyebut;
        }
    }
    public double Cast(){
        return (penyebut==0.0) ? 0.0 : (double)pembilang / (double)penyebut;
    }
        //oprator >
    public boolean moreThan (Rasional A){
        return (pembilang * A.penyebut > penyebut * A.pembilang);
    }
        //operator <
    public boolean lessThan (Rasional A){
        return (pembilang * A.penyebut < penyebut * A.pembilang);
    }
        //operator <=
    public boolean lessThanOrEqual (Rasional A){
        return (pembilang * A.penyebut <= penyebut * A.pembilang);
    }
        //operator >=
    public boolean moreThanOrEqual (Rasional A){
        return (pembilang * A.penyebut >= penyebut * A.pembilang);
    }
        //operator Unary- ---> A = -A
    public void negasi(){
        pembilang = - pembilang;
    }
        //operator unary += \
    public void unaryPlus(Rasional A){
        pembilang = pembilang * A.penyebut + penyebut * A.pembilang;penyebut *=A.penyebut;
    }
    public void cetak(){
        System.out.println(pembilang + "/" + penyebut);
    }
    // Method untuk pengurangan
    public Rasional subtract(Rasional other) {
        int newPembilang = this.pembilang * other.penyebut - other.pembilang * this.penyebut;
        int newPenyebut = this.penyebut * other.penyebut;
        Rasional result = new Rasional(newPembilang, newPenyebut);
        result.Sederhana();
        return result;
    }
    // Method untuk perkalian
    public Rasional multiply(Rasional other) {
        int newPembilang = this.pembilang * other.pembilang;
        int newPenyebut = this.penyebut * other.penyebut;
        Rasional result = new Rasional(newPembilang, newPenyebut);
        result.Sederhana();
        return result;
    }
    // Method untuk pembagian
    public Rasional divide(Rasional other) {
        if (other.pembilang == 0) {
            throw new ArithmeticException("Division by zero");
        }
        int newPembilang = this.pembilang * other.penyebut;
        int newPenyebut = this.penyebut * other.pembilang;
        Rasional result = new Rasional(newPembilang, newPenyebut);
        result.Sederhana();
        return result;
    }
}