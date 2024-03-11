package com.dankan.core.home.dto;

import java.io.Serializable;

public class HomeOutDto implements Serializable {
    private String homeSer;
    private String homeZipCd;
    private String homeAddr;
    private String homeRoadAddr;
    private int per;
    private String name;
    private String upid;
    private String updt;
    private String qryCnt;
    private String likCnt;

    private int homeTotal;
    private int homeTrfc;
    private int homeClean;
    private int homeFclty;
    private int homeEnvrn;
    private String cntn;
    private String fileTyp1;
    private String fileType;
    private String fileTyp3;
    private String filePath1;
    private String filePath2;
    private String filePath3;

    public HomeOutDto(String homeSer, String homeZipCd, String homeAddr, String homeRoadAddr, int per, String name, String upid, String updt, String qryCnt, String likCnt, int homeTotal, int homeTrfc, int homeClean, int homeFclty, int homeEnvrn, String cntn, String fileTyp1, String fileType, String fileTyp3, String filePath1, String filePath2, String filePath3) {
        this.homeSer = homeSer;
        this.homeZipCd = homeZipCd;
        this.homeAddr = homeAddr;
        this.homeRoadAddr = homeRoadAddr;
        this.per = per;
        this.name = name;
        this.upid = upid;
        this.updt = updt;
        this.qryCnt = qryCnt;
        this.likCnt = likCnt;
        this.homeTotal = homeTotal;
        this.homeTrfc = homeTrfc;
        this.homeClean = homeClean;
        this.homeFclty = homeFclty;
        this.homeEnvrn = homeEnvrn;
        this.cntn = cntn;
        this.fileTyp1 = fileTyp1;
        this.fileType = fileType;
        this.fileTyp3 = fileTyp3;
        this.filePath1 = filePath1;
        this.filePath2 = filePath2;
        this.filePath3 = filePath3;
    }

    public String getHomeSer() {
        return homeSer;
    }

    public void setHomeSer(String homeSer) {
        this.homeSer = homeSer;
    }

    public String getHomeZipCd() {
        return homeZipCd;
    }

    public void setHomeZipCd(String homeZipCd) {
        this.homeZipCd = homeZipCd;
    }

    public String getHomeAddr() {
        return homeAddr;
    }

    public void setHomeAddr(String homeAddr) {
        this.homeAddr = homeAddr;
    }

    public String getHomeRoadAddr() {
        return homeRoadAddr;
    }

    public void setHomeRoadAddr(String homeRoadAddr) {
        this.homeRoadAddr = homeRoadAddr;
    }

    public int getPer() {
        return per;
    }

    public void setPer(int per) {
        this.per = per;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public String getQryCnt() {
        return qryCnt;
    }

    public void setQryCnt(String qryCnt) {
        this.qryCnt = qryCnt;
    }

    public String getLikCnt() {
        return likCnt;
    }

    public void setLikCnt(String likCnt) {
        this.likCnt = likCnt;
    }

    public int getHomeTotal() {
        return homeTotal;
    }

    public void setHomeTotal(int homeTotal) {
        this.homeTotal = homeTotal;
    }

    public int getHomeTrfc() {
        return homeTrfc;
    }

    public void setHomeTrfc(int homeTrfc) {
        this.homeTrfc = homeTrfc;
    }

    public int getHomeClean() {
        return homeClean;
    }

    public void setHomeClean(int homeClean) {
        this.homeClean = homeClean;
    }

    public int getHomeFclty() {
        return homeFclty;
    }

    public void setHomeFclty(int homeFclty) {
        this.homeFclty = homeFclty;
    }

    public int getHomeEnvrn() {
        return homeEnvrn;
    }

    public void setHomeEnvrn(int homeEnvrn) {
        this.homeEnvrn = homeEnvrn;
    }

    public String getCntn() {
        return cntn;
    }

    public void setCntn(String cntn) {
        this.cntn = cntn;
    }

    public String getFileTyp1() {
        return fileTyp1;
    }

    public void setFileTyp1(String fileTyp1) {
        this.fileTyp1 = fileTyp1;
    }

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public String getFileTyp3() {
        return fileTyp3;
    }

    public void setFileTyp3(String fileTyp3) {
        this.fileTyp3 = fileTyp3;
    }

    public String getFilePath1() {
        return filePath1;
    }

    public void setFilePath1(String filePath1) {
        this.filePath1 = filePath1;
    }

    public String getFilePath2() {
        return filePath2;
    }

    public void setFilePath2(String filePath2) {
        this.filePath2 = filePath2;
    }

    public String getFilePath3() {
        return filePath3;
    }

    public void setFilePath3(String filePath3) {
        this.filePath3 = filePath3;
    }
}