/*    */ package br.sisama.ambiental.lib.model;
/*    */ 
/*    */ 
/*    */

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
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
/*    */ @Entity
/*    */ @Table(name = "f_Orgao")
/*    */ @AttributeOverride(name = "id", column = @Column(name = "pkOrgao"))
/*    */ public class Orgao
/*    */   extends BaseEntity
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   @Column(length = 250)
/*    */   private String nome;
/*    */   
/*    */   public Integer getPkOrgao() {
/* 30 */     return this.id;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setPkOrgao(Integer pkOrgao) {
/* 37 */     this.id = pkOrgao;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getNome() {
/* 44 */     return this.nome;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setNome(String nome) {
/* 51 */     this.nome = nome;
/*    */   }
/*    */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\Orgao.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */