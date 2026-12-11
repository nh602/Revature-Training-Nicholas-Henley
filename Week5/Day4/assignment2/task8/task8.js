function createPost(title, body) {
  return fetch("https://jsonplaceholder.typicode.com/posts", {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
    },
    body: JSON.stringify({ title, body, userId: 1 }),
  })
    .then((response) => {
      if (!response.ok) {
        throw new Error(`Request failed: ${response.status}`);
      }
      console.log("Status:", response.status);
      return response.json();
    })
    .then((createdPost) => {
      console.log("Created post:", createdPost);
      console.log("Assigned id:", createdPost.id);
    })
    .catch((error) => console.error(error.message));
}

createPost("My first post", "This post was created with the Fetch API.");

// Status 201 means "Created": the server accepted the request and created
// a new resource, assigning it the id shown in the returned JSON.
