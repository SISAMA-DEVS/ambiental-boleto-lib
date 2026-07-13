/*    */ package br.sisama.ambiental.lib.model;
/*    */ 
/*    */ 
/*    */

import jakarta.persistence.*;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @Entity
/*    */ @Table(name = "f_Parametro")
/*    */ @AttributeOverride(name = "id", column = @Column(name = "pkParametro"))
/*    */ public class Parametro
/*    */   extends BaseEntity
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   private String nome;
/*    */   @JoinColumn(name = "valorParametro_id")
/*    */   @OneToOne(targetEntity = ValorParametro.class)
/*    */   private ValorParametro valorParametro;
/*    */   
/*    */   public String getNome() {
/* 36 */     return this.nome;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setNome(String nome) {
/* 43 */     this.nome = nome;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ValorParametro getValorParametro() {
/* 50 */     return this.valorParametro;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setValorParametro(ValorParametro valorParametro) {
/* 57 */     this.valorParametro = valorParametro;
/*    */   }
/*    */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\Parametro.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */