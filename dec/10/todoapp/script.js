let inputForm = document.getElementById("inputForm");
let inputBox = document.getElementById("inputBox");
let todoList = document.getElementById("todoList");
let statusBox = document.getElementById("status");

inputForm.addEventListener("submit", (event) => {
    event.preventDefault();
    addItem(inputBox.value);
})

function addItem(text) {
    if (text.length > 25) {
        statusBox.textContent = "Your item can be no more than 25 characters."
        return;
    }

    let newItem = document.createElement("div");
    newItem.innerHTML = `
    <p class="todoItemText">${text}</p>
    <button type="button" class="doneButton">Mark Done</button>
    <button type="button" class="deleteButton">Delete</button>
    `

    newItem.classList.add("todoItem");

    todoList.appendChild(newItem);

    statusBox.textContent = "Item added!";
    inputBox.value = "";
}

//Activates when a click event happens anywhere in the todolist
todoList.addEventListener("click", (event) => {
    if (event.target.classList.contains("doneButton")) { //Only trigger if the done button was clicked

        let entry = event.target.parentElement;
        let text = entry.querySelector(".todoItemText");
        text.classList.add("done");

    } else if (event.target.classList.contains("deleteButton")) { //Only trigger if the delete button was clicked
        
        let entry = event.target.closest(".todoItem"); //Nearest element in the DOM tree with class todoItem, which will always be the button's parent div
        entry.remove();
    }
});