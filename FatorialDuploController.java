package controller;
//ENTRADA DE POSITIVO IMPAR E EXIBIR FATORIAL DUPLO
public class FatorialDuploController {
	
	public FatorialDuploController() {
		super();
	}
	
	public int fatorialDuplo(int n) {
		//CONDIÇÃO DE PARADA
		if (n==1) {
			return 1;
		} else {
			return n * fatorialDuplo(n-2);
		}
	}
}