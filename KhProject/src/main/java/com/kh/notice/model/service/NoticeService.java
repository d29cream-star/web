package com.kh.notice.model.service;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;

import com.kh.common.Template;
import com.kh.notice.model.dao.NoticeDao;
import com.kh.notice.model.dto.AttachmentDto;
import com.kh.notice.model.dto.NoticeDto;
import com.kh.notice.model.vo.NoticeResponse;

public class NoticeService {

	private NoticeDao na = new NoticeDao();
	
	public int insertNotice(NoticeDto notice, AttachmentDto at) {
		SqlSession session = Template.getSqlSession();
		int result = na.insertNotice(session, notice);
		
		if(at != null) {
			at.setRefNno(notice.getNoticeNo());
			result *= na.insertAttachment(session, at);
		}
		if(result > 0) {
			session.commit();
		}else {
			session.rollback();
		}
		session.close();
		return result;
	}
	public int selectNoticeCount() {
		SqlSession session = Template.getSqlSession();
		int result = na.selectNoticeCount(session);
		session.close();
		return result;
	}
	public List<NoticeDto> selectNoticeList(Map<String, Integer> pageInfo) {
		SqlSession session = Template.getSqlSession();
		List<NoticeDto> notices = na.selectNoticeList(session, pageInfo);
		session.close();
		return notices;
	
	}
	public NoticeResponse selectNotice(int noticeNo) {
		SqlSession session = Template.getSqlSession();
		
		NoticeResponse nr = null;
		
		int count = na.increaseCount(session, noticeNo);
		if(count > 0) {
			session.commit();
			NoticeDto notice = na.selectNotice(session, noticeNo);
			AttachmentDto at = na.selectAttachment(session, noticeNo);
			nr = new NoticeResponse(notice, at);
		}
		session.close();
		return nr;
	}
	public int noticeUpdate(NoticeDto notice) {
		SqlSession session = Template.getSqlSession();
		int result = na.noticeUpdate(session, notice);
		
		if(result > 0 ) {
			session.commit();
	
		}else {
			session.rollback();
		}
		session.close();
		return result;
		
	}
	public int noticeDelete(int noticeNo) {
		SqlSession session = Template.getSqlSession();
		int result = na.noticeDelete(session, noticeNo);
		if(result > 0) {
			session.commit();
		}else {
			session.rollback();
		}session.close();
		return result;
	}
}
