package model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class RiwayatTtd {
    public static final String STATUS_MENUNGGU = "MENUNGGU";
    public static final String STATUS_DISETUJUI = "DISETUJUI";
    public static final String STATUS_DIGANTIKAN = "DIGANTIKAN";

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
    private String status;
    private String admin;
    private LocalDateTime waktuAdmin;
    private String fileTtdAdminPng;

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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAdmin() {
        return admin;
    }

    public void setAdmin(String admin) {
        this.admin = admin;
    }

    public LocalDateTime getWaktuAdmin() {
        return waktuAdmin;
    }

    public void setWaktuAdmin(LocalDateTime waktuAdmin) {
        this.waktuAdmin = waktuAdmin;
    }

    public String getFileTtdAdminPng() {
        return fileTtdAdminPng;
    }

    public void setFileTtdAdminPng(String fileTtdAdminPng) {
        this.fileTtdAdminPng = fileTtdAdminPng;
    }

    public String getStatusEfektif() {
        return status == null || status.isBlank() ? STATUS_DISETUJUI : status;
    }

    public LocalDateTime getWaktuArsip() {
        if (STATUS_MENUNGGU.equals(getStatusEfektif())) {
            return waktuAdmin != null ? waktuAdmin : waktu;
        }
        return waktu != null ? waktu : waktuAdmin;
    }
}
