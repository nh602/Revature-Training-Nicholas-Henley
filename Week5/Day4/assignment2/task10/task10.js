const userIdInput = document.getElementById("user-id");
const showDashboardButton = document.getElementById("show-dashboard");
const result = document.getElementById("result");

async function fetchJson(url) {
  const response = await fetch(url);

  if (!response.ok) {
    throw new Error(`Request failed: ${response.status}`);
  }

  return response.json();
}

async function showDashboard() {
  const id = userIdInput.value;
  result.textContent = "Loading...";

  try {
    console.time("Promise.all");
    const [user, posts, todos] = await Promise.all([
      fetchJson(`https://jsonplaceholder.typicode.com/users/${id}`),
      fetchJson(`https://jsonplaceholder.typicode.com/posts?userId=${id}`),
      fetchJson(`https://jsonplaceholder.typicode.com/todos?userId=${id}`),
    ]);
    console.timeEnd("Promise.all");

    const completed = todos.filter((todo) => todo.completed).length;
    const fragment = document.createDocumentFragment();
    const userHeading = document.createElement("h2");
    const company = document.createElement("p");
    const postCount = document.createElement("p");
    const postList = document.createElement("ul");
    const todoStatus = document.createElement("p");

    userHeading.textContent = user.name;
    company.textContent = `Company: ${user.company.name}`;
    postCount.textContent = `Posts: ${posts.length}`;
    posts.slice(0, 3).forEach((post) => {
      const item = document.createElement("li");
      item.textContent = post.title;
      postList.appendChild(item);
    });
    todoStatus.textContent = `${completed} of ${todos.length} completed`;

    fragment.append(userHeading, company, postCount, postList, todoStatus);
    result.replaceChildren(fragment);

    await compareSequentialRequests(id);
  } catch (error) {
    result.textContent = `Error: ${error.message}`;
  }
}

async function compareSequentialRequests(id) {
  console.time("Sequential awaits");

  try {
    await fetchJson(`https://jsonplaceholder.typicode.com/users/${id}`);
    await fetchJson(`https://jsonplaceholder.typicode.com/posts?userId=${id}`);
    await fetchJson(`https://jsonplaceholder.typicode.com/todos?userId=${id}`);
  } finally {
    console.timeEnd("Sequential awaits");
  }
}

showDashboardButton.addEventListener("click", showDashboard);

// Promise.all starts all three requests together, while sequential awaits wait
// for each response before starting the next. In a typical run, Promise.all
// completes faster; the console.time values show the actual difference.
