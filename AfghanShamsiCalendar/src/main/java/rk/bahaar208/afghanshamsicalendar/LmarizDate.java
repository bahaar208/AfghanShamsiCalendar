package rk.bahaar208.afghanshamsicalendar;

import java.time.LocalDate;
import java.time.chrono.HijrahChronology;
import java.time.chrono.HijrahDate;
import java.time.temporal.ChronoField;
import java.util.Calendar;

/*
 * LmarizDate.java
 * Copyright (c) 2025 Rahmatullah Momand (RK- Bahaar)
 * Licensed under the MIT License
 */

final class LmarizDate {

    private static final String[] AFGHAN_DAYS = {
            "شنبه", "یک‌شنبه", "دوشنبه", "سه‌شنبه", "چهارشنبه", "پنج‌شنبه", "جمعه"
    };

    private static final String[] AFGHAN_DAYS_ENGLISH = {
             "Shanba", "Yakshanba", "Doshanba", "Seshanba", "Chaharshanba", "Panjshanba", "Jumma"
    };

    private static final String[] PASHTO_DAYS_ENGLISH = {
            "Wanai", "Yawnai", "Dvanai", "Manzinai", "Salornai", "Penzanai", "Jumma"
    };

    private static final String[] PASHTO_DAYS = {
            "اوه نۍ", "يو نۍ", "دوه نۍ", "منځينۍ", "څلور نۍ", "پنځه نۍ", "جمعه"
    };

    private static final String[] PERSIAN_DAYS_ENGLISH = {
             "Shanbe", "Yekshanbe", "Doshanbe", "Seshanbe", "Chaharshanbe", "Panjshanbe", "Jumme"
    };

    private static final String[] ENGLISH_DAYS = {
             "Saturday", "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday"};


    private static final String[] KURDISH_SORANI_DAYS = {"شەممە", "یەك شەممە", "دووشەممە", "سێ شەممە", "چوار شەممە", "پێنج شەممە", "هه‌ینی"};

    private static final String[] KURDISH_SORANI_ENGLISH_DAYS = {"Shamma", "Yek Shamma", "Doo Shamma", "Se Shamma", "Chwar Shamma", "Pench Shamma", "Heni"};




    public static String getToday(
    int year,
    int month,
    int day,
    String[] daysArray) {

        int[] gDate = shamsiToGregorian(year, month, day);
        Calendar cal = Calendar.getInstance();
        cal.set(gDate[0], gDate[1] - 1, gDate[2]);
        int dayOfWeek = cal.get(Calendar.DAY_OF_WEEK); // 1 = Sunday
        return daysArray[(dayOfWeek + 6 + 1) % 7]; // Saturday = 0
    }




    public static String getToday1(int year, int month, int day, String[] daysArray) {

        int[] gDate = shamsiToGregorian(year, month, day);
        Calendar cal = Calendar.getInstance();
        cal.set(gDate[0], gDate[1] - 1, gDate[2]);
        int dayOfWeek = cal.get(Calendar.DAY_OF_WEEK);
        return daysArray[(dayOfWeek + 6 + 1) % 7];
    }

    private static final String[] PASHTO_MONTHS = {
            "", "وری", "غویی", "غبرګولی", "چنګاښ", "زمری", "وږی",
            "تله", "لړم", "لیندۍ", "مرغومی", "سلواغه", "کب"
    };

    private static final String[] PASHTO_MONTHS_ROMAN = { "", "Wray", "Ghwayee", "Ghabargolay", "Changakh", "Zmaray", "Wagay",
            "Tala", "Larham", "Lindai", "Margoomay", "Salwagha", "Kab" };


    private static final String[] AFGHAN_MONTHS = {
            "", "حمل", "ثور", "جوزا", "سرطان", "اسد", "سنبله",
            "میزان", "عقرب", "قوس", "جدی", "دلو", "حوت"
    };



    private static final String[] AFGHAN_ENGLISH_MONTHS = {
            "", "Hamal", "Sawar", "Jawza", "Sirtan", "Asad",
            "Sanbola", "Mezan", "Aqrab", "Qawas", "Jaddi", "Dalva",
            "Huth"
    };


    // === Hijri Month Names ===
    private static final String[] HIJRI_ENGLISH_MONTHS = {
            "", "Muharam", "Safar", "Rabi-ul-Awal", "Rabi-ul-Akhir", "Jumad-ul-Awal",
            "Jumad-ul-Akhir", "Rajab", "Shaaban", "Ramadan", "Shawal", "Zulqida", "Zulhija"
    };

