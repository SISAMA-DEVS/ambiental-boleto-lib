/*    */ package br.sisama.ambiental.lib.model;
/*    */ 
/*    */

import br.sisama.ambiental.lib.domain.TipoRelacaoPosse;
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
/*    */ @Entity
/*    */ @Table(name = "f_RelacaoPosse")
/*    */ @AttributeOverride(name = "id", column = @Column(name = "pkRelacaoPosse"))
/*    */ public class RelacaoPosse
/*    */   extends BaseEntity
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   private String nome;
/*    */   @Column(name = "tipo_id")
/*    */   @Enumerated(EnumType.ORDINAL)
/*    */   private TipoRelacaoPosse tipo;
/*    */   @JoinColumn(name = "modeloDocumento_id")
/*    */   @OneToOne(targetEntity = Documento.class)
/*    */   private Documento modeloDocumento;
/*    */   
/*    */   public String getNome() {
/* 38 */     return this.nome;
/*    */   }
/*    */   
/*    */   public void setNome(String nome) {
/* 42 */     this.nome = nome;
/*    */   }
/*    */   
/*    */   public Integer getPkRelacaoPosse() {
/* 46 */     return this.id;
/*    */   }
/*    */   
/*    */   public void setPkRelacaoPosse(Integer pkRelacaoPosse) {
/* 50 */     this.id = pkRelacaoPosse;
/*    */   }
/*    */   
/*    */   public TipoRelacaoPosse getTipo() {
/* 54 */     return this.tipo;
/*    */   }
/*    */   
/*    */   public void setTipo(TipoRelacaoPosse tipo) {
/* 58 */     this.tipo = tipo;
/*    */   }
/*    */   
/*    */   public Documento getModeloDocumento() {
/* 62 */     return this.modeloDocumento;
/*    */   }
/*    */   
/*    */   public void setModeloDocumento(Documento modeloDocumento) {
/* 66 */     this.modeloDocumento = modeloDocumento;
/*    */   }
/*    */ }


/* Location:              C:\Users\LucasAndreia\OneDrive\Área de Trabalho\siriema-boleto-0.0.6.jar!\br\gov\ms\imasul\siriema\model\RelacaoPosse.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */