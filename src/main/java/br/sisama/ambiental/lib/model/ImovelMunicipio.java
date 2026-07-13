/*     */ package br.sisama.ambiental.lib.model;
/*     */ 
/*     */ 
/*     */

import br.sisama.ambiental.lib.util.DiffAsValueObject;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import org.apache.commons.lang3.builder.HashCodeBuilder;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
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
/*     */ @Table(name = "f_ImovelMunicipio")
/*     */ public class ImovelMunicipio
/*     */   extends BaseEntity
/*     */   implements DiffAsValueObject
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @JoinColumn(name = "imovel_id")
/*     */   @ManyToOne(targetEntity = Imovel.class)
/*     */   private Imovel imovel;
/*     */   @JoinColumn(name = "municipio_id")
/*     */   @ManyToOne(targetEntity = Municipio.class)
/*     */   private Municipio municipio;
/*     */   private Double area;
/*     */   private Double modulosFiscais;
/*     */   
/*     */   public ImovelMunicipio() {}
/*     */   
/*     */   public ImovelMunicipio(Imovel imovel, Municipio municipio) {
/*  54 */     this();
/*  55 */     this.imovel = imovel;
/*  56 */     this.municipio = municipio;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Imovel getImovel() {
/*  63 */     return this.imovel;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setImovel(Imovel imovel) {
/*  70 */     this.imovel = imovel;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Municipio getMunicipio() {
/*  77 */     return this.municipio;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMunicipio(Municipio municipio) {
/*  84 */     this.municipio = municipio;
/*     */   }
/*     */   
/*     */   public Double getArea() {
/*  88 */     return this.area;
/*     */   }
/*     */   
/*     */   public void setArea(Double area) {
/*  92 */     this.area = area;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getModulosFiscais() {
/*  99 */     return this.modulosFiscais;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setModulosFiscais(Double modulosFiscais) {
/* 106 */     this.modulosFiscais = modulosFiscais;
/*     */   }
/*     */   
/*     */   public String getNomeEModulosFiscais() {
/* 110 */     if (getModulosFiscais() != null) {
/* 111 */       NumberFormat nf = NumberFormat.getNumberInstance(new Locale("pt", "BR"));
/* 112 */       nf.setMaximumFractionDigits(2);
/* 113 */       nf.setMinimumFractionDigits(2);
/* 114 */       return String.format("%s (%s)", new Object[] { this.municipio.getNome(), nf.format(getModulosFiscais()) });
/*     */     } 
/* 116 */     return String.format("%s", new Object[] { this.municipio.getNome() });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static class CollectionBuilder
/*     */   {
/*     */     private Imovel owner;
/*     */     
/*     */     private List<Municipio> members;
/*     */ 
/*     */     
/*     */     public CollectionBuilder owner(Imovel owner) {
/* 129 */       this.owner = owner;
/* 130 */       return this;
/*     */     }
/*     */     
/*     */     public CollectionBuilder members(List<Municipio> members) {
/* 134 */       this.members = members;
/* 135 */       return this;
/*     */     }
/*     */     
/*     */     public List<ImovelMunicipio> build() {
/* 139 */       List<ImovelMunicipio> list = new ArrayList<>();
/* 140 */       for (Municipio member : this.members) {
/* 141 */         list.add(new ImovelMunicipio(this.owner, member));
/*     */       }
/* 143 */       return list;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int diffsum() {
/* 153 */     return (new HashCodeBuilder())
/* 154 */       .append(this.municipio)
/* 155 */       .toHashCode();
/*     */   }
/*     */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\ImovelMunicipio.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */