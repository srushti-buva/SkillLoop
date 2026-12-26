document.addEventListener("DOMContentLoaded", function () {
  if (!/\/recommendations\/?$/.test(location.pathname)) return;
  var table = document.querySelector("table"), h1 = document.querySelector("h1, h2");
  if (!table || !h1) return;
  var rows = Array.from(table.querySelectorAll("tbody tr")).filter(function (r) { return r.cells.length >= 4; });

  var style = document.createElement("style");
  style.textContent =
    ".rc-top{padding:24px 28px;border-radius:18px;color:#fff;margin:12px 0 20px;background:linear-gradient(120deg,#1e1b4b,#4f46e5 65%,#0d9488)}" +
    ".rc-top b{display:block;font-size:22px}" +
    ".rc-grid{display:grid;grid-template-columns:repeat(auto-fill,minmax(280px,1fr));gap:20px;margin-top:20px}" +
    ".rc-card{background:#fff;border:1px solid #d9ddec;border-radius:18px;padding:22px;text-align:center;box-shadow:0 8px 24px rgba(30,27,75,.08)}" +
    ".rc-face{width:72px;height:72px;line-height:72px;margin:0 auto 10px;border-radius:50%;background:#fbbf24;color:#1e1b4b;font-size:26px;font-weight:700}" +
    ".rc-tag{display:inline-block;margin:6px 4px 14px;padding:4px 12px;border-radius:20px;background:#e9ebfb;color:#3730a3;font-weight:600}" +
    ".rc-card form{display:flex;flex-wrap:wrap;gap:8px;justify-content:center}.rc-card input{width:100%}";
  document.head.appendChild(style);

  function make(tag, cls, text) {
    var e = document.createElement(tag);
    e.className = cls;
    if (text) e.textContent = text;
    return e;
  }
  var top = make("div", "rc-top");
  top.append(make("b", "", "🤝 Your matches: " + rows.length), "Send a request to start learning. Each accepted request uses 10 credits.");
  h1.after(top);
  if (!rows.length) return;

  var search = make("input", "form-control");
  search.placeholder = "Search by name or skill";
  var grid = make("div", "rc-grid");
  rows.forEach(function (r) {
    var c = r.cells, name = c[0].textContent.trim();
    var card = make("div", "rc-card");
    var initials = name.split(/\s+/).slice(0, 2).map(function (w) { return w[0]; }).join("");
    card.append(make("div", "rc-face", initials), make("h4", "", name),
      make("span", "rc-tag", c[1].textContent.trim()), make("span", "rc-tag", c[2].textContent.trim()));
    while (c[3].firstChild) card.appendChild(c[3].firstChild);
    card.dataset.find = (name + " " + c[1].textContent).toLowerCase();
    grid.appendChild(card);
  });
  search.oninput = function () {
    var q = search.value.toLowerCase();
    Array.from(grid.children).forEach(function (card) {
      card.style.display = card.dataset.find.includes(q) ? "" : "none";
    });
  };
  top.after(search, grid);
  (table.closest(".card") || table).style.display = "none";
});