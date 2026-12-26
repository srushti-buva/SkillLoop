<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="pageTitle" value="Project Milestones" scope="request"/>
<%@ include file="../common/header.jspf" %>
<%@ include file="../common/sidebar.jspf" %>
<h2 class="mb-3">Project Milestones</h2>
<a class="btn btn-outline-primary btn-sm me-1" href="${ctx}/projects/details?id=${project.id}">&larr; <c:out value="${project.title}"/></a><div class="mb-3"></div><div class="card p-3 mb-3"><div class="table-responsive"><table class="table align-middle mb-0">
<thead><tr><th>Title</th><th>Details</th><th>Due</th><th>Status / Actions</th></tr></thead><tbody>
<c:forEach items="${milestones}" var="m"><tr><td><c:out value="${m.title}"/></td><td><c:out value="${m.description}"/></td><td>${m.dueDate}</td><td><form method="post" action="${ctx}/projects/milestones?id=${project.id}" class="d-flex align-items-center" ><input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
<input type="hidden" name="milestoneId" value="${m.id}"><select class="form-select w-auto d-inline-block me-1" name="status"><option value="PENDING" ${m.status == 'PENDING' ? 'selected' : ''}>PENDING</option><option value="IN_PROGRESS" ${m.status == 'IN_PROGRESS' ? 'selected' : ''}>IN_PROGRESS</option><option value="COMPLETED" ${m.status == 'COMPLETED' ? 'selected' : ''}>COMPLETED</option></select><button class="btn btn-primary btn-sm me-1" name="action" value="update" >Update</button><c:if test="${project.ownerId == sessionScope.currentUser.id}"><button class="btn btn-outline-danger btn-sm me-1" name="action" value="delete" data-confirm="Delete milestone?">Delete</button></c:if>
</form></td></tr></c:forEach>
</tbody></table></div>
<c:if test="${empty milestones}"><p class="text-muted mt-2 mb-0">No records yet.</p></c:if></div><c:if test="${project.ownerId == sessionScope.currentUser.id}"><div class="card p-3 form-box"><h5>Add Milestone</h5><form method="post" action="${ctx}/projects/milestones?id=${project.id}" class="" ><input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
<div class="mb-2"><label class="form-label">Title</label><input class="form-control" name="title" type="text" value="" required></div><div class="mb-2"><label class="form-label">Description</label><textarea class="form-control" name="description" rows="3" maxlength="500"></textarea></div><div class="mb-2"><label class="form-label">Due date</label><input class="form-control" name="dueDate" type="date" value="" required></div><button class="btn btn-primary btn-sm me-1" name="action" value="add" >Add</button>
</form></div></c:if>
  </main>
</div>
<%@ include file="../common/footer.jspf" %>
