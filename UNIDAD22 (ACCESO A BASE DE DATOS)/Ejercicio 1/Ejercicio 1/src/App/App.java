package App;

import dao.AlbumDao;
import dao.ArtistaDao;
import dao.Conexion;
import dao.TrackDao;
import java.sql.Connection;
import java.util.HashMap;
import java.util.List;
import vo.AlbumVo;
import vo.ArtistaVo;

public class App {

    public static void main(String[] args) {
        //creamos el DAO para ejecutar las operaciones disponibles
        ArtistaDao a1Dao = new ArtistaDao();
        AlbumDao albumDao = new AlbumDao();
        TrackDao c1 = new TrackDao();
        HashMap<Integer, List<AlbumVo>> cacheAlbumes = new HashMap<>();

        try {
            //establecer la conexión
            Connection conex = Conexion.getConnection();
            System.out.println("Conexión realizada con éxito");

            //--------EJERCICIO 1--------------
            a1Dao.anadirArtista(conex, "djgfjds");

            a1Dao.modificarNombreArtista(conex, new ArtistaVo(276, "AlfonsTwice"));

            albumDao.modificarNombreAlbum(conex, "JairoMusic", "Pepe");

            a1Dao.eliminarArtista(conex, "Dierty18");

            //consultar los alumnos
            List<ArtistaVo> artistas = a1Dao.listarArtistas(conex);

            for (ArtistaVo art : artistas) {
                System.out.println(art);

            }

            //---------------EJERCICIO 2---------------------------------
            c1.listaCancionesPorAlbum(conex, "Mozart: Chamber Music");

            //--------EJERCICIO 4-----------------
            int artistIdConsulta = 1; // ejemplo

            List<AlbumVo> albumes;

            if (cacheAlbumes.containsKey(artistIdConsulta)) {
                System.out.println("Datos obtenidos de la caché");
                albumes = cacheAlbumes.get(artistIdConsulta);
            } else {
                System.out.println("Consultando base de datos...");
                albumes = albumDao.obtenerAlbumesPorArtista(conex, artistIdConsulta);

                // guardar en caché
                cacheAlbumes.put(artistIdConsulta, albumes);
            }

            AlbumDao.mostrarAlbumes(cacheAlbumes, albumDao, conex, 1);

            // SEGUNDA VEZ → CACHE
            AlbumDao.mostrarAlbumes(cacheAlbumes, albumDao, conex, 1);

            // mostrar resultados
            for (AlbumVo al : albumes) {
                System.out.println(al);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
