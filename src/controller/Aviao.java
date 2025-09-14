package controller;

import java.util.concurrent.Semaphore;

public class Aviao extends Thread {

	private int id;
	private Semaphore pistaNorte;
	private Semaphore pistaSul;
	private Semaphore areaDecolagem;
	
	public Aviao(int id, Semaphore pistaNorte, Semaphore pistaSul, Semaphore areaDecolagem) {
		this.id = id;
		this.pistaNorte = pistaNorte;
		this.pistaSul = pistaSul;
		this.areaDecolagem = areaDecolagem;	
		
	}
	
	public void run() {
		int sorte = (int)(Math.random() * 2);
		if (sorte == 0) {
			try {
				pistaNorte.acquire();
				pistaNorte();
			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				pistaNorte.release();
			}
		} else {
			try {
				pistaSul.acquire();
				pistaSul();
			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				pistaSul.release();
			}
		}
		
		manobra();
		taxiar();
		
		try {
			System.out.println("Avião " + id + " iniciou a decolagem.");
			areaDecolagem.acquire();
			decolagem(); // crítica 2 por vez
		} catch (InterruptedException e) {
			e.printStackTrace();
		} finally {
			areaDecolagem.release();
		}
		System.out.println("Avião " + id + " concluiu a decolagem.");
		
		afastamento();
	}

	private void pistaNorte() {
		System.out.println("Avião " + id + " está usando a pista Norte.");
		
	}

	private void pistaSul() {
		System.out.println("Avião " + id + " está usando a pista Sul.");
		
	}
	
	private void manobra() {
		System.out.println("Avião " + id + " em manobra.");
		try {
			sleep(((int)(Math.random() * 401 ) + 300));
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	private void taxiar() {
		System.out.println("Avião " + id + " taxiando.");
		try {
			sleep(((int)(Math.random() * 501 ) + 500));
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
	}

	private void decolagem() {
		try {
			sleep(((int)(Math.random() * 201 ) + 600));
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
	}
	
	private void afastamento() {
		System.out.println("Avião " + id + " afastando da área.");
		try {
			sleep(((int)(Math.random() * 501 ) + 300));
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
	}
}
