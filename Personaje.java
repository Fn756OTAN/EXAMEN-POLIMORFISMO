

public class Personaje {
    private String nombre; 
    private String sexo;
    private String raza;


public Personaje(String nombre, String raza, String sexo ){
    this.nombre = nombre;
    this.raza = raza;
    this.sexo = sexo;
}   

public void nombrePes(){
    System.out.println("Nombre: " + nombre);
}

public void sexoPes(){
    System.out.println("El sexo es: " + sexo);
}

public void razaPes(){
    System.out.println("La raza es: " + raza);
}

public void roll(){
    System.out.println("El personaje esta haciendo su accion especial " );
}
}
