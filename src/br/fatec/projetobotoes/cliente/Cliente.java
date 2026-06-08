package br.fatec.projetobotoes.cliente;

import br.fatec.projetobotoes.abstractfactory.GUIAbstractFactory;
import br.fatec.projetobotoes.model.Button;
import br.fatec.projetobotoes.model.Form;

public class Cliente {
    private Button button;
    private Form formulario;
    
    public Cliente(GUIAbstractFactory factory) {
        this.button = factory.createButton();
        this.formulario = factory.createForm();
    }
    
    public void render() {
        this.button.render();
        this.formulario.render();
    }
}