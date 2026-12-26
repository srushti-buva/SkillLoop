<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Contact Us" scope="request"/>
<%@ include file="../common/header.jspf" %>
<%@ include file="../common/navbar.jspf" %>
<section class="container my-5 form-box">
  <div class="card p-4">
    <h2>Contact Us</h2>
    <form method="post" action="${ctx}/contact" class="needs-validation" novalidate>
    <input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
    <div class="mb-3"><label class="form-label" for="name">Name</label>
      <input class="form-control" id="name" name="name" type="text" required></div>
    <div class="mb-3"><label class="form-label" for="email">Email</label>
      <input class="form-control" id="email" name="email" type="email" required></div>
    <div class="mb-3"><label class="form-label" for="subject">Subject</label>
      <input class="form-control" id="subject" name="subject" type="text" required></div>
    <div class="mb-3"><label class="form-label" for="message">Message</label>
      <textarea class="form-control" id="message" name="message" rows="3" required></textarea></div>
    <button class="btn btn-primary w-100">Send</button>
    </form>
    
  </div>
</section>
<%@ include file="../common/footer.jspf" %>
