package com.dankan.core.user.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

//@JsonIgnoreProperties({"stat", "pwdError"}), 변수명이 바뀌면 수정할 부분이 늘어나 JsonIgnore
public class User {
    /*@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)*/
    private int id;
    private String cifNo;
    private String email;
    private String stat;
    private String name;
    private String nime;
    private String pwd;
    private String pwdErr;
    private String homeZipCd;
    private String univZipCd;
    private String sso;
    private String ssodt;
    private int point;
    private String termYn;
    private String indt;
    private String lodt;


    private User() {

    }

    public User(String cifNo, String email, String stat, String name, String nime, String pwd, String pwdErr, String homeZipCd, String univZipCd, String sso, String ssodt, int point, String termYn, String indt, String lodt) {
        this.cifNo = cifNo;
        this.email = email;
        this.stat = stat;
        this.name = name;
        this.nime = nime;
        this.pwd = pwd;
        this.pwdErr = pwdErr;
        this.homeZipCd = homeZipCd;
        this.univZipCd = univZipCd;
        this.sso = sso;
        this.ssodt = ssodt;
        this.point = point;
        this.termYn = termYn;
        this.indt = indt;
        this.lodt = lodt;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCifNo() {
        return cifNo;
    }

    public void setCifNo(String cifNo) {
        this.cifNo = cifNo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getStat() {
        return stat;
    }

    public void setStat(String stat) {
        this.stat = stat;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNime() {
        return nime;
    }

    public void setNime(String nime) {
        this.nime = nime;
    }

    public String getPwd() {
        return pwd;
    }

    public void setPwd(String pwd) {
        this.pwd = pwd;
    }

    public String getPwdError() {
        return pwdErr;
    }

    public void setPwdError(String pwdErr) {
        this.pwdErr = pwdErr;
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

    public String getSso() {
        return sso;
    }

    public void setSso(String sso) {
        this.sso = sso;
    }

    public String getSsodt() {
        return ssodt;
    }

    public void setSsodt(String ssodt) {
        this.ssodt = ssodt;
    }

    public int getPoint() {
        return point;
    }

    public void setPoint(int point) {
        this.point = point;
    }

    public String getTermYn() {
        return termYn;
    }

    public void setTermYn(String termYn) {
        this.termYn = termYn;
    }

    public String getIndt() {
        return indt;
    }

    public void setIndt(String indt) {
        this.indt = indt;
    }

    public String getLodt() {
        return lodt;
    }

    public void setLodt(String lodt) {
        this.lodt = lodt;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", cifNo='" + cifNo + '\'' +
                ", email='" + email + '\'' +
                ", stat='" + stat + '\'' +
                ", name='" + name + '\'' +
                ", nime='" + nime + '\'' +
                ", pwd='" + pwd + '\'' +
                ", pwdErr='" + pwdErr + '\'' +
                ", homeZipCd='" + homeZipCd + '\'' +
                ", univZipCd='" + univZipCd + '\'' +
                ", sso='" + sso + '\'' +
                ", ssodt='" + ssodt + '\'' +
                ", point=" + point +
                ", termYn='" + termYn + '\'' +
                ", indt='" + indt + '\'' +
                ", lodt='" + lodt + '\'' +
                '}';
    }
}