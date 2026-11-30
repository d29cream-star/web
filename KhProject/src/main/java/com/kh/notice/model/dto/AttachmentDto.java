package com.kh.notice.model.dto;

import java.sql.Date;

public class AttachmentDto {

	private long fileNo;
	private long refNno;
	private String originName;
	private String changeName;
	private String filePath;
	private int noticeType;
	private int fileLevel;
	private Date createDate;
	private String status;
	
	public AttachmentDto() {
		super();
	}

	public AttachmentDto(long fileNo, long refNno, String originName, String changeName, String filePath, int noticeType,
			int fileLevel, Date createDate, String status) {
		super();
		this.fileNo = fileNo;
		this.refNno = refNno;
		this.originName = originName;
		this.changeName = changeName;
		this.filePath = filePath;
		this.noticeType = noticeType;
		this.fileLevel = fileLevel;
		this.createDate = createDate;
		this.status = status;
	}

	public long getFileNo() {
		return fileNo;
	}

	public void setFileNo(long fileNo) {
		this.fileNo = fileNo;
	}

	public long getRefNno() {
		return refNno;
	}

	public void setRefNno(long refNno) {
		this.refNno = refNno;
	}

	public String getOriginName() {
		return originName;
	}

	public void setOriginName(String originName) {
		this.originName = originName;
	}

	public String getChangeName() {
		return changeName;
	}

	public void setChangeName(String changeName) {
		this.changeName = changeName;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public int getNoticeType() {
		return noticeType;
	}

	public void setNoticeType(int noticeType) {
		this.noticeType = noticeType;
	}

	public int getFileLevel() {
		return fileLevel;
	}

	public void setFileLevel(int fileLevel) {
		this.fileLevel = fileLevel;
	}

	public Date getCreateDate() {
		return createDate;
	}

	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "AttachmentDto [fileNo=" + fileNo + ", refNno=" + refNno + ", originName=" + originName + ", changeName="
				+ changeName + ", filePath=" + filePath + ", noticeType=" + noticeType + ", fileLevel=" + fileLevel
				+ ", createDate=" + createDate + ", status=" + status + "]";
	}

}
