const API = "/optimizar";
const itemsDiv = document.getElementById("items");
const addBtn = document.getElementById("add");
const clearBtn = document.getElementById("clear");
const calcBtn = document.getElementById("calc");
const errorBox = document.getElementById("error");
const capacidadInput = document.getElementById("capacidad");
const table = document.getElementById("resultTable");
const tbody = table.querySelector("tbody");
const resumen = document.getElementById("resultResumen");
const canvas = document.getElementById("chart");

function itemRow(nombre="", peso="", ganancia="") {
  const row = document.createElement("div");
  row.className = "item-grid";
  row.innerHTML = `
    <input placeholder="Nombre" value="${nombre}">
    <input type="number" min="0" placeholder="Costo (peso)" value="${peso}">
    <input type="number" min="0" placeholder="Ganancia" value="${ganancia}">
    <button class="remove">✕</button>
  `;
  row.querySelector(".remove").onclick = () => row.remove();
  itemsDiv.appendChild(row);
}

addBtn.onclick = () => itemRow();
clearBtn.onclick = () => { itemsDiv.innerHTML=""; resumen.innerHTML=""; tbody.innerHTML=""; table.hidden=true; errorBox.hidden=true; clearChart(); };
calcBtn.onclick = async () => {
  try {
    errorBox.hidden = true;
    const capacidad = parseInt(capacidadInput.value ?? "0", 10);
    const objetos = Array.from(itemsDiv.children).map(row => {
      const [n, p, g] = row.querySelectorAll("input");
      return { nombre: n.value.trim(), peso: Number(p.value), ganancia: Number(g.value) };
    });
    const resp = await fetch(API, { method:"POST", headers:{"Content-Type":"application/json"}, body: JSON.stringify({ capacidad, objetos })});
    const data = await resp.json();
    if (!resp.ok) throw new Error(data.error || JSON.stringify(data));
    tbody.innerHTML = `<tr><td>{ ${data.seleccionados.join(", ")} }</td><td>${data.ganancia_total}</td><td>${data.peso_total}</td></tr>`;
    table.hidden = false;
    resumen.innerHTML = `<span class="badge">Capacidad: ${capacidad.toLocaleString()}</span> <span class="badge">Proyectos: ${objetos.length}</span>`;
    drawChart(objetos, data.seleccionados);
  } catch (e) {
    errorBox.hidden = false;
    errorBox.textContent = "Error: " + e.message;
  }
};

function clearChart() { const ctx = canvas.getContext("2d"); ctx.clearRect(0,0,canvas.width,canvas.height); }
function drawChart(objetos, seleccionados) {
  clearChart();
  const ctx = canvas.getContext("2d");
  const sel = objetos.filter(o => seleccionados.includes(o.nombre));
  if (sel.length === 0) return;
  const max = Math.max(...sel.map(s=>s.ganancia));
  const margin = 20, w = canvas.width, h = canvas.height;
  const barW = (w - margin*2) / sel.length * 0.8;
  sel.forEach((s, i) => {
    const x = margin + i * ((w - margin*2) / sel.length) + ((w - margin*2) / sel.length - barW)/2;
    const barH = (s.ganancia / max) * (h - margin*2);
    const y = h - margin - barH;
    ctx.fillRect(x, y, barW, barH);
    ctx.fillText(s.nombre, x, h - 5);
  });
}

// datos por defecto del enunciado
[["A",2000,1500],["B",4000,3500],["C",5000,4000],["D",3000,2500]].forEach(([n,p,g]) => itemRow(n,p,g));
