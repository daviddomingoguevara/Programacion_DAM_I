package dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import vo.AlumnoVo;

public class AlumnoDao {

    public List<AlumnoVo> obtenerAlumnos(Connection conexion) {
        //Define la consulta sobre la tabla alumno:
        String consulta = "SELECT dni, nombre, prApellido, sgApellido, bilingue FROM alumno";

        //crea el arraylist que almacenará el resultado de la SELECT
        List<AlumnoVo> alumnos = new ArrayList<>();

        //try con recursos --> se utiliza con clases que implementan autocloseable
        //se trata de una opción que cierra automáticamente los recursos abiertos,
        //cuando se finaliza el bloque
        try (Statement stmt = conexion.createStatement(); ResultSet resultado = stmt.executeQuery(consulta)) {

            //en el try se ha creado la sentencia y se ha ejecutado la query
            //si no se sale por el catch, es que ha ido bien, queda recorrer los resultados
            while (resultado.next()) {
                //next() se va desplazando por el conjunto de resultados que devuelve el 
                //servidor y que se ha almacenado en ResultSet
                //para obtener los datos se utilizan métodos get
                //obtenemos columna a columna
                String dni = resultado.getString("dni");
                String nombre = resultado.getString("nombre");
                String prApellido = resultado.getString("prApellido");
                String sgApellido = resultado.getString("sgApellido");
                char bilingue = resultado.getString("bilingue").charAt(0);

                AlumnoVo alum = new AlumnoVo(dni, nombre, prApellido, sgApellido, bilingue);
                alumnos.add(alum);//se añade el alumno a la lista
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return alumnos;
    }

    

}
