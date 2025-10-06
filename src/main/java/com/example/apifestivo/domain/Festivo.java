package com.example.apifestivo.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "Festivo")
public class Festivo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "IdPais", nullable = false)
    private Pais pais;

    @ManyToOne
    @JoinColumn(name = "IdTipo", nullable = false)
    private TipoFestivo tipoFestivo;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private int dia;

    @Column(nullable = false)
    private int mes;

    @Column(nullable = false)
    private int diasPascua;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Pais getPais() { return pais; }
    public void setPais(Pais pais) { this.pais = pais; }
    public TipoFestivo getTipoFestivo() { return tipoFestivo; }
    public void setTipoFestivo(TipoFestivo tipoFestivo) { this.tipoFestivo = tipoFestivo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getDia() { return dia; }
    public void setDia(int dia) { this.dia = dia; }
    public int getMes() { return mes; }
    public void setMes(int mes) { this.mes = mes; }
    public int getDiasPascua() { return diasPascua; }
    public void setDiasPascua(int diasPascua) { this.diasPascua = diasPascua; }
}
