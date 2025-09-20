document.getElementById("bsnForm").addEventListener("submit", async function(event) {
    event.preventDefault();

    const bsn = document.getElementById("bsnInput").value;

    try {
        const response = await fetch(`/api/bsn/validate?bsn=${bsn}`);
        const data = await response.json();

        const resultDiv = document.getElementById("result");
        if (data.valid) {
            resultDiv.textContent = `${data.bsn} is a valid BSN`;
            resultDiv.style.color = "green";
        } else {
            resultDiv.textContent = `${data.bsn} is not a valid BSN`;
            resultDiv.style.color = "red";
        }
    } catch (error) {
        document.getElementById("result").textContent = "Error connecting to server.";
    }
});
