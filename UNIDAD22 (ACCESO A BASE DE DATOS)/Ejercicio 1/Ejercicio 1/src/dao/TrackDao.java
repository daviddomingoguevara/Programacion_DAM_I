package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import vo.TrackVo;

public class TrackDao {

    public List<TrackVo> listaCancionesPorAlbum(Connection conexion, String nombreAlbum) {
        List<TrackVo> lista = new ArrayList<>();

        String consulta = "SELECT t.* FROM Track t "
                + "JOIN Album a ON t.AlbumId = a.AlbumId "
                + "WHERE a.Title = ?";

        try (PreparedStatement stmt = conexion.prepareStatement(consulta)) {
            stmt.setString(1, nombreAlbum);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    TrackVo t = new TrackVo(1, 64, consulta, 3, 5, 214, consulta, 2, 1.50);
                    
                    t.setAlbumId(rs.getInt("AlbumId"));

                    lista.add(t);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

}
