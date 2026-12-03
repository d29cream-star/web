<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!doctype html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>회원정보 수정</title>
  <style>
    :root { color-scheme:light; --ink:#25213a; --sub:#5c536d; --line:#ded7e9; --accent:#624499; --tint:#f2ebfa; }
    * { box-sizing:border-box; }
    body { margin:0; font:1rem/1.55 system-ui,"Malgun Gothic",sans-serif; color:var(--ink); background:#f9f6ff; }
    main { max-width:880px; margin:auto; padding:clamp(1rem,5vw,3rem) clamp(1rem,4vw,2rem); }
    header { margin-bottom:1.5rem; }
    .eyebrow { color:var(--accent); letter-spacing:.04em; font-weight:700; margin:0; }
    h1 { margin:.1rem 0 .25rem; line-height:1.2; font-size:clamp(1.8rem,5vw,2.55rem); }
    h2 { font-size:1.22rem; margin:0 0 .25rem; }
    .help { color:var(--sub); font-size:.92rem; margin:0 0 1rem; }
    .grid { display:grid; grid-template-columns:repeat(2,minmax(0,1fr)); gap:1rem; align-items:start; }
    .card { background:#fff; border:1px solid var(--line); border-radius:1rem; padding:1.2rem; }
    label { display:block; font-size:.92rem; font-weight:650; margin:.65rem 0 .25rem; }
    input { width:100%; min-width:0; padding:.65rem .75rem; border:1px solid #a99fb6; border-radius:.5rem; background:#fff; color:var(--ink); font:inherit; }
    input[readonly] { background:var(--tint); }
    button { margin-top:1rem; border:0; border-radius:.55rem; background:var(--accent); color:white; font:inherit; font-weight:650; padding:.65rem .95rem; }
    button:not(:disabled) { cursor:pointer; }
    button:disabled { opacity:.55; }
    :focus-visible { outline:3px solid var(--accent); outline-offset:3px; }
    .result { color:var(--accent); margin:.75rem 0 0; min-height:1.5em; font-size:.9rem; }
    @media (max-width:650px) { .grid { grid-template-columns:1fr; } }
  </style>
</head>
<body>
<main>
  <header>
    <p class="eyebrow">마이페이지</p>
    <h1>회원정보 수정</h1>
    <p class="help" id="preview-note">예시 화면이에요. 저장을 눌러도 서버에 전송되지 않아요.</p>
  </header>
  <div class="grid">
    <section class="card" aria-labelledby="profile-title">
      <h2 id="profile-title">기본 정보</h2>
      <p class="help" id="id-hint">아이디는 변경할 수 없어요.</p>

      <!-- JSP 연결: value의 예시를 로그인 회원 DTO의 HTML 이스케이프된 값으로 교체.
           action은 실제 Servlet 주소로 바꾸고 두 form의 data-preview 속성을 제거.
           운영 저장 대상은 세션에서 확인. 아이디 표시값은 전송하지 않음. -->
      <form action="http://127.0.0.1:8000/practice/updateMemberInfo.do" method="post" data-preview>
        <label for="memberId">아이디</label>
        <input id="memberId" type="text" value="${ member.memberId }" readonly aria-describedby="id-hint">

        <label for="memberName">이름</label>
        <input id="memberName" name="memberName" value="${member.memberName }" autocomplete="name" required>

        <label for="memberNickname">닉네임</label>
        <input id="memberNickname" name="memberNickname" value="${member.memberNickname }" autocomplete="nickname" required>

        <label for="memberEmail">이메일</label>
        <input id="memberEmail" name="memberEmail" type="email" value="${member.memberEmail }" autocomplete="email" required>

        <label for="memberPhone">전화번호</label>
        <input id="memberPhone" name="memberPhone" type="tel" value="${member.memberPhone }" autocomplete="tel" required>

        <button type="submit">회원정보 저장</button>
        <p class="result" role="status"></p>
      </form>
    </section>

    <section class="card" aria-labelledby="password-title">
      <h2 id="password-title">비밀번호 변경</h2>
      <p class="help">현재 비밀번호와 새 비밀번호를 입력해 주세요.</p>

      <!-- 비밀번호는 DB 값을 화면에 넣지 않음(해시 포함).
           currentPw: 현재 비밀번호, memberPw: 새 비밀번호, memberPwConfirm: 새 비밀번호 확인.
           서버에서 로그인 세션, 현재 비밀번호, 새 비밀번호 확인 및 정책을 검증하고 해시만 저장.
           두 POST 모두 앱의 CSRF 방어를 적용. -->
      <form action="http://127.0.0.1:8000/practice/updatePw.do" method="post" data-preview id="password-form">
        <label for="currentPw">현재 비밀번호</label>
        <input id="currentPw" name="currentPw" type="password" autocomplete="current-password" required>

        <label for="memberPw">새 비밀번호</label>
        <input id="memberPw" name="memberPw" type="password" autocomplete="new-password" required>

        <label for="memberPwConfirm">새 비밀번호 확인</label>
        <input id="memberPwConfirm" name="memberPwConfirm" type="password" autocomplete="new-password" required>

        <button type="submit" >비밀번호 변경</button>
        <p class="result" role="status"></p>
      </form>
    </section>
  </div>
</main>
<script>
  const newPassword = document.querySelector('#memberPw');
  const confirmPassword = document.querySelector('#memberPwConfirm');

  function checkPasswordMatch() {
    const mismatch = confirmPassword.value !== '' && confirmPassword.value !== newPassword.value;
    confirmPassword.setCustomValidity(mismatch ? '새 비밀번호가 서로 달라요.' : '');
  }
  newPassword.addEventListener('input', checkPasswordMatch);
  confirmPassword.addEventListener('input', checkPasswordMatch);

  for (const form of document.querySelectorAll('form')) {
    form.addEventListener('submit', event => {
      if (!form.hasAttribute('data-preview')) return;
      event.preventDefault();
      form.querySelector('[role="status"]').textContent =
        '입력값을 확인했어요. 예시 화면이라 저장하지 않았어요.';
    });
    form.querySelector('button[type="submit"]').disabled = false;
  }
  if (!document.querySelector('form[data-preview]')) {
    document.querySelector('#preview-note').hidden = true;
  }
</script>
</body>
</html>
    