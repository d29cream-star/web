<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>로그인</title>

<style>
    * {
        box-sizing: border-box;
    }

    body {
        margin: 0;
        height: 100vh;
        display: flex;
        justify-content: center;
        align-items: center;
        background-color: #f1f3f7;
        font-family: Arial, sans-serif;
    }

    .login-box {
        width: 360px;
        padding: 35px;
        background-color: white;
        border-radius: 15px;
        box-shadow: 0 4px 15px rgba(0, 0, 0, 0.1);
    }

    h2 {
        text-align: center;
        margin-bottom: 10px;
    }

    p {
        text-align: center;
        color: gray;
        font-size: 14px;
        margin-bottom: 30px;
    }

    label {
        display: block;
        margin-bottom: 8px;
        font-size: 14px;
    }

    input {
        width: 100%;
        padding: 12px;
        margin-bottom: 20px;
        border: 1px solid #dddddd;
        border-radius: 6px;
    }

    button {
        width: 100%;
        padding: 13px;
        border: none;
        border-radius: 6px;
        background-color: #5269ce;
        color: white;
        font-size: 16px;
        cursor: pointer;
    }

    button:hover {
        background-color: #4055b5;
    }
</style>
</head>

<body>

    <div class="login-box">

        <h2>LOGIN</h2>
        <p>로그인 서비스를 이용해 주세요.</p>

        <form action="http://127.0.0.1:8000/practice/signin.do"
              method="post">

            <label>아이디</label>
            <input type="text"
                   name="memberId"
                   placeholder="아이디를 입력하세요"
                   required>

            <label>비밀번호</label>
            <input type="password"
                   name="memberPwd"
                   placeholder="비밀번호를 입력하세요"
                   required>

            <button type="submit">로그인</button>

        </form>

    </div>

</body>
</html>
    