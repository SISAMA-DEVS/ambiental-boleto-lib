/*    */ package br.sisama.ambiental.lib.domain;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum CategoriaTipoProcesso
/*    */ {
/*  8 */   LICENCIAMENTO_AMBIENTAL("Licenciamento Ambiental"),
/*  9 */   OUTORGA("Outorga");
/*    */   
/*    */   CategoriaTipoProcesso(String valor) {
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


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\domain\CategoriaTipoProcesso.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */