/*     */ package br.sisama.ambiental.lib.model;
/*     */ 
/*     */

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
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
/*     */ @Table(name = "f_Fluxo")
/*     */ @AttributeOverride(name = "id", column = @Column(name = "pkFluxo"))
/*     */ @JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id", scope = Fluxo.class)
/*     */ @JsonIgnoreProperties(ignoreUnknown = true)
/*     */ public class Fluxo
/*     */   extends BaseEntity
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   private String nome;
/*     */   private Integer valido;
/*     */   private String icone;
/*     */   private Integer ativo;
/*     */   @Lob
/*     */   @Basic(fetch = FetchType.EAGER)
/*     */   private String descricao;
/*     */   public static final int SIM = 1;
/*     */   public static final int NAO = 0;
/*     */   @ManyToOne(targetEntity = TipoProcesso.class)
/*     */   @JoinColumn(name = "fkTipoProcesso")
/*     */   private TipoProcesso tipoProcesso;
/*     */   
/*     */   public Integer getPkFluxo() {
/*  75 */     return this.id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPkFluxo(Integer pkFluxo) {
/*  82 */     this.id = pkFluxo;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getNome() {
/*  89 */     return this.nome;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNome(String nome) {
/*  96 */     this.nome = nome;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getValido() {
/* 103 */     return this.valido;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setValido(Integer valido) {
/* 110 */     this.valido = valido;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getIcone() {
/* 117 */     return this.icone;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setIcone(String icone) {
/* 124 */     this.icone = icone;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getAtivo() {
/* 131 */     return this.ativo;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAtivo(Integer ativo) {
/* 138 */     this.ativo = ativo;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getDescricao() {
/* 145 */     return this.descricao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDescricao(String descricao) {
/* 152 */     this.descricao = descricao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TipoProcesso getTipoProcesso() {
/* 159 */     return this.tipoProcesso;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTipoProcesso(TipoProcesso tipoProcesso) {
/* 166 */     this.tipoProcesso = tipoProcesso;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @OneToMany(mappedBy = "fluxo", cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
/* 172 */   private List<Etapa> etapas = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Etapa> getEtapas() {
/* 179 */     return this.etapas;
/*     */   }
/*     */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\Fluxo.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */