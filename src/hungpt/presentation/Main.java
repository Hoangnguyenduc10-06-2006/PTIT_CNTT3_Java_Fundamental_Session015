package hungpt.presentation;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
       run();
    }
    public static void run(){
        Scanner scanner = new Scanner(System.in);
        ProductView.showMenu(scanner);
        scanner.close();
    }
}
