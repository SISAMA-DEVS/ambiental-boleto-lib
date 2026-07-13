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
/*    */ @Entity
/*    */ @Table(name = "f_tipoprocessodocumento")
/*    */ @AttributeOverride(name = "id", column = @Column(name = "pkTipoProcessoDocumento"))
/*    */ public class TipoProcessoDocumento
/*    */   extends BaseEntity
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   @ManyToOne(targetEntity = Documento.class)
/*    */   @JoinColumn(name = "fkDocumento")
/*    */   private Documento documento;
/*    */   @ManyToOne(targetEntity = TipoProcesso.class)
/*    */   @JoinColumn(name = "fkTipoProcesso")
/*    */   private TipoProcesso tipoProcesso;
/*    */   
/*    */   public Integer getPkTipoProcessoDocumento() {
/* 38 */     return this.id;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setPkTipoProcessoDocumento(Integer pkTipoProcessoDocumento) {
/* 45 */     this.id = pkTipoProcessoDocumento;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Documento getDocumento() {
/* 52 */     return this.documento;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setDocumento(Documento documento) {
/* 59 */     this.documento = documento;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public TipoProcesso getTipoProcesso() {
/* 66 */     return this.tipoProcesso;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setTipoProcesso(TipoProcesso tipoProcesso) {
/* 73 */     this.tipoProcesso = tipoProcesso;
/*    */   }
/*    */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\TipoProcessoDocumento.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */