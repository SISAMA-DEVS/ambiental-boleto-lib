/*    */ package br.sisama.ambiental.lib.model;
/*    */ 
/*    */ 
/*    */

import jakarta.persistence.*;
/*    */ 
/*    */ 
/*    */ 
/*    */ @Entity
/*    */ @Table(name = "x_rep")
/*    */ @AttributeOverride(name = "id", column = @Column(name = "pk_x_rep"))
/*    */ public class Relatorio
/*    */   extends BaseEntity
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   private String name;
/*    */   @Lob
/*    */   @Basic(fetch = FetchType.EAGER)
/*    */   private String description;
/*    */   @Column(name = "file_name")
/*    */   private String fileName;
/*    */   @Column(name = "file_parameter")
/*    */   private String fileParameter;
/*    */   @Column(name = "stored_procedure")
/*    */   private String storedProcedure;
/*    */   
/*    */   public Integer getPk_x_rep() {
/* 33 */     return this.id;
/*    */   }
/*    */   
/*    */   public void setPk_x_rep(Integer pk_x_rep) {
/* 37 */     this.id = pk_x_rep;
/*    */   }
/*    */   
/*    */   public String getName() {
/* 41 */     return this.name;
/*    */   }
/*    */   
/*    */   public void setName(String name) {
/* 45 */     this.name = name;
/*    */   }
/*    */   
/*    */   public String getDescription() {
/* 49 */     return this.description;
/*    */   }
/*    */   
/*    */   public void setDescription(String description) {
/* 53 */     this.description = description;
/*    */   }
/*    */   
/*    */   public String getFileName() {
/* 57 */     return this.fileName;
/*    */   }
/*    */   
/*    */   public void setFileName(String fileName) {
/* 61 */     this.fileName = fileName;
/*    */   }
/*    */   
/*    */   public String getFileParameter() {
/* 65 */     return this.fileParameter;
/*    */   }
/*    */   
/*    */   public void setFileParameter(String fileParameter) {
/* 69 */     this.fileParameter = fileParameter;
/*    */   }
/*    */   
/*    */   public String getStoredProcedure() {
/* 73 */     return this.storedProcedure;
/*    */   }
/*    */   
/*    */   public void setStoredProcedure(String storedProcedure) {
/* 77 */     this.storedProcedure = storedProcedure;
/*    */   }
/*    */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\Relatorio.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */