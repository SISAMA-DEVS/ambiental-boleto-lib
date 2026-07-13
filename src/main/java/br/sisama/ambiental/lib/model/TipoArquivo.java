/*    */ package br.sisama.ambiental.lib.model;
/*    */ 
/*    */ 
/*    */

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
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
/*    */ @Table(name = "f_TipoArquivo")
/*    */ public class TipoArquivo
/*    */   extends BaseEntity
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   private String nome;
/*    */   private String extensao;
/*    */   
/*    */   public String getNome() {
/* 34 */     return this.nome;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setNome(String nome) {
/* 41 */     this.nome = nome;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getExtensao() {
/* 48 */     return this.extensao;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setExtensao(String extensao) {
/* 55 */     this.extensao = extensao;
/*    */   }
/*    */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\TipoArquivo.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */