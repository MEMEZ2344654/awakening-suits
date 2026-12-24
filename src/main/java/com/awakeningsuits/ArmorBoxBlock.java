package com.awakeningsuits;

import java.util.List;
import java.util.function.Supplier;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

/** When placed, the box vanishes and an armor stand wearing the full set appears, facing the player. */
public class ArmorBoxBlock extends Block {
    private final String setId;

    public ArmorBoxBlock(BlockBehaviour.Properties props, String setId) {
        super(props);
        this.setId = setId;
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
        super.setPlacedBy(level, pos, state, placer, stack);
        if (!(level instanceof ServerLevel server)) return;
        server.removeBlock(pos, false);

        ArmorStand stand = new ArmorStand(server, pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5);
        float yaw = placer != null ? placer.getYRot() + 180.0F : 0.0F;   // face the player
        stand.setYRot(yaw);
        stand.yRotO = yaw;
        stand.setShowArms(true);
        List<Supplier<Item>> pieces = ModItems.PIECES.get(setId);
        stand.setItemSlot(EquipmentSlot.HEAD, new ItemStack(pieces.get(0).get()));
        stand.setItemSlot(EquipmentSlot.CHEST, new ItemStack(pieces.get(1).get()));
        stand.setItemSlot(EquipmentSlot.LEGS, new ItemStack(pieces.get(2).get()));
        stand.setItemSlot(EquipmentSlot.FEET, new ItemStack(pieces.get(3).get()));
        server.addFreshEntity(stand);
        server.playSound(null, pos, SoundEvents.ARMOR_EQUIP_NETHERITE.value(), SoundSource.BLOCKS, 1.0F, 1.0F);
    }
}
