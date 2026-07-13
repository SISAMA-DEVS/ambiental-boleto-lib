/*    */ package br.sisama.ambiental.lib.model;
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
/*    */ @Table(name = "f_Bacia")
/*    */ @AttributeOverride(name = "id", column = @Column(name = "pkBacia"))
/*    */ public class Bacia
/*    */   extends BaseEntity
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   private String nome;
/*    */   @JoinColumn(name = "fkBacia")
/*    */   @ManyToOne(targetEntity = Bacia.class)
/*    */   private Bacia bacia;
/*    */   
/*    */   public Bacia getBacia() {
/* 36 */     return this.bacia;
/*    */   }
/*    */   
/*    */   public void setBacia(Bacia bacia) {
/* 40 */     this.bacia = bacia;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getNome() {
/* 47 */     return this.nome;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setNome(String nome) {
/* 54 */     this.nome = nome;
/*    */   }
/*    */ 
/*    */   
/*    */   public Integer getPkBacia() {
/* 59 */     return this.id;
/*    */   }
/*    */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\Bacia.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */