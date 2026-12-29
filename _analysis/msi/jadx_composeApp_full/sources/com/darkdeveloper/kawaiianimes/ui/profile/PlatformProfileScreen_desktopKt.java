package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import com.darkdeveloper.kawaiianimes.utils.User32;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PlatformProfileScreen.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/PlatformProfileScreen_desktopKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u009f\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\tH\u0007b\u0002\b\u0010b\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013¢\u0006\u0002\u0010\u000f¨\u0006\u0014"}, d2 = {"ProfileScreen", "", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel;", "onNavigateToLogin", "Lkotlin/Function0;", "onNavigateToRegister", "onNavigateToSettings", "onNavigateToList", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListType;", "onNavigateToDownloads", "onNavigateToKawaiiPoints", "onAnimeClick", "", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nPlatformProfileScreen.desktop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformProfileScreen.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/PlatformProfileScreen_desktopKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,19:1\n1047#2,6:20\n1047#2,6:26\n1047#2,6:32\n1047#2,6:38\n1047#2,6:44\n*S KotlinDebug\n*F\n+ 1 PlatformProfileScreen.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/PlatformProfileScreen_desktopKt\n*L\n11#1:20,6\n12#1:26,6\n13#1:32,6\n14#1:38,6\n15#1:44,6\n*E\n"})
public final class PlatformProfileScreen_desktopKt {
    private static final Unit ProfileScreen$lambda$5(ProfileViewModel $viewModel, Function0 $onNavigateToLogin, Function0 $onNavigateToRegister, Function0 $onNavigateToSettings, Function1 $onNavigateToList, Function0 $onNavigateToDownloads, Function0 $onNavigateToKawaiiPoints, Function1 $onAnimeClick, int $$changed, int $$default, Composer $composer, int $force) {
        ProfileScreen($viewModel, $onNavigateToLogin, $onNavigateToRegister, $onNavigateToSettings, $onNavigateToList, $onNavigateToDownloads, $onNavigateToKawaiiPoints, $onAnimeClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit ProfileScreen$lambda$0$0() {
        return Unit.INSTANCE;
    }

    private static final Unit ProfileScreen$lambda$1$0(ProfileListType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    private static final Unit ProfileScreen$lambda$2$0() {
        return Unit.INSTANCE;
    }

    private static final Unit ProfileScreen$lambda$3$0() {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0239  */
    /* JADX WARN: Code duplicated, block: B:101:0x024e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0260  */
    /* JADX WARN: Code duplicated, block: B:107:0x0276  */
    /* JADX WARN: Code duplicated, block: B:108:0x028b  */
    /* JADX WARN: Code duplicated, block: B:112:0x029e  */
    /* JADX WARN: Code duplicated, block: B:114:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:115:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:119:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:123:0x0311  */
    /* JADX WARN: Code duplicated, block: B:126:0x0323  */
    /* JADX WARN: Code duplicated, block: B:129:0x033f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:43:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:49:0x0106  */
    /* JADX WARN: Code duplicated, block: B:51:0x010e  */
    /* JADX WARN: Code duplicated, block: B:53:0x011c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0121  */
    /* JADX WARN: Code duplicated, block: B:58:0x012e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0135  */
    /* JADX WARN: Code duplicated, block: B:61:0x013d  */
    /* JADX WARN: Code duplicated, block: B:63:0x014b  */
    /* JADX WARN: Code duplicated, block: B:64:0x0150  */
    /* JADX WARN: Code duplicated, block: B:68:0x015e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0165  */
    /* JADX WARN: Code duplicated, block: B:71:0x016d  */
    /* JADX WARN: Code duplicated, block: B:73:0x017b  */
    /* JADX WARN: Code duplicated, block: B:74:0x0180  */
    /* JADX WARN: Code duplicated, block: B:78:0x0191  */
    /* JADX WARN: Code duplicated, block: B:79:0x0195  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:84:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:87:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:91:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:93:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:94:0x0211  */
    /* JADX WARN: Code duplicated, block: B:98:0x0223  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -455886037, startOffset = 114, endOffset = 649)
    @Composable
    public static final void ProfileScreen(ProfileViewModel viewModel, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Function1<? super ProfileListType, Unit> function3, Function0<Unit> function4, Function0<Unit> function5, Function1<? super Integer, Unit> function6, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object objRememberedValue;
        Object obj;
        Object objRememberedValue2;
        Object obj2;
        Object objRememberedValue3;
        Object obj3;
        Object objRememberedValue4;
        Object obj4;
        Object objRememberedValue5;
        Object obj5;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(function0, "onNavigateToLogin");
        Intrinsics.checkNotNullParameter(function1, "onNavigateToRegister");
        Composer $composer2 = $composer.startRestartGroup(-455886037);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(viewModel) : $composer2.changedInstance(viewModel) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if ((i & 8) == 0) {
            if (($changed & 3072) == 0) {
                i2 = $dirty;
                i3 = $composer2.changedInstance(function2) ? 2048 : 1024;
            }
            if ((i & 16) != 0) {
                if (($changed & 24576) == 0) {
                    i4 = $dirty;
                    if ($composer2.changedInstance(function3)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                }
                if ((i & 32) != 0) {
                    if (($changed & 196608) == 0) {
                        i6 = $dirty;
                        if ($composer2.changedInstance(function4)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                    }
                    if ((i & 64) != 0) {
                        if (($changed & 1572864) == 0) {
                            i8 = $dirty;
                            if ($composer2.changedInstance(function5)) {
                                i9 = 1048576;
                            } else {
                                i9 = 524288;
                            }
                        }
                        if ((i & 128) != 0) {
                            if (($changed & User32.WS_CAPTION) == 0) {
                                i10 = $dirty;
                                if ($composer2.changedInstance(function6)) {
                                    i11 = 8388608;
                                } else {
                                    i11 = 4194304;
                                }
                            }
                            if (($dirty & 4793491) != 4793490) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if ($composer2.shouldExecute(z, $dirty & 1)) {
                                if ((i & 8) != 0) {
                                    objRememberedValue5 = $composer2.rememberedValue();
                                    if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                                        Object value$iv = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$0$0;
                                        $composer2.updateRememberedValue(value$iv);
                                        obj5 = value$iv;
                                    } else {
                                        obj5 = objRememberedValue5;
                                    }
                                    function2 = (Function0) obj5;
                                }
                                if ((i & 16) != 0) {
                                    objRememberedValue4 = $composer2.rememberedValue();
                                    if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                                        Object value$iv2 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$1$0;
                                        $composer2.updateRememberedValue(value$iv2);
                                        obj4 = value$iv2;
                                    } else {
                                        obj4 = objRememberedValue4;
                                    }
                                    function3 = (Function1) obj4;
                                }
                                if ((i & 32) != 0) {
                                    objRememberedValue3 = $composer2.rememberedValue();
                                    if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                                        Object value$iv3 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$2$0;
                                        $composer2.updateRememberedValue(value$iv3);
                                        obj3 = value$iv3;
                                    } else {
                                        obj3 = objRememberedValue3;
                                    }
                                    function4 = (Function0) obj3;
                                }
                                if ((i & 64) != 0) {
                                    objRememberedValue2 = $composer2.rememberedValue();
                                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                        Object value$iv4 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$3$0;
                                        $composer2.updateRememberedValue(value$iv4);
                                        obj2 = value$iv4;
                                    } else {
                                        obj2 = objRememberedValue2;
                                    }
                                    function5 = (Function0) obj2;
                                }
                                if ((i & 128) != 0) {
                                    objRememberedValue = $composer2.rememberedValue();
                                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                                        Object value$iv5 = (v0) -> {
                                            return ProfileScreen$lambda$4$0(v0);
                                        };
                                        $composer2.updateRememberedValue(value$iv5);
                                        obj = value$iv5;
                                    } else {
                                        obj = objRememberedValue;
                                    }
                                    function6 = (Function1) obj;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-455886037, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreen (PlatformProfileScreen.desktop.kt:14)");
                                }
                                ProfileNavigation profileNavigation = new ProfileNavigation(function0, function1, function2, function3, function4, function5, function6);
                                int i12 = ProfileViewModel.$stable | (14 & $dirty);
                                int i13 = ProfileNavigation.$stable;
                                DesktopProfileScreenKt.DesktopProfileScreen(viewModel, profileNavigation, $composer2, i12);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                            } else {
                                $composer2.skipToGroupEnd();
                            }
                            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                Function0<Unit> function7 = function2;
                                Function1<? super ProfileListType, Unit> function8 = function3;
                                Function0<Unit> function9 = function4;
                                Function0<Unit> function10 = function5;
                                Function1<? super Integer, Unit> function11 = function6;
                                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                                    return ProfileScreen$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                                });
                            }
                        }
                        i10 = $dirty;
                        i11 = User32.WS_CAPTION;
                        $dirty = i10 | i11;
                        if (($dirty & 4793491) != 4793490) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                objRememberedValue5 = $composer2.rememberedValue();
                                if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                                    Object value$iv6 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$0$0;
                                    $composer2.updateRememberedValue(value$iv6);
                                    obj5 = value$iv6;
                                } else {
                                    obj5 = objRememberedValue5;
                                }
                                function2 = (Function0) obj5;
                            }
                            if ((i & 16) != 0) {
                                objRememberedValue4 = $composer2.rememberedValue();
                                if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                                    Object value$iv7 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$1$0;
                                    $composer2.updateRememberedValue(value$iv7);
                                    obj4 = value$iv7;
                                } else {
                                    obj4 = objRememberedValue4;
                                }
                                function3 = (Function1) obj4;
                            }
                            if ((i & 32) != 0) {
                                objRememberedValue3 = $composer2.rememberedValue();
                                if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                                    Object value$iv8 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$2$0;
                                    $composer2.updateRememberedValue(value$iv8);
                                    obj3 = value$iv8;
                                } else {
                                    obj3 = objRememberedValue3;
                                }
                                function4 = (Function0) obj3;
                            }
                            if ((i & 64) != 0) {
                                objRememberedValue2 = $composer2.rememberedValue();
                                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                    Object value$iv9 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$3$0;
                                    $composer2.updateRememberedValue(value$iv9);
                                    obj2 = value$iv9;
                                } else {
                                    obj2 = objRememberedValue2;
                                }
                                function5 = (Function0) obj2;
                            }
                            if ((i & 128) != 0) {
                                objRememberedValue = $composer2.rememberedValue();
                                if (objRememberedValue == Composer.Companion.getEmpty()) {
                                    Object value$iv10 = (v0) -> {
                                        return ProfileScreen$lambda$4$0(v0);
                                    };
                                    $composer2.updateRememberedValue(value$iv10);
                                    obj = value$iv10;
                                } else {
                                    obj = objRememberedValue;
                                }
                                function6 = (Function1) obj;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-455886037, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreen (PlatformProfileScreen.desktop.kt:14)");
                            }
                            ProfileNavigation profileNavigation2 = new ProfileNavigation(function0, function1, function2, function3, function4, function5, function6);
                            int i14 = ProfileViewModel.$stable | (14 & $dirty);
                            int i15 = ProfileNavigation.$stable;
                            DesktopProfileScreenKt.DesktopProfileScreen(viewModel, profileNavigation2, $composer2, i14);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Function0<Unit> function12 = function2;
                            Function1<? super ProfileListType, Unit> function13 = function3;
                            Function0<Unit> function14 = function4;
                            Function0<Unit> function15 = function5;
                            Function1<? super Integer, Unit> function16 = function6;
                            scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                                return ProfileScreen$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                            });
                        }
                    }
                    i8 = $dirty;
                    i9 = 1572864;
                    $dirty = i8 | i9;
                    if ((i & 128) != 0) {
                        if (($changed & User32.WS_CAPTION) == 0) {
                            i10 = $dirty;
                            if ($composer2.changedInstance(function6)) {
                                i11 = 8388608;
                            } else {
                                i11 = 4194304;
                            }
                        }
                        if (($dirty & 4793491) != 4793490) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                objRememberedValue5 = $composer2.rememberedValue();
                                if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                                    Object value$iv11 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$0$0;
                                    $composer2.updateRememberedValue(value$iv11);
                                    obj5 = value$iv11;
                                } else {
                                    obj5 = objRememberedValue5;
                                }
                                function2 = (Function0) obj5;
                            }
                            if ((i & 16) != 0) {
                                objRememberedValue4 = $composer2.rememberedValue();
                                if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                                    Object value$iv12 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$1$0;
                                    $composer2.updateRememberedValue(value$iv12);
                                    obj4 = value$iv12;
                                } else {
                                    obj4 = objRememberedValue4;
                                }
                                function3 = (Function1) obj4;
                            }
                            if ((i & 32) != 0) {
                                objRememberedValue3 = $composer2.rememberedValue();
                                if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                                    Object value$iv13 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$2$0;
                                    $composer2.updateRememberedValue(value$iv13);
                                    obj3 = value$iv13;
                                } else {
                                    obj3 = objRememberedValue3;
                                }
                                function4 = (Function0) obj3;
                            }
                            if ((i & 64) != 0) {
                                objRememberedValue2 = $composer2.rememberedValue();
                                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                    Object value$iv14 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$3$0;
                                    $composer2.updateRememberedValue(value$iv14);
                                    obj2 = value$iv14;
                                } else {
                                    obj2 = objRememberedValue2;
                                }
                                function5 = (Function0) obj2;
                            }
                            if ((i & 128) != 0) {
                                objRememberedValue = $composer2.rememberedValue();
                                if (objRememberedValue == Composer.Companion.getEmpty()) {
                                    Object value$iv15 = (v0) -> {
                                        return ProfileScreen$lambda$4$0(v0);
                                    };
                                    $composer2.updateRememberedValue(value$iv15);
                                    obj = value$iv15;
                                } else {
                                    obj = objRememberedValue;
                                }
                                function6 = (Function1) obj;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-455886037, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreen (PlatformProfileScreen.desktop.kt:14)");
                            }
                            ProfileNavigation profileNavigation3 = new ProfileNavigation(function0, function1, function2, function3, function4, function5, function6);
                            int i16 = ProfileViewModel.$stable | (14 & $dirty);
                            int i17 = ProfileNavigation.$stable;
                            DesktopProfileScreenKt.DesktopProfileScreen(viewModel, profileNavigation3, $composer2, i16);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Function0<Unit> function17 = function2;
                            Function1<? super ProfileListType, Unit> function18 = function3;
                            Function0<Unit> function19 = function4;
                            Function0<Unit> function110 = function5;
                            Function1<? super Integer, Unit> function111 = function6;
                            scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                                return ProfileScreen$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                            });
                        }
                    }
                    i10 = $dirty;
                    i11 = User32.WS_CAPTION;
                    $dirty = i10 | i11;
                    if (($dirty & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            objRememberedValue5 = $composer2.rememberedValue();
                            if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                                Object value$iv16 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv16);
                                obj5 = value$iv16;
                            } else {
                                obj5 = objRememberedValue5;
                            }
                            function2 = (Function0) obj5;
                        }
                        if ((i & 16) != 0) {
                            objRememberedValue4 = $composer2.rememberedValue();
                            if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                                Object value$iv17 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$1$0;
                                $composer2.updateRememberedValue(value$iv17);
                                obj4 = value$iv17;
                            } else {
                                obj4 = objRememberedValue4;
                            }
                            function3 = (Function1) obj4;
                        }
                        if ((i & 32) != 0) {
                            objRememberedValue3 = $composer2.rememberedValue();
                            if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                                Object value$iv18 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$2$0;
                                $composer2.updateRememberedValue(value$iv18);
                                obj3 = value$iv18;
                            } else {
                                obj3 = objRememberedValue3;
                            }
                            function4 = (Function0) obj3;
                        }
                        if ((i & 64) != 0) {
                            objRememberedValue2 = $composer2.rememberedValue();
                            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                Object value$iv19 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$3$0;
                                $composer2.updateRememberedValue(value$iv19);
                                obj2 = value$iv19;
                            } else {
                                obj2 = objRememberedValue2;
                            }
                            function5 = (Function0) obj2;
                        }
                        if ((i & 128) != 0) {
                            objRememberedValue = $composer2.rememberedValue();
                            if (objRememberedValue == Composer.Companion.getEmpty()) {
                                Object value$iv110 = (v0) -> {
                                    return ProfileScreen$lambda$4$0(v0);
                                };
                                $composer2.updateRememberedValue(value$iv110);
                                obj = value$iv110;
                            } else {
                                obj = objRememberedValue;
                            }
                            function6 = (Function1) obj;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-455886037, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreen (PlatformProfileScreen.desktop.kt:14)");
                        }
                        ProfileNavigation profileNavigation4 = new ProfileNavigation(function0, function1, function2, function3, function4, function5, function6);
                        int i18 = ProfileViewModel.$stable | (14 & $dirty);
                        int i19 = ProfileNavigation.$stable;
                        DesktopProfileScreenKt.DesktopProfileScreen(viewModel, profileNavigation4, $composer2, i18);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Function0<Unit> function112 = function2;
                        Function1<? super ProfileListType, Unit> function113 = function3;
                        Function0<Unit> function114 = function4;
                        Function0<Unit> function115 = function5;
                        Function1<? super Integer, Unit> function116 = function6;
                        scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                            return ProfileScreen$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                        });
                    }
                }
                i6 = $dirty;
                i7 = 196608;
                $dirty = i6 | i7;
                if ((i & 64) != 0) {
                    if (($changed & 1572864) == 0) {
                        i8 = $dirty;
                        if ($composer2.changedInstance(function5)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                    }
                    if ((i & 128) != 0) {
                        if (($changed & User32.WS_CAPTION) == 0) {
                            i10 = $dirty;
                            if ($composer2.changedInstance(function6)) {
                                i11 = 8388608;
                            } else {
                                i11 = 4194304;
                            }
                        }
                        if (($dirty & 4793491) != 4793490) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                objRememberedValue5 = $composer2.rememberedValue();
                                if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                                    Object value$iv111 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$0$0;
                                    $composer2.updateRememberedValue(value$iv111);
                                    obj5 = value$iv111;
                                } else {
                                    obj5 = objRememberedValue5;
                                }
                                function2 = (Function0) obj5;
                            }
                            if ((i & 16) != 0) {
                                objRememberedValue4 = $composer2.rememberedValue();
                                if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                                    Object value$iv112 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$1$0;
                                    $composer2.updateRememberedValue(value$iv112);
                                    obj4 = value$iv112;
                                } else {
                                    obj4 = objRememberedValue4;
                                }
                                function3 = (Function1) obj4;
                            }
                            if ((i & 32) != 0) {
                                objRememberedValue3 = $composer2.rememberedValue();
                                if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                                    Object value$iv113 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$2$0;
                                    $composer2.updateRememberedValue(value$iv113);
                                    obj3 = value$iv113;
                                } else {
                                    obj3 = objRememberedValue3;
                                }
                                function4 = (Function0) obj3;
                            }
                            if ((i & 64) != 0) {
                                objRememberedValue2 = $composer2.rememberedValue();
                                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                    Object value$iv114 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$3$0;
                                    $composer2.updateRememberedValue(value$iv114);
                                    obj2 = value$iv114;
                                } else {
                                    obj2 = objRememberedValue2;
                                }
                                function5 = (Function0) obj2;
                            }
                            if ((i & 128) != 0) {
                                objRememberedValue = $composer2.rememberedValue();
                                if (objRememberedValue == Composer.Companion.getEmpty()) {
                                    Object value$iv115 = (v0) -> {
                                        return ProfileScreen$lambda$4$0(v0);
                                    };
                                    $composer2.updateRememberedValue(value$iv115);
                                    obj = value$iv115;
                                } else {
                                    obj = objRememberedValue;
                                }
                                function6 = (Function1) obj;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-455886037, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreen (PlatformProfileScreen.desktop.kt:14)");
                            }
                            ProfileNavigation profileNavigation5 = new ProfileNavigation(function0, function1, function2, function3, function4, function5, function6);
                            int i110 = ProfileViewModel.$stable | (14 & $dirty);
                            int i111 = ProfileNavigation.$stable;
                            DesktopProfileScreenKt.DesktopProfileScreen(viewModel, profileNavigation5, $composer2, i110);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Function0<Unit> function117 = function2;
                            Function1<? super ProfileListType, Unit> function118 = function3;
                            Function0<Unit> function119 = function4;
                            Function0<Unit> function1110 = function5;
                            Function1<? super Integer, Unit> function1111 = function6;
                            scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                                return ProfileScreen$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                            });
                        }
                    }
                    i10 = $dirty;
                    i11 = User32.WS_CAPTION;
                    $dirty = i10 | i11;
                    if (($dirty & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            objRememberedValue5 = $composer2.rememberedValue();
                            if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                                Object value$iv116 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv116);
                                obj5 = value$iv116;
                            } else {
                                obj5 = objRememberedValue5;
                            }
                            function2 = (Function0) obj5;
                        }
                        if ((i & 16) != 0) {
                            objRememberedValue4 = $composer2.rememberedValue();
                            if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                                Object value$iv117 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$1$0;
                                $composer2.updateRememberedValue(value$iv117);
                                obj4 = value$iv117;
                            } else {
                                obj4 = objRememberedValue4;
                            }
                            function3 = (Function1) obj4;
                        }
                        if ((i & 32) != 0) {
                            objRememberedValue3 = $composer2.rememberedValue();
                            if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                                Object value$iv118 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$2$0;
                                $composer2.updateRememberedValue(value$iv118);
                                obj3 = value$iv118;
                            } else {
                                obj3 = objRememberedValue3;
                            }
                            function4 = (Function0) obj3;
                        }
                        if ((i & 64) != 0) {
                            objRememberedValue2 = $composer2.rememberedValue();
                            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                Object value$iv119 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$3$0;
                                $composer2.updateRememberedValue(value$iv119);
                                obj2 = value$iv119;
                            } else {
                                obj2 = objRememberedValue2;
                            }
                            function5 = (Function0) obj2;
                        }
                        if ((i & 128) != 0) {
                            objRememberedValue = $composer2.rememberedValue();
                            if (objRememberedValue == Composer.Companion.getEmpty()) {
                                Object value$iv1110 = (v0) -> {
                                    return ProfileScreen$lambda$4$0(v0);
                                };
                                $composer2.updateRememberedValue(value$iv1110);
                                obj = value$iv1110;
                            } else {
                                obj = objRememberedValue;
                            }
                            function6 = (Function1) obj;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-455886037, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreen (PlatformProfileScreen.desktop.kt:14)");
                        }
                        ProfileNavigation profileNavigation6 = new ProfileNavigation(function0, function1, function2, function3, function4, function5, function6);
                        int i112 = ProfileViewModel.$stable | (14 & $dirty);
                        int i113 = ProfileNavigation.$stable;
                        DesktopProfileScreenKt.DesktopProfileScreen(viewModel, profileNavigation6, $composer2, i112);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Function0<Unit> function1112 = function2;
                        Function1<? super ProfileListType, Unit> function1113 = function3;
                        Function0<Unit> function1114 = function4;
                        Function0<Unit> function1115 = function5;
                        Function1<? super Integer, Unit> function1116 = function6;
                        scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                            return ProfileScreen$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                        });
                    }
                }
                i8 = $dirty;
                i9 = 1572864;
                $dirty = i8 | i9;
                if ((i & 128) != 0) {
                    if (($changed & User32.WS_CAPTION) == 0) {
                        i10 = $dirty;
                        if ($composer2.changedInstance(function6)) {
                            i11 = 8388608;
                        } else {
                            i11 = 4194304;
                        }
                    }
                    if (($dirty & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            objRememberedValue5 = $composer2.rememberedValue();
                            if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                                Object value$iv1111 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv1111);
                                obj5 = value$iv1111;
                            } else {
                                obj5 = objRememberedValue5;
                            }
                            function2 = (Function0) obj5;
                        }
                        if ((i & 16) != 0) {
                            objRememberedValue4 = $composer2.rememberedValue();
                            if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                                Object value$iv1112 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$1$0;
                                $composer2.updateRememberedValue(value$iv1112);
                                obj4 = value$iv1112;
                            } else {
                                obj4 = objRememberedValue4;
                            }
                            function3 = (Function1) obj4;
                        }
                        if ((i & 32) != 0) {
                            objRememberedValue3 = $composer2.rememberedValue();
                            if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                                Object value$iv1113 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$2$0;
                                $composer2.updateRememberedValue(value$iv1113);
                                obj3 = value$iv1113;
                            } else {
                                obj3 = objRememberedValue3;
                            }
                            function4 = (Function0) obj3;
                        }
                        if ((i & 64) != 0) {
                            objRememberedValue2 = $composer2.rememberedValue();
                            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                Object value$iv1114 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$3$0;
                                $composer2.updateRememberedValue(value$iv1114);
                                obj2 = value$iv1114;
                            } else {
                                obj2 = objRememberedValue2;
                            }
                            function5 = (Function0) obj2;
                        }
                        if ((i & 128) != 0) {
                            objRememberedValue = $composer2.rememberedValue();
                            if (objRememberedValue == Composer.Companion.getEmpty()) {
                                Object value$iv1115 = (v0) -> {
                                    return ProfileScreen$lambda$4$0(v0);
                                };
                                $composer2.updateRememberedValue(value$iv1115);
                                obj = value$iv1115;
                            } else {
                                obj = objRememberedValue;
                            }
                            function6 = (Function1) obj;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-455886037, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreen (PlatformProfileScreen.desktop.kt:14)");
                        }
                        ProfileNavigation profileNavigation7 = new ProfileNavigation(function0, function1, function2, function3, function4, function5, function6);
                        int i114 = ProfileViewModel.$stable | (14 & $dirty);
                        int i115 = ProfileNavigation.$stable;
                        DesktopProfileScreenKt.DesktopProfileScreen(viewModel, profileNavigation7, $composer2, i114);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Function0<Unit> function1117 = function2;
                        Function1<? super ProfileListType, Unit> function1118 = function3;
                        Function0<Unit> function1119 = function4;
                        Function0<Unit> function11110 = function5;
                        Function1<? super Integer, Unit> function11111 = function6;
                        scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                            return ProfileScreen$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                        });
                    }
                }
                i10 = $dirty;
                i11 = User32.WS_CAPTION;
                $dirty = i10 | i11;
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        objRememberedValue5 = $composer2.rememberedValue();
                        if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                            Object value$iv1116 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv1116);
                            obj5 = value$iv1116;
                        } else {
                            obj5 = objRememberedValue5;
                        }
                        function2 = (Function0) obj5;
                    }
                    if ((i & 16) != 0) {
                        objRememberedValue4 = $composer2.rememberedValue();
                        if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                            Object value$iv1117 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$1$0;
                            $composer2.updateRememberedValue(value$iv1117);
                            obj4 = value$iv1117;
                        } else {
                            obj4 = objRememberedValue4;
                        }
                        function3 = (Function1) obj4;
                    }
                    if ((i & 32) != 0) {
                        objRememberedValue3 = $composer2.rememberedValue();
                        if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                            Object value$iv1118 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$2$0;
                            $composer2.updateRememberedValue(value$iv1118);
                            obj3 = value$iv1118;
                        } else {
                            obj3 = objRememberedValue3;
                        }
                        function4 = (Function0) obj3;
                    }
                    if ((i & 64) != 0) {
                        objRememberedValue2 = $composer2.rememberedValue();
                        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                            Object value$iv1119 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$3$0;
                            $composer2.updateRememberedValue(value$iv1119);
                            obj2 = value$iv1119;
                        } else {
                            obj2 = objRememberedValue2;
                        }
                        function5 = (Function0) obj2;
                    }
                    if ((i & 128) != 0) {
                        objRememberedValue = $composer2.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            Object value$iv11110 = (v0) -> {
                                return ProfileScreen$lambda$4$0(v0);
                            };
                            $composer2.updateRememberedValue(value$iv11110);
                            obj = value$iv11110;
                        } else {
                            obj = objRememberedValue;
                        }
                        function6 = (Function1) obj;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-455886037, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreen (PlatformProfileScreen.desktop.kt:14)");
                    }
                    ProfileNavigation profileNavigation8 = new ProfileNavigation(function0, function1, function2, function3, function4, function5, function6);
                    int i116 = ProfileViewModel.$stable | (14 & $dirty);
                    int i117 = ProfileNavigation.$stable;
                    DesktopProfileScreenKt.DesktopProfileScreen(viewModel, profileNavigation8, $composer2, i116);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Function0<Unit> function11112 = function2;
                    Function1<? super ProfileListType, Unit> function11113 = function3;
                    Function0<Unit> function11114 = function4;
                    Function0<Unit> function11115 = function5;
                    Function1<? super Integer, Unit> function11116 = function6;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return ProfileScreen$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i4 = $dirty;
            i5 = 24576;
            $dirty = i4 | i5;
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i6 = $dirty;
                    if ($composer2.changedInstance(function4)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                }
                if ((i & 64) != 0) {
                    if (($changed & 1572864) == 0) {
                        i8 = $dirty;
                        if ($composer2.changedInstance(function5)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                    }
                    if ((i & 128) != 0) {
                        if (($changed & User32.WS_CAPTION) == 0) {
                            i10 = $dirty;
                            if ($composer2.changedInstance(function6)) {
                                i11 = 8388608;
                            } else {
                                i11 = 4194304;
                            }
                        }
                        if (($dirty & 4793491) != 4793490) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                objRememberedValue5 = $composer2.rememberedValue();
                                if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                                    Object value$iv11111 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$0$0;
                                    $composer2.updateRememberedValue(value$iv11111);
                                    obj5 = value$iv11111;
                                } else {
                                    obj5 = objRememberedValue5;
                                }
                                function2 = (Function0) obj5;
                            }
                            if ((i & 16) != 0) {
                                objRememberedValue4 = $composer2.rememberedValue();
                                if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                                    Object value$iv11112 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$1$0;
                                    $composer2.updateRememberedValue(value$iv11112);
                                    obj4 = value$iv11112;
                                } else {
                                    obj4 = objRememberedValue4;
                                }
                                function3 = (Function1) obj4;
                            }
                            if ((i & 32) != 0) {
                                objRememberedValue3 = $composer2.rememberedValue();
                                if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                                    Object value$iv11113 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$2$0;
                                    $composer2.updateRememberedValue(value$iv11113);
                                    obj3 = value$iv11113;
                                } else {
                                    obj3 = objRememberedValue3;
                                }
                                function4 = (Function0) obj3;
                            }
                            if ((i & 64) != 0) {
                                objRememberedValue2 = $composer2.rememberedValue();
                                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                    Object value$iv11114 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$3$0;
                                    $composer2.updateRememberedValue(value$iv11114);
                                    obj2 = value$iv11114;
                                } else {
                                    obj2 = objRememberedValue2;
                                }
                                function5 = (Function0) obj2;
                            }
                            if ((i & 128) != 0) {
                                objRememberedValue = $composer2.rememberedValue();
                                if (objRememberedValue == Composer.Companion.getEmpty()) {
                                    Object value$iv11115 = (v0) -> {
                                        return ProfileScreen$lambda$4$0(v0);
                                    };
                                    $composer2.updateRememberedValue(value$iv11115);
                                    obj = value$iv11115;
                                } else {
                                    obj = objRememberedValue;
                                }
                                function6 = (Function1) obj;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-455886037, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreen (PlatformProfileScreen.desktop.kt:14)");
                            }
                            ProfileNavigation profileNavigation9 = new ProfileNavigation(function0, function1, function2, function3, function4, function5, function6);
                            int i118 = ProfileViewModel.$stable | (14 & $dirty);
                            int i119 = ProfileNavigation.$stable;
                            DesktopProfileScreenKt.DesktopProfileScreen(viewModel, profileNavigation9, $composer2, i118);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Function0<Unit> function11117 = function2;
                            Function1<? super ProfileListType, Unit> function11118 = function3;
                            Function0<Unit> function11119 = function4;
                            Function0<Unit> function111110 = function5;
                            Function1<? super Integer, Unit> function111111 = function6;
                            scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                                return ProfileScreen$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                            });
                        }
                    }
                    i10 = $dirty;
                    i11 = User32.WS_CAPTION;
                    $dirty = i10 | i11;
                    if (($dirty & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            objRememberedValue5 = $composer2.rememberedValue();
                            if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                                Object value$iv11116 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv11116);
                                obj5 = value$iv11116;
                            } else {
                                obj5 = objRememberedValue5;
                            }
                            function2 = (Function0) obj5;
                        }
                        if ((i & 16) != 0) {
                            objRememberedValue4 = $composer2.rememberedValue();
                            if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                                Object value$iv11117 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$1$0;
                                $composer2.updateRememberedValue(value$iv11117);
                                obj4 = value$iv11117;
                            } else {
                                obj4 = objRememberedValue4;
                            }
                            function3 = (Function1) obj4;
                        }
                        if ((i & 32) != 0) {
                            objRememberedValue3 = $composer2.rememberedValue();
                            if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                                Object value$iv11118 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$2$0;
                                $composer2.updateRememberedValue(value$iv11118);
                                obj3 = value$iv11118;
                            } else {
                                obj3 = objRememberedValue3;
                            }
                            function4 = (Function0) obj3;
                        }
                        if ((i & 64) != 0) {
                            objRememberedValue2 = $composer2.rememberedValue();
                            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                Object value$iv11119 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$3$0;
                                $composer2.updateRememberedValue(value$iv11119);
                                obj2 = value$iv11119;
                            } else {
                                obj2 = objRememberedValue2;
                            }
                            function5 = (Function0) obj2;
                        }
                        if ((i & 128) != 0) {
                            objRememberedValue = $composer2.rememberedValue();
                            if (objRememberedValue == Composer.Companion.getEmpty()) {
                                Object value$iv111110 = (v0) -> {
                                    return ProfileScreen$lambda$4$0(v0);
                                };
                                $composer2.updateRememberedValue(value$iv111110);
                                obj = value$iv111110;
                            } else {
                                obj = objRememberedValue;
                            }
                            function6 = (Function1) obj;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-455886037, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreen (PlatformProfileScreen.desktop.kt:14)");
                        }
                        ProfileNavigation profileNavigation10 = new ProfileNavigation(function0, function1, function2, function3, function4, function5, function6);
                        int i1110 = ProfileViewModel.$stable | (14 & $dirty);
                        int i1111 = ProfileNavigation.$stable;
                        DesktopProfileScreenKt.DesktopProfileScreen(viewModel, profileNavigation10, $composer2, i1110);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Function0<Unit> function111112 = function2;
                        Function1<? super ProfileListType, Unit> function111113 = function3;
                        Function0<Unit> function111114 = function4;
                        Function0<Unit> function111115 = function5;
                        Function1<? super Integer, Unit> function111116 = function6;
                        scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                            return ProfileScreen$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                        });
                    }
                }
                i8 = $dirty;
                i9 = 1572864;
                $dirty = i8 | i9;
                if ((i & 128) != 0) {
                    if (($changed & User32.WS_CAPTION) == 0) {
                        i10 = $dirty;
                        if ($composer2.changedInstance(function6)) {
                            i11 = 8388608;
                        } else {
                            i11 = 4194304;
                        }
                    }
                    if (($dirty & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            objRememberedValue5 = $composer2.rememberedValue();
                            if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                                Object value$iv111111 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv111111);
                                obj5 = value$iv111111;
                            } else {
                                obj5 = objRememberedValue5;
                            }
                            function2 = (Function0) obj5;
                        }
                        if ((i & 16) != 0) {
                            objRememberedValue4 = $composer2.rememberedValue();
                            if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                                Object value$iv111112 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$1$0;
                                $composer2.updateRememberedValue(value$iv111112);
                                obj4 = value$iv111112;
                            } else {
                                obj4 = objRememberedValue4;
                            }
                            function3 = (Function1) obj4;
                        }
                        if ((i & 32) != 0) {
                            objRememberedValue3 = $composer2.rememberedValue();
                            if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                                Object value$iv111113 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$2$0;
                                $composer2.updateRememberedValue(value$iv111113);
                                obj3 = value$iv111113;
                            } else {
                                obj3 = objRememberedValue3;
                            }
                            function4 = (Function0) obj3;
                        }
                        if ((i & 64) != 0) {
                            objRememberedValue2 = $composer2.rememberedValue();
                            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                Object value$iv111114 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$3$0;
                                $composer2.updateRememberedValue(value$iv111114);
                                obj2 = value$iv111114;
                            } else {
                                obj2 = objRememberedValue2;
                            }
                            function5 = (Function0) obj2;
                        }
                        if ((i & 128) != 0) {
                            objRememberedValue = $composer2.rememberedValue();
                            if (objRememberedValue == Composer.Companion.getEmpty()) {
                                Object value$iv111115 = (v0) -> {
                                    return ProfileScreen$lambda$4$0(v0);
                                };
                                $composer2.updateRememberedValue(value$iv111115);
                                obj = value$iv111115;
                            } else {
                                obj = objRememberedValue;
                            }
                            function6 = (Function1) obj;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-455886037, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreen (PlatformProfileScreen.desktop.kt:14)");
                        }
                        ProfileNavigation profileNavigation11 = new ProfileNavigation(function0, function1, function2, function3, function4, function5, function6);
                        int i1112 = ProfileViewModel.$stable | (14 & $dirty);
                        int i1113 = ProfileNavigation.$stable;
                        DesktopProfileScreenKt.DesktopProfileScreen(viewModel, profileNavigation11, $composer2, i1112);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Function0<Unit> function111117 = function2;
                        Function1<? super ProfileListType, Unit> function111118 = function3;
                        Function0<Unit> function111119 = function4;
                        Function0<Unit> function1111110 = function5;
                        Function1<? super Integer, Unit> function1111111 = function6;
                        scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                            return ProfileScreen$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                        });
                    }
                }
                i10 = $dirty;
                i11 = User32.WS_CAPTION;
                $dirty = i10 | i11;
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        objRememberedValue5 = $composer2.rememberedValue();
                        if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                            Object value$iv111116 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv111116);
                            obj5 = value$iv111116;
                        } else {
                            obj5 = objRememberedValue5;
                        }
                        function2 = (Function0) obj5;
                    }
                    if ((i & 16) != 0) {
                        objRememberedValue4 = $composer2.rememberedValue();
                        if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                            Object value$iv111117 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$1$0;
                            $composer2.updateRememberedValue(value$iv111117);
                            obj4 = value$iv111117;
                        } else {
                            obj4 = objRememberedValue4;
                        }
                        function3 = (Function1) obj4;
                    }
                    if ((i & 32) != 0) {
                        objRememberedValue3 = $composer2.rememberedValue();
                        if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                            Object value$iv111118 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$2$0;
                            $composer2.updateRememberedValue(value$iv111118);
                            obj3 = value$iv111118;
                        } else {
                            obj3 = objRememberedValue3;
                        }
                        function4 = (Function0) obj3;
                    }
                    if ((i & 64) != 0) {
                        objRememberedValue2 = $composer2.rememberedValue();
                        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                            Object value$iv111119 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$3$0;
                            $composer2.updateRememberedValue(value$iv111119);
                            obj2 = value$iv111119;
                        } else {
                            obj2 = objRememberedValue2;
                        }
                        function5 = (Function0) obj2;
                    }
                    if ((i & 128) != 0) {
                        objRememberedValue = $composer2.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            Object value$iv1111110 = (v0) -> {
                                return ProfileScreen$lambda$4$0(v0);
                            };
                            $composer2.updateRememberedValue(value$iv1111110);
                            obj = value$iv1111110;
                        } else {
                            obj = objRememberedValue;
                        }
                        function6 = (Function1) obj;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-455886037, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreen (PlatformProfileScreen.desktop.kt:14)");
                    }
                    ProfileNavigation profileNavigation12 = new ProfileNavigation(function0, function1, function2, function3, function4, function5, function6);
                    int i1114 = ProfileViewModel.$stable | (14 & $dirty);
                    int i1115 = ProfileNavigation.$stable;
                    DesktopProfileScreenKt.DesktopProfileScreen(viewModel, profileNavigation12, $composer2, i1114);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Function0<Unit> function1111112 = function2;
                    Function1<? super ProfileListType, Unit> function1111113 = function3;
                    Function0<Unit> function1111114 = function4;
                    Function0<Unit> function1111115 = function5;
                    Function1<? super Integer, Unit> function1111116 = function6;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return ProfileScreen$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i6 = $dirty;
            i7 = 196608;
            $dirty = i6 | i7;
            if ((i & 64) != 0) {
                if (($changed & 1572864) == 0) {
                    i8 = $dirty;
                    if ($composer2.changedInstance(function5)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                }
                if ((i & 128) != 0) {
                    if (($changed & User32.WS_CAPTION) == 0) {
                        i10 = $dirty;
                        if ($composer2.changedInstance(function6)) {
                            i11 = 8388608;
                        } else {
                            i11 = 4194304;
                        }
                    }
                    if (($dirty & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            objRememberedValue5 = $composer2.rememberedValue();
                            if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                                Object value$iv1111111 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv1111111);
                                obj5 = value$iv1111111;
                            } else {
                                obj5 = objRememberedValue5;
                            }
                            function2 = (Function0) obj5;
                        }
                        if ((i & 16) != 0) {
                            objRememberedValue4 = $composer2.rememberedValue();
                            if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                                Object value$iv1111112 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$1$0;
                                $composer2.updateRememberedValue(value$iv1111112);
                                obj4 = value$iv1111112;
                            } else {
                                obj4 = objRememberedValue4;
                            }
                            function3 = (Function1) obj4;
                        }
                        if ((i & 32) != 0) {
                            objRememberedValue3 = $composer2.rememberedValue();
                            if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                                Object value$iv1111113 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$2$0;
                                $composer2.updateRememberedValue(value$iv1111113);
                                obj3 = value$iv1111113;
                            } else {
                                obj3 = objRememberedValue3;
                            }
                            function4 = (Function0) obj3;
                        }
                        if ((i & 64) != 0) {
                            objRememberedValue2 = $composer2.rememberedValue();
                            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                Object value$iv1111114 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$3$0;
                                $composer2.updateRememberedValue(value$iv1111114);
                                obj2 = value$iv1111114;
                            } else {
                                obj2 = objRememberedValue2;
                            }
                            function5 = (Function0) obj2;
                        }
                        if ((i & 128) != 0) {
                            objRememberedValue = $composer2.rememberedValue();
                            if (objRememberedValue == Composer.Companion.getEmpty()) {
                                Object value$iv1111115 = (v0) -> {
                                    return ProfileScreen$lambda$4$0(v0);
                                };
                                $composer2.updateRememberedValue(value$iv1111115);
                                obj = value$iv1111115;
                            } else {
                                obj = objRememberedValue;
                            }
                            function6 = (Function1) obj;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-455886037, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreen (PlatformProfileScreen.desktop.kt:14)");
                        }
                        ProfileNavigation profileNavigation13 = new ProfileNavigation(function0, function1, function2, function3, function4, function5, function6);
                        int i1116 = ProfileViewModel.$stable | (14 & $dirty);
                        int i1117 = ProfileNavigation.$stable;
                        DesktopProfileScreenKt.DesktopProfileScreen(viewModel, profileNavigation13, $composer2, i1116);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Function0<Unit> function1111117 = function2;
                        Function1<? super ProfileListType, Unit> function1111118 = function3;
                        Function0<Unit> function1111119 = function4;
                        Function0<Unit> function11111110 = function5;
                        Function1<? super Integer, Unit> function11111111 = function6;
                        scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                            return ProfileScreen$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                        });
                    }
                }
                i10 = $dirty;
                i11 = User32.WS_CAPTION;
                $dirty = i10 | i11;
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        objRememberedValue5 = $composer2.rememberedValue();
                        if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                            Object value$iv1111116 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv1111116);
                            obj5 = value$iv1111116;
                        } else {
                            obj5 = objRememberedValue5;
                        }
                        function2 = (Function0) obj5;
                    }
                    if ((i & 16) != 0) {
                        objRememberedValue4 = $composer2.rememberedValue();
                        if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                            Object value$iv1111117 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$1$0;
                            $composer2.updateRememberedValue(value$iv1111117);
                            obj4 = value$iv1111117;
                        } else {
                            obj4 = objRememberedValue4;
                        }
                        function3 = (Function1) obj4;
                    }
                    if ((i & 32) != 0) {
                        objRememberedValue3 = $composer2.rememberedValue();
                        if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                            Object value$iv1111118 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$2$0;
                            $composer2.updateRememberedValue(value$iv1111118);
                            obj3 = value$iv1111118;
                        } else {
                            obj3 = objRememberedValue3;
                        }
                        function4 = (Function0) obj3;
                    }
                    if ((i & 64) != 0) {
                        objRememberedValue2 = $composer2.rememberedValue();
                        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                            Object value$iv1111119 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$3$0;
                            $composer2.updateRememberedValue(value$iv1111119);
                            obj2 = value$iv1111119;
                        } else {
                            obj2 = objRememberedValue2;
                        }
                        function5 = (Function0) obj2;
                    }
                    if ((i & 128) != 0) {
                        objRememberedValue = $composer2.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            Object value$iv11111110 = (v0) -> {
                                return ProfileScreen$lambda$4$0(v0);
                            };
                            $composer2.updateRememberedValue(value$iv11111110);
                            obj = value$iv11111110;
                        } else {
                            obj = objRememberedValue;
                        }
                        function6 = (Function1) obj;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-455886037, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreen (PlatformProfileScreen.desktop.kt:14)");
                    }
                    ProfileNavigation profileNavigation14 = new ProfileNavigation(function0, function1, function2, function3, function4, function5, function6);
                    int i1118 = ProfileViewModel.$stable | (14 & $dirty);
                    int i1119 = ProfileNavigation.$stable;
                    DesktopProfileScreenKt.DesktopProfileScreen(viewModel, profileNavigation14, $composer2, i1118);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Function0<Unit> function11111112 = function2;
                    Function1<? super ProfileListType, Unit> function11111113 = function3;
                    Function0<Unit> function11111114 = function4;
                    Function0<Unit> function11111115 = function5;
                    Function1<? super Integer, Unit> function11111116 = function6;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return ProfileScreen$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i8 = $dirty;
            i9 = 1572864;
            $dirty = i8 | i9;
            if ((i & 128) != 0) {
                if (($changed & User32.WS_CAPTION) == 0) {
                    i10 = $dirty;
                    if ($composer2.changedInstance(function6)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                }
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        objRememberedValue5 = $composer2.rememberedValue();
                        if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                            Object value$iv11111111 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv11111111);
                            obj5 = value$iv11111111;
                        } else {
                            obj5 = objRememberedValue5;
                        }
                        function2 = (Function0) obj5;
                    }
                    if ((i & 16) != 0) {
                        objRememberedValue4 = $composer2.rememberedValue();
                        if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                            Object value$iv11111112 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$1$0;
                            $composer2.updateRememberedValue(value$iv11111112);
                            obj4 = value$iv11111112;
                        } else {
                            obj4 = objRememberedValue4;
                        }
                        function3 = (Function1) obj4;
                    }
                    if ((i & 32) != 0) {
                        objRememberedValue3 = $composer2.rememberedValue();
                        if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                            Object value$iv11111113 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$2$0;
                            $composer2.updateRememberedValue(value$iv11111113);
                            obj3 = value$iv11111113;
                        } else {
                            obj3 = objRememberedValue3;
                        }
                        function4 = (Function0) obj3;
                    }
                    if ((i & 64) != 0) {
                        objRememberedValue2 = $composer2.rememberedValue();
                        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                            Object value$iv11111114 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$3$0;
                            $composer2.updateRememberedValue(value$iv11111114);
                            obj2 = value$iv11111114;
                        } else {
                            obj2 = objRememberedValue2;
                        }
                        function5 = (Function0) obj2;
                    }
                    if ((i & 128) != 0) {
                        objRememberedValue = $composer2.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            Object value$iv11111115 = (v0) -> {
                                return ProfileScreen$lambda$4$0(v0);
                            };
                            $composer2.updateRememberedValue(value$iv11111115);
                            obj = value$iv11111115;
                        } else {
                            obj = objRememberedValue;
                        }
                        function6 = (Function1) obj;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-455886037, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreen (PlatformProfileScreen.desktop.kt:14)");
                    }
                    ProfileNavigation profileNavigation15 = new ProfileNavigation(function0, function1, function2, function3, function4, function5, function6);
                    int i11110 = ProfileViewModel.$stable | (14 & $dirty);
                    int i11111 = ProfileNavigation.$stable;
                    DesktopProfileScreenKt.DesktopProfileScreen(viewModel, profileNavigation15, $composer2, i11110);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Function0<Unit> function11111117 = function2;
                    Function1<? super ProfileListType, Unit> function11111118 = function3;
                    Function0<Unit> function11111119 = function4;
                    Function0<Unit> function111111110 = function5;
                    Function1<? super Integer, Unit> function111111111 = function6;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return ProfileScreen$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i10 = $dirty;
            i11 = User32.WS_CAPTION;
            $dirty = i10 | i11;
            if (($dirty & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    objRememberedValue5 = $composer2.rememberedValue();
                    if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                        Object value$iv11111116 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$0$0;
                        $composer2.updateRememberedValue(value$iv11111116);
                        obj5 = value$iv11111116;
                    } else {
                        obj5 = objRememberedValue5;
                    }
                    function2 = (Function0) obj5;
                }
                if ((i & 16) != 0) {
                    objRememberedValue4 = $composer2.rememberedValue();
                    if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                        Object value$iv11111117 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$1$0;
                        $composer2.updateRememberedValue(value$iv11111117);
                        obj4 = value$iv11111117;
                    } else {
                        obj4 = objRememberedValue4;
                    }
                    function3 = (Function1) obj4;
                }
                if ((i & 32) != 0) {
                    objRememberedValue3 = $composer2.rememberedValue();
                    if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                        Object value$iv11111118 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$2$0;
                        $composer2.updateRememberedValue(value$iv11111118);
                        obj3 = value$iv11111118;
                    } else {
                        obj3 = objRememberedValue3;
                    }
                    function4 = (Function0) obj3;
                }
                if ((i & 64) != 0) {
                    objRememberedValue2 = $composer2.rememberedValue();
                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                        Object value$iv11111119 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$3$0;
                        $composer2.updateRememberedValue(value$iv11111119);
                        obj2 = value$iv11111119;
                    } else {
                        obj2 = objRememberedValue2;
                    }
                    function5 = (Function0) obj2;
                }
                if ((i & 128) != 0) {
                    objRememberedValue = $composer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        Object value$iv111111110 = (v0) -> {
                            return ProfileScreen$lambda$4$0(v0);
                        };
                        $composer2.updateRememberedValue(value$iv111111110);
                        obj = value$iv111111110;
                    } else {
                        obj = objRememberedValue;
                    }
                    function6 = (Function1) obj;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-455886037, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreen (PlatformProfileScreen.desktop.kt:14)");
                }
                ProfileNavigation profileNavigation16 = new ProfileNavigation(function0, function1, function2, function3, function4, function5, function6);
                int i11112 = ProfileViewModel.$stable | (14 & $dirty);
                int i11113 = ProfileNavigation.$stable;
                DesktopProfileScreenKt.DesktopProfileScreen(viewModel, profileNavigation16, $composer2, i11112);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Function0<Unit> function111111112 = function2;
                Function1<? super ProfileListType, Unit> function111111113 = function3;
                Function0<Unit> function111111114 = function4;
                Function0<Unit> function111111115 = function5;
                Function1<? super Integer, Unit> function111111116 = function6;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return ProfileScreen$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
        }
        i2 = $dirty;
        i3 = 3072;
        $dirty = i2 | i3;
        if ((i & 16) != 0) {
            if (($changed & 24576) == 0) {
                i4 = $dirty;
                if ($composer2.changedInstance(function3)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
            }
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i6 = $dirty;
                    if ($composer2.changedInstance(function4)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                }
                if ((i & 64) != 0) {
                    if (($changed & 1572864) == 0) {
                        i8 = $dirty;
                        if ($composer2.changedInstance(function5)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                    }
                    if ((i & 128) != 0) {
                        if (($changed & User32.WS_CAPTION) == 0) {
                            i10 = $dirty;
                            if ($composer2.changedInstance(function6)) {
                                i11 = 8388608;
                            } else {
                                i11 = 4194304;
                            }
                        }
                        if (($dirty & 4793491) != 4793490) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                objRememberedValue5 = $composer2.rememberedValue();
                                if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                                    Object value$iv111111111 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$0$0;
                                    $composer2.updateRememberedValue(value$iv111111111);
                                    obj5 = value$iv111111111;
                                } else {
                                    obj5 = objRememberedValue5;
                                }
                                function2 = (Function0) obj5;
                            }
                            if ((i & 16) != 0) {
                                objRememberedValue4 = $composer2.rememberedValue();
                                if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                                    Object value$iv111111112 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$1$0;
                                    $composer2.updateRememberedValue(value$iv111111112);
                                    obj4 = value$iv111111112;
                                } else {
                                    obj4 = objRememberedValue4;
                                }
                                function3 = (Function1) obj4;
                            }
                            if ((i & 32) != 0) {
                                objRememberedValue3 = $composer2.rememberedValue();
                                if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                                    Object value$iv111111113 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$2$0;
                                    $composer2.updateRememberedValue(value$iv111111113);
                                    obj3 = value$iv111111113;
                                } else {
                                    obj3 = objRememberedValue3;
                                }
                                function4 = (Function0) obj3;
                            }
                            if ((i & 64) != 0) {
                                objRememberedValue2 = $composer2.rememberedValue();
                                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                    Object value$iv111111114 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$3$0;
                                    $composer2.updateRememberedValue(value$iv111111114);
                                    obj2 = value$iv111111114;
                                } else {
                                    obj2 = objRememberedValue2;
                                }
                                function5 = (Function0) obj2;
                            }
                            if ((i & 128) != 0) {
                                objRememberedValue = $composer2.rememberedValue();
                                if (objRememberedValue == Composer.Companion.getEmpty()) {
                                    Object value$iv111111115 = (v0) -> {
                                        return ProfileScreen$lambda$4$0(v0);
                                    };
                                    $composer2.updateRememberedValue(value$iv111111115);
                                    obj = value$iv111111115;
                                } else {
                                    obj = objRememberedValue;
                                }
                                function6 = (Function1) obj;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-455886037, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreen (PlatformProfileScreen.desktop.kt:14)");
                            }
                            ProfileNavigation profileNavigation17 = new ProfileNavigation(function0, function1, function2, function3, function4, function5, function6);
                            int i11114 = ProfileViewModel.$stable | (14 & $dirty);
                            int i11115 = ProfileNavigation.$stable;
                            DesktopProfileScreenKt.DesktopProfileScreen(viewModel, profileNavigation17, $composer2, i11114);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Function0<Unit> function111111117 = function2;
                            Function1<? super ProfileListType, Unit> function111111118 = function3;
                            Function0<Unit> function111111119 = function4;
                            Function0<Unit> function1111111110 = function5;
                            Function1<? super Integer, Unit> function1111111111 = function6;
                            scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                                return ProfileScreen$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                            });
                        }
                    }
                    i10 = $dirty;
                    i11 = User32.WS_CAPTION;
                    $dirty = i10 | i11;
                    if (($dirty & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            objRememberedValue5 = $composer2.rememberedValue();
                            if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                                Object value$iv111111116 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv111111116);
                                obj5 = value$iv111111116;
                            } else {
                                obj5 = objRememberedValue5;
                            }
                            function2 = (Function0) obj5;
                        }
                        if ((i & 16) != 0) {
                            objRememberedValue4 = $composer2.rememberedValue();
                            if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                                Object value$iv111111117 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$1$0;
                                $composer2.updateRememberedValue(value$iv111111117);
                                obj4 = value$iv111111117;
                            } else {
                                obj4 = objRememberedValue4;
                            }
                            function3 = (Function1) obj4;
                        }
                        if ((i & 32) != 0) {
                            objRememberedValue3 = $composer2.rememberedValue();
                            if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                                Object value$iv111111118 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$2$0;
                                $composer2.updateRememberedValue(value$iv111111118);
                                obj3 = value$iv111111118;
                            } else {
                                obj3 = objRememberedValue3;
                            }
                            function4 = (Function0) obj3;
                        }
                        if ((i & 64) != 0) {
                            objRememberedValue2 = $composer2.rememberedValue();
                            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                Object value$iv111111119 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$3$0;
                                $composer2.updateRememberedValue(value$iv111111119);
                                obj2 = value$iv111111119;
                            } else {
                                obj2 = objRememberedValue2;
                            }
                            function5 = (Function0) obj2;
                        }
                        if ((i & 128) != 0) {
                            objRememberedValue = $composer2.rememberedValue();
                            if (objRememberedValue == Composer.Companion.getEmpty()) {
                                Object value$iv1111111110 = (v0) -> {
                                    return ProfileScreen$lambda$4$0(v0);
                                };
                                $composer2.updateRememberedValue(value$iv1111111110);
                                obj = value$iv1111111110;
                            } else {
                                obj = objRememberedValue;
                            }
                            function6 = (Function1) obj;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-455886037, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreen (PlatformProfileScreen.desktop.kt:14)");
                        }
                        ProfileNavigation profileNavigation18 = new ProfileNavigation(function0, function1, function2, function3, function4, function5, function6);
                        int i11116 = ProfileViewModel.$stable | (14 & $dirty);
                        int i11117 = ProfileNavigation.$stable;
                        DesktopProfileScreenKt.DesktopProfileScreen(viewModel, profileNavigation18, $composer2, i11116);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Function0<Unit> function1111111112 = function2;
                        Function1<? super ProfileListType, Unit> function1111111113 = function3;
                        Function0<Unit> function1111111114 = function4;
                        Function0<Unit> function1111111115 = function5;
                        Function1<? super Integer, Unit> function1111111116 = function6;
                        scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                            return ProfileScreen$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                        });
                    }
                }
                i8 = $dirty;
                i9 = 1572864;
                $dirty = i8 | i9;
                if ((i & 128) != 0) {
                    if (($changed & User32.WS_CAPTION) == 0) {
                        i10 = $dirty;
                        if ($composer2.changedInstance(function6)) {
                            i11 = 8388608;
                        } else {
                            i11 = 4194304;
                        }
                    }
                    if (($dirty & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            objRememberedValue5 = $composer2.rememberedValue();
                            if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                                Object value$iv1111111111 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv1111111111);
                                obj5 = value$iv1111111111;
                            } else {
                                obj5 = objRememberedValue5;
                            }
                            function2 = (Function0) obj5;
                        }
                        if ((i & 16) != 0) {
                            objRememberedValue4 = $composer2.rememberedValue();
                            if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                                Object value$iv1111111112 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$1$0;
                                $composer2.updateRememberedValue(value$iv1111111112);
                                obj4 = value$iv1111111112;
                            } else {
                                obj4 = objRememberedValue4;
                            }
                            function3 = (Function1) obj4;
                        }
                        if ((i & 32) != 0) {
                            objRememberedValue3 = $composer2.rememberedValue();
                            if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                                Object value$iv1111111113 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$2$0;
                                $composer2.updateRememberedValue(value$iv1111111113);
                                obj3 = value$iv1111111113;
                            } else {
                                obj3 = objRememberedValue3;
                            }
                            function4 = (Function0) obj3;
                        }
                        if ((i & 64) != 0) {
                            objRememberedValue2 = $composer2.rememberedValue();
                            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                Object value$iv1111111114 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$3$0;
                                $composer2.updateRememberedValue(value$iv1111111114);
                                obj2 = value$iv1111111114;
                            } else {
                                obj2 = objRememberedValue2;
                            }
                            function5 = (Function0) obj2;
                        }
                        if ((i & 128) != 0) {
                            objRememberedValue = $composer2.rememberedValue();
                            if (objRememberedValue == Composer.Companion.getEmpty()) {
                                Object value$iv1111111115 = (v0) -> {
                                    return ProfileScreen$lambda$4$0(v0);
                                };
                                $composer2.updateRememberedValue(value$iv1111111115);
                                obj = value$iv1111111115;
                            } else {
                                obj = objRememberedValue;
                            }
                            function6 = (Function1) obj;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-455886037, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreen (PlatformProfileScreen.desktop.kt:14)");
                        }
                        ProfileNavigation profileNavigation19 = new ProfileNavigation(function0, function1, function2, function3, function4, function5, function6);
                        int i11118 = ProfileViewModel.$stable | (14 & $dirty);
                        int i11119 = ProfileNavigation.$stable;
                        DesktopProfileScreenKt.DesktopProfileScreen(viewModel, profileNavigation19, $composer2, i11118);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Function0<Unit> function1111111117 = function2;
                        Function1<? super ProfileListType, Unit> function1111111118 = function3;
                        Function0<Unit> function1111111119 = function4;
                        Function0<Unit> function11111111110 = function5;
                        Function1<? super Integer, Unit> function11111111111 = function6;
                        scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                            return ProfileScreen$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                        });
                    }
                }
                i10 = $dirty;
                i11 = User32.WS_CAPTION;
                $dirty = i10 | i11;
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        objRememberedValue5 = $composer2.rememberedValue();
                        if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                            Object value$iv1111111116 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv1111111116);
                            obj5 = value$iv1111111116;
                        } else {
                            obj5 = objRememberedValue5;
                        }
                        function2 = (Function0) obj5;
                    }
                    if ((i & 16) != 0) {
                        objRememberedValue4 = $composer2.rememberedValue();
                        if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                            Object value$iv1111111117 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$1$0;
                            $composer2.updateRememberedValue(value$iv1111111117);
                            obj4 = value$iv1111111117;
                        } else {
                            obj4 = objRememberedValue4;
                        }
                        function3 = (Function1) obj4;
                    }
                    if ((i & 32) != 0) {
                        objRememberedValue3 = $composer2.rememberedValue();
                        if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                            Object value$iv1111111118 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$2$0;
                            $composer2.updateRememberedValue(value$iv1111111118);
                            obj3 = value$iv1111111118;
                        } else {
                            obj3 = objRememberedValue3;
                        }
                        function4 = (Function0) obj3;
                    }
                    if ((i & 64) != 0) {
                        objRememberedValue2 = $composer2.rememberedValue();
                        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                            Object value$iv1111111119 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$3$0;
                            $composer2.updateRememberedValue(value$iv1111111119);
                            obj2 = value$iv1111111119;
                        } else {
                            obj2 = objRememberedValue2;
                        }
                        function5 = (Function0) obj2;
                    }
                    if ((i & 128) != 0) {
                        objRememberedValue = $composer2.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            Object value$iv11111111110 = (v0) -> {
                                return ProfileScreen$lambda$4$0(v0);
                            };
                            $composer2.updateRememberedValue(value$iv11111111110);
                            obj = value$iv11111111110;
                        } else {
                            obj = objRememberedValue;
                        }
                        function6 = (Function1) obj;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-455886037, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreen (PlatformProfileScreen.desktop.kt:14)");
                    }
                    ProfileNavigation profileNavigation110 = new ProfileNavigation(function0, function1, function2, function3, function4, function5, function6);
                    int i111110 = ProfileViewModel.$stable | (14 & $dirty);
                    int i111111 = ProfileNavigation.$stable;
                    DesktopProfileScreenKt.DesktopProfileScreen(viewModel, profileNavigation110, $composer2, i111110);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Function0<Unit> function11111111112 = function2;
                    Function1<? super ProfileListType, Unit> function11111111113 = function3;
                    Function0<Unit> function11111111114 = function4;
                    Function0<Unit> function11111111115 = function5;
                    Function1<? super Integer, Unit> function11111111116 = function6;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return ProfileScreen$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i6 = $dirty;
            i7 = 196608;
            $dirty = i6 | i7;
            if ((i & 64) != 0) {
                if (($changed & 1572864) == 0) {
                    i8 = $dirty;
                    if ($composer2.changedInstance(function5)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                }
                if ((i & 128) != 0) {
                    if (($changed & User32.WS_CAPTION) == 0) {
                        i10 = $dirty;
                        if ($composer2.changedInstance(function6)) {
                            i11 = 8388608;
                        } else {
                            i11 = 4194304;
                        }
                    }
                    if (($dirty & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            objRememberedValue5 = $composer2.rememberedValue();
                            if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                                Object value$iv11111111111 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv11111111111);
                                obj5 = value$iv11111111111;
                            } else {
                                obj5 = objRememberedValue5;
                            }
                            function2 = (Function0) obj5;
                        }
                        if ((i & 16) != 0) {
                            objRememberedValue4 = $composer2.rememberedValue();
                            if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                                Object value$iv11111111112 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$1$0;
                                $composer2.updateRememberedValue(value$iv11111111112);
                                obj4 = value$iv11111111112;
                            } else {
                                obj4 = objRememberedValue4;
                            }
                            function3 = (Function1) obj4;
                        }
                        if ((i & 32) != 0) {
                            objRememberedValue3 = $composer2.rememberedValue();
                            if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                                Object value$iv11111111113 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$2$0;
                                $composer2.updateRememberedValue(value$iv11111111113);
                                obj3 = value$iv11111111113;
                            } else {
                                obj3 = objRememberedValue3;
                            }
                            function4 = (Function0) obj3;
                        }
                        if ((i & 64) != 0) {
                            objRememberedValue2 = $composer2.rememberedValue();
                            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                Object value$iv11111111114 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$3$0;
                                $composer2.updateRememberedValue(value$iv11111111114);
                                obj2 = value$iv11111111114;
                            } else {
                                obj2 = objRememberedValue2;
                            }
                            function5 = (Function0) obj2;
                        }
                        if ((i & 128) != 0) {
                            objRememberedValue = $composer2.rememberedValue();
                            if (objRememberedValue == Composer.Companion.getEmpty()) {
                                Object value$iv11111111115 = (v0) -> {
                                    return ProfileScreen$lambda$4$0(v0);
                                };
                                $composer2.updateRememberedValue(value$iv11111111115);
                                obj = value$iv11111111115;
                            } else {
                                obj = objRememberedValue;
                            }
                            function6 = (Function1) obj;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-455886037, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreen (PlatformProfileScreen.desktop.kt:14)");
                        }
                        ProfileNavigation profileNavigation111 = new ProfileNavigation(function0, function1, function2, function3, function4, function5, function6);
                        int i111112 = ProfileViewModel.$stable | (14 & $dirty);
                        int i111113 = ProfileNavigation.$stable;
                        DesktopProfileScreenKt.DesktopProfileScreen(viewModel, profileNavigation111, $composer2, i111112);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Function0<Unit> function11111111117 = function2;
                        Function1<? super ProfileListType, Unit> function11111111118 = function3;
                        Function0<Unit> function11111111119 = function4;
                        Function0<Unit> function111111111110 = function5;
                        Function1<? super Integer, Unit> function111111111111 = function6;
                        scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                            return ProfileScreen$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                        });
                    }
                }
                i10 = $dirty;
                i11 = User32.WS_CAPTION;
                $dirty = i10 | i11;
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        objRememberedValue5 = $composer2.rememberedValue();
                        if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                            Object value$iv11111111116 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv11111111116);
                            obj5 = value$iv11111111116;
                        } else {
                            obj5 = objRememberedValue5;
                        }
                        function2 = (Function0) obj5;
                    }
                    if ((i & 16) != 0) {
                        objRememberedValue4 = $composer2.rememberedValue();
                        if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                            Object value$iv11111111117 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$1$0;
                            $composer2.updateRememberedValue(value$iv11111111117);
                            obj4 = value$iv11111111117;
                        } else {
                            obj4 = objRememberedValue4;
                        }
                        function3 = (Function1) obj4;
                    }
                    if ((i & 32) != 0) {
                        objRememberedValue3 = $composer2.rememberedValue();
                        if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                            Object value$iv11111111118 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$2$0;
                            $composer2.updateRememberedValue(value$iv11111111118);
                            obj3 = value$iv11111111118;
                        } else {
                            obj3 = objRememberedValue3;
                        }
                        function4 = (Function0) obj3;
                    }
                    if ((i & 64) != 0) {
                        objRememberedValue2 = $composer2.rememberedValue();
                        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                            Object value$iv11111111119 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$3$0;
                            $composer2.updateRememberedValue(value$iv11111111119);
                            obj2 = value$iv11111111119;
                        } else {
                            obj2 = objRememberedValue2;
                        }
                        function5 = (Function0) obj2;
                    }
                    if ((i & 128) != 0) {
                        objRememberedValue = $composer2.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            Object value$iv111111111110 = (v0) -> {
                                return ProfileScreen$lambda$4$0(v0);
                            };
                            $composer2.updateRememberedValue(value$iv111111111110);
                            obj = value$iv111111111110;
                        } else {
                            obj = objRememberedValue;
                        }
                        function6 = (Function1) obj;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-455886037, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreen (PlatformProfileScreen.desktop.kt:14)");
                    }
                    ProfileNavigation profileNavigation112 = new ProfileNavigation(function0, function1, function2, function3, function4, function5, function6);
                    int i111114 = ProfileViewModel.$stable | (14 & $dirty);
                    int i111115 = ProfileNavigation.$stable;
                    DesktopProfileScreenKt.DesktopProfileScreen(viewModel, profileNavigation112, $composer2, i111114);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Function0<Unit> function111111111112 = function2;
                    Function1<? super ProfileListType, Unit> function111111111113 = function3;
                    Function0<Unit> function111111111114 = function4;
                    Function0<Unit> function111111111115 = function5;
                    Function1<? super Integer, Unit> function111111111116 = function6;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return ProfileScreen$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i8 = $dirty;
            i9 = 1572864;
            $dirty = i8 | i9;
            if ((i & 128) != 0) {
                if (($changed & User32.WS_CAPTION) == 0) {
                    i10 = $dirty;
                    if ($composer2.changedInstance(function6)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                }
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        objRememberedValue5 = $composer2.rememberedValue();
                        if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                            Object value$iv111111111111 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv111111111111);
                            obj5 = value$iv111111111111;
                        } else {
                            obj5 = objRememberedValue5;
                        }
                        function2 = (Function0) obj5;
                    }
                    if ((i & 16) != 0) {
                        objRememberedValue4 = $composer2.rememberedValue();
                        if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                            Object value$iv111111111112 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$1$0;
                            $composer2.updateRememberedValue(value$iv111111111112);
                            obj4 = value$iv111111111112;
                        } else {
                            obj4 = objRememberedValue4;
                        }
                        function3 = (Function1) obj4;
                    }
                    if ((i & 32) != 0) {
                        objRememberedValue3 = $composer2.rememberedValue();
                        if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                            Object value$iv111111111113 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$2$0;
                            $composer2.updateRememberedValue(value$iv111111111113);
                            obj3 = value$iv111111111113;
                        } else {
                            obj3 = objRememberedValue3;
                        }
                        function4 = (Function0) obj3;
                    }
                    if ((i & 64) != 0) {
                        objRememberedValue2 = $composer2.rememberedValue();
                        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                            Object value$iv111111111114 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$3$0;
                            $composer2.updateRememberedValue(value$iv111111111114);
                            obj2 = value$iv111111111114;
                        } else {
                            obj2 = objRememberedValue2;
                        }
                        function5 = (Function0) obj2;
                    }
                    if ((i & 128) != 0) {
                        objRememberedValue = $composer2.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            Object value$iv111111111115 = (v0) -> {
                                return ProfileScreen$lambda$4$0(v0);
                            };
                            $composer2.updateRememberedValue(value$iv111111111115);
                            obj = value$iv111111111115;
                        } else {
                            obj = objRememberedValue;
                        }
                        function6 = (Function1) obj;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-455886037, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreen (PlatformProfileScreen.desktop.kt:14)");
                    }
                    ProfileNavigation profileNavigation113 = new ProfileNavigation(function0, function1, function2, function3, function4, function5, function6);
                    int i111116 = ProfileViewModel.$stable | (14 & $dirty);
                    int i111117 = ProfileNavigation.$stable;
                    DesktopProfileScreenKt.DesktopProfileScreen(viewModel, profileNavigation113, $composer2, i111116);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Function0<Unit> function111111111117 = function2;
                    Function1<? super ProfileListType, Unit> function111111111118 = function3;
                    Function0<Unit> function111111111119 = function4;
                    Function0<Unit> function1111111111110 = function5;
                    Function1<? super Integer, Unit> function1111111111111 = function6;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return ProfileScreen$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i10 = $dirty;
            i11 = User32.WS_CAPTION;
            $dirty = i10 | i11;
            if (($dirty & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    objRememberedValue5 = $composer2.rememberedValue();
                    if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                        Object value$iv111111111116 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$0$0;
                        $composer2.updateRememberedValue(value$iv111111111116);
                        obj5 = value$iv111111111116;
                    } else {
                        obj5 = objRememberedValue5;
                    }
                    function2 = (Function0) obj5;
                }
                if ((i & 16) != 0) {
                    objRememberedValue4 = $composer2.rememberedValue();
                    if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                        Object value$iv111111111117 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$1$0;
                        $composer2.updateRememberedValue(value$iv111111111117);
                        obj4 = value$iv111111111117;
                    } else {
                        obj4 = objRememberedValue4;
                    }
                    function3 = (Function1) obj4;
                }
                if ((i & 32) != 0) {
                    objRememberedValue3 = $composer2.rememberedValue();
                    if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                        Object value$iv111111111118 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$2$0;
                        $composer2.updateRememberedValue(value$iv111111111118);
                        obj3 = value$iv111111111118;
                    } else {
                        obj3 = objRememberedValue3;
                    }
                    function4 = (Function0) obj3;
                }
                if ((i & 64) != 0) {
                    objRememberedValue2 = $composer2.rememberedValue();
                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                        Object value$iv111111111119 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$3$0;
                        $composer2.updateRememberedValue(value$iv111111111119);
                        obj2 = value$iv111111111119;
                    } else {
                        obj2 = objRememberedValue2;
                    }
                    function5 = (Function0) obj2;
                }
                if ((i & 128) != 0) {
                    objRememberedValue = $composer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        Object value$iv1111111111110 = (v0) -> {
                            return ProfileScreen$lambda$4$0(v0);
                        };
                        $composer2.updateRememberedValue(value$iv1111111111110);
                        obj = value$iv1111111111110;
                    } else {
                        obj = objRememberedValue;
                    }
                    function6 = (Function1) obj;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-455886037, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreen (PlatformProfileScreen.desktop.kt:14)");
                }
                ProfileNavigation profileNavigation114 = new ProfileNavigation(function0, function1, function2, function3, function4, function5, function6);
                int i111118 = ProfileViewModel.$stable | (14 & $dirty);
                int i111119 = ProfileNavigation.$stable;
                DesktopProfileScreenKt.DesktopProfileScreen(viewModel, profileNavigation114, $composer2, i111118);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Function0<Unit> function1111111111112 = function2;
                Function1<? super ProfileListType, Unit> function1111111111113 = function3;
                Function0<Unit> function1111111111114 = function4;
                Function0<Unit> function1111111111115 = function5;
                Function1<? super Integer, Unit> function1111111111116 = function6;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return ProfileScreen$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
        }
        i4 = $dirty;
        i5 = 24576;
        $dirty = i4 | i5;
        if ((i & 32) != 0) {
            if (($changed & 196608) == 0) {
                i6 = $dirty;
                if ($composer2.changedInstance(function4)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
            }
            if ((i & 64) != 0) {
                if (($changed & 1572864) == 0) {
                    i8 = $dirty;
                    if ($composer2.changedInstance(function5)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                }
                if ((i & 128) != 0) {
                    if (($changed & User32.WS_CAPTION) == 0) {
                        i10 = $dirty;
                        if ($composer2.changedInstance(function6)) {
                            i11 = 8388608;
                        } else {
                            i11 = 4194304;
                        }
                    }
                    if (($dirty & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            objRememberedValue5 = $composer2.rememberedValue();
                            if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                                Object value$iv1111111111111 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv1111111111111);
                                obj5 = value$iv1111111111111;
                            } else {
                                obj5 = objRememberedValue5;
                            }
                            function2 = (Function0) obj5;
                        }
                        if ((i & 16) != 0) {
                            objRememberedValue4 = $composer2.rememberedValue();
                            if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                                Object value$iv1111111111112 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$1$0;
                                $composer2.updateRememberedValue(value$iv1111111111112);
                                obj4 = value$iv1111111111112;
                            } else {
                                obj4 = objRememberedValue4;
                            }
                            function3 = (Function1) obj4;
                        }
                        if ((i & 32) != 0) {
                            objRememberedValue3 = $composer2.rememberedValue();
                            if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                                Object value$iv1111111111113 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$2$0;
                                $composer2.updateRememberedValue(value$iv1111111111113);
                                obj3 = value$iv1111111111113;
                            } else {
                                obj3 = objRememberedValue3;
                            }
                            function4 = (Function0) obj3;
                        }
                        if ((i & 64) != 0) {
                            objRememberedValue2 = $composer2.rememberedValue();
                            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                Object value$iv1111111111114 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$3$0;
                                $composer2.updateRememberedValue(value$iv1111111111114);
                                obj2 = value$iv1111111111114;
                            } else {
                                obj2 = objRememberedValue2;
                            }
                            function5 = (Function0) obj2;
                        }
                        if ((i & 128) != 0) {
                            objRememberedValue = $composer2.rememberedValue();
                            if (objRememberedValue == Composer.Companion.getEmpty()) {
                                Object value$iv1111111111115 = (v0) -> {
                                    return ProfileScreen$lambda$4$0(v0);
                                };
                                $composer2.updateRememberedValue(value$iv1111111111115);
                                obj = value$iv1111111111115;
                            } else {
                                obj = objRememberedValue;
                            }
                            function6 = (Function1) obj;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-455886037, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreen (PlatformProfileScreen.desktop.kt:14)");
                        }
                        ProfileNavigation profileNavigation115 = new ProfileNavigation(function0, function1, function2, function3, function4, function5, function6);
                        int i1111110 = ProfileViewModel.$stable | (14 & $dirty);
                        int i1111111 = ProfileNavigation.$stable;
                        DesktopProfileScreenKt.DesktopProfileScreen(viewModel, profileNavigation115, $composer2, i1111110);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Function0<Unit> function1111111111117 = function2;
                        Function1<? super ProfileListType, Unit> function1111111111118 = function3;
                        Function0<Unit> function1111111111119 = function4;
                        Function0<Unit> function11111111111110 = function5;
                        Function1<? super Integer, Unit> function11111111111111 = function6;
                        scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                            return ProfileScreen$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                        });
                    }
                }
                i10 = $dirty;
                i11 = User32.WS_CAPTION;
                $dirty = i10 | i11;
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        objRememberedValue5 = $composer2.rememberedValue();
                        if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                            Object value$iv1111111111116 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv1111111111116);
                            obj5 = value$iv1111111111116;
                        } else {
                            obj5 = objRememberedValue5;
                        }
                        function2 = (Function0) obj5;
                    }
                    if ((i & 16) != 0) {
                        objRememberedValue4 = $composer2.rememberedValue();
                        if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                            Object value$iv1111111111117 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$1$0;
                            $composer2.updateRememberedValue(value$iv1111111111117);
                            obj4 = value$iv1111111111117;
                        } else {
                            obj4 = objRememberedValue4;
                        }
                        function3 = (Function1) obj4;
                    }
                    if ((i & 32) != 0) {
                        objRememberedValue3 = $composer2.rememberedValue();
                        if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                            Object value$iv1111111111118 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$2$0;
                            $composer2.updateRememberedValue(value$iv1111111111118);
                            obj3 = value$iv1111111111118;
                        } else {
                            obj3 = objRememberedValue3;
                        }
                        function4 = (Function0) obj3;
                    }
                    if ((i & 64) != 0) {
                        objRememberedValue2 = $composer2.rememberedValue();
                        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                            Object value$iv1111111111119 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$3$0;
                            $composer2.updateRememberedValue(value$iv1111111111119);
                            obj2 = value$iv1111111111119;
                        } else {
                            obj2 = objRememberedValue2;
                        }
                        function5 = (Function0) obj2;
                    }
                    if ((i & 128) != 0) {
                        objRememberedValue = $composer2.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            Object value$iv11111111111110 = (v0) -> {
                                return ProfileScreen$lambda$4$0(v0);
                            };
                            $composer2.updateRememberedValue(value$iv11111111111110);
                            obj = value$iv11111111111110;
                        } else {
                            obj = objRememberedValue;
                        }
                        function6 = (Function1) obj;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-455886037, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreen (PlatformProfileScreen.desktop.kt:14)");
                    }
                    ProfileNavigation profileNavigation116 = new ProfileNavigation(function0, function1, function2, function3, function4, function5, function6);
                    int i1111112 = ProfileViewModel.$stable | (14 & $dirty);
                    int i1111113 = ProfileNavigation.$stable;
                    DesktopProfileScreenKt.DesktopProfileScreen(viewModel, profileNavigation116, $composer2, i1111112);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Function0<Unit> function11111111111112 = function2;
                    Function1<? super ProfileListType, Unit> function11111111111113 = function3;
                    Function0<Unit> function11111111111114 = function4;
                    Function0<Unit> function11111111111115 = function5;
                    Function1<? super Integer, Unit> function11111111111116 = function6;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return ProfileScreen$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i8 = $dirty;
            i9 = 1572864;
            $dirty = i8 | i9;
            if ((i & 128) != 0) {
                if (($changed & User32.WS_CAPTION) == 0) {
                    i10 = $dirty;
                    if ($composer2.changedInstance(function6)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                }
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        objRememberedValue5 = $composer2.rememberedValue();
                        if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                            Object value$iv11111111111111 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv11111111111111);
                            obj5 = value$iv11111111111111;
                        } else {
                            obj5 = objRememberedValue5;
                        }
                        function2 = (Function0) obj5;
                    }
                    if ((i & 16) != 0) {
                        objRememberedValue4 = $composer2.rememberedValue();
                        if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                            Object value$iv11111111111112 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$1$0;
                            $composer2.updateRememberedValue(value$iv11111111111112);
                            obj4 = value$iv11111111111112;
                        } else {
                            obj4 = objRememberedValue4;
                        }
                        function3 = (Function1) obj4;
                    }
                    if ((i & 32) != 0) {
                        objRememberedValue3 = $composer2.rememberedValue();
                        if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                            Object value$iv11111111111113 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$2$0;
                            $composer2.updateRememberedValue(value$iv11111111111113);
                            obj3 = value$iv11111111111113;
                        } else {
                            obj3 = objRememberedValue3;
                        }
                        function4 = (Function0) obj3;
                    }
                    if ((i & 64) != 0) {
                        objRememberedValue2 = $composer2.rememberedValue();
                        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                            Object value$iv11111111111114 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$3$0;
                            $composer2.updateRememberedValue(value$iv11111111111114);
                            obj2 = value$iv11111111111114;
                        } else {
                            obj2 = objRememberedValue2;
                        }
                        function5 = (Function0) obj2;
                    }
                    if ((i & 128) != 0) {
                        objRememberedValue = $composer2.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            Object value$iv11111111111115 = (v0) -> {
                                return ProfileScreen$lambda$4$0(v0);
                            };
                            $composer2.updateRememberedValue(value$iv11111111111115);
                            obj = value$iv11111111111115;
                        } else {
                            obj = objRememberedValue;
                        }
                        function6 = (Function1) obj;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-455886037, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreen (PlatformProfileScreen.desktop.kt:14)");
                    }
                    ProfileNavigation profileNavigation117 = new ProfileNavigation(function0, function1, function2, function3, function4, function5, function6);
                    int i1111114 = ProfileViewModel.$stable | (14 & $dirty);
                    int i1111115 = ProfileNavigation.$stable;
                    DesktopProfileScreenKt.DesktopProfileScreen(viewModel, profileNavigation117, $composer2, i1111114);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Function0<Unit> function11111111111117 = function2;
                    Function1<? super ProfileListType, Unit> function11111111111118 = function3;
                    Function0<Unit> function11111111111119 = function4;
                    Function0<Unit> function111111111111110 = function5;
                    Function1<? super Integer, Unit> function111111111111111 = function6;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return ProfileScreen$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i10 = $dirty;
            i11 = User32.WS_CAPTION;
            $dirty = i10 | i11;
            if (($dirty & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    objRememberedValue5 = $composer2.rememberedValue();
                    if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                        Object value$iv11111111111116 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$0$0;
                        $composer2.updateRememberedValue(value$iv11111111111116);
                        obj5 = value$iv11111111111116;
                    } else {
                        obj5 = objRememberedValue5;
                    }
                    function2 = (Function0) obj5;
                }
                if ((i & 16) != 0) {
                    objRememberedValue4 = $composer2.rememberedValue();
                    if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                        Object value$iv11111111111117 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$1$0;
                        $composer2.updateRememberedValue(value$iv11111111111117);
                        obj4 = value$iv11111111111117;
                    } else {
                        obj4 = objRememberedValue4;
                    }
                    function3 = (Function1) obj4;
                }
                if ((i & 32) != 0) {
                    objRememberedValue3 = $composer2.rememberedValue();
                    if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                        Object value$iv11111111111118 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$2$0;
                        $composer2.updateRememberedValue(value$iv11111111111118);
                        obj3 = value$iv11111111111118;
                    } else {
                        obj3 = objRememberedValue3;
                    }
                    function4 = (Function0) obj3;
                }
                if ((i & 64) != 0) {
                    objRememberedValue2 = $composer2.rememberedValue();
                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                        Object value$iv11111111111119 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$3$0;
                        $composer2.updateRememberedValue(value$iv11111111111119);
                        obj2 = value$iv11111111111119;
                    } else {
                        obj2 = objRememberedValue2;
                    }
                    function5 = (Function0) obj2;
                }
                if ((i & 128) != 0) {
                    objRememberedValue = $composer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        Object value$iv111111111111110 = (v0) -> {
                            return ProfileScreen$lambda$4$0(v0);
                        };
                        $composer2.updateRememberedValue(value$iv111111111111110);
                        obj = value$iv111111111111110;
                    } else {
                        obj = objRememberedValue;
                    }
                    function6 = (Function1) obj;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-455886037, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreen (PlatformProfileScreen.desktop.kt:14)");
                }
                ProfileNavigation profileNavigation118 = new ProfileNavigation(function0, function1, function2, function3, function4, function5, function6);
                int i1111116 = ProfileViewModel.$stable | (14 & $dirty);
                int i1111117 = ProfileNavigation.$stable;
                DesktopProfileScreenKt.DesktopProfileScreen(viewModel, profileNavigation118, $composer2, i1111116);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Function0<Unit> function111111111111112 = function2;
                Function1<? super ProfileListType, Unit> function111111111111113 = function3;
                Function0<Unit> function111111111111114 = function4;
                Function0<Unit> function111111111111115 = function5;
                Function1<? super Integer, Unit> function111111111111116 = function6;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return ProfileScreen$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
        }
        i6 = $dirty;
        i7 = 196608;
        $dirty = i6 | i7;
        if ((i & 64) != 0) {
            if (($changed & 1572864) == 0) {
                i8 = $dirty;
                if ($composer2.changedInstance(function5)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
            }
            if ((i & 128) != 0) {
                if (($changed & User32.WS_CAPTION) == 0) {
                    i10 = $dirty;
                    if ($composer2.changedInstance(function6)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                }
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        objRememberedValue5 = $composer2.rememberedValue();
                        if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                            Object value$iv111111111111111 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv111111111111111);
                            obj5 = value$iv111111111111111;
                        } else {
                            obj5 = objRememberedValue5;
                        }
                        function2 = (Function0) obj5;
                    }
                    if ((i & 16) != 0) {
                        objRememberedValue4 = $composer2.rememberedValue();
                        if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                            Object value$iv111111111111112 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$1$0;
                            $composer2.updateRememberedValue(value$iv111111111111112);
                            obj4 = value$iv111111111111112;
                        } else {
                            obj4 = objRememberedValue4;
                        }
                        function3 = (Function1) obj4;
                    }
                    if ((i & 32) != 0) {
                        objRememberedValue3 = $composer2.rememberedValue();
                        if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                            Object value$iv111111111111113 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$2$0;
                            $composer2.updateRememberedValue(value$iv111111111111113);
                            obj3 = value$iv111111111111113;
                        } else {
                            obj3 = objRememberedValue3;
                        }
                        function4 = (Function0) obj3;
                    }
                    if ((i & 64) != 0) {
                        objRememberedValue2 = $composer2.rememberedValue();
                        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                            Object value$iv111111111111114 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$3$0;
                            $composer2.updateRememberedValue(value$iv111111111111114);
                            obj2 = value$iv111111111111114;
                        } else {
                            obj2 = objRememberedValue2;
                        }
                        function5 = (Function0) obj2;
                    }
                    if ((i & 128) != 0) {
                        objRememberedValue = $composer2.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            Object value$iv111111111111115 = (v0) -> {
                                return ProfileScreen$lambda$4$0(v0);
                            };
                            $composer2.updateRememberedValue(value$iv111111111111115);
                            obj = value$iv111111111111115;
                        } else {
                            obj = objRememberedValue;
                        }
                        function6 = (Function1) obj;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-455886037, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreen (PlatformProfileScreen.desktop.kt:14)");
                    }
                    ProfileNavigation profileNavigation119 = new ProfileNavigation(function0, function1, function2, function3, function4, function5, function6);
                    int i1111118 = ProfileViewModel.$stable | (14 & $dirty);
                    int i1111119 = ProfileNavigation.$stable;
                    DesktopProfileScreenKt.DesktopProfileScreen(viewModel, profileNavigation119, $composer2, i1111118);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Function0<Unit> function111111111111117 = function2;
                    Function1<? super ProfileListType, Unit> function111111111111118 = function3;
                    Function0<Unit> function111111111111119 = function4;
                    Function0<Unit> function1111111111111110 = function5;
                    Function1<? super Integer, Unit> function1111111111111111 = function6;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return ProfileScreen$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i10 = $dirty;
            i11 = User32.WS_CAPTION;
            $dirty = i10 | i11;
            if (($dirty & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    objRememberedValue5 = $composer2.rememberedValue();
                    if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                        Object value$iv111111111111116 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$0$0;
                        $composer2.updateRememberedValue(value$iv111111111111116);
                        obj5 = value$iv111111111111116;
                    } else {
                        obj5 = objRememberedValue5;
                    }
                    function2 = (Function0) obj5;
                }
                if ((i & 16) != 0) {
                    objRememberedValue4 = $composer2.rememberedValue();
                    if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                        Object value$iv111111111111117 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$1$0;
                        $composer2.updateRememberedValue(value$iv111111111111117);
                        obj4 = value$iv111111111111117;
                    } else {
                        obj4 = objRememberedValue4;
                    }
                    function3 = (Function1) obj4;
                }
                if ((i & 32) != 0) {
                    objRememberedValue3 = $composer2.rememberedValue();
                    if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                        Object value$iv111111111111118 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$2$0;
                        $composer2.updateRememberedValue(value$iv111111111111118);
                        obj3 = value$iv111111111111118;
                    } else {
                        obj3 = objRememberedValue3;
                    }
                    function4 = (Function0) obj3;
                }
                if ((i & 64) != 0) {
                    objRememberedValue2 = $composer2.rememberedValue();
                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                        Object value$iv111111111111119 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$3$0;
                        $composer2.updateRememberedValue(value$iv111111111111119);
                        obj2 = value$iv111111111111119;
                    } else {
                        obj2 = objRememberedValue2;
                    }
                    function5 = (Function0) obj2;
                }
                if ((i & 128) != 0) {
                    objRememberedValue = $composer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        Object value$iv1111111111111110 = (v0) -> {
                            return ProfileScreen$lambda$4$0(v0);
                        };
                        $composer2.updateRememberedValue(value$iv1111111111111110);
                        obj = value$iv1111111111111110;
                    } else {
                        obj = objRememberedValue;
                    }
                    function6 = (Function1) obj;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-455886037, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreen (PlatformProfileScreen.desktop.kt:14)");
                }
                ProfileNavigation profileNavigation1110 = new ProfileNavigation(function0, function1, function2, function3, function4, function5, function6);
                int i11111110 = ProfileViewModel.$stable | (14 & $dirty);
                int i11111111 = ProfileNavigation.$stable;
                DesktopProfileScreenKt.DesktopProfileScreen(viewModel, profileNavigation1110, $composer2, i11111110);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Function0<Unit> function1111111111111112 = function2;
                Function1<? super ProfileListType, Unit> function1111111111111113 = function3;
                Function0<Unit> function1111111111111114 = function4;
                Function0<Unit> function1111111111111115 = function5;
                Function1<? super Integer, Unit> function1111111111111116 = function6;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return ProfileScreen$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
        }
        i8 = $dirty;
        i9 = 1572864;
        $dirty = i8 | i9;
        if ((i & 128) != 0) {
            if (($changed & User32.WS_CAPTION) == 0) {
                i10 = $dirty;
                if ($composer2.changedInstance(function6)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
            }
            if (($dirty & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    objRememberedValue5 = $composer2.rememberedValue();
                    if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                        Object value$iv1111111111111111 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$0$0;
                        $composer2.updateRememberedValue(value$iv1111111111111111);
                        obj5 = value$iv1111111111111111;
                    } else {
                        obj5 = objRememberedValue5;
                    }
                    function2 = (Function0) obj5;
                }
                if ((i & 16) != 0) {
                    objRememberedValue4 = $composer2.rememberedValue();
                    if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                        Object value$iv1111111111111112 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$1$0;
                        $composer2.updateRememberedValue(value$iv1111111111111112);
                        obj4 = value$iv1111111111111112;
                    } else {
                        obj4 = objRememberedValue4;
                    }
                    function3 = (Function1) obj4;
                }
                if ((i & 32) != 0) {
                    objRememberedValue3 = $composer2.rememberedValue();
                    if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                        Object value$iv1111111111111113 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$2$0;
                        $composer2.updateRememberedValue(value$iv1111111111111113);
                        obj3 = value$iv1111111111111113;
                    } else {
                        obj3 = objRememberedValue3;
                    }
                    function4 = (Function0) obj3;
                }
                if ((i & 64) != 0) {
                    objRememberedValue2 = $composer2.rememberedValue();
                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                        Object value$iv1111111111111114 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$3$0;
                        $composer2.updateRememberedValue(value$iv1111111111111114);
                        obj2 = value$iv1111111111111114;
                    } else {
                        obj2 = objRememberedValue2;
                    }
                    function5 = (Function0) obj2;
                }
                if ((i & 128) != 0) {
                    objRememberedValue = $composer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        Object value$iv1111111111111115 = (v0) -> {
                            return ProfileScreen$lambda$4$0(v0);
                        };
                        $composer2.updateRememberedValue(value$iv1111111111111115);
                        obj = value$iv1111111111111115;
                    } else {
                        obj = objRememberedValue;
                    }
                    function6 = (Function1) obj;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-455886037, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreen (PlatformProfileScreen.desktop.kt:14)");
                }
                ProfileNavigation profileNavigation1111 = new ProfileNavigation(function0, function1, function2, function3, function4, function5, function6);
                int i11111112 = ProfileViewModel.$stable | (14 & $dirty);
                int i11111113 = ProfileNavigation.$stable;
                DesktopProfileScreenKt.DesktopProfileScreen(viewModel, profileNavigation1111, $composer2, i11111112);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Function0<Unit> function1111111111111117 = function2;
                Function1<? super ProfileListType, Unit> function1111111111111118 = function3;
                Function0<Unit> function1111111111111119 = function4;
                Function0<Unit> function11111111111111110 = function5;
                Function1<? super Integer, Unit> function11111111111111111 = function6;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return ProfileScreen$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
        }
        i10 = $dirty;
        i11 = User32.WS_CAPTION;
        $dirty = i10 | i11;
        if (($dirty & 4793491) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 8) != 0) {
                objRememberedValue5 = $composer2.rememberedValue();
                if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                    Object value$iv1111111111111116 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$0$0;
                    $composer2.updateRememberedValue(value$iv1111111111111116);
                    obj5 = value$iv1111111111111116;
                } else {
                    obj5 = objRememberedValue5;
                }
                function2 = (Function0) obj5;
            }
            if ((i & 16) != 0) {
                objRememberedValue4 = $composer2.rememberedValue();
                if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                    Object value$iv1111111111111117 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$1$0;
                    $composer2.updateRememberedValue(value$iv1111111111111117);
                    obj4 = value$iv1111111111111117;
                } else {
                    obj4 = objRememberedValue4;
                }
                function3 = (Function1) obj4;
            }
            if ((i & 32) != 0) {
                objRememberedValue3 = $composer2.rememberedValue();
                if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                    Object value$iv1111111111111118 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$2$0;
                    $composer2.updateRememberedValue(value$iv1111111111111118);
                    obj3 = value$iv1111111111111118;
                } else {
                    obj3 = objRememberedValue3;
                }
                function4 = (Function0) obj3;
            }
            if ((i & 64) != 0) {
                objRememberedValue2 = $composer2.rememberedValue();
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    Object value$iv1111111111111119 = PlatformProfileScreen_desktopKt::ProfileScreen$lambda$3$0;
                    $composer2.updateRememberedValue(value$iv1111111111111119);
                    obj2 = value$iv1111111111111119;
                } else {
                    obj2 = objRememberedValue2;
                }
                function5 = (Function0) obj2;
            }
            if ((i & 128) != 0) {
                objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object value$iv11111111111111110 = (v0) -> {
                        return ProfileScreen$lambda$4$0(v0);
                    };
                    $composer2.updateRememberedValue(value$iv11111111111111110);
                    obj = value$iv11111111111111110;
                } else {
                    obj = objRememberedValue;
                }
                function6 = (Function1) obj;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-455886037, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreen (PlatformProfileScreen.desktop.kt:14)");
            }
            ProfileNavigation profileNavigation1112 = new ProfileNavigation(function0, function1, function2, function3, function4, function5, function6);
            int i11111114 = ProfileViewModel.$stable | (14 & $dirty);
            int i11111115 = ProfileNavigation.$stable;
            DesktopProfileScreenKt.DesktopProfileScreen(viewModel, profileNavigation1112, $composer2, i11111114);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Function0<Unit> function11111111111111112 = function2;
            Function1<? super ProfileListType, Unit> function11111111111111113 = function3;
            Function0<Unit> function11111111111111114 = function4;
            Function0<Unit> function11111111111111115 = function5;
            Function1<? super Integer, Unit> function11111111111111116 = function6;
            scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                return ProfileScreen$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
            });
        }
    }

    private static final Unit ProfileScreen$lambda$4$0(int it) {
        return Unit.INSTANCE;
    }
}
