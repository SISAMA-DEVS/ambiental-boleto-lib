/*     */ package br.sisama.ambiental.lib.model;
/*     */ 
/*     */

import br.sisama.ambiental.lib.domain.CategoriaTipoProcesso;
import br.sisama.ambiental.lib.domain.Cobranca;
import br.sisama.ambiental.lib.domain.EmissaoLicenca;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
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
/*     */ @Table(name = "f_tipoprocesso")
/*     */ @AttributeOverride(name = "id", column = @Column(name = "pkTipoProcesso"))
/*     */ @Inheritance(strategy = InheritanceType.SINGLE_TABLE)
/*     */ @DiscriminatorColumn(name = "DTYPE", discriminatorType = DiscriminatorType.STRING, length = 5)
/*     */ @DiscriminatorValue("proce")
/*     */ @JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
/*     */ @JsonIgnoreProperties(ignoreUnknown = true)
/*     */ public class TipoProcesso
/*     */   extends BaseEntity
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   private String nome;
/*     */   private String descricao;
/*     */   private Integer prazoFormacao;
/*     */   private Integer prazoFormacaoFinalizacao;
/*     */   private Integer prazoCertificado;
/*     */   private Integer dependencia;
/*     */   private String sigla;
/*     */   public static final int CAF = 0;
/*     */   public static final int CTE = 1;
/*     */   @JoinColumn(name = "fkFluxo")
/*     */   @ManyToOne(targetEntity = Fluxo.class)
/*     */   private Fluxo fluxo;
/*     */   @Column(name = "categoria_id")
/*     */   @Enumerated(EnumType.ORDINAL)
/*     */   public CategoriaTipoProcesso categoria;
/*     */   @Column(name = "cobranca")
/*     */   @Enumerated(EnumType.ORDINAL)
/*     */   private Cobranca cobranca;
/*     */   @Column(name = "emissaoLicenca")
/*     */   @Enumerated(EnumType.ORDINAL)
/*     */   private EmissaoLicenca emissaoLicenca;
/*     */   
/*     */   public Integer getPkTipoProcesso() {
/* 103 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setPkTipoProcesso(Integer pkTipoProcesso) {
/* 107 */     this.id = pkTipoProcesso;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getNome() {
/* 114 */     return this.nome;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNome(String nome) {
/* 121 */     this.nome = nome;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getSigla() {
/* 128 */     return this.sigla;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSigla(String sigla) {
/* 135 */     this.sigla = sigla;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getDescricao() {
/* 142 */     return this.descricao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDescricao(String descricao) {
/* 149 */     this.descricao = descricao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getDependencia() {
/* 156 */     return this.dependencia;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDependencia(Integer dependencia) {
/* 163 */     this.dependencia = dependencia;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getPrazoFormacao() {
/* 170 */     return this.prazoFormacao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPrazoFormacao(Integer prazoFormacao) {
/* 177 */     this.prazoFormacao = prazoFormacao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getPrazoFormacaoFinalizacao() {
/* 184 */     return this.prazoFormacaoFinalizacao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPrazoFormacaoFinalizacao(Integer prazoFormacaoFinalizacao) {
/* 191 */     this.prazoFormacaoFinalizacao = prazoFormacaoFinalizacao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getPrazoCertificado() {
/* 198 */     return this.prazoCertificado;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPrazoCertificado(Integer prazoCertificado) {
/* 205 */     this.prazoCertificado = prazoCertificado;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CategoriaTipoProcesso getCategoria() {
/* 212 */     return this.categoria;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCategoria(CategoriaTipoProcesso categoria) {
/* 219 */     this.categoria = categoria;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Cobranca getCobranca() {
/* 226 */     return this.cobranca;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCobranca(Cobranca cobranca) {
/* 233 */     this.cobranca = cobranca;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EmissaoLicenca getEmissaoLicenca() {
/* 240 */     return this.emissaoLicenca;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setEmissaoLicenca(EmissaoLicenca emissaoLicenca) {
/* 247 */     this.emissaoLicenca = emissaoLicenca;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Fluxo getFluxo() {
/* 254 */     return this.fluxo;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setFluxo(Fluxo fluxo) {
/* 261 */     this.fluxo = fluxo;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @OneToMany(mappedBy = "tipoProcesso", cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
/* 267 */   private List<TipoProcessoReport> tipoProcessoReports = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<TipoProcessoReport> getTipoProcessoReports() {
/* 274 */     return this.tipoProcessoReports;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @OneToMany(mappedBy = "tipoProcesso", cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
/* 280 */   private List<TipoProcessoReferenciaLegal> tipoProcessoReferenciaLegais = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<TipoProcessoReferenciaLegal> getTipoProcessoReferenciaLegais() {
/* 287 */     return this.tipoProcessoReferenciaLegais;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @OneToMany(mappedBy = "tipoProcesso", cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
/* 293 */   private List<TipoProcessoTipoEmpreendimento> tipoProcessoTipoEmpreendimentos = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<TipoProcessoTipoEmpreendimento> getTipoProcessoTipoEmpreendimentos() {
/* 300 */     return this.tipoProcessoTipoEmpreendimentos;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @OneToMany(mappedBy = "tipoProcesso", cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
/* 306 */   private List<TipoProcessoDocumento> tipoProcessoDocumentos = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<TipoProcessoDocumento> getTipoProcessoDocumentos() {
/* 313 */     return this.tipoProcessoDocumentos;
/*     */   }
/*     */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\TipoProcesso.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */