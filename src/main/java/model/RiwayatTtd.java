package model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class RiwayatTtd {
    private String kunci;
    private String jenis;
    private String filter;
    private LocalDate periodeDari;
    private LocalDate periodeSampai;
    private int jumlahData;
    private double totalFinansial;
    private String pimpinan;
    private LocalDateTime waktu;
    private String filePdf;
    private String fileTtdPng;

    public RiwayatTtd() {}

    public String getKunci() {
        return kunci;
    }

    public void setKunci(String kunci) {
        this.kunci = kunci;
    }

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

    public String getPimpinan() {
        return pimpinan;
    }

    public void setPimpinan(String pimpinan) {
        this.pimpinan = pimpinan;
    }

    public LocalDateTime getWaktu() {
        return waktu;
    }

    public void setWaktu(LocalDateTime waktu) {
        this.waktu = waktu;
    }

    public String getFilePdf() {
        return filePdf;
    }

    public void setFilePdf(String filePdf) {
        this.filePdf = filePdf;
    }

    public String getFileTtdPng() {
        return fileTtdPng;
    }

    public void setFileTtdPng(String fileTtdPng) {
        this.fileTtdPng = fileTtdPng;
    }
}
