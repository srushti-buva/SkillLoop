<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="pageTitle" value="My Skills" scope="request"/>
<%@ include file="../common/header.jspf" %>
<%@ include file="../common/sidebar.jspf" %>
<h2 class="mb-3">My Skills</h2>
<a class="btn btn-primary mb-3" href="${ctx}/skills/add">Add Skill</a><div class="card p-3 mb-3"><div class="table-responsive"><table class="table align-middle mb-0">
<thead><tr><th>Skill</th><th>Category</th><th>Type</th><th>Level / Actions</th></tr></thead><tbody>
<c:forEach items="${mySkills}" var="s"><tr><td><c:out value="${s.skillName}"/></td><td><c:out value="${s.category}"/></td><td><span class="badge text-bg-primary">${s.skillType}</span></td><td><form method="post" action="${ctx}/skills" class="d-flex align-items-center" ><input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
<input type="hidden" name="id" value="${s.id}"><select class="form-select w-auto d-inline-block me-1" name="proficiency"><option value="BEGINNER" ${s.proficiency == 'BEGINNER' ? 'selected' : ''}>BEGINNER</option><option value="INTERMEDIATE" ${s.proficiency == 'INTERMEDIATE' ? 'selected' : ''}>INTERMEDIATE</option><option value="ADVANCED" ${s.proficiency == 'ADVANCED' ? 'selected' : ''}>ADVANCED</option></select><button class="btn btn-primary btn-sm me-1" name="action" value="update" >Update</button><button class="btn btn-outline-danger btn-sm me-1" name="action" value="delete" data-confirm="Delete this skill?">Delete</button>
</form></td></tr></c:forEach>
</tbody></table></div>
<c:if test="${empty mySkills}"><p class="text-muted mt-2 mb-0">No records yet.</p></c:if></div>
  </main>
</div>
<%@ include file="../common/footer.jspf" %>
