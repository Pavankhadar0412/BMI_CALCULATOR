document.getElementById("bmiForm").addEventListener("submit", async function (e) {

    e.preventDefault();

    const data = {
        heightCm: parseFloat(document.getElementById("height").value),
        weightKg: parseFloat(document.getElementById("weight").value),
        waistCm: parseFloat(document.getElementById("waist").value),
        population: document.getElementById("population").value
    };

    try {

        const response = await fetch("/api/bmi/calculate", {

            method: "POST",

            headers: {
                "Content-Type": "application/json"
            },

            body: JSON.stringify(data)

        });

        if (!response.ok) {

            const error = await response.text();
            alert(error);
            return;

        }

        const result = await response.json();

        document.getElementById("result").style.display = "block";

        document.getElementById("bmi").innerText = result.bmi;

        document.getElementById("category").innerText = result.bmiCategory;

        document.getElementById("risk").innerText =
            result.elevatedRisk ? "Yes" : "No";

        document.getElementById("recommendation").innerText =
            result.recommendation;

        document.getElementById("disclaimer").innerText =
            result.disclaimer;

    }

    catch (error) {

        console.error(error);

        alert("Unable to connect to backend.");

    }

});