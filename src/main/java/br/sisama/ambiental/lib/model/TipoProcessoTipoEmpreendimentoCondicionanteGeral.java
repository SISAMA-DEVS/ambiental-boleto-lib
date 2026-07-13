/*     */ package br.sisama.ambiental.lib.model;
/*     */ 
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
/*     */ @Entity
/*     */ @Table(name = "f_tipoprocessotipoempreendimentocondicionantegeral")
/*     */ @AttributeOverride(name = "id", column = @Column(name = "pkTipoProcessoTipoEmpreendimentoCondicionanteGeral"))
/*     */ public class TipoProcessoTipoEmpreendimentoCondicionanteGeral
/*     */   extends BaseEntity
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @ManyToOne(targetEntity = CondicionanteGeral.class)
/*     */   @JoinColumn(name = "fkcondicionanteGeral")
/*     */   private CondicionanteGeral condicionanteGeral;
/*     */   @ManyToOne(targetEntity = TipoProcesso.class)
/*     */   @JoinColumn(name = "fktipoProcesso")
/*     */   private TipoProcesso tipoProcesso;
/*     */   @ManyToOne(targetEntity = TipoEmpreendimento.class)
/*     */   @JoinColumn(name = "fktipoEmpreendimento")
/*     */   private TipoEmpreendimento tipoEmpreendimento;
/*     */   @JoinColumn(name = "tipoProcessoTipoEmpreendimento_id")
/*     */   @ManyToOne(targetEntity = TipoProcessoTipoEmpreendimento.class)
/*     */   private TipoProcessoTipoEmpreendimento tipoProcessoTipoEmpreendimento;
/*     */   
/*     */   public Integer getPkTipoProcessoTipoEmpreendimentoCondicionanteGeral() {
/*  45 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPkTipoProcessoTipoEmpreendimentoCondicionanteGeral(Integer pkTipoProcessoTipoEmpreendimentoCondicionanteGeral) {
/*  50 */     this.id = pkTipoProcessoTipoEmpreendimentoCondicionanteGeral;
/*     */   }
/*     */   
/*     */   public CondicionanteGeral getCondicionanteGeral() {
/*  54 */     return this.condicionanteGeral;
/*     */   }
/*     */   
/*     */   public void setCondicionanteGeral(CondicionanteGeral condicionanteGeral) {
/*  58 */     this.condicionanteGeral = condicionanteGeral;
/*     */   }
/*     */   
/*     */   public TipoProcesso getTipoProcesso() {
/*  62 */     return this.tipoProcesso;
/*     */   }
/*     */   
/*     */   public void setTipoProcesso(TipoProcesso tipoProcesso) {
/*  66 */     this.tipoProcesso = tipoProcesso;
/*     */   }
/*     */   
/*     */   public TipoEmpreendimento getTipoEmpreendimento() {
/*  70 */     return this.tipoEmpreendimento;
/*     */   }
/*     */   
/*     */   public void setTipoEmpreendimento(TipoEmpreendimento tipoEmpreendimento) {
/*  74 */     this.tipoEmpreendimento = tipoEmpreendimento;
/*     */   }
/*     */   
/*     */   public TipoProcessoTipoEmpreendimento getTipoProcessoTipoEmpreendimento() {
/*  78 */     return this.tipoProcessoTipoEmpreendimento;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTipoProcessoTipoEmpreendimento(TipoProcessoTipoEmpreendimento tipoProcessoTipoEmpreendimento) {
/*  83 */     this.tipoProcessoTipoEmpreendimento = tipoProcessoTipoEmpreendimento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equalsIgnoreId(IBaseEntity obj) {
/*  91 */     TipoProcessoTipoEmpreendimentoCondicionanteGeral that = (TipoProcessoTipoEmpreendimentoCondicionanteGeral)obj;
/*  92 */     if (getCondicionanteGeral().equals(that.getCondicionanteGeral()) && 
/*  93 */       getTipoProcessoTipoEmpreendimento().equals(that.getTipoProcessoTipoEmpreendimento()) && 
/*  94 */       getTipoProcesso().equals(that.getTipoProcesso())) {
/*  95 */       return true;
/*     */     }
/*  97 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   @PrePersist
/*     */   public void atualizaRelacoes() {
/* 103 */     this.tipoEmpreendimento = this.tipoProcessoTipoEmpreendimento.getTipoEmpreendimento();
/* 104 */     this.tipoProcesso = this.tipoProcessoTipoEmpreendimento.getTipoProcesso();
/*     */   }
/*     */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\TipoProcessoTipoEmpreendimentoCondicionanteGeral.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */