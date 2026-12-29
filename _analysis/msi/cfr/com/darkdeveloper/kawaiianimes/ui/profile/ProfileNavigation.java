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
package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileListType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001Bu\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00040\b\u00a2\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00040\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015\u00ca\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileNavigation;", "", "onLogin", "Lkotlin/Function0;", "", "onRegister", "onSettings", "onList", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListType;", "onDownloads", "onPoints", "onAnime", "", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "getOnLogin", "()Lkotlin/jvm/functions/Function0;", "getOnRegister", "getOnSettings", "getOnList", "()Lkotlin/jvm/functions/Function1;", "getOnDownloads", "getOnPoints", "getOnAnime", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class ProfileNavigation {
    private final Function0<Unit> onLogin;
    private final Function0<Unit> onRegister;
    private final Function0<Unit> onSettings;
    private final Function1<ProfileListType, Unit> onList;
    private final Function0<Unit> onDownloads;
    private final Function0<Unit> onPoints;
    private final Function1<Integer, Unit> onAnime;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    public ProfileNavigation(Function0<Unit> onLogin, Function0<Unit> onRegister, Function0<Unit> onSettings, Function1<? super ProfileListType, Unit> onList, Function0<Unit> onDownloads, Function0<Unit> onPoints, Function1<? super Integer, Unit> onAnime) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(onLogin, (String)"onLogin");
        Intrinsics.checkNotNullParameter(onRegister, (String)"onRegister");
        Intrinsics.checkNotNullParameter(onSettings, (String)"onSettings");
        Intrinsics.checkNotNullParameter(onList, (String)"onList");
        Intrinsics.checkNotNullParameter(onDownloads, (String)"onDownloads");
        Intrinsics.checkNotNullParameter(onPoints, (String)"onPoints");
        Intrinsics.checkNotNullParameter(onAnime, (String)"onAnime");
        this.onLogin = var1_1;
        this.onRegister = var2_2;
        this.onSettings = var3_3;
        this.onList = onList;
        this.onDownloads = onDownloads;
        this.onPoints = onPoints;
        this.onAnime = onAnime;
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

