/*    */ package br.sisama.ambiental.lib.domain;
/*    */ 
/*    */ public enum StatusMovimento {
/*  4 */   DEBITO(Integer.valueOf(0), "Débito"),
/*  5 */   CREDITO(Integer.valueOf(1), "Crédito");
/*    */   
/*    */   StatusMovimento(Integer id, String valor) {
/*  8 */     this.id = id;
/*  9 */     this.valor = valor;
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
/* 26 */     return this.id;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getValor() {
/* 33 */     return this.valor;
/*    */   }
/*    */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\domain\StatusMovimento.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */