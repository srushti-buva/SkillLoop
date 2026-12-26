document.addEventListener("DOMContentLoaded", function () {
  var m = location.pathname.match(/\/(about|how-it-works|explore-skills)\/?$/);
  var h1 = document.querySelector("h1");
  if (!m || !h1) return;
  var app = "/" + location.pathname.split("/")[1];
  var img = app + "/assets/images/";
  var info = {
    "about": ["Learners helping learners", "Share what you know and prove your skills with real projects.", "team.jpg"],
    "how-it-works": ["From sign up to portfolio", "Six simple steps to learn, teach and build.", "hero.jpg"],
    "explore-skills": ["Find your next skill", "Search skills that people in SkillLoop can teach.", "hero.jpg"]
  }[m[1]];

  var s = document.createElement("style");
  s.textContent =
    ".pb-hero{padding:80px 0;margin-bottom:40px;color:#fff;background-size:cover;background-position:center}" +
    ".pb-hero h1{color:#fff!important;font-size:44px;font-weight:800;margin:0 0 12px}.pb-hero p{font-size:19px;margin:0;max-width:52ch}" +
    ".pb-card{height:100%;padding:26px!important;border-radius:16px!important;border:1px solid #dbe1f0!important}" +
    ".pb-icon{display:flex;align-items:center;justify-content:center;width:58px;height:58px;margin-bottom:16px;border-radius:14px;background:#e8ebfd;font-size:28px}" +
    ".pb-cta{display:flex;flex-wrap:wrap;gap:20px;align-items:center;justify-content:space-between;margin:48px 0;padding:32px 36px;border-radius:18px;background:#0e2a6b;color:#fff}" +
    ".pb-cta b{font-size:24px}.pb-cta a{background:#fbbf24;color:#0e2a6b!important;padding:12px 28px;border-radius:10px;font-weight:700;text-decoration:none}" +
    ".pb-foot{background:#0f172a;color:#cbd5e1;text-align:center;padding:28px}";
  document.head.appendChild(s);

  var box = h1.closest(".container") || h1.parentElement;
  var lead = h1.nextElementSibling;
  if (lead && lead.tagName === "P") lead.style.display = "none";
  h1.style.display = "none";

  var hero = document.createElement("div");
  hero.className = "pb-hero";
  hero.style.backgroundImage = "linear-gradient(90deg,rgba(14,42,107,.95),rgba(14,42,107,.55)),url('" + img + info[2] + "')";
  hero.innerHTML = '<div class="container"><h1>' + info[0] + "</h1><p>" + info[1] + "</p></div>";
  box.before(hero);
  box.classList.remove("py-5", "mt-5", "my-5");

  var icons = {
    "Mission": "\uD83C\uDFAF", "Community": "\uD83E\uDD1D", "Proof of Work": "\uD83D\uDCBC",
    "1. Sign Up": "\uD83D\uDC64", "2. Add Skills": "\uD83E\uDDE9", "3. Send Requests": "\uD83D\uDCE8",
    "4. Create or Join": "\uD83D\uDC65", "5. Submit": "\uD83D\uDE80", "6. Grow": "\uD83D\uDCC8",
    "Java": "\u2615", "React": "\u269B\uFE0F", "Python": "\uD83D\uDC0D", "JavaScript": "\u26A1", "Android Development": "\uD83D\uDCF1", "MySQL": "\uD83D\uDCBE", "UI/UX Design": "\uD83C\uDFA8"
  };
  box.querySelectorAll("h2,h3,h4,h5").forEach(function (h) {
    var card = h.closest(".card") || h.parentElement;
    card.classList.add("pb-card");
    var i = document.createElement("span");
    i.className = "pb-icon";
    i.textContent = icons[h.textContent.trim()] || "\uD83D\uDCD8";
    card.prepend(i);
  });

  var cta = document.createElement("div");
  cta.className = "pb-cta";
  cta.innerHTML = '<b>Ready to start learning?</b><a href="' + app + '/register">Join SkillLoop free</a>';
  box.appendChild(cta);

  if (!document.querySelector("footer")) {
    var foot = document.createElement("div");
    foot.className = "pb-foot";
    foot.textContent = "\u00A9 2026 SkillLoop. Teach what you know, learn what you need.";
    document.body.appendChild(foot);
  }
});
document.addEventListener("DOMContentLoaded", function () {
  var cta = document.querySelector(".pb-cta");
  if (!cta) return;
  var img = "/" + location.pathname.split("/")[1] + "/assets/images/";
  var photo = /about/.test(location.pathname) ? "hero.jpg" : "team.jpg";

  var s = document.createElement("style");
  s.textContent =
    ".pb-split{display:grid;grid-template-columns:repeat(auto-fit,minmax(300px,1fr));gap:40px;align-items:center;margin-top:56px;padding:32px;border-radius:20px;background:#fff}" +
    ".pb-split img{width:100%;height:340px;object-fit:cover;border-radius:16px}" +
    ".pb-split h2{color:#0e2a6b!important;font-weight:800}.pb-split li{margin:10px 0;font-size:18px}" +
    ".pb-faq{margin-top:56px}.pb-faq h2{color:#0e2a6b!important;font-weight:800;margin-bottom:20px}" +
    ".pb-faq details{background:#fff;border:1px solid #dbe1f0;border-left:5px solid #fbbf24;border-radius:12px;padding:18px 22px;margin-bottom:12px}" +
    ".pb-faq summary{font-weight:700;font-size:18px;cursor:pointer}.pb-faq p{margin:12px 0 0}";
  document.head.appendChild(s);

  var split = document.createElement("div");
  split.className = "pb-split";
  split.innerHTML = '<img alt="People learning together" src="' + img + photo + '">' +
    "<div><h2>What you can do here</h2><ul>" +
    "<li>Offer a skill you already know</li><li>Ask to learn a new one</li>" +
    "<li>Join a team project</li><li>Collect reviews for your portfolio</li></ul></div>";

  var faq = document.createElement("div");
  faq.className = "pb-faq";
  faq.innerHTML = "<h2>Common questions</h2>" + [
    ["What are skill credits?", "You get 50 on sign up. An accepted request transfers 10."],
    ["How do I find a partner?", "Add your skills, then open Recommendations and send a request."],
    ["How do projects work?", "Create or join a team project. An approved project gives members 20 credits."]
  ].map(function (q) {
    return "<details><summary>" + q[0] + "</summary><p>" + q[1] + "</p></details>";
  }).join("");

  cta.before(split, faq);
});