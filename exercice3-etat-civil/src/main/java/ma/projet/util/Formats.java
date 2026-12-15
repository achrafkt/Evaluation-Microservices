package ma.projet.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * 格式化工具类：统一日期的显示格式（dd/MM/yyyy）。
 */
public final class Formats {

    private static final DateTimeFormatter DATE_COURTE = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private Formats() {
    }

    /** 将日期格式化为 "03/09/1990"，null 显示为 "-" */
    public static String date(LocalDate date) {
        return date == null ? "-" : date.format(DATE_COURTE);
    }
}
