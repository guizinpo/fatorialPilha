package view;
import controller.fatcontroler;
import javax.swing.JOptionPane;

public class main {

	public static void main(String[] args) {
		fatcontroler n = new fatcontroler();
		int valor = 0;

		do {
			valor = Integer
					.parseInt(JOptionPane.showInputDialog("Informe um número entre 0 e 10 para calcular seu fatorial"));
			if (valor < 0 || valor > 10) {
				JOptionPane.showMessageDialog(null, "NÚMERO INVÁLIDO! \nINSIRA NOVAMENTE");
			}
		} while (valor < 0 || valor > 10);

		long resultado = n.fatorial(valor);

		System.out.println("O fatorial de " + valor + " é: " + resultado);
	}
}