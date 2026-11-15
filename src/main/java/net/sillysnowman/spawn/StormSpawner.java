package net.sillysnowman.spawn;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.AABB;
import net.sillysnowman.entity.SillySnowman;
import net.sillysnowman.registry.ModEntities;

/**
 * Спавнит дурных снеговиков вокруг игроков, пока в Верхнем мире гроза.
 * Биом не проверяется, поэтому они появляются везде. С модом бури (Eternal Blizzard) гроза идёт каждую ночь.
 */
public final class StormSpawner {
    /** Как часто (в тиках) пробовать спавн. 40 тиков = 2 секунды. */
    private static final int INTERVAL = 40;
    /** Сколько дурных снеговиков максимум рядом с одним игроком. */
    private static final int MAX_NEARBY = 6;
    /** Радиус, в котором считаются «рядом». */
    private static final double CAP_RADIUS = 64.0;
    /** Сколько снеговиков за одну волну (от 1 до этого числа). */
    private static final int MAX_PER_WAVE = 2;
    /** Сколько случайных мест пробовать за волну. */
    private static final int ATTEMPTS = 10;
    /** Расстояние от игрока до места спавна (как у ванильных монстров: не ближе 24). */
    private static final double MIN_DISTANCE = 24.0;
    private static final double MAX_DISTANCE = 44.0;

    private StormSpawner() {}

    public static void tick(MinecraftServer server) {
        ServerLevel level = server.overworld();
        if (level == null || !level.isThundering()) {
            return;
        }
        if (level.getGameTime() % INTERVAL != 0) {
            return;
        }
        // Как и ванильные монстры, не появляются на мирном.
        if (level.getDifficulty() == Difficulty.PEACEFUL) {
            return;
        }

        RandomSource random = level.getRandom();
        for (ServerPlayer player : level.players()) {
            if (player.isSpectator() || !player.isAlive()) {
                continue;
            }
            AABB area = player.getBoundingBox().inflate(CAP_RADIUS);
            if (level.getEntitiesOfClass(SillySnowman.class, area).size() >= MAX_NEARBY) {
                continue;
            }

            int toSpawn = 1 + random.nextInt(MAX_PER_WAVE);
            for (int attempt = 0; attempt < ATTEMPTS && toSpawn > 0; attempt++) {
                if (trySpawn(level, player, random)) {
                    toSpawn--;
                }
            }
        }
    }

    private static boolean trySpawn(ServerLevel level, ServerPlayer player, RandomSource random) {
        double angle = random.nextDouble() * Math.PI * 2.0;
        double distance = MIN_DISTANCE + random.nextDouble() * (MAX_DISTANCE - MIN_DISTANCE);
        int x = Mth.floor(player.getX() + Math.cos(angle) * distance);
        int z = Mth.floor(player.getZ() + Math.sin(angle) * distance);
        int y = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z);

        BlockPos pos = new BlockPos(x, y, z);
        BlockPos below = pos.below();

        // Только под открытым небом (там, где гроза), на твёрдой земле, не в воде.
        if (!level.canSeeSky(pos)) {
            return false;
        }
        if (!level.getFluidState(pos).isEmpty() || !level.getFluidState(below).isEmpty()) {
            return false;
        }
        if (!level.getBlockState(below).isFaceSturdy(level, below, Direction.UP)) {
            return false;
        }

        SillySnowman snowman = new SillySnowman(ModEntities.SILLY_SNOWMAN, level);
        snowman.setPos(x + 0.5D, y, z + 0.5D);
        snowman.setYRot(random.nextFloat() * 360.0F);
        if (!level.noCollision(snowman)) {
            return false;
        }
        return level.addFreshEntity(snowman);
    }
}
