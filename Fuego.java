public class Fuego extends Personaje {
    private String bola = "bola de fuego";


public Fuego(String nombre, String raza, String sexo, String bola){
    super(nombre, raza, sexo);
    this.bola = bola;
}    

@Override
public void roll(){
    System.out.println("El personaje esta haciendo su accion especial " + " el personaje hace su accion especial " + bola);
}
}
