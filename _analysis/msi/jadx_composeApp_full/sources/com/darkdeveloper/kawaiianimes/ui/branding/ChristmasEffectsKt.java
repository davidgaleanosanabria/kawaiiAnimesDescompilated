package com.darkdeveloper.kawaiianimes.ui.branding;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import com.darkdeveloper.kawaiianimes.domain.model.AppSettings;
import com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: ChristmasEffects.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/branding/ChristmasEffectsKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0007b\u0002\b\n¢\u0006\u0002\u0010\t\u001a\f\u0010\u000b\u001a\u00020\u0002*\u00020\fH\u0000\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\r²\u0006\f\u0010\u000e\u001a\u0004\u0018\u00010\fX\u008a\u0084\u0002"}, d2 = {"LocalChristmasEffects", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasEffects;", "getLocalChristmasEffects", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "rememberChristmasEffects", "season", "", "settingsAvailable", "(ZZLandroidx/compose/runtime/Composer;I)Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasEffects;", "Landroidx/compose/runtime/Composable;", "toChristmasEffects", "Lcom/darkdeveloper/kawaiianimes/domain/model/AppSettings;", "KawaiiAnimesKMP:composeApp", "settings"})
@SourceDebugExtension({"SMAP\nChristmasEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChristmasEffects.kt\ncom/darkdeveloper/kawaiianimes/ui/branding/ChristmasEffectsKt\n+ 2 Inject.kt\norg/koin/compose/InjectKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,58:1\n90#2:59\n88#2,4:60\n92#2:67\n1128#3,3:64\n1131#3,3:68\n1047#3,6:71\n85#4:77\n*S KotlinDebug\n*F\n+ 1 ChristmasEffects.kt\ncom/darkdeveloper/kawaiianimes/ui/branding/ChristmasEffectsKt\n*L\n47#1:59\n47#1:60,4\n47#1:67\n47#1:64,3\n47#1:68,3\n48#1:71,6\n49#1:77\n*E\n"})
public final class ChristmasEffectsKt {
    private static final ProvidableCompositionLocal<ChristmasEffects> LocalChristmasEffects = CompositionLocalKt.staticCompositionLocalOf(ChristmasEffectsKt::LocalChristmasEffects$lambda$0);

    public static final ProvidableCompositionLocal<ChristmasEffects> getLocalChristmasEffects() {
        return LocalChristmasEffects;
    }

    private static final ChristmasEffects LocalChristmasEffects$lambda$0() {
        ChristmasEffects.Companion companion = ChristmasEffects.INSTANCE;
        return ChristmasEffects.Companion.getOff();
    }

    private static final AppSettings rememberChristmasEffects$lambda$1(State<AppSettings> state) {
        return (AppSettings) state.getValue();
    }

    private static ChristmasEffects toChristmasEffects(AppSettings $this$toChristmasEffects) {
        Intrinsics.checkNotNullParameter($this$toChristmasEffects, "<this>");
        return new ChristmasEffects($this$toChristmasEffects.getChristmasEffectsEnabled(), $this$toChristmasEffects.getChristmasEffectsEnabled() && $this$toChristmasEffects.getChristmasSnowAnimated(), $this$toChristmasEffects.getShowBibleVerses());
    }

    @FunctionKeyMeta(key = 414789226, startOffset = 1776, endOffset = 2202)
    @Composable
    public static final ChristmasEffects rememberChristmasEffects(boolean season, boolean settingsAvailable, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        ChristmasEffects off;
        $composer.startReplaceGroup(414789226);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(414789226, 0, -1, "com.darkdeveloper.kawaiianimes.ui.branding.rememberChristmasEffects (ChristmasEffects.kt:44)");
        }
        if (!season || !settingsAvailable) {
            ChristmasEffects.Companion companion = ChristmasEffects.INSTANCE;
            ChristmasEffects off2 = ChristmasEffects.Companion.getOff();
            $composer.endReplaceGroup();
            return off2;
        }
        Scope scope$iv = KoinApplicationKt.currentKoinScope($composer, 0);
        boolean invalid$iv$iv = $composer.changed((Object) null) | $composer.changed(scope$iv);
        Object it$iv$iv = $composer.rememberedValue();
        if (invalid$iv$iv || it$iv$iv == Composer.Companion.getEmpty()) {
            Object value$iv$iv = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(AppSettingsRepository.class), (Qualifier) null, (Function0) null, 4, (Object) null);
            $composer.updateRememberedValue(value$iv$iv);
            obj = value$iv$iv;
        } else {
            obj = it$iv$iv;
        }
        AppSettingsRepository repository = (AppSettingsRepository) obj;
        boolean invalid$iv = $composer.changed(repository);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = repository.observeSettings();
            $composer.updateRememberedValue(value$iv);
            obj2 = value$iv;
        } else {
            obj2 = it$iv;
        }
        AppSettings appSettings = (AppSettings) SnapshotStateKt.collectAsState((Flow) obj2, (Object) null, (CoroutineContext) null, (SnapshotMutationPolicy) null, $composer, 48, 6).getValue();
        if (appSettings != null) {
            Intrinsics.checkNotNullParameter(appSettings, "<this>");
            off = new ChristmasEffects(appSettings.getChristmasEffectsEnabled(), appSettings.getChristmasEffectsEnabled() && appSettings.getChristmasSnowAnimated(), appSettings.getShowBibleVerses());
        } else {
            ChristmasEffects.Companion companion2 = ChristmasEffects.INSTANCE;
            off = ChristmasEffects.Companion.getOff();
        }
        ChristmasEffects christmasEffects = off;
        $composer.endReplaceGroup();
        return christmasEffects;
    }
}
