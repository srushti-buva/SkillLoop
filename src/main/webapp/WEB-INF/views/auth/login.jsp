<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Login" scope="request"/>
<%@ include file="../common/header.jspf" %>
<%@ include file="../common/navbar.jspf" %>
<section class="container my-5 form-box">
  <div class="card p-4">
    <h2>Login</h2>
    <form method="post" action="${ctx}/login" class="needs-validation" novalidate>
    <input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
    <div class="mb-3"><label class="form-label" for="email">Email</label>
      <input class="form-control" id="email" name="email" type="email" required></div>
    <div class="mb-3"><label class="form-label" for="password">Password</label>
      <input class="form-control" id="password" name="password" type="password" required></div>
    <button class="btn btn-primary w-100">Login</button>
    </form>
    <p class="mt-3 mb-0"><a href="${ctx}/forgot-password">Forgot password?</a></p>
  </div>
</section>
<%@ include file="../common/footer.jspf" %>
