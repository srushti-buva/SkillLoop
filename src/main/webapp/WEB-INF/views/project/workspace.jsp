<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="pageTitle" value="Collaboration Workspace" scope="request"/>
<%@ include file="../common/header.jspf" %>
<%@ include file="../common/sidebar.jspf" %>
<h2 class="mb-3">Collaboration Workspace</h2>
<a class="btn btn-outline-primary btn-sm me-1" href="${ctx}/projects/details?id=${project.id}">&larr; <c:out value="${project.title}"/></a><div class="mb-3"></div><div class="card p-3 mb-3"><form method="post" action="${ctx}/projects/workspace?id=${project.id}" class="" ><input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
<div class="mb-2"><label class="form-label">New message</label><textarea class="form-control" name="content" rows="3" maxlength="2000" required></textarea></div><button class="btn btn-primary btn-sm me-1" name="action" value="post" >Post</button>
</form></div><c:forEach items="${posts}" var="w"><div class="card p-3 mb-2"><strong><c:out value="${w.userName}"/></strong><small class="text-muted">${fn:replace(w.createdAt, 'T', ' ')}</small><p class="mb-1"><c:out value="${w.content}"/></p><c:if test="${w.userId == sessionScope.currentUser.id}"><form method="post" action="${ctx}/projects/workspace?id=${project.id}" class="" ><input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
<input type="hidden" name="postId" value="${w.id}"><button class="btn btn-outline-danger btn-sm me-1" name="action" value="delete" >Delete</button>
</form></c:if></div></c:forEach>
  </main>
</div>
<%@ include file="../common/footer.jspf" %>
