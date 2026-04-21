package gg.jte.generated.precompiled.users;
import java.util.List;
@SuppressWarnings("unchecked")
public final class JteeditGenerated {
	public static final String JTE_NAME = "users/edit.jte";
	public static final int[] JTE_LINE_INFO = {0,0,1,1,1,1,27,27,27,27,30,30,32,32,33,33,33,34,34,36,36,38,38,38,38,40,40,40,40,40,40,40,40,40,43,43,43,43,43,43,43,43,43,54,54,54,1,2,3,4,4,4,4};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, Long id, String email, String name, List<String> errors) {
		jteOutput.writeContent("<!doctype html>\n<html lang=\"en\">\n<head>\n    <meta charset=\"UTF-8\">\n    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n    <title>Edit User</title>\n    <style>\n        body { font-family: Arial, sans-serif; margin: 24px; }\n        .errors { color: #b00020; margin-bottom: 12px; }\n        input { padding: 6px; width: 320px; max-width: 100%; }\n        label { display: block; margin-top: 10px; }\n        button, a.btn {\n            border: 1px solid #999;\n            padding: 6px 10px;\n            background: #f3f3f3;\n            text-decoration: none;\n            color: #111;\n            cursor: pointer;\n        }\n    </style>\n</head>\n<body>\n<h1>Edit User #");
		jteOutput.setContext("h1", null);
		jteOutput.writeUserContent(id);
		jteOutput.writeContent("</h1>\n<a class=\"btn\" href=\"/users\">Back to list</a>\n\n");
		if (!errors.isEmpty()) {
			jteOutput.writeContent("\n    <ul class=\"errors\">\n        ");
			for (var err : errors) {
				jteOutput.writeContent("\n            <li>");
				jteOutput.setContext("li", null);
				jteOutput.writeUserContent(err);
				jteOutput.writeContent("</li>\n        ");
			}
			jteOutput.writeContent("\n    </ul>\n");
		}
		jteOutput.writeContent("\n\n<form method=\"post\" action=\"/users/edit/");
		jteOutput.setContext("form", "action");
		jteOutput.writeUserContent(id);
		jteOutput.setContext("form", null);
		jteOutput.writeContent("\">\n    <label>Email\n        <input type=\"email\" name=\"email\"");
		var __jte_html_attribute_0 = email;
		if (gg.jte.runtime.TemplateUtils.isAttributeRendered(__jte_html_attribute_0)) {
			jteOutput.writeContent(" value=\"");
			jteOutput.setContext("input", "value");
			jteOutput.writeUserContent(__jte_html_attribute_0);
			jteOutput.setContext("input", null);
			jteOutput.writeContent("\"");
		}
		jteOutput.writeContent(" required>\n    </label>\n    <label>Name\n        <input type=\"text\" name=\"name\"");
		var __jte_html_attribute_1 = name;
		if (gg.jte.runtime.TemplateUtils.isAttributeRendered(__jte_html_attribute_1)) {
			jteOutput.writeContent(" value=\"");
			jteOutput.setContext("input", "value");
			jteOutput.writeUserContent(__jte_html_attribute_1);
			jteOutput.setContext("input", null);
			jteOutput.writeContent("\"");
		}
		jteOutput.writeContent(" required>\n    </label>\n    <label>New Password (optional)\n        <input type=\"password\" name=\"password\">\n    </label>\n    <div style=\"margin-top:12px;\">\n        <button type=\"submit\">Save</button>\n    </div>\n</form>\n</body>\n</html>\n");
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		Long id = (Long)params.get("id");
		String email = (String)params.get("email");
		String name = (String)params.get("name");
		List<String> errors = (List<String>)params.get("errors");
		render(jteOutput, jteHtmlInterceptor, id, email, name, errors);
	}
}
