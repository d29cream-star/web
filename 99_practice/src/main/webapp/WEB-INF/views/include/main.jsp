<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!doctype html>
<html lang="ko">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>메인 | 책자락 웹 실습판</title>
<link rel="stylesheet" href="styles.css">
<script src="app.js" defer></script>
</head>
<body data-page="home">
<a class="skip" href="#main">본문 바로가기</a>

<main class="wrap main" id="main">
<section class="hero">
 <div class="hero-copy">
  <p class="eyebrow">BOOK STARS · WEB PRACTICE</p>
  <h1>읽은 책이 하나씩,<br>별처럼 쌓이는 곳.</h1>
  <p>한 권의 여운, 마음에 남은 문장, 책과 함께한 풍경을 기록해요.</p>
  <div class="actions"><a class="button" href="">기록 시작하기</a><a class="button outline" href="독서게시판.html">독서 이야기 보기</a></div>
 </div>
 <div class="hero-map" aria-hidden="true">
  <svg viewBox="0 0 440 300" fill="none" xmlns="http://www.w3.org/2000/svg">
   <defs><radialGradient id="night"><stop stop-color="#533d73"/><stop offset="1" stop-color="#28243f"/></radialGradient></defs>
   <rect width="440" height="300" rx="27" fill="url(#night)"/>
   <g opacity=".27" stroke="#cdb3ed" stroke-width="1"><path d="M38 75h364M38 150h364M38 225h364M110 37v226M220 37v226M330 37v226"/><circle cx="222" cy="146" r="85"/><circle cx="222" cy="146" r="110" stroke-dasharray="2 8"/></g>
   <g fill="#dfcef2"><circle cx="57" cy="52" r="2"/><circle cx="118" cy="65" r="1.5"/><circle cx="175" cy="235" r="2"/><circle cx="271" cy="56" r="2"/><circle cx="385" cy="146" r="2"/><circle cx="57" cy="220" r="2"/><circle cx="372" cy="249" r="1.5"/><circle cx="312" cy="252" r="2"/></g>
   <path d="M84 177 150 112 236 156 302 99 348 188" stroke="#bda3dd" stroke-width="1.8" stroke-dasharray="4 5"/>
   <g><circle cx="84" cy="177" r="5" fill="#c995d0"/><circle cx="150" cy="112" r="7" fill="#edd0ff"/><circle cx="302" cy="99" r="6" fill="#a6ddcb"/><circle cx="348" cy="188" r="6" fill="#ffd9a5"/><circle cx="236" cy="156" r="18" fill="#ffdaa580"/><path d="M236 139q2 15 17 17-15 2-17 17-2-15-17-17 15-2 17-17Z" fill="#ffedb3"/></g>
  </svg>
 </div>
</section>
<section class="home-boards" aria-labelledby="features">
 <p class="eyebrow">COMMUNITY</p><h2 id="features">세 가지 기록 공간</h2>
 <div class="grid">
  <a class="card feature" href="공지사항.html"><span class="badge">01</span><h3>공지사항</h3><p>새 소식과 안내를 확인해요.</p><span aria-hidden="true">→</span></a>
  <a class="card feature" href="독서게시판.html"><span class="badge">02</span><h3>독서 게시판</h3><p>책 속 문장과 읽은 이야기를 나눠요.</p><span aria-hidden="true">→</span></a>
  <a class="card feature" href="사진게시판.html"><span class="badge">03</span><h3>사진 게시판</h3><p>책과 함께한 순간을 한 장으로 남겨요.</p><span aria-hidden="true">→</span></a>
 </div>
</section>
</main>

</body>
</html>
    