package com.dankan.core.univ.entity;

//@JsonIgnoreProperties({"stat", "pwdError"}), 변수명이 바뀌면 수정할 부분이 늘어나 JsonIgnore
public class Univ {
    /*@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)*/
    private String univCode;
    private String univSeq;
    private String univName;
    private String univEnme;
    private String univZipCd;
    private String univAddr;
    private String logoPath;
    private String upid;
    private String updt;
    private String inid;
    private String indt;
    private String useYn;

    public Univ() {

    }

    public Univ(String univCode, String univSeq, String univName, String univEnme, String univZipCd, String univAddr, String logoPath, String upid, String updt, String inid, String indt, String useYn) {
        this.univCode = univCode;
        this.univSeq = univSeq;
        this.univName = univName;
        this.univEnme = univEnme;
        this.univZipCd = univZipCd;
        this.univAddr = univAddr;
        this.logoPath = logoPath;
        this.upid = upid;
        this.updt = updt;
        this.inid = inid;
        this.indt = indt;
        this.useYn = useYn;
    }

    public String getUnivCode() {
        return univCode;
    }

    public void setUnivCode(String univCode) {
        this.univCode = univCode;
    }

    public String getUnivSeq() {
        return univSeq;
    }

    public void setUnivSeq(String univSeq) {
        this.univSeq = univSeq;
    }

    public String getUnivName() {
        return univName;
    }

    public void setUnivName(String univName) {
        this.univName = univName;
    }

    public String getUnivEnme() {
        return univEnme;
    }

    public void setUnivEnme(String univEnme) {
        this.univEnme = univEnme;
    }

    public String getUnivZipCd() {
        return univZipCd;
    }

    public void setUnivZipCd(String univZipCd) {
        this.univZipCd = univZipCd;
    }

    public String getUnivAddr() {
        return univAddr;
    }

    public void setUnivAddr(String univAddr) {
        this.univAddr = univAddr;
    }

    public String getLogoPath() {
        return logoPath;
    }

    public void setLogoPath(String logoPath) {
        this.logoPath = logoPath;
    }

    public String getUpid() {
        return upid;
    }

    public void setUpid(String upid) {
        this.upid = upid;
    }

    public String getUpdt() {
        return updt;
    }

    public void setUpdt(String updt) {
        this.updt = updt;
    }

    public String getInid() {
        return inid;
    }

    public void setInid(String inid) {
        this.inid = inid;
    }

    public String getIndt() {
        return indt;
    }

    public void setIndt(String indt) {
        this.indt = indt;
    }

    public String getUseYn() {
        return useYn;
    }

    public void setUseYn(String useYn) {
        this.useYn = useYn;
    }
}