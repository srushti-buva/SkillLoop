document.addEventListener("DOMContentLoaded", function () {
  if (document.title.indexOf("Home") !== 0) return;
  var h1 = document.querySelector("h1");
  if (!h1) return;
  var old = h1;
  while (old.parentElement && old.parentElement !== document.body &&
    old.parentElement.textContent.indexOf("Offer a skill and request") < 0) old = old.parentElement;

  function href(text) {
    var a = Array.from(document.querySelectorAll("a")).find(function (x) { return x.textContent.trim() === text; });
    return a ? a.getAttribute("href") : "#";
  }
  function make(cls, html) {
    var d = document.createElement("div");
    d.className = cls;
    d.innerHTML = html;
    return d;
  }

  var style = document.createElement("style");
  style.textContent =
    ".slh-hero{background:linear-gradient(120deg,#0f172a,#312e81 60%,#4f46e5);padding:72px 8%;display:flex;flex-wrap:wrap;align-items:center;gap:40px}" +
    ".slh-text{flex:1 1 380px}.slh-art{flex:1 1 320px;text-align:center}.slh-art svg{width:100%;max-width:460px}" +
    ".slh-hero h1{color:#fff!important;font-size:46px;font-weight:800;line-height:1.2;text-align:left}" +
    ".slh-hero p{color:#c7d2fe!important;font-size:19px;margin:18px 0 28px}" +
    ".slh-btn{display:inline-block;padding:13px 28px;margin:0 12px 10px 0;border-radius:10px;font-weight:700;text-decoration:none;border:2px solid #fbbf24}" +
    ".slh-main{background:#fbbf24;color:#0f172a!important}.slh-line{color:#fbbf24!important}" +
    ".slh-sec{padding:56px 8%;text-align:center}.slh-sec h2{color:#0f172a!important;font-weight:800;margin-bottom:32px}" +
    ".slh-grid{display:grid;grid-template-columns:repeat(auto-fit,minmax(240px,1fr));gap:24px}" +
    ".slh-step{background:#fff;border-radius:18px;padding:32px 24px;box-shadow:0 12px 32px rgba(15,23,42,.1)}" +
    ".slh-step i{display:block;font-style:normal;font-size:46px}.slh-step b{display:block;font-size:20px;margin:12px 0 6px;color:#0f172a}" +
    ".slh-cta{margin:0 8% 56px;padding:44px;border-radius:22px;text-align:center;color:#fff;background:linear-gradient(120deg,#0d9488,#4f46e5)}" +
    ".slh-cta h2{color:#fff!important}";
  document.head.appendChild(style);

  var art = '<svg viewBox="0 0 400 300" aria-hidden="true">' +
    '<circle cx="200" cy="150" r="140" fill="#fff" opacity=".08"/>' +
    '<rect x="30" y="180" width="130" height="80" rx="10" fill="#fff"/><rect x="240" y="180" width="130" height="80" rx="10" fill="#fff"/>' +
    '<circle cx="95" cy="110" r="34" fill="#fbbf24"/><path d="M45 190q50-80 100 0z" fill="#14b8a6"/>' +
    '<circle cx="305" cy="110" r="34" fill="#f9a8d4"/><path d="M255 190q50-80 100 0z" fill="#818cf8"/>' +
    '<path d="M140 70q60-50 120 0" fill="none" stroke="#fbbf24" stroke-width="6" stroke-dasharray="4 14" stroke-linecap="round"/>' +
    '<g font-family="Arial" font-size="20" font-weight="700" text-anchor="middle" fill="#312e81"><text x="95" y="228">Java</text><text x="305" y="228">React</text></g></svg>';

  var hero = make("slh-hero",
    '<div class="slh-text"><h1>Teach what you know.<br>Learn what you need.</h1>' +
    '<p>Exchange skills, build micro-projects and grow your portfolio.</p>' +
    '<a class="slh-btn slh-main" href="' + href("Get Started") + '">Get Started</a>' +
    '<a class="slh-btn slh-line" href="' + href("Explore Skills") + '">Explore Skills</a></div>' +
    '<div class="slh-art">' + art + '</div>');

  function cards(title, list) {
    return make("slh-sec", "<h2>" + title + '</h2><div class="slh-grid">' + list.map(function (c) {
      return '<div class="slh-step"><i>' + c[0] + "</i><b>" + c[1] + "</b>" + c[2] + "</div>";
    }).join("") + "</div>");
  }
  var features = cards("Why SkillLoop?", [
    ["\uD83E\uDD1D", "Exchange Skills", "Offer a skill and request one in return."],
    ["\uD83D\uDE80", "Build Projects", "Form a team and track milestones."],
    ["\uD83D\uDCB0", "Earn Credits", "Get credits for teaching and completing projects."]]);
  var steps = cards("How it works", [
    ["1\uFE0F\u20E3", "Create your profile", "Add what you can teach and want to learn."],
    ["2\uFE0F\u20E3", "Find a match", "Send a request to a suitable partner."],
    ["3\uFE0F\u20E3", "Learn and build", "Work together and grow your portfolio."]]);
  var cta = make("slh-cta", "<h2>Ready to start learning?</h2>" +
    '<a class="slh-btn slh-main" href="' + href("Get Started") + '">Get Started</a>');

  var next = old.nextElementSibling;
  old.before(hero, features, steps, cta);
  old.style.display = "none";
  if (next && next.textContent.indexOf("Offer a skill and request") >= 0 && !next.matches("footer")) next.style.display = "none";
});
document.addEventListener("DOMContentLoaded", function () {
  var hero = document.querySelector(".slh-hero");
  if (!hero) return;
  var img = "/" + location.pathname.split("/")[1] + "/assets/images/";

  hero.style.background = "linear-gradient(90deg,rgba(15,23,42,.94),rgba(49,46,129,.6)), url('" + img + "hero.jpg') center/cover, #312e81";
  hero.style.minHeight = "520px";

  var sec = document.createElement("div");
  sec.className = "container py-5";
  sec.innerHTML = '<div class="row align-items-center g-5">' +
    '<div class="col-md-6"><img class="img-fluid rounded-4 shadow-lg" alt="Team working together" src="' + img + 'team.jpg"></div>' +
    '<div class="col-md-6"><h2 class="fw-bold mb-3">Learn together, build together</h2>' +
    '<p class="fs-5 text-secondary">Find a partner, share what you know and complete real projects as a team.</p>' +
    '<ul class="fs-5"><li>Skill matching</li><li>Project teams and milestones</li><li>Portfolio and reviews</li></ul></div></div>';
  hero.after(sec);

  var s = document.createElement("style");
  s.textContent = ".slh-step{transition:.25s}.slh-step:hover{transform:translateY(-8px);box-shadow:0 20px 40px rgba(15,23,42,.18)}" +
    ".slh-hero p{color:#fff!important}";
  document.head.appendChild(s);
});
document.addEventListener("DOMContentLoaded", function () {
  var hero = document.querySelector(".slh-hero");
  if (!hero) return;

  var s = document.createElement("style");
  s.textContent =
    ".slh-sec{padding:64px 8%}.slh-sec:nth-of-type(even){background:#fff}" +
    ".slh-sec h2::after{content:'';display:block;width:64px;height:4px;margin:14px auto 0;border-radius:4px;background:#fbbf24}" +
    ".slh-step{border:1px solid #e2e8f0}" +
    ".slh-step i.slh-num{width:64px;height:64px;line-height:64px;margin:0 auto;border-radius:50%;background:#4f46e5;color:#fff;font-size:26px;font-weight:700}" +
    "img[src$='team.jpg']{width:100%;height:380px;object-fit:cover}" +
    ".slh-cta{margin-top:56px}.slh-cta h2{margin-bottom:24px}" +
    ".slh-foot{background:#0f172a;color:#cbd5e1;text-align:center;padding:36px 8%}" +
    ".slh-foot b{display:block;color:#fff;font-size:22px;margin-bottom:8px}";
  document.head.appendChild(s);

  document.querySelectorAll(".slh-step i").forEach(function (icon) {
    var n = icon.textContent.charAt(0);
    if ("123".indexOf(n) < 0) return;
    icon.textContent = n;
    icon.className = "slh-num";
  });

  var cta = document.querySelector(".slh-cta");
  if (cta && !document.querySelector("footer")) {
    var foot = document.createElement("div");
    foot.className = "slh-foot";
    foot.innerHTML = "<b>SkillLoop</b>Teach what you know. Learn what you need.<br><small>\u00A9 2026 SkillLoop</small>";
    cta.after(foot);
  }
});
document.addEventListener("DOMContentLoaded", function () {
  var cta = document.querySelector(".slh-cta");
  if (!cta) return;
  var app = "/" + location.pathname.split("/")[1];

  var s = document.createElement("style");
  s.textContent =
    ".slh-sec{padding:52px 8%!important}" +
    ".slh-step{text-align:left;padding:28px!important;border-top:4px solid #0e2a6b!important}" +
    ".slh-step i{display:flex!important;align-items:center;justify-content:center;width:60px!important;height:60px!important;margin:0 0 14px!important;border-radius:14px!important;background:#e8ebfd!important;color:#0e2a6b!important;font-size:30px!important}" +
    ".slh-step b{color:#0e2a6b!important}.slh-step{color:#475569;font-size:17px}" +
    ".slh-cta{display:flex;flex-wrap:wrap;align-items:center;justify-content:space-between;gap:20px;text-align:left!important;margin:48px 8%!important;padding:40px 44px!important;background:#0e2a6b!important}" +
    ".slh-cta h2{margin:0!important;font-weight:800}.slh-cta a{margin:0!important}" +
    ".slh-foot{display:grid;grid-template-columns:repeat(auto-fit,minmax(220px,1fr));gap:28px;text-align:left!important;padding:44px 8%!important}" +
    ".slh-foot a{display:block;color:#cbd5e1!important;text-decoration:none;margin-bottom:6px}.slh-foot a:hover{color:#fbbf24!important}" +
    ".slh-foot strong{display:block;color:#fbbf24;margin-bottom:10px}";
  document.head.appendChild(s);

  var foot = document.querySelector(".slh-foot");
  if (!foot) return;
  function link(text, path) {
    return '<a href="' + app + path + '">' + text + "</a>";
  }
  foot.innerHTML =
    "<div><b>SkillLoop</b>Teach what you know.<br>Learn what you need.</div>" +
    "<div><strong>Explore</strong>" + link("About", "/about") + link("How It Works", "/how-it-works") + link("Explore Skills", "/explore-skills") + "</div>" +
    "<div><strong>Account</strong>" + link("Login", "/login") + link("Join Free", "/register") + "<small>\u00A9 2026 SkillLoop</small></div>";
});