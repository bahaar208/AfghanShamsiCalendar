package rk.bahaar208.afghanshamsicalendar;

import java.time.LocalDate;


/*
 * AfghanShamsiCalendar.java
 * Copyright (c) 2025 Rahmatullah Momand (RK- Bahaar)
 * Licensed under the MIT License
 */

public class AfghanShamsiCalendar {

    private LocalDate gregorianDate;
    private int shYear, shMonth, shDay;

    public AfghanShamsiCalendar() {
        setGregorianDate(LocalDate.now());
    }

    public AfghanShamsiCalendar(LocalDate date) {
        setGregorianDate(date);
    }

    public AfghanShamsiCalendar(int gYear, int gMonth, int gDay) {
        setGregorianDate(LocalDate.of(gYear, gMonth, gDay));
    }

    public AfghanShamsiCalendar(boolean isShamsi, int shamsiYear, int shamsiMonth, int shamsiDay) {
        if (isShamsi) {
            setShamsiDate(shamsiYear, shamsiMonth, shamsiDay);
        } else {
            setGregorianDate(LocalDate.of(shamsiYear, shamsiMonth, shamsiDay));
        }
    }

    public void setGregorianDate(LocalDate date) {
        this.gregorianDate = date;
        updateFromGregorian();
    }

    public void setGregorianDate(int year, int month, int day) {
        this.gregorianDate = LocalDate.of(year, month, day);
        updateFromGregorian();
    }

    public void setShamsiDate(int shYear, int shMonth, int shDay) {
        int[] g = LmarizDate.shamsiToGregorian(shYear, shMonth, shDay);
        this.gregorianDate = LocalDate.of(g[0], g[1], g[2]);
        updateFromGregorian();
    }


    public void setShYear(int year) {
        setShamsiDate(year, this.shMonth, this.shDay);
    }

    public void setShMonth(int month) {
        setShamsiDate(this.shYear, month, this.shDay);
    }

    public void setShDay(int day) {
        setShamsiDate(this.shYear, this.shMonth, day);
    }


    private void updateFromGregorian() {
        int[] sh = LmarizDate.gregorianToShamsi(
                gregorianDate.getYear(),
                gregorianDate.getMonthValue(),
                gregorianDate.getDayOfMonth()
        );
        this.shYear = sh[0];
        this.shMonth = sh[1];
        this.shDay = sh[2];

    }


    public LocalDate getGregorianDate() {
        return gregorianDate;
    }

    public int getGrgYear() {
        return gregorianDate.getYear();
    }

    public int getGrgMonth() {
        return gregorianDate.getMonthValue();
    }

    public int getGrgDay() {
        return gregorianDate.getDayOfMonth();
    }

    public int getShYear() {
        return shYear;
    }

    public int getShMonth() {
        return shMonth;
    }

    public int getShDay() {
        return shDay;
    }

    public String getHijriDate(){
        int hDate [] = LmarizDate.gregorianToHijri(getGrgYear(), getGrgMonth(), getGrgDay());
        return hDate[0]+"-"+hDate[1]+"-"+hDate[2];
    }

    public String getShamsiDate(){
        return shYear+"-"+shMonth+"-"+shDay;
    }

    public int getHijriYear() {
        int[] h = LmarizDate.gregorianToHijri(
                getGrgYear(), getGrgMonth(), getGrgDay()
        );
        return h[0];
    }

    public int getHijriMonth() {
        int[] h = LmarizDate.gregorianToHijri(
                getGrgYear(), getGrgMonth(), getGrgDay()
        );
        return h[1];
    }

    public int getHijriDay() {
        int[] h = LmarizDate.gregorianToHijri(
                getGrgYear(), getGrgMonth(), getGrgDay()
        );
        return h[2];
    }


    public boolean isShamsiLeapYear() {
        return LmarizDate.isLmarizLeapYear(shYear);
    }

    public boolean isShamsiLeapYear(int shamsiYear) {
        return LmarizDate.isLmarizLeapYear(shamsiYear);
    }

    public int getAfghanMonthLength(int shamsiYear, int shamsiMonth) {
        return LmarizDate.getLmarizMonthLength(shamsiYear, shamsiMonth);
    }

    public int getAfghanMonthLength() {
        return LmarizDate.getLmarizMonthLength(shYear, shMonth);
    }

