package model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class PendingTtd {
    private String jenis;
    private String filter;
    private LocalDate periodeDari;
    private LocalDate periodeSampai;
    private int jumlahData;
    private double totalFinansial;
    private String kunci;
    private String admin;
    private LocalDateTime waktuPengajuan;
    private String filePdf;

    public PendingTtd() {}

    public static PendingTtd fromRiwayat(RiwayatTtd data) {
        if (data == null) {
            return null;
        }
        PendingTtd p = new PendingTtd();
        p.setJenis(data.getJenis());
        p.setFilter(data.getFilter());
        p.setPeriodeDari(data.getPeriodeDari());
        p.setPeriodeSampai(data.getPeriodeSampai());
        p.setJumlahData(data.getJumlahData());
        p.setTotalFinansial(data.getTotalFinansial());
        p.setKunci(data.getKunci());
        p.setAdmin(data.getAdmin());
        p.setWaktuPengajuan(data.getWaktuAdmin());
        p.setFilePdf(data.getFilePdf());
        return p;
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

    public String getKunci() {
        return kunci;
    }

    public void setKunci(String kunci) {
        this.kunci = kunci;
    }

    public String getAdmin() {
        return admin;
    }

    public void setAdmin(String admin) {
        this.admin = admin;
    }

    public LocalDateTime getWaktuPengajuan() {
        return waktuPengajuan;
    }

    public void setWaktuPengajuan(LocalDateTime waktuPengajuan) {
        this.waktuPengajuan = waktuPengajuan;
    }

    public String getFilePdf() {
        return filePdf;
    }

    public void setFilePdf(String filePdf) {
        this.filePdf = filePdf;
    }
}
