/*    */ package br.sisama.ambiental.lib.domain;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum TipoImposto
/*    */ {
/*  9 */   ITR(Integer.valueOf(0), "ITR"),
/* 10 */   IPTU(Integer.valueOf(1), "IPTU");
/*    */   
/*    */   TipoImposto(Integer id, String valor) {
/* 13 */     this.id = id;
/* 14 */     this.valor = valor;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private final Integer id;
/*    */ 
/*    */   
/*    */   private final String valor;
/*    */ 
/*    */ 
/*    */   
/*    */   public String getValor() {
/* 28 */     return this.valor;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Integer getId() {
/* 35 */     return this.id;
/*    */   }
/*    */   
/*    */   public String getTipoImovel() {
/* 39 */     if (this.id.intValue() == 0) {
/* 40 */       return "Rural";
/*    */     }
/* 42 */     return "Urbano";
/*    */   }
/*    */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\domain\TipoImposto.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */