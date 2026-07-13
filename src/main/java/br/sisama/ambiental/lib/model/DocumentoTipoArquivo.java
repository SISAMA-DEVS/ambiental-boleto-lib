/*     */ package br.sisama.ambiental.lib.model;
/*     */ 
/*     */

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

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
/*     */ @Entity
/*     */ @Table(name = "f_DocumentoTipoArquivo")
/*     */ public class DocumentoTipoArquivo
/*     */   extends BaseEntity
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @JoinColumn(name = "documento_id")
/*     */   @ManyToOne(targetEntity = Documento.class)
/*     */   @JsonManagedReference("docTipoArquivo_Documento")
/*     */   private Documento documento;
/*     */   @JoinColumn(name = "tipoArquivo_id")
/*     */   @ManyToOne(targetEntity = TipoArquivo.class)
/*     */   private TipoArquivo tipoArquivo;
/*     */   
/*     */   public DocumentoTipoArquivo() {}
/*     */   
/*     */   public DocumentoTipoArquivo(Documento documento, TipoArquivo tipoArquivo) {
/*  47 */     this.documento = documento;
/*  48 */     this.tipoArquivo = tipoArquivo;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Documento getDocumento() {
/*  55 */     return this.documento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDocumento(Documento documento) {
/*  62 */     this.documento = documento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TipoArquivo getTipoArquivo() {
/*  69 */     return this.tipoArquivo;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTipoArquivo(TipoArquivo tipoArquivo) {
/*  76 */     this.tipoArquivo = tipoArquivo;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class CollectionBuilder
/*     */   {
/*     */     private Documento owner;
/*     */     
/*     */     private List<TipoArquivo> members;
/*     */ 
/*     */     
/*     */     public CollectionBuilder owner(Documento owner) {
/*  88 */       this.owner = owner;
/*  89 */       return this;
/*     */     }
/*     */     
/*     */     public CollectionBuilder members(List<TipoArquivo> members) {
/*  93 */       this.members = members;
/*  94 */       return this;
/*     */     }
/*     */     
/*     */     public List<DocumentoTipoArquivo> build() {
/*  98 */       List<DocumentoTipoArquivo> list = new ArrayList<>();
/*  99 */       for (TipoArquivo member : this.members) {
/* 100 */         list.add(new DocumentoTipoArquivo(this.owner, member));
/*     */       }
/* 102 */       return list;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\DocumentoTipoArquivo.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */