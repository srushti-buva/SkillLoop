<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Register" scope="request"/>
<%@ include file="../common/header.jspf" %>
<%@ include file="../common/navbar.jspf" %>
<section class="container my-5 form-box">
  <div class="card p-4">
    <h2>Create Account</h2>
    <form method="post" action="${ctx}/register" class="needs-validation" novalidate>
    <input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
    <div class="mb-3"><label class="form-label" for="fullName">Full name</label>
      <input class="form-control" id="fullName" name="fullName" type="text" required></div>
    <div class="mb-3"><label class="form-label" for="email">Email</label>
      <input class="form-control" id="email" name="email" type="email" required></div>
    <div class="mb-3"><label class="form-label" for="password">Password</label>
      <input class="form-control" id="password" name="password" type="password" minlength="8" maxlength="64" required></div>
    <div class="mb-3"><label class="form-label" for="confirmPassword">Confirm password</label>
      <input class="form-control" id="confirmPassword" name="confirmPassword" type="password" minlength="8" maxlength="64" required></div>
    <button class="btn btn-primary w-100">Register</button>
    </form>
    <p class="mt-3 mb-0">Have an account? <a href="${ctx}/login">Login</a></p>
  </div>
</section>
<%@ include file="../common/footer.jspf" %>
