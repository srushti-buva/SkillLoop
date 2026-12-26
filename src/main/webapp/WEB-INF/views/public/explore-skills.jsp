<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Explore Skills" scope="request"/>
<%@ include file="../common/header.jspf" %>
<%@ include file="../common/navbar.jspf" %>
<section class="container my-4">
  <h1>Explore Skills</h1>
  <form class="row g-2 mb-3" method="get" action="${ctx}/explore-skills">
    <div class="col-md-5"><input class="form-control" name="keyword" placeholder="Search skill" value="${fn:escapeXml(param.keyword)}"></div>
    <div class="col-md-5"><input class="form-control" name="category" list="cats" placeholder="Category" value="${fn:escapeXml(param.category)}"></div>
    <datalist id="cats"><c:forEach items="${allSkills}" var="s"><option value="${fn:escapeXml(s.category)}"></option></c:forEach></datalist>
    <div class="col-md-2"><button class="btn btn-primary w-100">Search</button></div>
  </form>
  <div class="row g-3">
    <c:forEach items="${skills}" var="s">
      <div class="col-md-4"><div class="card h-100 p-3" role="button" tabindex="0" data-bs-toggle="modal" data-bs-target="#sk${s.id}" style="cursor:pointer">
        <h5><c:out value="${s.name}"/></h5>
        <span class="badge text-bg-primary align-self-start"><c:out value="${s.category}"/></span>
        <p class="mt-2 mb-2"><c:out value="${s.description}"/></p>
        <span class="text-primary fw-semibold mt-auto">View details &rarr;</span>
      </div></div>
      <div class="modal fade" id="sk${s.id}" tabindex="-1" aria-hidden="true"><div class="modal-dialog modal-dialog-centered"><div class="modal-content p-4">
        <div class="d-flex justify-content-between"><div class="h4 fw-bold"><c:out value="${s.name}"/></div><button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button></div>
        <span class="badge text-bg-primary align-self-start mb-3"><c:out value="${s.category}"/></span>
        <p><c:out value="${s.description}"/></p>
        <ul><li>Find a partner who can teach this skill.</li><li>Send a request and agree on a time.</li><li>Practise it in a team project.</li></ul>
        <a class="btn btn-primary" href="${ctx}/register">Start learning</a>
      </div></div></div>
    </c:forEach>
  </div>
  <c:if test="${empty skills}"><p class="text-muted">No skills found.</p></c:if>
  <%@ include file="../common/pagination.jspf" %>
</section>
<%@ include file="../common/footer.jspf" %>
