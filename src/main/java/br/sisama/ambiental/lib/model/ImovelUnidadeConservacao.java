/*     */ package br.sisama.ambiental.lib.model;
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
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "f_ImovelUnidadeConservacao")
/*     */ public class ImovelUnidadeConservacao
/*     */   extends BaseEntity
/*     */   implements DiffAsValueObject
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   private Double area;
/*     */   @JoinColumn(name = "imovel_id")
/*     */   @ManyToOne(targetEntity = Imovel.class)
/*     */   private Imovel imovel;
/*     */   @JoinColumn(name = "unidadeConservacao_id")
/*     */   @ManyToOne(targetEntity = UnidadeConservacao.class)
/*     */   private UnidadeConservacao unidadeConservacao;
/*     */   
/*     */   public ImovelUnidadeConservacao() {}
/*     */   
/*     */   public ImovelUnidadeConservacao(Imovel imovel, UnidadeConservacao unidadeConservacao) {
/*  54 */     this.imovel = imovel;
/*  55 */     this.unidadeConservacao = unidadeConservacao;
/*     */   }
/*     */   
/*     */   public String getNomeEArea() {
/*  59 */     if (getArea() != null && this.unidadeConservacao != null) {
/*  60 */       NumberFormat nf = NumberFormat.getNumberInstance(new Locale("pt", "BR"));
/*  61 */       nf.setMaximumFractionDigits(4);
/*  62 */       nf.setMinimumFractionDigits(4);
/*  63 */       return String.format("%s (%s)", new Object[] { this.unidadeConservacao.getNome(), nf.format(getArea()) });
/*     */     } 
/*  65 */     return String.format("%s", new Object[] { (this.unidadeConservacao == null) ? "" : this.unidadeConservacao.getNome() });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getArea() {
/*  73 */     return this.area;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setArea(Double area) {
/*  80 */     this.area = area;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Imovel getImovel() {
/*  87 */     return this.imovel;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setImovel(Imovel imovel) {
/*  94 */     this.imovel = imovel;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UnidadeConservacao getUnidadeConservacao() {
/* 101 */     return this.unidadeConservacao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setUnidadeConservacao(UnidadeConservacao unidadeConservacao) {
/* 108 */     this.unidadeConservacao = unidadeConservacao;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class CollectionBuilder
/*     */   {
/*     */     private Imovel owner;
/*     */     
/*     */     private List<UnidadeConservacao> members;
/*     */ 
/*     */     
/*     */     public CollectionBuilder owner(Imovel owner) {
/* 120 */       this.owner = owner;
/* 121 */       return this;
/*     */     }
/*     */     
/*     */     public CollectionBuilder members(List<UnidadeConservacao> members) {
/* 125 */       this.members = members;
/* 126 */       return this;
/*     */     }
/*     */     
/*     */     public List<ImovelUnidadeConservacao> build() {
/* 130 */       List<ImovelUnidadeConservacao> list = new ArrayList<>();
/* 131 */       for (UnidadeConservacao member : this.members) {
/* 132 */         list.add(new ImovelUnidadeConservacao(this.owner, member));
/*     */       }
/* 134 */       return list;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int diffsum() {
/* 144 */     return (new HashCodeBuilder())
/* 145 */       .append(this.unidadeConservacao)
/* 146 */       .toHashCode();
/*     */   }
/*     */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\ImovelUnidadeConservacao.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */