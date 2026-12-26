// SkillLoop dashboard: banner, chitra, quick actions
document.addEventListener("DOMContentLoaded", function () {
  if (!/\/dashboard\/?$/.test(location.pathname)) return;
  var h1 = document.querySelector("h1, h2");
  if (!h1) return;
  var page = h1.parentElement;

  // sidebar madhlya link cha href vaparto, mhanje URL chukat nahi
  function href(text) {
    var a = Array.from(document.querySelectorAll("a")).find(function (x) {
      return x.textContent.trim() === text;
    });
    return a ? a.getAttribute("href") : "#";
  }

  var style = document.createElement("style");
  style.textContent =
    ".sl-hero{display:flex;flex-wrap:wrap;align-items:center;justify-content:space-between;gap:16px;padding:28px 32px;margin-bottom:24px;border-radius:20px;color:#fff;background:linear-gradient(120deg,#1e1b4b,#4f46e5 65%,#0d9488)}" +
    ".sl-hero h2{color:#fff;margin:0 0 8px}.sl-hero p{margin:0 0 16px;max-width:46ch}" +
    ".sl-hero a{display:inline-block;background:#fff;color:#1e1b4b;padding:10px 20px;border-radius:10px;font-weight:600;text-decoration:none}" +
    ".sl-hero svg{width:220px;max-width:100%}" +
    ".sl-grid{display:grid;grid-template-columns:repeat(auto-fit,minmax(220px,1fr));gap:18px;margin-top:24px}" +
    ".sl-box{display:block;background:#fff;border:1px solid #d9ddec;border-radius:16px;padding:20px;text-decoration:none;color:#172033;box-shadow:0 8px 24px rgba(30,27,75,.07)}" +
    "a.sl-box:hover{border-color:#4f46e5;color:#172033}.sl-box span{font-size:34px}.sl-box b{display:block;font-size:18px;margin:8px 0 4px}";
  document.head.appendChild(style);

  var art = '<svg viewBox="0 0 220 140" aria-hidden="true">' +
    '<path d="M55 40C90 5 130 5 165 40M165 100C130 135 90 135 55 100" fill="none" stroke="#fbbf24" stroke-width="6" stroke-linecap="round" stroke-dasharray="2 14"/>' +
    '<g fill="#fff"><circle cx="50" cy="55" r="18"/><path d="M20 108q30-50 60 0z"/><circle cx="170" cy="55" r="18"/><path d="M140 108q30-50 60 0z"/></g>' +
    '<circle cx="110" cy="70" r="20" fill="#fbbf24"/><path d="M101 70l7 7 12-14" fill="none" stroke="#1e1b4b" stroke-width="5"/></svg>';

  var hero = document.createElement("div");
  hero.className = "sl-hero";
  hero.innerHTML = '<div><h2>Share a skill, learn a skill</h2><p>Add what you know and find people who can teach you what you want to learn.</p>' +
    '<a href="' + href("Add Skill") + '">Add your first skill</a></div>' + art;
  page.insertBefore(hero, h1.nextSibling);

  function box(icon, title, text, link) {
    var tag = link ? "a" : "div";
    return "<" + tag + ' class="sl-box"' + (link ? ' href="' + href(link) + '"' : "") + "><span>" + icon + "</span><b>" + title + "</b>" + text + "</" + tag + ">";
  }

  var grid = document.createElement("div");
  grid.className = "sl-grid";
  grid.innerHTML =
    box("🤝", "Find a partner", "See people who match your skills.", "Recommendations") +
    box("🚀", "Start a project", "Build something with a team.", "Create Project") +
    box("🔎", "Join a project", "Browse open projects.", "Explore Projects") +
	box("\uD83D\uDCB0", "How credits work", "Signup 50. Accepted request transfers 10. Approved project gives members 20.");
	  page.appendChild(grid);
	});