
<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>MyBank | Create User</title>

    <!-- Bootstrap 5.3.8 -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <!-- Bootstrap Icons -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.13.1/font/bootstrap-icons.min.css"
          rel="stylesheet">

    <style>
        :root {
            --primary: #2563EB;
            --primary-hover: #1D4ED8;
            --sidebar: #111827;
            --background: #F8FAFC;
            --text: #1E293B;
            --muted: #64748B;
        }

        body {
            background: var(--background);
            color: var(--text);
            font-family: Arial, sans-serif;
        }

        /* Sidebar */
        .sidebar {
            background: var(--sidebar);
            min-height: 100vh;
            width: 250px;
            position: fixed;
            top: 0;
            left: 0;
            padding: 25px 18px;
            color: white;
        }

        .brand {
            font-size: 1.5rem;
            font-weight: 700;
            margin-bottom: 45px;
        }

        .brand i {
            color: #60A5FA;
        }

        .sidebar-label {
            color: #94A3B8;
            font-size: 0.72rem;
            font-weight: 700;
            letter-spacing: 1px;
            margin: 25px 0 12px;
        }

        .sidebar a {
            display: flex;
            align-items: center;
            gap: 12px;
            color: #CBD5E1;
            text-decoration: none;
            padding: 11px 13px;
            border-radius: 8px;
            margin-bottom: 5px;
            font-size: 0.9rem;
        }

        .sidebar a:hover,
        .sidebar a.active {
            background: #1E3A8A;
            color: white;
        }

        /* Main content */
        .main-content {
            margin-left: 250px;
            padding: 30px 40px;
        }

        .topbar {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 35px;
        }

        .page-title {
            font-weight: 700;
            font-size: 1.7rem;
        }

        .breadcrumb-text {
            color: var(--muted);
            font-size: 0.85rem;
        }

        .admin-avatar {
            width: 40px;
            height: 40px;
            border-radius: 50%;
            background: #DBEAFE;
            color: var(--primary);
            display: flex;
            justify-content: center;
            align-items: center;
            font-weight: 700;
        }

        /* Form card */
        .form-card {
            background: white;
            border: 1px solid #E2E8F0;
            border-radius: 12px;
            padding: 30px;
            max-width: 900px;
            box-shadow: 0 3px 12px rgba(15, 23, 42, 0.04);
        }

        .section-title {
            font-size: 1.05rem;
            font-weight: 700;
            margin-bottom: 5px;
        }

        .section-description {
            color: var(--muted);
            font-size: 0.88rem;
            margin-bottom: 25px;
        }

        .form-label {
            font-weight: 600;
            font-size: 0.88rem;
            margin-bottom: 8px;
        }

        .form-control,
        .form-select {
            padding: 11px 13px;
            border-color: #CBD5E1;
            border-radius: 8px;
            font-size: 0.9rem;
        }

        .form-control:focus,
        .form-select:focus {
            border-color: var(--primary);
            box-shadow: 0 0 0 3px rgba(37, 99, 235, 0.12);
        }

        .input-group-text {
            background: #F8FAFC;
            border-color: #CBD5E1;
            color: var(--muted);
        }

        .form-divider {
            border-top: 1px solid #E2E8F0;
            margin: 28px 0;
        }

        .btn-primary {
            background: var(--primary);
            border-color: var(--primary);
            padding: 10px 20px;
            font-weight: 600;
            border-radius: 8px;
        }

        .btn-primary:hover {
            background: var(--primary-hover);
            border-color: var(--primary-hover);
        }

        .btn-outline-secondary {
            padding: 10px 20px;
            border-radius: 8px;
            font-weight: 600;
        }

        .security-note {
            background: #EFF6FF;
            border: 1px solid #BFDBFE;
            border-radius: 8px;
            padding: 14px;
            color: #1E40AF;
            font-size: 0.85rem;
        }

        /* Responsive */
        @media (max-width: 768px) {
            .sidebar {
                position: relative;
                width: 100%;
                min-height: auto;
            }

            .sidebar .brand {
                margin-bottom: 15px;
            }

            .main-content {
                margin-left: 0;
                padding: 25px 15px;
            }

            .form-card {
                padding: 20px;
            }
        }
    </style>
</head>

