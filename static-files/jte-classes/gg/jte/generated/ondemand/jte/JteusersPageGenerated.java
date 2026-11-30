package gg.jte.generated.ondemand.jte;
import java.util.List;
import edu.cwi.data.User;
@SuppressWarnings("unchecked")
public final class JteusersPageGenerated {
	public static final String JTE_NAME = "jte/usersPage.jte";
	public static final int[] JTE_LINE_INFO = {0,0,1,3,3,3,3,10,10,10,10,19,19,19,48,48,50,50,50,51,51,51,52,52,52,53,53,53,54,54,54,55,55,55,58,58,58,58,63,63,63,63,73,73,80,80,80,3,4,4,4,4};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, String title, List<User> users) {
		jteOutput.writeContent("\r\n<!DOCTYPE html>\r\n<html lang=\"en\">\r\n<head>\r\n    <meta charset=\"UTF-8\">\r\n    <title>");
		jteOutput.setContext("title", null);
		jteOutput.writeUserContent(title);
		jteOutput.writeContent("</title>\r\n    <link href=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css\"\r\n          rel=\"stylesheet\">\r\n</head>\r\n<body>\r\n\r\n<div class=\"container mt-5\">\r\n\r\n    <div class=\"d-flex justify-content-between align-items-center mb-4\">\r\n    <h2>");
		jteOutput.setContext("h2", null);
		jteOutput.writeUserContent(title);
		jteOutput.writeContent("</h2>\r\n\r\n    <div class=\"d-flex gap-2\">\r\n\r\n        <a href=\"/admin/users/new\" class=\"btn btn-primary\">\r\n            Create User\r\n        </a>\r\n\r\n        <a href=\"/logout\" class=\"btn btn-primary\" >\r\n                        Logout\r\n                    </a>\r\n\r\n    </div>\r\n    </div>\r\n\r\n    <table class=\"table table-striped table-hover\">\r\n        <thead>\r\n            <tr>\r\n                <th>ID</th>\r\n                <th>Username</th>\r\n                <th>Email</th>\r\n                <th>First Name</th>\r\n                <th>Last Name</th>\r\n                <th>Role</th>\r\n                <th>Actions</th>\r\n            </tr>\r\n        </thead>\r\n\r\n        <tbody>\r\n            ");
		for (User user : users) {
			jteOutput.writeContent("\r\n                <tr>\r\n                    <td>");
			jteOutput.setContext("td", null);
			jteOutput.writeUserContent(user.getUserId());
			jteOutput.writeContent("</td>\r\n                    <td>");
			jteOutput.setContext("td", null);
			jteOutput.writeUserContent(user.getUsername());
			jteOutput.writeContent("</td>\r\n                    <td>");
			jteOutput.setContext("td", null);
			jteOutput.writeUserContent(user.getEmail());
			jteOutput.writeContent("</td>\r\n                    <td>");
			jteOutput.setContext("td", null);
			jteOutput.writeUserContent(user.getFirstName());
			jteOutput.writeContent("</td>\r\n                    <td>");
			jteOutput.setContext("td", null);
			jteOutput.writeUserContent(user.getLastName());
			jteOutput.writeContent("</td>\r\n                    <td>");
			jteOutput.setContext("td", null);
			jteOutput.writeUserContent(user.getRole());
			jteOutput.writeContent("</td>\r\n\r\n                    <td>\r\n                        <a href=\"/admin/users/");
			jteOutput.setContext("a", "href");
			jteOutput.writeUserContent(user.getUserId());
			jteOutput.setContext("a", null);
			jteOutput.writeContent("/edit\"\r\n                           class=\"btn btn-sm btn-warning\">\r\n                            Edit\r\n                        </a>\r\n\r\n                        <form action=\"/admin/users/");
			jteOutput.setContext("form", "action");
			jteOutput.writeUserContent(user.getUserId());
			jteOutput.setContext("form", null);
			jteOutput.writeContent("/delete\"\r\n                              method=\"post\"\r\n                              style=\"display:inline;\">\r\n                            <button type=\"submit\"\r\n                                    class=\"btn btn-sm btn-danger\">\r\n                                Delete\r\n                            </button>\r\n                        </form>\r\n                    </td>\r\n                </tr>\r\n            ");
		}
		jteOutput.writeContent("\r\n        </tbody>\r\n    </table>\r\n\r\n</div>\r\n\r\n</body>\r\n</html>");
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		String title = (String)params.get("title");
		List<User> users = (List<User>)params.get("users");
		render(jteOutput, jteHtmlInterceptor, title, users);
	}
}
