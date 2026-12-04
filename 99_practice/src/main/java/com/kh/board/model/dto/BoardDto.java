package com.kh.board.model.dto;

import java.sql.Date;

public class BoardDto {

	private long boardNo;
	private String boardTitle;
	private String boardContent;
	private String memberNickname;
	private Date createDate;
	private long count;
	
	
	public BoardDto() {
		super();
	}
	
	
	
	public BoardDto(long boardNo, String boardTitle, String memberNickname) {
		super();
		this.boardNo = boardNo;
		this.boardTitle = boardTitle;
		this.memberNickname = memberNickname;
	}



	public BoardDto(long boardNo, String boardTitle, String boardContent, String memberNickname, Date createDate,
			long count) {
		super();
		this.boardNo = boardNo;
		this.boardTitle = boardTitle;
		this.boardContent = boardContent;
		this.memberNickname = memberNickname;
		this.createDate = createDate;
		this.count = count;
	}
	public long getBoardNo() {
		return boardNo;
	}
	public void setBoardNo(long boardNo) {
		this.boardNo = boardNo;
	}
	public String getBoardTitle() {
		return boardTitle;
	}
	public void setBoardTitle(String boardTitle) {
		this.boardTitle = boardTitle;
	}
	public String getBoardContent() {
		return boardContent;
	}
	public void setBoardContent(String boardContent) {
		this.boardContent = boardContent;
	}
	public String getMemberNickname() {
		return memberNickname;
	}
	public void setMemberNickname(String memberNickname) {
		this.memberNickname = memberNickname;
	}
	public Date getCreateDate() {
		return createDate;
	}
	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}
	public long getCount() {
		return count;
	}
	public void setCount(long count) {
		this.count = count;
	}
	@Override
	public String toString() {
		return "BoardDto [boardNo=" + boardNo + ", boardTitle=" + boardTitle + ", boardContent=" + boardContent
				+ ", memberNickname=" + memberNickname + ", createDate=" + createDate + ", count=" + count + "]";
	}
	
	
	
}
