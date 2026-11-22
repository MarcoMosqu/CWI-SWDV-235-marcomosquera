package gg.jte.generated.ondemand.jte;
import java.util.List;
import edu.cwi.data.Transaction;
@SuppressWarnings("unchecked")
public final class JtetransactionsPageGenerated {
	public static final String JTE_NAME = "jte/transactionsPage.jte";
	public static final int[] JTE_LINE_INFO = {1,1,2,5,5,5,5,34,34,36,36,42,47,47,47,51,51,51,56,56,56,63,65,65,65,65,75,75,78,84,102,102,102,5,5,5,5};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, List<Transaction> transactions) {
		jteOutput.writeContent("\r\n\r\n<!doctype html>\r\n<html lang=\"en\">\r\n<head>\r\n    <meta charset=\"utf-8\">\r\n    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">\r\n    <title>My Bank - My Transactions</title>\r\n\r\n    <link href=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css\" rel=\"stylesheet\">\r\n    <link rel=\"stylesheet\" href=\"/css/styles.css\">\r\n</head>\r\n\r\n<body>\r\n\r\n    <div class=\"container py-5\">\r\n        <div class=\"row justify-content-center\">\r\n            <div class=\"col-md-8\">\r\n\r\n                <div class=\"card shadow-sm\">\r\n                    <div class=\"card-body p-4\">\r\n\r\n                        <h1 class=\"text-center mb-4\">My Bank</h1>\r\n\r\n                        <h2 class=\"h4 mb-3\">My Transactions</h2>\r\n\r\n                        <ul class=\"list-group mb-4\">\r\n\r\n                            ");
		jteOutput.writeContent("\r\n\r\n                            ");
		for (Transaction transaction : transactions) {
			jteOutput.writeContent("\r\n\r\n                                <li class=\"list-group-item\">\r\n\r\n                                    <div class=\"d-flex justify-content-between align-items-center\">\r\n\r\n                                        ");
			jteOutput.writeContent("\r\n                                        <div>\r\n\r\n                                            <div class=\"mb-1\">\r\n                                                <strong>\r\n                                                    Transaction #");
			jteOutput.setContext("strong", null);
			jteOutput.writeUserContent(transaction.getTransactionId());
			jteOutput.writeContent("\r\n                                                </strong>\r\n\r\n                                                <span class=\"badge bg-light text-dark ms-2\">\r\n                                                    ");
			jteOutput.setContext("span", null);
			jteOutput.writeUserContent(transaction.getTransactionType());
			jteOutput.writeContent("\r\n                                                </span>\r\n                                            </div>\r\n\r\n                                            <p class=\"text-muted mb-1\">\r\n                                                ");
			jteOutput.setContext("p", null);
			jteOutput.writeUserContent(transaction.getDescription());
			jteOutput.writeContent("\r\n                                            </p>\r\n\r\n                                            \r\n\r\n                                        </div>\r\n\r\n                                        ");
			jteOutput.writeContent("\r\n                                        <div>\r\n                                            <a href=\"/transactions/");
			jteOutput.setContext("a", "href");
			jteOutput.writeUserContent(transaction.getTransactionId());
			jteOutput.setContext("a", null);
			jteOutput.writeContent("\"\r\n                                               class=\"btn btn-outline-primary btn-sm\">\r\n                                                View\r\n                                            </a>\r\n                                        </div>\r\n\r\n                                    </div>\r\n\r\n                                </li>\r\n\r\n                            ");
		}
		jteOutput.writeContent("\r\n\r\n                        </ul>\r\n                        ");
		jteOutput.writeContent("\r\n                         <div>\r\n                             <a href=\"/transactions/new\" class=\"btn btn-outline-secondary w-100\"\">\r\n                                Create a Transaction\r\n                             </a>\r\n                        </div>\r\n                        ");
		jteOutput.writeContent("\r\n                        <div>\r\n                             <a href=\"/account\" class=\"btn btn-outline-secondary w-100\"\">\r\n                                Go to Accounts\r\n                             </a>\r\n                        </div>\r\n\r\n                    </div>\r\n                </div>\r\n\r\n            </div>\r\n        </div>\r\n    </div>\r\n\r\n    <script src=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js\"></script>\r\n\r\n</body>\r\n</html>\r\n");
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		List<Transaction> transactions = (List<Transaction>)params.get("transactions");
		render(jteOutput, jteHtmlInterceptor, transactions);
	}
}
