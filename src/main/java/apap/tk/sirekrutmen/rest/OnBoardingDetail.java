package apap.tk.sirekrutmen.rest;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class OnBoardingDetail {
    @JsonProperty("nama_pelatihan")
    private String namaPelatihan;

    @JsonProperty("deskripsi")
    private String deskripsi;

    @JsonProperty("kapasitas")
    private int kapasitas;

    @JsonProperty("status_persetujuan")
    private int statusPersetujuan;

    @JsonProperty("tanggal_mulai")
    private String tanggalMulai;

    @JsonProperty("tanggal_selesai")
    private String tanggalSelesai;

    @JsonProperty("waktu_mulai")
    private String waktuMulai;

    @JsonProperty("waktu_selesai")
    private String waktuSelesai;

    @JsonProperty("trainer_model")
    private Long trainerModel;

    @JsonProperty("user_pengaju_model")
    private String userPengajuModel;

    public String getNamaPelatihan() {
        return namaPelatihan;
    }

    public void setNamaPelatihan(String namaPelatihan) {
        this.namaPelatihan = namaPelatihan;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public int getKapasitas() {
        return kapasitas;
    }

    public void setKapasitas(int kapasitas) {
        this.kapasitas = kapasitas;
    }

    public int getStatusPersetujuan() {
        return statusPersetujuan;
    }

    public void setStatusPersetujuan(int statusPersetujuan) {
        this.statusPersetujuan = statusPersetujuan;
    }

    public String getTanggalMulai() {
        return tanggalMulai;
    }

    public void setTanggalMulai(String tanggalMulai) {
        this.tanggalMulai = tanggalMulai;
    }

    public String getTanggalSelesai() {
        return tanggalSelesai;
    }

    public void setTanggalSelesai(String tanggalSelesai) {
        this.tanggalSelesai = tanggalSelesai;
    }

    public String getWaktuMulai() {
        return waktuMulai;
    }

    public void setWaktuMulai(String waktuMulai) {
        this.waktuMulai = waktuMulai;
    }

    public String getWaktuSelesai() {
        return waktuSelesai;
    }

    public void setWaktuSelesai(String waktuSelesai) {
        this.waktuSelesai = waktuSelesai;
    }

    public Long getTrainerModel() {
        return trainerModel;
    }

    public void setTrainerModel(Long trainerModel) {
        this.trainerModel = trainerModel;
    }

    public String getUserPengajuModel() {
        return userPengajuModel;
    }

    public void setUserPengajuModel(String userPengajuModel) {
        this.userPengajuModel = userPengajuModel;
    }
}
