document.addEventListener("DOMContentLoaded", function () {

  const BASE = "http://localhost:8080";

  /* ================= CONTACT FORM ================= */
  document.getElementById("contactForm")
    .addEventListener("submit", function (e) {
      e.preventDefault();

      const fullName = document.getElementById("fullName").value;
      const email = document.getElementById("email").value;
      const mobile = document.getElementById("mobile").value;
      const city = document.getElementById("city").value;

      fetch(BASE + "/api/contact", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ fullName, email, mobile, city })
      })
      .then(res => res.json())
      .then(() => {
        alert("Contact saved");
        this.reset();
      });
    });

  /* ================= NEWSLETTER ================= */
  document.getElementById("newsletterForm")
    .addEventListener("submit", function (e) {
      e.preventDefault();

      const email = document.getElementById("newsletterEmail").value;

      fetch(BASE + "/api/newsletter", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ email })
      })
      .then(res => {
        if (!res.ok) throw new Error("Subscribe failed");
        alert("Subscribed successfully");
        this.reset();
      })
      .catch(err => alert(err.message));
    });

  /* ================= OUR PROJECTS ================= */
  fetch(BASE + "/api/projects")
    .then(res => res.json())
    .then(data => {
      console.log("Projects:", data);

      const projectDiv = document.getElementById("projects");
      projectDiv.innerHTML = "";

      data.forEach(p => {
        projectDiv.innerHTML += `
          <div class="card">
            <img src="${BASE}${p.imageUrl}" alt="project">
            <h3>${p.name}</h3>
            <p>${p.description}</p>
          </div>
        `;
      });
    });

  /* ================= HAPPY CLIENTS ================= */
  fetch(BASE + "/api/clients")
    .then(res => res.json())
    .then(data => {
      console.log("Clients:", data);

      const clientDiv = document.getElementById("clients");
      clientDiv.innerHTML = "";

      data.forEach(c => {
        clientDiv.innerHTML += `
          <div class="card">
            <img src="${BASE}${c.imageUrl}" alt="client">
            <h3>${c.name}</h3>
            <p>${c.description}</p>
            <small>${c.designation}</small>
          </div>
        `;
      });
    });

});
