public class Avatar  extends Personaje{
    private String piedra = "Crear Molino de piedra ";


public Avatar(String nombre, String raza, String sexo, String piedra){
    super(nombre, raza, sexo);
    this.piedra = piedra;
}

@Override

public void  roll(){
    System.out.println("El personaje esta haciendo su accion especial " + " El personaje hace: " + piedra);
}


}
