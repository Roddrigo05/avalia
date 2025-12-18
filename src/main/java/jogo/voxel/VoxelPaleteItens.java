package jogo.voxel;

import jogo.gameobject.character.Item; // Certifica-te que importas o Item correto (character ou item pacote base)
// Importar todas as ferramentas e minérios
import jogo.gameobject.item.ferramentas.*;
import jogo.gameobject.item.minerios.*;
import java.util.ArrayList;
import java.util.List;

public class VoxelPaleteItens {

    private final List<Item> items = new ArrayList<>();

    public byte register(Item item) {
        items.add(item);
        int id = items.size() - 1;
        if (id > 255) throw new IllegalStateException("Demasiados tipos de itens (>255)");
        return (byte) id;
    }

    public Item get(byte id) {
        int idx = Byte.toUnsignedInt(id);
        if (idx < 0 || idx >= items.size()) return null; // Retorna null se não existir
        return items.get(idx);
    }

    public int size() { return items.size(); }

    public static VoxelPaleteItens defaultPalette() {
        VoxelPaleteItens p = new VoxelPaleteItens();

        // Registar pela ordem dos IDs constantes abaixo
        p.register(new PicaretaRedstone());   // ID 0
        p.register(new EspadaFerro());        // ID 1
        p.register(new PicaretaOuro());       // ID 2
        p.register(new PaEsmeralda());        // ID 3
        p.register(new EnxadaLapisLazuli());  // ID 4
        p.register(new MachadoLapisLazuli()); // ID 5
        p.register(new Tesoura());            // ID 6

        // Registar Minérios (como itens)
        p.register(new Redstone());           // ID 7
        p.register(new Diamond());            // ID 8
        p.register(new Emerald());            // ID 9
        p.register(new Ferro());              // ID 10
        p.register(new Lapis());              // ID 11
        p.register(new Ouro());               // ID 12

        return p;
    }

    public static final byte PICARETA_REDSTONE_ID = 0;
    public static final byte ESPADA_FERRO_ID = 1;
    public static final byte PICARETA_OURO_ID = 2;
    public static final byte PA_ESMERALDA_ID = 3;
    public static final byte ENXADA_LAPIS_ID = 4;
    public static final byte MACHADO_LAPIS_ID = 5;
    public static final byte TESOURA_ID = 6;

    public static final byte ORE_REDSTONE_ID = 7;
    public static final byte ORE_DIAMOND_ID = 8;
    public static final byte ORE_EMERALD_ID = 9;
    public static final byte ORE_IRON_ID = 10;
    public static final byte ORE_LAPIS_ID = 11;
    public static final byte ORE_GOLD_ID = 12;
}