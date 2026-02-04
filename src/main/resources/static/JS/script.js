function validateForm() {
    let fullName = document.getElementById('fullname').value;
    let email = document.getElementById('email').value;
    let mobile = document.getElementById('mobile').value;
    let gender = document.querySelector('input[name="gender"]:checked');
    let message = document.getElementById('message');
    let regexMobile = /^[0-9]{10}$/;
    message.innerHTML = ''; 

    if (fullName.length < 2) {
        message.innerHTML += '<p class="error">Full Name must be at least 2 characters long.</p>';
        return false;
    }

    let emailPattern = /^[^ ]+@[^ ]+\.[a-z]{2,3}$/;
    if (!email.match(emailPattern)) {
        message.innerHTML += '<p class="error">Please enter a valid email address.</p>';
        return false;
    }

    if (!regexMobile.test(mobile)) {
        message.innerHTML += '<p class="error">Mobile number must be exactly 10 digits.</p>';
        return false;
    }

    if (!gender) {
        message.innerHTML += '<p class="error">Please select your gender.</p>';
        return false;
    }

    message.innerHTML = '<p class="success">Form submitted successfully!</p>';
    return true;
}
