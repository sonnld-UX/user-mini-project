package gg.jte.generated.precompiled.users;
import java.util.List;
import com.example.usermini.model.User;
@SuppressWarnings("unchecked")
public final class JtelistGenerated {
	public static final String JTE_NAME = "users/list.jte";
	public static final int[] JTE_LINE_INFO = {0,0,1,2,2,2,2,33,33,33,34,34,34,35,35,49,49,51,51,51,52,52,52,53,53,53,54,54,54,55,55,55,57,57,57,57,58,58,58,58,63,63,68,68,68,2,3,3,3,3};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, List<User> users, String success) {
		jteOutput.writeContent("<!doctype html>\n<html lang=\"en\">\n<head>\n    <meta charset=\"UTF-8\">\n    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n    <title>User List</title>\n    <style>\n        body { font-family: Arial, sans-serif; margin: 24px; }\n        table { border-collapse: collapse; width: 100%; margin-top: 16px; }\n        th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }\n        .actions { display: flex; gap: 8px; }\n        .success { color: #0f5132; background: #d1e7dd; border: 1px solid #badbcc; padding: 10px; margin: 12px 0; }\n        form.inline { display: inline; }\n        button, a.btn {\n            border: 1px solid #999;\n            padding: 6px 10px;\n            background: #f3f3f3;\n            text-decoration: none;\n            color: #111;\n            cursor: pointer;\n        }\n    </style>\n</head>\n<body>\n<div class=\"actions\">\n    <h1 style=\"margin:0;\">Users</h1>\n    <a class=\"btn\" href=\"/users/create\">Create User</a>\n</div>\n\n");
		if (!success.isBlank()) {
			jteOutput.writeContent("\n    <div class=\"success\">");
			jteOutput.setContext("div", null);
			jteOutput.writeUserContent(success);
			jteOutput.writeContent("</div>\n");
		}
		jteOutput.writeContent("\n\n<table>\n    <thead>\n    <tr>\n        <th>ID</th>\n        <th>Email</th>\n        <th>Name</th>\n        <th>Created At</th>\n        <th>Updated At</th>\n        <th>Actions</th>\n    </tr>\n    </thead>\n    <tbody>\n    ");
		for (var user : users) {
			jteOutput.writeContent("\n        <tr>\n            <td>");
			jteOutput.setContext("td", null);
			jteOutput.writeUserContent(user.id());
			jteOutput.writeContent("</td>\n            <td>");
			jteOutput.setContext("td", null);
			jteOutput.writeUserContent(user.email());
			jteOutput.writeContent("</td>\n            <td>");
			jteOutput.setContext("td", null);
			jteOutput.writeUserContent(user.name());
			jteOutput.writeContent("</td>\n            <td>");
			jteOutput.setContext("td", null);
			jteOutput.writeUserContent(user.createdAt().toString());
			jteOutput.writeContent("</td>\n            <td>");
			jteOutput.setContext("td", null);
			jteOutput.writeUserContent(user.updatedAt().toString());
			jteOutput.writeContent("</td>\n            <td class=\"actions\">\n                <a class=\"btn\" href=\"/users/edit/");
			jteOutput.setContext("a", "href");
			jteOutput.writeUserContent(user.id());
			jteOutput.setContext("a", null);
			jteOutput.writeContent("\">Edit</a>\n                <form class=\"inline\" method=\"post\" action=\"/users/delete/");
			jteOutput.setContext("form", "action");
			jteOutput.writeUserContent(user.id());
			jteOutput.setContext("form", null);
			jteOutput.writeContent("\">\n                    <button type=\"submit\">Delete</button>\n                </form>\n            </td>\n        </tr>\n    ");
		}
		jteOutput.writeContent("\n    </tbody>\n</table>\n</body>\n</html>\n");
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		List<User> users = (List<User>)params.get("users");
		String success = (String)params.get("success");
		render(jteOutput, jteHtmlInterceptor, users, success);
	}
}
