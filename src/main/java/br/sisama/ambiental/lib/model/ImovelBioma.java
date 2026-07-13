/*     */ package br.sisama.ambiental.lib.model;
/*     */ 
/*     */

import br.sisama.ambiental.lib.util.DiffAsValueObject;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import org.apache.commons.lang3.builder.HashCodeBuilder;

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
/*     */ @Entity
/*     */ @Table(name = "f_ImovelBioma")
/*     */ public class ImovelBioma
/*     */   extends BaseEntity
/*     */   implements DiffAsValueObject
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @JoinColumn(name = "bioma_id")
/*     */   @ManyToOne(targetEntity = Bioma.class)
/*     */   private Bioma bioma;
/*     */   @JoinColumn(name = "imovel_id")
/*     */   @ManyToOne(targetEntity = Imovel.class)
/*     */   private Imovel imovel;
/*     */   
/*     */   public ImovelBioma() {}
/*     */   
/*     */   public ImovelBioma(Imovel imovel, Bioma bioma) {
/*  47 */     this.imovel = imovel;
/*  48 */     this.bioma = bioma;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Bioma getBioma() {
/*  55 */     return this.bioma;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBioma(Bioma bioma) {
/*  62 */     this.bioma = bioma;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Imovel getImovel() {
/*  69 */     return this.imovel;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setImovel(Imovel imovel) {
/*  76 */     this.imovel = imovel;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class CollectionBuilder
/*     */   {
/*     */     private Imovel owner;
/*     */     
/*     */     private List<Bioma> members;
/*     */ 
/*     */     
/*     */     public CollectionBuilder owner(Imovel owner) {
/*  88 */       this.owner = owner;
/*  89 */       return this;
/*     */     }
/*     */     
/*     */     public CollectionBuilder members(List<Bioma> members) {
/*  93 */       this.members = members;
/*  94 */       return this;
/*     */     }
/*     */     
/*     */     public List<ImovelBioma> build() {
/*  98 */       List<ImovelBioma> list = new ArrayList<>();
/*  99 */       for (Bioma member : this.members) {
/* 100 */         list.add(new ImovelBioma(this.owner, member));
/*     */       }
/* 102 */       return list;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int diffsum() {
/* 112 */     return (new HashCodeBuilder())
/* 113 */       .append(this.bioma)
/* 114 */       .toHashCode();
/*     */   }
/*     */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\ImovelBioma.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */