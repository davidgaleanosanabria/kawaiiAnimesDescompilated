/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import com.darkdeveloper.kawaiianimes.ui.profile.DesktopProfileScreenKt;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileListType;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileNavigation;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u009f\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\tH\u0007b\u0002\b\u0010b\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u00a2\u0006\u0002\u0010\u000f\u00a8\u0006\u0014"}, d2={"ProfileScreen", "", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel;", "onNavigateToLogin", "Lkotlin/Function0;", "onNavigateToRegister", "onNavigateToSettings", "onNavigateToList", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListType;", "onNavigateToDownloads", "onNavigateToKawaiiPoints", "onAnimeClick", "", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nPlatformProfileScreen.desktop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformProfileScreen.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/PlatformProfileScreen_desktopKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,19:1\n1047#2,6:20\n1047#2,6:26\n1047#2,6:32\n1047#2,6:38\n1047#2,6:44\n*S KotlinDebug\n*F\n+ 1 PlatformProfileScreen.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/PlatformProfileScreen_desktopKt\n*L\n11#1:20,6\n12#1:26,6\n13#1:32,6\n14#1:38,6\n15#1:44,6\n*E\n"})
public final class PlatformProfileScreen_desktopKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-455886037, startOffset=114, endOffset=649)
    public static final void ProfileScreen(ProfileViewModel viewModel, Function0<Unit> onNavigateToLogin, Function0<Unit> onNavigateToRegister, Function0<Unit> onNavigateToSettings, Function1<? super ProfileListType, Unit> onNavigateToList, Function0<Unit> onNavigateToDownloads, Function0<Unit> onNavigateToKawaiiPoints, Function1<? super Integer, Unit> onAnimeClick, Composer $composer, int $changed, int n) {
        int $dirty;
        block57: {
            int n2;
            int n3;
            block56: {
                block55: {
                    block54: {
                        int n4;
                        int n5;
                        block53: {
                            block52: {
                                block51: {
                                    int n6;
                                    int n7;
                                    block50: {
                                        block49: {
                                            block48: {
                                                int n8;
                                                int n9;
                                                block47: {
                                                    block46: {
                                                        block45: {
                                                            int n10;
                                                            int n11;
                                                            block44: {
                                                                block43: {
                                                                    Intrinsics.checkNotNullParameter((Object)((Object)viewModel), (String)"viewModel");
                                                                    Intrinsics.checkNotNullParameter(onNavigateToLogin, (String)"onNavigateToLogin");
                                                                    Intrinsics.checkNotNullParameter(onNavigateToRegister, (String)"onNavigateToRegister");
                                                                    $composer = $composer.startRestartGroup(-455886037);
                                                                    $dirty = $changed;
                                                                    if (($changed & 6) == 0) {
                                                                        $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)viewModel) : $composer.changedInstance((Object)viewModel)) ? 4 : 2;
                                                                    }
                                                                    if (($changed & 0x30) == 0) {
                                                                        $dirty |= $composer.changedInstance(onNavigateToLogin) ? 32 : 16;
                                                                    }
                                                                    if (($changed & 0x180) == 0) {
                                                                        $dirty |= $composer.changedInstance(onNavigateToRegister) ? 256 : 128;
                                                                    }
                                                                    if ((n & 8) == 0) break block43;
                                                                    n11 = $dirty;
                                                                    n10 = 3072;
                                                                    break block44;
                                                                }
                                                                if (($changed & 0xC00) != 0) break block45;
                                                                n11 = $dirty;
                                                                n10 = $composer.changedInstance(onNavigateToSettings) ? 2048 : 1024;
                                                            }
                                                            $dirty = n11 | n10;
                                                        }
                                                        if ((n & 0x10) == 0) break block46;
                                                        n9 = $dirty;
                                                        n8 = 24576;
                                                        break block47;
                                                    }
                                                    if (($changed & 0x6000) != 0) break block48;
                                                    n9 = $dirty;
                                                    n8 = $composer.changedInstance(onNavigateToList) ? 16384 : 8192;
                                                }
                                                $dirty = n9 | n8;
                                            }
                                            if ((n & 0x20) == 0) break block49;
                                            n7 = $dirty;
                                            n6 = 196608;
                                            break block50;
                                        }
                                        if (($changed & 0x30000) != 0) break block51;
                                        n7 = $dirty;
                                        n6 = $composer.changedInstance(onNavigateToDownloads) ? 131072 : 65536;
                                    }
                                    $dirty = n7 | n6;
                                }
                                if ((n & 0x40) == 0) break block52;
                                n5 = $dirty;
                                n4 = 0x180000;
                                break block53;
                            }
                            if (($changed & 0x180000) != 0) break block54;
                            n5 = $dirty;
                            n4 = $composer.changedInstance(onNavigateToKawaiiPoints) ? 0x100000 : 524288;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 0x80) == 0) break block55;
                    n3 = $dirty;
                    n2 = 0xC00000;
                    break block56;
                }
                if (($changed & 0xC00000) != 0) break block57;
                n3 = $dirty;
                n2 = $composer.changedInstance(onAnimeClick) ? 0x800000 : 0x400000;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x492493) != 0x492492, $dirty & 1)) {
            Function0 value$iv;
            Object it$iv;
            Composer $this$cache$iv;
            if ((n & 8) != 0) {
                Function0 function0;
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$0$0;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    function0 = value$iv;
                } else {
                    function0 = value$iv;
                }
                $this$cache$iv = function0;
                onNavigateToSettings = $this$cache$iv;
            }
            if ((n & 0x10) != 0) {
                Function0 function0;
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$1$0;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    function0 = value$iv;
                } else {
                    function0 = value$iv;
                }
                $this$cache$iv = (Function1)function0;
                onNavigateToList = $this$cache$iv;
            }
            if ((n & 0x20) != 0) {
                Function0 function0;
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$2$0;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    function0 = value$iv;
                } else {
                    function0 = value$iv;
                }
                $this$cache$iv = function0;
                onNavigateToDownloads = function0;
            }
            if ((n & 0x40) != 0) {
                Function0 function0;
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$3$0;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    function0 = value$iv;
                } else {
                    function0 = value$iv;
                }
                $this$cache$iv = function0;
                onNavigateToKawaiiPoints = function0;
            }
            if ((n & 0x80) != 0) {
                Function1 function1;
                Function0 function0;
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$4$0;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    function0 = value$iv;
                } else {
                    void var13_13;
                    function0 = var13_13;
                }
                onAnimeClick = function1 = (Function1)function0;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-455886037, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreen (PlatformProfileScreen.desktop.kt:14)");
            }
            DesktopProfileScreenKt.DesktopProfileScreen(viewModel, new ProfileNavigation(onNavigateToLogin, onNavigateToRegister, (Function0<Unit>)onNavigateToSettings, (Function1<? super ProfileListType, Unit>)onNavigateToList, (Function0<Unit>)onNavigateToDownloads, (Function0<Unit>)onNavigateToKawaiiPoints, onAnimeClick), $composer, ProfileViewModel.$stable | 0xE & $dirty);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            void var2_2;
            void var1_1;
            ProfileViewModel profileViewModel;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PlatformProfileScreen_desktopKt.ProfileScreen$lambda$5(profileViewModel, (Function0)var1_1, (Function0)var2_2, (Function0)var3_3, onNavigateToList, onNavigateToDownloads, onNavigateToKawaiiPoints, onAnimeClick, $changed, n, arg_0, arg_1));
            return;
        }
    }

    private static final Unit ProfileScreen$lambda$0$0() {
        return Unit.INSTANCE;
    }

    private static final Unit ProfileScreen$lambda$1$0(ProfileListType it) {
        Intrinsics.checkNotNullParameter((Object)((Object)it), (String)"it");
        return Unit.INSTANCE;
    }

    private static final Unit ProfileScreen$lambda$2$0() {
        return Unit.INSTANCE;
    }

    private static final Unit ProfileScreen$lambda$3$0() {
        return Unit.INSTANCE;
    }

    private static final Unit ProfileScreen$lambda$4$0(int it) {
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ProfileScreen$lambda$5(ProfileViewModel $viewModel, Function0 $onNavigateToLogin, Function0 $onNavigateToRegister, Function0 $onNavigateToSettings, Function1 $onNavigateToList, Function0 $onNavigateToDownloads, Function0 $onNavigateToKawaiiPoints, Function1 $onAnimeClick, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        PlatformProfileScreen_desktopKt.ProfileScreen($viewModel, (Function0<Unit>)var1_1, (Function0<Unit>)var2_2, (Function0<Unit>)var3_3, (Function1<? super ProfileListType, Unit>)$onNavigateToList, (Function0<Unit>)$onNavigateToDownloads, (Function0<Unit>)$onNavigateToKawaiiPoints, (Function1<? super Integer, Unit>)$onAnimeClick, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }
}

