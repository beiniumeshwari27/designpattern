package com.codegnan.design.patterns.behavioural.command;


public class TurnOffTVCommand implements Command {
    private Television television;


    public TurnOffTVCommand(Television television) {
        this.television = television;
    }


    public void execute() {
        television.turnOff();
    }


}



