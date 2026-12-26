// SkillLoop profile page: live preview + completion bar
document.addEventListener("DOMContentLoaded", function () {
  if (!/\/profile\/?$/.test(location.pathname)) return;
  var area = document.querySelector("textarea");
  if (!area || !area.form) return;
  var form = area.form;
  var box = form.closest(".card") || form;
  var fields = form.querySelectorAll("input:not([type=hidden]):not([type=submit]), textarea");

  var style = document.createElement("style");
  style.textContent =
    ".sl-two{display:flex;flex-wrap:wrap;gap:24px;align-items:flex-start}" +
    ".sl-two>.sl-form{flex:2 1 420px;max-width:none!important;margin:0!important}" +
    ".sl-side{flex:1 1 280px;position:sticky;top:20px;background:#fff;border-radius:20px;overflow:hidden;text-align:center;box-shadow:0 8px 24px rgba(30,27,75,.1)}" +
    ".sl-cover{height:100px;background:linear-gradient(120deg,#1e1b4b,#4f46e5 65%,#0d9488)}" +
    ".sl-avatar{width:96px;height:96px;margin:-48px auto 12px;border-radius:50%;border:5px solid #fff;background:#fbbf24;color:#1e1b4b;font:700 32px/86px sans-serif}" +
    ".sl-info{padding:0 20px 24px;overflow-wrap:anywhere}.sl-info h3{margin:0 0 4px}.sl-info p{margin:0 0 10px}" +
    ".sl-bar{height:10px;border-radius:10px;background:#e9ebfb;overflow:hidden;margin:16px 0 6px}.sl-bar i{display:block;height:100%;background:#0d9488}";
  document.head.appendChild(style);

  var wrap = document.createElement("div");
  wrap.className = "sl-two";
  box.parentNode.insertBefore(wrap, box);
  box.classList.add("sl-form");
  wrap.appendChild(box);

  var side = document.createElement("aside");
  side.className = "sl-side";
  side.style.setProperty("background", "#fff", "important");
  side.innerHTML = '<div class="sl-cover"></div><div class="sl-avatar"></div><div class="sl-info">' +
    '<h3></h3><p></p><p></p><div class="sl-bar"><i></i></div><small></small></div>';
  wrap.appendChild(side);

  var name = side.querySelector("h3");
  name.style.setProperty("color", "#1e1b4b", "important");
  var lines = side.querySelectorAll("p");

  function update() {
    var v = Array.from(fields).map(function (f) { return f.value.trim(); });
    name.textContent = v[0] || "Your name";
    side.querySelector(".sl-avatar").textContent =
      (v[0] || "?").split(/\s+/).slice(0, 2).map(function (w) { return w[0]; }).join("").toUpperCase();
    lines[0].textContent = v[1] || "Add a headline";
    lines[1].textContent = "📍 " + (v[3] || "Add your location");
    var pct = Math.round(v.filter(Boolean).length * 100 / v.length);
    side.querySelector(".sl-bar i").style.width = pct + "%";
    side.querySelector("small").textContent = "Profile " + pct + "% complete";
  }
  form.addEventListener("input", update);
  update();
});
