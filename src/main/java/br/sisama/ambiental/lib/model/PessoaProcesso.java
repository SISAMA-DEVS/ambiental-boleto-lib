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
/*    */ @Table(name = "f_PessoaProcesso")
/*    */ @AttributeOverride(name = "id", column = @Column(name = "pkPessoaProcesso"))
/*    */ public class PessoaProcesso
/*    */   extends BaseEntity
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   @ManyToOne(targetEntity = Processo.class)
/*    */   @JoinColumn(name = "fkProcesso")
/*    */   private Processo processo;
/*    */   @ManyToOne(targetEntity = Papel.class)
/*    */   @JoinColumn(name = "fkPapel")
/*    */   private Papel papel;
/*    */   @ManyToOne(targetEntity = Pessoa.class)
/*    */   @JoinColumn(name = "fkPessoa")
/*    */   private Pessoa pessoa;
/*    */   
/*    */   public Integer getPkPessoaProcesso() {
/* 43 */     return this.id;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setPkPessoaProcesso(Integer pkPessoaProcesso) {
/* 50 */     this.id = pkPessoaProcesso;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Processo getProcesso() {
/* 57 */     return this.processo;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setProcesso(Processo processo) {
/* 64 */     this.processo = processo;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Papel getPapel() {
/* 71 */     return this.papel;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setPapel(Papel papel) {
/* 78 */     this.papel = papel;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Pessoa getPessoa() {
/* 85 */     return this.pessoa;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setPessoa(Pessoa pessoa) {
/* 92 */     this.pessoa = pessoa;
/*    */   }
/*    */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\PessoaProcesso.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */