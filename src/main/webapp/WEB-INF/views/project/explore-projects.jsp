<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="pageTitle" value="Explore Projects" scope="request"/>
<%@ include file="../common/header.jspf" %>
<%@ include file="../common/sidebar.jspf" %>
<h2 class="mb-3">Explore Projects</h2>
<form class="row g-2 mb-3" action="${ctx}/projects"><div class="col-md-6"><input class="form-control" name="keyword" placeholder="Search title" value="${fn:escapeXml(param.keyword)}"></div><div class="col-md-3"><select class="form-select" name="status"><option value="">All</option><option ${param.status == 'OPEN' ? 'selected' : ''}>OPEN</option><option ${param.status == 'IN_PROGRESS' ? 'selected' : ''}>IN_PROGRESS</option><option ${param.status == 'COMPLETED' ? 'selected' : ''}>COMPLETED</option></select></div><div class="col-md-3"><button class="btn btn-primary w-100">Search</button></div></form><div class="card p-3 mb-3"><div class="table-responsive"><table class="table align-middle mb-0">
<thead><tr><th>Title</th><th>Category</th><th>Owner</th><th>Status</th><th></th></tr></thead><tbody>
<c:forEach items="${projects}" var="p"><tr><td><c:out value="${p.title}"/></td><td><c:out value="${p.category}"/></td><td><c:out value="${p.ownerName}"/></td><td><span class="badge text-bg-primary">${p.status}</span></td><td><a class="btn btn-outline-primary btn-sm me-1" href="${ctx}/projects/details?id=${p.id}">Details</a></td></tr></c:forEach>
</tbody></table></div>
<c:if test="${empty projects}"><p class="text-muted mt-2 mb-0">No projects found.</p></c:if></div><%@ include file="../common/pagination.jspf" %>
  </main>
</div>
<%@ include file="../common/footer.jspf" %>
