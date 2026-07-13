/*     */ package br.sisama.ambiental.lib.model;
/*     */ 
/*     */
/*     */

import com.fasterxml.jackson.annotation.JsonBackReference;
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
/*     */ @Entity
/*     */ @Table(name = "f_Documento")
/*     */ @AttributeOverride(name = "id", column = @Column(name = "pkDocumento"))
/*     */ public class Documento
/*     */   extends BaseEntity
/*     */   implements Comparable<Documento>
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   private String nome;
/*     */   @Lob
/*     */   @Basic(fetch = FetchType.EAGER)
/*     */   private String descricao;
/*     */   @Transient
/*     */   private String messageAllowTypes;
/*     */   @Transient
/*     */   private String erAllowTypes;
/*     */   private String arquivoModelo;
/*     */   private String codigoDocumento;
/*  46 */   private Boolean requeridoPF = Boolean.valueOf(false);
/*  47 */   private Boolean requeridoPJ = Boolean.valueOf(false);
/*     */ 
/*     */ 
/*     */   
/*     */   @JoinColumn(name = "naturezaJuridica_id")
/*     */   @ManyToOne(targetEntity = NaturezaJuridica.class)
/*     */   private NaturezaJuridica naturezaJuridica;
/*     */ 
/*     */   
/*     */   @OneToMany(mappedBy = "documento", cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
/*     */   @JsonBackReference("documento_DocumentoTipoArquivos")
/*  58 */   private List<DocumentoTipoArquivo> documentoTipoArquivos = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @OneToMany(mappedBy = "documento", cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
/*     */   @JsonBackReference("documento_ReferenciaDocumento")
/*  65 */   private List<ReferenciaDocumento> referenciaDocumentos = new ArrayList<>();
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getPkDocumento() {
/*  70 */     return this.id;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPkDocumento(Integer pkDocumento) {
/*  76 */     this.id = pkDocumento;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getNome() {
/*  82 */     return this.nome;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNome(String nome) {
/*  88 */     this.nome = nome;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getDescricao() {
/*  94 */     return this.descricao;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDescricao(String descricao) {
/* 100 */     this.descricao = descricao;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean getRequeridoPF() {
/* 106 */     return this.requeridoPF;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRequeridoPF(Boolean requeridoPF) {
/* 112 */     this.requeridoPF = requeridoPF;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean getRequeridoPJ() {
/* 118 */     return this.requeridoPJ;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRequeridoPJ(Boolean requeridoPJ) {
/* 124 */     this.requeridoPJ = requeridoPJ;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getArquivoModelo() {
/* 131 */     return this.arquivoModelo;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setArquivoModelo(String arquivoModelo) {
/* 138 */     this.arquivoModelo = arquivoModelo;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<DocumentoTipoArquivo> getDocumentoTipoArquivos() {
/* 145 */     return this.documentoTipoArquivos;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public NaturezaJuridica getNaturezaJuridica() {
/* 152 */     return this.naturezaJuridica;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNaturezaJuridica(NaturezaJuridica naturezaJuridica) {
/* 159 */     this.naturezaJuridica = naturezaJuridica;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<ReferenciaDocumento> getReferenciaDocumentos() {
/* 166 */     return this.referenciaDocumentos;
/*     */   }
/*     */   
/*     */   public String getMessageAllowTypes() {
/* 170 */     return this.messageAllowTypes;
/*     */   }
/*     */   
/*     */   public void setMessageAllowTypes(String messageAllowTypes) {
/* 174 */     this.messageAllowTypes = messageAllowTypes;
/*     */   }
/*     */   
/*     */   public String getErAllowTypes() {
/* 178 */     return this.erAllowTypes;
/*     */   }
/*     */   
/*     */   public void setErAllowTypes(String erAllowTypes) {
/* 182 */     this.erAllowTypes = erAllowTypes;
/*     */   }
/*     */   
/*     */   public int compareTo(Documento o) {
/* 186 */     if (getPkDocumento() != null && o.getPkDocumento() != null) {
/* 187 */       return getPkDocumento().toString().compareTo(o.getPkDocumento().toString());
/*     */     }
/* 189 */     return toString().compareTo(o.toString());
/*     */   }
/*     */ 
/*     */   
/*     */   public String getCodigoDocumento() {
/* 194 */     return this.codigoDocumento;
/*     */   }
/*     */   
/*     */   public void setCodigoDocumento(String codigoDocumento) {
/* 198 */     this.codigoDocumento = codigoDocumento;
/*     */   }
/*     */   
/*     */   public Object clone() throws CloneNotSupportedException {
/* 202 */     return super.clone();
/*     */   }
/*     */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\Documento.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */