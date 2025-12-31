package landing_page.landing_page.model;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "FormularioLead")
@SequenceGenerator(name = "Lead", sequenceName = "Lead", initialValue = 1, allocationSize = 1)
public class Lead implements Serializable {

	private static final long serialVersionUID = 1L;

	private String nome;
	private String telefone;
	private String email;
	private String mensagem;
	private String dataCriacao;

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMensagem() {
		return mensagem;
	}

	public void setMensagem(String mensagem) {
		this.mensagem = mensagem;
	}

	public String getDataCriacao() {
		return dataCriacao;
	}

	public void setDataCriacao(String dataCriacao) {
		this.dataCriacao = dataCriacao;
	}

}
