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
/*     */ @Entity
/*     */ @Table(name = "f_blocodetalhamento")
/*     */ @AttributeOverride(name = "id", column = @Column(name = "pkBlocoDetalhamento"))
/*     */ public class BlocoDetalhamento
/*     */   extends BaseEntity
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Column(length = 80)
/*     */   private String nome;
/*     */   @Lob
/*     */   @Basic(fetch = FetchType.EAGER)
/*     */   private String descricao;
/*     */   @Column(length = 80)
/*     */   private String model;
/*     */   @Column(length = 80)
/*     */   private String persistFacade;
/*     */   @Column(length = 80)
/*     */   private String loadFacade;
/*     */   @Column(length = 80)
/*     */   private String deleteFacade;
/*     */   @Column(length = 80)
/*     */   private String url;
/*     */   
/*     */   public Integer getPkBlocoDetalhamento() {
/*  55 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setPkBlocoDetalhamento(Integer pkBlocoDetalhamento) {
/*  59 */     this.id = pkBlocoDetalhamento;
/*     */   }
/*     */   
/*     */   public String getNome() {
/*  63 */     return this.nome;
/*     */   }
/*     */   
/*     */   public void setNome(String nome) {
/*  67 */     this.nome = nome;
/*     */   }
/*     */   
/*     */   public String getDescricao() {
/*  71 */     return this.descricao;
/*     */   }
/*     */   
/*     */   public void setDescricao(String descricao) {
/*  75 */     this.descricao = descricao;
/*     */   }
/*     */   
/*     */   public String getModel() {
/*  79 */     return this.model;
/*     */   }
/*     */   
/*     */   public void setModel(String model) {
/*  83 */     this.model = model;
/*     */   }
/*     */   
/*     */   public String getPersistFacade() {
/*  87 */     return this.persistFacade;
/*     */   }
/*     */   
/*     */   public void setPersistFacade(String persistFacade) {
/*  91 */     this.persistFacade = persistFacade;
/*     */   }
/*     */   
/*     */   public String getLoadFacade() {
/*  95 */     return this.loadFacade;
/*     */   }
/*     */   
/*     */   public void setLoadFacade(String loadFacade) {
/*  99 */     this.loadFacade = loadFacade;
/*     */   }
/*     */   
/*     */   public String getDeleteFacade() {
/* 103 */     return this.deleteFacade;
/*     */   }
/*     */   
/*     */   public void setDeleteFacade(String deleteFacade) {
/* 107 */     this.deleteFacade = deleteFacade;
/*     */   }
/*     */   
/*     */   public String getUrl() {
/* 111 */     return this.url;
/*     */   }
/*     */   
/*     */   public void setUrl(String url) {
/* 115 */     this.url = url;
/*     */   }
/*     */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\BlocoDetalhamento.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */