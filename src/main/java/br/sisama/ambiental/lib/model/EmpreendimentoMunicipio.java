/*    */ package br.sisama.ambiental.lib.model;
/*    */ 
/*    */ 
/*    */
/*    */

import jakarta.persistence.*;
/*    */ 
/*    */ @Entity
/*    */ @Table(name = "f_EmpreendimentoMunicipio")
/*    */ @AttributeOverride(name = "id", column = @Column(name = "pkEmpreendimentoMunicipio"))
/*    */ public class EmpreendimentoMunicipio
/*    */   extends BaseEntity {
/*    */   private static final long serialVersionUID = 1L;
/*    */   @JoinColumn(name = "fkEmpreendimento")
/*    */   @ManyToOne(targetEntity = Empreendimento.class)
/*    */   private Empreendimento empreendimento;
/*    */   
/*    */   public Integer getPkEmpreendimentoMunicipio() {
/* 23 */     return this.id;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @JoinColumn(name = "fkMunicipio")
/*    */   @ManyToOne(targetEntity = Municipio.class)
/* 36 */   private Municipio municipio = new Municipio();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Empreendimento getEmpreendimento() {
/* 44 */     return this.empreendimento;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setEmpreendimento(Empreendimento empreendimento) {
/* 51 */     this.empreendimento = empreendimento;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Municipio getMunicipio() {
/* 58 */     return this.municipio;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setMunicipio(Municipio municipio) {
/* 65 */     this.municipio = municipio;
/*    */   }
/*    */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\EmpreendimentoMunicipio.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */