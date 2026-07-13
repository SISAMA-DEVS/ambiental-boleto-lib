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
/*    */ 
/*    */ @Entity
/*    */ @Table(name = "f_condicionantegeral")
/*    */ @AttributeOverride(name = "id", column = @Column(name = "pkCondicionanteGeral"))
/*    */ public class CondicionanteGeral
/*    */   extends BaseEntity
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   private Integer numero;
/*    */   private String titulo;
/*    */   @Lob
/*    */   private String texto;
/*    */   
/*    */   public Integer getPkCondicionanteGeral() {
/* 36 */     return this.id;
/*    */   }
/*    */   
/*    */   public void setPkCondicionanteGeral(Integer pkCondicionanteGeral) {
/* 40 */     this.id = pkCondicionanteGeral;
/*    */   }
/*    */   
/*    */   public Integer getNumero() {
/* 44 */     return this.numero;
/*    */   }
/*    */   
/*    */   public void setNumero(Integer numero) {
/* 48 */     this.numero = numero;
/*    */   }
/*    */   
/*    */   public String getTitulo() {
/* 52 */     return this.titulo;
/*    */   }
/*    */   
/*    */   public void setTitulo(String titulo) {
/* 56 */     this.titulo = titulo;
/*    */   }
/*    */   
/*    */   public String getTexto() {
/* 60 */     return this.texto;
/*    */   }
/*    */   
/*    */   public void setTexto(String texto) {
/* 64 */     this.texto = texto;
/*    */   }
/*    */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\CondicionanteGeral.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */