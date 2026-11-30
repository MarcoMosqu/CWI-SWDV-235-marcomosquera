<%-- Java imports --%>
@import java.util.List
@import edu.cwi.data.Transaction

<%-- Parameters --%>
@param List<Transaction> transactions


<!doctype html>
<html lang="en">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>My Bank - My Transactions</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="/css/styles.css">
</head>

<body>

    <div class="container py-5">
        <div class="row justify-content-center">
            <div class="col-md-8">

                <div class="card shadow-sm">
                    <div class="card-body p-4">

                        <h1 class="text-center mb-4">My Bank</h1>

                        <h2 class="h4 mb-3">My Transactions</h2>

                        <ul class="list-group mb-4">

                            <%-- Loop through transactions --%>

                            @for(Transaction transaction : transactions)

                                <li class="list-group-item">

                                    <div class="d-flex justify-content-between align-items-center">

                                        <!-- Transaction information -->
                                        <div>

                                            <div class="mb-1">
                                                <strong>
                                                    Transaction #${transaction.getTransactionId()}
                                                </strong>

                                                <span class="badge bg-light text-dark ms-2">
                                                    ${transaction.getTransactionType()}
                                                </span>
                                            </div>

                                            <p class="text-muted mb-1">
                                                ${transaction.getDescription()}
                                            </p>

                                            

                                        </div>

                                        <!-- View button -->
                                        <div>
                                            <a href="/transactions/${transaction.getTransactionId()}"
                                               class="btn btn-outline-primary btn-sm">
                                                View
                                            </a>
                                        </div>

                                    </div>

                                </li>

                            @endfor

                        </ul>
                        <!-- Create a Transactions -->
                         <div>
                             <a href="/transactions/new" class="btn btn-outline-secondary w-100"">
                                Create a Transaction
                             </a>
                        </div>
                        <!-- Go Back button -->
                        <div>
                             <a href="/account" class="btn btn-outline-secondary w-100"">
                                Go to Accounts
                             </a>
                        </div>

                    </div>
                </div>

            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
