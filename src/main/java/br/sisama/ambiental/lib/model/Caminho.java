/*     */ package br.sisama.ambiental.lib.model;
/*     */ 
/*     */
/*     */ 
/*     */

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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "f_Caminho")
/*     */ @AttributeOverride(name = "id", column = @Column(name = "pkCaminho"))
/*     */ public class Caminho
/*     */   extends BaseEntity
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @ManyToOne(targetEntity = Caminho.class)
/*     */   @JoinColumn(name = "fkCaminhoAnterior")
/*     */   private Caminho caminhoAnterior;
/*     */   private String comentario;
/*     */   private String host;
/*     */   @Temporal(TemporalType.TIMESTAMP)
/*     */   private Date dataEntrada;
/*     */   @Temporal(TemporalType.TIMESTAMP)
/*     */   private Date dataSaida;
/*     */   @Temporal(TemporalType.TIMESTAMP)
/*     */   private Date dataRetencao;
/*     */   private Integer publico;
/*     */   @ManyToOne(targetEntity = PessoaFisica.class)
/*     */   @JoinColumn(name = "fktecnico")
/*     */   private PessoaFisica tecnico;
/*     */   @ManyToOne(targetEntity = Processo.class)
/*     */   @JoinColumn(name = "fkProcesso")
/*     */   private Processo processo;
/*     */   @ManyToOne(targetEntity = Etapa.class)
/*     */   @JoinColumn(name = "fkEtapa")
/*     */   private Etapa etapa;
/*     */   @ManyToOne(targetEntity = CentroInformacao.class)
/*     */   @JoinColumn(name = "fkCentroInformacao")
/*     */   private CentroInformacao centroInformacao;
/*     */   @Enumerated(EnumType.ORDINAL)
/*  95 */   private StatusEncaminhamento statusEncaminhamento = StatusEncaminhamento.PENDENTE;
/*     */ 
/*     */   
/*     */   private String parecerRecusa;
/*     */ 
/*     */ 
/*     */   
/*     */   public enum StatusEncaminhamento
/*     */   {
/* 104 */     ACEITO("Aceito"), PENDENTE("Pendente"), RECUSADO("Recusado"), CANCELADO("Cancelado");
/*     */     
/*     */     private final String nome;
/*     */     
/*     */     StatusEncaminhamento(String nome) {
/* 109 */       this.nome = nome;
/*     */     }
/*     */     
/*     */     public String getNome() {
/* 113 */       return this.nome;
/*     */     }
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
/*     */   public Integer getPkCaminho() {
/* 126 */     return this.id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPkCaminho(Integer pkCaminho) {
/* 133 */     this.id = pkCaminho;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Caminho getCaminhoAnterior() {
/* 140 */     return this.caminhoAnterior;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCaminhoAnterior(Caminho caminhoAnterior) {
/* 147 */     this.caminhoAnterior = caminhoAnterior;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getComentario() {
/* 154 */     return this.comentario;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setComentario(String comentario) {
/* 161 */     this.comentario = comentario;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getHost() {
/* 168 */     return this.host;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setHost(String host) {
/* 175 */     this.host = host;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Date getDataEntrada() {
/* 182 */     return this.dataEntrada;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDataEntrada(Date dataEntrada) {
/* 189 */     this.dataEntrada = dataEntrada;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Date getDataSaida() {
/* 196 */     return this.dataSaida;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDataSaida(Date dataSaida) {
/* 203 */     this.dataSaida = dataSaida;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Date getDataRetencao() {
/* 210 */     return this.dataRetencao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDataRetencao(Date dataRetencao) {
/* 217 */     this.dataRetencao = dataRetencao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getPublico() {
/* 224 */     return this.publico;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPublico(Integer publico) {
/* 231 */     this.publico = publico;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PessoaFisica getTecnico() {
/* 238 */     return this.tecnico;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTecnico(PessoaFisica tecnico) {
/* 245 */     this.tecnico = tecnico;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Processo getProcesso() {
/* 252 */     return this.processo;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setProcesso(Processo processo) {
/* 259 */     this.processo = processo;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Etapa getEtapa() {
/* 266 */     return this.etapa;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setEtapa(Etapa etapa) {
/* 273 */     this.etapa = etapa;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CentroInformacao getCentroInformacao() {
/* 280 */     return this.centroInformacao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCentroInformacao(CentroInformacao centroInformacao) {
/* 287 */     this.centroInformacao = centroInformacao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public StatusEncaminhamento getStatusEncaminhamento() {
/* 294 */     return this.statusEncaminhamento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setStatusEncaminhamento(StatusEncaminhamento statusEncaminhamento) {
/* 301 */     this.statusEncaminhamento = statusEncaminhamento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getParecerRecusa() {
/* 308 */     return this.parecerRecusa;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setParecerRecusa(String parecerRecusa) {
/* 315 */     this.parecerRecusa = parecerRecusa;
/*     */   }
/*     */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\Caminho.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */