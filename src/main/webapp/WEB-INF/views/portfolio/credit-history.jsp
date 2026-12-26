<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="pageTitle" value="Skill Credits History" scope="request"/>
<%@ include file="../common/header.jspf" %>
<%@ include file="../common/sidebar.jspf" %>
<h2 class="mb-3">Skill Credits History</h2>
<div class="card p-3 mb-3">Balance: <h3 class="mb-0">${balance}</h3></div><div class="card p-3 mb-3"><div class="table-responsive"><table class="table align-middle mb-0">
<thead><tr><th>Date</th><th>Type</th><th>Amount</th><th>Description</th></tr></thead><tbody>
<c:forEach items="${history}" var="h"><tr><td>${fn:replace(h.createdAt, 'T', ' ')}</td><td><span class="badge text-bg-primary">${h.transactionType}</span></td><td>${h.amount}</td><td><c:out value="${h.description}"/></td></tr></c:forEach>
</tbody></table></div>
<c:if test="${empty history}"><p class="text-muted mt-2 mb-0">No records yet.</p></c:if></div><%@ include file="../common/pagination.jspf" %>
  </main>
</div>
<%@ include file="../common/footer.jspf" %>
