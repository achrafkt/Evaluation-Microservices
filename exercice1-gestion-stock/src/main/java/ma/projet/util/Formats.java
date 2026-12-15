package ma.projet.util;

import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * 格式化工具类：统一日期与价格的显示格式。
 */
public final class Formats {

    /** 法语长日期格式，例如 "14 mars 2013" */
    private static final DateTimeFormatter DATE_LONGUE =
            DateTimeFormatter.ofPattern("d MMMM yyyy", Locale.FRENCH);

    /** 价格格式：整数时不显示小数，例如 "120" 或 "99.5" */
    private static final DecimalFormat PRIX = new DecimalFormat("#.##");

    private Formats() {
    }

    /** 将日期格式化为 "14 Mars 2013"（月份首字母大写） */
    public static String dateLongue(LocalDate date) {
        String s = date.format(DATE_LONGUE);
        String[] parties = s.split(" ");
        parties[1] = Character.toUpperCase(parties[1].charAt(0)) + parties[1].substring(1);
        return String.join(" ", parties);
    }

    /** 将价格格式化为 "120 DH" */
    public static String prix(double prix) {
        return PRIX.format(prix) + " DH";
    }
}
