function loadUsers() {
  var resultDiv = document.getElementById("result");
  var loadBtn = document.getElementById("loadUsersBtn");

  // Show loading message
  resultDiv.textContent = "";
  var loadingMsg = document.createElement("p");
  loadingMsg.className = "loading";
  loadingMsg.textContent = "Loading...";
  resultDiv.appendChild(loadingMsg);

  // Disable button while loading
  loadBtn.disabled = true;

  fetch("https://jsonplaceholder.typicode.com/users")
    .then(function (response) {
      if (!response.ok) {
        throw new Error("HTTP error! Status: " + response.status);
      }
      return response.json();
    })
    .then(function (users) {
      // Clear loading message
      resultDiv.textContent = "";

      // Create a card for each user
      for (var i = 0; i < users.length; i++) {
        var user = users[i];

        var card = document.createElement("div");
        card.className = "user-card";

        // Name
        var nameHeading = document.createElement("h3");
        var nameText = document.createTextNode(user.name);
        nameHeading.appendChild(nameText);
        card.appendChild(nameHeading);

        // Email
        var emailPara = document.createElement("p");
        var emailLabel = document.createElement("span");
        emailLabel.className = "label";
        emailLabel.textContent = "Email: ";
        var emailValue = document.createTextNode(user.email);
        emailPara.appendChild(emailLabel);
        emailPara.appendChild(emailValue);
        card.appendChild(emailPara);

        // Address City
        var cityPara = document.createElement("p");
        var cityLabel = document.createElement("span");
        cityLabel.className = "label";
        cityLabel.textContent = "City: ";
        var cityValue = document.createTextNode(user.address.city);
        cityPara.appendChild(cityLabel);
        cityPara.appendChild(cityValue);
        card.appendChild(cityPara);

        resultDiv.appendChild(card);
      }
    })
    .catch(function (error) {
      resultDiv.textContent = "";
      var errorPara = document.createElement("p");
      errorPara.className = "error";
      errorPara.textContent = "Error: " + error.message;
      resultDiv.appendChild(errorPara);
    })
    .finally(function () {
      loadBtn.disabled = false;
    });
}

document.getElementById("loadUsersBtn").addEventListener("click", loadUsers);