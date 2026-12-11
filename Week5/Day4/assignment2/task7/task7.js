const postIdInput = document.getElementById("post-id");
const loadPostButton = document.getElementById("load-post");
const testExampleIdsButton = document.getElementById("test-example-ids");
const result = document.getElementById("result");

function getPost(id) {
  result.textContent = "Loading...";

  return fetch(`https://jsonplaceholder.typicode.com/posts/${id}`)
    .then((response) => {
      if (!response.ok) {
        throw new Error(`HTTP ${response.status}`);
      }
      return response.json();
    })
    .then((post) => {
      const title = document.createElement("h2");
      const body = document.createElement("p");
      title.textContent = post.title;
      body.textContent = post.body;
      result.replaceChildren(title, body);
    })
    .catch((error) => {
      const status = error.message.match(/HTTP (\d+)/)?.[1];
      result.textContent =
        status === "404" ? "Post not found (404)" : `Error: ${error.message}`;
    });
}

loadPostButton.addEventListener("click", () => {
  getPost(postIdInput.value);
});

testExampleIdsButton.addEventListener("click", () => {
  [1, 50, 999].reduce(
    (previous, id) => previous.then(() => getPost(id)),
    Promise.resolve(),
  );
});

// fetch() resolves for HTTP error responses such as 404; it rejects only for
// network or other failures. The res.ok check is therefore needed to detect 404.
