const result = document.getElementById("result");
const loadUsersButton = document.getElementById("load-users");

function loadUsers() {
  result.textContent = "Loading...";

  fetch("https://jsonplaceholder.typicode.com/users")
    .then((response) => {
      if (!response.ok) {
        throw new Error(`Request failed: ${response.status}`);
      }
      return response.json();
    })
    .then((users) => {
      result.textContent = "";

      users.forEach((user) => {
        const card = document.createElement("article");
        const name = document.createElement("h2");
        const email = document.createElement("p");
        const city = document.createElement("p");

        name.textContent = user.name;
        email.textContent = user.email;
        city.textContent = user.address.city;

        card.append(name, email, city);
        result.appendChild(card);
      });
    })
    .catch((error) => {
      result.textContent = `Error: ${error.message}`;
    });
}

loadUsersButton.addEventListener("click", loadUsers);
