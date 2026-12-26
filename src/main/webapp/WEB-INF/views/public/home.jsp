<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Home" scope="request"/>
<%@ include file="../common/header.jspf" %>
<%@ include file="../common/navbar.jspf" %>
<header class="hero text-center">
  <div class="container">
    <h1 class="display-5 fw-bold">Teach what you know. Learn what you need.</h1>
    <p class="lead">Exchange skills, build micro-projects and grow your portfolio.</p>
    <a class="btn btn-light btn-lg me-2" href="${ctx}/register">Get Started</a>
    <a class="btn btn-outline-light btn-lg" href="${ctx}/explore-skills">Explore Skills</a>
  </div>
</header>
<section class="container my-5">
<div class="row g-3">
  <div class="col-md-4"><div class="card h-100 p-3"><h5>Exchange Skills</h5><p class="mb-0">Offer a skill and request one in return.</p></div></div>
  <div class="col-md-4"><div class="card h-100 p-3"><h5>Build Projects</h5><p class="mb-0">Form a team and track milestones.</p></div></div>
  <div class="col-md-4"><div class="card h-100 p-3"><h5>Earn Credits</h5><p class="mb-0">Get credits for teaching and completing projects.</p></div></div>
</div>
</section>
<%@ include file="../common/footer.jspf" %>
