/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import modelo.Juego;
public class JuegoController {
 //se obtiene la unica instancia del juego (singlenton)
    private Juego juego = Juego.getInstancia();

    public Juego getJuego() { //permite a la vista acceder al modelo
        return juego;
    }
//RF2 
    public void inicializarHueco(int f, int c) {
        juego.tablero.inicializarHueco(f, c); //delega al modelo la logica del tablero
    }
// se ejecuta el movimiento
    public boolean mover(int f1, int c1, int f2, int c2) {
//evita mover a la misma posicion
        if (f1 == f2 && c1 == c2) return false;
//RF5 valida si el movimiento es legal
        if (juego.tablero.validarMovimiento(f1,c1,f2,c2)) {
//guarda estado actual en memento
            juego.historial.push(juego.guardar());
//se ejecuta el movimiento en el tablero
           juego.getTablero().mover(f1,c1,f2,c2);
//verifica si el juego termino(state)
            juego.verificarEstado();

            return true; //movimeinto exitoso
        }
        return false; //movimiento invalido
    }
//permite deshacer el ultimo movimiento
    public void deshacer() {
        if (!juego.historial.isEmpty()) {
      //restaurar el ultimo estado guardado
            juego.restaurar(juego.historial.pop());
        }
    }
}