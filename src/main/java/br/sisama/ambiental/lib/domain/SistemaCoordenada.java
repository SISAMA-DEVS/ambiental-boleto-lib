/*    */ package br.sisama.ambiental.lib.domain;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum SistemaCoordenada
/*    */ {
/*  9 */   LATLONG(Integer.valueOf(0), "LatLong"),
/* 10 */   UTM(Integer.valueOf(1), "UTM"),
/* 11 */   POLYCONIC(Integer.valueOf(2), "Polyconic");
/*    */   
/*    */   SistemaCoordenada(Integer id, String valor) {
/* 14 */     this.id = id;
/* 15 */     this.valor = valor;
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
/* 32 */     return this.id;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getValor() {
/* 39 */     return this.valor;
/*    */   }
/*    */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\domain\SistemaCoordenada.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */