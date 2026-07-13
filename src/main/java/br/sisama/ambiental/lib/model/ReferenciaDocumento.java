/*     */ package br.sisama.ambiental.lib.model;
/*     */ 
/*     */

import br.sisama.ambiental.lib.domain.DocumentoReferente;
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
/*     */ @Entity
/*     */ @Table(name = "f_ReferenciaDocumento")
/*     */ public class ReferenciaDocumento
/*     */   extends BaseEntity
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @JoinColumn(name = "documento_id")
/*     */   @ManyToOne(targetEntity = Documento.class)
/*     */   @JsonManagedReference("referenciaDocumento_Documento")
/*     */   private Documento documento;
/*     */   @Column(name = "documentoReferente_id")
/*     */   @Enumerated(EnumType.ORDINAL)
/*     */   private DocumentoReferente documentoReferente;
/*     */   
/*     */   public ReferenciaDocumento() {}
/*     */   
/*     */   public ReferenciaDocumento(Documento documento, DocumentoReferente documentoReferente) {
/*  48 */     this.documento = documento;
/*  49 */     this.documentoReferente = documentoReferente;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Documento getDocumento() {
/*  56 */     return this.documento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDocumento(Documento documento) {
/*  63 */     this.documento = documento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DocumentoReferente getDocumentoReferente() {
/*  70 */     return this.documentoReferente;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDocumentoReferente(DocumentoReferente documentoReferente) {
/*  77 */     this.documentoReferente = documentoReferente;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class CollectionBuilder
/*     */   {
/*     */     private Documento owner;
/*     */     
/*     */     private List<DocumentoReferente> members;
/*     */ 
/*     */     
/*     */     public CollectionBuilder owner(Documento owner) {
/*  89 */       this.owner = owner;
/*  90 */       return this;
/*     */     }
/*     */     
/*     */     public CollectionBuilder members(List<DocumentoReferente> members) {
/*  94 */       this.members = members;
/*  95 */       return this;
/*     */     }
/*     */     
/*     */     public List<ReferenciaDocumento> build() {
/*  99 */       List<ReferenciaDocumento> list = new ArrayList<>();
/* 100 */       for (DocumentoReferente member : this.members) {
/* 101 */         list.add(new ReferenciaDocumento(this.owner, member));
/*     */       }
/* 103 */       return list;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\ReferenciaDocumento.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */