package com.rotpaddon.heyya.init;

import com.github.standobyte.jojo.action.Action;
import com.github.standobyte.jojo.action.stand.StandEntityAction;
import com.github.standobyte.jojo.entity.stand.StandEntityType;
import com.github.standobyte.jojo.init.power.stand.EntityStandRegistryObject;
import com.github.standobyte.jojo.init.power.stand.ModStandsInit;
import com.github.standobyte.jojo.power.impl.stand.stats.StandStats;
import com.github.standobyte.jojo.power.impl.stand.type.EntityStandType;
import com.github.standobyte.jojo.power.impl.stand.type.StandType;
import com.rotpaddon.heyya.AddonMain;
import com.rotpaddon.heyya.HeyYaConfig;
import com.rotpaddon.heyya.action.HeyYaCalmDown;
import com.rotpaddon.heyya.action.HeyYaDance;
import com.rotpaddon.heyya.action.HeyYaDanceCancel;
import com.rotpaddon.heyya.action.HeyYaMotivation;
import com.rotpaddon.heyya.action.HeyYaOreSense;
import com.rotpaddon.heyya.action.HeyYaThrowThis;
import com.rotpaddon.heyya.action.HeyYaTalk;
import com.rotpaddon.heyya.action.HeyYaWatchBehind;
import com.rotpaddon.heyya.entity.HeyYaEntity;

import net.minecraft.util.text.TranslationTextComponent;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;

public class InitStands {
    @SuppressWarnings("unchecked")
    public static final DeferredRegister<Action<?>> ACTIONS = DeferredRegister.create(
            (Class<Action<?>>) ((Class<?>) Action.class), AddonMain.MOD_ID);
    @SuppressWarnings("unchecked")
    public static final DeferredRegister<StandType<?>> STANDS = DeferredRegister.create(
            (Class<StandType<?>>) ((Class<?>) StandType.class), AddonMain.MOD_ID);

    // ======================================== Hey Ya! ========================================

    // Способность 1: поговорить (случайная фраза из 50 про Майнкрафт), без перезарядки
    public static final RegistryObject<StandEntityAction> HEY_YA_TALK = ACTIONS.register("hey_ya_talk",
            () -> new HeyYaTalk(new StandEntityAction.Builder()
                    .standRecoveryTicks(40)));

    // Способность 2: мотивация (фраза + Скорость I, Спешка I, Сила I на 10 секунд)
    public static final RegistryObject<StandEntityAction> HEY_YA_MOTIVATION = ACTIONS.register("hey_ya_motivation",
            () -> new HeyYaMotivation(new StandEntityAction.Builder()
                    .staminaCost(100)
                    .standRecoveryTicks(100)
                    .cooldown(HeyYaConfig.MOTIVATION_COOLDOWN_SECONDS.get() * 20)));       // перезарядка 30 секунд

    // Способность 3: осторожно сзади (переключатель вкл/выкл), без перезарядки
    public static final RegistryObject<StandEntityAction> HEY_YA_WATCH_BEHIND = ACTIONS.register("hey_ya_watch_behind",
            () -> new HeyYaWatchBehind(new StandEntityAction.Builder()
                    .standRecoveryTicks(20)));

    // Способность 4: ты пропустил это (подсветка руд в радиусе 6 блоков), перезарядка 20 сек
    public static final RegistryObject<StandEntityAction> HEY_YA_ORE_SENSE = ACTIONS.register("hey_ya_ore_sense",
            () -> new HeyYaOreSense(new StandEntityAction.Builder()
                    .staminaCost(50)
                    .standRecoveryTicks(100)
                    .cooldown(HeyYaConfig.ORE_SENSE_COOLDOWN_SECONDS.get() * 20)));       // перезарядка 20 секунд

    // Способность 5 (атакующая, 1-й ряд): "Брось это!" - светящаяся находка в 4-5 блоках от игрока
    public static final RegistryObject<StandEntityAction> HEY_YA_THROW_THIS = ACTIONS.register("hey_ya_throw_this",
            () -> new HeyYaThrowThis(new StandEntityAction.Builder()
                    .staminaCost(150)
                    .standRecoveryTicks(60)
                    .cooldown(HeyYaConfig.THROW_THIS_COOLDOWN_SECONDS.get() * 20)));       // перезарядка 25 секунд

    // Способность 6 (2-й ряд): "Успокойся" - убирает Панику и даёт Уверенность (только при здоровье меньше 50%).
    // Перезарядка 75 сек считается внутри HeyYaCalmDown и стартует только после УДАЧНОГО использования.
    public static final RegistryObject<StandEntityAction> HEY_YA_CALM_DOWN = ACTIONS.register("hey_ya_calm_down",
            () -> new HeyYaCalmDown(new StandEntityAction.Builder()
                    .standRecoveryTicks(40)));

    // Способность 7 (2-й ряд): "Танец" - стенд встаёт на верхнюю грань блока, на который смотрит игрок (над блоком не должно быть
    // другого блока), и танцует (обычный скин; у остальных скинов просто перемещение). Без затрат и перезарядки.
    public static final RegistryObject<StandEntityAction> HEY_YA_DANCE = ACTIONS.register("hey_ya_dance",
            () -> new HeyYaDance(new StandEntityAction.Builder()
                    .standRecoveryTicks(20)));

    // Вариация «Танца» при зажатом Shift: отмена, стенд возвращается на спину
    public static final RegistryObject<StandEntityAction> HEY_YA_DANCE_CANCEL = ACTIONS.register("hey_ya_dance_cancel",
            () -> new HeyYaDanceCancel(new StandEntityAction.Builder()
                    .standRecoveryTicks(10)
                    .shiftVariationOf(HEY_YA_DANCE)));

    public static final EntityStandRegistryObject<EntityStandType<StandStats>, StandEntityType<HeyYaEntity>> STAND_HEY_YA =
            new EntityStandRegistryObject<>("hey_ya",
                    STANDS,
                    () -> new EntityStandType.Builder<StandStats>()
                    .color(0xF5C542)
                    .storyPartName(ModStandsInit.PART_7_NAME)
                    .disableManualControl()     // стендом нельзя управлять дистанционно
                    .leftClickHotbar(
                            HEY_YA_TALK.get(),
                            HEY_YA_MOTIVATION.get(),
                            HEY_YA_THROW_THIS.get()
                            )
                    .rightClickHotbar(
                            HEY_YA_WATCH_BEHIND.get(),
                            HEY_YA_ORE_SENSE.get(),
                            HEY_YA_CALM_DOWN.get(),
                            HEY_YA_DANCE.get()
                            )
                    .defaultStats(StandStats.class, new StandStats.Builder()
                            .tier(1)
                            .power(1)           // E
                            .speed(1)           // E
                            .range(1.5, 7)      // радиус исчезновения стенда - 7 блоков (во время танца - DANCE_MAX_USER_DISTANCE)
                            .durability(12)     // B (выносливость: ранг B при значении 11..13.99)
                            .precision(1)       // E
                            .build())
                    .addOst(InitSounds.HEY_YA_OST)      // музыка при Решимости (только у владельца Hey Ya!)
                    .build(),

                    InitEntities.ENTITIES,
                    () -> new StandEntityType<HeyYaEntity>(HeyYaEntity::new, 0.4F, 0.9F)
                    .summonSound(InitSounds.HEY_YA_SUMMON_SOUND)
                    .unsummonSound(InitSounds.HEY_YA_UNSUMMON_SOUND))
            .withDefaultStandAttributes();
}
