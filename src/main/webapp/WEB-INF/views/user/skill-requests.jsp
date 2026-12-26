<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="pageTitle" value="My Skill Requests" scope="request"/>
<%@ include file="../common/header.jspf" %>
<%@ include file="../common/sidebar.jspf" %>
<h2 class="mb-3">My Skill Requests</h2>
<div class="card p-3 mb-3"><div class="table-responsive"><table class="table align-middle mb-0">
<thead><tr><th>From</th><th>To</th><th>Skill</th><th>Message</th><th>Status</th><th>Action</th></tr></thead><tbody>
<c:forEach items="${requests}" var="r"><tr><td><c:out value="${r.senderName}"/></td><td><c:out value="${r.receiverName}"/></td><td><c:out value="${r.skillName}"/></td><td><c:out value="${r.message}"/></td><td><span class="badge text-bg-primary">${r.status}</span></td><td><c:if test="${r.status == 'PENDING' && r.receiverId == sessionScope.currentUser.id}"><form method="post" action="${ctx}/requests" class="d-flex" ><input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
<input type="hidden" name="requestId" value="${r.id}"><button class="btn btn-success btn-sm me-1" name="action" value="accept" >Accept</button><button class="btn btn-outline-danger btn-sm me-1" name="action" value="reject" >Reject</button>
</form></c:if></td></tr></c:forEach>
</tbody></table></div>
<c:if test="${empty requests}"><p class="text-muted mt-2 mb-0">No records yet.</p></c:if></div>
  </main>
</div>
<%@ include file="../common/footer.jspf" %>
