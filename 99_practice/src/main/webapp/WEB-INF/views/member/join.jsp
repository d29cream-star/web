<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>회원가입 | 자유게시판</title>
    <link rel="stylesheet" href="/practice/resources/css/member.css">
    <link rel="stylesheet" href="/practice/resources/css/site.css">
</head>

<body>
 <header>
        <div class="nav-wrap"><a class="brand" href="index.html">한걸음<span>✦</span></a>
            <nav aria-label="주 메뉴"><a href="photoList.html">사진 게시판</a><a href="boardList.html">보드게시판</a><a
                    href="">회원조회</a><a href="http://127.0.0.1:8000/practice/join-form.do">회원가입</a>
                    <a href="http://127.0.0.1:8000/practice/login.do">로그인</a>
            </nav>
        </div>
    </header>
    <main>
        <p class="hint"><a href="index.html">홈</a> · <a href="memberJoin.html">회원가입</a> · <a href="memberInfo.html">회원정보
                수정·탈퇴</a></p>
        <div class="eyebrow">MEMBERSHIP</div>
        <h1>회원가입</h1>
        <p class="intro">나만의 계정을 만들고 자유롭게 이야기를 나눠 보세요.</p>
        <section class="card" aria-labelledby="join-title">
            <div class="section-heading">
                <h2 id="join-title">기본 정보</h2>
                <p>* 표시는 필수 입력 항목입니다.</p>
            </div>
            <!-- TODO: action을 실제 회원가입 처리 주소로 변경하세요. 아래 주소는 예시입니다. -->
            <!-- TODO: 아이디 중복 여부 및 비밀번호 일치 여부를 확인하는 처리를 연결하세요. -->
            <form action="http://127.0.0.1:8000/practice/insertMember.do" method="post">
                <div class="grid">
                    <div class="field full"><label for="memberId">아이디 <span class="required">*</span></label><input
                            id="memberId" name="memberId" type="text" placeholder="예: user01" autocomplete="username"
                            minlength="4" maxlength="20" pattern="[A-Za-z0-9_]{4,20}" aria-describedby="id-help"
                            required>
                        <p id="id-help" class="hint">영문, 숫자, 밑줄(_)을 사용하여 4~20자로 입력하세요.</p>
                    </div>
                    <div class="field"><label for="memberPw">비밀번호 <span class="required">*</span></label><input
                            id="memberPw" name="memberPw" type="password" placeholder="8자 이상 입력"
                            autocomplete="new-password" minlength="8" required></div>
                    <div class="field"><label for="memberPwConfirm">비밀번호 확인 <span
                                class="required">*</span></label><input id="memberPwConfirm" name="memberPwConfirm"
                            type="password" placeholder="비밀번호를 다시 입력" autocomplete="new-password" minlength="8"
                            required></div>
                    <div class="field"><label for="memberName">이름 <span class="required">*</span></label><input
                            id="memberName" name="memberName" type="text" placeholder="예: 홍길동" autocomplete="name"
                            maxlength="50" required></div>
                    <div class="field"><label for="memberNickname">닉네임 <span class="required">*</span></label><input
                            id="memberNickname" name="memberNickname" type="text" placeholder="예: 자바초보"
                            autocomplete="nickname" maxlength="20" required></div>
                    <div class="field full"><label for="memberEmail">이메일 <span class="required">*</span></label><input
                            id="memberEmail" name="memberEmail" type="email" placeholder="예: user@example.com"
                            autocomplete="email" required></div>
                    <div class="field full"><label for="memberPhone">전화번호 <span class="hint">(선택)</span></label><input
                            id="memberPhone" name="memberPhone" type="tel" placeholder="예: 010-1234-5678"
                            autocomplete="tel"></div>
                </div>
                <div class="actions"><button class="button secondary" type="reset">입력 초기화</button><button class="button"
                        type="submit">가입하기</button></div>
            </form>
            <p class="hint">이미 계정이 있나요? <a href="memberLogin.html">로그인</a> · <a href="memberList.html">회원 목록 보기</a></p>
        </section>
    </main>
    <footer>자유게시판 · 함께 나누는 이야기</footer>
</body>

</html>