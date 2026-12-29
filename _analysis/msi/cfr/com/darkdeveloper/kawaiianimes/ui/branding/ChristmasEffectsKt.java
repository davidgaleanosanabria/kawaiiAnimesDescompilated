/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalKt
 *  androidx.compose.runtime.ProvidableCompositionLocal
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  kotlinx.coroutines.flow.Flow
 *  org.koin.compose.KoinApplicationKt
 *  org.koin.core.scope.Scope
 */
package com.darkdeveloper.kawaiianimes.ui.branding;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import com.darkdeveloper.kawaiianimes.domain.model.AppSettings;
import com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasEffects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.coroutines.flow.Flow;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0007b\u0002\b\n\u00a2\u0006\u0002\u0010\t\u001a\f\u0010\u000b\u001a\u00020\u0002*\u00020\fH\u0000\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\u00a8\u0006\r\u00b2\u0006\f\u0010\u000e\u001a\u0004\u0018\u00010\fX\u008a\u0084\u0002"}, d2={"LocalChristmasEffects", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasEffects;", "getLocalChristmasEffects", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "rememberChristmasEffects", "season", "", "settingsAvailable", "(ZZLandroidx/compose/runtime/Composer;I)Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasEffects;", "Landroidx/compose/runtime/Composable;", "toChristmasEffects", "Lcom/darkdeveloper/kawaiianimes/domain/model/AppSettings;", "KawaiiAnimesKMP:composeApp", "settings"})
@SourceDebugExtension(value={"SMAP\nChristmasEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChristmasEffects.kt\ncom/darkdeveloper/kawaiianimes/ui/branding/ChristmasEffectsKt\n+ 2 Inject.kt\norg/koin/compose/InjectKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,58:1\n90#2:59\n88#2,4:60\n92#2:67\n1128#3,3:64\n1131#3,3:68\n1047#3,6:71\n85#4:77\n*S KotlinDebug\n*F\n+ 1 ChristmasEffects.kt\ncom/darkdeveloper/kawaiianimes/ui/branding/ChristmasEffectsKt\n*L\n47#1:59\n47#1:60,4\n47#1:67\n47#1:64,3\n47#1:68,3\n48#1:71,6\n49#1:77\n*E\n"})
public final class ChristmasEffectsKt {
    private static final ProvidableCompositionLocal<ChristmasEffects> LocalChristmasEffects = CompositionLocalKt.staticCompositionLocalOf(ChristmasEffectsKt::LocalChristmasEffects$lambda$0);

    public static final ProvidableCompositionLocal<ChristmasEffects> getLocalChristmasEffects() {
        return LocalChristmasEffects;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=414789226, startOffset=1776, endOffset=2202)
    public static final ChristmasEffects rememberChristmasEffects(boolean season2, boolean settingsAvailable, Composer $composer, int $changed) {
        void var2_7;
        ChristmasEffects christmasEffects;
        Object object;
        ChristmasEffects christmasEffects2;
        Object object2;
        void $this$cache$iv;
        Object object3;
        Object value$iv$iv;
        void $this$cache$iv$iv;
        block11: {
            block10: {
                $composer.startReplaceGroup(414789226);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)414789226, (int)0, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.branding.rememberChristmasEffects (ChristmasEffects.kt:44)");
                }
                if (!season2) break block10;
                if (settingsAvailable) break block11;
            }
            ChristmasEffects season2 = ChristmasEffects.Companion.getOff();
            $composer.endReplaceGroup();
            return season2;
        }
        Composer $composer$iv = $composer;
        Scope scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
        Composer composer = $composer$iv;
        boolean invalid$iv$iv22 = $composer$iv.changed(null) | $composer$iv.changed((Object)scope$iv);
        Object it$iv$iv = $this$cache$iv$iv.rememberedValue();
        if (invalid$iv$iv22 || it$iv$iv == Composer.Companion.getEmpty()) {
            value$iv$iv = Scope.get$default((Scope)scope$iv, (KClass)Reflection.getOrCreateKotlinClass(AppSettingsRepository.class), null, null, (int)4, null);
            $this$cache$iv$iv.updateRememberedValue(value$iv$iv);
            object3 = value$iv$iv;
        } else {
            object3 = it$iv$iv;
        }
        value$iv$iv = object3;
        value$iv$iv = object3;
        AppSettingsRepository repository = (AppSettingsRepository)object3;
        Composer invalid$iv$iv22 = $composer;
        boolean invalid$iv = $composer.changed((Object)repository);
        Object it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            void var3_11;
            Flow<AppSettings> value$iv = object2.observeSettings();
            christmasEffects2.updateRememberedValue(value$iv);
            object = var3_11;
        } else {
            object = it$iv;
        }
        Flow flow = (Flow)object;
        object2 = flow;
        object2 = flow;
        State state2 = SnapshotStateKt.collectAsState((Flow)flow, null, null, null, (Composer)$composer, (int)48, (int)6);
        object2 = state2;
        object2 = state2;
        object2 = state2;
        AppSettings appSettings = (AppSettings)state2.getValue();
        if (appSettings != null) {
            object2 = appSettings;
            Intrinsics.checkNotNullParameter((Object)appSettings, (String)"<this>");
            christmasEffects = new ChristmasEffects(((AppSettings)object2).getChristmasEffectsEnabled(), ((AppSettings)object2).getChristmasEffectsEnabled() && ((AppSettings)object2).getChristmasSnowAnimated(), ((AppSettings)object2).getShowBibleVerses());
        } else {
            christmasEffects = ChristmasEffects.Companion.getOff();
        }
        christmasEffects2 = christmasEffects;
        var2_7.endReplaceGroup();
        return christmasEffects2;
    }

    private static ChristmasEffects toChristmasEffects(AppSettings $this$toChristmasEffects) {
        AppSettings appSettings;
        Intrinsics.checkNotNullParameter((Object)$this$toChristmasEffects, (String)"<this>");
        return new ChristmasEffects($this$toChristmasEffects.getChristmasEffectsEnabled(), $this$toChristmasEffects.getChristmasEffectsEnabled() && $this$toChristmasEffects.getChristmasSnowAnimated(), appSettings.getShowBibleVerses());
    }

    private static final AppSettings rememberChristmasEffects$lambda$1(State<AppSettings> $settings$delegate) {
        State<AppSettings> state2 = $settings$delegate;
        return (AppSettings)state2.getValue();
    }

    private static final ChristmasEffects LocalChristmasEffects$lambda$0() {
        return ChristmasEffects.Companion.getOff();
    }
}

