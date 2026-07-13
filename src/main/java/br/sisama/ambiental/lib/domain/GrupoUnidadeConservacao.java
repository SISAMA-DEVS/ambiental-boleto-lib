/*    */ package br.sisama.ambiental.lib.domain;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum GrupoUnidadeConservacao
/*    */ {
/*  8 */   PROTECAO_INTEGRAL(Integer.valueOf(0), "Proteção Integral"),
/*  9 */   USO_SUSTENTAVEL(Integer.valueOf(1), "Uso Sustentável");
/*    */   
/*    */   GrupoUnidadeConservacao(Integer id, String valor) {
/* 12 */     this.id = id;
/* 13 */     this.valor = valor;
/*    */   }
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
/* 29 */     return this.valor;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Integer getId() {
/* 36 */     return this.id;
/*    */   }
/*    */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\domain\GrupoUnidadeConservacao.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */