package com.provismet.provihealth.client.util;

import com.provismet.provihealth.client.config.ProviHealthClientConfig;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.Nullable;

public interface HealthCalculator {
    @Nullable
    static HealthContainer getRecursiveMountHealth (Entity rider, @Nullable ProviHealthClientConfig.BarType barType) {
        if (!rider.isPassenger()) return null;

        float vehicleHealthDeep = 0f;
        float vehicleMaxHealthDeep = 0f;

        Entity currentMount = rider.getVehicle();
        while (currentMount != null) {
            if (currentMount instanceof LivingEntity currentLiving && !ProviHealthClientConfig.isBlacklisted(currentMount, barType)) {
                vehicleHealthDeep += currentLiving.getHealth();
                vehicleMaxHealthDeep += currentLiving.getMaxHealth();
            }
            currentMount = currentMount.getVehicle();
        }

        if (vehicleMaxHealthDeep == 0f) return null;
        return new HealthContainer(vehicleHealthDeep, vehicleMaxHealthDeep);
    }
}
