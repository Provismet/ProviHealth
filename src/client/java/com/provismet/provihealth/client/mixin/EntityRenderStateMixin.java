package com.provismet.provihealth.client.mixin;

import com.provismet.provihealth.client.interfaces.IMixinEntityRenderState;
import com.provismet.provihealth.client.util.HealthContainer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import java.util.List;

@Mixin(EntityRenderState.class)
public abstract class EntityRenderStateMixin implements IMixinEntityRenderState {
    @Unique
    private boolean shouldRenderHealth;

    @Unique
    private HealthContainer healthContainer;

    @Unique
    private HealthContainer mountHealthContainer;

    @Unique
    private boolean isLiving;

    @Unique
    private List<Component> titles = List.of();

    @Unique
    private boolean shouldRenderLabel;

    @Unique
    private Component healthBarLabel;

    @Unique
    private Integer teamColour = null;

    @Override
    public void provi_Health$setShouldRenderHealth (boolean value) {
        this.shouldRenderHealth = value;
    }

    @Override
    public void provi_Health$setHealth (HealthContainer container) {
        this.healthContainer = container;
    }

    @Override
    public void provi_Health$setMountHealth (HealthContainer container) {
        this.mountHealthContainer = container;
    }

    @Override
    public void provi_Health$setIsLiving (boolean value) {
        this.isLiving = true;
    }

    @Override
    public void provi_Health$setTitles (List<Component> titles) {
        this.titles = titles;
    }

    @Override
    public void provi_Health$setShouldRenderLabel (boolean value) {
        this.shouldRenderLabel = value;
    }

    @Override
    public void provi_Health$setLabel (Component label) {
        this.healthBarLabel = label.copy();
    }

    @Override
    public void provi_Health$setTeamColour (Integer colour) {
        this.teamColour = colour;
    }

    @Override
    public boolean provi_Health$shouldRenderHealth () {
        return this.shouldRenderHealth;
    }

    @Override
    public HealthContainer provi_Health$getHealth () {
        return this.healthContainer;
    }

    @Override
    public HealthContainer provi_Health$getMountHealth () {
        return this.mountHealthContainer;
    }

    @Override
    public boolean provi_Health$isLiving () {
        return this.isLiving;
    }

    @Override
    public List<Component> provi_Health$getTitles () {
        return this.titles;
    }

    @Override
    public boolean provi_Health$shouldRenderLabel () {
        return this.shouldRenderLabel;
    }

    @Override
    public Component provi_Health$getLabel () {
        return this.healthBarLabel;
    }

    @Override
    @Nullable
    public Integer provi_Health$getTeamColour () {
        return this.teamColour;
    }
}
