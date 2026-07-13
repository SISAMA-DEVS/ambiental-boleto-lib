/*     */ package br.sisama.ambiental.lib.model;
/*     */ 
/*     */

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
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
/*     */ @Entity
/*     */ @Table(name = "f_Transicao")
/*     */ @AttributeOverride(name = "id", column = @Column(name = "pkTransicao"))
/*     */ @JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
/*     */ public class Transicao
/*     */   extends BaseEntity
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @JoinColumn(name = "fkEtapaAnterior")
/*     */   @ManyToOne(targetEntity = Etapa.class)
/*     */   private Etapa etapaAnterior;
/*     */   @JoinColumn(name = "fkProximaEtapa")
/*     */   @ManyToOne(targetEntity = Etapa.class)
/*     */   private Etapa proximaEtapa;
/*     */   
/*     */   public Transicao() {}
/*     */   
/*     */   public Transicao(Integer id) {
/*  52 */     this.id = id;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Transicao(Etapa etapaAnterior, Etapa proximaEtapa) {
/*  58 */     this.etapaAnterior = etapaAnterior;
/*  59 */     this.proximaEtapa = proximaEtapa;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Etapa getEtapaAnterior() {
/*  66 */     return this.etapaAnterior;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setEtapaAnterior(Etapa etapa) {
/*  73 */     this.etapaAnterior = etapa;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Etapa getProximaEtapa() {
/*  80 */     return this.proximaEtapa;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setProximaEtapa(Etapa etapa) {
/*  87 */     this.proximaEtapa = etapa;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class CollectionBuilder
/*     */   {
/*     */     private Etapa owner;
/*     */     
/*     */     private List<Etapa> members;
/*     */ 
/*     */     
/*     */     public CollectionBuilder owner(Etapa owner) {
/*  99 */       this.owner = owner;
/* 100 */       return this;
/*     */     }
/*     */     
/*     */     public CollectionBuilder members(List<Etapa> members) {
/* 104 */       this.members = members;
/* 105 */       return this;
/*     */     }
/*     */     
/*     */     public List<Transicao> build() {
/* 109 */       List<Transicao> list = new ArrayList<>();
/* 110 */       for (Etapa member : this.members) {
/* 111 */         list.add(new Transicao(this.owner, member));
/*     */       }
/* 113 */       return list;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\Transicao.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */