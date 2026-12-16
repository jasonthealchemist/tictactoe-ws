package com.svi.constant;

public final class ValidationPatterns {

    public static final String UUID = "^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$";
    public static final String DATE_TIME = "^\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}$";
    // no commas or line breaks, because names are stored in a comma-delimited file;
    // * (not +) so an empty optional value is accepted like an omitted one
    public static final String PLAYER_NAME = "^[^,\\r\\n]*$";
    public static final String ROOM_CODE = "^[^,\\r\\n]*$";

    private ValidationPatterns() {
    }
}
