package TeenPatti;

import Base.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Table config = Database.getConfigById(1);
        Table table = new Table(config.getBootAmt(), config.getMaxPotLimit(), config.maxPlayers);
        TeenPattiGame.setTable(table);
        int n;
        do {
            System.out.print("Enter no of players (Maximum 5): ");
            n = sc.nextInt();
            sc.nextLine();
            if (n > config.maxPlayers) {
                throw new IllegalArgumentException("Maximum 5 players are allowed");
            }
        }while (n > config.maxPlayers);

        List<Player> names = new ArrayList<>();
        TeenPattiGame game = new TeenPattiGame(names, config.getBootAmt(), config.getMaxPotLimit());
        for (int i = 1; i <= n; i++) {
            System.out.print("Enter player" + i + " name: ");
            String name = sc.nextLine();
            names.add(new TeenPattiPlayer(name, i, game));
        }

        game.start();
        sc.close();
    }
}
