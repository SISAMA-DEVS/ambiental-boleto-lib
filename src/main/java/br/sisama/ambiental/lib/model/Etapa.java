/*     */ package br.sisama.ambiental.lib.model;
/*     */ 
/*     */

import br.sisama.ambiental.lib.domain.TipoEncaminhamentoEtapa;
import br.sisama.ambiental.lib.domain.TipoEtapa;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "f_Etapa")
/*     */ @AttributeOverrides({@AttributeOverride(name = "id", column = @Column(name = "pkEtapa")), @AttributeOverride(name = "tipoEncaminhamento", column = @Column(name = "pessoal"))})
/*     */ @JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id", scope = Etapa.class)
/*     */ @JsonIgnoreProperties(ignoreUnknown = true)
/*     */ public class Etapa
/*     */   extends BaseEntity
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   private String nome;
/*     */   private Integer prazo;
/*     */   
/*     */   public Etapa(Integer id) {
/*  38 */     this.id = id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Boolean ativo;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Integer posx;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Integer posy;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Boolean publico;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Integer versao;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String descricao;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @ManyToOne(targetEntity = Fluxo.class)
/*     */   @JoinColumn(name = "fkFluxo")
/*     */   private Fluxo fluxo;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Column(name = "pessoal")
/*     */   @Enumerated(EnumType.ORDINAL)
/*     */   private TipoEncaminhamentoEtapa tipoEncaminhamento;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Column(name = "tipo")
/*     */   @Enumerated(EnumType.ORDINAL)
/*     */   private TipoEtapa tipo;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @JoinColumn(name = "fkValorParametro")
/*     */   @OneToOne(targetEntity = ValorParametro.class)
/*     */   private ValorParametro valorParametro;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Etapa() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getPkEtapa() {
/* 112 */     return this.id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPkEtapa(Integer pkEtapa) {
/* 119 */     this.id = pkEtapa;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getNome() {
/* 126 */     return this.nome;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNome(String nome) {
/* 133 */     this.nome = nome;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getPrazo() {
/* 140 */     return this.prazo;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPrazo(Integer prazo) {
/* 147 */     this.prazo = prazo;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean getAtivo() {
/* 154 */     return this.ativo;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAtivo(Boolean ativo) {
/* 161 */     this.ativo = ativo;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getPosx() {
/* 168 */     return this.posx;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPosx(Integer posx) {
/* 175 */     this.posx = posx;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getPosy() {
/* 182 */     return this.posy;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPosy(Integer posy) {
/* 189 */     this.posy = posy;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean getPublico() {
/* 196 */     return this.publico;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPublico(Boolean publico) {
/* 203 */     this.publico = publico;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getVersao() {
/* 210 */     return this.versao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVersao(Integer versao) {
/* 217 */     this.versao = versao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getDescricao() {
/* 224 */     return this.descricao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDescricao(String descricao) {
/* 231 */     this.descricao = descricao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Fluxo getFluxo() {
/* 238 */     return this.fluxo;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setFluxo(Fluxo fluxo) {
/* 245 */     this.fluxo = fluxo;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TipoEncaminhamentoEtapa getTipoEncaminhamento() {
/* 253 */     return this.tipoEncaminhamento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTipoEncaminhamento(TipoEncaminhamentoEtapa tipoEncaminhamento) {
/* 260 */     this.tipoEncaminhamento = tipoEncaminhamento;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TipoEtapa getTipo() {
/* 267 */     return this.tipo;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTipo(TipoEtapa tipo) {
/* 274 */     this.tipo = tipo;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ValorParametro getValorParametro() {
/* 281 */     return this.valorParametro;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setValorParametro(ValorParametro valorParametro) {
/* 288 */     this.valorParametro = valorParametro;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @OneToMany(mappedBy = "etapaAnterior", cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
/* 294 */   private List<Transicao> transicoes = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Transicao> getTransicoes() {
/* 302 */     return this.transicoes;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @OneToMany(mappedBy = "etapa", cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
/* 308 */   private List<EtapaEvento> etapaEventos = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<EtapaEvento> getEtapaEventos() {
/* 315 */     return this.etapaEventos;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @OneToMany(mappedBy = "etapa", cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
/* 321 */   private List<EtapaCentroInformacao> etapaCentroInformacoes = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<EtapaCentroInformacao> getEtapaCentroInformacoes() {
/* 328 */     return this.etapaCentroInformacoes;
/*     */   }
/*     */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\Etapa.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */