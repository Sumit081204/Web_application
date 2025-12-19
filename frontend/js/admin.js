const BASE = "http://localhost:8080";

/* =========================
   ADD PROJECT
========================= */
document.getElementById("projectForm").addEventListener("submit", function (e) {
  e.preventDefault();

  const fd = new FormData();
  fd.append("name", document.getElementById("pname").value);
  fd.append("description", document.getElementById("pdesc").value);
  fd.append("image", document.getElementById("pimage").files[0]);

  fetch(BASE + "/api/projects", {
    method: "POST",
    body: fd
  })
    .then(res => {
      if (!res.ok) throw new Error("Project failed");
      alert("Project added successfully");
      this.reset();
    })
    .catch(err => alert(err.message));
});

/* =========================
   ADD CLIENT
========================= */
document.getElementById("clientForm").addEventListener("submit", function (e) {
  e.preventDefault();

  const fd = new FormData();
  fd.append("name", document.getElementById("cname").value);
  fd.append("description", document.getElementById("cdesc").value);
  fd.append("designation", document.getElementById("cdesig").value);
  fd.append("image", document.getElementById("cimage").files[0]);

  fetch(BASE + "/api/clients", {
    method: "POST",
    body: fd
  })
    .then(res => {
      if (!res.ok) throw new Error("Client failed");
      alert("Client added successfully");
      this.reset();
    })
    .catch(err => alert(err.message));
});

/* =========================
   LOAD CONTACTS
========================= */
fetch(BASE + "/api/contact")
  .then(res => res.json())
  .then(data => {
    const table = document.getElementById("contactTable");
    table.innerHTML =
      "<tr><th>Name</th><th>Email</th><th>Mobile</th><th>City</th></tr>";

    data.forEach(c => {
      table.innerHTML += `
        <tr>
          <td>${c.fullName}</td>
          <td>${c.email}</td>
          <td>${c.mobile}</td>
          <td>${c.city}</td>
        </tr>
      `;
    });
  });

/* =========================
   LOAD NEWSLETTER EMAILS
========================= */
fetch(BASE + "/api/newsletter")
  .then(res => res.json())
  .then(data => {
    const ul = document.getElementById("newsletterList");
    ul.innerHTML = "";

    data.forEach(n => {
      ul.innerHTML += `<li>${n.email}</li>`;
    });
  });
