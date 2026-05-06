/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.Stack;
import memento.MementoConcreto;
import state.*;

public class Juego {
//instancia unica (singlenton)
    private static Juego instancia;

    public Tablero tablero;
    //historial de estados(memento)
    public Stack<MementoConcreto> historial = new Stack<>();
    //estado actual del juego
    public State estado;

    private Juego() {
        tablero = new Tablero();
        estado = new JugandoState(); //inicia jugando
    }

    public static Juego getInstancia() {
        if (instancia == null) instancia = new Juego();
        return instancia;
    }

    // Guarda el estado actual (MementoConcreto)
    public MementoConcreto guardar() {
          // copia del tablero
        Celda[][] copia = new Celda[5][5];

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                 // copia cada celda existente
                if (tablero.matriz[i][j] != null) {
                    copia[i][j] = new Celda(i, j, tablero.matriz[i][j].ocupada);
                }
            }
        }
        return new MementoConcreto(copia);
    }
    public Tablero getTablero() { //Devuelve el tablero
    return tablero;
}

    public void restaurar(MementoConcreto m) {//Restaura un estado anterior
        tablero.matriz = m.estado;
    }

    public void verificarEstado() {
        if (!hayMovimientos()) {
            estado = new FinState();
        } else {
            estado = new JugandoState();
        }
    }

    public boolean hayMovimientos() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                for (int[] d : new int[][]{{2,0},{-2,0},{0,2},{0,-2},{2,2},{-2,-2}}) {
                    int ni = i + d[0];    //Calcula la nueva posicion destino
                    int nj = j + d[1];
                     //Verifica que la posicion este dentro del tablero
                    if (ni>=0 && nj>=0 && ni<5 && nj<5) {
                        if (tablero.validarMovimiento(i,j,ni,nj))
                            return true;
                    }
                }
            }
        }
        return false;
    }
}
