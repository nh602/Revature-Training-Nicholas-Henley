const postIdInput = document.getElementById("post-id");
const loadPostButton = document.getElementById("load-post");
const loadThreeButton = document.getElementById("load-three");
const loading = document.getElementById("loading");
const result = document.getElementById("result");

async function getPostAsync(id) {
  loading.hidden = false;

  try {
    const response = await fetch(
      `https://jsonplaceholder.typicode.com/posts/${id}`,
    );

    if (!response.ok) {
      throw new Error(`HTTP ${response.status}`);
    }

    const post = await response.json();
    const title = document.createElement("h2");
    const body = document.createElement("p");
    title.textContent = post.title;
    body.textContent = post.body;
    result.replaceChildren(title, body);
  } catch (error) {
    const status = error.message.match(/HTTP (\d+)/)?.[1];
    result.textContent =
      status === "404" ? "Post not found (404)" : `Error: ${error.message}`;
  } finally {
    loading.hidden = true;
  }
}

async function loadPostsSequentially() {
  for (const id of [1, 2, 3]) {
    try {
      const response = await fetch(
        `https://jsonplaceholder.typicode.com/posts/${id}`,
      );

      if (!response.ok) {
        throw new Error(`HTTP ${response.status}`);
      }

      const post = await response.json();
      console.log(post.title);
    } catch (error) {
      console.error(error.message);
    }
  }
}

loadPostButton.addEventListener("click", () => {
  getPostAsync(postIdInput.value);
});

loadThreeButton.addEventListener("click", loadPostsSequentially);
