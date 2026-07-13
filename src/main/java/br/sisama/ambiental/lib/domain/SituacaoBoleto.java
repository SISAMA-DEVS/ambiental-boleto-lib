/*    */ package br.sisama.ambiental.lib.domain;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum SituacaoBoleto
/*    */ {
/*  8 */   EMITIDO(Integer.valueOf(0), "Emitido"),
/*  9 */   PAGO(Integer.valueOf(1), "Pago"),
/* 10 */   VENCIDO(Integer.valueOf(2), "Vencido"),
/* 11 */   CANCELADO(Integer.valueOf(3), "Cancelado"),
/* 12 */   RESTITUIDO(Integer.valueOf(4), "Restituído"),
/* 13 */   DUPLICADO(Integer.valueOf(5), "Duplicado"),
/* 14 */   IMPRESSO(Integer.valueOf(6), "Impresso");
/*    */   
/*    */   SituacaoBoleto(Integer id, String valor) {
/* 17 */     this.id = id;
/* 18 */     this.valor = valor;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private final Integer id;
/*    */ 
/*    */ 
/*    */   
/*    */   private final String valor;
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Integer getId() {
/* 35 */     return this.id;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getValor() {
/* 42 */     return this.valor;
/*    */   }
/*    */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\domain\SituacaoBoleto.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */