package view;
import controller.FatorialDuploController;
import javax.swing.JOptionPane;
//ENTRADA DE POSITIVO IMPAR E EXIBIR FATORIAL DUPLO
public class FatorialDuploView {
	
	public static void main (String [] args) {
		FatorialDuploController fc = new FatorialDuploController();
		
		int n = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro positivo impar:"));
		
		//VALIDAÇÃO
		if (n > 0 && n % 2 != 0) {
			int resultado = fc.fatorialDuplo(n);
			System.out.println(n + "!!= " + resultado);
		} else {
			System.out.println("Entrada inválida! O número deve ser positivo e impar.");
		}
	}
}