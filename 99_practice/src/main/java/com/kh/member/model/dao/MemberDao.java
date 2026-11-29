package com.kh.member.model.dao;

import org.apache.ibatis.session.SqlSession;

import com.kh.member.model.dto.MemberDto;

public class MemberDao {
	
	public int insertMember(SqlSession session, MemberDto md) {
		return session.insert("bookMapper.insertMember", md);
	}
	
	public MemberDto login(SqlSession session, MemberDto member) {
		return session.selectOne("bookMapper.login", member);
	}

}
