package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import vo.AlbumVo;

public class AlbumDao {

    public List<AlbumVo> obtenerAlbumesPorArtista(Connection conexion, int artistId) {
        List<AlbumVo> lista = new ArrayList<>();

        String consulta = "SELECT AlbumId, Title, ArtistId FROM Album WHERE ArtistId = ?";

        try (PreparedStatement stmt = conexion.prepareStatement(consulta)) {
            stmt.setInt(1, artistId);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    AlbumVo album = new AlbumVo(
                            rs.getInt("AlbumId"),
                            rs.getString("Title"),
                            rs.getInt("ArtistId")
                    );
                    lista.add(album);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    public boolean anadirAlbumArtistaExistente(Connection conexion, int artistaid, String titulo) {
        String consulta = "INSERT INTO Album (Title, ArtistId) VALUES (?, ?)";

        try (PreparedStatement stmt = conexion.prepareStatement(consulta)) {
            stmt.setInt(1, artistaid);
            stmt.setString(2, titulo);

        } catch (Exception e) {
            // TODO: handle exception
        }
        return false;
    }

    //UPDATE MODIFICAR NOMBRE ALBUM
    public boolean modificarNombreAlbum(Connection conexion, String nombreInicial, String nombreRemplazo) {
        String update = "update artist ar set name = ? where name = ?";

        try (PreparedStatement stmt = conexion.prepareStatement(update)) {
            //se asignan los valores al update (sentencia preparada)

            stmt.setString(2, nombreInicial);
            stmt.setString(1, nombreRemplazo);

            //la sentencia UPDATE se ejecuta con executeUpdate
            return stmt.executeUpdate() > 0 ? true : false;

        } catch (Exception e) {
            // TODO: handle exception
        }
        return false;
    }

    //---------------------EJERCICIO 4----------------------
    public static void mostrarAlbumes(HashMap<Integer, List<AlbumVo>> cache,AlbumDao dao,Connection conex,int artistId) {

        List<AlbumVo> albumes;

        if (cache.containsKey(artistId)) {
            System.out.println("Caché usada para artista " + artistId);
            albumes = cache.get(artistId);
        } else {
            System.out.println("Consulta BD para artista " + artistId);
            albumes = dao.obtenerAlbumesPorArtista(conex, artistId);
            cache.put(artistId, albumes);
        }

        for (AlbumVo a : albumes) {
            System.out.println(a);
        }
    }
}
