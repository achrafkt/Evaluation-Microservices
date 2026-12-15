package ma.projet.util;

import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * 格式化工具类：统一日期与价格的显示格式。
 */
public final class Formats {

    /** 法语长日期格式，例如 "14 janvier 2013" */
    private static final DateTimeFormatter DATE_LONGUE =
            DateTimeFormatter.ofPattern("d MMMM yyyy", Locale.FRENCH);

    /** 短日期格式，例如 "10/02/2013" */
    private static final DateTimeFormatter DATE_COURTE = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    /** 价格格式：整数时不显示小数 */
    private static final DecimalFormat PRIX = new DecimalFormat("#.##");

    private Formats() {
    }

    /** 将日期格式化为 "14 Janvier 2013"（月份首字母大写） */
    public static String dateLongue(LocalDate date) {
        if (date == null) return "-";
        String[] parties = date.format(DATE_LONGUE).split(" ");
        parties[1] = Character.toUpperCase(parties[1].charAt(0)) + parties[1].substring(1);
        return String.join(" ", parties);
    }

    /** 将日期格式化为 "10/02/2013" */
    public static String dateCourte(LocalDate date) {
        return date == null ? "-" : date.format(DATE_COURTE);
    }

    /** 将价格格式化为 "1500 DH" */
    public static String prix(double prix) {
        return PRIX.format(prix) + " DH";
    }
}
