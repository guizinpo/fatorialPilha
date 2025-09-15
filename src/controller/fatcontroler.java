package controller;
import br.edu.fateczl.pilhaint.Pilha;

public class fatcontroler {
	public fatcontroler() {
		super();
	}

	public long fatorial(int valor) {

		int fatorial = 1;
		Pilha pilha = new Pilha();

		if (valor > 0) {
			for (int i = 0; i < valor; i++) {
				pilha.push(i + 1);
			}

			for (int i = 0; i < valor; i++) {
				try {
					fatorial *= pilha.pop();
				} catch (Exception e) {
					System.err.println(e.getMessage());
				}
			}
		}
		else {
			fatorial *= valor;
		}
		
		return fatorial;
	}
}