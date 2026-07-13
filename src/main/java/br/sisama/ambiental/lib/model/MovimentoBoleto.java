/*     */ package br.sisama.ambiental.lib.model;
/*     */ 
/*     */

import br.sisama.ambiental.lib.domain.SituacaoMovimento;
import br.sisama.ambiental.lib.domain.StatusMovimento;
import jakarta.persistence.*;

import java.util.Date;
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
/*     */ @Table(name = "f_movimentoboleto")
/*     */ @AttributeOverride(name = "id", column = @Column(name = "pkMovimentoBoleto"))
/*     */ public class MovimentoBoleto
/*     */   extends BaseEntity
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @ManyToOne(targetEntity = Boleto.class)
/*     */   @JoinColumn(name = "fkBoleto")
/*     */   private Boleto boleto;
/*     */   @ManyToOne(targetEntity = Pessoa.class)
/*     */   @JoinColumn(name = "fkPessoa")
/*     */   private Pessoa pessoa;
/*     */   @ManyToOne(targetEntity = ArquivoRetorno.class)
/*     */   @JoinColumn(name = "fkArquivoRetorno")
/*     */   private ArquivoRetorno arquivoRetorno;
/*     */   private Integer numeroSequencialMovimento;
/*     */   @Enumerated(EnumType.ORDINAL)
/*     */   private StatusMovimento statusMovimento;
/*     */   @Enumerated(EnumType.ORDINAL)
/*     */   private SituacaoMovimento situacaoMovimento;
/*     */   private Double valorMovimento;
/*     */   @Temporal(TemporalType.TIMESTAMP)
/*     */   private Date dataCadastro;
/*     */   @Temporal(TemporalType.TIMESTAMP)
/*     */   private Date dataMovimento;
/*     */   @Temporal(TemporalType.TIMESTAMP)
/*     */   private Date dataCredito;
/*     */   private String observacao;
/*     */   
/*     */   public Integer getPkMovimentoBoleto() {
/*  87 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setPkMovimentoBoleto(Integer id) {
/*  91 */     this.id = id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boleto getBoleto() {
/* 103 */     return this.boleto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBoleto(Boleto boleto) {
/* 111 */     this.boleto = boleto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Pessoa getPessoa() {
/* 118 */     return this.pessoa;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPessoa(Pessoa pessoa) {
/* 126 */     this.pessoa = pessoa;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getNumeroSequencialMovimento() {
/* 133 */     return this.numeroSequencialMovimento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNumeroSequencialMovimento(Integer numeroSequencialMovimento) {
/* 141 */     this.numeroSequencialMovimento = numeroSequencialMovimento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public StatusMovimento getStatusMovimento() {
/* 148 */     return this.statusMovimento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setStatusMovimento(StatusMovimento statusMovimento) {
/* 156 */     this.statusMovimento = statusMovimento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SituacaoMovimento getSituacaoMovimento() {
/* 163 */     return this.situacaoMovimento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSituacaoMovimento(SituacaoMovimento situacaoMovimento) {
/* 171 */     this.situacaoMovimento = situacaoMovimento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getValorMovimento() {
/* 178 */     return this.valorMovimento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setValorMovimento(Double valorMovimento) {
/* 186 */     this.valorMovimento = valorMovimento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Date getDataCadastro() {
/* 193 */     return this.dataCadastro;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDataCadastro(Date dataCadastro) {
/* 201 */     this.dataCadastro = dataCadastro;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Date getDataMovimento() {
/* 208 */     return this.dataMovimento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDataMovimento(Date dataMovimento) {
/* 216 */     this.dataMovimento = dataMovimento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Date getDataCredito() {
/* 223 */     return this.dataCredito;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDataCredito(Date dataCredito) {
/* 230 */     this.dataCredito = dataCredito;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getObservacao() {
/* 237 */     return this.observacao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setObservacao(String observacao) {
/* 245 */     this.observacao = observacao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ArquivoRetorno getArquivoRetorno() {
/* 252 */     return this.arquivoRetorno;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setArquivoRetorno(ArquivoRetorno arquivoRetorno) {
/* 259 */     this.arquivoRetorno = arquivoRetorno;
/*     */   }
/*     */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\MovimentoBoleto.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */