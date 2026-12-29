/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.settings;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0087\u0002\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0003\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010\u0012\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u001d\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u001d\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u001d\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0018\u00ca\u0001\f\b'\u0012\b\b(\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006&"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingsCommands;", "", "autoPlay", "Lkotlin/Function1;", "", "", "countdown", "countdownDuration", "", "preferredServer", "", "preferredLanguage", "doh", "dnsProvider", "cacheLimit", "askClearEpisodes", "Lkotlin/Function0;", "askClearImages", "christmasEffects", "christmasSnowAnimated", "showBibleVerses", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "getAutoPlay", "()Lkotlin/jvm/functions/Function1;", "getCountdown", "getCountdownDuration", "getPreferredServer", "getPreferredLanguage", "getDoh", "getDnsProvider", "getCacheLimit", "getAskClearEpisodes", "()Lkotlin/jvm/functions/Function0;", "getAskClearImages", "getChristmasEffects", "getChristmasSnowAnimated", "getShowBibleVerses", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class SettingsCommands {
    private final Function1<Boolean, Unit> autoPlay;
    private final Function1<Boolean, Unit> countdown;
    private final Function1<Integer, Unit> countdownDuration;
    private final Function1<String, Unit> preferredServer;
    private final Function1<String, Unit> preferredLanguage;
    private final Function1<Boolean, Unit> doh;
    private final Function1<String, Unit> dnsProvider;
    private final Function1<Integer, Unit> cacheLimit;
    private final Function0<Unit> askClearEpisodes;
    private final Function0<Unit> askClearImages;
    private final Function1<Boolean, Unit> christmasEffects;
    private final Function1<Boolean, Unit> christmasSnowAnimated;
    private final Function1<Boolean, Unit> showBibleVerses;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public SettingsCommands(Function1<? super Boolean, Unit> autoPlay, Function1<? super Boolean, Unit> countdown, Function1<? super Integer, Unit> countdownDuration, Function1<? super String, Unit> preferredServer, Function1<? super String, Unit> preferredLanguage, Function1<? super Boolean, Unit> doh, Function1<? super String, Unit> dnsProvider, Function1<? super Integer, Unit> cacheLimit, Function0<Unit> askClearEpisodes, Function0<Unit> askClearImages, Function1<? super Boolean, Unit> christmasEffects, Function1<? super Boolean, Unit> christmasSnowAnimated, Function1<? super Boolean, Unit> showBibleVerses) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(autoPlay, (String)"autoPlay");
        Intrinsics.checkNotNullParameter(countdown, (String)"countdown");
        Intrinsics.checkNotNullParameter(countdownDuration, (String)"countdownDuration");
        Intrinsics.checkNotNullParameter(preferredServer, (String)"preferredServer");
        Intrinsics.checkNotNullParameter(preferredLanguage, (String)"preferredLanguage");
        Intrinsics.checkNotNullParameter(doh, (String)"doh");
        Intrinsics.checkNotNullParameter(dnsProvider, (String)"dnsProvider");
        Intrinsics.checkNotNullParameter(cacheLimit, (String)"cacheLimit");
        Intrinsics.checkNotNullParameter(askClearEpisodes, (String)"askClearEpisodes");
        Intrinsics.checkNotNullParameter(askClearImages, (String)"askClearImages");
        Intrinsics.checkNotNullParameter(christmasEffects, (String)"christmasEffects");
        Intrinsics.checkNotNullParameter(christmasSnowAnimated, (String)"christmasSnowAnimated");
        Intrinsics.checkNotNullParameter(showBibleVerses, (String)"showBibleVerses");
        this.autoPlay = var1_1;
        this.countdown = var2_2;
        this.countdownDuration = var3_3;
        this.preferredServer = preferredServer;
        this.preferredLanguage = preferredLanguage;
        this.doh = doh;
        this.dnsProvider = dnsProvider;
        this.cacheLimit = cacheLimit;
        this.askClearEpisodes = askClearEpisodes;
        this.askClearImages = askClearImages;
        this.christmasEffects = christmasEffects;
        this.christmasSnowAnimated = christmasSnowAnimated;
        this.showBibleVerses = showBibleVerses;
    }

    private /* synthetic */ SettingsCommands(Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, Function1 function16, Function1 function17, Function1 function18, Function0 function0, Function0 function02, Function1 function19, Function1 function110, Function1 function111, int n) {
        if ((n & 0x10) != 0) {
            function15 = SettingsCommands::_init_$lambda$0;
        }
        if ((n & 0x400) != 0) {
            function19 = SettingsCommands::_init_$lambda$1;
        }
        if ((n & 0x800) != 0) {
            function110 = SettingsCommands::_init_$lambda$2;
        }
        if ((n & 0x1000) != 0) {
            function111 = SettingsCommands::_init_$lambda$3;
        }
        this((Function1<? super Boolean, Unit>)function1, (Function1<? super Boolean, Unit>)function12, (Function1<? super Integer, Unit>)function13, (Function1<? super String, Unit>)function14, (Function1<? super String, Unit>)function15, (Function1<? super Boolean, Unit>)function16, (Function1<? super String, Unit>)function17, (Function1<? super Integer, Unit>)function18, (Function0<Unit>)function0, (Function0<Unit>)function02, (Function1<? super Boolean, Unit>)function19, (Function1<? super Boolean, Unit>)function110, (Function1<? super Boolean, Unit>)function111);
    }

    public final Function1<Boolean, Unit> getAutoPlay() {
        return this.autoPlay;
    }

    public final Function1<Boolean, Unit> getCountdown() {
        return this.countdown;
    }

    public final Function1<Integer, Unit> getCountdownDuration() {
        return this.countdownDuration;
    }

    public final Function1<String, Unit> getPreferredServer() {
        return this.preferredServer;
    }

    public final Function1<String, Unit> getPreferredLanguage() {
        return this.preferredLanguage;
    }

    public final Function1<Boolean, Unit> getDoh() {
        return this.doh;
    }

    public final Function1<String, Unit> getDnsProvider() {
        return this.dnsProvider;
    }

    public final Function1<Integer, Unit> getCacheLimit() {
        return this.cacheLimit;
    }

    public final Function0<Unit> getAskClearEpisodes() {
        return this.askClearEpisodes;
    }

    public final Function0<Unit> getAskClearImages() {
        return this.askClearImages;
    }

    public final Function1<Boolean, Unit> getChristmasEffects() {
        return this.christmasEffects;
    }

    public final Function1<Boolean, Unit> getChristmasSnowAnimated() {
        return this.christmasSnowAnimated;
    }

    public final Function1<Boolean, Unit> getShowBibleVerses() {
        return this.showBibleVerses;
    }

    private static final Unit _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return Unit.INSTANCE;
    }

    private static final Unit _init_$lambda$1(boolean it) {
        return Unit.INSTANCE;
    }

    private static final Unit _init_$lambda$2(boolean it) {
        return Unit.INSTANCE;
    }

    private static final Unit _init_$lambda$3(boolean it) {
        return Unit.INSTANCE;
    }
}

