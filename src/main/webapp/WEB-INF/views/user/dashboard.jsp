<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="pageTitle" value="Dashboard" scope="request"/>
<%@ include file="../common/header.jspf" %>
<%@ include file="../common/sidebar.jspf" %>
<h2 class="mb-3">Dashboard</h2>
<div class="row g-3 mb-3"><div class="col-6 col-lg-3"><div class="card p-3"><small class="text-muted">Skill Credits</small><h3 class="mb-0">${stats.creditBalance}</h3></div></div><div class="col-6 col-lg-3"><div class="card p-3"><small class="text-muted">Pending Requests</small><h3 class="mb-0">${stats.pendingRequests}</h3></div></div><div class="col-6 col-lg-3"><div class="card p-3"><small class="text-muted">Unread Notifications</small><h3 class="mb-0">${stats.unreadNotifications}</h3></div></div><div class="col-6 col-lg-3"><div class="card p-3"><small class="text-muted">Open Projects</small><h3 class="mb-0">${stats.openProjects}</h3></div></div></div><h5>My Projects</h5><div class="card p-3 mb-3"><div class="table-responsive"><table class="table align-middle mb-0">
<thead><tr><th>Title</th><th>Status</th><th>Members</th><th></th></tr></thead><tbody>
<c:forEach items="${projects}" var="p"><tr><td><c:out value="${p.title}"/></td><td><span class="badge text-bg-primary">${p.status}</span></td><td>${p.memberCount}/${p.maxMembers}</td><td><a class="btn btn-outline-primary btn-sm me-1" href="${ctx}/projects/details?id=${p.id}">Open</a></td></tr></c:forEach>
</tbody></table></div>
<c:if test="${empty projects}"><p class="text-muted mt-2 mb-0">No records yet.</p></c:if></div>
  </main>
</div>
<%@ include file="../common/footer.jspf" %>
