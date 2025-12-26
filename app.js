let socket = new WebSocket("ws://10.193.207.55:5000");

let chatBox = document.getElementById("chatBox");

socket.onopen = () => {
  chatBox.innerHTML += "<div><i>Connected</i></div>";
};

socket.onmessage = (event) => {
  chatBox.innerHTML += "<div>" + event.data + "</div>";
  chatBox.scrollTop = chatBox.scrollHeight;
};

function sendMessage() {
  let msg = document.getElementById("message").value;

  if (msg.trim() === "") return;

  socket.send(msg);
  document.getElementById("message").value = "";
}
