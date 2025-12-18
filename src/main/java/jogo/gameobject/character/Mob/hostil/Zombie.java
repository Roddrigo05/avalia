package jogo.gameobject.character.Mob.hostil;

import jogo.framework.math.Vec3;
import jogo.gameobject.character.Player;
import jogo.voxel.VoxelWorld;

public class Zombie extends HostilMob {
    private float attackRange = 1.5f;     // Distância para parar e atacar
    private float attackCooldown = 1.5f;  // Tempo entre ataques (segundos)
    private float currentCooldown = 0f;

    public Zombie(Vec3 pos) {
        super("Zombie", 150, 40.0f, 5, pos, "Models/Zombie/Zombie.gltf");
    }

    @Override
    public void updateAI(float tpf, Player player, VoxelWorld world) {
        if (player == null) return;

        // 1. Calcular Distância ao Jogador
        float dx = player.getPosition().x - this.position.x;
        float dz = player.getPosition().z - this.position.z;
        // Distância euclidiana simples (Pitágoras)
        float dist = (float) Math.sqrt(dx * dx + dz * dz);

        // Recuperar velocidade e dano (ajusta conforme a tua classe HostilMob)
        float moveSpeed = 2.0f; // Ou this.speed / getSpeed()
        int danoAtaque = 5;     // Ou this.damage / getDamage()

        // 2. Comportamento: Perseguir ou Atacar
        if (dist > attackRange) {
            // Move-se na direção do jogador
            float moveX = (dx / dist) * moveSpeed * tpf;
            float moveZ = (dz / dist) * moveSpeed * tpf;

            this.position.x += moveX;
            this.position.z += moveZ;
        } else {

            if (currentCooldown <= 0) {
                System.out.println("Zombie atacou o jogador! Dano: " + danoAtaque);
                player.levarDano(danoAtaque);

                // Reiniciar o cooldown
                currentCooldown = attackCooldown;
            }
        }

        // 3. Atualizar Cooldown
        if (currentCooldown > 0) {
            currentCooldown -= tpf;
        }

        // 4. Gravidade / Ajuste ao Terreno (Igual ao Cão)
        if (world != null) {
            int gridX = (int) Math.floor(this.position.x);
            int gridZ = (int) Math.floor(this.position.z);

            // Encontra o chão (topo do bloco sólido)
            int groundY = world.getTopSolidY(gridX, gridZ);
            if (groundY < 0) groundY = 0;

            // Coloca o mob em cima do bloco (+1.5f para ajustar o modelo)
            this.position.y = groundY + 1.5f;
        }
    }
}
