package com.dankan.core.like.entity;

public class Like {
	private int id;
	private String homeSer;
	private String cifNo;
	private String likYn;
	private String indt;

	public Like(){

	}
	public Like(int id, String homeSer, String cifNo, String likYn, String indt) {
		this.id = id;
		this.homeSer = homeSer;
		this.cifNo = cifNo;
		this.likYn = likYn;
		this.indt = indt;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getHomeSer() {
		return homeSer;
	}

	public void setHomeSer(String homeSer) {
		this.homeSer = homeSer;
	}

	public String getCifNo() {
		return cifNo;
	}

	public void setCifNo(String cifNo) {
		this.cifNo = cifNo;
	}

	public String getLikYn() {
		return likYn;
	}

	public void setLikYn(String likYn) {
		this.likYn = likYn;
	}

	public String getIndt() {
		return indt;
	}

	public void setIndt(String indt) {
		this.indt = indt;
	}
}