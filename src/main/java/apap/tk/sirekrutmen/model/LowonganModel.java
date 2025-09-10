package apap.tk.sirekrutmen.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.util.List;

@Entity
@Table(name = "lowongan")
// @JsonIgnoreProperties(value = {"jenisLowongan", "user"}, allowSetters = true)
public class LowonganModel implements Serializable {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // @JsonIgnore
    private Integer id;

    @NotNull
    @Size(max=20)
    @Column(name = "kode_lowongan", nullable = false)
    private String kodeLowongan;

    @NotNull
    @Size(max=20)
    @Column(name = "divisi", nullable = false)
    private String divisi;

    @NotNull
    @Size(max=20)
    @Column(name = "posisi", nullable = false)
    private String posisi;

    @NotNull
    @Column(name = "jumlah", nullable = false)
    private Integer jumlah;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_jenis_lowongan", referencedColumnName = "id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    // @JsonIgnore
    private JenisLowonganModel jenisLowongan;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "uuid_user", referencedColumnName = "id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    // @JsonIgnore
    private UserModel user;

    @OneToMany(mappedBy = "lowonganModel", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<LamaranModel> listLamaran;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getKodeLowongan() {
        return kodeLowongan;
    }

    public void setKodeLowongan(String kodeLowongan) {
        this.kodeLowongan = kodeLowongan;
    }

    public String getDivisi() {
        return divisi;
    }

    public void setDivisi(String divisi) {
        this.divisi = divisi;
    }

    public String getPosisi() {
        return posisi;
    }

    public void setPosisi(String posisi) {
        this.posisi = posisi;
    }

    public Integer getJumlah() {
        return jumlah;
    }

    public void setJumlah(Integer jumlah) {
        this.jumlah = jumlah;
    }

    public JenisLowonganModel getJenisLowongan() {
        return jenisLowongan;
    }

    public void setJenisLowongan(JenisLowonganModel jenisLowongan) {
        this.jenisLowongan = jenisLowongan;
    }

    public UserModel getUser() {
        return user;
    }

    public void setUser(UserModel user) {
        this.user = user;
    }

    public List<LamaranModel> getListLamaran() {
        return listLamaran;
    }

    public void setListLamaran(List<LamaranModel> listLamaran) {
        this.listLamaran = listLamaran;
    }
}
