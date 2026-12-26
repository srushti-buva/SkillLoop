document.addEventListener("DOMContentLoaded", function () {
  if (!/\/reviews\/?$/.test(location.pathname)) return;
  var h1 = document.querySelector("h1, h2"), select = document.querySelector("select");
  var tables = document.querySelectorAll("table");
  if (!h1 || !select || tables.length < 2) return;

  var s = document.createElement("style");
  s.textContent =
    ".rv-top{padding:26px 30px;border-radius:18px;color:#fff;margin:12px 0 20px;background:linear-gradient(120deg,#1e1b4b,#4f46e5)}" +
    ".rv-top b{display:block;font-size:22px}" +
    ".rv-row{display:grid;grid-template-columns:repeat(auto-fit,minmax(200px,1fr));gap:16px;margin-bottom:20px}" +
    ".rv-tile{background:#fff;border:1px solid #d9ddec;border-top:4px solid #fbbf24;border-radius:16px;padding:18px}" +
    ".rv-tile strong{display:block;font-size:30px;color:#1e1b4b}" +
    ".rv-two{display:flex;flex-wrap:wrap;gap:20px;margin-bottom:20px}" +
    ".rv-two>.rv-form{flex:1 1 380px;max-width:none!important;margin:0!important}.rv-two>.rv-tile{flex:1 1 320px}";
  document.head.appendChild(s);

  function make(cls, html) {
    var d = document.createElement("div");
    d.className = cls;
    d.innerHTML = html;
    return d;
  }
  function count(t) {
    return Array.from(t.querySelectorAll("tbody tr")).filter(function (r) { return r.cells.length >= 4; }).length;
  }

  var avg = "0.0";
  Array.from(h1.parentElement.children).forEach(function (el) {
    if (el.textContent.trim().indexOf("Average rating") === 0) {
      avg = el.textContent.split(":")[1].trim();
      el.style.display = "none";
    }
  });

  var top = make("rv-top", "<b>\u2B50 Your reputation</b>Good reviews help others trust you as a learning partner.");
  var stats = make("rv-row",
    '<div class="rv-tile">Average rating<strong>' + avg + " / 5</strong></div>" +
    '<div class="rv-tile">Reviews received<strong>' + count(tables[0]) + "</strong></div>" +
    '<div class="rv-tile">Reviews given<strong>' + count(tables[1]) + "</strong></div>");
  h1.after(top, stats);

  var card = select.closest(".card") || select.form;
  var two = make("rv-two", "");
  card.before(two);
  card.classList.add("rv-form");
  two.append(card, make("rv-tile",
    "<b>How to get your first review</b><ol class='mt-2 mb-0'><li>Create or join a project.</li>" +
    "<li>Complete the project with your team.</li><li>Choose it here and load the team.</li><li>Rate your teammates.</li></ol>"));
});