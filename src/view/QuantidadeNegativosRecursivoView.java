package view;

import controller.QuantidadeNegativosRecursivoController;

public class QuantidadeNegativosRecursivoView {

	public static void main(String[] args) {

		int[] vetor = { -11, 62, 32, -9, 27 };
		QuantidadeNegativosRecursivoController quantidadeNegativosRecursivo = new QuantidadeNegativosRecursivoController();
		System.out.println(quantidadeNegativosRecursivo.contarNegativos(vetor, vetor.length - 1));
	}
}