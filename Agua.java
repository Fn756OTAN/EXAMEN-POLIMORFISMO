public class Agua extends Personaje {
    private String muro = "muro de agua";


public Agua(String nombre, String sexo, String raza, String muro){
    super(nombre, raza, sexo);
    this.muro = muro;
}

@Override

public void roll(){
    System.out.println("El personaje esta haciendo su accion especial " + " El personaje hace: " + muro);
}
}
