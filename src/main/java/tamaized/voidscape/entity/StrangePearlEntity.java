package tamaized.voidscape.entity;

import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.entity.projectile.hurtingprojectile.AbstractHurtingProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import tamaized.beanification.Autowired;
import tamaized.voidscape.registry.ModDamageSource;
import tamaized.voidscape.registry.ModEntities;
import tamaized.voidscape.registry.item.MaterialItems;

public class StrangePearlEntity extends AbstractHurtingProjectile implements ItemSupplier {

	@Autowired
	private static ModEntities entities;

	@Autowired
	private static MaterialItems materialItems;

	@Autowired
	private static ModDamageSource damageSource;

	private float damage = 0F;
	private ItemStack stack = new ItemStack(getDefaultItem());

	public StrangePearlEntity(EntityType<? extends StrangePearlEntity> pEntityType, Level pLevel) {
		super(pEntityType, pLevel);
	}

	public StrangePearlEntity(Level pLevel, LivingEntity pShooter) {
		this(pLevel, pShooter, Vec3.ZERO);
	}

	public StrangePearlEntity(Level pLevel, LivingEntity pShooter, Vec3 dir) {
		super(entities.STRANGE_PEARL.get(), pShooter, dir, pLevel);
		setPos(pShooter.getEyePosition());
	}

	@Override
	protected boolean shouldBurn() {
		return false;
	}

	@Override
	protected ParticleOptions getTrailParticle() {
		return ParticleTypes.WITCH;
	}

	public StrangePearlEntity setDamage(float damage) {
		this.damage = damage;
		return this;
	}

	protected Item getDefaultItem() {
		return materialItems.STRANGE_PEARL.get();
	}

	@Override
	public ItemStack getItem() {
		return stack;
	}

	public void setItem(Item item) {
		stack = new ItemStack(item);
	}

	private ParticleOptions getParticle() {
		return new ItemParticleOption(ParticleTypes.ITEM, ItemStackTemplate.fromNonEmptyStack(getItem()));
	}

	@Override
	public void handleEntityEvent(byte pId) {
		if (pId == 3) {
			ParticleOptions particleoptions = this.getParticle();

			for(int i = 0; i < 8; ++i) {
				this.level().addParticle(particleoptions, this.getRandomX(0.25D), this.getY() + random.nextFloat() * 0.25F, this.getRandomZ(0.25D), 0.0D, 0.0D, 0.0D);
			}
		}

	}

	@Override
	protected double getDefaultGravity() {
		return 0.03F;
	}

	@Override
	protected float getInertia() {
		return 1F;
	}

	@Override
	public void tick() {
		super.tick();
		if (!isNoGravity())
			setDeltaMovement(getDeltaMovement().x(), getDeltaMovement().y() - getGravity(), getDeltaMovement().z());
	}

	@Override
	protected boolean canHitEntity(Entity entity) {
		return (!(getOwner() instanceof NullServantEntity) && entity instanceof NullServantEntity) || super.canHitEntity(entity);
	}

	@Override
	protected void onHitEntity(EntityHitResult pResult) {
		super.onHitEntity(pResult);
		if (level() instanceof ServerLevel serverLevel)
			pResult.getEntity().hurtServer(serverLevel, damageSource.getIndirectEntityDamageSource(level(), damageSource.VOIDIC, this, getOwner()), damage);
		if (pResult.getEntity() instanceof EndCrystal && getItem().is(materialItems.STRANGE_PEARL.get())) {
			this.level().addFreshEntity(new ItemEntity(this.level(), this.getX(), this.getY(), this.getZ(), new ItemStack(materialItems.ASTRAL_SHARDS.get())));
		}
	}

	@Override
	protected void onHit(HitResult pResult) {
		super.onHit(pResult);
		if (!this.level().isClientSide()) {
			this.level().broadcastEntityEvent(this, (byte)3);
			this.discard();
			SoundEvents.AMETHYST_CLUSTER.breakSound().ifPresent(this::playSound);
		}
	}
}
