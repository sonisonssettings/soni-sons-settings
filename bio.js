// Animate hero title colors
const bioTitle = document.getElementById('bio-title');
const colors = ['#FF7F50', '#1ABC9C', '#2ECC71'];
let colorIndex = 0;

setInterval(() => {
  colorIndex = (colorIndex + 1) % colors.length;
  bioTitle.style.color = colors[colorIndex];
}, 1500);

// Slight rotation effect on scroll
window.addEventListener('scroll', () => {
  const image = document.querySelector('.bio-image');
  const scrollY = window.scrollY;
  image.style.transform = `rotate(${scrollY / 5}deg)`;
});
