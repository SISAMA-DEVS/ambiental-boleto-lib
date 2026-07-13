/*     */ package br.sisama.ambiental.lib.model;
/*     */ 
/*     */

import br.sisama.ambiental.lib.domain.PeriodoReservaLegal;
import br.sisama.ambiental.lib.domain.TipoImovel;
import br.sisama.ambiental.lib.domain.TipoImposto;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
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
/*     */ @Table(name = "f_Imovel")
/*     */ @AttributeOverride(name = "id", column = @Column(name = "pkImovel"))
/*     */ public class Imovel
/*     */   extends BaseEntity
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   private String nirf;
/*     */   private String ccirIncra;
/*     */   private String certificacaoIncra;
/*     */   private String inscricaoMunicipal;
/*     */   private String nome;
/*     */   private Double areaTotal;
/*     */   private Double areaReservaLegal;
/*     */   private Double areaPreservacaoPermanente;
/*     */   private Double asinds;
/*     */   private String roteiroAcesso;
/*     */   private String provincia;
/*     */   private String cidade;
/*     */   private String shapeFileSHP;
/*     */   private String shapeFileDBF;
/*     */   private String shapeFileSHX;
/*     */   private Double areaTotalCalculada;
/*     */   private String terrasIndigenas;
/*     */   @JoinColumn(name = "fkestado")
/*     */   @ManyToOne(targetEntity = Estado.class)
/*     */   private Estado estado;
/*     */   @JoinColumn(name = "fkmunicipio")
/*     */   @ManyToOne(targetEntity = Municipio.class)
/*     */   private Municipio municipio;
/*     */   @JoinColumn(name = "fkpais")
/*     */   @ManyToOne(targetEntity = Pais.class)
/*     */   private Pais pais;
/*     */   @JoinColumn(name = "fkprojecao")
/*     */   @ManyToOne(targetEntity = Projecao.class)
/*     */   private Projecao projecao;
/*     */   @Column(name = "tipo")
/*     */   @Enumerated(EnumType.ORDINAL)
/*     */   private TipoImovel tipo;
/*     */   @Transient
/*     */   private TipoImposto tipoImposto;
/*     */   @Transient
/*     */   private Pessoa primeiroProprietario;
/*     */   @Lob
/*     */   private String outrosDadosPosse;
/*     */   @ManyToOne(targetEntity = Imovel.class)
/*     */   @JoinColumn(name = "antecessor_id")
/*     */   private Imovel antecessor;
/*     */   private String endereco;
/*     */   private String complemento;
/*     */   private String cep;
/*     */   private String shapeFilePRJ;
/*     */   private Double areaTotalAnteriorMarco;
/*     */   private String nomeAssentamento;
/*     */   private Integer numeroLotesAssentamento;
/*     */   private Boolean areaTotalDiferenteAnteriorMarco;
/*     */   private Boolean loteReformaAgraria;
/*     */   private String codigoProjetoAssentamento;
/*     */   private Double fracaoIdealMediaImovel;
/*     */   @JoinColumn(name = "orgaoAssentamento_id")
/*     */   @ManyToOne(targetEntity = Orgao.class)
/*     */   private Orgao orgaoAssentamento;
/*     */   private Boolean destinacaoServicoPublico;
/*     */   @Column(name = "periodoReservaLegal_id")
/*     */   @Enumerated(EnumType.ORDINAL)
/*     */   private PeriodoReservaLegal periodoReservaLegal;
/*     */   private Double quantidadeModuloFiscal;
/*     */   private Double quantidadeModuloFiscalAnteriorMarco;
/*     */   @Temporal(TemporalType.TIMESTAMP)
/*     */   private Date dataCriacaoAssentamento;
/*     */   @Column(name = "possuiCar")
/* 263 */   private Boolean possuiCAR = Boolean.valueOf(false);
/*     */   
/*     */   public String getOutrosDadosPosse() {
/* 266 */     return this.outrosDadosPosse;
/*     */   }
/*     */   
/*     */   public void setOutrosDadosPosse(String outrosDadosPosse) {
/* 270 */     this.outrosDadosPosse = outrosDadosPosse;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getNirf() {
/* 277 */     return this.nirf;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNirf(String nirf) {
/* 284 */     this.nirf = nirf;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getCcirIncra() {
/* 291 */     return this.ccirIncra;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCcirIncra(String ccirIncra) {
/* 298 */     this.ccirIncra = ccirIncra;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getCertificacaoIncra() {
/* 305 */     return this.certificacaoIncra;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCertificacaoIncra(String certificacaoIncra) {
/* 312 */     this.certificacaoIncra = certificacaoIncra;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getInscricaoMunicipal() {
/* 319 */     return this.inscricaoMunicipal;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setInscricaoMunicipal(String inscricaoMunicipal) {
/* 326 */     this.inscricaoMunicipal = inscricaoMunicipal;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getNome() {
/* 333 */     return this.nome;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNome(String nome) {
/* 340 */     this.nome = nome;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getAreaTotal() {
/* 347 */     return this.areaTotal;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAreaTotal(Double areaTotal) {
/* 354 */     this.areaTotal = areaTotal;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getAreaReservaLegal() {
/* 361 */     return this.areaReservaLegal;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAreaReservaLegal(Double areaReservaLegal) {
/* 368 */     this.areaReservaLegal = areaReservaLegal;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getAreaPreservacaoPermanente() {
/* 375 */     return this.areaPreservacaoPermanente;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAreaPreservacaoPermanente(Double areaPreservacaoPermanente) {
/* 382 */     this.areaPreservacaoPermanente = areaPreservacaoPermanente;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getAsinds() {
/* 389 */     return this.asinds;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAsinds(Double asinds) {
/* 396 */     this.asinds = asinds;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getRoteiroAcesso() {
/* 403 */     return this.roteiroAcesso;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRoteiroAcesso(String roteiroAcesso) {
/* 410 */     this.roteiroAcesso = roteiroAcesso;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getProvincia() {
/* 417 */     return this.provincia;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setProvincia(String provincia) {
/* 424 */     this.provincia = provincia;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getCidade() {
/* 431 */     return this.cidade;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCidade(String cidade) {
/* 438 */     this.cidade = cidade;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getShapeFileSHP() {
/* 445 */     return this.shapeFileSHP;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setShapeFileSHP(String shapeFileSHP) {
/* 452 */     this.shapeFileSHP = shapeFileSHP;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getShapeFileDBF() {
/* 459 */     return this.shapeFileDBF;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setShapeFileDBF(String shapeFileDBF) {
/* 466 */     this.shapeFileDBF = shapeFileDBF;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getShapeFileSHX() {
/* 473 */     return this.shapeFileSHX;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setShapeFileSHX(String shapeFileSHX) {
/* 480 */     this.shapeFileSHX = shapeFileSHX;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Estado getEstado() {
/* 487 */     return this.estado;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setEstado(Estado estado) {
/* 494 */     this.estado = estado;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Municipio getMunicipio() {
/* 501 */     return this.municipio;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMunicipio(Municipio municipio) {
/* 508 */     this.municipio = municipio;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Pais getPais() {
/* 515 */     return this.pais;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPais(Pais pais) {
/* 522 */     this.pais = pais;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Projecao getProjecao() {
/* 529 */     return this.projecao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setProjecao(Projecao projecao) {
/* 536 */     this.projecao = projecao;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TipoImovel getTipo() {
/* 543 */     return this.tipo;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTipo(TipoImovel tipo) {
/* 550 */     this.tipo = tipo;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @OneToMany(mappedBy = "imovel", cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE})
/* 556 */   private List<CartorioImovel> cartorioImoveis = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CartorioImovel> getCartorioImoveis() {
/* 563 */     return this.cartorioImoveis;
/*     */   } @OneToMany(mappedBy = "imovel", cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE})
/*     */   @JsonManagedReference("Imovel.pessoaImoveis")
/* 566 */   private List<PessoaImovel> pessoaImoveis = new ArrayList<>();
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PessoaImovel> getPessoaImoveis() {
/* 571 */     return this.pessoaImoveis;
/*     */   }
/*     */   
/*     */   public TipoImposto getTipoImposto() {
/* 575 */     return this.tipoImposto;
/*     */   }
/*     */   
/*     */   public void setTipoImposto(TipoImposto tipoImposto) {
/* 579 */     this.tipoImposto = tipoImposto;
/*     */   }
/*     */   
/*     */   public Pessoa getPrimeiroProprietario() {
/* 583 */     if (getPessoaImoveis().size() == 0) {
/* 584 */       return null;
/*     */     }
/* 586 */     return ((PessoaImovel)getPessoaImoveis().get(0)).getPessoa();
/*     */   }
/*     */   
/*     */   public void setPrimeiroProprietario(Pessoa primeiroProprietario) {
/* 590 */     this.primeiroProprietario = primeiroProprietario;
/*     */   }
/*     */   
/*     */   public String getEndereco() {
/* 594 */     return this.endereco;
/*     */   }
/*     */   
/*     */   public void setEndereco(String endereco) {
/* 598 */     this.endereco = endereco;
/*     */   }
/*     */   
/*     */   public String getComplemento() {
/* 602 */     return this.complemento;
/*     */   }
/*     */   
/*     */   public void setComplemento(String complemento) {
/* 606 */     this.complemento = complemento;
/*     */   }
/*     */   
/*     */   public String getCep() {
/* 610 */     return this.cep;
/*     */   }
/*     */   
/*     */   public void setCep(String cep) {
/* 614 */     this.cep = cep;
/*     */   }
/*     */   
/*     */   public String getShapeFilePRJ() {
/* 618 */     return this.shapeFilePRJ;
/*     */   }
/*     */   
/*     */   public void setShapeFilePRJ(String shapeFilePRJ) {
/* 622 */     this.shapeFilePRJ = shapeFilePRJ;
/*     */   }
/*     */   
/*     */   public Double getAreaTotalAnteriorMarco() {
/* 626 */     return this.areaTotalAnteriorMarco;
/*     */   }
/*     */   
/*     */   public void setAreaTotalAnteriorMarco(Double areaTotalAnteriorMarco) {
/* 630 */     this.areaTotalAnteriorMarco = areaTotalAnteriorMarco;
/*     */   }
/*     */   
/*     */   public String getNomeAssentamento() {
/* 634 */     return this.nomeAssentamento;
/*     */   }
/*     */   
/*     */   public void setNomeAssentamento(String nomeAssentamento) {
/* 638 */     this.nomeAssentamento = nomeAssentamento;
/*     */   }
/*     */   
/*     */   public Orgao getOrgaoAssentamento() {
/* 642 */     return this.orgaoAssentamento;
/*     */   }
/*     */   
/*     */   public void setOrgaoAssentamento(Orgao orgaoAssentamento) {
/* 646 */     this.orgaoAssentamento = orgaoAssentamento;
/*     */   }
/*     */   
/*     */   public Boolean getAreaTotalDiferenteAnteriorMarco() {
/* 650 */     return this.areaTotalDiferenteAnteriorMarco;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAreaTotalDiferenteAnteriorMarco(Boolean areaTotalDiferenteAnteriorMarco) {
/* 655 */     this.areaTotalDiferenteAnteriorMarco = areaTotalDiferenteAnteriorMarco;
/*     */   }
/*     */   
/*     */   public Boolean getLoteReformaAgraria() {
/* 659 */     return Boolean.valueOf((this.loteReformaAgraria != null && this.loteReformaAgraria.booleanValue()));
/*     */   }
/*     */   
/*     */   public void setLoteReformaAgraria(Boolean loteReformaAgraria) {
/* 663 */     this.loteReformaAgraria = loteReformaAgraria;
/*     */   }
/*     */   
/*     */   public Boolean getDestinacaoServicoPublico() {
/* 667 */     return this.destinacaoServicoPublico;
/*     */   }
/*     */   
/*     */   public void setDestinacaoServicoPublico(Boolean destinacaoServicoPublico) {
/* 671 */     this.destinacaoServicoPublico = destinacaoServicoPublico;
/*     */   }
/*     */   
/*     */   public PeriodoReservaLegal getPeriodoReservaLegal() {
/* 675 */     return this.periodoReservaLegal;
/*     */   }
/*     */   
/*     */   public void setPeriodoReservaLegal(PeriodoReservaLegal periodoReservaLegal) {
/* 679 */     this.periodoReservaLegal = periodoReservaLegal;
/*     */   }
/*     */   
/*     */   public Double getQuantidadeModuloFiscal() {
/* 683 */     if (this.quantidadeModuloFiscal != null) {
/* 684 */       BigDecimal bigDecimal = (new BigDecimal(this.quantidadeModuloFiscal.doubleValue())).setScale(2, RoundingMode.HALF_UP);
/* 685 */       setQuantidadeModuloFiscal(Double.valueOf(bigDecimal.doubleValue()));
/*     */     } 
/* 687 */     return this.quantidadeModuloFiscal;
/*     */   }
/*     */   
/*     */   public void setQuantidadeModuloFiscal(Double quantidadeModuloFiscal) {
/* 691 */     if (quantidadeModuloFiscal != null) {
/* 692 */       BigDecimal bigDecimal = (new BigDecimal(quantidadeModuloFiscal.doubleValue())).setScale(2, RoundingMode.HALF_UP);
/* 693 */       quantidadeModuloFiscal = Double.valueOf(bigDecimal.doubleValue());
/*     */     } 
/* 695 */     this.quantidadeModuloFiscal = quantidadeModuloFiscal;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getAreaTotalCalculada() {
/* 702 */     return this.areaTotalCalculada;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAreaTotalCalculada(Double areaTotalCalculada) {
/* 709 */     this.areaTotalCalculada = areaTotalCalculada;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTerrasIndigenas() {
/* 716 */     return this.terrasIndigenas;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTerrasIndigenas(String terrasIndigenas) {
/* 723 */     this.terrasIndigenas = terrasIndigenas;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @OneToMany(mappedBy = "imovel", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE})
/* 729 */   private List<ImovelBioma> imovelBiomas = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<ImovelBioma> getImovelBiomas() {
/* 736 */     return this.imovelBiomas;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @OneToMany(mappedBy = "imovel", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE})
/* 742 */   private List<ImovelMunicipio> imovelMunicipios = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<ImovelMunicipio> getImovelMunicipios() {
/* 749 */     return this.imovelMunicipios;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @OneToMany(mappedBy = "imovel", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE})
/* 755 */   private List<ImovelUnidadeConservacao> imovelUnidadeConservacoes = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<ImovelUnidadeConservacao> getImovelUnidadeConservacoes() {
/* 762 */     return this.imovelUnidadeConservacoes;
/*     */   }
/*     */   
/*     */   public Boolean getPossuiCAR() {
/* 766 */     return this.possuiCAR;
/*     */   }
/*     */   
/*     */   public void setPossuiCAR(Boolean possuiCAR) {
/* 770 */     this.possuiCAR = possuiCAR;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getQuantidadeModuloFiscalAnteriorMarco() {
/* 777 */     return this.quantidadeModuloFiscalAnteriorMarco;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setQuantidadeModuloFiscalAnteriorMarco(Double quantidadeModuloFiscalAnteriorMarco) {
/* 784 */     this.quantidadeModuloFiscalAnteriorMarco = quantidadeModuloFiscalAnteriorMarco;
/*     */   }
/*     */   
/*     */   public Integer getNumeroLotesAssentamento() {
/* 788 */     return this.numeroLotesAssentamento;
/*     */   }
/*     */   
/*     */   public void setNumeroLotesAssentamento(Integer numeroLotesAssentamento) {
/* 792 */     this.numeroLotesAssentamento = numeroLotesAssentamento;
/*     */   }
/*     */   
/*     */   public Double getFracaoIdealMediaImovel() {
/* 796 */     return this.fracaoIdealMediaImovel;
/*     */   }
/*     */   
/*     */   public void setFracaoIdealMediaImovel(Double fracaoIdealMediaImovel) {
/* 800 */     this.fracaoIdealMediaImovel = fracaoIdealMediaImovel;
/*     */   }
/*     */   
/*     */   public String getAreaTotalDocumentada() {
/* 804 */     if (this.areaTotal.doubleValue() > 0.0D) {
/* 805 */       NumberFormat nf = NumberFormat.getNumberInstance(new Locale("pt", "BR"));
/* 806 */       nf.setMaximumFractionDigits(4);
/* 807 */       nf.setMinimumFractionDigits(4);
/* 808 */       return nf.format(this.areaTotal);
/*     */     } 
/* 810 */     return null;
/*     */   }
/*     */   
/*     */   public Double getQuantidadeModulosFiscaisParaCalculoRecuperacaoApp() {
/* 814 */     Double quantidadeModulosFiscais = getQuantidadeModuloFiscal();
/* 815 */     if (getLoteReformaAgraria() != null && getLoteReformaAgraria().booleanValue()) {
/* 816 */       quantidadeModulosFiscais = Double.valueOf(getFracaoIdealMediaImovel().doubleValue() / getMunicipio().getTamanhoModuloFiscal().doubleValue());
/* 817 */     } else if (getAreaTotalDiferenteAnteriorMarco() != null && getAreaTotalDiferenteAnteriorMarco().booleanValue()) {
/* 818 */       quantidadeModulosFiscais = getQuantidadeModuloFiscalAnteriorMarco();
/*     */     } 
/* 820 */     return quantidadeModulosFiscais;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Imovel getAntecessor() {
/* 827 */     return this.antecessor;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAntecessor(Imovel antecessor) {
/* 834 */     this.antecessor = antecessor;
/*     */   }
/*     */   
/*     */   public Date getDataCriacaoAssentamento() {
/* 838 */     return this.dataCriacaoAssentamento;
/*     */   }
/*     */   
/*     */   public void setDataCriacaoAssentamento(Date dataCriacaoAssentamento) {
/* 842 */     this.dataCriacaoAssentamento = dataCriacaoAssentamento;
/*     */   }
/*     */   
/*     */   public String getCodigoProjetoAssentamento() {
/* 846 */     return this.codigoProjetoAssentamento;
/*     */   }
/*     */   
/*     */   public void setCodigoProjetoAssentamento(String codigoProjetoAssentamento) {
/* 850 */     this.codigoProjetoAssentamento = codigoProjetoAssentamento;
/*     */   }
/*     */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\Imovel.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */