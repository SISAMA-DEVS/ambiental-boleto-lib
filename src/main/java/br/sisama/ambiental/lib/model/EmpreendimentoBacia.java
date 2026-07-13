/*    */ package br.sisama.ambiental.lib.model;
/*    */ 
/*    */ 
/*    */

import jakarta.persistence.*;
/*    */ 
/*    */ 
/*    */ 
/*    */ @Entity
/*    */ @Table(name = "f_EmpreendimentoBacia")
/*    */ @AttributeOverride(name = "id", column = @Column(name = "pkEmpreendimentoBacia"))
/*    */ public class EmpreendimentoBacia
/*    */   extends BaseEntity
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   
/*    */   public Integer getPkEmpreendimentoBacia() {
/* 22 */     return this.id;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @JoinColumn(name = "fkBacia")
/*    */   @ManyToOne(targetEntity = Bacia.class)
/*    */   private Bacia bacia;
/*    */ 
/*    */ 
/*    */   
/*    */   @JoinColumn(name = "fkEmpreendimento")
/*    */   @ManyToOne(targetEntity = Empreendimento.class)
/*    */   private Empreendimento empreendimento;
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Bacia getBacia() {
/* 42 */     return this.bacia;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setBacia(Bacia bacia) {
/* 49 */     this.bacia = bacia;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Empreendimento getEmpreendimento() {
/* 56 */     return this.empreendimento;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setEmpreendimento(Empreendimento empreendimento) {
/* 63 */     this.empreendimento = empreendimento;
/*    */   }
/*    */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\EmpreendimentoBacia.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */