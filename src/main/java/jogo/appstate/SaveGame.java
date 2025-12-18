/*
package jogo.appstate;

import jogo.framework.math.Vec3;
import jogo.gameobject.item.Inventario.slot;
import jogo.gameobject.character.Character;
import jogo.gameobject.item.inventario.Inventario;
import jogo.gameobject.item.inventario.Inventario;
import jogo.gameobject.character.Player;

import java.io.*;
import java.util.Scanner;

public class SaveGame {
    public static void save(Player player) {

        File file = new File("game.txt");
        try (Writer bw = new BufferedWriter(new FileWriter("game.txt"))) {

            Vec3 p = player.getPosition();
            bw.write("POS " + p.x + " " + p.y + " " + p.z);

            Inventario inv = player.getinventario();
            slot[] slots = inv.getSlots();

            for (int i = 0; i < slots.length; i++) {
                slot s = slots[i];

                bw.write("SLOT " + i + " " + s.getVoxelID() + " " + s.getQuantidade());
            }

            bw.flush();

        } catch (Exception e) {
            System.out.println("Ficheiro nao encontrado");
            throw new RuntimeException(e);
        }
    }
}

 */