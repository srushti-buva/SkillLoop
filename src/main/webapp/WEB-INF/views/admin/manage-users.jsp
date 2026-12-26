<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="pageTitle" value="Manage Users and Reports" scope="request"/>
<%@ include file="../common/header.jspf" %>
<%@ include file="../common/sidebar.jspf" %>
<h2 class="mb-3">Manage Users and Reports</h2>
<form class="d-flex gap-2 mb-3" action="${ctx}/admin/users"><input class="form-control" name="keyword" placeholder="Name or email" value="${fn:escapeXml(param.keyword)}"><button class="btn btn-primary">Search</button></form><div class="card p-3 mb-3"><div class="table-responsive"><table class="table align-middle mb-0">
<thead><tr><th>Name</th><th>Email</th><th>Role</th><th>Status</th><th>Action</th></tr></thead><tbody>
<c:forEach items="${users}" var="u"><tr><td><c:out value="${u.fullName}"/></td><td><c:out value="${u.email}"/></td><td>${u.role}</td><td><span class="badge text-bg-primary">${u.status}</span></td><td><c:if test="${u.role == 'USER'}"><form method="post" action="${ctx}/admin/users" class="" ><input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
<input type="hidden" name="userId" value="${u.id}"><c:choose><c:when test="${u.status == 'ACTIVE'}"><button class="btn btn-outline-danger btn-sm me-1" name="action" value="block" data-confirm="Block this user?">Block</button></c:when><c:otherwise><button class="btn btn-success btn-sm me-1" name="action" value="unblock" >Unblock</button></c:otherwise></c:choose>
</form></c:if></td></tr></c:forEach>
</tbody></table></div>
<c:if test="${empty users}"><p class="text-muted mt-2 mb-0">No records yet.</p></c:if></div><%@ include file="../common/pagination.jspf" %>
  </main>
</div>
<%@ include file="../common/footer.jspf" %>