<body>

    <!-- Sidebar -->
    <aside class="sidebar">

        <div class="brand">
            <i class="bi bi-bank2"></i> MyBank
        </div>

        <div class="sidebar-label">MAIN MENU</div>

        <a href="/admin">
            <i class="bi bi-grid"></i>
            Dashboard
        </a>

        <a href="/admin/users" class="active">
            <i class="bi bi-people"></i>
            User Management
        </a>

        <a href="/admin/accounts">
            <i class="bi bi-wallet2"></i>
            Accounts
        </a>

        <a href="/admin/transactions">
            <i class="bi bi-arrow-left-right"></i>
            Transactions
        </a>

        <div class="sidebar-label">SYSTEM</div>

        <a href="/admin/settings">
            <i class="bi bi-gear"></i>
            Settings
        </a>

        <form action="/logout" method="post" class="mt-5">
            <button type="submit"
                    class="btn btn-link text-decoration-none text-start w-100"
                    style="color: #CBD5E1;">
                <i class="bi bi-box-arrow-left me-2"></i>
                Logout
            </button>
        </form>

    </aside>


    <!-- Main content -->
    <main class="main-content">

        <!-- Top bar -->
        <header class="topbar">

            <div>
                <div class="breadcrumb-text">
                    Admin / User Management / Create User
                </div>

                <h1 class="page-title mt-2 mb-0">
                    Create New User
                </h1>
            </div>

            <div class="d-flex align-items-center gap-3">
                <div class="text-end d-none d-sm-block">
                    <div class="fw-semibold">Administrator</div>
                    <small class="text-secondary">System Admin</small>
                </div>

                <div class="admin-avatar">
                    A
                </div>
            </div>

        </header>


        <!-- Form card -->
        <section class="form-card">

            <div class="d-flex align-items-center gap-3 mb-3">
                <div class="rounded-3 p-3"
                     style="background: #DBEAFE; color: #2563EB;">
                    <i class="bi bi-person-plus fs-4"></i>
                </div>

                <div>
                    <h2 class="section-title mb-1">
                        User Information
                    </h2>

                    <p class="section-description mb-0">
                        Enter the information below to register a new user.
                    </p>
                </div>
            </div>


            <form action="/admin/users" method="post">

                <!-- Personal information -->
                <h3 class="section-title mt-4">
                    Personal Information
                </h3>

                <p class="section-description">
                    Provide the user's basic personal details.
                </p>

                <div class="row g-3">

                    <div class="col-md-6">
                        <label for="firstName" class="form-label">
                            First Name
                        </label>

                        <input type="text"
                               class="form-control"
                               id="firstName"
                               name="firstName"
                               placeholder="Enter first name"
                               required>
                    </div>

                    <div class="col-md-6">
                        <label for="lastName" class="form-label">
                            Last Name
                        </label>

                        <input type="text"
                               class="form-control"
                               id="lastName"
                               name="lastName"
                               placeholder="Enter last name"
                               required>
                    </div>

                    <div class="col-md-6">
                        <label for="email" class="form-label">
                            Email Address
                        </label>

                        <input type="email"
                               class="form-control"
                               id="email"
                               name="email"
                               placeholder="user@example.com"
                               required>
                    </div>

                </div>


                <div class="form-divider"></div>


                <!-- Account credentials -->
                <h3 class="section-title">
                    Account Credentials
                </h3>

                <p class="section-description">
                    Configure the user's login credentials.
                </p>

                <div class="row g-3">

                    <div class="col-md-6">
                        <label for="username" class="form-label">
                            Username
                        </label>

                        <div class="input-group">
                            <span class="input-group-text">
                                <i class="bi bi-person"></i>
                            </span>

                            <input type="text"
                                   class="form-control"
                                   id="username"
                                   name="username"
                                   placeholder="Choose a username"
                                   required>
                        </div>
                    </div>

                    <div class="col-md-6">
                        <label for="password" class="form-label">
                            Temporary Password
                        </label>

                        <div class="input-group">
                            <span class="input-group-text">
                                <i class="bi bi-lock"></i>
                            </span>

                            <input type="password"
                                   class="form-control"
                                   id="password"
                                   name="password"
                                   placeholder="Enter temporary password"
                                   minlength="8"
                                   required>
                        </div>

                        <small class="text-secondary">
                            Minimum 8 characters.
                        </small>
                    </div>

                </div>


                <div class="form-divider"></div>


                <!-- User role -->
                <h3 class="section-title">
                    Access Permissions
                </h3>

                <p class="section-description">
                    Assign the appropriate role to this user.
                </p>

                <div class="row g-3">

                    <div class="col-md-6">
                        <label for="role" class="form-label">
                            User Role
                        </label>

                        <select class="form-select"
                                id="role"
                                name="role"
                                required>

                            <option value="CUSTOMER" selected>
                                Customer
                            </option>

                            <option value="TELLER">
                                Teller
                            </option>

                            <option value="ADMIN">
                                Administrator
                            </option>

                        </select>
                    </div>

                </div>


                <!-- Security notice -->
                <div class="security-note mt-4">
                    <i class="bi bi-shield-lock-fill me-2"></i>
                    <strong>Security Notice:</strong>
                    User passwords must be securely hashed before being
                    stored in the database. Never store plaintext passwords.
                </div>


                <!-- Actions -->
                <div class="form-divider"></div>

                <div class="d-flex justify-content-end gap-2 flex-wrap">

                    <a href="/admin/users"
                       class="btn btn-outline-secondary">
                        Cancel
                    </a>

                    <button type="submit" class="btn btn-primary">
                        <i class="bi bi-person-plus me-2"></i>
                        Create User
                    </button>

                </div>

            </form>

        </section>

        <footer class="text-center text-secondary mt-4 small">
            MyBank Administration Portal &copy; 2026
        </footer>

    </main>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
