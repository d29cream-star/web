package com.kh.board.model.dto;

import java.sql.Date;

public class ReplyDto {

	private Long replyNo;
	private String replyContent;
	private Long boardId;
	private String replyWrither;
	private Date createDate;
	private String status;
	
	public ReplyDto() {
		super();
	}
	public ReplyDto(Long replyNo, String replyContent, Long boardId, String replyWrither, Date createDate,
			String status) {
		super();
		this.replyNo = replyNo;
		this.replyContent = replyContent;
		this.boardId = boardId;
		this.replyWrither = replyWrither;
		this.createDate = createDate;
		this.status = status;
	}
	public Long getReplyNo() {
		return replyNo;
	}
	public void setReplyNo(Long replyNo) {
		this.replyNo = replyNo;
	}
	public String getReplyContent() {
		return replyContent;
	}
	public void setReplyContent(String replyContent) {
		this.replyContent = replyContent;
	}
	public Long getBoardId() {
		return boardId;
	}
	public void setBoardId(Long boardId) {
		this.boardId = boardId;
	}
	public String getReplyWrither() {
		return replyWrither;
	}
	public void setReplyWrither(String replyWrither) {
		this.replyWrither = replyWrither;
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
		return "ReplyDto [replyNo=" + replyNo + ", replyContent=" + replyContent + ", boardId=" + boardId
				+ ", replyWrither=" + replyWrither + ", createDate=" + createDate + ", status=" + status + "]";
	}
	
		
}
