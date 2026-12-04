package com.kh.member.model.dao;

import org.apache.ibatis.session.SqlSession;

import com.kh.member.model.dto.MemberDto;

public class MemberDao {

	public int insertMember(SqlSession session, MemberDto member) {
		return session.insert("practiceMapper.insertMember", member);
	}
	public MemberDto selectMember(SqlSession session, MemberDto member) {
		return session.selectOne("practiceMapper.selectMember", member);
			
	}
	public MemberDto mypage(SqlSession session, MemberDto userInfo) {
		return session.selectOne("practiceMapper.mypage", userInfo);
	}
	public int updateMemberInfo(SqlSession session, MemberDto member) {
		return session.update("practiceMapper.updateMemberInfo", member);
	}
	public int updatePw(SqlSession session, MemberDto member) {
		return session.update("practiceMapper.updatePw", member);
	}
	public int deleteMember(SqlSession session, String memberId) {
		return session.update("practiceMapper.deleteMember", memberId);
	}
}
