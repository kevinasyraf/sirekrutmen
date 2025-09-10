package apap.tk.sirekrutmen.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "lamaran")
public class LamaranModel implements Serializable{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "tanggal_diterima", nullable = true)
    private LocalDate tanggalDiterima;

    @NotNull
    @Column(name = "status", nullable = false)
    private Integer status;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "id_lowongan", referencedColumnName = "id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JsonIgnore
    private LowonganModel lowonganModel;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "id_pelamar", referencedColumnName = "id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JsonIgnore
    private PelamarModel pelamarModel;

    public Long getId() {
        return id;
    }

    public LocalDate getTanggalDiterima() {
        return tanggalDiterima;
    }

    public Integer getStatus() {
        return status;
    }

    public LowonganModel getLowonganModel() {
        return lowonganModel;
    }

    public PelamarModel getPelamarModel() {
        return pelamarModel;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTanggalDiterima(LocalDate tanggalDiterima) {
        this.tanggalDiterima = tanggalDiterima;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public void setLowonganModel(LowonganModel lowonganModel) {
        this.lowonganModel = lowonganModel;
    }

    public void setPelamarModel(PelamarModel pelamarModel) {
        this.pelamarModel = pelamarModel;
    }
}
