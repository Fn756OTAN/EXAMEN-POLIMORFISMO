import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char selecM;
        System.out.println("Ingrese el nombre del personaje");
        String nombre = sc.nextLine();
        System.out.println("Ingrese la raza del personaje");
        String raza = sc.nextLine();
        System.out.println("Ingrese el sexo del personaje");
        String sexo = sc.nextLine();
        System.out.println("Ingrese que personaje quiere elegir");
        System.out.println(" 1 para piedra 2 para Fuego 3 para Agua");
    
        Integer opc = sc.nextInt();

        Personaje per;
        
        switch (opc) {
            case 1: 
                String piedra = "Molino de piedra";
                per = new Avatar(nombre, raza, sexo, piedra);
                break;
                case 2: 
                String bola = "Bola de fuego";
                per = new Fuego(nombre, raza, sexo, bola);
                break;
                case 3: 
                String muro = "Molino de piedra";
                per = new Agua(nombre, raza, sexo, muro);
                break;
            default:
                throw new AssertionError();
        }

        per.nombrePes();
        per.sexoPes();
        per.razaPes();
        per.roll();
    }
}

