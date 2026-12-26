<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="pageTitle" value="Project Details" scope="request"/>
<%@ include file="../common/header.jspf" %>
<%@ include file="../common/sidebar.jspf" %>
<h2 class="mb-3">Project Details</h2>
<div class="card p-3 mb-3">
<h4><c:out value="${project.title}"/></h4><p><c:out value="${project.description}"/></p>
<p class="mb-1">Category: <c:out value="${project.category}"/> | Skills: <c:out value="${project.requiredSkills}"/></p>
<p>Owner: <c:out value="${project.ownerName}"/> | Members: ${project.memberCount}/${project.maxMembers} | Deadline: ${project.deadline} | <span class="badge text-bg-primary">${project.status}</span></p>
<c:choose>
<c:when test="${membership.status == 'APPROVED'}"><div><a class="btn btn-outline-primary btn-sm me-1" href="${ctx}/projects/team?id=${project.id}">Team</a><a class="btn btn-outline-primary btn-sm me-1" href="${ctx}/projects/milestones?id=${project.id}">Milestones</a><a class="btn btn-outline-primary btn-sm me-1" href="${ctx}/projects/workspace?id=${project.id}">Workspace</a><a class="btn btn-outline-primary btn-sm me-1" href="${ctx}/projects/submission?id=${project.id}">Submission</a></div></c:when>
<c:when test="${not empty membership}"><p>Join request: ${membership.status}</p></c:when>
<c:when test="${project.status == 'OPEN'}"><form method="post" action="${ctx}/projects/details?id=${project.id}" class="" ><input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
<button class="btn btn-primary btn-sm me-1" name="action" value="join" >Request to Join</button>
</form></c:when>
</c:choose></div>
<c:if test="${project.ownerId == sessionScope.currentUser.id && project.status != 'COMPLETED'}">
<div class="card p-3 form-box"><h5>Edit Project</h5><form method="post" action="${ctx}/projects/details?id=${project.id}" class="" ><input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
<div class="mb-2"><label class="form-label">Title</label><input class="form-control" name="title" type="text" value="${fn:escapeXml(project.title)}" maxlength="150" required></div><div class="mb-2"><label class="form-label">Description</label><textarea class="form-control" name="description" rows="3" required>${fn:escapeXml(project.description)}</textarea></div><div class="mb-2"><label class="form-label">Category</label><input class="form-control" name="category" type="text" value="${fn:escapeXml(project.category)}" required></div><div class="mb-2"><label class="form-label">Required skills</label><input class="form-control" name="requiredSkills" type="text" value="${fn:escapeXml(project.requiredSkills)}" ></div><div class="mb-2"><label class="form-label">Team size (2 to 20)</label><input class="form-control" name="maxMembers" type="number" value="${project.maxMembers}" min="2" max="20" required></div><div class="mb-2"><label class="form-label">Deadline</label><input class="form-control" name="deadline" type="date" value="${project.deadline}" ></div><select class="form-select w-auto d-inline-block me-1" name="status"><option value="OPEN" ${project.status == 'OPEN' ? 'selected' : ''}>OPEN</option><option value="IN_PROGRESS" ${project.status == 'IN_PROGRESS' ? 'selected' : ''}>IN_PROGRESS</option></select><button class="btn btn-primary btn-sm me-1" name="action" value="update" >Save</button>
</form></div></c:if>
  </main>
</div>
<%@ include file="../common/footer.jspf" %>
