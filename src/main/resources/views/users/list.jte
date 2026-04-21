@import java.util.List
@import com.example.usermini.model.User
@param List<User> users
@param String success
@param String error
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>User List</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 24px; }
        table { border-collapse: collapse; width: 100%; margin-top: 16px; }
        th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
        .actions { display: flex; gap: 8px; }
        .success { color: #0f5132; background: #d1e7dd; border: 1px solid #badbcc; padding: 10px; margin: 12px 0; }
        .error { color: #842029; background: #f8d7da; border: 1px solid #f5c2c7; padding: 10px; margin: 12px 0; }
        form.inline { display: inline; }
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
<div class="actions">
    <h1 style="margin:0;">Users</h1>
    <a class="btn" href="/users/create">Create User</a>
</div>

@if (!success.isBlank())
    <div class="success">${success}</div>
@endif
@if (!error.isBlank())
    <div class="error">${error}</div>
@endif

<table>
    <thead>
    <tr>
        <th>ID</th>
        <th>Email</th>
        <th>Name</th>
        <th>Created At</th>
        <th>Updated At</th>
        <th>Actions</th>
    </tr>
    </thead>
    <tbody>
    @for (var user : users)
        <tr>
            <td>${user.id()}</td>
            <td>${user.email()}</td>
            <td>${user.name()}</td>
            <td>${user.createdAt().toString()}</td>
            <td>${user.updatedAt().toString()}</td>
            <td class="actions">
                <a class="btn" href="/users/edit/${user.id()}">Edit</a>
                <form class="inline" method="post" action="/users/delete/${user.id()}">
                    <button type="submit">Delete</button>
                </form>
            </td>
        </tr>
    @endfor
    </tbody>
</table>
</body>
</html>
