package com.shabp.rokid.notificationhistory;

import java.util.regex.Pattern;

final class NotificationEntry {
    // Rokid exposes the prompt on its own, after a message, or as a joined text item.
    private static final String SPACE = "[\\s\\p{Z}]";
    private static final String EXPAND_HINT =
            String.join(SPACE + "+", "look", "up", "to", "expand[.!]?");
    private static final Pattern EXPAND_HINT_PATTERN = Pattern.compile(
            "^" + SPACE + "*(?:" + EXPAND_HINT + SPACE + "*[·|,]" + SPACE + "*)+"
                    + "|(?:^" + SPACE + "*|" + SPACE + "*[·|,]" + SPACE + "*|" + SPACE + "+)"
                    + EXPAND_HINT + "(?=" + SPACE + "*(?:[·|,]|$))",
            Pattern.CASE_INSENSITIVE);

    final long id;
    final String packageName;
    final String appName;
    final String title;
    final String body;
    final long postedAt;

    NotificationEntry(long id, String packageName, String appName, String title, String body, long postedAt) {
        this.id = id;
        this.packageName = packageName;
        this.appName = appName;
        this.title = withoutExpandHint(title);
        this.body = withoutExpandHint(body);
        this.postedAt = postedAt;
    }

    static String withoutExpandHint(String text) {
        return EXPAND_HINT_PATTERN.matcher(text).replaceAll("").trim();
    }
}
