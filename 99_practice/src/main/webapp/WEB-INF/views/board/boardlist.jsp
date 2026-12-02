<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>자유게시판 목록</title>
<link rel="stylesheet" href="board.css">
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
    </select>
    <input type="search" name="keyword" placeholder="검색어를 입력하세요." aria-label="검색어">
    <button class="primary" type="submit">검색</button>
  </form>
  <div class="table-wrap">
  <table>
    <thead><tr><th>번호</th><th>제목</th><th>작성자</th><th>작성일</th><th>조회수</th></tr></thead>
    <tbody>
      <!-- TODO: 샘플 행을 DB 조회 결과로 교체하고 상세 요청 URL 연결 -->
      <tr><td>5</td><td class="subject"><a href="http://127.0.0.1:8000/practice/boardDetail.do">게시판 이용 안내</a></td><td>관리자</td><td>2026-12-02</td><td>32</td></tr>
      <tr><td>4</td><td class="subject"><a href="boardDetail.html">오늘의 일상 이야기</a></td><td>홍길동</td><td>2026-12-02</td><td>15</td></tr>
      <tr><td>3</td><td class="subject"><a href="boardDetail.html">안녕하세요!</a></td><td>김철수</td><td>2026-12-01</td><td>24</td></tr>
      <tr><td>2</td><td class="subject"><a href="boardDetail.html">자바 공부 질문입니다.</a></td><td>이영희</td><td>2026-12-01</td><td>12</td></tr>
      <tr><td>1</td><td class="subject"><a href="boardDetail.html">첫 번째 게시글</a></td><td>박민수</td><td>2026-11-30</td><td>48</td></tr>
    </tbody>
  </table>
  </div>
  <div class="actions"><div class="right"><!-- TODO: 글쓰기 URL --><a class="btn primary" href="http://127.0.0.1:8000/practice/boardinsert.do">글쓰기</a></div></div>
  <!-- TODO: 페이징 연결 -->
  <nav class="pagination" aria-label="페이지 이동"><a href="#">〈</a><a class="active" href="#" aria-current="page">1</a><a href="#">2</a><a href="#">3</a><a href="#">4</a><a href="#">5</a><a href="#">〉</a></nav>
</main>
</body>
</html>
