/*     */ package br.sisama.ambiental.lib.model;
/*     */ 
/*     */

import br.sisama.ambiental.lib.domain.TipoCartorio;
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
/*     */ @Table(name = "f_CartorioImovel")
/*     */ @AttributeOverride(name = "id", column = @Column(name = "pkCartorioImovel"))
/*     */ public class CartorioImovel
/*     */   extends BaseEntity
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   private String cartorio;
/*     */   private String numero;
/*     */   private String livro;
/*     */   private String folha;
/*     */   private Double areaTotalDocumentada;
/*     */   private String ccir;
/*     */   @JoinColumn(name = "fkImovel")
/*     */   @ManyToOne(targetEntity = Imovel.class)
/*     */   private Imovel imovel;
/*     */   @JoinColumn(name = "fkMunicipio")
/*     */   @ManyToOne(targetEntity = Municipio.class)
/*     */   private Municipio municipioComarca;
/*     */   @Column(name = "tipoCartorio")
/*     */   @Enumerated(EnumType.ORDINAL)
/*     */   private TipoCartorio tipoCartorio;
/*     */   
/*     */   public String getCartorio() {
/*  80 */     return this.cartorio;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCartorio(String cartorio) {
/*  87 */     this.cartorio = cartorio;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getNumero() {
/*  94 */     return this.numero;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNumero(String numero) {
/* 101 */     this.numero = numero;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getLivro() {
/* 108 */     return this.livro;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setLivro(String livro) {
/* 115 */     this.livro = livro;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getFolha() {
/* 122 */     return this.folha;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setFolha(String folha) {
/* 129 */     this.folha = folha;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getAreaTotalDocumentada() {
/* 136 */     return this.areaTotalDocumentada;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAreaTotalDocumentada(Double areaTotalDocumentada) {
/* 143 */     this.areaTotalDocumentada = areaTotalDocumentada;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Imovel getImovel() {
/* 150 */     return this.imovel;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setImovel(Imovel imovel) {
/* 157 */     this.imovel = imovel;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Municipio getMunicipioComarca() {
/* 164 */     return this.municipioComarca;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMunicipioComarca(Municipio municipioComarca) {
/* 171 */     this.municipioComarca = municipioComarca;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TipoCartorio getTipoCartorio() {
/* 178 */     return this.tipoCartorio;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTipoCartorio(TipoCartorio tipoCartorio) {
/* 185 */     this.tipoCartorio = tipoCartorio;
/*     */   }
/*     */   
/*     */   public String getCcir() {
/* 189 */     return this.ccir;
/*     */   }
/*     */   
/*     */   public void setCcir(String ccir) {
/* 193 */     this.ccir = ccir;
/*     */   }
/*     */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\CartorioImovel.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */