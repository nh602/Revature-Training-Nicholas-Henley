package com.fp;

public class UseInterface implements MyInterface, YourInterface {
    public static void main( String[] args ) {
        UseInterface ui = new UseInterface();
        System.out.println(ui.getInterestTotal());
        ui.show();
        System.out.println(ui.count + "");
    }
    
    @Override
    public double getInterestTotal() {
        return 5.5;
    }

    @Override
    public void printInterestTotal() {
        System.out.println("5.5%");
    }
}
