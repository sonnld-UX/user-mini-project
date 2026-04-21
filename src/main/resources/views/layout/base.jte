@param String title
@param gg.jte.Content content
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${title}</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 24px; }
        table { border-collapse: collapse; width: 100%; margin-top: 16px; }
        th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
        .actions { display: flex; gap: 8px; }
        .errors { color: #b00020; margin-bottom: 12px; }
        form.inline { display: inline; }
        input { padding: 6px; width: 320px; max-width: 100%; }
        label { display: block; margin-top: 10px; }
        button, a.btn {
            border: 1px solid #999;
            padding: 6px 10px;
            background: #f3f3f3;
            text-decoration: none;
            color: #111;
            cursor: pointer;
        }
    </style>
</head>
<body>
${content}
</body>
</html>
