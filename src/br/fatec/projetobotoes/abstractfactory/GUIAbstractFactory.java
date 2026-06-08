package br.fatec.projetobotoes.abstractfactory;

import br.fatec.projetobotoes.model.Button;
import br.fatec.projetobotoes.model.Form;

public interface GUIAbstractFactory {
    Button createButton();
    Form createForm();
}