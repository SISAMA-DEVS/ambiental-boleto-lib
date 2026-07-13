/*    */ package br.sisama.ambiental.lib.domain;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum Cobranca
/*    */ {
/*  9 */   EMISSAO_DE_BOLETO("Emissão de Boleto"),
/* 10 */   ISENTO("Isento");
/*    */   
/*    */   Cobranca(String valor) {
/* 13 */     this.valor = valor;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private final String valor;
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getValor() {
/* 25 */     return this.valor;
/*    */   }
/*    */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\domain\Cobranca.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */