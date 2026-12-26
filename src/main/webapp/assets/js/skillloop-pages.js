// SkillLoop: baaki pages sathi banner, My Skills sathi stats ani tips
document.addEventListener("DOMContentLoaded", function () {
  var pages = {
    "My Skills": ["🎯", "Your skill shelf", "Add what you can teach and what you want to learn."],
    "Add New Skill": ["➕", "Add a new skill", "An honest level helps you get better matches."],
    "Recommendations": ["🤝", "Your matches", "Matches improve as you add more skills."],
    "Skill Requests": ["📨", "Skill requests", "Reply to requests and follow the ones you sent."],
    "Notifications": ["🔔", "Stay updated", "News about your requests and projects."],
    "Create Project": ["🚀", "Start a project", "A clear title and goal attract teammates."],
    "Explore Projects": ["🔎", "Find a project", "Join a team and learn by building."],
    "Portfolio": ["💼", "Your work", "Show what you have built and learned."],
    "Reviews": ["⭐", "Reviews", "Feedback from people you worked with."],
    "Skill Credits History": ["💰", "Your credits", "See how you earned and used credits."]
  };
  var title = document.title.split("|")[0].trim();
  var h1 = document.querySelector("h1, h2");
  var info = pages[title] || (h1 && pages[h1.textContent.trim()]);
  if (!h1 || !info) return;

  var style = document.createElement("style");
  style.textContent =
    ".sl-band{display:flex;align-items:center;gap:20px;padding:22px 28px;margin:12px 0 20px;border-radius:18px;color:#fff;background:linear-gradient(120deg,#1e1b4b,#4f46e5 65%,#0d9488)}" +
    ".sl-band>span{font-size:52px}.sl-band b{display:block;font-size:22px}" +
    ".sl-row{display:grid;grid-template-columns:repeat(auto-fit,minmax(200px,1fr));gap:16px;margin:20px 0}" +
    ".sl-tile{background:#fff;border:1px solid #d9ddec;border-top:4px solid #4f46e5;border-radius:16px;padding:18px}" +
    ".sl-tile strong{display:block;font-size:30px;color:#1e1b4b}";
  document.head.appendChild(style);

  function make(cls, html) {
    var d = document.createElement("div");
    d.className = cls;
    d.innerHTML = html;
    return d;
  }
  h1.after(make("sl-band", "<span>" + info[0] + "</span><div><b>" + info[1] + "</b>" + info[2] + "</div>"));

  // Add New Skill: skill shortcuts, preview ani level guide
  var selects = document.querySelectorAll("form select");
  if (/\/skills\/add\/?$/.test(location.pathname) && selects.length >= 3) {
    var form = selects[0].form;
    var box = form.closest(".card") || form;
    style.textContent +=
      ".sl-two{display:flex;flex-wrap:wrap;gap:24px;align-items:flex-start}" +
      ".sl-two>.sl-main{flex:2 1 400px;max-width:none!important;margin:0!important}.sl-two>.sl-help{flex:1 1 260px}" +
      ".sl-chip{margin:4px;padding:6px 14px!important;border:1px solid #4f46e5;background:#fff;color:#3730a3;border-radius:20px!important}";
    var two = make("sl-two", "");
    box.before(two);
    box.classList.add("sl-main");
    two.appendChild(box);
    two.appendChild(make("sl-tile sl-help",
      "<b>Which level?</b><p>Beginner: you know the basics.<br>Intermediate: you can build small projects.<br>Higher: you can guide others.</p>" +
      "<b>OFFER or WANT?</b><p>OFFER means you can teach it. WANT means you wish to learn it.</p>"));

    var preview = make("sl-tile", "");
    var chips = make("sl-tile", "<b>Quick pick</b><br>");
    Array.from(selects[0].options).filter(function (o) { return o.value; }).slice(0, 10).forEach(function (o) {
      var b = document.createElement("button");
      b.type = "button";
      b.className = "sl-chip";
      b.textContent = o.text;
      b.onclick = function () { selects[0].value = o.value; show(); };
      chips.appendChild(b);
    });
    var row = make("sl-row", "");
    row.append(preview, chips);
    two.after(row);
    function show() {
      var t = Array.from(selects).map(function (s) { return s.selectedOptions[0] ? s.selectedOptions[0].text : ""; });
      preview.textContent = "You are adding: " + t[0] + " | " + t[1] + " | " + t[2];
    }
    form.addEventListener("change", show);
    show();
  }

  if (title !== "My Skills" && h1.textContent.trim() !== "My Skills") return;
  var rows = Array.from(document.querySelectorAll("table tbody tr")).filter(function (r) {
    return r.cells.length > 2;
  });
  function count(word) {
    return rows.filter(function (r) { return word.test(r.cells[2].textContent); }).length;
  }
  function tile(label, value) {
    return '<div class="sl-tile">' + label + "<strong>" + value + "</strong></div>";
  }
  document.querySelector(".sl-band").after(make("sl-row",
    tile("Total skills", rows.length) +
    tile("I can teach", count(/teach|offer/i)) +
    tile("I want to learn", count(/learn|want/i))));

  h1.parentElement.appendChild(make("sl-row",
    '<div class="sl-tile"><b>Step 1</b><br>Add a skill you know, such as Java or SQL.</div>' +
    '<div class="sl-tile"><b>Step 2</b><br>Add a skill you want to learn, such as React.</div>' +
    '<div class="sl-tile"><b>Step 3</b><br>Open Recommendations and send a request.</div>'));
});
document.addEventListener("DOMContentLoaded", function () {
  if (!/\/projects\/create\/?$/.test(location.pathname)) return;
  var area = document.querySelector("textarea");
  if (!area || !area.form) return;
  var form = area.form, box = form.closest(".card") || form;
  var f = form.querySelectorAll("input:not([type=hidden]), textarea, select");

  var wrap = document.createElement("div");
  wrap.style.cssText = "display:flex;flex-wrap:wrap;gap:24px;align-items:flex-start";
  box.before(wrap);
  wrap.appendChild(box);
  box.style.cssText += ";flex:2 1 420px;margin:0";

  var side = document.createElement("div");
  side.style.cssText = "flex:1 1 300px;background:#fff;border:1px solid #d9ddec;border-top:4px solid #4f46e5;border-radius:16px;padding:22px";
  side.innerHTML = "<h5>\uD83D\uDC40 Live preview</h5><div></div><hr>" +
    "<h5>\uD83D\uDCA1 Tips</h5><ul><li>Keep the title short.</li><li>Explain the goal clearly.</li><li>List only the skills you need.</li></ul>";
  wrap.appendChild(side);
  var view = side.querySelector("div");

  function show() {
    view.textContent = "";
    ["Title", "Description", "Category", "Skills", "Team size", "Deadline"].forEach(function (name, i) {
      var p = document.createElement("p");
      p.textContent = name + ": " + ((f[i] && f[i].value) || "-");
      view.appendChild(p);
    });
  }

  var b = document.createElement("button");
  b.type = "button";
  b.className = "btn btn-primary";
  b.textContent = "Fill sample";
  b.onclick = function () {
    ["SkillLoop Mobile App", "Build a mobile version of SkillLoop so users can exchange skills from their phones.",
      "Mobile Development", "Java, MySQL, React", "4", "2027-03-31"].forEach(function (v, i) {
      if (f[i]) f[i].value = v;
    });
    show();
  };
  side.appendChild(b);
  form.addEventListener("input", show);
  show();
});
