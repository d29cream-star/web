<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>자유게시판 목록</title>
<link rel="stylesheet" href="/practice/resources/css/board.css">
</head>
<body>
	<main class="container">
		<h1>자유게시판</h1>
		<p class="description">자유롭게 이야기를 나누는 공간입니다.</p>
		<form class="search" action="#" method="get">
			<select name="condition" aria-label="검색 조건">
				<option value="title">제목</option>
				<option value="content">내용</option>
				<option value="writer">작성자</option>
			</select> <input type="search" name="keyword" placeholder="검색어를 입력하세요."
				aria-label="검색어">
			<button class="primary" type="submit">검색</button>
		</form>
		<div class="table-wrap">

			<table>
				<thead>
					<tr>
						<th>번호</th>
						<th>제목</th>
						<th>작성자</th>
						<th>작성일</th>
						<th>조회수</th>
					</tr>
				</thead>
				<tbody>
					<!-- TODO: 샘플 행을 DB 조회 결과로 교체하고 상세 요청 URL 연결 -->
					<c:forEach var="board" items="${boards}">
						<tr>
							<td>${ board.boardNo }</td>
							<td class="subject"><a
								href="http://127.0.0.1:8000/practice/board-detail.do">${ board.boardTitle }</a></td>
							<td>${board.memberNickname }</td>
							<td>${ board.createDate }</td>
							<td>${board.count }</td>
						</tr>
					</c:forEach>
				</tbody>
			</table>
		</div>
		<div class="actions">
			<div class="right">
				<!-- TODO: 글쓰기 URL -->
				<a class="btn primary"
					href="http://127.0.0.1:8000/practice/board-form.do">글쓰기</a>
			</div>
		</div>
		<!-- TODO: 페이징 연결 -->
		<nav class="pagination" aria-label="페이지 이동">
			<a href="/practice/boardlist.do?page=${ pageInfo.currentPage -1 }">〈</a>
		<c:forEach var="page" begin="${ pageInfo.startPage }" end="${ pageInfo.endPage }">
			<a class="active" href="/practice/boardlist.do?page=${ page }" aria-current="page">${page}</a>
		</c:forEach>	
			<a href="/practice/boardlist.do?page=${ pageInfo.currentPage +1 }">〉</a>
		</nav>
	</main>
</body>
</html>
