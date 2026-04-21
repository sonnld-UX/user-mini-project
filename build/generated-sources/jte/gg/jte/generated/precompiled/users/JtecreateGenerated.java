package gg.jte.generated.precompiled.users;
import java.util.List;
@SuppressWarnings("unchecked")
public final class JtecreateGenerated {
	public static final String JTE_NAME = "users/create.jte";
	public static final int[] JTE_LINE_INFO = {0,0,1,1,1,1,29,29,29,31,31,32,32,32,33,33,35,35,39,39,39,39,39,39,39,39,39,42,42,42,42,42,42,42,42,42,53,53,53,1,2,3,3,3,3};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, String email, String name, List<String> errors) {
		jteOutput.writeContent("<!doctype html>\n<html lang=\"en\">\n<head>\n    <meta charset=\"UTF-8\">\n    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n    <title>Create User</title>\n    <style>\n        body { font-family: Arial, sans-serif; margin: 24px; }\n        .errors { color: #b00020; margin-bottom: 12px; }\n        input { padding: 6px; width: 320px; max-width: 100%; }\n        label { display: block; margin-top: 10px; }\n        button, a.btn {\n            border: 1px solid #999;\n            padding: 6px 10px;\n            background: #f3f3f3;\n            text-decoration: none;\n            color: #111;\n            cursor: pointer;\n        }\n    </style>\n</head>\n<body>\n<h1>Create User</h1>\n<a class=\"btn\" href=\"/users\">Back to list</a>\n\n");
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
		jteOutput.writeContent("\n\n<form method=\"post\" action=\"/users/create\">\n    <label>Email\n        <input type=\"email\" name=\"email\"");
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
		jteOutput.writeContent(" required>\n    </label>\n    <label>Password\n        <input type=\"password\" name=\"password\" required>\n    </label>\n    <div style=\"margin-top:12px;\">\n        <button type=\"submit\">Create</button>\n    </div>\n</form>\n</body>\n</html>\n");
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		String email = (String)params.get("email");
		String name = (String)params.get("name");
		List<String> errors = (List<String>)params.get("errors");
		render(jteOutput, jteHtmlInterceptor, email, name, errors);
	}
}
