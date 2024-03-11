package com.dankan.core.home.entity;

public class Home {
    private int id;
    private String homeSer;
    private String homeZipCd;
    private String homeAddr;
    private String homeRoadAddr;
    private String homeG;
    private int per;
    private String name;
    private String inid;
    private String indt;
    private String upid;
    private String updt;
    private String qryCnt;
    private String likCnt;
    private String delYn;
    private int homeTotal;
    private int homeTrfc;
    private int homeClean;
    private int homeFclty;
    private int homeEnvrn;
    private String cntn;
    private String fileTyp1;
    private String fileTyp2;
    private String fileTyp3;
    private String filePath1;
    private String filePath2;
    private String filePath3;

    public Home(){}

    public Home(int id, String homeSer, String homeZipCd, String homeAddr, String homeRoadAddr, String homeG, int per, String name, String inid, String indt, String upid, String updt, String qryCnt, String likCnt, String delYn, int homeTotal, int homeTrfc, int homeClean, int homeFclty, int homeEnvrn, String cntn, String fileTyp1, String fileTyp2, String fileTyp3, String filePath1, String filePath2, String filePath3) {
        this.id = id;
        this.homeSer = homeSer;
        this.homeZipCd = homeZipCd;
        this.homeAddr = homeAddr;
        this.homeRoadAddr = homeRoadAddr;
        this.homeG = homeG;
        this.per = per;
        this.name = name;
        this.inid = inid;
        this.indt = indt;
        this.upid = upid;
        this.updt = updt;
        this.qryCnt = qryCnt;
        this.likCnt = likCnt;
        this.delYn = delYn;
        this.homeTotal = homeTotal;
        this.homeTrfc = homeTrfc;
        this.homeClean = homeClean;
        this.homeFclty = homeFclty;
        this.homeEnvrn = homeEnvrn;
        this.cntn = cntn;
        this.fileTyp1 = fileTyp1;
        this.fileTyp2 = fileTyp2;
        this.fileTyp3 = fileTyp3;
        this.filePath1 = filePath1;
        this.filePath2 = filePath2;
        this.filePath3 = filePath3;
    }

    public int getId() {
        return id;
    }

    public String getHomeSer() {
        return homeSer;
    }

    public String getHomeZipCd() {
        return homeZipCd;
    }

    public String getHomeAddr() {
        return homeAddr;
    }

    public String getHomeRoadAddr() {
        return homeRoadAddr;
    }

    public String getHomeG() {
        return homeG;
    }

    public int getPer() {
        return per;
    }

    public String getName() {
        return name;
    }

    public String getInid() {
        return inid;
    }

    public String getIndt() {
        return indt;
    }

    public String getUpid() {
        return upid;
    }

    public String getUpdt() {
        return updt;
    }

    public String getQryCnt() {
        return qryCnt;
    }

    public String getLikCnt() {
        return likCnt;
    }

    public String getDelYn() {
        return delYn;
    }

    public int getHomeTotal() {
        return homeTotal;
    }

    public int getHomeTrfc() {
        return homeTrfc;
    }

    public int getHomeClean() {
        return homeClean;
    }

    public int getHomeFclty() {
        return homeFclty;
    }

    public int getHomeEnvrn() {
        return homeEnvrn;
    }

    public String getCntn() {
        return cntn;
    }

    public String getFileTyp1() {
        return fileTyp1;
    }

    public String getFileTyp2() {
        return fileTyp2;
    }

    public String getFileTyp3() {
        return fileTyp3;
    }

    public String getFilePath1() {
        return filePath1;
    }

    public String getFilePath2() {
        return filePath2;
    }

    public String getFilePath3() {
        return filePath3;
    }
}