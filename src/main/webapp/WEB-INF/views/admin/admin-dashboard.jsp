<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="pageTitle" value="Admin Dashboard" scope="request"/>
<%@ include file="../common/header.jspf" %>
<%@ include file="../common/sidebar.jspf" %>
<h2 class="mb-3">Admin Dashboard</h2>
<div class="row g-3 mb-3"><div class="col-6 col-lg-3"><div class="card p-3"><small class="text-muted">Users</small><h3 class="mb-0">${stats.totalUsers}</h3></div></div><div class="col-6 col-lg-3"><div class="card p-3"><small class="text-muted">Skills</small><h3 class="mb-0">${stats.totalSkills}</h3></div></div><div class="col-6 col-lg-3"><div class="card p-3"><small class="text-muted">Projects</small><h3 class="mb-0">${stats.totalProjects}</h3></div></div><div class="col-6 col-lg-3"><div class="card p-3"><small class="text-muted">Open Projects</small><h3 class="mb-0">${stats.openProjects}</h3></div></div></div><h5>Contact Messages</h5><div class="card p-3 mb-3"><div class="table-responsive"><table class="table align-middle mb-0">
<thead><tr><th>Name</th><th>Email</th><th>Subject</th><th>Message</th></tr></thead><tbody>
<c:forEach items="${messages}" var="m"><tr><td><c:out value="${m.name}"/></td><td><c:out value="${m.email}"/></td><td><c:out value="${m.subject}"/></td><td><c:out value="${m.message}"/></td></tr></c:forEach>
</tbody></table></div>
<c:if test="${empty messages}"><p class="text-muted mt-2 mb-0">No records yet.</p></c:if></div>
  </main>
</div>
<%@ include file="../common/footer.jspf" %>
