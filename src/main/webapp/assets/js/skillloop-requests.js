document.addEventListener("DOMContentLoaded", function () {
  if (!/\/requests\/?$/.test(location.pathname)) return;
  var table = document.querySelector("table"), h1 = document.querySelector("h1, h2");
  if (!table || !h1) return;
  var rows = Array.from(table.querySelectorAll("tbody tr")).filter(function (r) { return r.cells.length >= 6; });

  var style = document.createElement("style");
  style.textContent =
    ".rq-top{padding:24px 28px;border-radius:18px;color:#fff;margin:12px 0 20px;background:linear-gradient(120deg,#1e1b4b,#4f46e5 65%,#0d9488)}" +
    ".rq-top b{display:block;font-size:22px}" +
    ".rq-bar{display:flex;flex-wrap:wrap;gap:10px;margin-bottom:20px}" +
    ".rq-tab{padding:8px 18px;border-radius:20px;border:1px solid #4f46e5;background:#fff;color:#3730a3;font-weight:600}" +
    ".rq-tab.on{background:#4f46e5;color:#fff}" +
    ".rq-grid{display:grid;grid-template-columns:repeat(auto-fill,minmax(300px,1fr));gap:18px}" +
    ".rq-card,.rq-step{background:#fff;border:1px solid #d9ddec;border-radius:18px;padding:20px;box-shadow:0 8px 24px rgba(30,27,75,.08)}" +
    ".rq-head{display:flex;gap:12px;align-items:center}" +
    ".rq-face{flex:0 0 52px;height:52px;line-height:52px;text-align:center;border-radius:50%;background:#fbbf24;color:#1e1b4b;font-weight:700;font-size:20px}" +
    ".rq-msg{margin:14px 0;padding:12px;border-radius:12px;background:#f1f3fc}" +
    ".rq-badge{display:inline-block;padding:4px 12px;border-radius:20px;font-weight:600;margin-right:8px}" +
    ".rq-act{display:flex;flex-wrap:wrap;gap:8px;margin-top:14px}" +
    ".rq-steps{display:grid;grid-template-columns:repeat(auto-fit,minmax(200px,1fr));gap:16px;margin-top:24px}";
  document.head.appendChild(style);

  function make(cls, text) {
    var d = document.createElement("div");
    d.className = cls;
    if (text) d.textContent = text;
    return d;
  }
  var colors = { PENDING: ["#b45309", "#fef3c7"], ACCEPTED: ["#047857", "#d1fae5"], REJECTED: ["#b91c1c", "#fee2e2"] };

  var cards = rows.map(function (r) {
    var c = r.cells;
    var t = Array.from(c).map(function (x) { return x.textContent.trim(); });
    var status = t[4].toUpperCase(), color = colors[status] || ["#334155", "#e2e8f0"];
    var card = make("rq-card"), head = make("rq-head"), who = make("");
    who.append(make("fw-bold", t[0] + " \u2192 " + t[1]), make("", "Skill: " + t[2]));
    head.append(make("rq-face", t[0].charAt(0)), who);
    var badge = make("rq-badge", status);
    badge.style.color = color[0];
    badge.style.background = color[1];
    var act = make("rq-act");
    while (c[5].firstChild) act.appendChild(c[5].firstChild);
    card.append(head, make("rq-msg", t[3] || "No message"), badge, act);
    card.dataset.status = status;
    return card;
  });

  var top = make("rq-top");
  top.append(Object.assign(document.createElement("b"), { textContent: "\uD83D\uDCE8 Skill requests" }),
    "Accept a request to share your skill, or follow the ones you sent.");
  var bar = make("rq-bar"), grid = make("rq-grid");
  grid.append.apply(grid, cards);
  var none = make("rq-step", "No requests here yet.");

  function show(status) {
    var seen = 0;
    cards.forEach(function (card) {
      var ok = status === "ALL" || card.dataset.status === status;
      card.style.display = ok ? "" : "none";
      if (ok) seen++;
    });
    none.style.display = seen ? "none" : "";
    Array.from(bar.children).forEach(function (b) { b.classList.toggle("on", b.dataset.key === status); });
  }

  ["ALL", "PENDING", "ACCEPTED", "REJECTED"].forEach(function (key) {
    var n = cards.filter(function (card) { return key === "ALL" || card.dataset.status === key; }).length;
    var b = document.createElement("button");
    b.type = "button";
    b.className = "rq-tab";
    b.dataset.key = key;
    b.textContent = key.charAt(0) + key.slice(1).toLowerCase() + " (" + n + ")";
    b.onclick = function () { show(key); };
    bar.appendChild(b);
  });

  var steps = make("rq-steps");
  ["1. Find a match in Recommendations.", "2. Send a request with a short message.", "3. Once accepted, 10 credits are transferred."]
    .forEach(function (s) { steps.appendChild(make("rq-step", s)); });

  h1.after(top, bar, grid, none, steps);
  (table.closest(".card") || table).style.display = "none";
  style.textContent +=
    ".rq-wrap{display:flex;flex-wrap:wrap;gap:20px;align-items:stretch}" +
    ".rq-wrap>.rq-grid{flex:2 1 320px;align-content:start}" +
    ".rq-side{flex:1 1 320px}.rq-side li{margin-bottom:8px}" +
    ".rq-cta{display:flex;flex-wrap:wrap;gap:16px;align-items:center;justify-content:space-between;margin-top:24px;padding:28px;border-radius:18px;color:#fff;background:linear-gradient(120deg,#0d9488,#4f46e5)}" +
    ".rq-cta b{display:block;font-size:22px}" +
    ".rq-cta a{background:#fff;color:#1e1b4b;padding:10px 22px;border-radius:10px;font-weight:600;text-decoration:none}";

  var wrap = make("rq-wrap"), side = make("rq-step rq-side");
  side.innerHTML = "<h5>\uD83D\uDCA1 Tips for a good request</h5>" +
    "<ul><li>Say what you want to learn.</li><li>Mention your current level.</li><li>Suggest a time that suits you.</li></ul>" +
    "<b>Sample message</b><div class='rq-msg'>Hi, I am a beginner in Java. Can you help me on weekends?</div>";
  grid.before(wrap);
  wrap.append(grid, side);

  var cta = make("rq-cta"), link = document.querySelector('a[href*="recommendations"]');
  var go = document.createElement("a");
  go.href = link ? link.getAttribute("href") : "recommendations";
  go.textContent = "Find a match";
  cta.innerHTML = "<div><b>\uD83D\uDE80 Ready to learn something new?</b>See people who can teach the skills you want.</div>";
  cta.appendChild(go);
  steps.after(cta);
  show("ALL");
});
document.addEventListener("DOMContentLoaded", function () {
  if (!/\/notifications\/?$/.test(location.pathname)) return;
  var h1 = document.querySelector("h1, h2");
  if (!h1) return;
  var page = h1.parentElement;
  var rows = Array.from(document.querySelectorAll("table tbody tr")).filter(function (r) { return r.cells.length >= 3; });
  var fresh = rows.filter(function (r) { return r.cells[2].textContent.trim() === "New"; }).length;
  var card = "background:#fff;border:1px solid #d9ddec;border-top:4px solid #4f46e5;border-radius:16px;padding:20px";

  function row(items) {
    var d = document.createElement("div");
    d.style.cssText = "display:grid;grid-template-columns:repeat(auto-fit,minmax(220px,1fr));gap:18px;margin:20px 0";
    items.forEach(function (html) {
      var c = document.createElement("div");
      c.style.cssText = card;
      c.innerHTML = html;
      d.appendChild(c);
    });
    return d;
  }
  function stat(label, n) {
    return label + "<b style='display:block;font-size:32px'>" + n + "</b>";
  }
  var stats = row([stat("Total", rows.length), stat("New", fresh), stat("Read", rows.length - fresh)]);
  (document.querySelector(".sl-band") || h1).after(stats);

  page.appendChild(row([
    "<b>📨 Skill requests</b><p>You get news when a request is received or answered.</p>",
    "<b>🚀 Projects</b><p>Follow your team and project updates.</p>",
    "<b>🪙 Credits</b><p>An accepted request transfers 10 credits.</p>".replace("🪙", "💰")
  ]));

  ["Skill Requests", "Explore Projects", "Skill Credits"].forEach(function (name) {
    var link = Array.from(document.querySelectorAll("a")).find(function (a) { return a.textContent.trim() === name; });
    if (!link) return;
    var b = document.createElement("button");
    b.type = "button";
    b.className = "btn btn-primary";
    b.style.cssText = "margin:0 10px 10px 0";
    b.textContent = "Open " + name;
    b.onclick = function () { location.href = link.href; };
    page.appendChild(b);
  });
});