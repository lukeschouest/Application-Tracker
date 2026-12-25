const form = document.getElementById("application-form");
const companyInput = document.getElementById("company");
const positionInput = document.getElementById("position");
const statusInput = document.getElementById("status");
const locationinput = document.getElementById("location");
const applicationList = document.getElementById("application-list");
const message = document.getElementById("message");

form.addEventListener("submit", async (Event) => {
  Event.preventDefault();

  const application = {
    company: companyInput.value,
    position: positionInput.value,
    status: statusInput.value,
    location: locationinput.value,
  };

  const json = JSON.stringify(application);

  try {
    const response = await fetch("/applications", {
      method: "POST",
      headers: {
        "Content-type": "application/json",
      },
      body: json,
    });

    if (response.ok) {
      message.textContent = "Application saved successfully.";

      await loadApplications();
      form.reset();
    } else {
      message.textContent = "Couldn't save the application. Please try again.";
    }
  } catch (error) {
    message.textContent = "A connection or response error occurred.";

    console.error(error);
  }
});

async function loadApplications() {
  const response = await fetch("/applications");

  const applications = await response.json();

  applicationList.textContent = "";

  for (const application of applications) {
    const item = document.createElement("li");
    item.className = "applicationItem";
    const statusSelect = document.createElement("select");
    statusSelect.className = "applicationStatus";
    const deleteButton = document.createElement("button");
    deleteButton.type = "button";
    deleteButton.textContent = "🗑";
    deleteButton.className = "deleteButton";

    deleteButton.addEventListener("click", async () => {
      const confirmed = window.confirm(
        "Delete the application for " + application.company + "?",
      );

      if (!confirmed) {
        return;
      }

      deleteButton.disabled = true;
      try {
        const response = await fetch("/applications/" + application.id, {
          method: "DELETE",
        });

        console.log("Delete.status:", response.status);

        if (response.ok) {
          await loadApplications();
        } else {
          message.textContent = "Couldn't delete the application.";
        }
      } catch (error) {
        message.textContent =
          "Couldn't complete the request. Refresh to check the application.";
        console.error(error);
      } finally {
        deleteButton.disabled = false;
      }
    });

    for (const option of statusInput.options) {
      const copiedOption = option.cloneNode(true);
      statusSelect.appendChild(copiedOption);
    }

    statusSelect.value = application.status;

    statusSelect.addEventListener("change", async () => {
      statusSelect.disabled = true;

      try {
        const response = await fetch(
          "/applications/" + application.id + "/status",
          {
            method: "PATCH",
            headers: {
              "Content-Type": "application/json",
            },
            body: JSON.stringify({
              status: statusSelect.value,
            }),
          },
        );

        console.log("Update status:", response.status);

        if (response.ok) {
          await loadApplications();
        } else {
          statusSelect.value = application.status;
          message.textContent = "couldn't save the new status.";
        }
      } catch (error) {
        statusSelect.value = application.status;
        message.textContent = "Couldn't complete the status update.";
        console.error(error);
      } finally {
        statusSelect.disabled = false;
      }
    });

    const companyText = document.createElement("span");
    companyText.className = "applicationCompany";
    companyText.textContent = application.company;
    enableInLineEditing(companyText, application, "company");

    const positionText = document.createElement("span");
    positionText.className = "applicationPosition";
    positionText.textContent = application.position;
    enableInLineEditing(positionText, application, "position");

    const locationText = document.createElement("span");
    locationText.className = "applicationLocation";
    locationText.textContent = application.location;
    enableInLineEditing(locationText, application, "location");

    const details = document.createElement("div");
    details.className = "applicationDetails";

    details.appendChild(companyText);
    details.appendChild(positionText);
    details.appendChild(locationText);

    item.appendChild(details);
    item.appendChild(statusSelect);
    item.appendChild(deleteButton);

    applicationList.appendChild(item);
  }
}

loadApplications();

function enableInLineEditing(element, application, field) {
  element.classList.add("editableField");
  element.addEventListener("click", () => {
    const input = document.createElement("input");
    input.className = "inlineTextBox";
    input.type = "text";
    input.value = application[field];

    element.replaceWith(input);
    input.focus();
    input.select();

    let cancelled = false;
    let saving = false;

    async function saveInlineEdit() {
      if (cancelled || saving) {
        return;
      }

      saving = true;
      message.textContent = "";

      try {
        const newValue = input.value.trim();

        const response = await fetch("/applications/" + application.id, {
          method: "PATCH",
          headers: {
            "Content-Type": "application/json",
          },
          body: JSON.stringify({
            [field]: newValue,
          }),
        });

        if (response.ok) {
          await loadApplications();
        } else {
          message.textContent = "Couldn't save the edit";
        }
      } catch (error) {
        message.textContent = "Couldn't save edit";
        console.error(error);
      } finally {
        saving = false;
      }
    }

    input.addEventListener("keydown", async (event) => {
      if (event.key === "Escape") {
        cancelled = true;
        input.replaceWith(element);
      } else if (event.key === "Enter") {
        event.preventDefault();
        saveInlineEdit();
      }
    });

    input.addEventListener("blur", () => {
      saveInlineEdit();
    });
  });
}
