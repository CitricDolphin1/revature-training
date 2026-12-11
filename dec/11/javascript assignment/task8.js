async function getPost() {
    let response = await fetch("https://jsonplaceholder.typicode.com/posts",
        {
            method: "POST",
            body: JSON.stringify({title: "Example", body: "sampleBody", userId: 1}),
            headers: {
                "Content-Type": "application/json"
            }
        }
    )

    return response;
}

let response = await getPost();
console.log(response);
console.log(response.status);
