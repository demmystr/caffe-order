package com.example.coffee;

import com.example.coffee.order.CoffeeOrderBoard;

public class Main {
    public static void main(String[] args) {

        CoffeeOrderBoard board = new CoffeeOrderBoard();

        board.add("Alen");
        board.add("Yoda");
        board.add("Obi-Wan");
        board.add("Jon Snow");

        board.draw();

        board.deliver();
        board.deliver(3);

        board.draw();
    }
}
