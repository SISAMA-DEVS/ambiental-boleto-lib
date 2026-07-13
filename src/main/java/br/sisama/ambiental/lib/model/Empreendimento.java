/*     */ package br.sisama.ambiental.lib.model;
/*     */ 
/*     */

import com.fasterxml.jackson.annotation.JsonManagedReference;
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
/*     */ @Entity
/*     */ @Table(name = "f_Empreendimento")
/*     */ @AttributeOverride(name = "id", column = @Column(name = "pkEmpreendimento"))
/*     */ public class Empreendimento
/*     */   extends BaseEntity
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   private String nome;
/*     */   private Double investimento;
/*     */   private String shapeFileSHP;
/*     */   private String shapeFileDBF;
/*     */   private String shapeFileSHX;
/*     */   @ManyToOne(targetEntity = TipoEmpreendimento.class)
/*     */   @JoinColumn(name = "fkTipoEmpreendimento")
/*  55 */   private TipoEmpreendimento tipoEmpreendimento = new TipoEmpreendimento();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @ManyToOne(targetEntity = SituacaoEmpreendimento.class)
/*     */   @JoinColumn(name = "fkSituacaoEmpreendimento")
/*     */   private SituacaoEmpreendimento situacaoEmpreendimento;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @ManyToOne(targetEntity = Projecao.class)
/*     */   @JoinColumn(name = "fkProjecao")
/*     */   private Projecao projecao;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Boolean active;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Double areaInformada;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Double areaCalculada;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getPkEmpreendimento() {
/*  96 */     return this.id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPkEmpreendimento(Integer pkEmpreendimento) {
/* 106 */     this.id = pkEmpreendimento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getNome() {
/* 115 */     return this.nome;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNome(String nome) {
/* 125 */     this.nome = nome;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getInvestimento() {
/* 134 */     return this.investimento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setInvestimento(Double investimento) {
/* 144 */     this.investimento = investimento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getShapeFileDBF() {
/* 153 */     return this.shapeFileDBF;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setShapeFileDBF(String shapeFileDBF) {
/* 162 */     this.shapeFileDBF = shapeFileDBF;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getShapeFileSHP() {
/* 171 */     return this.shapeFileSHP;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setShapeFileSHP(String shapeFileSHP) {
/* 180 */     this.shapeFileSHP = shapeFileSHP;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean getActive() {
/* 189 */     return this.active;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setActive(Boolean active) {
/* 198 */     this.active = active;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTipoEmpreendimento(TipoEmpreendimento tipoEmpreendimento) {
/* 208 */     this.tipoEmpreendimento = tipoEmpreendimento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TipoEmpreendimento getTipoEmpreendimento() {
/* 217 */     return this.tipoEmpreendimento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSituacaoEmpreendimento(SituacaoEmpreendimento situacaoEmpreendimento) {
/* 228 */     this.situacaoEmpreendimento = situacaoEmpreendimento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SituacaoEmpreendimento getSituacaoEmpreendimento() {
/* 237 */     return this.situacaoEmpreendimento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getAreaCalculada() {
/* 246 */     return this.areaCalculada;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAreaCalculada(Double areaCalculada) {
/* 255 */     this.areaCalculada = areaCalculada;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getAreaInformada() {
/* 264 */     return this.areaInformada;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAreaInformada(Double areaInformada) {
/* 273 */     this.areaInformada = areaInformada;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getNomeTipoEmpreendimento() {
/* 282 */     String nome = "";
/* 283 */     if (this.tipoEmpreendimento != null) {
/* 284 */       nome = this.tipoEmpreendimento.getNome();
/*     */     }
/* 286 */     return nome;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getNomeSituacaoEmpreendimento() {
/* 295 */     String nome = "";
/* 296 */     if (this.situacaoEmpreendimento != null) {
/* 297 */       nome = this.situacaoEmpreendimento.getNome();
/*     */     }
/* 299 */     return nome;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Projecao getProjecao() {
/* 308 */     return this.projecao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setProjecao(Projecao projecao) {
/* 317 */     this.projecao = projecao;
/*     */   }
/*     */   
/*     */   public String getShapeFileSHX() {
/* 321 */     return this.shapeFileSHX;
/*     */   }
/*     */   
/*     */   public void setShapeFileSHX(String shapeFileSHX) {
/* 325 */     this.shapeFileSHX = shapeFileSHX;
/*     */   }
/*     */ 
/*     */   
/*     */   @OneToMany(mappedBy = "empreendimento", cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
/*     */   @JsonManagedReference("Empreendimento.empreendimentoImoveis")
/* 331 */   private List<EmpreendimentoImovel> empreendimentoImoveis = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<EmpreendimentoImovel> getEmpreendimentoImoveis() {
/* 339 */     return this.empreendimentoImoveis;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @OneToMany(mappedBy = "empreendimento", cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
/* 345 */   private List<EmpreendimentoBacia> empreendimentoBacias = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<EmpreendimentoBacia> getEmpreendimentoBacias() {
/* 352 */     return this.empreendimentoBacias;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @OneToMany(mappedBy = "empreendimento", cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
/* 358 */   private List<EmpreendimentoMunicipio> empreendimentoMunicipios = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<EmpreendimentoMunicipio> getEmpreendimentoMunicipios() {
/* 365 */     return this.empreendimentoMunicipios;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @OneToMany(mappedBy = "empreendimento", cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
/* 371 */   private List<PessoaEmpreendimento> pessoaEmpreendimentos = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PessoaEmpreendimento> getPessoaEmpreendimentos() {
/* 378 */     return this.pessoaEmpreendimentos;
/*     */   }
/*     */   
/*     */   public String getEmpreendimentoMunicipiosFormatados() {
/* 382 */     String formatado = "";
/* 383 */     for (EmpreendimentoMunicipio em : this.empreendimentoMunicipios) {
/* 384 */       formatado = formatado + em.getMunicipio().getNome() + ", ";
/*     */     }
/* 386 */     formatado = formatado.substring(0, formatado.length() - 2);
/* 387 */     return formatado;
/*     */   }
/*     */   
/*     */   public boolean possuiShapefile() {
/* 391 */     return (this.shapeFileSHP != null && this.shapeFileSHX != null && this.shapeFileDBF != null);
/*     */   }
/*     */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\Empreendimento.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */