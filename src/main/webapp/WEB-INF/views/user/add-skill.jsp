<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="pageTitle" value="Add New Skill" scope="request"/>
<%@ include file="../common/header.jspf" %>
<%@ include file="../common/sidebar.jspf" %>
<h2 class="mb-3">Add New Skill</h2>
<div class="card p-3 form-box"><form method="post" action="${ctx}/skills/add" class="" ><input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
<label class="form-label">Skill</label><select class="form-select mb-2" name="skillId" required><c:forEach items="${allSkills}" var="s"><option value="${s.id}"><c:out value="${s.name}"/></option></c:forEach></select><select class="form-select w-auto d-inline-block me-1" name="skillType"><option value="OFFER" >OFFER</option><option value="WANT" >WANT</option></select><select class="form-select w-auto d-inline-block me-1" name="proficiency"><option value="BEGINNER" >BEGINNER</option><option value="INTERMEDIATE" >INTERMEDIATE</option><option value="ADVANCED" >ADVANCED</option></select><div class="mt-3"><button class="btn btn-primary btn-sm me-1"  >Add</button></div>
</form></div>
  </main>
</div>
<%@ include file="../common/footer.jspf" %>
