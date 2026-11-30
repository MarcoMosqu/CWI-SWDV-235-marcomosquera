@import java.util.List
@import edu.cwi.data.Transaction

@param List<Transaction> transactions

<div class="list-group">

    @for(Transaction transaction : transactions)

        <div class="list-group-item">

            <div class="d-flex justify-content-between">

                <strong>${transaction.getDescription()}</strong>

                <span>
                    ${transaction.getAmount()}
                </span>

            </div>

            <small class="text-muted">
                ${transaction.getTransactionType()}
                |
                ${transaction.getCreatedAt().format(
               java.time.format.DateTimeFormatter.ofPattern("MMM dd, yyyy HH:mm")
               )}
            </small>

        </div>

    @else

        <p class="text-muted">
            No transactions available yet.
        </p>

    @endfor

</div>