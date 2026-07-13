/*    */ package br.sisama.ambiental.lib.domain;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum TipoRelacaoPosse
/*    */ {
/*  8 */   PROPRIEDADE("Propriedade"),
/*  9 */   POSSE("Posse"),
/* 10 */   CONCESSAO("Concessão");
/*    */   
/*    */   TipoRelacaoPosse(String valor) {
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


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\domain\TipoRelacaoPosse.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */