package view;

import java.util.concurrent.Semaphore;

import controller.Aviao;
//import java.util.concurrent.Semaphore;


public class Aeroporto {

	public static void main(String[] args) {
		
		Semaphore pistaNorte = new Semaphore(1);
		Semaphore pistaSul = new Semaphore(1);
		Semaphore areaDecolagem = new Semaphore(2);
		
		for (int id = 1; id <= 12; id++) {
			Aviao aviao = new Aviao(id, pistaNorte, pistaSul, areaDecolagem);
			aviao.start();
		}

	}

}
