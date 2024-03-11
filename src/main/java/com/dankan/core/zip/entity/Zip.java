package com.dankan.core.zip.entity;

//@JsonIgnoreProperties({"stat", "pwdError"}), 변수명이 바뀌면 수정할 부분이 늘어나 JsonIgnore
public class Zip {
    private int zipCd;
    private String Reg1;
    private String Reg2;
    private String Reg3;
    private String inid;
    private String indt;
    private String upid;
    private String updt;
    private String useYn;

    public Zip() {

    }

    public Zip(int zipCd, String reg1, String reg2, String reg3, String inid, String indt, String upid, String updt, String useYn) {
        this.zipCd = zipCd;
        Reg1 = reg1;
        Reg2 = reg2;
        Reg3 = reg3;
        this.inid = inid;
        this.indt = indt;
        this.upid = upid;
        this.updt = updt;
        this.useYn = useYn;
    }

    public int getZipCd() {
        return zipCd;
    }

    public void setZipCd(int zipCd) {
        this.zipCd = zipCd;
    }

    public String getReg1() {
        return Reg1;
    }

    public void setReg1(String reg1) {
        Reg1 = reg1;
    }

    public String getReg2() {
        return Reg2;
    }

    public void setReg2(String reg2) {
        Reg2 = reg2;
    }

    public String getReg3() {
        return Reg3;
    }

    public void setReg3(String reg3) {
        Reg3 = reg3;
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

    public String getUseYn() {
        return useYn;
    }

    public void setUseYn(String useYn) {
        this.useYn = useYn;
    }
}