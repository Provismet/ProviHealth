package com.provismet.provihealth.client.interfaces;

import com.provismet.provihealth.client.util.HealthContainer;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;

import java.util.List;

public interface IMixinLivingEntity {
    HealthContainer provi_Health$getHealthContainer ();
    HealthContainer provi_Health$getMountHealthContainer ();
    List<Holder<MobEffect>> provi_Health$getClientSideStatusEffects ();
}
