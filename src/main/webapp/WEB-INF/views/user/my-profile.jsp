<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="pageTitle" value="My Profile" scope="request"/>
<%@ include file="../common/header.jspf" %>
<%@ include file="../common/sidebar.jspf" %>
<h2 class="mb-3">My Profile</h2>
<div class="card p-3 form-box"><form method="post" action="${ctx}/profile" class="" ><input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
<div class="mb-2"><label class="form-label">Full name</label><input class="form-control" name="fullName" type="text" value="${fn:escapeXml(profile.fullName)}" required></div><div class="mb-2"><label class="form-label">Headline</label><input class="form-control" name="headline" type="text" value="${fn:escapeXml(profile.headline)}" required></div><div class="mb-2"><label class="form-label">Bio</label><textarea class="form-control" name="bio" rows="3" >${fn:escapeXml(profile.bio)}</textarea></div><div class="mb-2"><label class="form-label">Location</label><input class="form-control" name="location" type="text" value="${fn:escapeXml(profile.location)}" ></div><div class="mb-2"><label class="form-label">GitHub URL</label><input class="form-control" name="githubUrl" type="url" value="${fn:escapeXml(profile.githubUrl)}" ></div><div class="mb-2"><label class="form-label">LinkedIn URL</label><input class="form-control" name="linkedinUrl" type="url" value="${fn:escapeXml(profile.linkedinUrl)}" ></div><button class="btn btn-primary btn-sm me-1"  >Save</button>
</form></div>
  </main>
</div>
<%@ include file="../common/footer.jspf" %>
