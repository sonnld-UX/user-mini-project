package gg.jte.generated.precompiled.layout;
@SuppressWarnings("unchecked")
public final class JtebaseGenerated {
	public static final String JTE_NAME = "layout/base.jte";
	public static final int[] JTE_LINE_INFO = {0,0,0,0,0,7,7,7,7,28,28,28,31,31,31,0,1,1,1,1};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, String title, gg.jte.Content content) {
		jteOutput.writeContent("<!doctype html>\n<html lang=\"en\">\n<head>\n    <meta charset=\"UTF-8\">\n    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n    <title>");
		jteOutput.setContext("title", null);
		jteOutput.writeUserContent(title);
		jteOutput.writeContent("</title>\n    <style>\n        body { font-family: Arial, sans-serif; margin: 24px; }\n        table { border-collapse: collapse; width: 100%; margin-top: 16px; }\n        th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }\n        .actions { display: flex; gap: 8px; }\n        .errors { color: #b00020; margin-bottom: 12px; }\n        form.inline { display: inline; }\n        input { padding: 6px; width: 320px; max-width: 100%; }\n        label { display: block; margin-top: 10px; }\n        button, a.btn {\n            border: 1px solid #999;\n            padding: 6px 10px;\n            background: #f3f3f3;\n            text-decoration: none;\n            color: #111;\n            cursor: pointer;\n        }\n    </style>\n</head>\n<body>\n");
		jteOutput.setContext("body", null);
		jteOutput.writeUserContent(content);
		jteOutput.writeContent("\n</body>\n</html>\n");
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		String title = (String)params.get("title");
		gg.jte.Content content = (gg.jte.Content)params.get("content");
		render(jteOutput, jteHtmlInterceptor, title, content);
	}
}
