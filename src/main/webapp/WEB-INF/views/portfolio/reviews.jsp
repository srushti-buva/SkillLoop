<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="pageTitle" value="Reviews and Ratings" scope="request"/>
<%@ include file="../common/header.jspf" %>
<%@ include file="../common/sidebar.jspf" %>
<h2 class="mb-3">Reviews and Ratings</h2>
<p>Average rating: <strong>${averageRating}</strong></p><div class="card p-3 mb-3 form-box"><h5>Give a Review (completed projects)</h5><form action="${ctx}/reviews" class="mb-2"><select class="form-select mb-2" name="projectId"><c:forEach items="${projects}" var="p"><c:if test="${p.status == 'COMPLETED'}"><option value="${p.id}" ${param.projectId == p.id ? 'selected' : ''}><c:out value="${p.title}"/></option></c:if></c:forEach></select><button class="btn btn-outline-primary btn-sm">Load team</button></form><c:if test="${not empty members}"><form method="post" action="${ctx}/reviews?projectId=${fn:escapeXml(param.projectId)}" class="" ><input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
<select class="form-select mb-2" name="revieweeId"><c:forEach items="${members}" var="m"><c:if test="${m.status == 'APPROVED' && m.userId != sessionScope.currentUser.id}"><option value="${m.userId}"><c:out value="${m.userName}"/></option></c:if></c:forEach></select><div class="mb-2"><label class="form-label">Rating (1 to 5)</label><input class="form-control" name="rating" type="number" value="5" min="1" max="5" required></div><div class="mb-2"><label class="form-label">Comment</label><textarea class="form-control" name="comment" rows="3" maxlength="500" required></textarea></div><button class="btn btn-primary btn-sm me-1"  >Submit</button>
</form></c:if></div><h5>Received</h5><div class="card p-3 mb-3"><div class="table-responsive"><table class="table align-middle mb-0">
<thead><tr><th>From</th><th>Project</th><th>Rating</th><th>Comment</th></tr></thead><tbody>
<c:forEach items="${received}" var="r"><tr><td><c:out value="${r.reviewerName}"/></td><td><c:out value="${r.projectTitle}"/></td><td>${r.rating}/5</td><td><c:out value="${r.comment}"/></td></tr></c:forEach>
</tbody></table></div>
<c:if test="${empty received}"><p class="text-muted mt-2 mb-0">No records yet.</p></c:if></div><h5>Given</h5><div class="card p-3 mb-3"><div class="table-responsive"><table class="table align-middle mb-0">
<thead><tr><th>To</th><th>Project</th><th>Rating</th><th>Comment</th></tr></thead><tbody>
<c:forEach items="${given}" var="r"><tr><td><c:out value="${r.revieweeName}"/></td><td><c:out value="${r.projectTitle}"/></td><td>${r.rating}/5</td><td><c:out value="${r.comment}"/></td></tr></c:forEach>
</tbody></table></div>
<c:if test="${empty given}"><p class="text-muted mt-2 mb-0">No records yet.</p></c:if></div>
  </main>
</div>
<%@ include file="../common/footer.jspf" %>
