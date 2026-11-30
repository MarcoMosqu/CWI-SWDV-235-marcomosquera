<%-- Java imports --%>
@import java.util.List
@import edu.cwi.data.Account
@import edu.cwi.data.User

<%-- Parameters --%>
@param List<Account> accounts
@param User user

<!doctype html>
<html lang="en">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>My Bank - Dashboard</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <style>
        body {
            background-color: #f4f6fa;
            font-family: Arial, sans-serif;
            color: #1e293b;
        }

        .sidebar {
            background-color: #172554;
            min-height: 100vh;
            color: white;
            padding: 30px 20px;
        }

        .brand {
            font-size: 1.5rem;
            font-weight: 700;
            margin-bottom: 45px;
        }

        .sidebar a {
            display: block;
            color: #cbd5e1;
            text-decoration: none;
            padding: 12px 15px;
            border-radius: 8px;
            margin-bottom: 8px;
        }

        .sidebar a:hover,
        .sidebar a.active {
            background-color: #2563eb;
            color: white;
        }

        .main-content {
            padding: 35px;
        }

        .topbar {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 35px;
        }

        .dashboard-title {
            font-weight: 700;
            color: #172554;
        }

        .dashboard-card {
            background-color: white;
            border: none;
            border-radius: 14px;
            box-shadow: 0 3px 15px rgba(15, 23, 42, 0.05);
        }

        .section-heading {
            font-size: 1.1rem;
            font-weight: 700;
            color: #172554;
            margin-bottom: 20px;
        }

        .user-profile {
            background-color: #1e3a8a;
            padding: 15px;
            border-radius: 10px;
            margin-top: 40px;
        }

        .account-card {
            border: 1px solid #e2e8f0;
            border-radius: 10px;
            padding: 18px;
            margin-bottom: 15px;
        }

        .account-balance {
            font-size: 1.8rem;
            font-weight: 700;
            color: #172554;
        }

        @media (max-width: 767px) {
            .sidebar {
                min-height: auto;
                padding: 20px;
            }

            .brand {
                margin-bottom: 20px;
            }

            .user-profile {
                margin-top: 20px;
            }

            .main-content {
                padding: 20px;
            }

            .topbar {
                align-items: flex-start;
                flex-direction: column;
                gap: 10px;
            }
        }
    </style>
</head>

<body>

    <div class="container-fluid">
        <div class="row">

            <!-- Sidebar -->
            <aside class="col-md-3 col-lg-2 sidebar">

                <div class="brand">
                    My Bank
                </div>

                <nav>
                    <a href="/logout">
                        Logout
                    </a>

                    
                </nav>

                <div class="user-profile">
                    <strong>Personal Account</strong>
                    <p class="small mb-0 text-white-50">
                        Welcome back!
                    </p>
                </div>

            </aside>

            <!-- Main Content -->
            <main class="col-md-9 col-lg-10 main-content">

                <div class="topbar">
                    <div>
                        <h1 class="dashboard-title h3 mb-1">
                            Dashboard
                        </h1>
                        <p class="text-muted mb-0">
                            Welcome ${user.getFirstName()} to your banking overview.
                        </p>
                    </div>

                    <div class="d-flex flex-column align-items-end gap-2">

                        <span class="badge bg-success-subtle text-success p-2">
                            Account Active
                        </span>

                    </div>
                </div>

                <!-- Dashboard Sections -->
                <div class="row g-4">

                    <!-- Account Information -->
                    <div class="col-12">

                        <div class="card dashboard-card">
                            <div class="card-body p-4">

                                <h2 class="section-heading">
                                    My Accounts
                                </h2>

                                @if(accounts == null || accounts.isEmpty())

                                    <div class="alert alert-info mb-0">
                                        You currently don't have any active accounts.
                                    </div>

                                @else

                                    <div class="row g-3">

                                        @for(Account account : accounts)

                                            <div class="col-lg-6 col-xl-4">

                                                <div class="account-card h-100">

                                                    <div class="d-flex justify-content-between align-items-center">

                                                        <h3 class="h6 fw-bold mb-0">
                                                            ${account.getAccountType()}
                                                        </h3>

                                                        <span class="badge bg-success-subtle text-success">
                                                            Active
                                                        </span>

                                                    </div>

                                                    <p class="text-muted small mt-2 mb-3">
                                                        Account ****${account.getAccountId()}
                                                    </p>

                                                    <small class="text-muted">
                                                        Current Balance
                                                    </small>

                                                    <div class="account-balance mb-4">
                                                        $${account.getBalance().setScale(2, java.math.RoundingMode.HALF_UP)}
                                                    </div>

                                                    <div class="d-grid">

                                                        <a
                                                            href="/account/${account.getAccountId()}/transactions"
                                                            class="btn btn-outline-primary">

                                                            View Details

                                                        </a>

                                                    </div>

                                                </div>

                                            </div>

                                        @endfor

                                    </div>

                                @endif

                            </div>
                        </div>

                    </div>

                </div>

                <!-- Footer -->
                <footer class="text-center text-muted small mt-5">
                    My Bank &copy; 2026. All rights reserved.
                </footer>

            </main>

        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
