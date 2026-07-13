/*    */ package br.sisama.ambiental.lib.model;
/*    */ 
/*    */ 
/*    */

import jakarta.persistence.*;

import java.util.Date;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @Entity
/*    */ @Table(name = "f_arquivoRetorno")
/*    */ @AttributeOverride(name = "id", column = @Column(name = "pkArquivoRetorno"))
/*    */ public class ArquivoRetorno
/*    */   extends BaseEntity
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   @Temporal(TemporalType.TIMESTAMP)
/*    */   private Date dataGeracaoArquivo;
/*    */   private Integer numeroSequencialArquivo;
/*    */   private Integer totalRegistro;
/* 26 */   private Double valorTotalRegistro = Double.valueOf(0.0D);
/*    */   
/*    */   private String tipo;
/*    */ 
/*    */   
/*    */   public ArquivoRetorno() {}
/*    */   
/*    */   public ArquivoRetorno(String tipo) {
/* 34 */     this.tipo = tipo;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Date getDataGeracaoArquivo() {
/* 41 */     return this.dataGeracaoArquivo;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setDataGeracaoArquivo(Date dataGeracaoArquivo) {
/* 48 */     this.dataGeracaoArquivo = dataGeracaoArquivo;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Integer getNumeroSequencialArquivo() {
/* 55 */     return this.numeroSequencialArquivo;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setNumeroSequencialArquivo(Integer numeroSequencialArquivo) {
/* 62 */     this.numeroSequencialArquivo = numeroSequencialArquivo;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Integer getTotalRegistro() {
/* 69 */     return this.totalRegistro;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setTotalRegistro(Integer totalRegistro) {
/* 76 */     this.totalRegistro = totalRegistro;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Double getValorTotalRegistro() {
/* 83 */     return this.valorTotalRegistro;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setValorTotalRegistro(Double valorTotalRegistro) {
/* 90 */     this.valorTotalRegistro = valorTotalRegistro;
/*    */   }
/*    */   
/*    */   public String getTipo() {
/* 94 */     return this.tipo;
/*    */   }
/*    */   
/*    */   public void setTipo(String tipo) {
/* 98 */     this.tipo = tipo;
/*    */   }
/*    */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\ArquivoRetorno.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */