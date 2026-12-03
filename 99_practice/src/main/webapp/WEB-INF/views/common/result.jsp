<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>로그인 실패 | 한걸음</title>
  <style>
    * { box-sizing: border-box; }
    body {
      margin: 0;
      min-height: 100vh;
      min-height: 100svh;
      display: grid;
      place-items: center;
      padding: 24px;
      background: #f5f7fa;
      color: #182c49;
      font-family: "Malgun Gothic", "Apple SD Gothic Neo", sans-serif;
      line-height: 1.7;
    }
    main {
      width: 100%;
      max-width: 480px;
      padding: 44px 28px;
      border: 1px solid #dce4ed;
      border-top: 4px solid #182c49;
      border-radius: 14px;
      background: #fff;
      text-align: center;
    }
    .icon {
      display: grid;
      place-items: center;
      width: 56px;
      height: 56px;
      margin: 0 auto 22px;
      border-radius: 50%;
      background: #fbecee;
      color: #a32c3b;
      font-size: 30px;
      font-weight: 700;
    }
    h1 { margin: 0 0 12px; font-size: 26px; line-height: 1.5; word-break: keep-all; }
    p { margin: 0; color: #5e6e80; font-size: 16px; word-break: keep-all; }
    @media (max-width: 400px) {
      main { padding: 34px 20px; }
      h1 { font-size: 23px; }
    }
  </style>
</head>
<body>
  <main aria-labelledby="result-title">
    <div class="icon" aria-hidden="true">!</div>
    <!-- 다른 실패 결과에 사용하려면 아래 제목과 안내 문구를 변경하세요. -->
    <h1 id="result-title"></h1>
    <p>${ msg }</p>
  </main>
</body>
</html>
    