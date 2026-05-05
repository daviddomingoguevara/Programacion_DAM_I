public class Valkiria extends Personaje{

    public Valkiria(String nombre, int nivel) {
        super(nombre, nivel, 75);
    }

    @Override
    public void habilidadEspecial() {
        // TODO Auto-generated method stub
        System.out.println("Habilidad Especial: La valkiria golpea con un 50% más de rango con su hacha");     
    }

    @Override
    public void vidaTotal(){
        System.out.println("La valkiria tiene "+vida+ " de vida");
    }

    

    @Override
    public String toString() {
        return "Valkiria [nombre=" + nombre + ", nivel=" + nivel + "]";
    }

}
