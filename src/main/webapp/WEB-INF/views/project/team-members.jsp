<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="pageTitle" value="Team Members" scope="request"/>
<%@ include file="../common/header.jspf" %>
<%@ include file="../common/sidebar.jspf" %>
<h2 class="mb-3">Team Members</h2>
<a class="btn btn-outline-primary btn-sm me-1" href="${ctx}/projects/details?id=${project.id}">&larr; <c:out value="${project.title}"/></a><div class="mb-3"></div><div class="card p-3 mb-3"><div class="table-responsive"><table class="table align-middle mb-0">
<thead><tr><th>Name</th><th>Email</th><th>Role</th><th>Status</th><th>Action</th></tr></thead><tbody>
<c:forEach items="${members}" var="m"><tr><td><c:out value="${m.userName}"/></td><td><c:out value="${m.email}"/></td><td><c:out value="${m.memberRole}"/></td><td><span class="badge text-bg-primary">${m.status}</span></td><td><c:if test="${project.ownerId == sessionScope.currentUser.id && m.memberRole != 'Owner'}"><form method="post" action="${ctx}/projects/team?id=${project.id}" class="d-flex" ><input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
<input type="hidden" name="memberId" value="${m.id}"><c:if test="${m.status == 'PENDING'}"><button class="btn btn-success btn-sm me-1" name="action" value="approve" >Approve</button><button class="btn btn-outline-secondary btn-sm me-1" name="action" value="reject" >Reject</button></c:if><button class="btn btn-outline-danger btn-sm me-1" name="action" value="remove" data-confirm="Remove member?">Remove</button>
</form></c:if></td></tr></c:forEach>
</tbody></table></div>
<c:if test="${empty members}"><p class="text-muted mt-2 mb-0">No records yet.</p></c:if></div>
  </main>
</div>
<%@ include file="../common/footer.jspf" %>
