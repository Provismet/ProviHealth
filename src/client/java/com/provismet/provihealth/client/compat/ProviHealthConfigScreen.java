package com.provismet.provihealth.client.compat;

import com.provismet.provihealth.client.config.ProviHealthClientConfig;
import com.provismet.provihealth.client.config.ProviHealthClientConfig.DamageParticleType;
import com.provismet.provihealth.client.config.ProviHealthClientConfig.HUDPortraitCompatMode;
import com.provismet.provihealth.client.config.ProviHealthClientConfig.HUDPosition;
import com.provismet.provihealth.client.config.ProviHealthClientConfig.HUDType;
import com.provismet.provihealth.client.config.ProviHealthClientConfig.SeeThroughText;
import com.provismet.provihealth.client.config.ProviHealthClientConfig.VisibilityType;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import java.util.Arrays;
import java.util.List;

public class ProviHealthConfigScreen {
    public static Screen build (Screen parent) {
        ConfigBuilder builder = ConfigBuilder.create();
        builder.setParentScreen(parent);
        builder.setTitle(Component.translatable("title.provihealth.config"));
        builder.setDefaultBackgroundTexture(Identifier.parse("textures/block/deepslate_tiles.png"));

        ConfigEntryBuilder entryBuilder = builder.entryBuilder();

        ConfigCategory hud = builder.getOrCreateCategory(Component.translatable("category.provihealth.hud"));
        ConfigCategory health = builder.getOrCreateCategory(Component.translatable("category.provihealth.health"));
        ConfigCategory particles = builder.getOrCreateCategory(Component.translatable("category.provihealth.particles"));
        ConfigCategory compatibility = builder.getOrCreateCategory(Component.translatable("category.provihealth.compat"));

        hud.addEntry(entryBuilder.startIntField(Component.translatable("entry.provihealth.hudDuration"), ProviHealthClientConfig.maxHealthBarTicks)
            .setDefaultValue(40)
            .setMin(0)
            .setTooltip(Component.translatable("tooltip.provihealth.hudDuration"))
            .setSaveConsumer(newValue -> ProviHealthClientConfig.maxHealthBarTicks = newValue)
            .build()
        );

        hud.addEntry(entryBuilder.startBooleanToggle(Component.translatable("entry.provihealth.showIcon"), ProviHealthClientConfig.showHudIcon)
            .setDefaultValue(true)
            .setSaveConsumer(newValue -> ProviHealthClientConfig.showHudIcon = newValue)
            .build()
        );

        hud.addEntry(entryBuilder.startBooleanToggle(Component.translatable("entry.provihealth.hudPortraits"), ProviHealthClientConfig.useCustomHudPortraits)
            .setDefaultValue(true)
            .setTooltip(Component.translatable("tooltip.provihealth.hudPortraits"))
            .setSaveConsumer(newValue -> ProviHealthClientConfig.useCustomHudPortraits = newValue)
            .build()
        );

        hud.addEntry(entryBuilder.startFloatField(Component.translatable("entry.provihealth.hudGlide"), ProviHealthClientConfig.hudGlide)
            .setDefaultValue(0.5f)
            .setMin(0.01f)
            .setMax(1f)
            .setTooltip(Component.translatable("tooltip.provihealth.glide"))
            .setSaveConsumer(newValue -> ProviHealthClientConfig.hudGlide = newValue)
            .build()
        );

        hud.addEntry(entryBuilder.startEnumSelector(Component.translatable("entry.provihealth.hudOffsetX"), HUDPosition.class, ProviHealthClientConfig.hudPosition)
            .setDefaultValue(HUDPosition.LEFT)
            .setSaveConsumer(newValue -> ProviHealthClientConfig.hudPosition = newValue)
            .build()
        );

        hud.addEntry(entryBuilder.startIntSlider(Component.translatable("entry.provihealth.hudOffsetY"), ProviHealthClientConfig.hudOffsetPercent, 0, 100)
            .setDefaultValue(0)
            .setTooltip(Component.translatable("tooltip.provihealth.hudOffsetY"))
            .setSaveConsumer(newValue -> ProviHealthClientConfig.hudOffsetPercent = newValue)
            .build()
        );

        hud.addEntry(entryBuilder.startBooleanToggle(Component.translatable("entry.provihealth.hudTitles"), ProviHealthClientConfig.hudTitles)
            .setDefaultValue(true)
            .setTooltip(Component.translatable("tooltip.provihealth.hudTitles"))
            .setSaveConsumer(newValue -> ProviHealthClientConfig.hudTitles = newValue)
            .build()
        );

        hud.addEntry(entryBuilder.startBooleanToggle(Component.translatable("entry.provihealth.hudStatuses"), ProviHealthClientConfig.hudStatuses)
            .setDefaultValue(true)
            .setSaveConsumer(newValue -> ProviHealthClientConfig.hudStatuses = newValue)
            .build()
        );

        hud.addEntry(entryBuilder.startBooleanToggle(Component.translatable("entry.provihealth.gradient"), ProviHealthClientConfig.hudGradient)
            .setDefaultValue(false)
            .setTooltip(Component.translatable("tooltip.provihealth.gradient"))
            .setSaveConsumer(newValue -> ProviHealthClientConfig.hudGradient = newValue)
            .build()
        );

        hud.addEntry(entryBuilder.startColorField(Component.translatable("entry.provihealth.barStartColour"), ProviHealthClientConfig.hudStartColour)
            .setDefaultValue(0x00C100)
            .setSaveConsumer(newValue -> ProviHealthClientConfig.hudStartColour = newValue)
            .build()
        );

        hud.addEntry(entryBuilder.startColorField(Component.translatable("entry.provihealth.barEndColour"), ProviHealthClientConfig.hudEndColour)
            .setDefaultValue(0xFF0000)
            .setSaveConsumer(newValue -> ProviHealthClientConfig.hudEndColour = newValue)
            .build()
        );

        hud.addEntry(entryBuilder.startEnumSelector(Component.translatable("entry.provihealth.boss"), HUDType.class, ProviHealthClientConfig.bossHUD)
            .setDefaultValue(HUDType.FULL)
            .setSaveConsumer(newValue -> ProviHealthClientConfig.bossHUD = newValue)
            .build()
        );

        hud.addEntry(entryBuilder.startEnumSelector(Component.translatable("entry.provihealth.hostile"), HUDType.class, ProviHealthClientConfig.hostileHUD)
            .setDefaultValue(HUDType.FULL)
            .setSaveConsumer(newValue -> ProviHealthClientConfig.hostileHUD = newValue)
            .build()
        );

        hud.addEntry(entryBuilder.startEnumSelector(Component.translatable("entry.provihealth.player"), HUDType.class, ProviHealthClientConfig.playerHUD)
            .setDefaultValue(HUDType.FULL)
            .setSaveConsumer(newValue -> ProviHealthClientConfig.playerHUD = newValue)
            .build()
        );

        hud.addEntry(entryBuilder.startEnumSelector(Component.translatable("entry.provihealth.other"), HUDType.class, ProviHealthClientConfig.otherHUD)
            .setDefaultValue(HUDType.FULL)
            .setSaveConsumer(newValue -> ProviHealthClientConfig.otherHUD = newValue)
            .build()
        );

        hud.addEntry(entryBuilder.startStrList(Component.translatable("entry.provihealth.blacklist"), ProviHealthClientConfig.blacklistHUD)
            .setDefaultValue(List.of("minecraft:armor_stand"))
            .setSaveConsumer(newValue -> ProviHealthClientConfig.blacklistHUD = newValue)
            .build()
        );

        health.addEntry(entryBuilder.startBooleanToggle(Component.translatable("entry.provihealth.overrideLabels"), ProviHealthClientConfig.overrideLabels)
            .setDefaultValue(false)
            .setSaveConsumer(newValue -> ProviHealthClientConfig.overrideLabels = newValue)
            .setTooltip(Component.translatable("tooltip.provihealth.overrideLabels"))
            .build()
        );

        health.addEntry(entryBuilder.startBooleanToggle(Component.translatable("entry.provihealth.worldText"), ProviHealthClientConfig.showTextInWorld)
            .setDefaultValue(true)
            .setSaveConsumer(newValue -> ProviHealthClientConfig.showTextInWorld = newValue)
            .build()
        );

        health.addEntry(entryBuilder.startBooleanToggle(Component.translatable("entry.provihealth.worldShadows"), ProviHealthClientConfig.worldShadows)
            .setDefaultValue(true)
            .setSaveConsumer(newValue -> ProviHealthClientConfig.worldShadows = newValue)
            .build()
        );

        health.addEntry(entryBuilder.startFloatField(Component.translatable("entry.provihealth.maxDistance"), ProviHealthClientConfig.maxRenderDistance)
            .setMin(0f)
            .setDefaultValue(24f)
            .setTooltip(Component.translatable("tooltip.provihealth.maxDistance"))
            .setSaveConsumer(newValue -> ProviHealthClientConfig.maxRenderDistance = newValue)
            .build()
        );

        health.addEntry(entryBuilder.startFloatField(Component.translatable("entry.provihealth.barScale"), ProviHealthClientConfig.worldHealthBarScale)
            .setMin(0.01f)
            .setMax(3f)
            .setDefaultValue(1.5f)
            .setSaveConsumer(newValue -> ProviHealthClientConfig.worldHealthBarScale = newValue)
            .build()
        );

        health.addEntry(entryBuilder.startFloatField(Component.translatable("entry.provihealth.worldOffsetY"), ProviHealthClientConfig.worldOffsetY)
            .setDefaultValue(0f)
            .setSaveConsumer(newValue -> ProviHealthClientConfig.worldOffsetY = newValue)
            .build()
        );

        health.addEntry(entryBuilder.startBooleanToggle(Component.translatable("entry.provihealth.worldTitles"), ProviHealthClientConfig.worldTitles)
            .setDefaultValue(true)
            .setTooltip(Component.translatable("tooltip.provihealth.worldTitles"))
            .setSaveConsumer(newValue -> ProviHealthClientConfig.worldTitles = newValue)
            .build()
        );

        health.addEntry(entryBuilder.startBooleanToggle(Component.translatable("entry.provihealth.tintBackground"), ProviHealthClientConfig.tintBackground)
            .setDefaultValue(false)
            .setTooltip(Component.translatable("tooltip.provihealth.tintBackground"))
            .setSaveConsumer(newValue -> ProviHealthClientConfig.tintBackground = newValue)
            .build()
        );

        health.addEntry(entryBuilder.startBooleanToggle(Component.translatable("entry.provihealth.teamColours"), ProviHealthClientConfig.useTeamColours)
            .setDefaultValue(false)
            .setTooltip(Component.translatable("tooltip.provihealth.teamColours"))
            .setSaveConsumer(newValue -> ProviHealthClientConfig.useTeamColours = newValue)
            .build()
        );

        health.addEntry(entryBuilder.startBooleanToggle(Component.translatable("entry.provihealth.gradient"), ProviHealthClientConfig.worldGradient)
            .setDefaultValue(false)
            .setTooltip(Component.translatable("tooltip.provihealth.gradient"))
            .setSaveConsumer(newValue -> ProviHealthClientConfig.worldGradient = newValue)
            .build()
        );

        health.addEntry(entryBuilder.startColorField(Component.translatable("entry.provihealth.barStartColour"), ProviHealthClientConfig.worldStartColour)
            .setDefaultValue(0x00C100)
            .setSaveConsumer(newValue -> ProviHealthClientConfig.worldStartColour = newValue)
            .build()
        );

        health.addEntry(entryBuilder.startColorField(Component.translatable("entry.provihealth.barEndColour"), ProviHealthClientConfig.worldEndColour)
            .setDefaultValue(0xFF0000)
            .setSaveConsumer(newValue -> ProviHealthClientConfig.worldEndColour = newValue)
            .build()
        );

        health.addEntry(entryBuilder.startSubCategory(Component.translatable("subcategory.provihealth.boss"), Arrays.asList(
                entryBuilder.startEnumSelector(Component.translatable("entry.provihealth.healthBar"), VisibilityType.class, ProviHealthClientConfig.bosses)
                    .setDefaultValue(VisibilityType.ALWAYS_HIDE)
                    .setSaveConsumer(newValue -> ProviHealthClientConfig.bosses = newValue)
                    .build(),
                entryBuilder.startBooleanToggle(Component.translatable("entry.provihealth.targetOverride"), ProviHealthClientConfig.bossesVisibilityOverride)
                    .setDefaultValue(false)
                    .setTooltip(Component.translatable("tooltip.provihealth.targetOverride"))
                    .setSaveConsumer(newValue -> ProviHealthClientConfig.bossesVisibilityOverride = newValue)
                    .build()
            ))
            .build()
        );

        health.addEntry(entryBuilder.startSubCategory(Component.translatable("subcategory.provihealth.hostile"), Arrays.asList(
                entryBuilder.startEnumSelector(Component.translatable("entry.provihealth.healthBar"), VisibilityType.class, ProviHealthClientConfig.hostile)
                    .setDefaultValue(VisibilityType.ALWAYS_SHOW)
                    .setSaveConsumer(newValue -> ProviHealthClientConfig.hostile = newValue)
                    .build(),
                entryBuilder.startBooleanToggle(Component.translatable("entry.provihealth.targetOverride"), ProviHealthClientConfig.hostileVisibilityOverride)
                    .setDefaultValue(true)
                    .setTooltip(Component.translatable("tooltip.provihealth.targetOverride"))
                    .setSaveConsumer(newValue -> ProviHealthClientConfig.hostileVisibilityOverride = newValue)
                    .build()
            ))
            .build()
        );

        health.addEntry(entryBuilder.startSubCategory(Component.translatable("subcategory.provihealth.player"), Arrays.asList(
                entryBuilder.startEnumSelector(Component.translatable("entry.provihealth.healthBar"), VisibilityType.class, ProviHealthClientConfig.players)
                    .setDefaultValue(VisibilityType.HIDE_IF_FULL)
                    .setSaveConsumer(newValue -> ProviHealthClientConfig.players = newValue)
                    .build(),
                entryBuilder.startBooleanToggle(Component.translatable("entry.provihealth.targetOverride"), ProviHealthClientConfig.playersVisibilityOverride)
                    .setDefaultValue(true)
                    .setTooltip(Component.translatable("tooltip.provihealth.targetOverride"))
                    .setSaveConsumer(newValue -> ProviHealthClientConfig.playersVisibilityOverride = newValue)
                    .build()
            ))
            .build()
        );

        health.addEntry(entryBuilder.startSubCategory(Component.translatable("subcategory.provihealth.other"), Arrays.asList(
                entryBuilder.startEnumSelector(Component.translatable("entry.provihealth.healthBar"), VisibilityType.class, ProviHealthClientConfig.others)
                    .setDefaultValue(VisibilityType.HIDE_IF_FULL)
                    .setSaveConsumer(newValue -> ProviHealthClientConfig.others = newValue)
                    .build(),
                entryBuilder.startBooleanToggle(Component.translatable("entry.provihealth.targetOverride"), ProviHealthClientConfig.othersVisibilityOverride)
                    .setDefaultValue(true)
                    .setTooltip(Component.translatable("tooltip.provihealth.targetOverride"))
                    .setSaveConsumer(newValue -> ProviHealthClientConfig.othersVisibilityOverride = newValue)
                    .build()
            ))
            .build()
        );

        health.addEntry(entryBuilder.startStrList(Component.translatable("entry.provihealth.blacklist"), ProviHealthClientConfig.blacklist)
            .setDefaultValue(List.of("minecraft:armor_stand"))
            .setSaveConsumer(newValue -> ProviHealthClientConfig.blacklist = newValue)
            .build()
        );

        particles.addEntry(entryBuilder.startBooleanToggle(Component.translatable("entry.provihealth.damageParticles"), ProviHealthClientConfig.spawnDamageParticles)
            .setDefaultValue(true)
            .setSaveConsumer(newValue -> ProviHealthClientConfig.spawnDamageParticles = newValue)
            .build()
        );

        particles.addEntry(entryBuilder.startBooleanToggle(Component.translatable("entry.provihealth.healingParticles"), ProviHealthClientConfig.spawnHealingParticles)
            .setDefaultValue(false)
            .setSaveConsumer(newValue -> ProviHealthClientConfig.spawnHealingParticles = newValue)
            .build()
        );

        particles.addEntry(entryBuilder.startEnumSelector(Component.translatable("entry.provihealth.particleType"), DamageParticleType.class, ProviHealthClientConfig.particleType)
            .setDefaultValue(DamageParticleType.RISING)
            .setSaveConsumer(newValue -> ProviHealthClientConfig.particleType = newValue)
            .build()
        );

        particles.addEntry(entryBuilder.startColorField(Component.translatable("entry.provihealth.damageColour"), ProviHealthClientConfig.damageColour)
            .setDefaultValue(0xFF0000)
            .setSaveConsumer(newValue -> ProviHealthClientConfig.damageColour = newValue)
            .build()
        );

        particles.addEntry(entryBuilder.startFloatField(Component.translatable("entry.provihealth.damageAlpha"), ProviHealthClientConfig.damageAlpha)
            .setDefaultValue(1f)
            .setMin(0f)
            .setMax(1f)
            .setSaveConsumer(newValue -> ProviHealthClientConfig.damageAlpha = newValue)
            .build()
        );

        particles.addEntry(entryBuilder.startColorField(Component.translatable("entry.provihealth.healingColour"), ProviHealthClientConfig.healingColour)
            .setDefaultValue(0x00FF00)
            .setSaveConsumer(newValue -> ProviHealthClientConfig.healingColour = newValue)
            .build()
        );

        particles.addEntry(entryBuilder.startFloatField(Component.translatable("entry.provihealth.healingAlpha"), ProviHealthClientConfig.healingAlpha)
            .setDefaultValue(1f)
            .setMin(0f)
            .setMax(1f)
            .setSaveConsumer(newValue -> ProviHealthClientConfig.healingAlpha = newValue)
            .build()
        );

        particles.addEntry(entryBuilder.startAlphaColorField(Component.translatable("entry.provihealth.damageParticleTextColour"), ProviHealthClientConfig.damageParticleTextColour)
            .setDefaultValue(0xFFFFFFFF)
            .setSaveConsumer(newValue -> ProviHealthClientConfig.damageParticleTextColour = newValue)
            .build()
        );

        particles.addEntry(entryBuilder.startAlphaColorField(Component.translatable("entry.provihealth.healingParticleTextColour"), ProviHealthClientConfig.healingParticleTextColour)
            .setDefaultValue(0xFFFFFFFF)
            .setSaveConsumer(newValue -> ProviHealthClientConfig.healingParticleTextColour = newValue)
            .build()
        );

        particles.addEntry(entryBuilder.startBooleanToggle(Component.translatable("entry.provihealth.particleTextShadow"), ProviHealthClientConfig.particleTextShadow)
            .setDefaultValue(true)
            .setSaveConsumer(newValue -> ProviHealthClientConfig.particleTextShadow = newValue)
            .build()
        );

        particles.addEntry(entryBuilder.startFloatField(Component.translatable("entry.provihealth.particleScale"), ProviHealthClientConfig.particleScale)
            .setDefaultValue(0.25f)
            .setMin(0.01f)
            .setSaveConsumer(newValue -> ProviHealthClientConfig.particleScale = newValue)
            .build()
        );

        particles.addEntry(entryBuilder.startFloatField(Component.translatable("entry.provihealth.maxParticleDistance"), ProviHealthClientConfig.maxParticleDistance)
            .setDefaultValue(16f)
            .setMin(0f)
            .setSaveConsumer(newValue -> ProviHealthClientConfig.maxParticleDistance = newValue)
            .build()
        );

        compatibility.addEntry(entryBuilder.startEnumSelector(Component.translatable("entry.provihealth.compatText"), SeeThroughText.class, ProviHealthClientConfig.seeThroughTextType)
            .setDefaultValue(SeeThroughText.STANDARD)
            .setTooltip(Component.translatable("tooltip.provihealth.compatText"))
            .setSaveConsumer(newValue -> ProviHealthClientConfig.seeThroughTextType = newValue)
            .build()
        );

        /*
        compatibility.addEntry(entryBuilder.startBooleanToggle(Text.translatable("entry.provihealth.compatWorld"), Options.compatInWorld)
            .setDefaultValue(false)
            .setTooltip(Text.translatable("tooltip.provihealth.compatWorld"))
            .setSaveConsumer(newValue -> Options.compatInWorld = newValue)
            .build()
        );
         */

        compatibility.addEntry(entryBuilder.startEnumSelector(Component.translatable("entry.provihealth.compatHud"), HUDPortraitCompatMode.class, ProviHealthClientConfig.HUDCompat)
            .setDefaultValue(HUDPortraitCompatMode.STANDARD)
            .setSaveConsumer(newValue -> ProviHealthClientConfig.HUDCompat = newValue)
            .build()
        );

        builder.setSavingRunnable(ProviHealthClientConfig::save);
        return builder.build();
    }
}
