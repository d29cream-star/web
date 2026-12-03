<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>로그인 | 한걸음</title>
    <link rel="stylesheet" href="resources/css/site.css">
</head>

<body><a class="skip" href="#main">본문 바로가기</a>
 <header>
        <div class="nav-wrap"><a class="brand" href="index.html">한걸음<span>✦</span></a>
            <nav aria-label="주 메뉴"><a href="photoList.html">사진 게시판</a><a href="boardList.html">보드게시판</a><a
                    href="">회원조회</a><a href="http://127.0.0.1:8000/practice/join-form.do">회원가입</a>
                    <a href="http://127.0.0.1:8000/practice/login.do">로그인</a>
            </nav>
        </div>
    </header>
    <main id="main">
        <p class="eyebrow">MEMBERSHIP</p>
        <h1>로그인</h1>
        <section class="panel confirm">
            <p class="intro">다시 만나 반가워요. 오늘도 즐겁게 시작해요.</p><!-- TODO: 로그인 action과 회원 인증 처리를 연결하세요. -->
            <form action="http://127.0.0.1:8000/practice/selectMember.do" method="post">
                <div class="field"><label for="memberId">아이디</label><input id="memberId" name="memberId"
                        autocomplete="username" placeholder="아이디 입력" required></div>
                <div class="field"><label for="memberPw">비밀번호</label><input id="memberPw" name="memberPw"
                        type="password" autocomplete="current-password" placeholder="비밀번호 입력" required></div>
                <div class="actions"><a class="button secondary" href="http://127.0.0.1:8000/practice/join-form.do">회원가입</a><button class="button"
                        type="submit">로그인</button></div>
            </form>
        </section>
    </main>
    <footer>한걸음 · HTML &amp; CSS 연습용 사이트</footer>
</body>

</html>