package br.fatec.projetobotoes.abstractfactory;

import br.fatec.projetobotoes.model.Button;
import br.fatec.projetobotoes.model.Form;
import br.fatec.projetobotoes.model.WindowsButton;
import br.fatec.projetobotoes.model.WindowsOSForm;

public class WindowsFactory implements GUIAbstractFactory {
    @Override
    public Button createButton() {
        return new WindowsButton();
    }

    @Override
    public Form createForm() {
        return new WindowsOSForm();
    }
}
