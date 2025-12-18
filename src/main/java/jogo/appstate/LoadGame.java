/*
package jogo.appstate;

import jogo.framework.math.Vec3;
import jogo.gameobject.item.inventario.Inventario;
import jogo.gameobject.character.Player;
import java.io.File;
import java.util.Scanner;

public class LoadGame {
    public static void load(Player player) {

        File f = new File("game.txt");
        if (!f.exists()) {
            System.out.println("Nenhum save encontrado.");
            return;
        }

        try (Scanner sc = new Scanner(f)) {
            Inventario inv = player.getinventario();
            while (sc.hasNext()) {
                String type = sc.next();

                switch (type) {

                    case "POS" -> {
                        float x = sc.nextFloat();
                        float y = sc.nextFloat();
                        float z = sc.nextFloat();
                        player.setPosition(new Vec3(x, y, z));
                    }

                    case "SLOT" -> {
                        int index = sc.nextInt();
                        byte id = (byte) sc.nextInt();
                        int qtd = sc.nextInt();

                        inv.getSlots()[index].setID(id);
                        inv.getSlots()[index].setQuantidade(qtd);

                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

 */