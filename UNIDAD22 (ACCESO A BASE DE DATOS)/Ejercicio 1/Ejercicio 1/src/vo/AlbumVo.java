package vo;

import java.util.Objects;

public class AlbumVo {
    private int id;
    private String titulo;
    private int artistaId;

    public AlbumVo(int id, String titulo, int artistaId) {
        this.id = id;
        this.titulo = titulo;
        this.artistaId = artistaId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getArtistaId() {
        return artistaId;
    }

    public void setArtistaId(int artistaId) {
        this.artistaId = artistaId;
    }

    @Override
    public String toString() {
        return "AlbumVo [id=" + id + ", titulo=" + titulo + ", artistaId=" + artistaId + "]";
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 83 * hash + this.id;
        hash = 83 * hash + Objects.hashCode(this.titulo);
        hash = 83 * hash + this.artistaId;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final AlbumVo other = (AlbumVo) obj;
        if (this.id != other.id) {
            return false;
        }
        if (this.artistaId != other.artistaId) {
            return false;
        }
        return Objects.equals(this.titulo, other.titulo);
    }

    
}