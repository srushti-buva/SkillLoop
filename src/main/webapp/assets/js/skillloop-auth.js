document.addEventListener("DOMContentLoaded", function () {
  var m = location.pathname.match(/\/(login|register|contact)\/?$/);
  var form = document.querySelector("textarea, input[type=password]");
  form = form && form.form;
  if (!m || !form) return;
  var img = "/" + location.pathname.split("/")[1] + "/assets/images/";
  var info = {
    login: ["Welcome back", "Continue learning with your partners.", "team.jpg",
      ["See your skill requests", "Track your team projects", "Check your skill credits"]],
    register: ["Join SkillLoop", "Teach what you know, learn what you need.", "hero.jpg",
      ["50 welcome credits", "Find learning partners", "Build your portfolio"]],
    contact: ["We are here to help", "Send us your question or suggestion.", "hero.jpg",
      ["Help with your account", "Skill and project questions", "Ideas to improve SkillLoop"]]
  }[m[1]];

  var s = document.createElement("style");
  s.textContent =
    ".au-wrap{display:flex;flex-wrap:wrap;max-width:1120px;margin:32px auto;border-radius:22px;overflow:hidden;background:#fff;box-shadow:0 20px 50px rgba(14,42,107,.16)}" +
    ".au-side{flex:1 1 380px;padding:48px;color:#fff;display:flex;flex-direction:column;justify-content:center;background-size:cover;background-position:center}" +
    ".au-side h2{color:#fff!important;font-size:36px;font-weight:800}.au-side p{font-size:18px}" +
    ".au-side li{margin:12px 0;font-size:17px}.au-side li::marker{color:#fbbf24}" +
    ".au-wrap>.au-form{flex:1 1 400px;width:auto!important;max-width:none!important;margin:0!important;padding:40px!important;border:0!important;border-radius:0!important;box-shadow:none!important}";
  document.head.appendChild(s);

  var card = form.closest(".card") || form.parentElement;
  var box = card.closest(".container") || card.parentElement;

  var side = document.createElement("div");
  side.className = "au-side";
  side.style.backgroundImage = "linear-gradient(160deg,rgba(14,42,107,.95),rgba(14,42,107,.7)),url('" + img + info[2] + "')";
  side.innerHTML = "<h2>" + info[0] + "</h2><p>" + info[1] + "</p><ul>" +
    info[3].map(function (t) { return "<li>" + t + "</li>"; }).join("") + "</ul>";

  var wrap = document.createElement("div");
  wrap.className = "au-wrap";
  box.before(wrap);
  card.classList.add("au-form");
  wrap.append(side, card);
  box.querySelectorAll(".alert").forEach(function (a) { card.prepend(a); });
  box.classList.remove("py-5", "mt-5", "my-5");
});