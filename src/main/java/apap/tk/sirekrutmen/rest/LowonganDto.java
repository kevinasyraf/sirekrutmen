package apap.tk.sirekrutmen.rest;

import javax.persistence.Column;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

public class LowonganDto {
    @NotNull
    @Size(max = 20)
    @Column(name = "divisi", nullable = false)
    private String divisi;

    @NotNull
    @Size(max = 20)
    @Column(name = "posisi", nullable = false)
    private String posisi;

    @NotNull
    @Column(name = "jumlah", nullable = false)
    private Integer jumlah;

    @NotNull
    private Integer idJenisLowongan;

    @NotNull
    private String uuidUser;

    public String getDivisi() {
        return this.divisi;
    }

    public void setDivisi(String divisi) {
        this.divisi = divisi;
    }

    public String getPosisi() {
        return this.posisi;
    }

    public void setPosisi(String posisi) {
        this.posisi = posisi;
    }

    public Integer getJumlah() {
        return this.jumlah;
    }

    public void setJumlah(Integer jumlah) {
        this.jumlah = jumlah;
    }

    public Integer getIdJenisLowongan() {
        return this.idJenisLowongan;
    }

    public void setIdJenisLowongan(Integer idJenisLowongan) {
        this.idJenisLowongan = idJenisLowongan;
    }

    public String getUuidUser() {
        return this.uuidUser;
    }

    public void setUuidUser(String uuidUser) {
        this.uuidUser = uuidUser;
    }
}
