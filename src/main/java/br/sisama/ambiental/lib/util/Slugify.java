/*    */ package br.sisama.ambiental.lib.util;
/*    */ 
/*    */

import java.text.Normalizer;
import java.util.Locale;
import java.util.regex.Pattern;
/*    */ 
/*    */ 
/*    */ public class Slugify
/*    */ {
/* 10 */   private static final Pattern NONLATIN = Pattern.compile("[^\\w-]");
/* 11 */   private static final Pattern WHITESPACE = Pattern.compile("[\\s]");
/*    */   
/*    */   public static String toSlug(String input, String whiteSpaceReplacement) {
/* 14 */     String nowhitespace = WHITESPACE.matcher(input).replaceAll(whiteSpaceReplacement);
/* 15 */     String normalized = Normalizer.normalize(nowhitespace, Normalizer.Form.NFD);
/* 16 */     String slug = NONLATIN.matcher(normalized).replaceAll("");
/* 17 */     return slug.toLowerCase(Locale.ENGLISH);
/*    */   }
/*    */   
/*    */   public static String toUpperSlug(String input, String whiteSpaceReplacement) {
/* 21 */     return toSlug(input, whiteSpaceReplacement).toUpperCase(Locale.ENGLISH);
/*    */   }
/*    */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriem\\util\Slugify.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */