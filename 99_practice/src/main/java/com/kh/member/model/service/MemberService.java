package com.kh.member.model.service;

import org.apache.ibatis.session.SqlSession;

import com.kh.common.Template;
import com.kh.member.model.dao.MemberDao;
import com.kh.member.model.dto.MemberDto;

public class MemberService {

	private MemberDao ba = new MemberDao();
	
	public int insertMember(MemberDto md) {
		SqlSession session = Template.getSqlSession();
		int result = ba.insertMember(session, md);
		if(result > 0) {
			session.commit();
		}
		
		session.close();
		return result;
	}
	public MemberDto login(MemberDto member) {
		SqlSession session = Template.getSqlSession();
		MemberDto loginMember = ba.login(session, member);
		session.close();
		return loginMember;
	}
}
