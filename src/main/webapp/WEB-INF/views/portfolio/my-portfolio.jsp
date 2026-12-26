<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="pageTitle" value="My Portfolio" scope="request"/>
<%@ include file="../common/header.jspf" %>
<%@ include file="../common/sidebar.jspf" %>
<h2 class="mb-3">My Portfolio</h2>
<div class="card p-3 mb-3"><h4><c:out value="${user.fullName}"/></h4><p><c:out value="${user.headline}"/></p><p><c:out value="${user.bio}"/></p><p class="mb-0">Average rating: ${averageRating}</p></div><h5>Skills</h5><div class="card p-3 mb-3"><div class="table-responsive"><table class="table align-middle mb-0">
<thead><tr><th>Skill</th><th>Type</th><th>Level</th></tr></thead><tbody>
<c:forEach items="${skills}" var="s"><tr><td><c:out value="${s.skillName}"/></td><td>${s.skillType}</td><td>${s.proficiency}</td></tr></c:forEach>
</tbody></table></div>
<c:if test="${empty skills}"><p class="text-muted mt-2 mb-0">No records yet.</p></c:if></div><h5>Projects</h5><div class="card p-3 mb-3"><div class="table-responsive"><table class="table align-middle mb-0">
<thead><tr><th>Title</th><th>Category</th><th>Status</th></tr></thead><tbody>
<c:forEach items="${projects}" var="p"><tr><td><c:out value="${p.title}"/></td><td><c:out value="${p.category}"/></td><td><span class="badge text-bg-primary">${p.status}</span></td></tr></c:forEach>
</tbody></table></div>
<c:if test="${empty projects}"><p class="text-muted mt-2 mb-0">No records yet.</p></c:if></div><h5>Reviews</h5><div class="card p-3 mb-3"><div class="table-responsive"><table class="table align-middle mb-0">
<thead><tr><th>From</th><th>Project</th><th>Rating</th><th>Comment</th></tr></thead><tbody>
<c:forEach items="${reviews}" var="r"><tr><td><c:out value="${r.reviewerName}"/></td><td><c:out value="${r.projectTitle}"/></td><td>${r.rating}/5</td><td><c:out value="${r.comment}"/></td></tr></c:forEach>
</tbody></table></div>
<c:if test="${empty reviews}"><p class="text-muted mt-2 mb-0">No records yet.</p></c:if></div>
  </main>
</div>
<%@ include file="../common/footer.jspf" %>