    private static final String[] HIJRI_ARABIC_MONTHS = {
            "", "ٱلْمُحَرَّم", "صَفَر", "رَبِيع ٱلْأَوَّل", "رَبِيع ٱلْآخِر",
            "جُمَادَىٰ ٱلْأُولَىٰ", "جُمَادَىٰ ٱلْآخِرَة", "رَجَب", "شَعْبَان",
            "رَمَضَان", "شَوَّال", "ذُو ٱلْقَعْدَة", "ذُو ٱلْحِجَّة"
    };

    // === Gregorian Month Names ===
    private static final String[] GREGORIAN_MONTHS = {
            "", "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"
    };




    private static final String[] IRANIAN_PERSIAN_MONTHS = {
            "",
            "فروردین",
            "اردیبهشت",
            "خرداد",
            "تیر",
            "مرداد",
            "شهریور",
            "مهر",
            "آبان",
            "آذر",
            "دی",
            "بهمن",
            "اسفند"
    };


    private static final String[] IRANIAN_ENGLISH_MONTHS = {
            "",
            "Farvardin",
            "Ordibehesht",
            "Khordad",
            "Tir",
            "Mordad",
            "Shahrivar",
            "Mehr",
            "Aban",
            "Azar",
            "Dey",
            "Bahman",
            "Esfand"
    };





    private static final String[] KURDISH_MONTHS = {
            "",
            "خاکه‌لێوه",
            "گوڵان",
            "جۆزەردان",
            "پووشپەڕ",
            "گەلاوێژ",
            "خەرمانان",
            "ڕەزبەر",
            "گەڵاڕێزان",
            "سەرماوەز",
            "بەفرانبار",
            "ڕێبەندان",
            "رەشەمە"
    };

    private static final String[] KURDISH_ENGLISH_MONTHS = {
            "",
            "Khakelawa",
            "Gulan",
            "Jozardan",
            "Pushpar",
            "Gelawesh",
            "Khermanan",
            "Razbar",
            "Gelarzan",
            "Sarmawez",
            "Befranbar",
            "Rebandan",
            "Reshame"
    };







// === Public Getters ===

    public static String PashtoDays(int day, int month, int year){
        return getToday(year, month, day, PASHTO_DAYS);
    }

    public static String PashtoDaysEnglish(int day, int month, int year){
        return getToday(year, month, day, PASHTO_DAYS_ENGLISH);
    }

    public static String AfghanDays(int day, int month, int year){
        return getToday(year, month, day, AFGHAN_DAYS);
    }


    public static String EnglishDays(int day, int month, int year){
        return getToday(year, month, day, ENGLISH_DAYS);
    }

    public static String AfghanDaysEnglish(int day, int month, int year){
        return getToday(year, month, day, AFGHAN_DAYS_ENGLISH);
    }

    public static String PersianDaysEnglish(int day, int month, int year){
        return getToday(year, month, day, PERSIAN_DAYS_ENGLISH);
    }

    public static String KurdishDays(int day, int month, int year){
        return getToday(year, month, day, KURDISH_SORANI_DAYS);
    }

    public static String KurdishDaysEnglish(int day, int month, int year){
        return getToday(year, month, day, KURDISH_SORANI_ENGLISH_DAYS);
    }












    public static String PashtoMonthName(int month) {
        return PASHTO_MONTHS[month];
    }


    public static String PashtoMonthLatinName(int month) {
        return PASHTO_MONTHS_ROMAN[month];
    }


    public static String AfghanMonthName(int month) {
        return AFGHAN_MONTHS[month];
    }

    public static String HijriEnglishMonthName(int month) {
        return (month >= 1 && month <= 12) ? HIJRI_ENGLISH_MONTHS[month] : "";
    }

    public static String HijriArabicMonthName(int month) {
        return (month >= 1 && month <= 12) ? HIJRI_ARABIC_MONTHS[month] : "";
    }

    public static String GregorianMonthName(int month) {
        return (month >= 1 && month <= 12) ? GREGORIAN_MONTHS[month] : "";

    }


    public static String AfghanEnglishMonthName(int month) {
        return (month >= 1 && month <= 12) ? AFGHAN_ENGLISH_MONTHS[month] : "";
    }














    public static String PersianMonthName(int month) {
        return (month >= 1 && month <= 12) ? IRANIAN_PERSIAN_MONTHS[month] : "";

    }


    public static String IranianEnglishMonthName(int month) {
        return (month >= 1 && month <= 12) ? IRANIAN_ENGLISH_MONTHS[month] : "";
    }





    public static String KurdishSoraniMonthName(int month) {
        return (month >= 1 && month <= 12) ? KURDISH_MONTHS[month] : "";

    }


    public static String KurdishSoraniEnglishMonthName(int month) {
        return (month >= 1 && month <= 12) ? KURDISH_ENGLISH_MONTHS[month] : "";
    }











    public static boolean isLmarizLeapYear(int year) {
        int mod = year % 33;
        return mod == 1 || mod == 5 || mod == 9 || mod == 13 || mod == 17 ||
                mod == 22 || mod == 26 || mod == 30;
    }

