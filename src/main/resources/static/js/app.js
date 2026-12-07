const API = '/api/v1/hostel-students';
const $ = id => document.getElementById(id);
const studentModal = new bootstrap.Modal($('studentModal'));
const deleteModal = new bootstrap.Modal($('deleteModal'));
let deleteId = null;

// Room dropdown: Blocks A-B, floors 1-3, 10 rooms per floor (A-101 ... B-310)
const BLOCKS = ['A', 'B'], FLOORS = [1, 2, 3], ROOMS_PER_FLOOR = 10;
function fillRoomSelect(select) {
  select.innerHTML = '<option value="">-- Select room --</option>' + BLOCKS.map(b =>
    `<optgroup label="Block ${b}">` + FLOORS.flatMap(f =>
      Array.from({ length: ROOMS_PER_FLOOR }, (_, i) => {
        const r = `${b}-${f}${String(i + 1).padStart(2, '0')}`;
        return `<option value="${r}">${r}</option>`;
      })).join('') + '</optgroup>').join('');
}
fillRoomSelect($('roomNo'));
fillRoomSelect($('roomNumber'));

const money = v => 'Rs. ' + Number(v).toLocaleString('en-IN', { minimumFractionDigits: 2, maximumFractionDigits: 2 });
const esc = s => String(s).replace(/[&<>"']/g, c => ({ '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#39;' }[c]));

function showAlert(msg, type = 'success') {
  $('alertBox').innerHTML = `<div class="alert alert-${type} alert-dismissible fade show">${esc(msg)}
    <button class="btn-close" data-bs-dismiss="alert"></button></div>`;
  setTimeout(() => { $('alertBox').innerHTML = ''; }, 4000);
}

// handles 204 No Content safely and turns JSON error bodies into readable messages
async function request(url, options) {
  const res = await fetch(url, options);
  if (res.status === 204) return null;
  const data = await res.json().catch(() => null);
  if (!res.ok) {
    const detail = data && data.errors ? Object.values(data.errors).join(', ') : (data && data.message) || 'Request failed';
    throw new Error(detail);
  }
  return data;
}

function render(list, title) {
  $('tableTitle').textContent = title;
  $('countText').textContent = list.length + ' record(s)';
  $('tbody').innerHTML = list.length ? list.map(s => `
    <tr>
      <td>${s.id}</td><td>${esc(s.studentName)}</td><td>${esc(s.roomNumber)}</td><td>${s.admissionDate}</td>
      <td class="text-end">${money(s.feesPaid)}</td>
      <td class="text-end"><span class="badge badge-pending ${s.pendingFees > 0 ? 'bg-danger' : 'bg-success'}">${money(s.pendingFees)}</span></td>
      <td class="ps-4 text-nowrap">
        <button class="btn btn-sm btn-outline-primary" data-edit="${s.id}">Edit</button>
        <button class="btn btn-sm btn-outline-danger" data-del="${s.id}" data-name="${esc(s.studentName)}">Delete</button>
      </td>
    </tr>`).join('') : '<tr><td colspan="7" class="text-center text-muted">No records found</td></tr>';
}

$('tbody').addEventListener('click', e => {
  const edit = e.target.closest('[data-edit]'), del = e.target.closest('[data-del]');
  if (edit) openEdit(edit.dataset.edit);
  if (del) openDelete(del.dataset.del, del.dataset.name);
});

async function loadAll() {
  try { render(await request(API), 'All Students'); } catch (e) { showAlert(e.message, 'danger'); }
}

async function loadReport(path, params, title) {
  try {
    const qs = params ? '?' + new URLSearchParams(params) : '';
    render(await request(`${API}/reports/${path}${qs}`), title);
  } catch (e) { showAlert(e.message, 'danger'); }
}

$('btnAll').onclick = loadAll;
$('btnPending').onclick = () => loadReport('pending-fees', null, 'Report: Students with Pending Fees');
$('btnRoom').onclick = () => {
  const roomNo = $('roomNo').value.trim();
  if (!roomNo) return showAlert('Select a room number', 'warning');
  loadReport('room', { roomNo }, `Report: Room ${roomNo.toUpperCase()} occupants`);
};
$('btnRange').onclick = () => {
  const start = $('startDate').value, end = $('endDate').value;
  if (!start || !end) return showAlert('Select both start and end dates', 'warning');
  loadReport('admissions', { start, end }, `Report: Admissions ${start} to ${end}`);
};

$('btnAdd').onclick = () => {
  $('studentForm').reset(); fillRoomSelect($('roomNumber')); $('studentId').value = '';
  $('modalTitle').textContent = 'Add Student'; $('formError').classList.add('d-none');
  $('admissionDate').max = new Date().toISOString().split('T')[0];
  studentModal.show();
};

async function openEdit(id) {
  try {
    const s = await request(`${API}/${id}`);
    $('studentId').value = s.id; $('studentName').value = s.studentName;
    // keep older records editable even if their room is not in the dropdown list
    if (![...$('roomNumber').options].some(o => o.value === s.roomNumber)) {
      $('roomNumber').add(new Option(s.roomNumber, s.roomNumber));
    }
    $('roomNumber').value = s.roomNumber;
    $('admissionDate').value = s.admissionDate; $('feesPaid').value = s.feesPaid;
    $('modalTitle').textContent = 'Edit Student'; $('formError').classList.add('d-none');
    studentModal.show();
  } catch (e) { showAlert(e.message, 'danger'); }
}

$('studentForm').onsubmit = async ev => {
  ev.preventDefault();
  const id = $('studentId').value;
  const body = {
    studentName: $('studentName').value.trim(),
    roomNumber: $('roomNumber').value.trim(),
    admissionDate: $('admissionDate').value,
    feesPaid: $('feesPaid').value === '' ? null : Number($('feesPaid').value)
  };
  try {
    await request(id ? `${API}/${id}` : API, {
      method: id ? 'PUT' : 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(body)
    });
    studentModal.hide();
    showAlert(id ? 'Student updated successfully' : 'Student added successfully');
    loadAll();
  } catch (e) {
    $('formError').textContent = e.message; $('formError').classList.remove('d-none');
  }
};

function openDelete(id, name) {
  deleteId = id; $('deleteText').textContent = `Delete ${name}?`; deleteModal.show();
}
$('btnConfirmDelete').onclick = async () => {
  try {
    await request(`${API}/${deleteId}`, { method: 'DELETE' });
    deleteModal.hide(); showAlert('Student deleted'); loadAll();
  } catch (e) { deleteModal.hide(); showAlert(e.message, 'danger'); }
};

loadAll();