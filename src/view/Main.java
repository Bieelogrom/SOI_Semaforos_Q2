package view;

import java.util.concurrent.Semaphore;

import controller.ThreadPrato;

public class Main {
	public static void main(String[] args) {
	    Semaphore semaforoEntrega = new Semaphore(1);

        // Criamos 5 pratos
        for (int i = 1; i <= 5; i++) {
            ThreadPrato prato = new ThreadPrato(i, semaforoEntrega);
            prato.start(); // inicia o cozimento em paralelo
        }
	}
}
