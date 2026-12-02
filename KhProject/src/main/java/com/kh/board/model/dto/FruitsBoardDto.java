package com.kh.board.model.dto;

import java.util.List;

public class FruitsBoardDto {

	private long boardId;
	private String memberId;
	private String fruitsName;
	private String description;
	private String themeColor;
	private int count;
	private List<AttachmentDto> files;
	
	
	public FruitsBoardDto() {
		super();
	}
	public FruitsBoardDto(long boardId, String memberId, String fruitsName, String description, String themeColor,
			int count, List<AttachmentDto> files) {
		super();
		this.boardId = boardId;
		this.memberId = memberId;
		this.fruitsName = fruitsName;
		this.description = description;
		this.themeColor = themeColor;
		this.count = count;
		this.files = files;
	}
	public long getBoardId() {
		return boardId;
	}
	public void setBoardId(long boardId) {
		this.boardId = boardId;
	}
	public String getMemberId() {
		return memberId;
	}
	public void setMemberId(String memberId) {
		this.memberId = memberId;
	}
	public String getFruitsName() {
		return fruitsName;
	}
	public void setFruitsName(String fruitsName) {
		this.fruitsName = fruitsName;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getThemeColor() {
		return themeColor;
	}
	public void setThemeColor(String themeColor) {
		this.themeColor = themeColor;
	}
	public int getCount() {
		return count;
	}
	public void setCount(int count) {
		this.count = count;
	}
	public List<AttachmentDto> getFiles() {
		return files;
	}
	public void setFiles(List<AttachmentDto> files) {
		this.files = files;
	}
	@Override
	public String toString() {
		return "FruitsBoardDto [boardId=" + boardId + ", memberId=" + memberId + ", fruitsName=" + fruitsName
				+ ", description=" + description + ", themeColor=" + themeColor + ", count=" + count + ", files="
				+ files + "]";
	}

		
}
