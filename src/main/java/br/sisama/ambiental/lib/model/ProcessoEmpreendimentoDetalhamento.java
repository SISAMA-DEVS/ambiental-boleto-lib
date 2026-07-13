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
/*    */ @Entity
/*    */ @Table(name = "f_processoempreendimentodetalhamento")
/*    */ @AttributeOverride(name = "id", column = @Column(name = "pkProcessoEmpreendimentoDetalhamento"))
/*    */ public class ProcessoEmpreendimentoDetalhamento
/*    */   extends BaseEntity
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   @ManyToOne(targetEntity = TipoProcessoTipoEmpreendimento.class)
/*    */   @JoinColumn(name = "fkTipoProcessoTipoEmpreendimento")
/*    */   private TipoProcessoTipoEmpreendimento tipoProcessoTipoEmpreendimento;
/*    */   @ManyToOne(targetEntity = BlocoDetalhamento.class)
/*    */   @JoinColumn(name = "fkBlocoDetalhamento")
/*    */   private BlocoDetalhamento blocoDetalhamento;
/*    */   
/*    */   public ProcessoEmpreendimentoDetalhamento() {}
/*    */   
/*    */   public ProcessoEmpreendimentoDetalhamento(TipoProcessoTipoEmpreendimento tipoProcessoTipoEmpreendimento, BlocoDetalhamento blocoDetalhamento) {
/* 35 */     this.tipoProcessoTipoEmpreendimento = tipoProcessoTipoEmpreendimento;
/* 36 */     this.blocoDetalhamento = blocoDetalhamento;
/*    */   }
/*    */   
/*    */   public Integer getPkProcessoEmpreendimentoDetalhamento() {
/* 40 */     return this.id;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setPkProcessoEmpreendimentoDetalhamento(Integer pkProcessoEmpreendimentoDetalhamento) {
/* 45 */     this.id = pkProcessoEmpreendimentoDetalhamento;
/*    */   }
/*    */   
/*    */   public TipoProcessoTipoEmpreendimento getTipoProcessoTipoEmpreendimento() {
/* 49 */     return this.tipoProcessoTipoEmpreendimento;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setTipoProcessoTipoEmpreendimento(TipoProcessoTipoEmpreendimento tipoProcessoTipoEmpreendimento) {
/* 54 */     this.tipoProcessoTipoEmpreendimento = tipoProcessoTipoEmpreendimento;
/*    */   }
/*    */   
/*    */   public BlocoDetalhamento getBlocoDetalhamento() {
/* 58 */     return this.blocoDetalhamento;
/*    */   }
/*    */   
/*    */   public void setBlocoDetalhamento(BlocoDetalhamento blocoDetalhamento) {
/* 62 */     this.blocoDetalhamento = blocoDetalhamento;
/*    */   }
/*    */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\ProcessoEmpreendimentoDetalhamento.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */