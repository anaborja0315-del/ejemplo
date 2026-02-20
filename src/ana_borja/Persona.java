/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ana_borja;

/**
 *
 * @author HP
 */
public class Persona {
    private String nombre;
    private String apellido;
    private int edad;
    private double estatura;
    private char sexo;

    public Persona(String nombre, String apellido, int edad, double estatura, char sexo) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.estatura = estatura;
        this.sexo = sexo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public double getEstatura() {
        return estatura;
    }

    public void setEstatura(double estatura) {
        this.estatura = estatura;
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }
    
    public static void main(String[] args) {
        Persona persona1 = new Persona("Ana", "Borja", 17, 1.50, 'F');
        
        System.out.println(persona1.getNombre());
        persona1.setNombre("will");
        
        System.out.println(persona1.getNombre());
        System.out.println("");
        
    }
    
    
    
}
