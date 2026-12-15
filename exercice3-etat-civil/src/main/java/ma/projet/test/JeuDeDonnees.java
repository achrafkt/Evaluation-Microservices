package ma.projet.test;

import ma.projet.beans.Femme;
import ma.projet.beans.Homme;
import ma.projet.beans.Mariage;
import ma.projet.service.FemmeService;
import ma.projet.service.HommeService;
import ma.projet.service.MariageService;

import java.time.LocalDate;

/**
 * 测试数据集：按题目要求创建 10 名女性与 5 名男性，以及若干婚姻记录。
 * SAFI SAID 的婚姻与题目示例完全一致。
 */
public final class JeuDeDonnees {

    private JeuDeDonnees() {
    }

    /** 快捷方法：创建 LocalDate */
    private static LocalDate d(int annee, int mois, int jour) {
        return LocalDate.of(annee, mois, jour);
    }

    public static void charger() {
        HommeService hs = new HommeService();
        FemmeService fs = new FemmeService();
        MariageService ms = new MariageService();

        // ---------- 10 名女性（姓, 名）----------
        Femme salima = new Femme("RAMI", "SALIMA", "0661111101", "Casablanca", d(1968, 4, 12));
        Femme amal = new Femme("ALI", "AMAL", "0661111102", "Rabat", d(1972, 7, 3));
        Femme wafa = new Femme("ALAOUI", "WAFA", "0661111103", "Fès", d(1978, 1, 25));
        Femme karima = new Femme("ALAMI", "KARIMA", "0661111104", "Marrakech", d(1966, 11, 9));
        Femme nadia = new Femme("BENNIS", "NADIA", "0661111105", "Tanger", d(1950, 2, 17));
        Femme fatima = new Femme("ZAHRA", "FATIMA", "0661111106", "Agadir", d(1980, 5, 30));
        Femme hind = new Femme("SAIDI", "HIND", "0661111107", "Meknès", d(1982, 9, 14));
        Femme laila = new Femme("CHAOUI", "LAILA", "0661111108", "Oujda", d(1985, 12, 1));
        Femme sanaa = new Femme("FASSI", "SANAA", "0661111109", "Kénitra", d(1975, 3, 22));
        Femme meriem = new Femme("KABBAJ", "MERIEM", "0661111110", "Tétouan", d(1990, 8, 8));
        for (Femme f : new Femme[]{salima, amal, wafa, karima, nadia, fatima, hind, laila, sanaa, meriem}) {
            fs.create(f);
        }

        // ---------- 5 名男性（姓, 名）----------
        Homme safi = new Homme("SAFI", "SAID", "0662222201", "Casablanca", d(1960, 6, 15));
        Homme alaoui = new Homme("ALAOUI", "YOUSSEF", "0662222202", "Rabat", d(1962, 10, 2));
        Homme benani = new Homme("BENANI", "KARIM", "0662222203", "Fès", d(1970, 4, 21));
        Homme tazi = new Homme("TAZI", "OMAR", "0662222204", "Tanger", d(1972, 1, 11));
        Homme idrissi = new Homme("IDRISSI", "HASSAN", "0662222205", "Agadir", d(1980, 7, 7));
        for (Homme h : new Homme[]{safi, alaoui, benani, tazi, idrissi}) {
            hs.create(h);
        }

        // ---------- 婚姻（dateFin = null 表示仍在进行中）----------
        // SAFI SAID：与题目示例一致（1 段失败 + 3 段进行中，共 4 位妻子）
        ms.create(new Mariage(safi, karima, d(1989, 9, 3), d(1990, 9, 3), 0));
        ms.create(new Mariage(safi, salima, d(1990, 9, 3), null, 4));
        ms.create(new Mariage(safi, amal, d(1995, 9, 3), null, 2));
        ms.create(new Mariage(safi, wafa, d(2000, 11, 4), null, 3));
        // ALAOUI YOUSSEF
        ms.create(new Mariage(alaoui, nadia, d(1975, 5, 10), d(1991, 6, 1), 2));
        ms.create(new Mariage(alaoui, karima, d(1992, 1, 15), null, 2));
        // BENANI KARIM
        ms.create(new Mariage(benani, nadia, d(1993, 3, 12), null, 1));
        ms.create(new Mariage(benani, fatima, d(2005, 6, 20), null, 1));
        // TAZI OMAR
        ms.create(new Mariage(tazi, sanaa, d(2001, 4, 10), null, 3));
        ms.create(new Mariage(tazi, laila, d(2008, 2, 1), d(2012, 3, 1), 0));
        ms.create(new Mariage(tazi, hind, d(2008, 7, 1), null, 2));
        // IDRISSI HASSAN
        ms.create(new Mariage(idrissi, laila, d(2013, 5, 5), null, 1));
        ms.create(new Mariage(idrissi, meriem, d(2015, 2, 14), null, 2));
    }
}
