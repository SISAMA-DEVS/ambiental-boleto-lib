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
/*    */ @Entity
/*    */ @Table(name = "f_Evento")
/*    */ @AttributeOverride(name = "id", column = @Column(name = "pkEvento"))
/*    */ public class Evento
/*    */   extends BaseEntity
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   private String nome;
/*    */   private String classe;
/*    */   @JoinColumn(name = "fkParametro")
/*    */   @OneToOne(targetEntity = Parametro.class)
/*    */   private Parametro eventoParametro;
/*    */   
/*    */   public String getNome() {
/* 38 */     return this.nome;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setNome(String nome) {
/* 45 */     this.nome = nome;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getClasse() {
/* 52 */     return this.classe;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setClasse(String classe) {
/* 59 */     this.classe = classe;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Parametro getEventoParametro() {
/* 66 */     return this.eventoParametro;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setEventoParametro(Parametro eventoParametro) {
/* 73 */     this.eventoParametro = eventoParametro;
/*    */   }
/*    */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\Evento.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */