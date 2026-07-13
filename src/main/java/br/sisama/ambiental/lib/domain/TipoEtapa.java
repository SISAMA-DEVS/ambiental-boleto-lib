/*    */ package br.sisama.ambiental.lib.domain;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum TipoEtapa
/*    */ {
/*  8 */   PRE_PROCESSO("Pré-Processo"),
/*  9 */   UNIDADE_CONSERVACAO("Unidade Conservação"),
/* 10 */   VISTORIA("Vistoria"),
/* 11 */   ARQUIVO_DEFERIDO("Arquivo Deferido"),
/* 12 */   TRANSICAO("Transição"),
/* 13 */   ARQUIVO_INDEFERIDO("Arquivo Indeferido"),
/* 14 */   CONCLUIDO("Concluído"),
/* 15 */   UNICA("Única"),
/* 16 */   FINAL("Final");
/*    */   
/*    */   TipoEtapa(String valor) {
/* 19 */     this.valor = valor;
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
/* 31 */     return this.valor;
/*    */   }
/*    */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\domain\TipoEtapa.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */