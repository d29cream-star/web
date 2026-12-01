package com.kh.notice.model.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;

import com.kh.notice.model.dto.AttachmentDto;
import com.kh.notice.model.dto.NoticeDto;

public class NoticeDao {

	
	public int insertNotice(SqlSession session, NoticeDto notice) {
		return session.insert("noticeMapper.insertNotice", notice);
	}
	public int insertAttachment(SqlSession session, AttachmentDto at) {
		return session.insert("noticeMapper.insertAttachment", at);
	}
	public int selectNoticeCount(SqlSession session) {
		return session.selectOne("noticeMapper.selectNoticeCount");
	}
	public List<NoticeDto> selectNoticeList(SqlSession session, Map<String, Integer> pageInfo) {
		return session.selectList("noticeMapper.selectNoticeList", pageInfo);
	}
	public int increaseCount(SqlSession session, int noticeNo) {
		return session.update("noticeMapper.increaseCount", noticeNo);
	}
	
	public NoticeDto selectNotice(SqlSession session, int noticeNo) {
		return session.selectOne("noticeMapper.selectNotice", noticeNo);
	}
	public AttachmentDto selectAttachment(SqlSession session, int noticeNo) {
		return session.selectOne("noticeMapper.selectAttachment", noticeNo);
	}
	public int noticeUpdate(SqlSession session, NoticeDto notice) {
		return session.update("noticeMapper.noticeUpdate", notice);
	}
	public int noticeDelete(SqlSession session, int noticeNo) {
		return session.update("noticeMapper.noticeDelete", noticeNo);
	}
}
