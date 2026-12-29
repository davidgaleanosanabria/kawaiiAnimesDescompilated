package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileNavigation.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001Bu\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00040\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015Ê\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileNavigation;", "", "onLogin", "Lkotlin/Function0;", "", "onRegister", "onSettings", "onList", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListType;", "onDownloads", "onPoints", "onAnime", "", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "getOnLogin", "()Lkotlin/jvm/functions/Function0;", "getOnRegister", "getOnSettings", "getOnList", "()Lkotlin/jvm/functions/Function1;", "getOnDownloads", "getOnPoints", "getOnAnime", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class ProfileNavigation {
    private final Function0<Unit> onLogin;
    private final Function0<Unit> onRegister;
    private final Function0<Unit> onSettings;
    private final Function1<ProfileListType, Unit> onList;
    private final Function0<Unit> onDownloads;
    private final Function0<Unit> onPoints;
    private final Function1<Integer, Unit> onAnime;

    @JvmField
    public static final int $stable = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public ProfileNavigation(Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Function1<? super ProfileListType, Unit> function3, Function0<Unit> function4, Function0<Unit> function5, Function1<? super Integer, Unit> function6) {
        Intrinsics.checkNotNullParameter(function0, "onLogin");
        Intrinsics.checkNotNullParameter(function1, "onRegister");
        Intrinsics.checkNotNullParameter(function2, "onSettings");
        Intrinsics.checkNotNullParameter(function3, "onList");
        Intrinsics.checkNotNullParameter(function4, "onDownloads");
        Intrinsics.checkNotNullParameter(function5, "onPoints");
        Intrinsics.checkNotNullParameter(function6, "onAnime");
        this.onLogin = function0;
        this.onRegister = function1;
        this.onSettings = function2;
        this.onList = function3;
        this.onDownloads = function4;
        this.onPoints = function5;
        this.onAnime = function6;
    }

    public final Function0<Unit> getOnLogin() {
        return this.onLogin;
    }

    public final Function0<Unit> getOnRegister() {
        return this.onRegister;
    }

    public final Function0<Unit> getOnSettings() {
        return this.onSettings;
    }

    public final Function1<ProfileListType, Unit> getOnList() {
        return this.onList;
    }

    public final Function0<Unit> getOnDownloads() {
        return this.onDownloads;
    }

    public final Function0<Unit> getOnPoints() {
        return this.onPoints;
    }

    public final Function1<Integer, Unit> getOnAnime() {
        return this.onAnime;
    }
}
