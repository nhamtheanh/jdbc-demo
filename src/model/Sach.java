package model;

public class Sach {
    private String id;
    private String tenSach;
    private float giaBan;
    private int namXuatBan;


    public Sach(String id, String tensach, float giaban, int namxuatban ) {
        this.id = id;
        this.tenSach = tensach;
        this.giaBan = giaban;
        this.namXuatBan = namxuatban;
    }

    public Sach() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getNamxuatban() {
        return namXuatBan;
    }

    public void setNamxuatban(int namxuatban) {
        this.namXuatBan = namxuatban;
    }

    public float getGiaban() {
        return giaBan;
    }

    public void setGiaban(float giaban) {
        this.giaBan = giaban;
    }

    public String getTensach() {
        return tenSach;
    }

    public void setTensach(String tensach) {
        this.tenSach = tensach;
    }

    @Override
    public String toString() {
        return "Sach{" +
                "id='" + id + '\'' +
                ", tenSach='" + tenSach + '\'' +
                ", giaBan=" + giaBan +
                ", namXuatBan=" + namXuatBan +
                '}';
    }

}
