<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Reset Password" scope="request"/>
<%@ include file="../common/header.jspf" %>
<%@ include file="../common/navbar.jspf" %>
<section class="container my-5 form-box">
  <div class="card p-4">
    <h2>Reset Password</h2>
    <form method="post" action="${ctx}/reset-password?token=${fn:escapeXml(token)}" class="needs-validation" novalidate>
    <input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
    <input type="hidden" name="token" value="${fn:escapeXml(token)}">
    <div class="mb-3"><label class="form-label" for="password">New password</label>
      <input class="form-control" id="password" name="password" type="password" minlength="8" maxlength="64" required></div>
    <div class="mb-3"><label class="form-label" for="confirmPassword">Confirm password</label>
      <input class="form-control" id="confirmPassword" name="confirmPassword" type="password" minlength="8" maxlength="64" required></div>
    <button class="btn btn-primary w-100">Change password</button>
    </form>
    
  </div>
</section>
<%@ include file="../common/footer.jspf" %>
