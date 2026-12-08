package com.kh.board.model.service;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;

import com.kh.board.model.dao.BoardDao;
import com.kh.board.model.dto.BoardDto;
import com.kh.common.Template;

public class BoardService {

	private BoardDao ba = new BoardDao();
	
	public List<BoardDto> selectList(Map<String, Integer> pageInfo){
		SqlSession session = Template.getSqlSession();
		List<BoardDto> list = ba.selectList(session, pageInfo);
		session.close();
		return list;
	}
	public int insertBoard(BoardDto bd) {
		SqlSession session = Template.getSqlSession();
		int result = ba.insertBoard(session, bd);
		session.close();
		return result;
	}
	public int selectBoardCount() {
		SqlSession session = Template.getSqlSession();
		int result = ba.selectBoardCount(session);
		session.close();
		return result;
	}
	public BoardDto selectBoardDetail(Long boardNo) {
		SqlSession session = Template.getSqlSession();
		BoardDto board = ba.selectBoardDetail(session, boardNo);
		session.close();
		return board;
	}
}
