/*    */ package br.sisama.ambiental.lib.model;
/*    */ 
/*    */
/*    */

import jakarta.persistence.*;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @Entity
/*    */ @Table(name = "f_tipoarrecadacaoboleto")
/*    */ @AttributeOverride(name = "id", column = @Column(name = "pkTipoArrecadacaoBoleto"))
/*    */ public class TipoArrecadacaoBoleto
/*    */   extends BaseEntity
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   private String nome;
/*    */   private String codigo;
/*    */   @ManyToOne(targetEntity = TipoArrecadacaoBoleto.class)
/*    */   @JoinColumn(name = "fkTipoArrecadacaoBoleto")
/*    */   private TipoArrecadacaoBoleto tipoArrecadacaoBoleto;
/*    */   
/*    */   public Integer getPkTipoArrecadacaoBoleto() {
/* 44 */     return this.id;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setPkTipoArrecadacaoBoleto(Integer param) {
/* 52 */     this.id = param;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getNome() {
/* 59 */     return this.nome;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setNome(String nome) {
/* 67 */     this.nome = nome;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getCodigo() {
/* 74 */     return this.codigo;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setCodigo(String codigo) {
/* 82 */     this.codigo = codigo;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public TipoArrecadacaoBoleto getTipoArrecadacaoBoleto() {
/* 89 */     return this.tipoArrecadacaoBoleto;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setTipoArrecadacaoBoleto(TipoArrecadacaoBoleto tipoArrecadacaoBoleto) {
/* 97 */     this.tipoArrecadacaoBoleto = tipoArrecadacaoBoleto;
/*    */   }
/*    */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\TipoArrecadacaoBoleto.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */