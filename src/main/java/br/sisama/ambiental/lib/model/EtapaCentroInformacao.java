/*     */ package br.sisama.ambiental.lib.model;
/*     */ 
/*     */ 
/*     */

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
/*     */ @Entity
/*     */ @Table(name = "f_EtapaCentroInformacao")
/*     */ @AttributeOverride(name = "id", column = @Column(name = "pkEtapaCentroInformacao"))
/*     */ public class EtapaCentroInformacao
/*     */   extends BaseEntity
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @JoinColumn(name = "fkCentroInformacao")
/*     */   @ManyToOne(targetEntity = CentroInformacao.class)
/*     */   private CentroInformacao centroInformacao;
/*     */   @JoinColumn(name = "fkEtapa")
/*     */   @ManyToOne(targetEntity = Etapa.class)
/*     */   private Etapa etapa;
/*     */   
/*     */   public EtapaCentroInformacao() {}
/*     */   
/*     */   public EtapaCentroInformacao(Etapa etapa, CentroInformacao centroInformacao) {
/*  47 */     this.etapa = etapa;
/*  48 */     this.centroInformacao = centroInformacao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CentroInformacao getCentroInformacao() {
/*  55 */     return this.centroInformacao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCentroInformacao(CentroInformacao centroInformacao) {
/*  62 */     this.centroInformacao = centroInformacao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Etapa getEtapa() {
/*  69 */     return this.etapa;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setEtapa(Etapa etapa) {
/*  76 */     this.etapa = etapa;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class CollectionBuilder
/*     */   {
/*     */     private Etapa owner;
/*     */     
/*     */     private List<CentroInformacao> members;
/*     */ 
/*     */     
/*     */     public CollectionBuilder owner(Etapa owner) {
/*  88 */       this.owner = owner;
/*  89 */       return this;
/*     */     }
/*     */     
/*     */     public CollectionBuilder members(List<CentroInformacao> members) {
/*  93 */       this.members = members;
/*  94 */       return this;
/*     */     }
/*     */     
/*     */     public List<EtapaCentroInformacao> build() {
/*  98 */       List<EtapaCentroInformacao> list = new ArrayList<>();
/*  99 */       for (CentroInformacao member : this.members) {
/* 100 */         list.add(new EtapaCentroInformacao(this.owner, member));
/*     */       }
/* 102 */       return list;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\EtapaCentroInformacao.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */