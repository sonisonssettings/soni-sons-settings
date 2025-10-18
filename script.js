// Bouncing "SONISONS" letters animation
const text = document.getElementById("bouncing-text");
const letters = text.textContent.split("");
text.textContent = "";

letters.forEach((letter, index) => {
  const span = document.createElement("span");
  span.textContent = letter;
  span.classList.add("bounce");
  span.style.animationDelay = `${index * 0.15}s`;
  text.appendChild(span);
});
