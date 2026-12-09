package juego.comandos;

import juego.excepciones.JuegoException;
//Command(Camando interface): Los contratos son ejecutar y deshacer 
public interface Comando 
{
    public void ejecutar() throws JuegoException;
    public void deshacer();    
}
