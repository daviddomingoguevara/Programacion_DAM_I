package vo;

public class TrackVo {
    private int trackId;
    private String name;
    private int albumId;
    private int mediaTypeId;
    private int genreId;
    private String composer;
    private int miliseconds;
    private int bytes;
    private double unitPrice;

    public TrackVo(int albumId, int bytes, String composer, int genreId, int mediaTypeId, int miliseconds, String name, int trackId, double unitPrice) {
        this.albumId = albumId;
        this.bytes = bytes;
        this.composer = composer;
        this.genreId = genreId;
        this.mediaTypeId = mediaTypeId;
        this.miliseconds = miliseconds;
        this.name = name;
        this.trackId = trackId;
        this.unitPrice = unitPrice;
    }

    public int getTrackId() {
        return trackId;
    }

    public void setTrackId(int trackId) {
        this.trackId = trackId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAlbumId() {
        return albumId;
    }

    public void setAlbumId(int albumId) {
        this.albumId = albumId;
    }

    public int getMediaTypeId() {
        return mediaTypeId;
    }

    

    public void setMediaTypeId(int mediaTypeId) {
        this.mediaTypeId = mediaTypeId;
    }

    public int getGenreId() {
        return genreId;
    }

    public void setGenreId(int genreId) {
        this.genreId = genreId;
    }

    public String getComposer() {
        return composer;
    }

    public void setComposer(String composer) {
        this.composer = composer;
    }

    public int getMiliseconds() {
        return miliseconds;
    }

    public void setMiliseconds(int miliseconds) {
        this.miliseconds = miliseconds;
    }

    public int getBytes() {
        return bytes;
    }

    public void setBytes(int bytes) {
        this.bytes = bytes;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    @Override
    public String toString() {
        return "TrackVo [trackId=" + trackId + ", name=" + name + ", albumId=" + albumId + ", mediaTypeId="
                + mediaTypeId + ", genreId=" + genreId + ", composer=" + composer + ", miliseconds=" + miliseconds
                + ", bytes=" + bytes + ", unitPrice=" + unitPrice + "]";
    }
    
}
