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
/*    */ @Entity
/*    */ @Table(name = "f_tipoprocessoreferencialegal")
/*    */ @AttributeOverride(name = "id", column = @Column(name = "pkTipoProcessoReferenciaLegal"))
/*    */ public class TipoProcessoReferenciaLegal
/*    */   extends BaseEntity
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   @ManyToOne(targetEntity = ReferenciaLegal.class)
/*    */   @JoinColumn(name = "fkReferenciaLegal")
/*    */   private ReferenciaLegal referenciaLegal;
/*    */   @ManyToOne(targetEntity = TipoProcesso.class)
/*    */   @JoinColumn(name = "fkTipoProcesso")
/*    */   private TipoProcesso tipoProcesso;
/*    */   
/*    */   public Integer getPkTipoProcessoReferenciaLegal() {
/* 35 */     return this.id;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setPkTipoProcessoReferenciaLegal(Integer pkTipoProcessoReferenciaLegal) {
/* 40 */     this.id = pkTipoProcessoReferenciaLegal;
/*    */   }
/*    */   
/*    */   public ReferenciaLegal getReferenciaLegal() {
/* 44 */     return this.referenciaLegal;
/*    */   }
/*    */   
/*    */   public void setReferenciaLegal(ReferenciaLegal referenciaLegal) {
/* 48 */     this.referenciaLegal = referenciaLegal;
/*    */   }
/*    */   
/*    */   public TipoProcesso getTipoProcesso() {
/* 52 */     return this.tipoProcesso;
/*    */   }
/*    */   
/*    */   public void setTipoProcesso(TipoProcesso tipoProcesso) {
/* 56 */     this.tipoProcesso = tipoProcesso;
/*    */   }
/*    */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\TipoProcessoReferenciaLegal.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */