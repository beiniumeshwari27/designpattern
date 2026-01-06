package com.codegnan.design.patterns.behavioural.command;


public class TurnOnTVCommand implements Command {
    private Television television;


    public TurnOnTVCommand(Television television) {
        this.television = television;
    }


    @Override
    public void execute() {
        television.turnOn();


    }


}



