// Animate service cards on scroll
window.addEventListener('scroll', () => {
  const cards = document.querySelectorAll('.service-card');
  cards.forEach(card => {
    const position = card.getBoundingClientRect().top;
    if (position < window.innerHeight - 100) {
      card.style.transform = 'translateY(0)';
      card.style.opacity = '1';
    }
  });
});
