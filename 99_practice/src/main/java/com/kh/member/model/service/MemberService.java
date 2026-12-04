package com.kh.member.model.service;

import org.apache.ibatis.session.SqlSession;

import com.kh.common.Template;
import com.kh.member.model.dao.MemberDao;
import com.kh.member.model.dto.MemberDto;

public class MemberService {

	private MemberDao md = new MemberDao();
	
	public int insertMember(MemberDto member) {
		SqlSession session = Template.getSqlSession();
		int result = md.insertMember(session, member);
		session.close();
		return result;
		
	}
	public MemberDto selectMember(MemberDto member) {
		SqlSession session = Template.getSqlSession();
		MemberDto loginMember = md.selectMember(session, member);
		
		session.close();
		return loginMember;
		
	}
	public MemberDto mypage(MemberDto userInfo) {
		SqlSession session = Template.getSqlSession();
		MemberDto member = md.mypage(session, userInfo);
		session.close();
		return member;
	
	}
	public int updateMemberInfo(MemberDto member) {
		SqlSession session = Template.getSqlSession();
		int result = md.updateMemberInfo(session, member);
		session.close();
		return result;
	}
	public int updatePw(MemberDto member) {
		SqlSession session = Template.getSqlSession();
		int result = md.updatePw(session, member);
		session.close();
		return result;
	}
	public int deleteMember(String MemberId) {
		SqlSession session = Template.getSqlSession();
		int result = md.deleteMember(session, MemberId);
		session.close();
		return result;
	}
}
