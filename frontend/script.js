const form = document.getElementById("registrationForm");

form.addEventListener("submit", async function (event) {

    event.preventDefault();

    const inputs = form.querySelectorAll("input");
    const selects = form.querySelectorAll("select");

    const registrationData = new URLSearchParams();

    registrationData.append("name", inputs[0].value);
    registrationData.append("email", inputs[1].value);
    registrationData.append("phone", inputs[2].value);
    registrationData.append("event", selects[0].value);
    registrationData.append("category", selects[1].value);
    registrationData.append("institution", inputs[3].value);

    registrationData.append("department", "");
    registrationData.append("year", "");
    registrationData.append("designation", "");

    const button = form.querySelector("button");
    button.disabled = true;
    button.textContent = "Submitting...";

    try {

        const response = await fetch(
            "http://localhost:8080/api/register",
            {
                method: "POST",
                body: registrationData
            }
        );

        const message = await response.text();

        if (response.ok) {
            alert("🎉 " + message);
            form.reset();
        } else {
            alert("Registration Error: " + message);
        }

    } catch (error) {

        alert("Cannot connect to CampusPulse server. Please start the Java server first.");

        console.error(error);

    } finally {

        button.disabled = false;
        button.textContent = "Submit Registration →";

    }

});