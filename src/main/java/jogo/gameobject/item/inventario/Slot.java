package jogo.gameobject.item.inventario;

import jogo.gameobject.character.Item;
import jogo.gameobject.item.FerramentaMine;

public class Slot {
    private byte voxelID;
    private int quantidade;


    public Slot(byte voxelID, int quantidade) {
        this.voxelID = voxelID;
        this.quantidade = quantidade;
    }

    public byte getVoxelID() {
        return voxelID;
    }

    public void setID(byte id) {
        this.voxelID = id;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public boolean vazio() {
        return voxelID == -1 || quantidade <= 0;
    }

    public boolean adicionar(byte voxelID, int quantidade) {
        if (vazio()) {
            this.voxelID = voxelID;
            this.quantidade = quantidade;
            return true;
        }
        int limiteStack = 64;

        if (Item.existe(voxelID)) {
            Item item = Item.getPeloID(voxelID);
            if (item instanceof FerramentaMine) {
                limiteStack = 1;
            }
        }

        if (this.voxelID == voxelID && this.quantidade < limiteStack ) {
            this.quantidade += quantidade;
            return true;
        }
        return false;
    }

    public boolean remover(int quantidade) {
        if (vazio()) return false;

        this.quantidade -= quantidade;
        if (this.quantidade <= 0) {
            this.quantidade = 0;
            this.voxelID = -1;
        }
        return true;
    }
}
