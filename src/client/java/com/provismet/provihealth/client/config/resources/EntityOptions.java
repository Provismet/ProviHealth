package com.provismet.provihealth.client.config.resources;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.provismet.provihealth.client.config.ProviHealthClientConfig;
import com.provismet.provihealth.client.hud.ElementRegistry;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalEntityTypeTags;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;
import java.util.Optional;

public class EntityOptions {
    public static final EntityOptions DEFAULT = new EntityOptions(null, null, null, null);

    public static final Codec<EntityOptions> CODEC = RecordCodecBuilder.create(
        instance -> instance.group(
            Identifier.CODEC.optionalFieldOf("border").forGetter(options -> Optional.ofNullable(options.border)),
            Identifier.CODEC.optionalFieldOf("healthbar").forGetter(options -> Optional.ofNullable(options.healthBar)),
            ItemStack.CODEC.optionalFieldOf("icon").forGetter(options -> Optional.ofNullable(options.icon)),
            ExtraCodecs.NON_EMPTY_STRING.optionalFieldOf("hudType").forGetter(options -> Optional.ofNullable(options.hudType).map(Enum::name))
        ).apply(instance, (border, health, icon, hud) -> new EntityOptions(border.orElse(null), health.orElse(null), icon.orElse(null), hud.orElse(null)))
    );

    private final Identifier border;
    private final Identifier healthBar;
    private final ItemStack icon;
    private final ProviHealthClientConfig.HUDType hudType;

    public EntityOptions (Identifier border, Identifier healthBar, ItemStack icon, String hudType) {
        this.border = border;
        this.healthBar = healthBar;
        this.icon = icon;
        if (hudType == null) this.hudType = null;
        else this.hudType = ProviHealthClientConfig.HUDType.valueOf(hudType);
    }

    @NotNull
    public Identifier getBorder (LivingEntity entity) {
        if (this.border == null) return Objects.requireNonNullElse(ElementRegistry.getOrCacheBorder(entity), ElementRegistry.DEFAULT_BORDER);
        if (!ProviHealthClientConfig.useCustomHudPortraits) return ElementRegistry.DEFAULT_BORDER;
        return this.border;
    }

    @NotNull
    public Identifier getHealthBar (LivingEntity entity) {
        if (this.healthBar == null) return Objects.requireNonNullElse(ElementRegistry.getOrCacheHealthBar(entity), ElementRegistry.DEFAULT_BARS);
        return this.healthBar;
    }

    @Nullable
    public ItemStack getIcon (LivingEntity entity) {
        if (this.icon == null) return ElementRegistry.getOrCacheIcon(entity);
        return this.icon;
    }

    @NotNull
    public ProviHealthClientConfig.HUDType getHudType (LivingEntity entity) {
        if (ProviHealthClientConfig.isBlacklisted(entity, ProviHealthClientConfig.BarType.HUD)) return ProviHealthClientConfig.HUDType.NONE;
        if (this.hudType == null) {
            ProviHealthClientConfig.HUDType fromCache = ElementRegistry.getOrCacheHudType(entity);
            if (fromCache != null) return fromCache;

            if (entity.is(ConventionalEntityTypeTags.BOSSES)) return ProviHealthClientConfig.bossHUD;
            else if (entity instanceof Monster) return ProviHealthClientConfig.hostileHUD;
            else if (entity instanceof Player) return ProviHealthClientConfig.playerHUD;
            else return ProviHealthClientConfig.otherHUD;
        }
        return this.hudType;
    }
}
