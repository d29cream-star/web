package com.kh.member.model.dto;

import java.sql.Date;

public class MemberDto {
 
	private String memberId;
	private String memberName;
	private String email;
	private String memberPwd;
	private Date enrollDate;
	private boolean status;
	
	public MemberDto() {
		super();
	}
	public MemberDto(String memberId, String memberName, String email, String memberPwd) {
		super();
		this.memberId = memberId;
		this.memberName = memberName;
		this.email = email;
		this.memberPwd = memberPwd;
	}
	public MemberDto(String memberId, String memberName, String email, String memberPwd, Date enrollDate,
			boolean status) {
		super();
		this.memberId = memberId;
		this.memberName = memberName;
		this.email = email;
		this.memberPwd = memberPwd;
		this.enrollDate = enrollDate;
		this.status = status;
	}
	public String getMemberId() {
		return memberId;
	}
	public void setMemberId(String memberId) {
		this.memberId = memberId;
	}
	public String getMemberName() {
		return memberName;
	}
	public void setMemberName(String memberName) {
		this.memberName = memberName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getMemberPwd() {
		return memberPwd;
	}
	public void setMemberPwd(String memberPwd) {
		this.memberPwd = memberPwd;
	}
	public Date getEnrollDate() {
		return enrollDate;
	}
	public void setEnrollDate(Date enrollDate) {
		this.enrollDate = enrollDate;
	}
	public boolean isStatus() {
		return status;
	}
	public void setStatus(boolean status) {
		this.status = status;
	}
	@Override
	public String toString() {
		return "MemberDto [memberId=" + memberId + ", memberName=" + memberName + ", email=" + email + ", memberPwd="
				+ memberPwd + ", enrollDate=" + enrollDate + ", status=" + status + "]";
	}
	
}
