package br.fatec.projetobotoes.abstractfactory;

import br.fatec.projetobotoes.model.Button;
import br.fatec.projetobotoes.model.Form;
import br.fatec.projetobotoes.model.MacOSButton;
import br.fatec.projetobotoes.model.MacOSForm;

public class MacOSFactory implements GUIAbstractFactory {
    @Override
    public Button createButton() {
        return new MacOSButton();
    }

    @Override
    public Form createForm() {
        return new MacOSForm();
    }
}