/*     */ package br.sisama.ambiental.lib.model;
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
/*     */ @Table(name = "f_EtapaEvento")
/*     */ @AttributeOverride(name = "id", column = @Column(name = "pkEtapaEvento"))
/*     */ public class EtapaEvento
/*     */   extends BaseEntity
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @JoinColumn(name = "fkEtapa")
/*     */   @ManyToOne(targetEntity = Etapa.class)
/*     */   private Etapa etapa;
/*     */   @JoinColumn(name = "fkEvento")
/*     */   @ManyToOne(targetEntity = Evento.class)
/*     */   private Evento evento;
/*     */   
/*     */   public EtapaEvento() {}
/*     */   
/*     */   public EtapaEvento(Etapa etapa, Evento evento) {
/*  46 */     this.etapa = etapa;
/*  47 */     this.evento = evento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Etapa getEtapa() {
/*  54 */     return this.etapa;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setEtapa(Etapa etapa) {
/*  61 */     this.etapa = etapa;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Evento getEvento() {
/*  68 */     return this.evento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setEvento(Evento evento) {
/*  75 */     this.evento = evento;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class CollectionBuilder
/*     */   {
/*     */     private Etapa owner;
/*     */     
/*     */     private List<Evento> members;
/*     */ 
/*     */     
/*     */     public CollectionBuilder owner(Etapa owner) {
/*  87 */       this.owner = owner;
/*  88 */       return this;
/*     */     }
/*     */     
/*     */     public CollectionBuilder members(List<Evento> members) {
/*  92 */       this.members = members;
/*  93 */       return this;
/*     */     }
/*     */     
/*     */     public List<EtapaEvento> build() {
/*  97 */       List<EtapaEvento> list = new ArrayList<>();
/*  98 */       for (Evento member : this.members) {
/*  99 */         list.add(new EtapaEvento(this.owner, member));
/*     */       }
/* 101 */       return list;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\EtapaEvento.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */