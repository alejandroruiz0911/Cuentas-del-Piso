package org.example.cuentaspisoapi.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "gasto")
public class Gasto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer pisoId;

    private Integer pagadoPor;

    private String concepto;

    private Integer importeCent;

    private LocalDate fecha;

    public Gasto() {}

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getPisoId() {
        return pisoId;
    }

    public void setPisoId(Integer pisoId) {
        this.pisoId = pisoId;
    }

    public Integer getPagadoPor() {
        return pagadoPor;
    }

    public void setPagadoPor(Integer pagadoPor) {
        this.pagadoPor = pagadoPor;
    }

    public String getConcepto() {
        return concepto;
    }

    public void setConcepto(String concepto) {
        this.concepto = concepto;
    }

    public Integer getImporteCent() {
        return importeCent;
    }

    public void setImporteCent(Integer importeCent) {
        this.importeCent = importeCent;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
}