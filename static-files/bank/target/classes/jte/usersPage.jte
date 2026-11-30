@import java.util.List
@import edu.cwi.data.User

@param String title
@param List<User> users

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>${title}</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>
<body>

<div class="container mt-5">

    <div class="d-flex justify-content-between align-items-center mb-4">
    <h2>${title}</h2>

    <div class="d-flex gap-2">

        <a href="/admin/users/new" class="btn btn-primary">
            Create User
        </a>

        <a href="/logout" class="btn btn-primary" >
                        Logout
                    </a>

    </div>
    </div>

    <table class="table table-striped table-hover">
        <thead>
            <tr>
                <th>ID</th>
                <th>Username</th>
                <th>Email</th>
                <th>First Name</th>
                <th>Last Name</th>
                <th>Role</th>
                <th>Actions</th>
            </tr>
        </thead>

        <tbody>
            @for (User user : users)
                <tr>
                    <td>${user.getUserId()}</td>
                    <td>${user.getUsername()}</td>
                    <td>${user.getEmail()}</td>
                    <td>${user.getFirstName()}</td>
                    <td>${user.getLastName()}</td>
                    <td>${user.getRole()}</td>

                    <td>
                        <a href="/admin/users/${user.getUserId()}/edit"
                           class="btn btn-sm btn-warning">
                            Edit
                        </a>

                        <form action="/admin/users/${user.getUserId()}/delete"
                              method="post"
                              style="display:inline;">
                            <button type="submit"
                                    class="btn btn-sm btn-danger">
                                Delete
                            </button>
                        </form>
                    </td>
                </tr>
            @endfor
        </tbody>
    </table>

</div>

</body>
</html>