/*    */ package br.sisama.ambiental.lib.domain;
/*    */ 
/*    */ public enum SituacaoMovimento
/*    */ {
/*  5 */   PAGO(Integer.valueOf(0), "Pago"),
/*  6 */   RESTITUIDO(Integer.valueOf(1), "Restituído"),
/*  7 */   CANCELADO(Integer.valueOf(2), "Cancelado"),
/*  8 */   BAIXADO(Integer.valueOf(3), "Baixado");
/*    */   
/*    */   SituacaoMovimento(Integer id, String valor) {
/* 11 */     this.id = id;
/* 12 */     this.valor = valor;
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
/* 29 */     return this.id;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getValor() {
/* 36 */     return this.valor;
/*    */   }
/*    */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\domain\SituacaoMovimento.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */