/*     */ package br.sisama.ambiental.lib.model;
/*     */ 
/*     */

import br.sisama.ambiental.lib.domain.DominioUnidadeConservacao;
import br.sisama.ambiental.lib.domain.GrupoUnidadeConservacao;
import jakarta.persistence.*;
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "f_UnidadeConservacao")
/*     */ @AttributeOverride(name = "id", column = @Column(name = "pkUnidadeConservacao"))
/*     */ public class UnidadeConservacao extends BaseEntity {
/*     */   private static final long serialVersionUID = 1L;
/*     */   private String nome;
/*     */   private String descricao;
/*     */   @Column(name = "dominioUnidadeConservacao_id")
/*     */   @Enumerated(EnumType.ORDINAL)
/*     */   private DominioUnidadeConservacao dominioUnidadeConservacao;
/*     */   @Column(name = "grupo")
/*     */   @Enumerated(EnumType.ORDINAL)
/*     */   private GrupoUnidadeConservacao grupoUnidadeConservacao;
/*     */   
/*     */   public UnidadeConservacao() {}
/*     */   
/*     */   public UnidadeConservacao(String nome, String descricao, DominioUnidadeConservacao dominioUnidadeConservacao, GrupoUnidadeConservacao grupoUnidadeConservacao) {
/*  30 */     this.nome = nome;
/*  31 */     this.descricao = descricao;
/*  32 */     this.dominioUnidadeConservacao = dominioUnidadeConservacao;
/*  33 */     this.grupoUnidadeConservacao = grupoUnidadeConservacao;
/*     */   }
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getNome() {
/*  64 */     return this.nome;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNome(String nome) {
/*  71 */     this.nome = nome;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getDescricao() {
/*  78 */     return this.descricao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDescricao(String descricao) {
/*  85 */     this.descricao = descricao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DominioUnidadeConservacao getDominioUnidadeConservacao() {
/*  92 */     return this.dominioUnidadeConservacao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDominioUnidadeConservacao(DominioUnidadeConservacao dominioUnidadeConservacao) {
/*  99 */     this.dominioUnidadeConservacao = dominioUnidadeConservacao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GrupoUnidadeConservacao getGrupoUnidadeConservacao() {
/* 106 */     return this.grupoUnidadeConservacao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setGrupoUnidadeConservacao(GrupoUnidadeConservacao grupoUnidadeConservacao) {
/* 114 */     this.grupoUnidadeConservacao = grupoUnidadeConservacao;
/*     */   }
/*     */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\UnidadeConservacao.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */