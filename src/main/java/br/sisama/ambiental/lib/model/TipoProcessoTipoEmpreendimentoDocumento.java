/*     */ package br.sisama.ambiental.lib.model;
/*     */ 
/*     */

import jakarta.persistence.*;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "f_TipoProcessoTipoEmpreendimentoDocumento")
/*     */ @AttributeOverride(name = "id", column = @Column(name = "pkTipoProcessoTipoEmpreendimentoDocumento"))
/*     */ public class TipoProcessoTipoEmpreendimentoDocumento
/*     */   extends BaseEntity
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @ManyToOne(targetEntity = Documento.class)
/*     */   @JoinColumn(name = "fkDocumento")
/*     */   private Documento documento;
/*     */   @ManyToOne(targetEntity = TipoProcesso.class)
/*     */   @JoinColumn(name = "fkTipoProcesso")
/*     */   private TipoProcesso tipoProcesso;
/*     */   @ManyToOne(targetEntity = TipoEmpreendimento.class)
/*     */   @JoinColumn(name = "fkTipoEmpreendimento")
/*     */   private TipoEmpreendimento tipoEmpreendimento;
/*     */   private boolean docObrigatorio;
/*     */   @JoinColumn(name = "tipoProcessoTipoEmpreendimento_id")
/*     */   @ManyToOne(targetEntity = TipoProcessoTipoEmpreendimento.class)
/*     */   private TipoProcessoTipoEmpreendimento tipoProcessoTipoEmpreendimento;
/*     */   
/*     */   public Integer getPkTipoProcessoTipoEmpreendimentoDocumento() {
/*  54 */     return this.id;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPkTipoProcessoTipoEmpreendimentoDocumento(Integer pkTipoProcessoTipoEmpreendimentoDocumento) {
/*  60 */     this.id = pkTipoProcessoTipoEmpreendimentoDocumento;
/*     */   }
/*     */ 
/*     */   
/*     */   public Documento getDocumento() {
/*  65 */     return this.documento;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setDocumento(Documento documento) {
/*  70 */     this.documento = documento;
/*     */   }
/*     */ 
/*     */   
/*     */   public TipoProcesso getTipoProcesso() {
/*  75 */     return this.tipoProcesso;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTipoProcesso(TipoProcesso tipoProcesso) {
/*  80 */     this.tipoProcesso = tipoProcesso;
/*     */   }
/*     */ 
/*     */   
/*     */   public TipoEmpreendimento getTipoEmpreendimento() {
/*  85 */     return this.tipoEmpreendimento;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTipoEmpreendimento(TipoEmpreendimento tipoEmpreendimento) {
/*  90 */     this.tipoEmpreendimento = tipoEmpreendimento;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isDocObrigatorio() {
/*  95 */     return this.docObrigatorio;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setDocObrigatorio(boolean docObrigatorio) {
/* 100 */     this.docObrigatorio = docObrigatorio;
/*     */   }
/*     */ 
/*     */   
/*     */   public TipoProcessoTipoEmpreendimento getTipoProcessoTipoEmpreendimento() {
/* 105 */     return this.tipoProcessoTipoEmpreendimento;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTipoProcessoTipoEmpreendimento(TipoProcessoTipoEmpreendimento tipoProcessoTipoEmpreendimento) {
/* 111 */     this.tipoProcessoTipoEmpreendimento = tipoProcessoTipoEmpreendimento;
/*     */   }
/*     */   
/*     */   @PrePersist
/*     */   public void atualizaRelacoes() {
/* 116 */     this.tipoEmpreendimento = this.tipoProcessoTipoEmpreendimento.getTipoEmpreendimento();
/* 117 */     this.tipoProcesso = this.tipoProcessoTipoEmpreendimento.getTipoProcesso();
/*     */   }
/*     */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\TipoProcessoTipoEmpreendimentoDocumento.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */