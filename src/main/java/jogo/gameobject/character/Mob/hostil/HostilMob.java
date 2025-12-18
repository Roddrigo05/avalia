package jogo.gameobject.character.Mob.hostil;

import jogo.framework.math.Vec3;
import jogo.gameobject.character.Mob.Mob;

public abstract class HostilMob extends Mob {
    protected int damage;

    public HostilMob(String name, int vida, float speed, int damage, Vec3 pos, String modelPath) {
        super(name, vida, speed, pos, modelPath);
        this.damage = damage;
    }
}
