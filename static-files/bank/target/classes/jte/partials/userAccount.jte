
@import java.util.List
@import edu.cwi.data.Account

@param List<Account> accounts

<div class="d-flex flex-column gap-3">

    @for(Account account : accounts)

        <div class="border rounded-3 p-3">

            <div class="d-flex justify-content-between align-items-center mb-2">
                <strong>${account.getAccountType()}</strong>

                <span class="badge bg-primary-subtle text-primary">
                    Active
                </span>
            </div>

            <p class="text-muted small mb-1">
                Account #${account.getAccountId()}
            </p>

            <h3 class="mb-0">
                ${String.format("$%,.2f", account.getBalance())}
            </h3>

        </div>

    @else

        <p class="text-muted">
            You don't have any accounts yet.
        </p>

    @endfor

</div>
