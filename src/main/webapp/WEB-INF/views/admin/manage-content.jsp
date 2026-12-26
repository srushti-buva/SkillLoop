<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="pageTitle" value="Manage Skills and Projects" scope="request"/>
<%@ include file="../common/header.jspf" %>
<%@ include file="../common/sidebar.jspf" %>
<h2 class="mb-3">Manage Skills and Projects</h2>
<button class="btn btn-primary mb-3" data-bs-toggle="modal" data-bs-target="#newSkill">Add Skill</button><div class="modal fade" id="newSkill" tabindex="-1"><div class="modal-dialog"><div class="modal-content p-3"><h5>New Skill</h5><form method="post" action="${ctx}/admin/content" class="" ><input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
<div class="mb-2"><label class="form-label">Name</label><input class="form-control" name="name" type="text" value="" required></div><div class="mb-2"><label class="form-label">Category</label><input class="form-control" name="category" type="text" value="" required></div><div class="mb-2"><label class="form-label">Description</label><textarea class="form-control" name="description" rows="3" maxlength="500"></textarea></div><button class="btn btn-primary btn-sm me-1" name="action" value="saveSkill" >Save</button>
</form></div></div></div><div class="card p-3 mb-3"><div class="table-responsive"><table class="table align-middle mb-0">
<thead><tr><th>Edit skill</th></tr></thead><tbody>
<c:forEach items="${skills}" var="s"><tr><td><form method="post" action="${ctx}/admin/content" class="d-flex" ><input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
<input type="hidden" name="skillId" value="${s.id}"><input class="form-control form-control-sm me-1" name="name" value="${fn:escapeXml(s.name)}" placeholder="Name" required><input class="form-control form-control-sm me-1" name="category" value="${fn:escapeXml(s.category)}" placeholder="Category" required><input class="form-control form-control-sm me-1" name="description" value="${fn:escapeXml(s.description)}"><button class="btn btn-primary btn-sm me-1" name="action" value="saveSkill" >Save</button><button class="btn btn-outline-danger btn-sm me-1" name="action" value="deleteSkill" data-confirm="Delete this skill and its links?">Delete</button>
</form></td></tr></c:forEach>
</tbody></table></div>
<c:if test="${empty skills}"><p class="text-muted mt-2 mb-0">No records yet.</p></c:if></div><h5>Projects</h5><div class="card p-3 mb-3"><div class="table-responsive"><table class="table align-middle mb-0">
<thead><tr><th>Title</th><th>Owner</th><th>Status</th><th></th></tr></thead><tbody>
<c:forEach items="${projects}" var="p"><tr><td><c:out value="${p.title}"/></td><td><c:out value="${p.ownerName}"/></td><td><span class="badge text-bg-primary">${p.status}</span></td><td><form method="post" action="${ctx}/admin/content" class="" ><input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
<input type="hidden" name="projectId" value="${p.id}"><button class="btn btn-outline-danger btn-sm me-1" name="action" value="deleteProject" data-confirm="Delete this project?">Delete</button>
</form></td></tr></c:forEach>
</tbody></table></div>
<c:if test="${empty projects}"><p class="text-muted mt-2 mb-0">No records yet.</p></c:if></div><%@ include file="../common/pagination.jspf" %>
  </main>
</div>
<%@ include file="../common/footer.jspf" %>
