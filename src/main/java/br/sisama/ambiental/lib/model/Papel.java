/*     */ package br.sisama.ambiental.lib.model;
/*     */ 
/*     */

import br.sisama.ambiental.lib.util.Slugify;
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
/*     */ @Table(name = "f_Papel")
/*     */ @AttributeOverride(name = "id", column = @Column(name = "pkPapel"))
/*     */ public class Papel
/*     */   extends BaseEntity
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   private String nome;
/*     */   private String descricao;
/*     */   private Boolean dependencia;
/*     */   private String codigo;
/*     */   @Transient
/*     */   private int ordem;
/*     */   public static final String REQUERENTE = "REQUERENTE";
/*     */   public static final String RESPONSAVEL_TECNICO = "RESPONSÁVEL TÉCNICO";
/*     */   public static final String PROCURADOR = "PROCURADOR";
/*     */   public static final String REQUERENTERESPONSAVEL_TECNICO = "REQUERENTE/RESPONSÁVEL TÉCNICO";
/*     */   public static final String PROCURADORRESPONSAVEL_TECNICO = "PROCURADOR/RESPONSÁVEL TÉCNICO";
/*     */   
/*     */   public Papel(String nome) {
/*  73 */     this.nome = nome;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Papel() {}
/*     */ 
/*     */ 
/*     */   
/*     */   public String getNome() {
/*  83 */     return this.nome;
/*     */   }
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
/*     */   public String getDescricao() {
/*  97 */     return this.descricao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDescricao(String descricao) {
/* 104 */     this.descricao = descricao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean getDependencia() {
/* 111 */     return this.dependencia;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDependencia(Boolean dependencia) {
/* 118 */     this.dependencia = dependencia;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getCodigo() {
/* 125 */     return this.codigo;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @PrePersist
/*     */   private void setCodigo() {
/* 133 */     this.codigo = Slugify.toSlug(this.nome, "_");
/*     */   }
/*     */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\Papel.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */