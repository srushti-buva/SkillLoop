<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="pageTitle" value="Skill Recommendations" scope="request"/>
<%@ include file="../common/header.jspf" %>
<%@ include file="../common/sidebar.jspf" %>
<h2 class="mb-3">Skill Recommendations</h2>
<div class="card p-3 mb-3"><div class="table-responsive"><table class="table align-middle mb-0">
<thead><tr><th>Person</th><th>Skill</th><th>Level</th><th>Request (10 credits)</th></tr></thead><tbody>
<c:forEach items="${matches}" var="m"><tr><td><c:out value="${m.userName}"/></td><td><c:out value="${m.skillName}"/></td><td>${m.proficiency}</td><td><form method="post" action="${ctx}/requests" class="d-flex" ><input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
<input type="hidden" name="receiverId" value="${m.userId}"><input type="hidden" name="skillId" value="${m.skillId}"><input class="form-control form-control-sm me-1" name="message" placeholder="Message" maxlength="500" required><button class="btn btn-primary btn-sm me-1" name="action" value="send" >Send</button>
</form></td></tr></c:forEach>
</tbody></table></div>
<c:if test="${empty matches}"><p class="text-muted mt-2 mb-0">Add a skill with type WANT to see matches.</p></c:if></div>
  </main>
</div>
<%@ include file="../common/footer.jspf" %>
