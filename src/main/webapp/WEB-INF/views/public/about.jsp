<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="About Us" scope="request"/>
<%@ include file="../common/header.jspf" %>
<%@ include file="../common/navbar.jspf" %>
<section class="container my-5">
  <h1>About SkillLoop</h1>
  <p class="lead">A platform where learners help each other and prove their skills through real projects.</p>
<div class="row g-3">
  <div class="col-md-4"><div class="card h-100 p-3"><h5>Mission</h5><p class="mb-0">Make learning accessible through peer exchange.</p></div></div>
  <div class="col-md-4"><div class="card h-100 p-3"><h5>Community</h5><p class="mb-0">Students and developers working together.</p></div></div>
  <div class="col-md-4"><div class="card h-100 p-3"><h5>Proof of Work</h5><p class="mb-0">Portfolios built from completed projects.</p></div></div>
</div>
</section>
<%@ include file="../common/footer.jspf" %>