    public static int getLmarizMonthLength(int year, int month) {
        if (month <= 6) return 31;
        if (month <= 11) return 30;
        return isLmarizLeapYear(year) ? 30 : 29;
    }

    public static int[] gregorianToShamsi(int gy, int gm, int gd) {
        int[] g_days_in_month = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        int[] j_days_in_month = {31, 31, 31, 31, 31, 31, 30, 30, 30, 30, 30, 29};

        if ((gy % 4 == 0 && gy % 100 != 0) || (gy % 400 == 0))
            g_days_in_month[1] = 29;

        int gy_day_no = 365 * (gy - 1600) + ((gy - 1600 + 3) / 4)
                - ((gy - 1600 + 99) / 100) + ((gy - 1600 + 399) / 400);

        for (int i = 0; i < gm - 1; ++i)
            gy_day_no += g_days_in_month[i];

        gy_day_no += gd - 1;

        int j_day_no = gy_day_no - 79;
        int j_np = j_day_no / 12053;
        j_day_no %= 12053;

        int jy = 979 + 33 * j_np + 4 * (j_day_no / 1461);
        j_day_no %= 1461;

        if (j_day_no >= 366) {
            jy += (j_day_no - 1) / 365;
            j_day_no = (j_day_no - 1) % 365;
        }

        int jm = 0;
        while (jm < 11 && j_day_no >= j_days_in_month[jm]) {
            j_day_no -= j_days_in_month[jm];
            jm++;
        }

        int jd = j_day_no + 1;

        return new int[]{jy, jm + 1, jd};
    }

    public static int[] shamsiToGregorian(int jy, int jm, int jd) {
        int[] j_days_in_month = {31, 31, 31, 31, 31, 31, 30, 30, 30, 30, 30, 29};

        jy -= 979;
        int days = 365 * jy + (jy / 33) * 8 + ((jy % 33 + 3) / 4);
        for (int i = 0; i < jm - 1; ++i) days += j_days_in_month[i];
        days += jd - 1;

        int g_day_no = days + 79;
        int gy = 1600 + 400 * (g_day_no / 146097);
        g_day_no %= 146097;

        boolean leap = true;
        if (g_day_no >= 36525) {
            g_day_no--;
            gy += 100 * (g_day_no / 36524);
            g_day_no %= 36524;

            if (g_day_no >= 365) g_day_no++;
            else leap = false;
        }

        gy += 4 * (g_day_no / 1461);
        g_day_no %= 1461;

        if (g_day_no >= 366) {
            leap = false;
            g_day_no--;
            gy += g_day_no / 365;
            g_day_no %= 365;
        }

        int[] g_days_in_month = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        if (leap) g_days_in_month[1] = 29;

        int gm = 0;
        while (g_day_no >= g_days_in_month[gm]) {
            g_day_no -= g_days_in_month[gm];
            gm++;
        }

        int gd = g_day_no + 1;

        return new int[]{gy, gm + 1, gd};
    }

    public static int[] gregorianToHijri(int year, int month, int day) {
        LocalDate date = LocalDate.of(year, month, day);
        HijrahDate hijri = HijrahChronology.INSTANCE.date(date);
        int hy = hijri.get(ChronoField.YEAR);
        int hm = hijri.get(ChronoField.MONTH_OF_YEAR);
        int hd = hijri.get(ChronoField.DAY_OF_MONTH);
        return new int[]{hy, hm, hd};
    }



    public static String getWeekdayName(int year, int month, int day) {
        int[] gDate = shamsiToGregorian(year, month, day);
        Calendar cal = Calendar.getInstance();
        cal.set(gDate[0], gDate[1] - 1, gDate[2]);
        int dayOfWeek = cal.get(Calendar.DAY_OF_WEEK); // 1 = Sunday
        return AFGHAN_DAYS[(dayOfWeek + 6 + 1) % 7]; // Saturday = 0
    }

    public static int getDayOfWeekIndex(int year, int month, int day) {
        int[] gDate = shamsiToGregorian(year, month, day);
        Calendar cal = Calendar.getInstance();
        cal.set(gDate[0], gDate[1] - 1, gDate[2]);
        int dayOfWeek = cal.get(Calendar.DAY_OF_WEEK); // 1 = Sunday
        return (dayOfWeek + 6 + 1) % 7; // Saturday = 0

    }

    public static int getDayOfFirstWeekIndex(int year, int month) {
        int[] gDate = shamsiToGregorian(year, month, 1);
        Calendar cal = Calendar.getInstance();
        cal.set(gDate[0], gDate[1] - 1, gDate[2]);
        int dayOfWeek = cal.get(Calendar.DAY_OF_WEEK);
        return (dayOfWeek + 6 + 1) % 7;
    }

}

