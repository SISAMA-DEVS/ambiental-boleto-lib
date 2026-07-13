/*    */ package br.sisama.ambiental.lib.model;
/*    */ 
/*    */ 
/*    */

import com.fasterxml.jackson.annotation.JsonBackReference;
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
/*    */ 
/*    */ 
/*    */ @Entity
/*    */ @Table(name = "f_PessoaEmpreendimento")
/*    */ @AttributeOverride(name = "id", column = @Column(name = "pkPessoaEmpreendimento"))
/*    */ public class PessoaEmpreendimento
/*    */   extends BaseEntity
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   @ManyToOne(targetEntity = Pessoa.class)
/*    */   @JoinColumn(name = "fkPessoa")
/*    */   @JsonBackReference("Pessoa.pessoaEmpreendimentos")
/*    */   private Pessoa pessoa;
/*    */   @ManyToOne(targetEntity = Empreendimento.class)
/*    */   @JoinColumn(name = "fkEmpreendimento")
/*    */   @JsonBackReference("pessoaEmpreendimento_Empreendimento")
/*    */   private Empreendimento empreendimento;
/*    */   @ManyToOne(targetEntity = Papel.class)
/*    */   @JoinColumn(name = "fkPapel")
/*    */   private Papel papel;
/*    */   
/*    */   public Integer getPkPessoaEmpreendimento() {
/* 52 */     return this.id;
/*    */   }
/*    */   
/*    */   public void setPkPessoaEmpreendimento(Integer pkPessoaEmpreendimento) {
/* 56 */     this.id = pkPessoaEmpreendimento;
/*    */   }
/*    */   
/*    */   public Pessoa getPessoa() {
/* 60 */     return this.pessoa;
/*    */   }
/*    */   
/*    */   public void setPessoa(Pessoa pessoa) {
/* 64 */     this.pessoa = pessoa;
/*    */   }
/*    */   
/*    */   public Empreendimento getEmpreendimento() {
/* 68 */     return this.empreendimento;
/*    */   }
/*    */   
/*    */   public void setEmpreendimento(Empreendimento empreendimento) {
/* 72 */     this.empreendimento = empreendimento;
/*    */   }
/*    */   
/*    */   public Papel getPapel() {
/* 76 */     return this.papel;
/*    */   }
/*    */   
/*    */   public void setPapel(Papel papel) {
/* 80 */     this.papel = papel;
/*    */   }
/*    */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\PessoaEmpreendimento.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */