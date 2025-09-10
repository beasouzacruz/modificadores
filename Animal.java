package modificadores;

class Animal {

	private String nome;
	private String cor;
	private int tamanho;
	private int peso;
	private String raca;

	protected String getNome() {
		return nome;
	}

	protected void setNome(String nome) {
		this.nome = nome;
	}

	protected String getCor() {
		return cor;
	}

	protected void setCor(String cor) {
		this.cor = cor;
	}

	protected int getTamanho() {
		return tamanho;
	}

	protected void setTamanho(int tamanho) {
		this.tamanho = tamanho;
	}

	protected int getPeso() {
		return peso;
	}

	protected void setPeso(int peso) {
		this.peso = peso;
	}

	protected String getRaca() {
		return raca;
	}

	protected void setRaca(String raca) {
		this.raca = raca;
	}
}
