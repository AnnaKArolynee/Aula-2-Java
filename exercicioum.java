public class exercicioum {
    
    public static double calcularHipotenusa(double a, double b){
        return  Math.sqrt(a*a + b*b);
    }
    public static void main(String[] args) {
        double a = 5;
        double b = 4;


        double hipotenusa = calcularHipotenusa(a, b);
        System.out.println("Hipotenusa: " + hipotenusa);
    }
}
