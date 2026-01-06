package com.codegnan.design.patterns.behavioural.command;


public class CommandPatternTelevisionExample {


    public static void main(String[] args) {
        Television television = new Television();


        Command turnOnTV = new TurnOnTVCommand(television);
        Command turnOffTV = new TurnOffTVCommand(television);


        RemoteControl remote = new RemoteControl();
        remote.setCommand(turnOnTV);
        remote.pressButton();
        remote.setCommand(turnOffTV);
        remote.pressButton();


    }


}
