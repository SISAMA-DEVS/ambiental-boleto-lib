/*     */ package br.sisama.ambiental.lib.model;
/*     */ 
/*     */
/*     */

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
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
/*     */ @Table(name = "f_tipoprocessotipoempreendimento")
/*     */ @AttributeOverride(name = "id", column = @Column(name = "pkTipoProcessoTipoEmpreendimento"))
/*     */ public class TipoProcessoTipoEmpreendimento
/*     */   extends BaseEntity
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @ManyToOne(targetEntity = TipoProcesso.class)
/*     */   @JoinColumn(name = "fkTipoProcesso")
/*     */   private TipoProcesso tipoProcesso;
/*     */   @ManyToOne(targetEntity = TipoEmpreendimento.class)
/*     */   @JoinColumn(name = "fkTipoEmpreendimento")
/*     */   private TipoEmpreendimento tipoEmpreendimento;
/*     */   @ManyToOne(targetEntity = Relatorio.class)
/*     */   @JoinColumn(name = "fkReport")
/*     */   private Relatorio report;
/*     */   private int prazoValidadeLicenca;
/*     */   
/*     */   public Integer getPkTipoProcessoTipoEmpreendimento() {
/*  48 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPkTipoProcessoTipoEmpreendimento(Integer pkTipoProcessoTipoEmpreendimento) {
/*  53 */     this.id = pkTipoProcessoTipoEmpreendimento;
/*     */   }
/*     */   
/*     */   public TipoProcesso getTipoProcesso() {
/*  57 */     return this.tipoProcesso;
/*     */   }
/*     */   
/*     */   public void setTipoProcesso(TipoProcesso tipoProcesso) {
/*  61 */     this.tipoProcesso = tipoProcesso;
/*     */   }
/*     */   
/*     */   public TipoEmpreendimento getTipoEmpreendimento() {
/*  65 */     return this.tipoEmpreendimento;
/*     */   }
/*     */   
/*     */   public void setTipoEmpreendimento(TipoEmpreendimento tipoEmpreendimento) {
/*  69 */     this.tipoEmpreendimento = tipoEmpreendimento;
/*     */   }
/*     */   
/*     */   public Relatorio getReport() {
/*  73 */     return this.report;
/*     */   }
/*     */   
/*     */   public void setReport(Relatorio report) {
/*  77 */     this.report = report;
/*     */   }
/*     */   
/*     */   public int getPrazoValidadeLicenca() {
/*  81 */     return this.prazoValidadeLicenca;
/*     */   }
/*     */   
/*     */   public void setPrazoValidadeLicenca(int prazoValidadeLicenca) {
/*  85 */     this.prazoValidadeLicenca = prazoValidadeLicenca;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @OneToMany(mappedBy = "tipoProcessoTipoEmpreendimento", cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
/*  91 */   private List<TipoProcessoTipoEmpreendimentoCondicionanteGeral> tipoProcessoTipoEmpreendimentoCondicionanteGerais = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<TipoProcessoTipoEmpreendimentoCondicionanteGeral> getTipoProcessoTipoEmpreendimentoCondicionanteGerais() {
/*  98 */     return this.tipoProcessoTipoEmpreendimentoCondicionanteGerais;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @OneToMany(mappedBy = "tipoProcessoTipoEmpreendimento", cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
/* 104 */   private List<TipoProcessoTipoEmpreendimentoDocumento> tipoProcessoTipoEmpreendimentoDocumentos = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<TipoProcessoTipoEmpreendimentoDocumento> getTipoProcessoTipoEmpreendimentoDocumentos() {
/* 111 */     return this.tipoProcessoTipoEmpreendimentoDocumentos;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @OneToMany(mappedBy = "tipoProcessoTipoEmpreendimento", cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
/* 117 */   private List<ProcessoEmpreendimentoDetalhamento> processoEmpreendimentoDetalhamentos = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<ProcessoEmpreendimentoDetalhamento> getProcessoEmpreendimentoDetalhamentos() {
/* 124 */     return this.processoEmpreendimentoDetalhamentos;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equalsIgnoreId(IBaseEntity obj) {
/* 132 */     TipoProcessoTipoEmpreendimento that = (TipoProcessoTipoEmpreendimento)obj;
/* 133 */     return (getTipoEmpreendimento().equals(that.getTipoEmpreendimento()) && 
/* 134 */       getTipoProcesso().equals(that.getTipoProcesso()));
/*     */   }
/*     */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\TipoProcessoTipoEmpreendimento.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */