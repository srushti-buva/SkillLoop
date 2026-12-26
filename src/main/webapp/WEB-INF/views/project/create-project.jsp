<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="pageTitle" value="Create Project" scope="request"/>
<%@ include file="../common/header.jspf" %>
<%@ include file="../common/sidebar.jspf" %>
<h2 class="mb-3">Create Project</h2>
<div class="card p-3 form-box"><form method="post" action="${ctx}/projects/create" class="" ><input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
<div class="mb-2"><label class="form-label">Title</label><input class="form-control" name="title" type="text" value="" maxlength="150" required></div><div class="mb-2"><label class="form-label">Description</label><textarea class="form-control" name="description" rows="3" required></textarea></div><div class="mb-2"><label class="form-label">Category</label><input class="form-control" name="category" type="text" value="" required></div><div class="mb-2"><label class="form-label">Required skills</label><input class="form-control" name="requiredSkills" type="text" value="" ></div><div class="mb-2"><label class="form-label">Team size (2 to 20)</label><input class="form-control" name="maxMembers" type="number" value="5" min="2" max="20" required></div><div class="mb-2"><label class="form-label">Deadline</label><input class="form-control" name="deadline" type="date" value="" ></div><button class="btn btn-primary btn-sm me-1"  >Create</button>
</form></div>
  </main>
</div>
<%@ include file="../common/footer.jspf" %>
