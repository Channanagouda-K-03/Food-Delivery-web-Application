/**
 * 
 */
document.addEventListener('DOMContentLoaded', () => {
    const forms = document.querySelectorAll('form');
    forms.forEach(form => {
        form.addEventListener('submit', (e) => {
            const passwordFields = form.querySelectorAll('input[type="password"]');
            if (passwordFields.length === 2 && passwordFields[0].value !== passwordFields[1].value) {
                e.preventDefault();
                alert("Passwords do not match!");
                return;
            }
            alert("Form submitted successfully!");
        });
    });
});
