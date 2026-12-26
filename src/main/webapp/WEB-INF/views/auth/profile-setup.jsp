<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Profile Setup" scope="request"/>
<%@ include file="../common/header.jspf" %>
<%@ include file="../common/navbar.jspf" %>
<section class="container my-5 form-box">
  <div class="card p-4">
    <h2>Set Up Your Profile</h2>
    <form method="post" action="${ctx}/profile/setup" class="needs-validation" novalidate>
    <input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
    <div class="mb-3"><label class="form-label" for="fullName">Full name</label>
      <input class="form-control" id="fullName" name="fullName" type="text" value="${fn:escapeXml(profile.fullName)}" required></div>
    <div class="mb-3"><label class="form-label" for="headline">Headline</label>
      <input class="form-control" id="headline" name="headline" type="text" value="${fn:escapeXml(profile.headline)}" required></div>
    <div class="mb-3"><label class="form-label" for="bio">Bio</label>
      <textarea class="form-control" id="bio" name="bio" rows="3" >${fn:escapeXml(profile.bio)}</textarea></div>
    <div class="mb-3"><label class="form-label" for="location">Location</label>
      <input class="form-control" id="location" name="location" type="text" value="${fn:escapeXml(profile.location)}" ></div>
    <div class="mb-3"><label class="form-label" for="githubUrl">GitHub URL</label>
      <input class="form-control" id="githubUrl" name="githubUrl" type="url" value="${fn:escapeXml(profile.githubUrl)}" ></div>
    <div class="mb-3"><label class="form-label" for="linkedinUrl">LinkedIn URL</label>
      <input class="form-control" id="linkedinUrl" name="linkedinUrl" type="url" value="${fn:escapeXml(profile.linkedinUrl)}" ></div>
    <button class="btn btn-primary w-100">Save</button>
    </form>
    
  </div>
</section>
<%@ include file="../common/footer.jspf" %>
