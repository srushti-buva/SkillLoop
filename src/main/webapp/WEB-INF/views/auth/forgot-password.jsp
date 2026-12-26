<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Forgot Password" scope="request"/>
<%@ include file="../common/header.jspf" %>
<%@ include file="../common/navbar.jspf" %>
<section class="container my-5 form-box">
  <div class="card p-4">
    <h2>Forgot Password</h2>
    <form method="post" action="${ctx}/forgot-password" class="needs-validation" novalidate>
    <input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
    <div class="mb-3"><label class="form-label" for="email">Email</label>
      <input class="form-control" id="email" name="email" type="email" required></div>
    <button class="btn btn-primary w-100">Create reset link</button>
    </form>
    
  </div>
</section>
<%@ include file="../common/footer.jspf" %>
