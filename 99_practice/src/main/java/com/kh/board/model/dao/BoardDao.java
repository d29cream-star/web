package com.kh.board.model.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;

import com.kh.board.model.dto.BoardDto;

public class BoardDao {

	public List<BoardDto> selectList(SqlSession session, Map<String,Integer> pageInfo){
		return session.selectList("praBoardMapper.selectList", pageInfo);
	
	}
	public int insertBoard(SqlSession session, BoardDto bd) {
		return session.insert("praBoardMapper.insertBoard", bd);
	}
	public int selectBoardCount(SqlSession session) {
		return session.selectOne("praBoardMapper.selectBoardCount");
	}
	public BoardDto selectBoardDetail(SqlSession session, Long boardNo) {
		return session.selectOne("praBoardMapper.selectBoardDetail", boardNo);
	}
}
