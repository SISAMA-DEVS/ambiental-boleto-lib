/*    */ package br.sisama.ambiental.lib.domain;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum DominioUnidadeConservacao
/*    */ {
/*  8 */   PUBLICO("Público"),
/*  9 */   PRIVADO("Privado");
/*    */   
/*    */   DominioUnidadeConservacao(String valor) {
/* 12 */     this.valor = valor;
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
/* 24 */     return this.valor;
/*    */   }
/*    */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\domain\DominioUnidadeConservacao.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */