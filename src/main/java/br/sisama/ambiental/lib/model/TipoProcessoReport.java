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
/*    */ @Entity
/*    */ @Table(name = "f_tipoprocessoreport")
/*    */ @AttributeOverride(name = "id", column = @Column(name = "pkTipoProcessoReport"))
/*    */ public class TipoProcessoReport
/*    */   extends BaseEntity
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   @ManyToOne(targetEntity = Relatorio.class)
/*    */   @JoinColumn(name = "fkreport")
/*    */   private Relatorio report;
/*    */   @ManyToOne(targetEntity = TipoProcesso.class)
/*    */   @JoinColumn(name = "fktipoProcesso")
/*    */   private TipoProcesso tipoProcesso;
/*    */   
/*    */   public Integer getPkTipoProcessoReport() {
/* 36 */     return this.id;
/*    */   }
/*    */   public void setPkTipoProcessoReport(Integer pkTipoProcessoReport) {
/* 39 */     this.id = pkTipoProcessoReport;
/*    */   }
/*    */   public Relatorio getReport() {
/* 42 */     return this.report;
/*    */   }
/*    */   public void setReport(Relatorio report) {
/* 45 */     this.report = report;
/*    */   }
/*    */   public TipoProcesso getTipoProcesso() {
/* 48 */     return this.tipoProcesso;
/*    */   }
/*    */   public void setTipoProcesso(TipoProcesso tipoProcesso) {
/* 51 */     this.tipoProcesso = tipoProcesso;
/*    */   }
/*    */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\TipoProcessoReport.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */