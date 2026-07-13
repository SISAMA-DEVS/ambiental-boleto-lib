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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "f_TipoEmpreendimento")
/*     */ @AttributeOverride(name = "id", column = @Column(name = "pkTipoEmpreendimento"))
/*     */ public class TipoEmpreendimento
/*     */   extends BaseEntity
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   private String item;
/*     */   private String nome;
/*     */   @Lob
/*     */   @Basic(fetch = FetchType.EAGER)
/*     */   private String descricao;
/*     */   @ManyToOne(targetEntity = Topologia.class)
/*     */   @JoinColumn(name = "fkTopologia")
/*     */   private Topologia topologia;
/*     */   private boolean shapefile;
/*     */   private String sigla;
/*     */   private boolean ativo;
/*     */   
/*     */   public Integer getPkTipoEmpreendimento() {
/*  61 */     return this.id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPkTipoEmpreendimento(Integer pkTipoEmpreendimento) {
/*  71 */     this.id = pkTipoEmpreendimento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getNome() {
/*  80 */     return this.nome;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNome(String nome) {
/*  90 */     this.nome = nome;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setItem(String item) {
/*  98 */     this.item = item;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getItem() {
/* 105 */     return this.item;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getDescricao() {
/* 114 */     return this.descricao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDescricao(String descricao) {
/* 124 */     this.descricao = descricao;
/*     */   }
/*     */   
/*     */   public Topologia getTopologia() {
/* 128 */     return this.topologia;
/*     */   }
/*     */   
/*     */   public void setTopologia(Topologia topologia) {
/* 132 */     this.topologia = topologia;
/*     */   }
/*     */   
/*     */   public String getNomeTopologia() {
/* 136 */     return this.topologia.getNome();
/*     */   }
/*     */   
/*     */   public boolean getShapefile() {
/* 140 */     return this.shapefile;
/*     */   }
/*     */   
/*     */   public void setShapefile(boolean shapefile) {
/* 144 */     this.shapefile = shapefile;
/*     */   }
/*     */   
/*     */   public String getSigla() {
/* 148 */     return this.sigla;
/*     */   }
/*     */   
/*     */   public void setSigla(String sigla) {
/* 152 */     this.sigla = sigla;
/*     */   }
/*     */   public boolean isAtivo() {
/* 155 */     return this.ativo;
/*     */   } public void setAtivo(boolean ativo) {
/* 157 */     this.ativo = ativo;
/*     */   }
/*     */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\TipoEmpreendimento.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */