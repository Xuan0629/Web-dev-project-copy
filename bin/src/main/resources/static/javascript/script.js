
const hideButtons = document.querySelectorAll('.show-add');

hideButtons.forEach(button => {
  button.addEventListener('click', function() {
    const showHideSection = document.querySelector('.hide-section');
    const addButton = document.querySelector('.show-add')
    if (showHideSection.style.display === 'none') {
      showHideSection.style.display = 'block';
      addButton.style.display = 'none';
    } else {
      showHideSection.style.display = 'none';
    }
  });
});