/*     */ package br.sisama.ambiental.lib.model;
/*     */ 
/*     */

import jakarta.persistence.*;

import java.util.Collection;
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
/*     */ @Table(name = "f_ReferenciaLegal")
/*     */ @AttributeOverride(name = "id", column = @Column(name = "pkReferenciaLegal"))
/*     */ public class ReferenciaLegal
/*     */   extends BaseEntity
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   private String nome;
/*     */   @Lob
/*     */   @Basic(fetch = FetchType.EAGER)
/*     */   private String texto;
/*     */   @Transient
/*     */   private Collection<TipoProcessoReferenciaLegal> tipoProcessoReferenciaLegaeis;
/*     */   private Boolean situacao;
/*     */   private String codigo;
/*     */   
/*     */   public ReferenciaLegal() {}
/*     */   
/*     */   public ReferenciaLegal(Integer id, String nome, String codigo) {
/*  50 */     this.id = id;
/*  51 */     this.nome = nome;
/*  52 */     this.codigo = codigo;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getPkReferenciaLegal() {
/*  60 */     return this.id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPkReferenciaLegal(Integer pkTipoProcessoReferenciaLegal) {
/*  67 */     this.id = pkTipoProcessoReferenciaLegal;
/*     */   }
/*     */   
/*     */   public String getNome() {
/*  71 */     return this.nome;
/*     */   }
/*     */   
/*     */   public void setNome(String nome) {
/*  75 */     this.nome = nome;
/*     */   }
/*     */   
/*     */   public String getTexto() {
/*  79 */     return this.texto;
/*     */   }
/*     */   
/*     */   public void setTexto(String texto) {
/*  83 */     this.texto = texto;
/*     */   }
/*     */   
/*     */   public Collection<TipoProcessoReferenciaLegal> getTipoProcessoReferenciaLegaeis() {
/*  87 */     return this.tipoProcessoReferenciaLegaeis;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTipoProcessoReferenciaLegaeis(Collection<TipoProcessoReferenciaLegal> tipoProcessoReferenciaLegaeis) {
/*  92 */     this.tipoProcessoReferenciaLegaeis = tipoProcessoReferenciaLegaeis;
/*     */   }
/*     */   
/*     */   public Boolean getSituacao() {
/*  96 */     return this.situacao;
/*     */   }
/*     */   
/*     */   public void setSituacao(Boolean situacao) {
/* 100 */     this.situacao = situacao;
/*     */   }
/*     */   
/*     */   public String getCodigo() {
/* 104 */     return this.codigo;
/*     */   }
/*     */   
/*     */   public void setCodigo(String codigo) {
/* 108 */     this.codigo = codigo;
/*     */   }
/*     */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\ReferenciaLegal.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */