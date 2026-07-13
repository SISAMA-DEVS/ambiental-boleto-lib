/*    */ package br.sisama.ambiental.lib.domain;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum DocumentoReferente
/*    */ {
/*  8 */   PESSOA("Pessoa"),
/*  9 */   IMOVEL("Imóvel"),
/* 10 */   EMPREENDIMENTO("Empreendimento"),
/* 11 */   PROCESSO("Processo"),
/* 12 */   MUDANCA_DE_NOME_RAZAO_SOCIAL("Mudança de Nome/Razão Social");
/*    */   
/*    */   DocumentoReferente(String valor) {
/* 15 */     this.valor = valor;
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
/* 27 */     return this.valor;
/*    */   }
/*    */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\domain\DocumentoReferente.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */