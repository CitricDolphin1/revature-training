let inputForm = document.getElementById("inputForm");
let inputBox = document.getElementById("inputBox");

inputForm.addEventListener("submit", (event) => {
    event.preventDefault();
    addItem(inputBox.value);
})

function addItem(text) {
    if (text.length > 25) {
        return;
    }

    let todoList = document.getElementById("todoList");
    let newItem = document.createElement("div");
    newItem.innerHTML = `
    <p class="todoItemText">${text}</p>
    <button type="button" onclick=markDone() class="doneButton">Mark Done</button>
    <button type="button" onclick=deleteSelf() class="deleteButton">Delete</button>
    `

    newItem.classList.add("todoItem");

    todoList.appendChild(newItem);
}

function markDone(button) {
    let entry = button.parentElement;
    let text = entry.getElementsByClassName("todoItemText")[0];
    text.classList.add("done");
}

function deleteSelf(element) {
    element.remove();
}