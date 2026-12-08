<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">

<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>홈 | 한걸음</title>
<link rel="stylesheet" href="/practice/resources/css/site.css">
</head>

<body>
	<a class="skip" href="#main">본문 바로가기</a>
	<header>
		<div class="nav-wrap">
			<a class="brand" href="${request.getContextPath() }">한걸음<span>✦</span></a>
			<nav aria-label="주 메뉴">
				<a href="photoList.html">사진 게시판</a><a
					href="http://127.0.0.1:8000/practice/boardlist.do?page=1">보드게시판</a>
					
					<c:choose>
						<c:when test="${ loginMember ne null }">
					<a href="http://127.0.0.1:8000/practice/mypage.do">회원조회</a>
						</c:when>
						<c:otherwise>
					<a href="http://127.0.0.1:8000/practice/join-form.do">회원가입</a>
					<a href="http://127.0.0.1:8000/practice/login.do">로그인</a>
						</c:otherwise>
					</c:choose>
			</nav>
		</div>
	</header>
	<main id="main">
		<section class="hero">
			<span class="eyebrow">WELCOME TO YOUR FIRST SITE</span>
			<h1>
				하나씩 만들다 보면,<br>어느새 나만의 홈페이지.
			</h1>
			<p>
				오늘의 이야기와 좋아하는 장면을 나눠 보세요.<br>작은 시작도 충분히 멋진 한걸음이에요.
			</p>
			<a class="button" href="boardList.html">게시판 둘러보기</a>
		</section>
		<section class="cards" aria-label="메뉴 바로가기">
			<a class="card card-body" href="photoList.html"><span class="tag">GALLERY</span>
				<h2>사진 게시판</h2>
				<p>기억하고 싶은 순간을 모으는 공간.</p> </a><a class="card card-body"
				
				href="http://127.0.0.1:8000/practice/boardlist.do?page=1"><span
				class="tag">COMMUNITY</span>
				<h2>보드게시판</h2>
				<p>소소한 일상과 배운 내용을 나눠요.</p> </a><a class="card card-body"
				href="http://127.0.0.1:8000/practice/join-form.do"><span
				class="tag">MEMBERSHIP</span>
				<h2>회원가입</h2>
				<p>나만의 계정으로 첫걸음을 시작해요.</p> </a>
		</section>
	</main>
	<footer>한걸음 ✦ · HTML &amp; CSS 연습용 사이트</footer>
</body>

</html>
