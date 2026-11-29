<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!doctype html>
<html lang="ko">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>회원가입 | 책자락 웹 실습판</title>
<link rel="stylesheet" href="styles.css">
<script src="app.js" defer></script>
</head>
<body data-page="account">
	<a class="skip" href="#main">본문 바로가기</a>
	<main class="wrap main" id="main">
		<section class="section-head narrow">
			<p class="eyebrow">MY BOOK STARS</p>
			<h1>회원가입</h1>
			<p>책자락 실습 계정에 사용할 정보를 입력하세요.</p>
		</section>
		<div class="card form-card narrow">
			<nav class="tabs" aria-label="계정 화면">
				<a href="http://127.0.0.1:8000/practice/signin.do">로그인</a>
				<a href="http://127.0.0.1:8000/practice/enroll-form.do" aria-current="page">회원가입</a>
			</nav>
			<form method="post" action="http://127.0.0.1:8000/practice/join.do" id="signup-form" data-preview>
				<label for="join-id">아이디</label><input id="memberId" name="memberId"
					autocomplete="username" maxlength="14" required> <label
					for="join-name">이름</label><input id="memberName" name="memberName"
					autocomplete="name" maxlength="6" required> <label
					for="join-email">이메일</label><input id="email" name="email"
					type="email" autocomplete="email" maxlength="100" required>
				<label for="join-pwd">비밀번호</label><input id="memberPwd"
					name="memberPwd" type="password" autocomplete="new-password"
					minlength="8" maxlength="30" required> <label
					for="join-confirm">비밀번호 확인 <span class="hint">(화면
						확인용)</span></label><input id="password" type="password"
					autocomplete="new-password" minlength="8" maxlength="30" required>
				<button class="button full" type="submit">회원가입</button>
				<p class="feedback" role="status"></p>
			</form>
		</div>
	</main>
</body>
</html>
