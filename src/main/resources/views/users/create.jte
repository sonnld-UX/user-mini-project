@import java.util.List
@param String email
@param String name
@param List<String> errors
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Create User</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 24px; }
        .errors { color: #b00020; margin-bottom: 12px; }
        input { padding: 6px; width: 320px; max-width: 100%; }
        label { display: block; margin-top: 10px; }
        button, a.btn {
            border: 1px solid #999;
            padding: 6px 10px;
            background: #f3f3f3;
            text-decoration: none;
            color: #111;
            cursor: pointer;
        }
    </style>
</head>
<body>
<h1>Create User</h1>
<a class="btn" href="/users">Back to list</a>

@if (errors != null && !errors.isEmpty())
    <ul class="errors">
        @for (var err : errors)
            <li>${err}</li>
        @endfor
    </ul>
@endif

<form id="create-user-form" method="post" action="/users/create">
    <label>Email
        <input type="email" name="email" value="${email}" required>
    </label>
    <label>Name
        <input type="text" name="name" value="${name}" required>
    </label>
    <label>Password
        <input type="password" name="password" required>
    </label>
    <div style="margin-top:12px;">
        <button type="submit">Create</button>
    </div>
</form>
<script>
    (function () {
        const createForm = document.getElementById("create-user-form");
        if (!createForm) return;

        createForm.addEventListener("submit", async function (event) {
            event.preventDefault();

            const submitButton = createForm.querySelector("button[type='submit']");
            if (submitButton) submitButton.disabled = true;

            try {
                const formData = new FormData(createForm);
                const payload = {
                    email: String(formData.get("email") ?? ""),
                    name: String(formData.get("name") ?? ""),
                    password: String(formData.get("password") ?? "")
                };

                const response = await fetch(createForm.action, {
                    method: "POST",
                    headers: {
                        "Content-Type": "application/json",
                        "Accept": "text/html,application/json"
                    },
                    body: JSON.stringify(payload)
                });

                if (response.redirected) {
                    window.location.assign(response.url);
                    return;
                }

                window.location.reload();
            } catch (error) {
                console.error("Create user submit failed", error);
            } finally {
                if (submitButton) submitButton.disabled = false;
            }
        });
    })();
</script>
</body>
</html>
