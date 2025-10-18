package com.jeesite.modules.sys.utils;

import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class NewDateUtils {
    /**
     * 获得当月第一天
     */
    public String getFirstDayOfMonth(String dateStr) {
        LocalDate date = LocalDate.parse(dateStr);
        LocalDate firstDayOfMonth = date.withDayOfMonth(1);
        return firstDayOfMonth.toString();
    }

    /**
     * 获得下月第一天
     */
    public String getNextMonthFirstDay(String dateStr) {
        LocalDate date = LocalDate.parse(dateStr);
        LocalDate nextMonthFirstDay = date.plusMonths(1).withDayOfMonth(1);
        return nextMonthFirstDay.toString();
    }

    /**
     * 获得明天日期
     */
    public String getNextDay(String dateStr) {
        LocalDate date = LocalDate.parse(dateStr);
        LocalDate nextDay = date.plusDays(1);
        return nextDay.toString();
    }

    /**
     * 获得一周前日期
     */
    public String getPreviousWeek(String dateStr) {
        LocalDate date = LocalDate.parse(dateStr);
        LocalDate previousWeek = date.minusWeeks(1);
        return previousWeek.toString();
    }

    /**
     * 获得一周前日期
     */
    public String getMonthByDate(String dateStr) {
        LocalDate date = LocalDate.parse(dateStr);
        String month = String.valueOf(date.getMonthValue());
        return month;
    }

    /**
     * 获得一天前日期
     */
    public String getPreviousDay(String dateStr) {
        LocalDate date = LocalDate.parse(dateStr);
        LocalDate previousDay = date.minusDays(1);
        return previousDay.toString();
    }
    /**
     * 获得一月前日期
     */
    public String getPreviousMonth(String dateStr,Integer time) {
        LocalDate date = LocalDate.parse(dateStr);
        LocalDate previousMonth = date.minusMonths(time);
        return previousMonth.toString();
    }

    /**
     * 获得当天月份和日期
     */
    public String getMonthAndDayByDate(String dateStr) {
        LocalDate date = LocalDate.parse(dateStr);
        String month = String.format("%02d", date.getMonthValue());
        String day = String.format("%02d", date.getDayOfMonth());
        return month + "-" + day;
    }
}
