/*     */ package br.sisama.ambiental.lib.model;

import br.sisama.ambiental.lib.domain.SituacaoBoleto;
import br.sisama.ambiental.lib.util.DateUtil;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/*     */ @Entity
/*     */ @Table(name = "f_boleto")
/*     */ @AttributeOverride(name = "id", column = @Column(name = "pkBoleto"))
/*     */ public class Boleto extends BaseEntity { private static final long serialVersionUID = 1L;
/*     */   @ManyToOne(targetEntity = PessoaFisica.class)
/*     */   @JoinColumn(name = "fkTecnico")
/*     */   private PessoaFisica tecnico;
/*     */   @ManyToOne(targetEntity = Pessoa.class)
/*     */   @JoinColumn(name = "fkPessoa")
/*     */   private Pessoa pessoa;
/*     */   @ManyToOne(targetEntity = CentroInformacao.class)
/*     */   @JoinColumn(name = "fkCentroInformacao")
/*     */   private CentroInformacao centroInformacao;
/*     */   @OneToMany(mappedBy = "boleto", cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
/*     */   private List<MovimentoBoleto> movimentoBoletos;
/*     */   @ManyToOne(targetEntity = TipoArrecadacaoBoleto.class)
/*     */   @JoinColumn(name = "fkTipoArrecadacaoBoleto")
/*     */   private TipoArrecadacaoBoleto tipoArrecadacaoBoleto;
/*     */   @ManyToOne(targetEntity = Processo.class)
/*     */   @JoinColumn(name = "fkProcesso")
/*     */   private Processo processo;
/*     */   @Enumerated(EnumType.ORDINAL)
/*     */   private SituacaoBoleto situacaoBoleto;
/*     */   
/*  26 */   public Integer getPkBoleto() { return this.id; } private String numeroProcesso; @Column(length = 80) private String empreendimento; @Temporal(TemporalType.TIMESTAMP)
/*     */   private Date dataEmissao; @Temporal(TemporalType.TIMESTAMP)
/*     */   private Date dataVencimento; private Double valorUferms; private Double valorReal; private Double valorPago; private String observacao; @ManyToOne(targetEntity = Boleto.class)
/*     */   @JoinColumn(name = "fkBoleto")
/*  30 */   private Boleto boletoAnterior; public void setPkBoleto(Integer pkBoleto) { this.id = pkBoleto; }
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
/*     */   public Boleto()
/*     */   {
/*  97 */     this.movimentoBoletos = new ArrayList<>(); } public Boleto(SituacaoBoleto situacaoBoleto) { this.movimentoBoletos = new ArrayList<>(); this.situacaoBoleto = situacaoBoleto; } public Boleto(Integer id) { this.movimentoBoletos = new ArrayList<>(); this.id = id; } public Boleto(PessoaFisica tecnico, Pessoa pessoa, CentroInformacao centroInformacao, List<MovimentoBoleto> movimentoBoletos, TipoArrecadacaoBoleto tipoArrecadacaoBoleto, SituacaoBoleto situacaoBoleto, String numeroProcesso, String empreendimento, Date dataEmissao, Date dataVencimento, Double valorUferms, Double valorReal, Double valorPago, String observacao, Boleto boletoAnterior) { this.movimentoBoletos = new ArrayList<>();
/*     */     this.tecnico = tecnico;
/*     */     this.pessoa = pessoa;
/*     */     this.centroInformacao = centroInformacao;
/*     */     this.movimentoBoletos = movimentoBoletos;
/*     */     this.tipoArrecadacaoBoleto = tipoArrecadacaoBoleto;
/*     */     this.situacaoBoleto = situacaoBoleto;
/*     */     this.numeroProcesso = numeroProcesso;
/*     */     this.empreendimento = empreendimento;
/*     */     this.dataEmissao = dataEmissao;
/*     */     this.dataVencimento = dataVencimento;
/*     */     this.valorUferms = valorUferms;
/*     */     this.valorReal = valorReal;
/*     */     this.valorPago = valorPago;
/*     */     this.observacao = observacao;
/*     */     this.boletoAnterior = boletoAnterior; }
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
/*     */   public PessoaFisica getTecnico() {
/* 175 */     return this.tecnico;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTecnico(PessoaFisica tecnico) {
/* 182 */     this.tecnico = tecnico;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Pessoa getPessoa() {
/* 189 */     return this.pessoa;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPessoa(Pessoa pessoa) {
/* 197 */     this.pessoa = pessoa;
/*     */   }
/*     */ 
/*     */   
/*     */   public Processo getProcesso() {
/* 202 */     return this.processo;
/*     */   }
/*     */   
/*     */   public void setProcesso(Processo processo) {
/* 206 */     this.processo = processo;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CentroInformacao getCentroInformacao() {
/* 213 */     return this.centroInformacao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCentroInformacao(CentroInformacao centroInformacao) {
/* 221 */     this.centroInformacao = centroInformacao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TipoArrecadacaoBoleto getTipoArrecadacaoBoleto() {
/* 228 */     return this.tipoArrecadacaoBoleto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTipoArrecadacaoBoleto(TipoArrecadacaoBoleto tipoArrecadacaoBoleto) {
/* 236 */     this.tipoArrecadacaoBoleto = tipoArrecadacaoBoleto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SituacaoBoleto getSituacaoBoleto() {
/* 243 */     return this.situacaoBoleto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSituacaoBoleto(SituacaoBoleto situacaoBoleto) {
/* 251 */     this.situacaoBoleto = situacaoBoleto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getNumeroProcesso() {
/* 258 */     return this.numeroProcesso;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNumeroProcesso(String numeroProcesso) {
/* 266 */     this.numeroProcesso = numeroProcesso;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setEmpreendimento(String empreendimento) {
/* 273 */     this.empreendimento = empreendimento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEmpreendimento() {
/* 280 */     return this.empreendimento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Date getDataEmissao() {
/* 287 */     return this.dataEmissao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDataEmissao(Date dataEmissao) {
/* 295 */     this.dataEmissao = dataEmissao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Date getDataVencimento() {
/* 302 */     return this.dataVencimento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDataVencimento(Date dataVencimento) {
/* 310 */     this.dataVencimento = dataVencimento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getValorUferms() {
/* 317 */     return this.valorUferms;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setValorUferms(Double valorUferms) {
/* 325 */     this.valorUferms = valorUferms;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getValorReal() {
/* 332 */     return this.valorReal;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setValorReal(Double valorReal) {
/* 340 */     this.valorReal = valorReal;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getValorPago() {
/* 347 */     return this.valorPago;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setValorPago(Double valorPago) {
/* 355 */     this.valorPago = valorPago;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getObservacao() {
/* 362 */     return this.observacao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setObservacao(String observacao) {
/* 370 */     this.observacao = observacao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boleto getBoletoAnterior() {
/* 377 */     return this.boletoAnterior;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBoletoAnterior(Boleto boletoAnterior) {
/* 385 */     this.boletoAnterior = boletoAnterior;
/*     */   }
/*     */   
/*     */   public String getDataEmissaoFormatada() {
/* 389 */     return DateUtil.format(this.dataEmissao);
/*     */   }
/*     */   
/*     */   public String getDataVencimentoFormatada() {
/* 393 */     return DateUtil.format(this.dataVencimento);
/*     */   }
/*     */   
/*     */   public List<MovimentoBoleto> getMovimentoBoletos() {
/* 397 */     return this.movimentoBoletos;
/*     */   }
/*     */   
/*     */   public void setMovimentoBoletos(List<MovimentoBoleto> movimentoBoletos) {
/* 401 */     this.movimentoBoletos = movimentoBoletos;
/*     */   } }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\Boleto.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */