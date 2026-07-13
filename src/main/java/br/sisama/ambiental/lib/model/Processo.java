/*     */ package br.sisama.ambiental.lib.model;
/*     */ 
/*     */

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "f_Processo")
/*     */ @AttributeOverride(name = "id", column = @Column(name = "pkProcesso"))
/*     */ @Inheritance(strategy = InheritanceType.JOINED)
/*     */ @DiscriminatorColumn(name = "DTYPE", discriminatorType = DiscriminatorType.STRING, length = 5)
/*     */ @DiscriminatorValue("proce")
/*     */ public class Processo
/*     */   extends BaseEntity
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   private String numero;
/*     */   private String spi;
/*     */   @Temporal(TemporalType.TIMESTAMP)
/*     */   private Date dataFormacao;
/*     */   @Enumerated(EnumType.ORDINAL)
/*     */   private StatusPagamento statusPagamento;
/*     */   @ManyToOne(targetEntity = Empreendimento.class)
/*     */   @JoinColumn(name = "fkEmpreendimento")
/*     */   private Empreendimento empreendimento;
/*     */   @ManyToOne(targetEntity = TipoProcesso.class)
/*     */   @JoinColumn(name = "fkTipoProcesso")
/*     */   private TipoProcesso tipoProcesso;
/*     */   @Enumerated(EnumType.ORDINAL)
/*  48 */   private StatusProcesso statusProcesso = StatusProcesso.Ativo;
/*     */   @ManyToOne(targetEntity = Caminho.class)
/*     */   @JoinColumn(name = "fkCaminho")
/*     */   private Caminho caminho;
/*     */   private Boolean cienciaAlteracaoNome;
/*     */   
/*     */   public enum StatusProcesso
/*     */   {
/*  56 */     Inativo, Ativo;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public enum StatusPagamento
/*     */   {
/*  63 */     Em_Aberto("Em Aberto"), Pago("Pago"), Isento("Isento");
/*     */     private String nome;
/*     */     
/*     */     StatusPagamento(String nome) {
/*  67 */       setNome(nome);
/*     */     }
/*     */     
/*     */     public String getNome() {
/*  71 */       return this.nome;
/*     */     }
/*     */     
/*     */     public void setNome(String nome) {
/*  75 */       this.nome = nome;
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
/*     */   @OneToMany(mappedBy = "processo")
/* 109 */   private List<PessoaProcesso> processoAdministrativoParticipes = new ArrayList<>();
/*     */   
/*     */   @ManyToOne(targetEntity = Pessoa.class)
/*     */   @JoinColumn(name = "fkPessoa")
/*     */   private Pessoa pessoa;
/*     */   
/*     */   public Boolean getCienciaAlteracaoNome() {
/* 116 */     return this.cienciaAlteracaoNome;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCienciaAlteracaoNome(Boolean cienciaAlteracaoNome) {
/* 123 */     this.cienciaAlteracaoNome = cienciaAlteracaoNome;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getPkProcesso() {
/* 130 */     return this.id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPkProcesso(Integer pkProcesso) {
/* 137 */     this.id = pkProcesso;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getNumero() {
/* 144 */     return this.numero;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNumero(String numero) {
/* 151 */     this.numero = numero;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getSpi() {
/* 158 */     return this.spi;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSpi(String spi) {
/* 165 */     this.spi = spi;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Date getDataFormacao() {
/* 172 */     return this.dataFormacao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDataFormacao(Date dataFormacao) {
/* 179 */     this.dataFormacao = dataFormacao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public StatusProcesso getStatusProcesso() {
/* 186 */     return this.statusProcesso;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setStatusProcesso(StatusProcesso statusProcesso) {
/* 193 */     this.statusProcesso = statusProcesso;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public StatusPagamento getStatusPagamento() {
/* 200 */     return this.statusPagamento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setStatusPagamento(StatusPagamento statusPagamento) {
/* 207 */     this.statusPagamento = statusPagamento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Empreendimento getEmpreendimento() {
/* 214 */     return this.empreendimento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setEmpreendimento(Empreendimento empreendimento) {
/* 221 */     this.empreendimento = empreendimento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TipoProcesso getTipoProcesso() {
/* 228 */     return this.tipoProcesso;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTipoProcesso(TipoProcesso tipoProcesso) {
/* 235 */     this.tipoProcesso = tipoProcesso;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Caminho getCaminho() {
/* 242 */     return this.caminho;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCaminho(Caminho caminho) {
/* 249 */     this.caminho = caminho;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Pessoa getPessoa() {
/* 256 */     return this.pessoa;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPessoa(Pessoa pessoa) {
/* 263 */     this.pessoa = pessoa;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PessoaProcesso> getProcessoAdministrativoParticipes() {
/* 274 */     return this.processoAdministrativoParticipes;
/*     */   }
/*     */   
/*     */   public void setProcessoAdministrativoParticipes(List<PessoaProcesso> processoAdministrativoParticipes) {
/* 278 */     this.processoAdministrativoParticipes = processoAdministrativoParticipes;
/*     */   }
/*     */   
/*     */   public Pessoa recuperaRequerenteDoProcesso() {
/* 282 */     for (PessoaProcesso requerente : this.processoAdministrativoParticipes) {
/* 283 */       if (verificaSeParticipeEhRequerente(requerente)) {
/* 284 */         return requerente.getPessoa();
/*     */       }
/*     */     } 
/* 287 */     return null;
/*     */   }
/*     */   
/*     */   private boolean verificaSeParticipeEhRequerente(PessoaProcesso participe) {
/* 291 */     return participe.getPapel().getNome().equalsIgnoreCase("REQUERENTE");
/*     */   }
/*     */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\Processo.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */