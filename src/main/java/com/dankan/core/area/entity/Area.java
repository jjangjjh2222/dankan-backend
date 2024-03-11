package com.dankan.core.area.entity;

//@JsonIgnoreProperties({"stat", "pwdError"}), 변수명이 바뀌면 수정할 부분이 늘어나 JsonIgnore

public class Area {
    private int ID;
    private String cifNo;
    private String title;
    private String areaSeq;
    private String homeZipCd;
    private String univZipCd;
    private String indt;
    private String updt;
    private String delYn;

    public Area() {

    }

    public Area(int ID, String cifNo, String title, String areaSeq, String homeZipCd, String univZipCd, String indt, String updt, String delYn) {
        this.ID = ID;
        this.cifNo = cifNo;
        this.title = title;
        this.areaSeq = areaSeq;
        this.homeZipCd = homeZipCd;
        this.univZipCd = univZipCd;
        this.indt = indt;
        this.updt = updt;
        this.delYn = delYn;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getCifNo() {
        return cifNo;
    }

    public void setCifNo(String cifNo) {
        this.cifNo = cifNo;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAreaSeq() {
        return areaSeq;
    }

    public void setAreaSeq(String areaSeq) {
        this.areaSeq = areaSeq;
    }

    public String getHomeZipCd() {
        return homeZipCd;
    }

    public void setHomeZipCd(String homeZipCd) {
        this.homeZipCd = homeZipCd;
    }

    public String getUnivZipCd() {
        return univZipCd;
    }

    public void setUnivZipCd(String univZipCd) {
        this.univZipCd = univZipCd;
    }

    public String getIndt() {
        return indt;
    }

    public void setIndt(String indt) {
        this.indt = indt;
    }

    public String getUpdt() {
        return updt;
    }

    public void setUpdt(String updt) {
        this.updt = updt;
    }

    public String getDelYn() {
        return delYn;
    }

    public void setDelYn(String delYn) {
        this.delYn = delYn;
    }
}