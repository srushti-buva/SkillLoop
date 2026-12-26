<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="pageTitle" value="Notifications" scope="request"/>
<%@ include file="../common/header.jspf" %>
<%@ include file="../common/sidebar.jspf" %>
<h2 class="mb-3">Notifications</h2>
<form method="post" action="${ctx}/notifications" class="mb-3" ><input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
<button class="btn btn-primary btn-sm me-1"  >Mark all as read</button>
</form><div class="card p-3 mb-3"><div class="table-responsive"><table class="table align-middle mb-0">
<thead><tr><th>Title</th><th>Message</th><th>Status</th><th></th></tr></thead><tbody>
<c:forEach items="${notifications}" var="n"><tr><td><c:out value="${n.title}"/></td><td><c:out value="${n.message}"/></td><td>${n.read ? 'Read' : 'New'}</td><td><c:if test="${not empty n.link}"><a href="${ctx}${fn:escapeXml(n.link)}">View</a></c:if></td></tr></c:forEach>
</tbody></table></div>
<c:if test="${empty notifications}"><p class="text-muted mt-2 mb-0">No records yet.</p></c:if></div><%@ include file="../common/pagination.jspf" %>
  </main>
</div>
<%@ include file="../common/footer.jspf" %>
