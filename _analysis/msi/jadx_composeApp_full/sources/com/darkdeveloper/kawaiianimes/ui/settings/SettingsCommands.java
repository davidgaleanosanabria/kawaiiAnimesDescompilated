package com.darkdeveloper.kawaiianimes.ui.settings;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SettingsGroups.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/SettingsCommands.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0087\u0002\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0003\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010\u0012\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u001d\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u001d\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u001d\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0018Ê\u0001\f\b'\u0012\b\b(\u0012\u0004\b\u0003\u0010\u0002¨\u0006&"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingsCommands;", "", "autoPlay", "Lkotlin/Function1;", "", "", "countdown", "countdownDuration", "", "preferredServer", "", "preferredLanguage", "doh", "dnsProvider", "cacheLimit", "askClearEpisodes", "Lkotlin/Function0;", "askClearImages", "christmasEffects", "christmasSnowAnimated", "showBibleVerses", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "getAutoPlay", "()Lkotlin/jvm/functions/Function1;", "getCountdown", "getCountdownDuration", "getPreferredServer", "getPreferredLanguage", "getDoh", "getDnsProvider", "getCacheLimit", "getAskClearEpisodes", "()Lkotlin/jvm/functions/Function0;", "getAskClearImages", "getChristmasEffects", "getChristmasSnowAnimated", "getShowBibleVerses", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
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

    /* JADX WARN: Multi-variable type inference failed */
    public SettingsCommands(Function1<? super Boolean, Unit> function1, Function1<? super Boolean, Unit> function2, Function1<? super Integer, Unit> function3, Function1<? super String, Unit> function4, Function1<? super String, Unit> function5, Function1<? super Boolean, Unit> function6, Function1<? super String, Unit> function7, Function1<? super Integer, Unit> function8, Function0<Unit> function0, Function0<Unit> function9, Function1<? super Boolean, Unit> function10, Function1<? super Boolean, Unit> function11, Function1<? super Boolean, Unit> function12) {
        Intrinsics.checkNotNullParameter(function1, "autoPlay");
        Intrinsics.checkNotNullParameter(function2, "countdown");
        Intrinsics.checkNotNullParameter(function3, "countdownDuration");
        Intrinsics.checkNotNullParameter(function4, "preferredServer");
        Intrinsics.checkNotNullParameter(function5, "preferredLanguage");
        Intrinsics.checkNotNullParameter(function6, "doh");
        Intrinsics.checkNotNullParameter(function7, "dnsProvider");
        Intrinsics.checkNotNullParameter(function8, "cacheLimit");
        Intrinsics.checkNotNullParameter(function0, "askClearEpisodes");
        Intrinsics.checkNotNullParameter(function9, "askClearImages");
        Intrinsics.checkNotNullParameter(function10, "christmasEffects");
        Intrinsics.checkNotNullParameter(function11, "christmasSnowAnimated");
        Intrinsics.checkNotNullParameter(function12, "showBibleVerses");
        this.autoPlay = function1;
        this.countdown = function2;
        this.countdownDuration = function3;
        this.preferredServer = function4;
        this.preferredLanguage = function5;
        this.doh = function6;
        this.dnsProvider = function7;
        this.cacheLimit = function8;
        this.askClearEpisodes = function0;
        this.askClearImages = function9;
        this.christmasEffects = function10;
        this.christmasSnowAnimated = function11;
        this.showBibleVerses = function12;
    }

    private /* synthetic */ SettingsCommands(Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, Function1 function6, Function1 function7, Function1 function8, Function0 function0, Function0 function9, Function1 function10, Function1 function11, Function1 function12, int i) {
        this(function1, function2, function3, function4, (i & 16) != 0 ? SettingsCommands::_init_$lambda$0 : function5, function6, function7, function8, function0, function9, (i & 1024) != 0 ? (v0) -> {
            return _init_$lambda$1(v0);
        } : function10, (i & 2048) != 0 ? (v0) -> {
            return _init_$lambda$2(v0);
        } : function11, (i & 4096) != 0 ? (v0) -> {
            return _init_$lambda$3(v0);
        } : function12);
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

    private static final Unit _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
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

    private static final Unit _init_$lambda$1(boolean it) {
        return Unit.INSTANCE;
    }

    public final Function1<Boolean, Unit> getChristmasSnowAnimated() {
        return this.christmasSnowAnimated;
    }

    private static final Unit _init_$lambda$2(boolean it) {
        return Unit.INSTANCE;
    }

    public final Function1<Boolean, Unit> getShowBibleVerses() {
        return this.showBibleVerses;
    }

    private static final Unit _init_$lambda$3(boolean it) {
        return Unit.INSTANCE;
    }
}
