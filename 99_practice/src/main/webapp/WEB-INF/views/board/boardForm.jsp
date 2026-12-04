<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>보드게시판 글쓰기 | 한걸음</title>
    <link rel="stylesheet" href="site.css">
</head>

<body><a class="skip" href="#main">본문 바로가기</a>
    <header>
        <div class="nav-wrap"><a class="brand" href="index.html">한걸음<span>✦</span></a>
            <nav aria-label="주 메뉴"><a href="photoList.html">사진 게시판</a><a href="boardList.html"
                    aria-current="page">보드게시판</a><a href="memberList.html">회원조회</a><a href="memberJoin.html">회원가입</a><a
                    href="memberLogin.html">로그인</a></nav>
        </div>
    </header>
    <main id="main">
        <section class="panel">
            <h2>보드게시판 글쓰기</h2><!-- TODO: action을 실제 글쓰기 처리 주소로 바꾸세요. 현재 POST 대상은 연습용 자리표시자입니다. -->
            <form action="localhost:8000/practice/board-insert.do" method="post">
                <div class="field"><label for="postTitle">제목 *</label><input id="postTitle" name="boardTitle" type="text"
                        maxlength="100" placeholder="제목을 입력하세요" required></div>
                <div class="field"><label for="authorName">작성자 *</label><input id="authorName" name="memberNickname"
                        type="text" maxlength="30" value="새싹개발자" required></div>
                <div class="field"><label for="postContent">내용 *</label><textarea id="postContent" name="boardContent"
                        placeholder="이야기를 작성해 주세요" required></textarea></div>
                <div class="actions">
                <a class="button secondary" href="boardList.html">취소</a>
                <button class="button" type="submit">저장</button>
            </form>
        </section>
    </main>
    <footer>한걸음 ✦ · HTML &amp; CSS 연습용 사이트</footer>
</body>

</html>