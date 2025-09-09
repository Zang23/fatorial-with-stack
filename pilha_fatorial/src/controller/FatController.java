package controller;

import br.edu.fateczl.pilhaint.Pilha;

public class FatController {
	
	public FatController() {
		super();
	}
	
	
	public long fatorial(int valor)throws Exception {
		
		Pilha pilha = new Pilha();
		pilha.push(valor);
		if(valor == 0) {
			return 1;
		}
		
		for(int i = 1;i < valor; i++) {
			int topo = pilha.top();
			pilha.push(topo  * i);
		}
		
		return pilha.top();
	}
	
}
