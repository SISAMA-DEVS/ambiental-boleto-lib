/*    */ package br.sisama.ambiental.lib.domain;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum TipoCartorio
/*    */ {
/*  8 */   CARTORIO_DE_TITULOS_NOTAS_E_DOCUMENTOS(Integer.valueOf(0), "Cartório de Títulos, Notas e Documentos"),
/*  9 */   CARTORIO_DE_REGISTRO_DE_IMOVEIS_E_HIPOTECAS(Integer.valueOf(1), "Cartório de Registro de Imóveis e Hipotecas");
/*    */   
/*    */   TipoCartorio(Integer id, String valor) {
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


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\domain\TipoCartorio.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */