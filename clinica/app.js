const API_BASE = 'http://localhost:8080/api';

async function fetchSpecialties() {
  const r = await fetch(`${API_BASE}/specialties`);
  const specs = await r.json();
  const sel = document.getElementById('specialty');
  sel.innerHTML = '<option value="">Selecione uma especialidade</option>' + specs.map(s => `<option value="${s.id}">${s.name}</option>`).join('');
}

async function fetchDoctors() {
  const spec = document.getElementById('specialty').value;
  if (!spec) {
    document.getElementById('doctor').innerHTML = '';
    return;
  }
  const r = await fetch(`${API_BASE}/doctors/specialty/${spec}`);
  const docs = await r.json();
  const sel = document.getElementById('doctor');
  sel.innerHTML = docs.map(d => `<option value="${d.id}">${d.name}${d.hospital ? ` — ${d.hospital}` : ''}</option>`).join('');
}

async function fetchAppointmentTypes() {
  const r = await fetch(`${API_BASE}/appointments/types`);
  const types = await r.json();
  const sel = document.getElementById('type');
  sel.innerHTML = types.map(t => `<option value="${t.value}">${t.description}</option>`).join('');
}

document.getElementById('specialty').addEventListener('change', fetchDoctors);

document.getElementById('appointment-form').addEventListener('submit', async (e) => {
  e.preventDefault();
  const formData = new FormData(e.target);
  const body = Object.fromEntries(formData.entries());

  const r = await fetch(`${API_BASE}/appointments`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(body)
  });

  if (r.ok)
    alert('Agendamento realizado! Você receberá confirmações por e-mail/SMS.');
  else
    alert('Erro ao agendar.');
});

// Inicialização
fetchSpecialties().catch(console.error);
fetchAppointmentTypes().catch(console.error);
