package com.fuat.funmod.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class LuckyBlock extends Block {
    public LuckyBlock(Settings settings) {
        super(settings);
    }

    @Override
    public BlockState onBreak(World world, BlockPos pos, BlockState state, PlayerEntity player) {
        if (world instanceof ServerWorld serverWorld && !player.isCreative()) {
            switch (world.getRandom().nextInt(11)) {
                case 0 -> {
                    drop(world, pos, new ItemStack(Items.DIAMOND, 3));
                    player.sendMessage(Text.literal("§bŞanslı gün! 3 elmas kazandın."), true);
                }
                case 1 -> {
                    drop(world, pos, new ItemStack(Items.EMERALD, 8));
                    player.sendMessage(Text.literal("§aZümrüt yağmuru!"), true);
                }
                case 2 -> {
                    EntityType.CREEPER.spawn(serverWorld, pos.up(), SpawnReason.TRIGGERED);
                    player.sendMessage(Text.literal("§cSürpriz! Bir creeper ortaya çıktı."), true);
                }
                case 3 -> {
                    world.createExplosion(null, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5,
                            2.0F, World.ExplosionSourceType.BLOCK);
                    player.sendMessage(Text.literal("§6Şans Bloğu patladı!"), true);
                }
                case 4 -> {
                    player.addStatusEffect(new StatusEffectInstance(StatusEffects.LUCK, 600, 1));
                    player.sendMessage(Text.literal("§dŞans güçlendirmesi kazandın!"), true);
                }
                case 5 -> {
                    drop(world, pos, new ItemStack(Items.GOLDEN_APPLE, 2));
                    player.sendMessage(Text.literal("§6Altın elma ödülü!"), true);
                }
                case 6 -> {
                    drop(world, pos, new ItemStack(Items.IRON_INGOT, 16));
                    player.sendMessage(Text.literal("§fDemir desteği! 16 demir külçesi."), true);
                }
                case 7 -> {
                    for (int i = 0; i < 3; i++) {
                        EntityType.CHICKEN.spawn(serverWorld, pos.up(), SpawnReason.TRIGGERED);
                    }
                    player.sendMessage(Text.literal("§eÜç tavukluk sürpriz!"), true);
                }
                case 8 -> {
                    player.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, 400, 1));
                    player.addStatusEffect(new StatusEffectInstance(StatusEffects.JUMP_BOOST, 400, 1));
                    player.sendMessage(Text.literal("§bRüzgâr gibi hızlısın!"), true);
                }
                case 9 -> {
                    EntityType.LIGHTNING_BOLT.spawn(serverWorld, pos.up(), SpawnReason.TRIGGERED);
                    player.sendMessage(Text.literal("§eYıldırım düştü!"), true);
                }
                default -> {
                    player.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 200, 1));
                    player.addStatusEffect(new StatusEffectInstance(StatusEffects.WEAKNESS, 200, 0));
                    player.sendMessage(Text.literal("§8Şans bu kez senden yana değil..."), true);
                }
            }
        }
        return super.onBreak(world, pos, state, player);
    }

    private static void drop(World world, BlockPos pos, ItemStack stack) {
        world.spawnEntity(new ItemEntity(world, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, stack));
    }
}
