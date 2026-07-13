/*     */ package br.sisama.ambiental.lib.util;
/*     */ 
/*     */

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DateUtil
/*     */ {
/*     */   public static final String DEFAULT_DATETIME_FORMAT = "dd/MM/yyyy HH:mm";
/*     */   public static final String DEFAULT_DATE_FORMAT = "dd/MM/yyyy";
/*     */   public static final String DEFAULT_TIME_FORMAT = "HH:mm";
/*  19 */   public static final Locale local = new Locale("pt", "BR");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int compare(Date date1, Date date2) {
/*  29 */     return date1.compareTo(date2);
/*     */   }
/*     */   
/*     */   public static int compareDateOnly(Date date1, Date date2) throws ParseException {
/*  33 */     DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
/*  34 */     return compare(df.parse(df.format(date1)), df.parse(df.format(date2)));
/*     */   }
/*     */   
/*     */   public static String format(Date date) {
/*  38 */     DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
/*  39 */     return df.format(date);
/*     */   }
/*     */   
/*     */   public static String format(Date date, String format) {
/*  43 */     DateFormat df = new SimpleDateFormat(format);
/*  44 */     return df.format(date);
/*     */   }
/*     */   
/*     */   public static Date today() throws ParseException {
/*  48 */     DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
/*  49 */     Date today = df.parse(df.format(new Date()));
/*  50 */     return today;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Date get(String param) throws ParseException {
/*  58 */     DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
/*  59 */     return df.parse(param);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Date get(String param, String format) throws ParseException {
/*  68 */     DateFormat df = new SimpleDateFormat(format);
/*  69 */     return df.parse(param);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Date dateTime(Date date, Date time) {
/*  79 */     Calendar c1 = Calendar.getInstance();
/*  80 */     c1.setTime(date);
/*     */     
/*  82 */     Calendar c2 = Calendar.getInstance();
/*  83 */     c2.setTime(time);
/*     */     
/*  85 */     c1.set(11, c2.get(11));
/*  86 */     c1.set(12, c2.get(12));
/*  87 */     c1.set(13, c2.get(13));
/*  88 */     c1.set(14, c2.get(14));
/*     */     
/*  90 */     return c1.getTime();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Date add(Date date, Integer amount, int calendarField) {
/* 103 */     Calendar c1 = Calendar.getInstance();
/* 104 */     c1.setTime(date);
/* 105 */     c1.add(calendarField, amount.intValue());
/*     */     
/* 107 */     return c1.getTime();
/*     */   }
/*     */   
/*     */   public static Calendar getCalendar(Date date) {
/* 111 */     Calendar calendar = Calendar.getInstance();
/* 112 */     calendar.setTime(date);
/* 113 */     return calendar;
/*     */   }
/*     */   
/*     */   public static int getYear(Date date) {
/* 117 */     return getCalendar(date).get(1);
/*     */   }
/*     */   
/*     */   public static int getMonth(Date date) {
/* 121 */     return getCalendar(date).get(2) + 1;
/*     */   }
/*     */   
/*     */   public static int getDay(Date date) {
/* 125 */     return getCalendar(date).get(5);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Date firstDayInYear(int year) {
/* 135 */     Calendar calendar = Calendar.getInstance();
/* 136 */     calendar.set(1, year);
/* 137 */     calendar.set(2, 0);
/* 138 */     calendar.set(5, 1);
/* 139 */     return calendar.getTime();
/*     */   }
/*     */ 
/*     */   
/*     */   public static Date getDataComHoraFinal(Date date) {
/* 144 */     Calendar calendar = Calendar.getInstance();
/* 145 */     calendar.setTime(date);
/* 146 */     calendar.set(11, calendar.getMaximum(11));
/* 147 */     calendar.set(12, calendar.getMaximum(12));
/* 148 */     calendar.set(13, calendar.getMaximum(13));
/* 149 */     calendar.set(14, calendar.getMaximum(14));
/*     */     
/* 151 */     return calendar.getTime();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Date getFirstDayOfMonth(Date data) {
/* 163 */     Date aux = new Date(data.getTime());
/* 164 */     Calendar c = Calendar.getInstance(local);
/* 165 */     c.setTime(aux);
/* 166 */     c.set(5, 1);
/* 167 */     return c.getTime();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Date getLastDayOfMonth(Date data) {
/* 179 */     Date aux = new Date(data.getTime());
/* 180 */     Calendar c = Calendar.getInstance(local);
/* 181 */     c.setTime(aux);
/* 182 */     c.set(5, c.getActualMaximum(5));
/* 183 */     return c.getTime();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getDaysElapsed(Date data) throws ParseException {
/* 195 */     Date today = new Date();
/* 196 */     long dt = today.getTime() - data.getTime() + 3600000L;
/* 197 */     Long diasCorridosAnoLong = Long.valueOf(dt / 86400000L);
/* 198 */     Integer diasDecorridos = Integer.valueOf(diasCorridosAnoLong.toString());
/* 199 */     return diasDecorridos.intValue();
/*     */   }
/*     */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriem\\util\DateUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */