/*     */ package br.sisama.ambiental.lib.model;
/*     */ 
/*     */

import br.sisama.ambiental.lib.domain.SistemaCoordenada;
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
/*     */ @Table(name = "f_Projecao")
/*     */ @AttributeOverride(name = "id", column = @Column(name = "pkProjecao"))
/*     */ public class Projecao
/*     */   extends BaseEntity
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   private String nome;
/*     */   private String codigo;
/*     */   private String descricao;
/*     */   private String wkt;
/*     */   private Boolean depreciado;
/*     */   @Column(name = "sistemaCoordenada_id")
/*     */   @Enumerated(EnumType.ORDINAL)
/*     */   private SistemaCoordenada sistemaCoordenada;
/*     */   
/*     */   public Projecao() {}
/*     */   
/*     */   public Projecao(String codigo, String wkt) {
/*  58 */     this.codigo = codigo;
/*  59 */     this.wkt = wkt;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getPkProjecao() {
/*  66 */     return this.id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPkProjecao(Integer pkProjecao) {
/*  73 */     this.id = pkProjecao;
/*     */   }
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
/*     */   public void setNome(String nome) {
/*  87 */     this.nome = nome;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getCodigo() {
/*  94 */     return this.codigo;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCodigo(String codigo) {
/* 101 */     this.codigo = codigo;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getDescricao() {
/* 108 */     return this.descricao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDescricao(String descricao) {
/* 115 */     this.descricao = descricao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getWkt() {
/* 122 */     return this.wkt;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setWkt(String wkt) {
/* 129 */     this.wkt = wkt;
/*     */   }
/*     */   
/*     */   public SistemaCoordenada getSistemaCoordenada() {
/* 133 */     return this.sistemaCoordenada;
/*     */   }
/*     */   
/*     */   public void setSistemaCoordenada(SistemaCoordenada sistemaCoordenada) {
/* 137 */     this.sistemaCoordenada = sistemaCoordenada;
/*     */   }
/*     */   
/*     */   public Boolean getDepreciado() {
/* 141 */     return this.depreciado;
/*     */   }
/*     */   
/*     */   public void setDepreciado(Boolean depreciado) {
/* 145 */     this.depreciado = depreciado;
/*     */   }
/*     */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\Projecao.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */