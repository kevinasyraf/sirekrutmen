package apap.tk.sirekrutmen.rest;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;
import java.util.Date;

@JsonIgnoreProperties(ignoreUnknown = true)
public class KaryawanDto {

    @JsonProperty("id")
    private Long idPelamar;

    @JsonProperty("namaPelamar")
    private String namaPelamar;

    @JsonProperty("noTelepon")
    private String noTelepon;

    @JsonProperty("tempatLahir")
    private String tempatLahir;

    @JsonProperty("tanggalLahir")
    private LocalDate tanggalLahir;

    @JsonProperty("alamat")
    private String alamat;

    @JsonProperty("divisi")
    private String divisi;

    public Long getIdPelamar() {
        return idPelamar;
    }

    public String getNamaPelamar() {
        return namaPelamar;
    }

    public String getNoTelepon() {
        return noTelepon;
    }

    public String getTempatLahir() {
        return tempatLahir;
    }

    public LocalDate getTanggalLahir() {
        return tanggalLahir;
    }

    public String getAlamat() {
        return alamat;
    }

    public String getDivisi() {
        return divisi;
    }

    public void setIdPelamar(Long idPelamar) {
        this.idPelamar = idPelamar;
    }

    public void setNamaPelamar(String namaPelamar) {
        this.namaPelamar = namaPelamar;
    }

    public void setNoTelepon(String noTelepon) {
        this.noTelepon = noTelepon;
    }

    public void setTempatLahir(String tempatLahir) {
        this.tempatLahir = tempatLahir;
    }

    public void setTanggalLahir(LocalDate tanggalLahir) {
        this.tanggalLahir = tanggalLahir;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public void setDivisi(String divisi) {
        this.divisi = divisi;
    }
}
