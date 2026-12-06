package model;

import java.time.LocalDate;

public class PendingTtd {
    private String jenis;
    private String filter;
    private LocalDate periodeDari;
    private LocalDate periodeSampai;
    private int jumlahData;
    private double totalFinansial;

    public PendingTtd() {}

    public String getJenis() {
        return jenis;
    }

    public void setJenis(String jenis) {
        this.jenis = jenis;
    }

    public String getFilter() {
        return filter;
    }

    public void setFilter(String filter) {
        this.filter = filter;
    }

    public LocalDate getPeriodeDari() {
        return periodeDari;
    }

    public void setPeriodeDari(LocalDate periodeDari) {
        this.periodeDari = periodeDari;
    }

    public LocalDate getPeriodeSampai() {
        return periodeSampai;
    }

    public void setPeriodeSampai(LocalDate periodeSampai) {
        this.periodeSampai = periodeSampai;
    }

    public int getJumlahData() {
        return jumlahData;
    }

    public void setJumlahData(int jumlahData) {
        this.jumlahData = jumlahData;
    }

    public double getTotalFinansial() {
        return totalFinansial;
    }

    public void setTotalFinansial(double totalFinansial) {
        this.totalFinansial = totalFinansial;
    }
}
