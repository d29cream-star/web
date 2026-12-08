<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>게시글 상세 보기</title>
<link rel="stylesheet" href="/practice/resources/css/board.css">
</head>
<body>
<main class="container">
  <h1>자유게시판</h1>
  <article class="post">
    <!-- TODO: 게시글 상세 조회 결과로 교체 -->
    <header class="post-header">
      <h2>오늘의 일상 이야기</h2>
      <div class="meta"><span>작성자: 홍길동</span><span>작성일: 2026-12-02</span><span>조회수: 15</span></div>
    </header>
    <div class="content">안녕하세요.
오늘도 열심히 자바 웹 개발을 공부하고 있습니다.
게시판 만들기 실습 중입니다!</div>
    <!-- TODO: 첨부파일이 있는 경우 표시 및 다운로드 연결 -->
    <div class="attachment">첨부파일: <a href="#">첨부파일.txt</a></div>
  </article>
  <div class="actions">
    <a class="btn" href="boardList.html">목록</a>
    <!-- TODO: 작성자 권한 확인 후 수정/삭제 버튼 표시 -->
    <div class="right">
      <a class="btn primary" href="#">수정</a>
      <!-- TODO: 삭제 요청 URL, 게시글 번호 및 CSRF 보호 연결 -->
      <form action="#" method="post">
        <input type="hidden" name="boardNo" value="4">
        <button class="danger" type="submit">삭제</button>
      </form>
    </div>
  </div>
</main>
</body>
</html>

    