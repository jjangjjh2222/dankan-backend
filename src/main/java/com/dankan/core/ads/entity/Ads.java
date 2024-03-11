package com.dankan.core.ads.entity;

public class Ads {
    private String adsSer;
	private String title;
	private String subTitle;
	private String deppLink;
	private String fileTyp;
	private String filePath;
	private String iconPath;
	private String stdt;
	private String eddt;
	private String inid;
	private String indt;
	private String upid;
	private String updt;
	private String useYn;

    private Ads(){}

    public Ads(String adsSer, String title, String subTitle, String deppLink, String fileTyp, String filePath, String iconPath, String stdt, String eddt, String inid, String indt, String upid, String updt, String useYn) {
        this.adsSer = adsSer;
        this.title = title;
        this.subTitle = subTitle;
        this.deppLink = deppLink;
        this.fileTyp = fileTyp;
        this.filePath = filePath;
        this.iconPath = iconPath;
        this.stdt = stdt;
        this.eddt = eddt;
        this.inid = inid;
        this.indt = indt;
        this.upid = upid;
        this.updt = updt;
        this.useYn = useYn;
    }

    public String getAdsSer() {
        return adsSer;
    }

    public void setAdsSer(String adsSer) {
        this.adsSer = adsSer;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSubTitle() {
        return subTitle;
    }

    public void setSubTitle(String subTitle) {
        this.subTitle = subTitle;
    }

    public String getDeppLink() {
        return deppLink;
    }

    public void setDeppLink(String deppLink) {
        this.deppLink = deppLink;
    }

    public String getFileTyp() {
        return fileTyp;
    }

    public void setFileTyp(String fileTyp) {
        this.fileTyp = fileTyp;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public String getIconPath() {
        return iconPath;
    }

    public void setIconPath(String iconPath) {
        this.iconPath = iconPath;
    }

    public String getStdt() {
        return stdt;
    }

    public void setStdt(String stdt) {
        this.stdt = stdt;
    }

    public String getEddt() {
        return eddt;
    }

    public void setEddt(String eddt) {
        this.eddt = eddt;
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