    public String getWeekdayName() {
        return LmarizDate.getWeekdayName(shYear, shMonth, shDay);
    }

    public String getFirstWeekdayOfMonth() {
        return LmarizDate.getWeekdayName(shYear, shMonth, 1);
    }

    public int getDayOfWeek() {
        return LmarizDate.getDayOfFirstWeekIndex(shYear, shMonth);
    }

    public int getWeekdayIndex() {
        return LmarizDate.getDayOfWeekIndex(shYear, shMonth, shDay);
    }

    public int getWeekdayIndexOfFirstDay() {
        return LmarizDate.getDayOfWeekIndex(shYear, shMonth, 1);
    }




    public String AfghanMonthEnglishName() {
        return LmarizDate.AfghanEnglishMonthName(shMonth);
    }

    public String AfghanMonthEnglishNameByIndex(int index) {
        return LmarizDate.AfghanEnglishMonthName(index);
    }

    public String PashtoMonthNameByIndex(int index) {
        return LmarizDate.PashtoMonthName(index);
    }

    public String PashtoMonthEnglishNameByIndex(int index) {
        return LmarizDate.PashtoMonthLatinName(index);
    }

    public String AfghanMonthNameByIndex(int index) {
        return LmarizDate.AfghanMonthName(index);
    }

    public String GregorianMonthNameByIndex(int index) {
        return LmarizDate.GregorianMonthName(index);
    }

    public String HijriMonthArabicNameByIndex(int index) {
        return LmarizDate.HijriArabicMonthName(index);
    }

    public String HijriMonthEnglishNameByIndex(int index) {
        return LmarizDate.HijriEnglishMonthName(index);
    }







    public String PashtoMonthName() {
        return LmarizDate.PashtoMonthName(shMonth);
    }

    public String PashtoMonthEnglishName() {
        return LmarizDate.PashtoMonthLatinName(shMonth);
    }

    public String AfghanMonthName() {
        return LmarizDate.AfghanMonthName(shMonth);
    }

    public String GregorianMonthName() {
        return LmarizDate.GregorianMonthName(getGrgMonth());
    }

    public String HijriMonthArabicName() {
        return LmarizDate.HijriArabicMonthName(getHijriMonth());
    }

    public String HijriMonthEnglishName() {
        return LmarizDate.HijriEnglishMonthName(getHijriMonth());
    }












    public String ShamsiIranianPersianMonthName() {
        return LmarizDate.PersianMonthName(shMonth);
    }

    public String ShamsiIranianPersianMonthNameByIndex(int index) {
        return LmarizDate.PersianMonthName(index);
    }


    public String ShamsiIranianMonthEnglishName() {
        return LmarizDate.IranianEnglishMonthName(shMonth);
    }

    public String ShamsiIranianMonthEnglishNameByIndex(int index) {
        return LmarizDate.IranianEnglishMonthName(index);
    }







    public String KurdishMonthName() {
        return LmarizDate.KurdishSoraniMonthName(shMonth);
    }

    public String KurdishMonthNameByIndex(int index) {
        return LmarizDate.KurdishSoraniMonthName(index);
    }


    public String KurdishMonthEnglishName() {
        return LmarizDate.KurdishSoraniEnglishMonthName(shMonth);
    }

    public String KurdishMonthEnglishNameByIndex(int index) {
        return LmarizDate.KurdishSoraniEnglishMonthName(index);
    }















    public String AfghanDayName(){
        return LmarizDate.AfghanDays(shDay, shMonth, shYear);
    }
    public String AfghanDayEnglishName(){
        return LmarizDate.AfghanDaysEnglish(shDay, shMonth, shYear);
    }
    public String PersainDayEnglishName(){
        return LmarizDate.PersianDaysEnglish(shDay, shMonth, shYear);
    }
    public String KurdishDayName(){
        return LmarizDate.KurdishDays(shDay, shMonth, shYear);
    }
    public String KurdishDayEnglishName(){
        return LmarizDate.KurdishDaysEnglish(shDay, shMonth, shYear);
    }
    public String EnglishDayName(){
        return LmarizDate.EnglishDays(shDay, shMonth, shYear);
    }
    public String PashtoDayName(){
        return LmarizDate.PashtoDays(shDay, shMonth, shYear);
    }
    public String PashtoDayEnglishName(){
        return LmarizDate.PashtoDaysEnglish(shDay, shMonth, shYear);
    }



}
