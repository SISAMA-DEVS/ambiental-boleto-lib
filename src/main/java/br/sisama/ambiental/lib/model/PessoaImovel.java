/*     */ package br.sisama.ambiental.lib.model;
/*     */ 
/*     */

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "f_PessoaImovel")
/*     */ @AttributeOverride(name = "id", column = @Column(name = "pkPessoaImovel"))
/*     */ public class PessoaImovel
/*     */   extends BaseEntity
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @ManyToOne(targetEntity = Imovel.class)
/*     */   @JoinColumn(name = "fkImovel")
/*     */   @JsonBackReference("Imovel.pessoaImoveis")
/*     */   private Imovel imovel;
/*     */   @ManyToOne(targetEntity = Pessoa.class)
/*     */   @JoinColumn(name = "fkPessoa")
/*     */   @JsonBackReference("Pessoa.pessoaImoveis")
/*     */   private Pessoa pessoa;
/*     */   public static final int YES = 1;
/*     */   public static final int NO = 0;
/*     */   @ManyToOne(targetEntity = RelacaoPosse.class)
/*     */   @JoinColumn(name = "fkRelacaoPosse")
/*     */   private RelacaoPosse relacaoPosse;
/*     */   
/*     */   public RelacaoPosse getRelacaoPosse() {
/*  57 */     return this.relacaoPosse;
/*     */   }
/*     */   
/*     */   public void setRelacaoPosse(RelacaoPosse relacaoPosse) {
/*  61 */     this.relacaoPosse = relacaoPosse;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getPkPessoaImovel() {
/*  70 */     return this.id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPkPessoaImovel(Integer pkPessoaImovel) {
/*  80 */     this.id = pkPessoaImovel;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setImovel(Imovel imovel) {
/*  90 */     this.imovel = imovel;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Imovel getImovel() {
/*  99 */     return this.imovel;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPessoa(Pessoa pessoa) {
/* 109 */     this.pessoa = pessoa;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Pessoa getPessoa() {
/* 118 */     return this.pessoa;
/*     */   }
/*     */   
/*     */   public String getPessoaRelacaoPosse() {
/* 122 */     return this.pessoa.getPkPessoa().toString() + "#" + this.relacaoPosse.getPkRelacaoPosse().toString();
/*     */   }
/*     */   
/*     */   public String getNomePessoaRelacaoPosse() {
/* 126 */     return this.pessoa.getNomeCompleto() + " - " + this.relacaoPosse.getNome();
/*     */   }
/*     */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\PessoaImovel.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */