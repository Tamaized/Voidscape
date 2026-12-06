package tamaized.voidscape.entity;

import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.entity.IEntityWithComplexSpawn;
import tamaized.beanification.Autowired;
import tamaized.voidscape.registry.*;
import tamaized.voidscape.registry.item.MaterialItems;

import javax.annotation.Nullable;
import java.util.Objects;

public class CorruptedPawnEntity extends Mob implements IEntityWithComplexSpawn, IEthereal {

	@Autowired
	private static ModEntities entities;

	@Autowired
	private static ModDataAttachments dataAttachments;

	@Autowired
	private static ModDamageSource damageSource;

	@Autowired
	private static MaterialItems materialItems;

	private final ServerBossEvent bossEvent = (ServerBossEvent) (new ServerBossEvent(
		Mth.createInsecureUUID(level().getRandom()),
		getDisplayName(),
		BossEvent.BossBarColor.PURPLE,
		BossEvent.BossBarOverlay.PROGRESS
	)).setDarkenScreen(true);

	@Nullable
	private Entity target;

	private boolean modConflictDetected = false;

	public CorruptedPawnEntity(Level level) {
		this(entities.CORRUPTED_PAWN.get(), level);
	}

	public CorruptedPawnEntity(EntityType<? extends CorruptedPawnEntity> p_i48577_1_, Level p_i48577_2_) {
		super(p_i48577_1_, p_i48577_2_);
		setNoGravity(true);
		noPhysics = true;
	}

	public static AttributeSupplier.Builder createAttributes() {
		return Monster.createMonsterAttributes()
				.add(Attributes.MAX_HEALTH, 20.0D);
	}

	@Override
	public void startSeenByPlayer(ServerPlayer player) {
		super.startSeenByPlayer(player);
		if (player == target)
			this.bossEvent.addPlayer(player);
	}

	@Override
	public void stopSeenByPlayer(ServerPlayer player) {
		super.stopSeenByPlayer(player);
		if (player == target)
			this.bossEvent.removePlayer(player);
	}

	public CorruptedPawnEntity target(Player player) {
		target = player;
		return this;
	}

	@Override
	public void lookAt(Entity entityIn, float maxYawIncrease, float maxPitchIncrease) {
		super.lookAt(entityIn, maxYawIncrease, maxPitchIncrease);
		setYHeadRot(getYRot());
	}

	public boolean shouldRender(@Nullable Player player) {
		return isNoAi() || (player != null && player.equals(target));
	}

	public boolean detectModConflict() {
		if (modConflictDetected)
			return true;
		modConflictDetected = true;
		return false;
	}

	@Override
	public void tick() {
		modConflictDetected = false;
		if (isNoAi()) {
			super.tick();
			return;
		}
		bossEvent.setProgress(this.getHealth() / this.getMaxHealth());
		if (!level().isClientSide() && level() instanceof ServerLevel serverLevel) {
			if (target == null || !target.isAlive()) {
				remove(RemovalReason.DISCARDED);
				return;
			}
			if (!equals(target.getData(dataAttachments.INSANITY).getHunter()))
				remove(RemovalReason.DISCARDED);
			else if (isAlive()) {
				lookAt(EntityAnchorArgument.Anchor.EYES, Objects.requireNonNull(target).position());
				setDeltaMovement(position().subtract(target.position()).normalize().scale(-0.5F));
				if (target.distanceTo(this) <= 0.25F) {
					teleport();
					target.hurtServer(serverLevel, damageSource.getEntityDamageSource(level(), damageSource.VOIDIC, this), 10);
					heal(5F);
				}
			}

		} else if (isAlive() && target != null) {
			target.lookAt(EntityAnchorArgument.Anchor.EYES, getEyePosition());
			lookAt(EntityAnchorArgument.Anchor.EYES, target.position());
			if (target instanceof Player player && tickCount % 5 == 0)
				level().playSound(player, blockPosition(), SoundEvents.GUARDIAN_ATTACK, SoundSource.MASTER, 4F, 0.5F);
		}
		super.tick();
	}

	private void teleport() {
		if (isAlive() && !isNoAi() && target != null) {
			playSound(SoundEvents.ENDERMAN_TELEPORT, 1.0F, 1.0F);
			Vec3 vec = new Vec3(0, 100, 0).xRot(getRandom().nextFloat() * 2F - 1F).yRot(getRandom().nextFloat());
			snapTo(target.getX() + vec.x(), target.getY() + vec.y(), target.getZ() + vec.z(), getYRot(), getXRot());
		}
	}

	@Override
	public void writeSpawnData(RegistryFriendlyByteBuf buffer) {
		buffer.writeVarInt(target == null ? -1 : target.getId());
	}

	@Override
	public void readSpawnData(RegistryFriendlyByteBuf additionalData) {
		target = level().getEntity(additionalData.readVarInt());
	}

	@Override
	public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
		float dmg = source.is(damageSource.VOIDIC) ? amount : amount * 0.1F;
		if (super.hurtServer(level, source, dmg)) {
			teleport();
			return true;
		}
		return false;
	}

	@Override
	protected void tickDeath() {
		super.tickDeath();
		if (!level().isClientSide()) {
			if (deathTime == 1)
				level().playSound(null, this.xo, this.yo, this.zo, SoundEvents.WITHER_DEATH, this.getSoundSource(), 0.5F, 0.25F + random.nextFloat() * 0.5F);
			if (deathTime == 20 && target != null) {
				level().addFreshEntity(new ItemEntity(level(), target.getX(), target.getY(), target.getZ(), new ItemStack(materialItems.TENDRIL.get(), 1 + getRandom().nextInt(4))));
				target.getData(dataAttachments.INSANITY).setParanoia(0);
			}
		}
	}

	@Override
	public ItemStack getItemBySlot(EquipmentSlot equipmentSlotType) {
		return ItemStack.EMPTY;
	}

	@Override
	public void setItemSlot(EquipmentSlot equipmentSlotType, ItemStack itemStack) {

	}

	@Override
	public HumanoidArm getMainArm() {
		return HumanoidArm.RIGHT;
	}

	@Override
	public void knockback(double power, double xd, double zd, DamageSource source, float damage, boolean comesFromEffect) {

	}

	@Override
	public boolean canBeCollidedWith(@org.jspecify.annotations.Nullable Entity other) {
		return false;
	}

	@Override
	public boolean canCollideWith(Entity p_241849_1_) {
		return false;
	}

	@Override
	protected void playStepSound(BlockPos p_20135_, BlockState p_20136_) {

	}

	@Override
	public void checkDespawn() {
	}

}
