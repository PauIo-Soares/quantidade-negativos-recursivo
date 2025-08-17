package controller;

public class QuantidadeNegativosRecursivoController {

	public QuantidadeNegativosRecursivoController() {
		super();
	}

	public int contarNegativos(int[] vetor, int posicaoAtual) {
		if (posicaoAtual < 0) {// verifica se percorreu o vetor inteiro
			return 0;// volta pra pilha somando os negativos
		}
		if (vetor[posicaoAtual] < 0) {// verifica se o número é negativo
			return 1 + contarNegativos(vetor, posicaoAtual - 1);// se for negativo conta 1 e chama função de novo até
																// percorrer o vetor todo
		} else {
			return contarNegativos(vetor, posicaoAtual - 1);// se não for negativo apenas chama a função de novo
		}
	}
}