document.addEventListener("DOMContentLoaded", function () {
  if (!/\/portfolio\/?$/.test(location.pathname)) return;
  var h1 = document.querySelector("h1, h2"), tables = document.querySelectorAll("table");
  var card = Array.from(document.querySelectorAll(".card")).find(function (c) {
    return c.textContent.indexOf("Average rating") >= 0;
  });
  if (!h1 || !card || tables.length < 3) return;

  var s = document.createElement("style");
  s.textContent =
    ".card.pf-head{display:flex!important;flex-direction:row!important;flex-wrap:wrap;align-items:center;gap:24px;padding:30px!important;border:0!important;background:linear-gradient(120deg,#1e1b4b,#4f46e5)!important;color:#fff!important}" +
    ".pf-head *{color:#fff!important;margin-bottom:4px}" +
    ".pf-face{width:96px;height:96px;line-height:96px;text-align:center;border-radius:50%;background:#fbbf24;font-size:36px;font-weight:800}" +
    ".pf-face.pf-face{color:#1e1b4b!important}" +
    ".pf-row{display:grid;grid-template-columns:repeat(auto-fit,minmax(180px,1fr));gap:16px;margin:20px 0}" +
    ".pf-tile{background:#fff;border:1px solid #d9ddec;border-top:4px solid #fbbf24;border-radius:16px;padding:18px}" +
    ".pf-tile strong{display:block;font-size:30px;color:#1e1b4b}" +
    "table thead th{background:#1e1b4b!important;color:#fff!important;padding:12px!important}" +
    ".pf-empty{text-align:center;padding:18px}.pf-empty a{display:inline-block;margin-top:10px}";
  document.head.appendChild(s);

  var name = (card.querySelector("h2,h3,h4,h5") || card).textContent.trim();
  var face = document.createElement("div");
  face.className = "pf-face";
  face.textContent = name.split(/\s+/).slice(0, 2).map(function (w) { return w[0]; }).join("");
  var info = document.createElement("div");
  var body = card.querySelector(".card-body") || card;
  while (body.firstChild) info.appendChild(body.firstChild);
  card.textContent = "";
  card.classList.add("pf-head");
  card.append(face, info);

  function rows(t) {
    return Array.from(t.querySelectorAll("tbody tr")).filter(function (r) { return r.cells.length > 1; }).length;
  }
  var stats = document.createElement("div");
  stats.className = "pf-row";
  stats.innerHTML = ["Skills", "Projects", "Reviews"].map(function (label, i) {
    return '<div class="pf-tile">' + label + "<strong>" + rows(tables[i]) + "</strong></div>";
  }).join("");
  card.after(stats);

  [["Add your skills to show what you can do.", "Add Skill"],
   ["Join a team project to show your work.", "Explore Projects"],
   ["Reviews appear after you complete a project.", ""]].forEach(function (e, i) {
    if (rows(tables[i])) return;
    var cell = tables[i].querySelector("tbody td");
    if (!cell) return;
    cell.textContent = "";
    var box = document.createElement("div");
    box.className = "pf-empty";
    box.textContent = e[0];
    var link = Array.from(document.querySelectorAll("a")).find(function (a) { return a.textContent.trim() === e[1]; });
    if (link) {
      var a = document.createElement("a");
      a.className = "btn btn-primary";
      a.href = link.href;
      a.textContent = e[1];
      box.append(document.createElement("br"), a);
    }
    cell.appendChild(box);
  });
});