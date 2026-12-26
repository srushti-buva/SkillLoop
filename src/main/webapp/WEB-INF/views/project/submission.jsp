<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="pageTitle" value="Project Submission" scope="request"/>
<%@ include file="../common/header.jspf" %>
<%@ include file="../common/sidebar.jspf" %>
<h2 class="mb-3">Project Submission</h2>
<a class="btn btn-outline-primary btn-sm me-1" href="${ctx}/projects/details?id=${project.id}">&larr; <c:out value="${project.title}"/></a><div class="mb-3"></div><div class="card p-3 mb-3"><div class="table-responsive"><table class="table align-middle mb-0">
<thead><tr><th>By</th><th>Repository</th><th>Notes</th><th>File</th><th>Status</th><th>Review</th></tr></thead><tbody>
<c:forEach items="${submissions}" var="s"><tr><td><c:out value="${s.submitterName}"/></td><td><a href="${fn:escapeXml(s.repoUrl)}" target="_blank" rel="noopener">Repository</a></td><td><c:out value="${s.notes}"/></td><td><c:if test="${not empty s.filePath}"><a href="${ctx}/projects/download?id=${s.id}">ZIP</a></c:if></td><td><span class="badge text-bg-primary">${s.status}</span></td><td><c:if test="${project.ownerId == sessionScope.currentUser.id && s.status == 'SUBMITTED'}"><form method="post" action="${ctx}/projects/submission?id=${project.id}" class="d-flex" ><input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
<input type="hidden" name="submissionId" value="${s.id}"><button class="btn btn-success btn-sm me-1" name="action" value="approve" >Approve</button><button class="btn btn-outline-danger btn-sm me-1" name="action" value="reject" >Reject</button>
</form></c:if></td></tr></c:forEach>
</tbody></table></div>
<c:if test="${empty submissions}"><p class="text-muted mt-2 mb-0">No records yet.</p></c:if></div><div class="card p-3 form-box"><h5>Submit Work</h5><form method="post" action="${ctx}/projects/submission?id=${project.id}" class="" enctype="multipart/form-data"><input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
<div class="mb-2"><label class="form-label">Repository URL (https://)</label><input class="form-control" name="repoUrl" type="url" value="" required></div><div class="mb-2"><label class="form-label">Notes</label><textarea class="form-control" name="notes" rows="3" ></textarea></div><div class="mb-2"><label class="form-label">ZIP file (optional, max 10 MB)</label><input class="form-control" name="file" type="file" value="" accept=".zip"></div><button class="btn btn-primary btn-sm me-1" name="action" value="submit" >Submit</button>
</form></div>
  </main>
</div>
<%@ include file="../common/footer.jspf" %>
