/*    */ package br.sisama.ambiental.lib.model;
/*    */ 
/*    */ 
/*    */

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
/*    */ 
/*    */ @Entity
/*    */ @Table(name = "f_EmpreendimentoImovel")
/*    */ @AttributeOverride(name = "id", column = @Column(name = "pkEmpreendimentoImovel"))
/*    */ public class EmpreendimentoImovel
/*    */   extends BaseEntity {
/*    */   private static final long serialVersionUID = 1L;
/*    */   @JoinColumn(name = "fkEmpreendimento")
/*    */   @ManyToOne(targetEntity = Empreendimento.class)
/*    */   @JsonBackReference("Empreendimento.empreendimentoImoveis")
/*    */   private Empreendimento empreendimento;
/*    */   
/*    */   public Integer getPkEmpreendimentoImovel() {
/* 24 */     return this.id;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @JoinColumn(name = "fkImovel")
/*    */   @ManyToOne(targetEntity = Imovel.class)
/*    */   private Imovel imovel;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @JoinColumn(name = "fkPapelEmpreendimentoImovel")
/*    */   @ManyToOne(targetEntity = PapelEmpreendimentoImovel.class)
/*    */   private PapelEmpreendimentoImovel papelEmpreendimentoImovel;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Empreendimento getEmpreendimento() {
/* 52 */     return this.empreendimento;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setEmpreendimento(Empreendimento empreendimento) {
/* 59 */     this.empreendimento = empreendimento;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Imovel getImovel() {
/* 66 */     return this.imovel;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setImovel(Imovel imovel) {
/* 73 */     this.imovel = imovel;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public PapelEmpreendimentoImovel getPapelEmpreendimentoImovel() {
/* 80 */     return this.papelEmpreendimentoImovel;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setPapelEmpreendimentoImovel(PapelEmpreendimentoImovel papelEmpreendimentoImovel) {
/* 87 */     this.papelEmpreendimentoImovel = papelEmpreendimentoImovel;
/*    */   }
/*    */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\EmpreendimentoImovel.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */