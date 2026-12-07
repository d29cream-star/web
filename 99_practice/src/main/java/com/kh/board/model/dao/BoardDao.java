package com.kh.board.model.dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession;

import com.kh.board.model.dto.BoardDto;

public class BoardDao {

	public List<BoardDto> selectList(SqlSession session){
		return session.selectList("praBoardMapper.selectList");
	
	}
	public int insertBoard(SqlSession session, BoardDto bd) {
		return session.insert("praBoardMapper.insertBoard", bd);
	}
	public int selectBoardCount(SqlSession session) {
		return session.selectOne("praBoardMappaer.selectBoardCount");
	}
}
