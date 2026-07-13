/*    */ package br.sisama.ambiental.lib.domain;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum TipoImovel
/*    */ {
/*  8 */   RURAL(Integer.valueOf(0), "Rural"),
/*  9 */   URBANO(Integer.valueOf(1), "Urbana");
/*    */   
/*    */   TipoImovel(Integer id, String valor) {
/* 12 */     this.id = id;
/* 13 */     this.valor = valor;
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
/*    */   public String getValor() {
/* 30 */     return this.valor;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Integer getId() {
/* 37 */     return this.id;
/*    */   }
/*    */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\domain\TipoImovel.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */