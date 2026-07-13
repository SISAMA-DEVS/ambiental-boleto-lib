/*    */ package br.sisama.ambiental.lib.model;
/*    */ 
/*    */

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ @Entity
/*    */ @Table(name = "f_Bioma")
/*    */ public class Bioma
/*    */   extends BaseEntity
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   private String nome;
/*    */   
/*    */   public String getNome() {
/* 32 */     return this.nome;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setNome(String nome) {
/* 39 */     this.nome = nome;
/*    */   }
/*    */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\Bioma.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */