package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import vo.ArtistaVo;

public class ArtistaDao {


    //Listar artistas (SELECT)
    public List<ArtistaVo> listarArtistas(Connection conexion) {
        //Define la consulta sobre la tabla artista:
        String consulta = "SELECT ArtistId, Name FROM artist";

        //crea el arraylist que almacenará el resultado de la SELECT
        List<ArtistaVo> artistas = new ArrayList<>();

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
                int artistId = resultado.getInt("artistId");
                String name = resultado.getString("name");

                ArtistaVo art = new ArtistaVo(artistId, name);
                artistas.add(art);//se añade el artista a la lista
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return artistas;
    }

    //Añadir un nuevo artista (INSERT) - CON generated keys
    public ArtistaVo anadirArtista(Connection conexion, String nombre) {

        String insert = "INSERT into Artist (Name) values (?)";

        try (PreparedStatement stmt = conexion.prepareStatement(insert, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, nombre);

            if (stmt.executeUpdate() > 0) {
                try (ResultSet res = stmt.getGeneratedKeys()) {
                    if (res.next()) {
                        int artistId = res.getInt(1);
                        return new ArtistaVo(artistId, nombre);

                    }

                } catch (Exception e) {
                    // TODO: handle exception
                }

            }
            return null;

        } catch (Exception e) {
            // TODO: handle exception
            return null;
        }

    }

    //UPDATE MODIFICAR NOMBRE ARTISTA
    public boolean modificarNombreArtista(Connection conexion, ArtistaVo artista) {
        String update = "UPDATE artist set name = ? where ArtistId = ? ";

        try (PreparedStatement stmt = conexion.prepareStatement(update)) {
            //se asignan los valores al update (sentencia preparada)

            stmt.setString(1, artista.getNombre());
            stmt.setInt(2, artista.getId());

            //la sentencia UPDATE se ejecuta con executeUpdate
            return stmt.executeUpdate() > 0 ? true : false;

        } catch (Exception e) {
            // TODO: handle exception
        }
        return false;
    }

    public boolean eliminarArtista(Connection conex, String artista) {
        String consulta = "DELETE from artist where name like ?";

        try (PreparedStatement stmt = conex.prepareStatement(consulta)) {
            stmt.setString(1, artista);

            return stmt.executeUpdate() > 0 ? true : false;

        } catch (Exception e) {
            // TODO: handle exception
        }
        return false;
    }

}
