package com.svi.constant;

public final class ValidationPatterns {

    public static final String ID = "^[A-Za-z0-9-]{1,64}$";
    public static final String DATE_TIME = "^\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}$";
    // no commas or line breaks, because names are stored in a comma-delimited file
    public static final String PLAYER_NAME = "^[^,\\r\\n]+$";

    private ValidationPatterns() {
    }
}
