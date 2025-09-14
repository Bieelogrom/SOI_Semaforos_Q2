package controller;

import java.util.Random;
import java.util.concurrent.Semaphore;

public class ThreadPrato extends Thread {
	private int idPrato;
	private String nomePrato;
	private double tempoCozimento;
	private Semaphore semaforoEntrega;
	private Random rnd = new Random();

	public ThreadPrato(int idPrato, Semaphore semaforoEntrega) {
		this.idPrato = idPrato;
		this.semaforoEntrega = semaforoEntrega;
		if (idPrato % 2 == 0) {
			this.nomePrato = "Lasanha à Bolonhesa";
			this.tempoCozimento = 0.6 + (rnd.nextDouble() * 0.6); // 0.6 a 1.2
		} else {
			this.nomePrato = "Sopa de Cebola";
			this.tempoCozimento = 0.5 + (rnd.nextDouble() * 0.3); // 0.5 a 0.8
		}
	}

	@Override
	public void run() {
		try {
			cozinhar();
			entregar();
		}catch(Exception e) {
			String msg = e.getMessage();
			System.err.println(msg);
		}
	}
	
	private void cozinhar() throws InterruptedException {
        System.out.printf("Prato %d (%s) iniciou cozimento (%.2fs)...%n", idPrato, nomePrato, tempoCozimento);
        int passos = (int) (tempoCozimento / 0.1);
        for(int i = 1; i <= passos; i++) {
        	Thread.sleep(100);
        	int percentual = (int) ((i / (double) passos) * 100);
        	System.out.printf("Prato %d cozimento: %d%%%n", idPrato, percentual);
        }
        System.out.printf("Prato %d (%s) ficou pronto!%n", idPrato, nomePrato);
	}

	private void entregar() {
		try {
			semaforoEntrega.acquire();
			System.out.printf("Prato %d (%s) iniciando entrega...%n", idPrato, nomePrato);
	        Thread.sleep(500); // entrega leva 0.5s
	        System.out.printf("Prato %d (%s) entregue com sucesso!%n", idPrato, nomePrato);
		}catch(Exception e) {
			String msg = e.getMessage();
			System.err.println(msg);
		}finally {
			semaforoEntrega.release();
		}
	}

}	
