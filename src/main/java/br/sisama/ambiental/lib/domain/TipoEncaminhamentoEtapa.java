/*    */ package br.sisama.ambiental.lib.domain;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum TipoEncaminhamentoEtapa
/*    */ {
/*  8 */   ENCAMINHAMENTO_CENTRO_INFORMACAO("Encaminhamento Centro Informação"),
/*  9 */   ENCAMINHAMENTO_OBRIGATORIO("Encaminhamento Obrigatório"),
/* 10 */   ENCAMINHAMENTO_OPCIONAL("Encaminhamento Opcional");
/*    */   
/*    */   TipoEncaminhamentoEtapa(String valor) {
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


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\domain\TipoEncaminhamentoEtapa.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */