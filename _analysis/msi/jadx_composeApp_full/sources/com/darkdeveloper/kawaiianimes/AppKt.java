package com.darkdeveloper.kawaiianimes;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import com.darkdeveloper.kawaiianimes.data.remote.dns.DohRuntimeConfig;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager;
import com.darkdeveloper.kawaiianimes.data.session.SessionState;
import com.darkdeveloper.kawaiianimes.data.update.UpdateChecker;
import com.darkdeveloper.kawaiianimes.data.update.UpdateInfo;
import com.darkdeveloper.kawaiianimes.domain.service.FirebaseService;
import com.darkdeveloper.kawaiianimes.ui.branding.SeasonalBranding_desktopKt;
import com.darkdeveloper.kawaiianimes.ui.components.CatalogStartupGateKt;
import com.darkdeveloper.kawaiianimes.ui.components.UpdateScreenKt;
import com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationKt;
import com.darkdeveloper.kawaiianimes.ui.theme.KawaiiThemeKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: App.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/AppKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001ai\u0010\u0000\u001a\u00020\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bH\u0007b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0002\u0010\u000b\u001a\u0011\u0010\u0010\u001a\u00020\u0011H\u0003b\u0002\b\f¢\u0006\u0002\u0010\u0012¨\u0006\u0013²\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u0084\u0002²\u0006\f\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u008a\u008e\u0002²\u0006\n\u0010\u0018\u001a\u00020\bX\u008a\u008e\u0002"}, d2 = {"App", "", "navigateTo", "", "onNavigationConsumed", "Lkotlin/Function0;", "onSplashAnimationFinished", "isChristmasSeason", "", "startSplashAnimation", "startupRuntimeEnabled", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZZZLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "rememberStartupRuntimeState", "Lcom/darkdeveloper/kawaiianimes/StartupRuntimeState;", "(Landroidx/compose/runtime/Composer;I)Lcom/darkdeveloper/kawaiianimes/StartupRuntimeState;", "KawaiiAnimesKMP:composeApp", "sessionState", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionState;", "updateInfo", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInfo;", "updateChecked"})
@SourceDebugExtension({"SMAP\nApp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 App.kt\ncom/darkdeveloper/kawaiianimes/AppKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Inject.kt\norg/koin/compose/InjectKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,121:1\n1047#2,6:122\n1047#2,6:128\n1128#2,3:139\n1131#2,3:143\n1128#2,3:151\n1131#2,3:155\n1128#2,3:163\n1131#2,3:167\n1128#2,3:175\n1131#2,3:179\n1047#2,6:182\n1047#2,6:188\n1047#2,6:194\n1047#2,6:200\n90#3:134\n88#3,4:135\n92#3:142\n90#3:146\n88#3,4:147\n92#3:154\n90#3:158\n88#3,4:159\n92#3:166\n90#3:170\n88#3,4:171\n92#3:178\n85#4:206\n85#4:207\n117#4,2:208\n85#4:210\n117#4,2:211\n*S KotlinDebug\n*F\n+ 1 App.kt\ncom/darkdeveloper/kawaiianimes/AppKt\n*L\n50#1:122,6\n51#1:128,6\n94#1:139,3\n94#1:143,3\n95#1:151,3\n95#1:155,3\n96#1:163,3\n96#1:167,3\n97#1:175,3\n97#1:179,3\n99#1:182,6\n100#1:188,6\n102#1:194,6\n106#1:200,6\n94#1:134\n94#1:135,4\n94#1:142\n95#1:146\n95#1:147,4\n95#1:154\n96#1:158\n96#1:159,4\n96#1:166\n97#1:170\n97#1:171,4\n97#1:178\n98#1:206\n99#1:207\n99#1:208,2\n100#1:210\n100#1:211,2\n*E\n"})
public final class AppKt {
    private static final Unit App$lambda$3(String $navigateTo, Function0 $onNavigationConsumed, Function0 $onSplashAnimationFinished, boolean $isChristmasSeason, boolean $startSplashAnimation, boolean $startupRuntimeEnabled, int $$changed, int $$default, Composer $composer, int $force) {
        App($navigateTo, $onNavigationConsumed, $onSplashAnimationFinished, $isChristmasSeason, $startSplashAnimation, $startupRuntimeEnabled, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit App$lambda$0$0() {
        return Unit.INSTANCE;
    }

    private static final Unit App$lambda$1$0() {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0229  */
    /* JADX WARN: Code duplicated, block: B:106:0x025d  */
    /* JADX WARN: Code duplicated, block: B:109:0x026f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0287 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0041  */
    /* JADX WARN: Code duplicated, block: B:15:0x0048  */
    /* JADX WARN: Code duplicated, block: B:17:0x0050  */
    /* JADX WARN: Code duplicated, block: B:19:0x005d  */
    /* JADX WARN: Code duplicated, block: B:20:0x0062  */
    /* JADX WARN: Code duplicated, block: B:24:0x006e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    /* JADX WARN: Code duplicated, block: B:27:0x007f  */
    /* JADX WARN: Code duplicated, block: B:29:0x008c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0092  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00db  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:54:0x0104  */
    /* JADX WARN: Code duplicated, block: B:56:0x010c  */
    /* JADX WARN: Code duplicated, block: B:58:0x011a  */
    /* JADX WARN: Code duplicated, block: B:59:0x011f  */
    /* JADX WARN: Code duplicated, block: B:63:0x0130  */
    /* JADX WARN: Code duplicated, block: B:64:0x0134  */
    /* JADX WARN: Code duplicated, block: B:67:0x0141  */
    /* JADX WARN: Code duplicated, block: B:69:0x014f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0159  */
    /* JADX WARN: Code duplicated, block: B:73:0x0160  */
    /* JADX WARN: Code duplicated, block: B:76:0x0169  */
    /* JADX WARN: Code duplicated, block: B:78:0x017f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0194  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:86:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:90:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:93:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:96:0x01ff  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 724205523, startOffset = 1972, endOffset = 3265)
    @Composable
    public static final void App(String navigateTo, Function0<Unit> function0, Function0<Unit> function1, boolean isChristmasSeason, boolean startSplashAnimation, boolean startupRuntimeEnabled, Composer $composer, int $changed, int i) {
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
        int i12;
        Composer $composer2 = $composer.startRestartGroup(724205523);
        int $dirty = $changed;
        if ((i & 1) == 0) {
            if (($changed & 6) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(navigateTo) ? 4 : 2;
            }
            if ((i & 2) != 0) {
                if (($changed & 48) == 0) {
                    i4 = $dirty;
                    if ($composer2.changedInstance(function0)) {
                        i5 = 32;
                    } else {
                        i5 = 16;
                    }
                }
                if ((i & 4) != 0) {
                    if (($changed & 384) == 0) {
                        i6 = $dirty;
                        if ($composer2.changedInstance(function1)) {
                            i7 = 256;
                        } else {
                            i7 = 128;
                        }
                    }
                    if (($changed & 3072) == 0) {
                        int i13 = $dirty;
                        if ((i & 8) == 0 || !$composer2.changed(isChristmasSeason)) {
                            i12 = 1024;
                        } else {
                            i12 = 2048;
                        }
                        $dirty = i13 | i12;
                    }
                    if ((i & 16) != 0) {
                        if (($changed & 24576) == 0) {
                            i8 = $dirty;
                            if ($composer2.changed(startSplashAnimation)) {
                                i9 = 16384;
                            } else {
                                i9 = 8192;
                            }
                        }
                        if ((i & 32) != 0) {
                            if (($changed & 196608) == 0) {
                                i10 = $dirty;
                                if ($composer2.changed(startupRuntimeEnabled)) {
                                    i11 = 131072;
                                } else {
                                    i11 = 65536;
                                }
                            }
                            if (($dirty & 74899) != 74898) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if ($composer2.shouldExecute(z, $dirty & 1)) {
                                $composer2.skipToGroupEnd();
                            } else {
                                $composer2.startDefaults();
                                if (($changed & 1) != 0 || $composer2.getDefaultsInvalid()) {
                                    if ((i & 1) != 0) {
                                        navigateTo = null;
                                    }
                                    if ((i & 2) != 0) {
                                        objRememberedValue2 = $composer2.rememberedValue();
                                        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                            Object value$iv = AppKt::App$lambda$0$0;
                                            $composer2.updateRememberedValue(value$iv);
                                            obj2 = value$iv;
                                        } else {
                                            obj2 = objRememberedValue2;
                                        }
                                        function0 = (Function0) obj2;
                                    }
                                    if ((i & 4) != 0) {
                                        objRememberedValue = $composer2.rememberedValue();
                                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                                            Object value$iv2 = AppKt::App$lambda$1$0;
                                            $composer2.updateRememberedValue(value$iv2);
                                            obj = value$iv2;
                                        } else {
                                            obj = objRememberedValue;
                                        }
                                        function1 = (Function0) obj;
                                    }
                                    if ((i & 8) != 0) {
                                        isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                                        $dirty &= -7169;
                                    }
                                    if ((i & 16) != 0) {
                                        startSplashAnimation = true;
                                    }
                                    if ((i & 32) != 0) {
                                        startupRuntimeEnabled = true;
                                    }
                                } else {
                                    $composer2.skipToGroupEnd();
                                    if ((i & 8) != 0) {
                                        $dirty &= -7169;
                                    }
                                }
                                $composer2.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(724205523, $dirty, -1, "com.darkdeveloper.kawaiianimes.App (App.kt:54)");
                                }
                                boolean z2 = startupRuntimeEnabled;
                                String str = navigateTo;
                                Function0<Unit> function2 = function0;
                                Function0<Unit> function3 = function1;
                                boolean z3 = isChristmasSeason;
                                boolean z4 = startSplashAnimation;
                                KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(-909250731, true, (v6, v7) -> {
                                    return App$lambda$2(r2, r3, r4, r5, r6, r7, v6, v7);
                                }, $composer2, 54), $composer2, 6);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                            }
                            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                String str2 = navigateTo;
                                Function0<Unit> function4 = function0;
                                Function0<Unit> function5 = function1;
                                boolean z5 = isChristmasSeason;
                                boolean z6 = startSplashAnimation;
                                boolean z7 = startupRuntimeEnabled;
                                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                                    return App$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                                });
                            }
                        }
                        i10 = $dirty;
                        i11 = 196608;
                        $dirty = i10 | i11;
                        if (($dirty & 74899) != 74898) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            $composer2.skipToGroupEnd();
                        } else {
                            $composer2.startDefaults();
                            if (($changed & 1) != 0) {
                                if ((i & 1) != 0) {
                                    navigateTo = null;
                                }
                                if ((i & 2) != 0) {
                                    objRememberedValue2 = $composer2.rememberedValue();
                                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                        Object value$iv3 = AppKt::App$lambda$0$0;
                                        $composer2.updateRememberedValue(value$iv3);
                                        obj2 = value$iv3;
                                    } else {
                                        obj2 = objRememberedValue2;
                                    }
                                    function0 = (Function0) obj2;
                                }
                                if ((i & 4) != 0) {
                                    objRememberedValue = $composer2.rememberedValue();
                                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                                        Object value$iv4 = AppKt::App$lambda$1$0;
                                        $composer2.updateRememberedValue(value$iv4);
                                        obj = value$iv4;
                                    } else {
                                        obj = objRememberedValue;
                                    }
                                    function1 = (Function0) obj;
                                }
                                if ((i & 8) != 0) {
                                    isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                                    $dirty &= -7169;
                                }
                                if ((i & 16) != 0) {
                                    startSplashAnimation = true;
                                }
                                if ((i & 32) != 0) {
                                    startupRuntimeEnabled = true;
                                }
                            } else {
                                if ((i & 1) != 0) {
                                    navigateTo = null;
                                }
                                if ((i & 2) != 0) {
                                    objRememberedValue2 = $composer2.rememberedValue();
                                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                        Object value$iv5 = AppKt::App$lambda$0$0;
                                        $composer2.updateRememberedValue(value$iv5);
                                        obj2 = value$iv5;
                                    } else {
                                        obj2 = objRememberedValue2;
                                    }
                                    function0 = (Function0) obj2;
                                }
                                if ((i & 4) != 0) {
                                    objRememberedValue = $composer2.rememberedValue();
                                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                                        Object value$iv6 = AppKt::App$lambda$1$0;
                                        $composer2.updateRememberedValue(value$iv6);
                                        obj = value$iv6;
                                    } else {
                                        obj = objRememberedValue;
                                    }
                                    function1 = (Function0) obj;
                                }
                                if ((i & 8) != 0) {
                                    isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                                    $dirty &= -7169;
                                }
                                if ((i & 16) != 0) {
                                    startSplashAnimation = true;
                                }
                                if ((i & 32) != 0) {
                                    startupRuntimeEnabled = true;
                                }
                            }
                            $composer2.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(724205523, $dirty, -1, "com.darkdeveloper.kawaiianimes.App (App.kt:54)");
                            }
                            boolean z8 = startupRuntimeEnabled;
                            String str3 = navigateTo;
                            Function0<Unit> function6 = function0;
                            Function0<Unit> function7 = function1;
                            boolean z9 = isChristmasSeason;
                            boolean z10 = startSplashAnimation;
                            KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(-909250731, true, (v6, v7) -> {
                                return App$lambda$2(r2, r3, r4, r5, r6, r7, v6, v7);
                            }, $composer2, 54), $composer2, 6);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            String str4 = navigateTo;
                            Function0<Unit> function8 = function0;
                            Function0<Unit> function9 = function1;
                            boolean z11 = isChristmasSeason;
                            boolean z12 = startSplashAnimation;
                            boolean z13 = startupRuntimeEnabled;
                            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                                return App$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                            });
                        }
                    }
                    i8 = $dirty;
                    i9 = 24576;
                    $dirty = i8 | i9;
                    if ((i & 32) != 0) {
                        if (($changed & 196608) == 0) {
                            i10 = $dirty;
                            if ($composer2.changed(startupRuntimeEnabled)) {
                                i11 = 131072;
                            } else {
                                i11 = 65536;
                            }
                        }
                        if (($dirty & 74899) != 74898) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            $composer2.skipToGroupEnd();
                        } else {
                            $composer2.startDefaults();
                            if (($changed & 1) != 0) {
                                if ((i & 1) != 0) {
                                    navigateTo = null;
                                }
                                if ((i & 2) != 0) {
                                    objRememberedValue2 = $composer2.rememberedValue();
                                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                        Object value$iv7 = AppKt::App$lambda$0$0;
                                        $composer2.updateRememberedValue(value$iv7);
                                        obj2 = value$iv7;
                                    } else {
                                        obj2 = objRememberedValue2;
                                    }
                                    function0 = (Function0) obj2;
                                }
                                if ((i & 4) != 0) {
                                    objRememberedValue = $composer2.rememberedValue();
                                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                                        Object value$iv8 = AppKt::App$lambda$1$0;
                                        $composer2.updateRememberedValue(value$iv8);
                                        obj = value$iv8;
                                    } else {
                                        obj = objRememberedValue;
                                    }
                                    function1 = (Function0) obj;
                                }
                                if ((i & 8) != 0) {
                                    isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                                    $dirty &= -7169;
                                }
                                if ((i & 16) != 0) {
                                    startSplashAnimation = true;
                                }
                                if ((i & 32) != 0) {
                                    startupRuntimeEnabled = true;
                                }
                            } else {
                                if ((i & 1) != 0) {
                                    navigateTo = null;
                                }
                                if ((i & 2) != 0) {
                                    objRememberedValue2 = $composer2.rememberedValue();
                                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                        Object value$iv9 = AppKt::App$lambda$0$0;
                                        $composer2.updateRememberedValue(value$iv9);
                                        obj2 = value$iv9;
                                    } else {
                                        obj2 = objRememberedValue2;
                                    }
                                    function0 = (Function0) obj2;
                                }
                                if ((i & 4) != 0) {
                                    objRememberedValue = $composer2.rememberedValue();
                                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                                        Object value$iv10 = AppKt::App$lambda$1$0;
                                        $composer2.updateRememberedValue(value$iv10);
                                        obj = value$iv10;
                                    } else {
                                        obj = objRememberedValue;
                                    }
                                    function1 = (Function0) obj;
                                }
                                if ((i & 8) != 0) {
                                    isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                                    $dirty &= -7169;
                                }
                                if ((i & 16) != 0) {
                                    startSplashAnimation = true;
                                }
                                if ((i & 32) != 0) {
                                    startupRuntimeEnabled = true;
                                }
                            }
                            $composer2.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(724205523, $dirty, -1, "com.darkdeveloper.kawaiianimes.App (App.kt:54)");
                            }
                            boolean z14 = startupRuntimeEnabled;
                            String str5 = navigateTo;
                            Function0<Unit> function10 = function0;
                            Function0<Unit> function11 = function1;
                            boolean z15 = isChristmasSeason;
                            boolean z16 = startSplashAnimation;
                            KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(-909250731, true, (v6, v7) -> {
                                return App$lambda$2(r2, r3, r4, r5, r6, r7, v6, v7);
                            }, $composer2, 54), $composer2, 6);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            String str6 = navigateTo;
                            Function0<Unit> function12 = function0;
                            Function0<Unit> function13 = function1;
                            boolean z17 = isChristmasSeason;
                            boolean z18 = startSplashAnimation;
                            boolean z19 = startupRuntimeEnabled;
                            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                                return App$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                            });
                        }
                    }
                    i10 = $dirty;
                    i11 = 196608;
                    $dirty = i10 | i11;
                    if (($dirty & 74899) != 74898) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        $composer2.skipToGroupEnd();
                    } else {
                        $composer2.startDefaults();
                        if (($changed & 1) != 0) {
                            if ((i & 1) != 0) {
                                navigateTo = null;
                            }
                            if ((i & 2) != 0) {
                                objRememberedValue2 = $composer2.rememberedValue();
                                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                    Object value$iv11 = AppKt::App$lambda$0$0;
                                    $composer2.updateRememberedValue(value$iv11);
                                    obj2 = value$iv11;
                                } else {
                                    obj2 = objRememberedValue2;
                                }
                                function0 = (Function0) obj2;
                            }
                            if ((i & 4) != 0) {
                                objRememberedValue = $composer2.rememberedValue();
                                if (objRememberedValue == Composer.Companion.getEmpty()) {
                                    Object value$iv12 = AppKt::App$lambda$1$0;
                                    $composer2.updateRememberedValue(value$iv12);
                                    obj = value$iv12;
                                } else {
                                    obj = objRememberedValue;
                                }
                                function1 = (Function0) obj;
                            }
                            if ((i & 8) != 0) {
                                isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                                $dirty &= -7169;
                            }
                            if ((i & 16) != 0) {
                                startSplashAnimation = true;
                            }
                            if ((i & 32) != 0) {
                                startupRuntimeEnabled = true;
                            }
                        } else {
                            if ((i & 1) != 0) {
                                navigateTo = null;
                            }
                            if ((i & 2) != 0) {
                                objRememberedValue2 = $composer2.rememberedValue();
                                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                    Object value$iv13 = AppKt::App$lambda$0$0;
                                    $composer2.updateRememberedValue(value$iv13);
                                    obj2 = value$iv13;
                                } else {
                                    obj2 = objRememberedValue2;
                                }
                                function0 = (Function0) obj2;
                            }
                            if ((i & 4) != 0) {
                                objRememberedValue = $composer2.rememberedValue();
                                if (objRememberedValue == Composer.Companion.getEmpty()) {
                                    Object value$iv14 = AppKt::App$lambda$1$0;
                                    $composer2.updateRememberedValue(value$iv14);
                                    obj = value$iv14;
                                } else {
                                    obj = objRememberedValue;
                                }
                                function1 = (Function0) obj;
                            }
                            if ((i & 8) != 0) {
                                isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                                $dirty &= -7169;
                            }
                            if ((i & 16) != 0) {
                                startSplashAnimation = true;
                            }
                            if ((i & 32) != 0) {
                                startupRuntimeEnabled = true;
                            }
                        }
                        $composer2.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(724205523, $dirty, -1, "com.darkdeveloper.kawaiianimes.App (App.kt:54)");
                        }
                        boolean z110 = startupRuntimeEnabled;
                        String str7 = navigateTo;
                        Function0<Unit> function14 = function0;
                        Function0<Unit> function15 = function1;
                        boolean z111 = isChristmasSeason;
                        boolean z112 = startSplashAnimation;
                        KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(-909250731, true, (v6, v7) -> {
                            return App$lambda$2(r2, r3, r4, r5, r6, r7, v6, v7);
                        }, $composer2, 54), $composer2, 6);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        String str8 = navigateTo;
                        Function0<Unit> function16 = function0;
                        Function0<Unit> function17 = function1;
                        boolean z113 = isChristmasSeason;
                        boolean z114 = startSplashAnimation;
                        boolean z115 = startupRuntimeEnabled;
                        scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                            return App$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                        });
                    }
                }
                i6 = $dirty;
                i7 = 384;
                $dirty = i6 | i7;
                if (($changed & 3072) == 0) {
                    int i14 = $dirty;
                    if ((i & 8) == 0) {
                        i12 = 1024;
                    } else {
                        i12 = 1024;
                    }
                    $dirty = i14 | i12;
                }
                if ((i & 16) != 0) {
                    if (($changed & 24576) == 0) {
                        i8 = $dirty;
                        if ($composer2.changed(startSplashAnimation)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                    }
                    if ((i & 32) != 0) {
                        if (($changed & 196608) == 0) {
                            i10 = $dirty;
                            if ($composer2.changed(startupRuntimeEnabled)) {
                                i11 = 131072;
                            } else {
                                i11 = 65536;
                            }
                        }
                        if (($dirty & 74899) != 74898) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            $composer2.skipToGroupEnd();
                        } else {
                            $composer2.startDefaults();
                            if (($changed & 1) != 0) {
                                if ((i & 1) != 0) {
                                    navigateTo = null;
                                }
                                if ((i & 2) != 0) {
                                    objRememberedValue2 = $composer2.rememberedValue();
                                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                        Object value$iv15 = AppKt::App$lambda$0$0;
                                        $composer2.updateRememberedValue(value$iv15);
                                        obj2 = value$iv15;
                                    } else {
                                        obj2 = objRememberedValue2;
                                    }
                                    function0 = (Function0) obj2;
                                }
                                if ((i & 4) != 0) {
                                    objRememberedValue = $composer2.rememberedValue();
                                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                                        Object value$iv16 = AppKt::App$lambda$1$0;
                                        $composer2.updateRememberedValue(value$iv16);
                                        obj = value$iv16;
                                    } else {
                                        obj = objRememberedValue;
                                    }
                                    function1 = (Function0) obj;
                                }
                                if ((i & 8) != 0) {
                                    isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                                    $dirty &= -7169;
                                }
                                if ((i & 16) != 0) {
                                    startSplashAnimation = true;
                                }
                                if ((i & 32) != 0) {
                                    startupRuntimeEnabled = true;
                                }
                            } else {
                                if ((i & 1) != 0) {
                                    navigateTo = null;
                                }
                                if ((i & 2) != 0) {
                                    objRememberedValue2 = $composer2.rememberedValue();
                                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                        Object value$iv17 = AppKt::App$lambda$0$0;
                                        $composer2.updateRememberedValue(value$iv17);
                                        obj2 = value$iv17;
                                    } else {
                                        obj2 = objRememberedValue2;
                                    }
                                    function0 = (Function0) obj2;
                                }
                                if ((i & 4) != 0) {
                                    objRememberedValue = $composer2.rememberedValue();
                                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                                        Object value$iv18 = AppKt::App$lambda$1$0;
                                        $composer2.updateRememberedValue(value$iv18);
                                        obj = value$iv18;
                                    } else {
                                        obj = objRememberedValue;
                                    }
                                    function1 = (Function0) obj;
                                }
                                if ((i & 8) != 0) {
                                    isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                                    $dirty &= -7169;
                                }
                                if ((i & 16) != 0) {
                                    startSplashAnimation = true;
                                }
                                if ((i & 32) != 0) {
                                    startupRuntimeEnabled = true;
                                }
                            }
                            $composer2.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(724205523, $dirty, -1, "com.darkdeveloper.kawaiianimes.App (App.kt:54)");
                            }
                            boolean z116 = startupRuntimeEnabled;
                            String str9 = navigateTo;
                            Function0<Unit> function18 = function0;
                            Function0<Unit> function19 = function1;
                            boolean z117 = isChristmasSeason;
                            boolean z118 = startSplashAnimation;
                            KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(-909250731, true, (v6, v7) -> {
                                return App$lambda$2(r2, r3, r4, r5, r6, r7, v6, v7);
                            }, $composer2, 54), $composer2, 6);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            String str10 = navigateTo;
                            Function0<Unit> function110 = function0;
                            Function0<Unit> function111 = function1;
                            boolean z119 = isChristmasSeason;
                            boolean z1110 = startSplashAnimation;
                            boolean z1111 = startupRuntimeEnabled;
                            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                                return App$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                            });
                        }
                    }
                    i10 = $dirty;
                    i11 = 196608;
                    $dirty = i10 | i11;
                    if (($dirty & 74899) != 74898) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        $composer2.skipToGroupEnd();
                    } else {
                        $composer2.startDefaults();
                        if (($changed & 1) != 0) {
                            if ((i & 1) != 0) {
                                navigateTo = null;
                            }
                            if ((i & 2) != 0) {
                                objRememberedValue2 = $composer2.rememberedValue();
                                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                    Object value$iv19 = AppKt::App$lambda$0$0;
                                    $composer2.updateRememberedValue(value$iv19);
                                    obj2 = value$iv19;
                                } else {
                                    obj2 = objRememberedValue2;
                                }
                                function0 = (Function0) obj2;
                            }
                            if ((i & 4) != 0) {
                                objRememberedValue = $composer2.rememberedValue();
                                if (objRememberedValue == Composer.Companion.getEmpty()) {
                                    Object value$iv110 = AppKt::App$lambda$1$0;
                                    $composer2.updateRememberedValue(value$iv110);
                                    obj = value$iv110;
                                } else {
                                    obj = objRememberedValue;
                                }
                                function1 = (Function0) obj;
                            }
                            if ((i & 8) != 0) {
                                isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                                $dirty &= -7169;
                            }
                            if ((i & 16) != 0) {
                                startSplashAnimation = true;
                            }
                            if ((i & 32) != 0) {
                                startupRuntimeEnabled = true;
                            }
                        } else {
                            if ((i & 1) != 0) {
                                navigateTo = null;
                            }
                            if ((i & 2) != 0) {
                                objRememberedValue2 = $composer2.rememberedValue();
                                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                    Object value$iv111 = AppKt::App$lambda$0$0;
                                    $composer2.updateRememberedValue(value$iv111);
                                    obj2 = value$iv111;
                                } else {
                                    obj2 = objRememberedValue2;
                                }
                                function0 = (Function0) obj2;
                            }
                            if ((i & 4) != 0) {
                                objRememberedValue = $composer2.rememberedValue();
                                if (objRememberedValue == Composer.Companion.getEmpty()) {
                                    Object value$iv112 = AppKt::App$lambda$1$0;
                                    $composer2.updateRememberedValue(value$iv112);
                                    obj = value$iv112;
                                } else {
                                    obj = objRememberedValue;
                                }
                                function1 = (Function0) obj;
                            }
                            if ((i & 8) != 0) {
                                isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                                $dirty &= -7169;
                            }
                            if ((i & 16) != 0) {
                                startSplashAnimation = true;
                            }
                            if ((i & 32) != 0) {
                                startupRuntimeEnabled = true;
                            }
                        }
                        $composer2.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(724205523, $dirty, -1, "com.darkdeveloper.kawaiianimes.App (App.kt:54)");
                        }
                        boolean z1112 = startupRuntimeEnabled;
                        String str11 = navigateTo;
                        Function0<Unit> function112 = function0;
                        Function0<Unit> function113 = function1;
                        boolean z1113 = isChristmasSeason;
                        boolean z1114 = startSplashAnimation;
                        KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(-909250731, true, (v6, v7) -> {
                            return App$lambda$2(r2, r3, r4, r5, r6, r7, v6, v7);
                        }, $composer2, 54), $composer2, 6);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        String str12 = navigateTo;
                        Function0<Unit> function114 = function0;
                        Function0<Unit> function115 = function1;
                        boolean z1115 = isChristmasSeason;
                        boolean z1116 = startSplashAnimation;
                        boolean z1117 = startupRuntimeEnabled;
                        scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                            return App$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                        });
                    }
                }
                i8 = $dirty;
                i9 = 24576;
                $dirty = i8 | i9;
                if ((i & 32) != 0) {
                    if (($changed & 196608) == 0) {
                        i10 = $dirty;
                        if ($composer2.changed(startupRuntimeEnabled)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                    }
                    if (($dirty & 74899) != 74898) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        $composer2.skipToGroupEnd();
                    } else {
                        $composer2.startDefaults();
                        if (($changed & 1) != 0) {
                            if ((i & 1) != 0) {
                                navigateTo = null;
                            }
                            if ((i & 2) != 0) {
                                objRememberedValue2 = $composer2.rememberedValue();
                                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                    Object value$iv113 = AppKt::App$lambda$0$0;
                                    $composer2.updateRememberedValue(value$iv113);
                                    obj2 = value$iv113;
                                } else {
                                    obj2 = objRememberedValue2;
                                }
                                function0 = (Function0) obj2;
                            }
                            if ((i & 4) != 0) {
                                objRememberedValue = $composer2.rememberedValue();
                                if (objRememberedValue == Composer.Companion.getEmpty()) {
                                    Object value$iv114 = AppKt::App$lambda$1$0;
                                    $composer2.updateRememberedValue(value$iv114);
                                    obj = value$iv114;
                                } else {
                                    obj = objRememberedValue;
                                }
                                function1 = (Function0) obj;
                            }
                            if ((i & 8) != 0) {
                                isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                                $dirty &= -7169;
                            }
                            if ((i & 16) != 0) {
                                startSplashAnimation = true;
                            }
                            if ((i & 32) != 0) {
                                startupRuntimeEnabled = true;
                            }
                        } else {
                            if ((i & 1) != 0) {
                                navigateTo = null;
                            }
                            if ((i & 2) != 0) {
                                objRememberedValue2 = $composer2.rememberedValue();
                                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                    Object value$iv115 = AppKt::App$lambda$0$0;
                                    $composer2.updateRememberedValue(value$iv115);
                                    obj2 = value$iv115;
                                } else {
                                    obj2 = objRememberedValue2;
                                }
                                function0 = (Function0) obj2;
                            }
                            if ((i & 4) != 0) {
                                objRememberedValue = $composer2.rememberedValue();
                                if (objRememberedValue == Composer.Companion.getEmpty()) {
                                    Object value$iv116 = AppKt::App$lambda$1$0;
                                    $composer2.updateRememberedValue(value$iv116);
                                    obj = value$iv116;
                                } else {
                                    obj = objRememberedValue;
                                }
                                function1 = (Function0) obj;
                            }
                            if ((i & 8) != 0) {
                                isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                                $dirty &= -7169;
                            }
                            if ((i & 16) != 0) {
                                startSplashAnimation = true;
                            }
                            if ((i & 32) != 0) {
                                startupRuntimeEnabled = true;
                            }
                        }
                        $composer2.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(724205523, $dirty, -1, "com.darkdeveloper.kawaiianimes.App (App.kt:54)");
                        }
                        boolean z1118 = startupRuntimeEnabled;
                        String str13 = navigateTo;
                        Function0<Unit> function116 = function0;
                        Function0<Unit> function117 = function1;
                        boolean z1119 = isChristmasSeason;
                        boolean z11110 = startSplashAnimation;
                        KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(-909250731, true, (v6, v7) -> {
                            return App$lambda$2(r2, r3, r4, r5, r6, r7, v6, v7);
                        }, $composer2, 54), $composer2, 6);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        String str14 = navigateTo;
                        Function0<Unit> function118 = function0;
                        Function0<Unit> function119 = function1;
                        boolean z11111 = isChristmasSeason;
                        boolean z11112 = startSplashAnimation;
                        boolean z11113 = startupRuntimeEnabled;
                        scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                            return App$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                        });
                    }
                }
                i10 = $dirty;
                i11 = 196608;
                $dirty = i10 | i11;
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    $composer2.startDefaults();
                    if (($changed & 1) != 0) {
                        if ((i & 1) != 0) {
                            navigateTo = null;
                        }
                        if ((i & 2) != 0) {
                            objRememberedValue2 = $composer2.rememberedValue();
                            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                Object value$iv117 = AppKt::App$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv117);
                                obj2 = value$iv117;
                            } else {
                                obj2 = objRememberedValue2;
                            }
                            function0 = (Function0) obj2;
                        }
                        if ((i & 4) != 0) {
                            objRememberedValue = $composer2.rememberedValue();
                            if (objRememberedValue == Composer.Companion.getEmpty()) {
                                Object value$iv118 = AppKt::App$lambda$1$0;
                                $composer2.updateRememberedValue(value$iv118);
                                obj = value$iv118;
                            } else {
                                obj = objRememberedValue;
                            }
                            function1 = (Function0) obj;
                        }
                        if ((i & 8) != 0) {
                            isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                            $dirty &= -7169;
                        }
                        if ((i & 16) != 0) {
                            startSplashAnimation = true;
                        }
                        if ((i & 32) != 0) {
                            startupRuntimeEnabled = true;
                        }
                    } else {
                        if ((i & 1) != 0) {
                            navigateTo = null;
                        }
                        if ((i & 2) != 0) {
                            objRememberedValue2 = $composer2.rememberedValue();
                            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                Object value$iv119 = AppKt::App$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv119);
                                obj2 = value$iv119;
                            } else {
                                obj2 = objRememberedValue2;
                            }
                            function0 = (Function0) obj2;
                        }
                        if ((i & 4) != 0) {
                            objRememberedValue = $composer2.rememberedValue();
                            if (objRememberedValue == Composer.Companion.getEmpty()) {
                                Object value$iv1110 = AppKt::App$lambda$1$0;
                                $composer2.updateRememberedValue(value$iv1110);
                                obj = value$iv1110;
                            } else {
                                obj = objRememberedValue;
                            }
                            function1 = (Function0) obj;
                        }
                        if ((i & 8) != 0) {
                            isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                            $dirty &= -7169;
                        }
                        if ((i & 16) != 0) {
                            startSplashAnimation = true;
                        }
                        if ((i & 32) != 0) {
                            startupRuntimeEnabled = true;
                        }
                    }
                    $composer2.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(724205523, $dirty, -1, "com.darkdeveloper.kawaiianimes.App (App.kt:54)");
                    }
                    boolean z11114 = startupRuntimeEnabled;
                    String str15 = navigateTo;
                    Function0<Unit> function1110 = function0;
                    Function0<Unit> function1111 = function1;
                    boolean z11115 = isChristmasSeason;
                    boolean z11116 = startSplashAnimation;
                    KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(-909250731, true, (v6, v7) -> {
                        return App$lambda$2(r2, r3, r4, r5, r6, r7, v6, v7);
                    }, $composer2, 54), $composer2, 6);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    String str16 = navigateTo;
                    Function0<Unit> function1112 = function0;
                    Function0<Unit> function1113 = function1;
                    boolean z11117 = isChristmasSeason;
                    boolean z11118 = startSplashAnimation;
                    boolean z11119 = startupRuntimeEnabled;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return App$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i4 = $dirty;
            i5 = 48;
            $dirty = i4 | i5;
            if ((i & 4) != 0) {
                if (($changed & 384) == 0) {
                    i6 = $dirty;
                    if ($composer2.changedInstance(function1)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                }
                if (($changed & 3072) == 0) {
                    int i15 = $dirty;
                    if ((i & 8) == 0) {
                        i12 = 1024;
                    } else {
                        i12 = 1024;
                    }
                    $dirty = i15 | i12;
                }
                if ((i & 16) != 0) {
                    if (($changed & 24576) == 0) {
                        i8 = $dirty;
                        if ($composer2.changed(startSplashAnimation)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                    }
                    if ((i & 32) != 0) {
                        if (($changed & 196608) == 0) {
                            i10 = $dirty;
                            if ($composer2.changed(startupRuntimeEnabled)) {
                                i11 = 131072;
                            } else {
                                i11 = 65536;
                            }
                        }
                        if (($dirty & 74899) != 74898) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            $composer2.skipToGroupEnd();
                        } else {
                            $composer2.startDefaults();
                            if (($changed & 1) != 0) {
                                if ((i & 1) != 0) {
                                    navigateTo = null;
                                }
                                if ((i & 2) != 0) {
                                    objRememberedValue2 = $composer2.rememberedValue();
                                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                        Object value$iv1111 = AppKt::App$lambda$0$0;
                                        $composer2.updateRememberedValue(value$iv1111);
                                        obj2 = value$iv1111;
                                    } else {
                                        obj2 = objRememberedValue2;
                                    }
                                    function0 = (Function0) obj2;
                                }
                                if ((i & 4) != 0) {
                                    objRememberedValue = $composer2.rememberedValue();
                                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                                        Object value$iv1112 = AppKt::App$lambda$1$0;
                                        $composer2.updateRememberedValue(value$iv1112);
                                        obj = value$iv1112;
                                    } else {
                                        obj = objRememberedValue;
                                    }
                                    function1 = (Function0) obj;
                                }
                                if ((i & 8) != 0) {
                                    isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                                    $dirty &= -7169;
                                }
                                if ((i & 16) != 0) {
                                    startSplashAnimation = true;
                                }
                                if ((i & 32) != 0) {
                                    startupRuntimeEnabled = true;
                                }
                            } else {
                                if ((i & 1) != 0) {
                                    navigateTo = null;
                                }
                                if ((i & 2) != 0) {
                                    objRememberedValue2 = $composer2.rememberedValue();
                                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                        Object value$iv1113 = AppKt::App$lambda$0$0;
                                        $composer2.updateRememberedValue(value$iv1113);
                                        obj2 = value$iv1113;
                                    } else {
                                        obj2 = objRememberedValue2;
                                    }
                                    function0 = (Function0) obj2;
                                }
                                if ((i & 4) != 0) {
                                    objRememberedValue = $composer2.rememberedValue();
                                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                                        Object value$iv1114 = AppKt::App$lambda$1$0;
                                        $composer2.updateRememberedValue(value$iv1114);
                                        obj = value$iv1114;
                                    } else {
                                        obj = objRememberedValue;
                                    }
                                    function1 = (Function0) obj;
                                }
                                if ((i & 8) != 0) {
                                    isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                                    $dirty &= -7169;
                                }
                                if ((i & 16) != 0) {
                                    startSplashAnimation = true;
                                }
                                if ((i & 32) != 0) {
                                    startupRuntimeEnabled = true;
                                }
                            }
                            $composer2.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(724205523, $dirty, -1, "com.darkdeveloper.kawaiianimes.App (App.kt:54)");
                            }
                            boolean z111110 = startupRuntimeEnabled;
                            String str17 = navigateTo;
                            Function0<Unit> function1114 = function0;
                            Function0<Unit> function1115 = function1;
                            boolean z111111 = isChristmasSeason;
                            boolean z111112 = startSplashAnimation;
                            KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(-909250731, true, (v6, v7) -> {
                                return App$lambda$2(r2, r3, r4, r5, r6, r7, v6, v7);
                            }, $composer2, 54), $composer2, 6);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            String str18 = navigateTo;
                            Function0<Unit> function1116 = function0;
                            Function0<Unit> function1117 = function1;
                            boolean z111113 = isChristmasSeason;
                            boolean z111114 = startSplashAnimation;
                            boolean z111115 = startupRuntimeEnabled;
                            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                                return App$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                            });
                        }
                    }
                    i10 = $dirty;
                    i11 = 196608;
                    $dirty = i10 | i11;
                    if (($dirty & 74899) != 74898) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        $composer2.skipToGroupEnd();
                    } else {
                        $composer2.startDefaults();
                        if (($changed & 1) != 0) {
                            if ((i & 1) != 0) {
                                navigateTo = null;
                            }
                            if ((i & 2) != 0) {
                                objRememberedValue2 = $composer2.rememberedValue();
                                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                    Object value$iv1115 = AppKt::App$lambda$0$0;
                                    $composer2.updateRememberedValue(value$iv1115);
                                    obj2 = value$iv1115;
                                } else {
                                    obj2 = objRememberedValue2;
                                }
                                function0 = (Function0) obj2;
                            }
                            if ((i & 4) != 0) {
                                objRememberedValue = $composer2.rememberedValue();
                                if (objRememberedValue == Composer.Companion.getEmpty()) {
                                    Object value$iv1116 = AppKt::App$lambda$1$0;
                                    $composer2.updateRememberedValue(value$iv1116);
                                    obj = value$iv1116;
                                } else {
                                    obj = objRememberedValue;
                                }
                                function1 = (Function0) obj;
                            }
                            if ((i & 8) != 0) {
                                isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                                $dirty &= -7169;
                            }
                            if ((i & 16) != 0) {
                                startSplashAnimation = true;
                            }
                            if ((i & 32) != 0) {
                                startupRuntimeEnabled = true;
                            }
                        } else {
                            if ((i & 1) != 0) {
                                navigateTo = null;
                            }
                            if ((i & 2) != 0) {
                                objRememberedValue2 = $composer2.rememberedValue();
                                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                    Object value$iv1117 = AppKt::App$lambda$0$0;
                                    $composer2.updateRememberedValue(value$iv1117);
                                    obj2 = value$iv1117;
                                } else {
                                    obj2 = objRememberedValue2;
                                }
                                function0 = (Function0) obj2;
                            }
                            if ((i & 4) != 0) {
                                objRememberedValue = $composer2.rememberedValue();
                                if (objRememberedValue == Composer.Companion.getEmpty()) {
                                    Object value$iv1118 = AppKt::App$lambda$1$0;
                                    $composer2.updateRememberedValue(value$iv1118);
                                    obj = value$iv1118;
                                } else {
                                    obj = objRememberedValue;
                                }
                                function1 = (Function0) obj;
                            }
                            if ((i & 8) != 0) {
                                isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                                $dirty &= -7169;
                            }
                            if ((i & 16) != 0) {
                                startSplashAnimation = true;
                            }
                            if ((i & 32) != 0) {
                                startupRuntimeEnabled = true;
                            }
                        }
                        $composer2.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(724205523, $dirty, -1, "com.darkdeveloper.kawaiianimes.App (App.kt:54)");
                        }
                        boolean z111116 = startupRuntimeEnabled;
                        String str19 = navigateTo;
                        Function0<Unit> function1118 = function0;
                        Function0<Unit> function1119 = function1;
                        boolean z111117 = isChristmasSeason;
                        boolean z111118 = startSplashAnimation;
                        KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(-909250731, true, (v6, v7) -> {
                            return App$lambda$2(r2, r3, r4, r5, r6, r7, v6, v7);
                        }, $composer2, 54), $composer2, 6);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        String str110 = navigateTo;
                        Function0<Unit> function11110 = function0;
                        Function0<Unit> function11111 = function1;
                        boolean z111119 = isChristmasSeason;
                        boolean z1111110 = startSplashAnimation;
                        boolean z1111111 = startupRuntimeEnabled;
                        scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                            return App$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                        });
                    }
                }
                i8 = $dirty;
                i9 = 24576;
                $dirty = i8 | i9;
                if ((i & 32) != 0) {
                    if (($changed & 196608) == 0) {
                        i10 = $dirty;
                        if ($composer2.changed(startupRuntimeEnabled)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                    }
                    if (($dirty & 74899) != 74898) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        $composer2.skipToGroupEnd();
                    } else {
                        $composer2.startDefaults();
                        if (($changed & 1) != 0) {
                            if ((i & 1) != 0) {
                                navigateTo = null;
                            }
                            if ((i & 2) != 0) {
                                objRememberedValue2 = $composer2.rememberedValue();
                                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                    Object value$iv1119 = AppKt::App$lambda$0$0;
                                    $composer2.updateRememberedValue(value$iv1119);
                                    obj2 = value$iv1119;
                                } else {
                                    obj2 = objRememberedValue2;
                                }
                                function0 = (Function0) obj2;
                            }
                            if ((i & 4) != 0) {
                                objRememberedValue = $composer2.rememberedValue();
                                if (objRememberedValue == Composer.Companion.getEmpty()) {
                                    Object value$iv11110 = AppKt::App$lambda$1$0;
                                    $composer2.updateRememberedValue(value$iv11110);
                                    obj = value$iv11110;
                                } else {
                                    obj = objRememberedValue;
                                }
                                function1 = (Function0) obj;
                            }
                            if ((i & 8) != 0) {
                                isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                                $dirty &= -7169;
                            }
                            if ((i & 16) != 0) {
                                startSplashAnimation = true;
                            }
                            if ((i & 32) != 0) {
                                startupRuntimeEnabled = true;
                            }
                        } else {
                            if ((i & 1) != 0) {
                                navigateTo = null;
                            }
                            if ((i & 2) != 0) {
                                objRememberedValue2 = $composer2.rememberedValue();
                                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                    Object value$iv11111 = AppKt::App$lambda$0$0;
                                    $composer2.updateRememberedValue(value$iv11111);
                                    obj2 = value$iv11111;
                                } else {
                                    obj2 = objRememberedValue2;
                                }
                                function0 = (Function0) obj2;
                            }
                            if ((i & 4) != 0) {
                                objRememberedValue = $composer2.rememberedValue();
                                if (objRememberedValue == Composer.Companion.getEmpty()) {
                                    Object value$iv11112 = AppKt::App$lambda$1$0;
                                    $composer2.updateRememberedValue(value$iv11112);
                                    obj = value$iv11112;
                                } else {
                                    obj = objRememberedValue;
                                }
                                function1 = (Function0) obj;
                            }
                            if ((i & 8) != 0) {
                                isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                                $dirty &= -7169;
                            }
                            if ((i & 16) != 0) {
                                startSplashAnimation = true;
                            }
                            if ((i & 32) != 0) {
                                startupRuntimeEnabled = true;
                            }
                        }
                        $composer2.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(724205523, $dirty, -1, "com.darkdeveloper.kawaiianimes.App (App.kt:54)");
                        }
                        boolean z1111112 = startupRuntimeEnabled;
                        String str111 = navigateTo;
                        Function0<Unit> function11112 = function0;
                        Function0<Unit> function11113 = function1;
                        boolean z1111113 = isChristmasSeason;
                        boolean z1111114 = startSplashAnimation;
                        KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(-909250731, true, (v6, v7) -> {
                            return App$lambda$2(r2, r3, r4, r5, r6, r7, v6, v7);
                        }, $composer2, 54), $composer2, 6);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        String str112 = navigateTo;
                        Function0<Unit> function11114 = function0;
                        Function0<Unit> function11115 = function1;
                        boolean z1111115 = isChristmasSeason;
                        boolean z1111116 = startSplashAnimation;
                        boolean z1111117 = startupRuntimeEnabled;
                        scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                            return App$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                        });
                    }
                }
                i10 = $dirty;
                i11 = 196608;
                $dirty = i10 | i11;
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    $composer2.startDefaults();
                    if (($changed & 1) != 0) {
                        if ((i & 1) != 0) {
                            navigateTo = null;
                        }
                        if ((i & 2) != 0) {
                            objRememberedValue2 = $composer2.rememberedValue();
                            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                Object value$iv11113 = AppKt::App$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv11113);
                                obj2 = value$iv11113;
                            } else {
                                obj2 = objRememberedValue2;
                            }
                            function0 = (Function0) obj2;
                        }
                        if ((i & 4) != 0) {
                            objRememberedValue = $composer2.rememberedValue();
                            if (objRememberedValue == Composer.Companion.getEmpty()) {
                                Object value$iv11114 = AppKt::App$lambda$1$0;
                                $composer2.updateRememberedValue(value$iv11114);
                                obj = value$iv11114;
                            } else {
                                obj = objRememberedValue;
                            }
                            function1 = (Function0) obj;
                        }
                        if ((i & 8) != 0) {
                            isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                            $dirty &= -7169;
                        }
                        if ((i & 16) != 0) {
                            startSplashAnimation = true;
                        }
                        if ((i & 32) != 0) {
                            startupRuntimeEnabled = true;
                        }
                    } else {
                        if ((i & 1) != 0) {
                            navigateTo = null;
                        }
                        if ((i & 2) != 0) {
                            objRememberedValue2 = $composer2.rememberedValue();
                            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                Object value$iv11115 = AppKt::App$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv11115);
                                obj2 = value$iv11115;
                            } else {
                                obj2 = objRememberedValue2;
                            }
                            function0 = (Function0) obj2;
                        }
                        if ((i & 4) != 0) {
                            objRememberedValue = $composer2.rememberedValue();
                            if (objRememberedValue == Composer.Companion.getEmpty()) {
                                Object value$iv11116 = AppKt::App$lambda$1$0;
                                $composer2.updateRememberedValue(value$iv11116);
                                obj = value$iv11116;
                            } else {
                                obj = objRememberedValue;
                            }
                            function1 = (Function0) obj;
                        }
                        if ((i & 8) != 0) {
                            isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                            $dirty &= -7169;
                        }
                        if ((i & 16) != 0) {
                            startSplashAnimation = true;
                        }
                        if ((i & 32) != 0) {
                            startupRuntimeEnabled = true;
                        }
                    }
                    $composer2.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(724205523, $dirty, -1, "com.darkdeveloper.kawaiianimes.App (App.kt:54)");
                    }
                    boolean z1111118 = startupRuntimeEnabled;
                    String str113 = navigateTo;
                    Function0<Unit> function11116 = function0;
                    Function0<Unit> function11117 = function1;
                    boolean z1111119 = isChristmasSeason;
                    boolean z11111110 = startSplashAnimation;
                    KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(-909250731, true, (v6, v7) -> {
                        return App$lambda$2(r2, r3, r4, r5, r6, r7, v6, v7);
                    }, $composer2, 54), $composer2, 6);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    String str114 = navigateTo;
                    Function0<Unit> function11118 = function0;
                    Function0<Unit> function11119 = function1;
                    boolean z11111111 = isChristmasSeason;
                    boolean z11111112 = startSplashAnimation;
                    boolean z11111113 = startupRuntimeEnabled;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return App$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i6 = $dirty;
            i7 = 384;
            $dirty = i6 | i7;
            if (($changed & 3072) == 0) {
                int i16 = $dirty;
                if ((i & 8) == 0) {
                    i12 = 1024;
                } else {
                    i12 = 1024;
                }
                $dirty = i16 | i12;
            }
            if ((i & 16) != 0) {
                if (($changed & 24576) == 0) {
                    i8 = $dirty;
                    if ($composer2.changed(startSplashAnimation)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                }
                if ((i & 32) != 0) {
                    if (($changed & 196608) == 0) {
                        i10 = $dirty;
                        if ($composer2.changed(startupRuntimeEnabled)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                    }
                    if (($dirty & 74899) != 74898) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        $composer2.skipToGroupEnd();
                    } else {
                        $composer2.startDefaults();
                        if (($changed & 1) != 0) {
                            if ((i & 1) != 0) {
                                navigateTo = null;
                            }
                            if ((i & 2) != 0) {
                                objRememberedValue2 = $composer2.rememberedValue();
                                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                    Object value$iv11117 = AppKt::App$lambda$0$0;
                                    $composer2.updateRememberedValue(value$iv11117);
                                    obj2 = value$iv11117;
                                } else {
                                    obj2 = objRememberedValue2;
                                }
                                function0 = (Function0) obj2;
                            }
                            if ((i & 4) != 0) {
                                objRememberedValue = $composer2.rememberedValue();
                                if (objRememberedValue == Composer.Companion.getEmpty()) {
                                    Object value$iv11118 = AppKt::App$lambda$1$0;
                                    $composer2.updateRememberedValue(value$iv11118);
                                    obj = value$iv11118;
                                } else {
                                    obj = objRememberedValue;
                                }
                                function1 = (Function0) obj;
                            }
                            if ((i & 8) != 0) {
                                isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                                $dirty &= -7169;
                            }
                            if ((i & 16) != 0) {
                                startSplashAnimation = true;
                            }
                            if ((i & 32) != 0) {
                                startupRuntimeEnabled = true;
                            }
                        } else {
                            if ((i & 1) != 0) {
                                navigateTo = null;
                            }
                            if ((i & 2) != 0) {
                                objRememberedValue2 = $composer2.rememberedValue();
                                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                    Object value$iv11119 = AppKt::App$lambda$0$0;
                                    $composer2.updateRememberedValue(value$iv11119);
                                    obj2 = value$iv11119;
                                } else {
                                    obj2 = objRememberedValue2;
                                }
                                function0 = (Function0) obj2;
                            }
                            if ((i & 4) != 0) {
                                objRememberedValue = $composer2.rememberedValue();
                                if (objRememberedValue == Composer.Companion.getEmpty()) {
                                    Object value$iv111110 = AppKt::App$lambda$1$0;
                                    $composer2.updateRememberedValue(value$iv111110);
                                    obj = value$iv111110;
                                } else {
                                    obj = objRememberedValue;
                                }
                                function1 = (Function0) obj;
                            }
                            if ((i & 8) != 0) {
                                isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                                $dirty &= -7169;
                            }
                            if ((i & 16) != 0) {
                                startSplashAnimation = true;
                            }
                            if ((i & 32) != 0) {
                                startupRuntimeEnabled = true;
                            }
                        }
                        $composer2.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(724205523, $dirty, -1, "com.darkdeveloper.kawaiianimes.App (App.kt:54)");
                        }
                        boolean z11111114 = startupRuntimeEnabled;
                        String str115 = navigateTo;
                        Function0<Unit> function111110 = function0;
                        Function0<Unit> function111111 = function1;
                        boolean z11111115 = isChristmasSeason;
                        boolean z11111116 = startSplashAnimation;
                        KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(-909250731, true, (v6, v7) -> {
                            return App$lambda$2(r2, r3, r4, r5, r6, r7, v6, v7);
                        }, $composer2, 54), $composer2, 6);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        String str116 = navigateTo;
                        Function0<Unit> function111112 = function0;
                        Function0<Unit> function111113 = function1;
                        boolean z11111117 = isChristmasSeason;
                        boolean z11111118 = startSplashAnimation;
                        boolean z11111119 = startupRuntimeEnabled;
                        scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                            return App$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                        });
                    }
                }
                i10 = $dirty;
                i11 = 196608;
                $dirty = i10 | i11;
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    $composer2.startDefaults();
                    if (($changed & 1) != 0) {
                        if ((i & 1) != 0) {
                            navigateTo = null;
                        }
                        if ((i & 2) != 0) {
                            objRememberedValue2 = $composer2.rememberedValue();
                            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                Object value$iv111111 = AppKt::App$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv111111);
                                obj2 = value$iv111111;
                            } else {
                                obj2 = objRememberedValue2;
                            }
                            function0 = (Function0) obj2;
                        }
                        if ((i & 4) != 0) {
                            objRememberedValue = $composer2.rememberedValue();
                            if (objRememberedValue == Composer.Companion.getEmpty()) {
                                Object value$iv111112 = AppKt::App$lambda$1$0;
                                $composer2.updateRememberedValue(value$iv111112);
                                obj = value$iv111112;
                            } else {
                                obj = objRememberedValue;
                            }
                            function1 = (Function0) obj;
                        }
                        if ((i & 8) != 0) {
                            isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                            $dirty &= -7169;
                        }
                        if ((i & 16) != 0) {
                            startSplashAnimation = true;
                        }
                        if ((i & 32) != 0) {
                            startupRuntimeEnabled = true;
                        }
                    } else {
                        if ((i & 1) != 0) {
                            navigateTo = null;
                        }
                        if ((i & 2) != 0) {
                            objRememberedValue2 = $composer2.rememberedValue();
                            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                Object value$iv111113 = AppKt::App$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv111113);
                                obj2 = value$iv111113;
                            } else {
                                obj2 = objRememberedValue2;
                            }
                            function0 = (Function0) obj2;
                        }
                        if ((i & 4) != 0) {
                            objRememberedValue = $composer2.rememberedValue();
                            if (objRememberedValue == Composer.Companion.getEmpty()) {
                                Object value$iv111114 = AppKt::App$lambda$1$0;
                                $composer2.updateRememberedValue(value$iv111114);
                                obj = value$iv111114;
                            } else {
                                obj = objRememberedValue;
                            }
                            function1 = (Function0) obj;
                        }
                        if ((i & 8) != 0) {
                            isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                            $dirty &= -7169;
                        }
                        if ((i & 16) != 0) {
                            startSplashAnimation = true;
                        }
                        if ((i & 32) != 0) {
                            startupRuntimeEnabled = true;
                        }
                    }
                    $composer2.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(724205523, $dirty, -1, "com.darkdeveloper.kawaiianimes.App (App.kt:54)");
                    }
                    boolean z111111110 = startupRuntimeEnabled;
                    String str117 = navigateTo;
                    Function0<Unit> function111114 = function0;
                    Function0<Unit> function111115 = function1;
                    boolean z111111111 = isChristmasSeason;
                    boolean z111111112 = startSplashAnimation;
                    KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(-909250731, true, (v6, v7) -> {
                        return App$lambda$2(r2, r3, r4, r5, r6, r7, v6, v7);
                    }, $composer2, 54), $composer2, 6);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    String str118 = navigateTo;
                    Function0<Unit> function111116 = function0;
                    Function0<Unit> function111117 = function1;
                    boolean z111111113 = isChristmasSeason;
                    boolean z111111114 = startSplashAnimation;
                    boolean z111111115 = startupRuntimeEnabled;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return App$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i8 = $dirty;
            i9 = 24576;
            $dirty = i8 | i9;
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i10 = $dirty;
                    if ($composer2.changed(startupRuntimeEnabled)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                }
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    $composer2.startDefaults();
                    if (($changed & 1) != 0) {
                        if ((i & 1) != 0) {
                            navigateTo = null;
                        }
                        if ((i & 2) != 0) {
                            objRememberedValue2 = $composer2.rememberedValue();
                            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                Object value$iv111115 = AppKt::App$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv111115);
                                obj2 = value$iv111115;
                            } else {
                                obj2 = objRememberedValue2;
                            }
                            function0 = (Function0) obj2;
                        }
                        if ((i & 4) != 0) {
                            objRememberedValue = $composer2.rememberedValue();
                            if (objRememberedValue == Composer.Companion.getEmpty()) {
                                Object value$iv111116 = AppKt::App$lambda$1$0;
                                $composer2.updateRememberedValue(value$iv111116);
                                obj = value$iv111116;
                            } else {
                                obj = objRememberedValue;
                            }
                            function1 = (Function0) obj;
                        }
                        if ((i & 8) != 0) {
                            isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                            $dirty &= -7169;
                        }
                        if ((i & 16) != 0) {
                            startSplashAnimation = true;
                        }
                        if ((i & 32) != 0) {
                            startupRuntimeEnabled = true;
                        }
                    } else {
                        if ((i & 1) != 0) {
                            navigateTo = null;
                        }
                        if ((i & 2) != 0) {
                            objRememberedValue2 = $composer2.rememberedValue();
                            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                Object value$iv111117 = AppKt::App$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv111117);
                                obj2 = value$iv111117;
                            } else {
                                obj2 = objRememberedValue2;
                            }
                            function0 = (Function0) obj2;
                        }
                        if ((i & 4) != 0) {
                            objRememberedValue = $composer2.rememberedValue();
                            if (objRememberedValue == Composer.Companion.getEmpty()) {
                                Object value$iv111118 = AppKt::App$lambda$1$0;
                                $composer2.updateRememberedValue(value$iv111118);
                                obj = value$iv111118;
                            } else {
                                obj = objRememberedValue;
                            }
                            function1 = (Function0) obj;
                        }
                        if ((i & 8) != 0) {
                            isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                            $dirty &= -7169;
                        }
                        if ((i & 16) != 0) {
                            startSplashAnimation = true;
                        }
                        if ((i & 32) != 0) {
                            startupRuntimeEnabled = true;
                        }
                    }
                    $composer2.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(724205523, $dirty, -1, "com.darkdeveloper.kawaiianimes.App (App.kt:54)");
                    }
                    boolean z111111116 = startupRuntimeEnabled;
                    String str119 = navigateTo;
                    Function0<Unit> function111118 = function0;
                    Function0<Unit> function111119 = function1;
                    boolean z111111117 = isChristmasSeason;
                    boolean z111111118 = startSplashAnimation;
                    KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(-909250731, true, (v6, v7) -> {
                        return App$lambda$2(r2, r3, r4, r5, r6, r7, v6, v7);
                    }, $composer2, 54), $composer2, 6);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    String str1110 = navigateTo;
                    Function0<Unit> function1111110 = function0;
                    Function0<Unit> function1111111 = function1;
                    boolean z111111119 = isChristmasSeason;
                    boolean z1111111110 = startSplashAnimation;
                    boolean z1111111111 = startupRuntimeEnabled;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return App$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i10 = $dirty;
            i11 = 196608;
            $dirty = i10 | i11;
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                $composer2.startDefaults();
                if (($changed & 1) != 0) {
                    if ((i & 1) != 0) {
                        navigateTo = null;
                    }
                    if ((i & 2) != 0) {
                        objRememberedValue2 = $composer2.rememberedValue();
                        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                            Object value$iv111119 = AppKt::App$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv111119);
                            obj2 = value$iv111119;
                        } else {
                            obj2 = objRememberedValue2;
                        }
                        function0 = (Function0) obj2;
                    }
                    if ((i & 4) != 0) {
                        objRememberedValue = $composer2.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            Object value$iv1111110 = AppKt::App$lambda$1$0;
                            $composer2.updateRememberedValue(value$iv1111110);
                            obj = value$iv1111110;
                        } else {
                            obj = objRememberedValue;
                        }
                        function1 = (Function0) obj;
                    }
                    if ((i & 8) != 0) {
                        isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                        $dirty &= -7169;
                    }
                    if ((i & 16) != 0) {
                        startSplashAnimation = true;
                    }
                    if ((i & 32) != 0) {
                        startupRuntimeEnabled = true;
                    }
                } else {
                    if ((i & 1) != 0) {
                        navigateTo = null;
                    }
                    if ((i & 2) != 0) {
                        objRememberedValue2 = $composer2.rememberedValue();
                        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                            Object value$iv1111111 = AppKt::App$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv1111111);
                            obj2 = value$iv1111111;
                        } else {
                            obj2 = objRememberedValue2;
                        }
                        function0 = (Function0) obj2;
                    }
                    if ((i & 4) != 0) {
                        objRememberedValue = $composer2.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            Object value$iv1111112 = AppKt::App$lambda$1$0;
                            $composer2.updateRememberedValue(value$iv1111112);
                            obj = value$iv1111112;
                        } else {
                            obj = objRememberedValue;
                        }
                        function1 = (Function0) obj;
                    }
                    if ((i & 8) != 0) {
                        isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                        $dirty &= -7169;
                    }
                    if ((i & 16) != 0) {
                        startSplashAnimation = true;
                    }
                    if ((i & 32) != 0) {
                        startupRuntimeEnabled = true;
                    }
                }
                $composer2.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(724205523, $dirty, -1, "com.darkdeveloper.kawaiianimes.App (App.kt:54)");
                }
                boolean z1111111112 = startupRuntimeEnabled;
                String str1111 = navigateTo;
                Function0<Unit> function1111112 = function0;
                Function0<Unit> function1111113 = function1;
                boolean z1111111113 = isChristmasSeason;
                boolean z1111111114 = startSplashAnimation;
                KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(-909250731, true, (v6, v7) -> {
                    return App$lambda$2(r2, r3, r4, r5, r6, r7, v6, v7);
                }, $composer2, 54), $composer2, 6);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                String str1112 = navigateTo;
                Function0<Unit> function1111114 = function0;
                Function0<Unit> function1111115 = function1;
                boolean z1111111115 = isChristmasSeason;
                boolean z1111111116 = startSplashAnimation;
                boolean z1111111117 = startupRuntimeEnabled;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return App$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i2 = $dirty;
        i3 = 6;
        $dirty = i2 | i3;
        if ((i & 2) != 0) {
            if (($changed & 48) == 0) {
                i4 = $dirty;
                if ($composer2.changedInstance(function0)) {
                    i5 = 32;
                } else {
                    i5 = 16;
                }
            }
            if ((i & 4) != 0) {
                if (($changed & 384) == 0) {
                    i6 = $dirty;
                    if ($composer2.changedInstance(function1)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                }
                if (($changed & 3072) == 0) {
                    int i17 = $dirty;
                    if ((i & 8) == 0) {
                        i12 = 1024;
                    } else {
                        i12 = 1024;
                    }
                    $dirty = i17 | i12;
                }
                if ((i & 16) != 0) {
                    if (($changed & 24576) == 0) {
                        i8 = $dirty;
                        if ($composer2.changed(startSplashAnimation)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                    }
                    if ((i & 32) != 0) {
                        if (($changed & 196608) == 0) {
                            i10 = $dirty;
                            if ($composer2.changed(startupRuntimeEnabled)) {
                                i11 = 131072;
                            } else {
                                i11 = 65536;
                            }
                        }
                        if (($dirty & 74899) != 74898) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            $composer2.skipToGroupEnd();
                        } else {
                            $composer2.startDefaults();
                            if (($changed & 1) != 0) {
                                if ((i & 1) != 0) {
                                    navigateTo = null;
                                }
                                if ((i & 2) != 0) {
                                    objRememberedValue2 = $composer2.rememberedValue();
                                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                        Object value$iv1111113 = AppKt::App$lambda$0$0;
                                        $composer2.updateRememberedValue(value$iv1111113);
                                        obj2 = value$iv1111113;
                                    } else {
                                        obj2 = objRememberedValue2;
                                    }
                                    function0 = (Function0) obj2;
                                }
                                if ((i & 4) != 0) {
                                    objRememberedValue = $composer2.rememberedValue();
                                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                                        Object value$iv1111114 = AppKt::App$lambda$1$0;
                                        $composer2.updateRememberedValue(value$iv1111114);
                                        obj = value$iv1111114;
                                    } else {
                                        obj = objRememberedValue;
                                    }
                                    function1 = (Function0) obj;
                                }
                                if ((i & 8) != 0) {
                                    isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                                    $dirty &= -7169;
                                }
                                if ((i & 16) != 0) {
                                    startSplashAnimation = true;
                                }
                                if ((i & 32) != 0) {
                                    startupRuntimeEnabled = true;
                                }
                            } else {
                                if ((i & 1) != 0) {
                                    navigateTo = null;
                                }
                                if ((i & 2) != 0) {
                                    objRememberedValue2 = $composer2.rememberedValue();
                                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                        Object value$iv1111115 = AppKt::App$lambda$0$0;
                                        $composer2.updateRememberedValue(value$iv1111115);
                                        obj2 = value$iv1111115;
                                    } else {
                                        obj2 = objRememberedValue2;
                                    }
                                    function0 = (Function0) obj2;
                                }
                                if ((i & 4) != 0) {
                                    objRememberedValue = $composer2.rememberedValue();
                                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                                        Object value$iv1111116 = AppKt::App$lambda$1$0;
                                        $composer2.updateRememberedValue(value$iv1111116);
                                        obj = value$iv1111116;
                                    } else {
                                        obj = objRememberedValue;
                                    }
                                    function1 = (Function0) obj;
                                }
                                if ((i & 8) != 0) {
                                    isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                                    $dirty &= -7169;
                                }
                                if ((i & 16) != 0) {
                                    startSplashAnimation = true;
                                }
                                if ((i & 32) != 0) {
                                    startupRuntimeEnabled = true;
                                }
                            }
                            $composer2.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(724205523, $dirty, -1, "com.darkdeveloper.kawaiianimes.App (App.kt:54)");
                            }
                            boolean z1111111118 = startupRuntimeEnabled;
                            String str1113 = navigateTo;
                            Function0<Unit> function1111116 = function0;
                            Function0<Unit> function1111117 = function1;
                            boolean z1111111119 = isChristmasSeason;
                            boolean z11111111110 = startSplashAnimation;
                            KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(-909250731, true, (v6, v7) -> {
                                return App$lambda$2(r2, r3, r4, r5, r6, r7, v6, v7);
                            }, $composer2, 54), $composer2, 6);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            String str1114 = navigateTo;
                            Function0<Unit> function1111118 = function0;
                            Function0<Unit> function1111119 = function1;
                            boolean z11111111111 = isChristmasSeason;
                            boolean z11111111112 = startSplashAnimation;
                            boolean z11111111113 = startupRuntimeEnabled;
                            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                                return App$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                            });
                        }
                    }
                    i10 = $dirty;
                    i11 = 196608;
                    $dirty = i10 | i11;
                    if (($dirty & 74899) != 74898) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        $composer2.skipToGroupEnd();
                    } else {
                        $composer2.startDefaults();
                        if (($changed & 1) != 0) {
                            if ((i & 1) != 0) {
                                navigateTo = null;
                            }
                            if ((i & 2) != 0) {
                                objRememberedValue2 = $composer2.rememberedValue();
                                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                    Object value$iv1111117 = AppKt::App$lambda$0$0;
                                    $composer2.updateRememberedValue(value$iv1111117);
                                    obj2 = value$iv1111117;
                                } else {
                                    obj2 = objRememberedValue2;
                                }
                                function0 = (Function0) obj2;
                            }
                            if ((i & 4) != 0) {
                                objRememberedValue = $composer2.rememberedValue();
                                if (objRememberedValue == Composer.Companion.getEmpty()) {
                                    Object value$iv1111118 = AppKt::App$lambda$1$0;
                                    $composer2.updateRememberedValue(value$iv1111118);
                                    obj = value$iv1111118;
                                } else {
                                    obj = objRememberedValue;
                                }
                                function1 = (Function0) obj;
                            }
                            if ((i & 8) != 0) {
                                isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                                $dirty &= -7169;
                            }
                            if ((i & 16) != 0) {
                                startSplashAnimation = true;
                            }
                            if ((i & 32) != 0) {
                                startupRuntimeEnabled = true;
                            }
                        } else {
                            if ((i & 1) != 0) {
                                navigateTo = null;
                            }
                            if ((i & 2) != 0) {
                                objRememberedValue2 = $composer2.rememberedValue();
                                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                    Object value$iv1111119 = AppKt::App$lambda$0$0;
                                    $composer2.updateRememberedValue(value$iv1111119);
                                    obj2 = value$iv1111119;
                                } else {
                                    obj2 = objRememberedValue2;
                                }
                                function0 = (Function0) obj2;
                            }
                            if ((i & 4) != 0) {
                                objRememberedValue = $composer2.rememberedValue();
                                if (objRememberedValue == Composer.Companion.getEmpty()) {
                                    Object value$iv11111110 = AppKt::App$lambda$1$0;
                                    $composer2.updateRememberedValue(value$iv11111110);
                                    obj = value$iv11111110;
                                } else {
                                    obj = objRememberedValue;
                                }
                                function1 = (Function0) obj;
                            }
                            if ((i & 8) != 0) {
                                isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                                $dirty &= -7169;
                            }
                            if ((i & 16) != 0) {
                                startSplashAnimation = true;
                            }
                            if ((i & 32) != 0) {
                                startupRuntimeEnabled = true;
                            }
                        }
                        $composer2.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(724205523, $dirty, -1, "com.darkdeveloper.kawaiianimes.App (App.kt:54)");
                        }
                        boolean z11111111114 = startupRuntimeEnabled;
                        String str1115 = navigateTo;
                        Function0<Unit> function11111110 = function0;
                        Function0<Unit> function11111111 = function1;
                        boolean z11111111115 = isChristmasSeason;
                        boolean z11111111116 = startSplashAnimation;
                        KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(-909250731, true, (v6, v7) -> {
                            return App$lambda$2(r2, r3, r4, r5, r6, r7, v6, v7);
                        }, $composer2, 54), $composer2, 6);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        String str1116 = navigateTo;
                        Function0<Unit> function11111112 = function0;
                        Function0<Unit> function11111113 = function1;
                        boolean z11111111117 = isChristmasSeason;
                        boolean z11111111118 = startSplashAnimation;
                        boolean z11111111119 = startupRuntimeEnabled;
                        scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                            return App$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                        });
                    }
                }
                i8 = $dirty;
                i9 = 24576;
                $dirty = i8 | i9;
                if ((i & 32) != 0) {
                    if (($changed & 196608) == 0) {
                        i10 = $dirty;
                        if ($composer2.changed(startupRuntimeEnabled)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                    }
                    if (($dirty & 74899) != 74898) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        $composer2.skipToGroupEnd();
                    } else {
                        $composer2.startDefaults();
                        if (($changed & 1) != 0) {
                            if ((i & 1) != 0) {
                                navigateTo = null;
                            }
                            if ((i & 2) != 0) {
                                objRememberedValue2 = $composer2.rememberedValue();
                                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                    Object value$iv11111111 = AppKt::App$lambda$0$0;
                                    $composer2.updateRememberedValue(value$iv11111111);
                                    obj2 = value$iv11111111;
                                } else {
                                    obj2 = objRememberedValue2;
                                }
                                function0 = (Function0) obj2;
                            }
                            if ((i & 4) != 0) {
                                objRememberedValue = $composer2.rememberedValue();
                                if (objRememberedValue == Composer.Companion.getEmpty()) {
                                    Object value$iv11111112 = AppKt::App$lambda$1$0;
                                    $composer2.updateRememberedValue(value$iv11111112);
                                    obj = value$iv11111112;
                                } else {
                                    obj = objRememberedValue;
                                }
                                function1 = (Function0) obj;
                            }
                            if ((i & 8) != 0) {
                                isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                                $dirty &= -7169;
                            }
                            if ((i & 16) != 0) {
                                startSplashAnimation = true;
                            }
                            if ((i & 32) != 0) {
                                startupRuntimeEnabled = true;
                            }
                        } else {
                            if ((i & 1) != 0) {
                                navigateTo = null;
                            }
                            if ((i & 2) != 0) {
                                objRememberedValue2 = $composer2.rememberedValue();
                                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                    Object value$iv11111113 = AppKt::App$lambda$0$0;
                                    $composer2.updateRememberedValue(value$iv11111113);
                                    obj2 = value$iv11111113;
                                } else {
                                    obj2 = objRememberedValue2;
                                }
                                function0 = (Function0) obj2;
                            }
                            if ((i & 4) != 0) {
                                objRememberedValue = $composer2.rememberedValue();
                                if (objRememberedValue == Composer.Companion.getEmpty()) {
                                    Object value$iv11111114 = AppKt::App$lambda$1$0;
                                    $composer2.updateRememberedValue(value$iv11111114);
                                    obj = value$iv11111114;
                                } else {
                                    obj = objRememberedValue;
                                }
                                function1 = (Function0) obj;
                            }
                            if ((i & 8) != 0) {
                                isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                                $dirty &= -7169;
                            }
                            if ((i & 16) != 0) {
                                startSplashAnimation = true;
                            }
                            if ((i & 32) != 0) {
                                startupRuntimeEnabled = true;
                            }
                        }
                        $composer2.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(724205523, $dirty, -1, "com.darkdeveloper.kawaiianimes.App (App.kt:54)");
                        }
                        boolean z111111111110 = startupRuntimeEnabled;
                        String str1117 = navigateTo;
                        Function0<Unit> function11111114 = function0;
                        Function0<Unit> function11111115 = function1;
                        boolean z111111111111 = isChristmasSeason;
                        boolean z111111111112 = startSplashAnimation;
                        KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(-909250731, true, (v6, v7) -> {
                            return App$lambda$2(r2, r3, r4, r5, r6, r7, v6, v7);
                        }, $composer2, 54), $composer2, 6);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        String str1118 = navigateTo;
                        Function0<Unit> function11111116 = function0;
                        Function0<Unit> function11111117 = function1;
                        boolean z111111111113 = isChristmasSeason;
                        boolean z111111111114 = startSplashAnimation;
                        boolean z111111111115 = startupRuntimeEnabled;
                        scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                            return App$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                        });
                    }
                }
                i10 = $dirty;
                i11 = 196608;
                $dirty = i10 | i11;
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    $composer2.startDefaults();
                    if (($changed & 1) != 0) {
                        if ((i & 1) != 0) {
                            navigateTo = null;
                        }
                        if ((i & 2) != 0) {
                            objRememberedValue2 = $composer2.rememberedValue();
                            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                Object value$iv11111115 = AppKt::App$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv11111115);
                                obj2 = value$iv11111115;
                            } else {
                                obj2 = objRememberedValue2;
                            }
                            function0 = (Function0) obj2;
                        }
                        if ((i & 4) != 0) {
                            objRememberedValue = $composer2.rememberedValue();
                            if (objRememberedValue == Composer.Companion.getEmpty()) {
                                Object value$iv11111116 = AppKt::App$lambda$1$0;
                                $composer2.updateRememberedValue(value$iv11111116);
                                obj = value$iv11111116;
                            } else {
                                obj = objRememberedValue;
                            }
                            function1 = (Function0) obj;
                        }
                        if ((i & 8) != 0) {
                            isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                            $dirty &= -7169;
                        }
                        if ((i & 16) != 0) {
                            startSplashAnimation = true;
                        }
                        if ((i & 32) != 0) {
                            startupRuntimeEnabled = true;
                        }
                    } else {
                        if ((i & 1) != 0) {
                            navigateTo = null;
                        }
                        if ((i & 2) != 0) {
                            objRememberedValue2 = $composer2.rememberedValue();
                            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                Object value$iv11111117 = AppKt::App$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv11111117);
                                obj2 = value$iv11111117;
                            } else {
                                obj2 = objRememberedValue2;
                            }
                            function0 = (Function0) obj2;
                        }
                        if ((i & 4) != 0) {
                            objRememberedValue = $composer2.rememberedValue();
                            if (objRememberedValue == Composer.Companion.getEmpty()) {
                                Object value$iv11111118 = AppKt::App$lambda$1$0;
                                $composer2.updateRememberedValue(value$iv11111118);
                                obj = value$iv11111118;
                            } else {
                                obj = objRememberedValue;
                            }
                            function1 = (Function0) obj;
                        }
                        if ((i & 8) != 0) {
                            isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                            $dirty &= -7169;
                        }
                        if ((i & 16) != 0) {
                            startSplashAnimation = true;
                        }
                        if ((i & 32) != 0) {
                            startupRuntimeEnabled = true;
                        }
                    }
                    $composer2.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(724205523, $dirty, -1, "com.darkdeveloper.kawaiianimes.App (App.kt:54)");
                    }
                    boolean z111111111116 = startupRuntimeEnabled;
                    String str1119 = navigateTo;
                    Function0<Unit> function11111118 = function0;
                    Function0<Unit> function11111119 = function1;
                    boolean z111111111117 = isChristmasSeason;
                    boolean z111111111118 = startSplashAnimation;
                    KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(-909250731, true, (v6, v7) -> {
                        return App$lambda$2(r2, r3, r4, r5, r6, r7, v6, v7);
                    }, $composer2, 54), $composer2, 6);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    String str11110 = navigateTo;
                    Function0<Unit> function111111110 = function0;
                    Function0<Unit> function111111111 = function1;
                    boolean z111111111119 = isChristmasSeason;
                    boolean z1111111111110 = startSplashAnimation;
                    boolean z1111111111111 = startupRuntimeEnabled;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return App$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i6 = $dirty;
            i7 = 384;
            $dirty = i6 | i7;
            if (($changed & 3072) == 0) {
                int i18 = $dirty;
                if ((i & 8) == 0) {
                    i12 = 1024;
                } else {
                    i12 = 1024;
                }
                $dirty = i18 | i12;
            }
            if ((i & 16) != 0) {
                if (($changed & 24576) == 0) {
                    i8 = $dirty;
                    if ($composer2.changed(startSplashAnimation)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                }
                if ((i & 32) != 0) {
                    if (($changed & 196608) == 0) {
                        i10 = $dirty;
                        if ($composer2.changed(startupRuntimeEnabled)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                    }
                    if (($dirty & 74899) != 74898) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        $composer2.skipToGroupEnd();
                    } else {
                        $composer2.startDefaults();
                        if (($changed & 1) != 0) {
                            if ((i & 1) != 0) {
                                navigateTo = null;
                            }
                            if ((i & 2) != 0) {
                                objRememberedValue2 = $composer2.rememberedValue();
                                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                    Object value$iv11111119 = AppKt::App$lambda$0$0;
                                    $composer2.updateRememberedValue(value$iv11111119);
                                    obj2 = value$iv11111119;
                                } else {
                                    obj2 = objRememberedValue2;
                                }
                                function0 = (Function0) obj2;
                            }
                            if ((i & 4) != 0) {
                                objRememberedValue = $composer2.rememberedValue();
                                if (objRememberedValue == Composer.Companion.getEmpty()) {
                                    Object value$iv111111110 = AppKt::App$lambda$1$0;
                                    $composer2.updateRememberedValue(value$iv111111110);
                                    obj = value$iv111111110;
                                } else {
                                    obj = objRememberedValue;
                                }
                                function1 = (Function0) obj;
                            }
                            if ((i & 8) != 0) {
                                isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                                $dirty &= -7169;
                            }
                            if ((i & 16) != 0) {
                                startSplashAnimation = true;
                            }
                            if ((i & 32) != 0) {
                                startupRuntimeEnabled = true;
                            }
                        } else {
                            if ((i & 1) != 0) {
                                navigateTo = null;
                            }
                            if ((i & 2) != 0) {
                                objRememberedValue2 = $composer2.rememberedValue();
                                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                    Object value$iv111111111 = AppKt::App$lambda$0$0;
                                    $composer2.updateRememberedValue(value$iv111111111);
                                    obj2 = value$iv111111111;
                                } else {
                                    obj2 = objRememberedValue2;
                                }
                                function0 = (Function0) obj2;
                            }
                            if ((i & 4) != 0) {
                                objRememberedValue = $composer2.rememberedValue();
                                if (objRememberedValue == Composer.Companion.getEmpty()) {
                                    Object value$iv111111112 = AppKt::App$lambda$1$0;
                                    $composer2.updateRememberedValue(value$iv111111112);
                                    obj = value$iv111111112;
                                } else {
                                    obj = objRememberedValue;
                                }
                                function1 = (Function0) obj;
                            }
                            if ((i & 8) != 0) {
                                isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                                $dirty &= -7169;
                            }
                            if ((i & 16) != 0) {
                                startSplashAnimation = true;
                            }
                            if ((i & 32) != 0) {
                                startupRuntimeEnabled = true;
                            }
                        }
                        $composer2.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(724205523, $dirty, -1, "com.darkdeveloper.kawaiianimes.App (App.kt:54)");
                        }
                        boolean z1111111111112 = startupRuntimeEnabled;
                        String str11111 = navigateTo;
                        Function0<Unit> function111111112 = function0;
                        Function0<Unit> function111111113 = function1;
                        boolean z1111111111113 = isChristmasSeason;
                        boolean z1111111111114 = startSplashAnimation;
                        KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(-909250731, true, (v6, v7) -> {
                            return App$lambda$2(r2, r3, r4, r5, r6, r7, v6, v7);
                        }, $composer2, 54), $composer2, 6);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        String str11112 = navigateTo;
                        Function0<Unit> function111111114 = function0;
                        Function0<Unit> function111111115 = function1;
                        boolean z1111111111115 = isChristmasSeason;
                        boolean z1111111111116 = startSplashAnimation;
                        boolean z1111111111117 = startupRuntimeEnabled;
                        scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                            return App$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                        });
                    }
                }
                i10 = $dirty;
                i11 = 196608;
                $dirty = i10 | i11;
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    $composer2.startDefaults();
                    if (($changed & 1) != 0) {
                        if ((i & 1) != 0) {
                            navigateTo = null;
                        }
                        if ((i & 2) != 0) {
                            objRememberedValue2 = $composer2.rememberedValue();
                            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                Object value$iv111111113 = AppKt::App$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv111111113);
                                obj2 = value$iv111111113;
                            } else {
                                obj2 = objRememberedValue2;
                            }
                            function0 = (Function0) obj2;
                        }
                        if ((i & 4) != 0) {
                            objRememberedValue = $composer2.rememberedValue();
                            if (objRememberedValue == Composer.Companion.getEmpty()) {
                                Object value$iv111111114 = AppKt::App$lambda$1$0;
                                $composer2.updateRememberedValue(value$iv111111114);
                                obj = value$iv111111114;
                            } else {
                                obj = objRememberedValue;
                            }
                            function1 = (Function0) obj;
                        }
                        if ((i & 8) != 0) {
                            isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                            $dirty &= -7169;
                        }
                        if ((i & 16) != 0) {
                            startSplashAnimation = true;
                        }
                        if ((i & 32) != 0) {
                            startupRuntimeEnabled = true;
                        }
                    } else {
                        if ((i & 1) != 0) {
                            navigateTo = null;
                        }
                        if ((i & 2) != 0) {
                            objRememberedValue2 = $composer2.rememberedValue();
                            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                Object value$iv111111115 = AppKt::App$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv111111115);
                                obj2 = value$iv111111115;
                            } else {
                                obj2 = objRememberedValue2;
                            }
                            function0 = (Function0) obj2;
                        }
                        if ((i & 4) != 0) {
                            objRememberedValue = $composer2.rememberedValue();
                            if (objRememberedValue == Composer.Companion.getEmpty()) {
                                Object value$iv111111116 = AppKt::App$lambda$1$0;
                                $composer2.updateRememberedValue(value$iv111111116);
                                obj = value$iv111111116;
                            } else {
                                obj = objRememberedValue;
                            }
                            function1 = (Function0) obj;
                        }
                        if ((i & 8) != 0) {
                            isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                            $dirty &= -7169;
                        }
                        if ((i & 16) != 0) {
                            startSplashAnimation = true;
                        }
                        if ((i & 32) != 0) {
                            startupRuntimeEnabled = true;
                        }
                    }
                    $composer2.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(724205523, $dirty, -1, "com.darkdeveloper.kawaiianimes.App (App.kt:54)");
                    }
                    boolean z1111111111118 = startupRuntimeEnabled;
                    String str11113 = navigateTo;
                    Function0<Unit> function111111116 = function0;
                    Function0<Unit> function111111117 = function1;
                    boolean z1111111111119 = isChristmasSeason;
                    boolean z11111111111110 = startSplashAnimation;
                    KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(-909250731, true, (v6, v7) -> {
                        return App$lambda$2(r2, r3, r4, r5, r6, r7, v6, v7);
                    }, $composer2, 54), $composer2, 6);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    String str11114 = navigateTo;
                    Function0<Unit> function111111118 = function0;
                    Function0<Unit> function111111119 = function1;
                    boolean z11111111111111 = isChristmasSeason;
                    boolean z11111111111112 = startSplashAnimation;
                    boolean z11111111111113 = startupRuntimeEnabled;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return App$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i8 = $dirty;
            i9 = 24576;
            $dirty = i8 | i9;
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i10 = $dirty;
                    if ($composer2.changed(startupRuntimeEnabled)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                }
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    $composer2.startDefaults();
                    if (($changed & 1) != 0) {
                        if ((i & 1) != 0) {
                            navigateTo = null;
                        }
                        if ((i & 2) != 0) {
                            objRememberedValue2 = $composer2.rememberedValue();
                            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                Object value$iv111111117 = AppKt::App$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv111111117);
                                obj2 = value$iv111111117;
                            } else {
                                obj2 = objRememberedValue2;
                            }
                            function0 = (Function0) obj2;
                        }
                        if ((i & 4) != 0) {
                            objRememberedValue = $composer2.rememberedValue();
                            if (objRememberedValue == Composer.Companion.getEmpty()) {
                                Object value$iv111111118 = AppKt::App$lambda$1$0;
                                $composer2.updateRememberedValue(value$iv111111118);
                                obj = value$iv111111118;
                            } else {
                                obj = objRememberedValue;
                            }
                            function1 = (Function0) obj;
                        }
                        if ((i & 8) != 0) {
                            isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                            $dirty &= -7169;
                        }
                        if ((i & 16) != 0) {
                            startSplashAnimation = true;
                        }
                        if ((i & 32) != 0) {
                            startupRuntimeEnabled = true;
                        }
                    } else {
                        if ((i & 1) != 0) {
                            navigateTo = null;
                        }
                        if ((i & 2) != 0) {
                            objRememberedValue2 = $composer2.rememberedValue();
                            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                Object value$iv111111119 = AppKt::App$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv111111119);
                                obj2 = value$iv111111119;
                            } else {
                                obj2 = objRememberedValue2;
                            }
                            function0 = (Function0) obj2;
                        }
                        if ((i & 4) != 0) {
                            objRememberedValue = $composer2.rememberedValue();
                            if (objRememberedValue == Composer.Companion.getEmpty()) {
                                Object value$iv1111111110 = AppKt::App$lambda$1$0;
                                $composer2.updateRememberedValue(value$iv1111111110);
                                obj = value$iv1111111110;
                            } else {
                                obj = objRememberedValue;
                            }
                            function1 = (Function0) obj;
                        }
                        if ((i & 8) != 0) {
                            isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                            $dirty &= -7169;
                        }
                        if ((i & 16) != 0) {
                            startSplashAnimation = true;
                        }
                        if ((i & 32) != 0) {
                            startupRuntimeEnabled = true;
                        }
                    }
                    $composer2.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(724205523, $dirty, -1, "com.darkdeveloper.kawaiianimes.App (App.kt:54)");
                    }
                    boolean z11111111111114 = startupRuntimeEnabled;
                    String str11115 = navigateTo;
                    Function0<Unit> function1111111110 = function0;
                    Function0<Unit> function1111111111 = function1;
                    boolean z11111111111115 = isChristmasSeason;
                    boolean z11111111111116 = startSplashAnimation;
                    KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(-909250731, true, (v6, v7) -> {
                        return App$lambda$2(r2, r3, r4, r5, r6, r7, v6, v7);
                    }, $composer2, 54), $composer2, 6);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    String str11116 = navigateTo;
                    Function0<Unit> function1111111112 = function0;
                    Function0<Unit> function1111111113 = function1;
                    boolean z11111111111117 = isChristmasSeason;
                    boolean z11111111111118 = startSplashAnimation;
                    boolean z11111111111119 = startupRuntimeEnabled;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return App$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i10 = $dirty;
            i11 = 196608;
            $dirty = i10 | i11;
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                $composer2.startDefaults();
                if (($changed & 1) != 0) {
                    if ((i & 1) != 0) {
                        navigateTo = null;
                    }
                    if ((i & 2) != 0) {
                        objRememberedValue2 = $composer2.rememberedValue();
                        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                            Object value$iv1111111111 = AppKt::App$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv1111111111);
                            obj2 = value$iv1111111111;
                        } else {
                            obj2 = objRememberedValue2;
                        }
                        function0 = (Function0) obj2;
                    }
                    if ((i & 4) != 0) {
                        objRememberedValue = $composer2.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            Object value$iv1111111112 = AppKt::App$lambda$1$0;
                            $composer2.updateRememberedValue(value$iv1111111112);
                            obj = value$iv1111111112;
                        } else {
                            obj = objRememberedValue;
                        }
                        function1 = (Function0) obj;
                    }
                    if ((i & 8) != 0) {
                        isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                        $dirty &= -7169;
                    }
                    if ((i & 16) != 0) {
                        startSplashAnimation = true;
                    }
                    if ((i & 32) != 0) {
                        startupRuntimeEnabled = true;
                    }
                } else {
                    if ((i & 1) != 0) {
                        navigateTo = null;
                    }
                    if ((i & 2) != 0) {
                        objRememberedValue2 = $composer2.rememberedValue();
                        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                            Object value$iv1111111113 = AppKt::App$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv1111111113);
                            obj2 = value$iv1111111113;
                        } else {
                            obj2 = objRememberedValue2;
                        }
                        function0 = (Function0) obj2;
                    }
                    if ((i & 4) != 0) {
                        objRememberedValue = $composer2.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            Object value$iv1111111114 = AppKt::App$lambda$1$0;
                            $composer2.updateRememberedValue(value$iv1111111114);
                            obj = value$iv1111111114;
                        } else {
                            obj = objRememberedValue;
                        }
                        function1 = (Function0) obj;
                    }
                    if ((i & 8) != 0) {
                        isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                        $dirty &= -7169;
                    }
                    if ((i & 16) != 0) {
                        startSplashAnimation = true;
                    }
                    if ((i & 32) != 0) {
                        startupRuntimeEnabled = true;
                    }
                }
                $composer2.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(724205523, $dirty, -1, "com.darkdeveloper.kawaiianimes.App (App.kt:54)");
                }
                boolean z111111111111110 = startupRuntimeEnabled;
                String str11117 = navigateTo;
                Function0<Unit> function1111111114 = function0;
                Function0<Unit> function1111111115 = function1;
                boolean z111111111111111 = isChristmasSeason;
                boolean z111111111111112 = startSplashAnimation;
                KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(-909250731, true, (v6, v7) -> {
                    return App$lambda$2(r2, r3, r4, r5, r6, r7, v6, v7);
                }, $composer2, 54), $composer2, 6);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                String str11118 = navigateTo;
                Function0<Unit> function1111111116 = function0;
                Function0<Unit> function1111111117 = function1;
                boolean z111111111111113 = isChristmasSeason;
                boolean z111111111111114 = startSplashAnimation;
                boolean z111111111111115 = startupRuntimeEnabled;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return App$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i4 = $dirty;
        i5 = 48;
        $dirty = i4 | i5;
        if ((i & 4) != 0) {
            if (($changed & 384) == 0) {
                i6 = $dirty;
                if ($composer2.changedInstance(function1)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
            }
            if (($changed & 3072) == 0) {
                int i19 = $dirty;
                if ((i & 8) == 0) {
                    i12 = 1024;
                } else {
                    i12 = 1024;
                }
                $dirty = i19 | i12;
            }
            if ((i & 16) != 0) {
                if (($changed & 24576) == 0) {
                    i8 = $dirty;
                    if ($composer2.changed(startSplashAnimation)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                }
                if ((i & 32) != 0) {
                    if (($changed & 196608) == 0) {
                        i10 = $dirty;
                        if ($composer2.changed(startupRuntimeEnabled)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                    }
                    if (($dirty & 74899) != 74898) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        $composer2.skipToGroupEnd();
                    } else {
                        $composer2.startDefaults();
                        if (($changed & 1) != 0) {
                            if ((i & 1) != 0) {
                                navigateTo = null;
                            }
                            if ((i & 2) != 0) {
                                objRememberedValue2 = $composer2.rememberedValue();
                                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                    Object value$iv1111111115 = AppKt::App$lambda$0$0;
                                    $composer2.updateRememberedValue(value$iv1111111115);
                                    obj2 = value$iv1111111115;
                                } else {
                                    obj2 = objRememberedValue2;
                                }
                                function0 = (Function0) obj2;
                            }
                            if ((i & 4) != 0) {
                                objRememberedValue = $composer2.rememberedValue();
                                if (objRememberedValue == Composer.Companion.getEmpty()) {
                                    Object value$iv1111111116 = AppKt::App$lambda$1$0;
                                    $composer2.updateRememberedValue(value$iv1111111116);
                                    obj = value$iv1111111116;
                                } else {
                                    obj = objRememberedValue;
                                }
                                function1 = (Function0) obj;
                            }
                            if ((i & 8) != 0) {
                                isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                                $dirty &= -7169;
                            }
                            if ((i & 16) != 0) {
                                startSplashAnimation = true;
                            }
                            if ((i & 32) != 0) {
                                startupRuntimeEnabled = true;
                            }
                        } else {
                            if ((i & 1) != 0) {
                                navigateTo = null;
                            }
                            if ((i & 2) != 0) {
                                objRememberedValue2 = $composer2.rememberedValue();
                                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                    Object value$iv1111111117 = AppKt::App$lambda$0$0;
                                    $composer2.updateRememberedValue(value$iv1111111117);
                                    obj2 = value$iv1111111117;
                                } else {
                                    obj2 = objRememberedValue2;
                                }
                                function0 = (Function0) obj2;
                            }
                            if ((i & 4) != 0) {
                                objRememberedValue = $composer2.rememberedValue();
                                if (objRememberedValue == Composer.Companion.getEmpty()) {
                                    Object value$iv1111111118 = AppKt::App$lambda$1$0;
                                    $composer2.updateRememberedValue(value$iv1111111118);
                                    obj = value$iv1111111118;
                                } else {
                                    obj = objRememberedValue;
                                }
                                function1 = (Function0) obj;
                            }
                            if ((i & 8) != 0) {
                                isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                                $dirty &= -7169;
                            }
                            if ((i & 16) != 0) {
                                startSplashAnimation = true;
                            }
                            if ((i & 32) != 0) {
                                startupRuntimeEnabled = true;
                            }
                        }
                        $composer2.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(724205523, $dirty, -1, "com.darkdeveloper.kawaiianimes.App (App.kt:54)");
                        }
                        boolean z111111111111116 = startupRuntimeEnabled;
                        String str11119 = navigateTo;
                        Function0<Unit> function1111111118 = function0;
                        Function0<Unit> function1111111119 = function1;
                        boolean z111111111111117 = isChristmasSeason;
                        boolean z111111111111118 = startSplashAnimation;
                        KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(-909250731, true, (v6, v7) -> {
                            return App$lambda$2(r2, r3, r4, r5, r6, r7, v6, v7);
                        }, $composer2, 54), $composer2, 6);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        String str111110 = navigateTo;
                        Function0<Unit> function11111111110 = function0;
                        Function0<Unit> function11111111111 = function1;
                        boolean z111111111111119 = isChristmasSeason;
                        boolean z1111111111111110 = startSplashAnimation;
                        boolean z1111111111111111 = startupRuntimeEnabled;
                        scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                            return App$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                        });
                    }
                }
                i10 = $dirty;
                i11 = 196608;
                $dirty = i10 | i11;
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    $composer2.startDefaults();
                    if (($changed & 1) != 0) {
                        if ((i & 1) != 0) {
                            navigateTo = null;
                        }
                        if ((i & 2) != 0) {
                            objRememberedValue2 = $composer2.rememberedValue();
                            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                Object value$iv1111111119 = AppKt::App$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv1111111119);
                                obj2 = value$iv1111111119;
                            } else {
                                obj2 = objRememberedValue2;
                            }
                            function0 = (Function0) obj2;
                        }
                        if ((i & 4) != 0) {
                            objRememberedValue = $composer2.rememberedValue();
                            if (objRememberedValue == Composer.Companion.getEmpty()) {
                                Object value$iv11111111110 = AppKt::App$lambda$1$0;
                                $composer2.updateRememberedValue(value$iv11111111110);
                                obj = value$iv11111111110;
                            } else {
                                obj = objRememberedValue;
                            }
                            function1 = (Function0) obj;
                        }
                        if ((i & 8) != 0) {
                            isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                            $dirty &= -7169;
                        }
                        if ((i & 16) != 0) {
                            startSplashAnimation = true;
                        }
                        if ((i & 32) != 0) {
                            startupRuntimeEnabled = true;
                        }
                    } else {
                        if ((i & 1) != 0) {
                            navigateTo = null;
                        }
                        if ((i & 2) != 0) {
                            objRememberedValue2 = $composer2.rememberedValue();
                            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                Object value$iv11111111111 = AppKt::App$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv11111111111);
                                obj2 = value$iv11111111111;
                            } else {
                                obj2 = objRememberedValue2;
                            }
                            function0 = (Function0) obj2;
                        }
                        if ((i & 4) != 0) {
                            objRememberedValue = $composer2.rememberedValue();
                            if (objRememberedValue == Composer.Companion.getEmpty()) {
                                Object value$iv11111111112 = AppKt::App$lambda$1$0;
                                $composer2.updateRememberedValue(value$iv11111111112);
                                obj = value$iv11111111112;
                            } else {
                                obj = objRememberedValue;
                            }
                            function1 = (Function0) obj;
                        }
                        if ((i & 8) != 0) {
                            isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                            $dirty &= -7169;
                        }
                        if ((i & 16) != 0) {
                            startSplashAnimation = true;
                        }
                        if ((i & 32) != 0) {
                            startupRuntimeEnabled = true;
                        }
                    }
                    $composer2.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(724205523, $dirty, -1, "com.darkdeveloper.kawaiianimes.App (App.kt:54)");
                    }
                    boolean z1111111111111112 = startupRuntimeEnabled;
                    String str111111 = navigateTo;
                    Function0<Unit> function11111111112 = function0;
                    Function0<Unit> function11111111113 = function1;
                    boolean z1111111111111113 = isChristmasSeason;
                    boolean z1111111111111114 = startSplashAnimation;
                    KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(-909250731, true, (v6, v7) -> {
                        return App$lambda$2(r2, r3, r4, r5, r6, r7, v6, v7);
                    }, $composer2, 54), $composer2, 6);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    String str111112 = navigateTo;
                    Function0<Unit> function11111111114 = function0;
                    Function0<Unit> function11111111115 = function1;
                    boolean z1111111111111115 = isChristmasSeason;
                    boolean z1111111111111116 = startSplashAnimation;
                    boolean z1111111111111117 = startupRuntimeEnabled;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return App$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i8 = $dirty;
            i9 = 24576;
            $dirty = i8 | i9;
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i10 = $dirty;
                    if ($composer2.changed(startupRuntimeEnabled)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                }
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    $composer2.startDefaults();
                    if (($changed & 1) != 0) {
                        if ((i & 1) != 0) {
                            navigateTo = null;
                        }
                        if ((i & 2) != 0) {
                            objRememberedValue2 = $composer2.rememberedValue();
                            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                Object value$iv11111111113 = AppKt::App$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv11111111113);
                                obj2 = value$iv11111111113;
                            } else {
                                obj2 = objRememberedValue2;
                            }
                            function0 = (Function0) obj2;
                        }
                        if ((i & 4) != 0) {
                            objRememberedValue = $composer2.rememberedValue();
                            if (objRememberedValue == Composer.Companion.getEmpty()) {
                                Object value$iv11111111114 = AppKt::App$lambda$1$0;
                                $composer2.updateRememberedValue(value$iv11111111114);
                                obj = value$iv11111111114;
                            } else {
                                obj = objRememberedValue;
                            }
                            function1 = (Function0) obj;
                        }
                        if ((i & 8) != 0) {
                            isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                            $dirty &= -7169;
                        }
                        if ((i & 16) != 0) {
                            startSplashAnimation = true;
                        }
                        if ((i & 32) != 0) {
                            startupRuntimeEnabled = true;
                        }
                    } else {
                        if ((i & 1) != 0) {
                            navigateTo = null;
                        }
                        if ((i & 2) != 0) {
                            objRememberedValue2 = $composer2.rememberedValue();
                            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                Object value$iv11111111115 = AppKt::App$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv11111111115);
                                obj2 = value$iv11111111115;
                            } else {
                                obj2 = objRememberedValue2;
                            }
                            function0 = (Function0) obj2;
                        }
                        if ((i & 4) != 0) {
                            objRememberedValue = $composer2.rememberedValue();
                            if (objRememberedValue == Composer.Companion.getEmpty()) {
                                Object value$iv11111111116 = AppKt::App$lambda$1$0;
                                $composer2.updateRememberedValue(value$iv11111111116);
                                obj = value$iv11111111116;
                            } else {
                                obj = objRememberedValue;
                            }
                            function1 = (Function0) obj;
                        }
                        if ((i & 8) != 0) {
                            isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                            $dirty &= -7169;
                        }
                        if ((i & 16) != 0) {
                            startSplashAnimation = true;
                        }
                        if ((i & 32) != 0) {
                            startupRuntimeEnabled = true;
                        }
                    }
                    $composer2.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(724205523, $dirty, -1, "com.darkdeveloper.kawaiianimes.App (App.kt:54)");
                    }
                    boolean z1111111111111118 = startupRuntimeEnabled;
                    String str111113 = navigateTo;
                    Function0<Unit> function11111111116 = function0;
                    Function0<Unit> function11111111117 = function1;
                    boolean z1111111111111119 = isChristmasSeason;
                    boolean z11111111111111110 = startSplashAnimation;
                    KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(-909250731, true, (v6, v7) -> {
                        return App$lambda$2(r2, r3, r4, r5, r6, r7, v6, v7);
                    }, $composer2, 54), $composer2, 6);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    String str111114 = navigateTo;
                    Function0<Unit> function11111111118 = function0;
                    Function0<Unit> function11111111119 = function1;
                    boolean z11111111111111111 = isChristmasSeason;
                    boolean z11111111111111112 = startSplashAnimation;
                    boolean z11111111111111113 = startupRuntimeEnabled;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return App$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i10 = $dirty;
            i11 = 196608;
            $dirty = i10 | i11;
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                $composer2.startDefaults();
                if (($changed & 1) != 0) {
                    if ((i & 1) != 0) {
                        navigateTo = null;
                    }
                    if ((i & 2) != 0) {
                        objRememberedValue2 = $composer2.rememberedValue();
                        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                            Object value$iv11111111117 = AppKt::App$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv11111111117);
                            obj2 = value$iv11111111117;
                        } else {
                            obj2 = objRememberedValue2;
                        }
                        function0 = (Function0) obj2;
                    }
                    if ((i & 4) != 0) {
                        objRememberedValue = $composer2.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            Object value$iv11111111118 = AppKt::App$lambda$1$0;
                            $composer2.updateRememberedValue(value$iv11111111118);
                            obj = value$iv11111111118;
                        } else {
                            obj = objRememberedValue;
                        }
                        function1 = (Function0) obj;
                    }
                    if ((i & 8) != 0) {
                        isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                        $dirty &= -7169;
                    }
                    if ((i & 16) != 0) {
                        startSplashAnimation = true;
                    }
                    if ((i & 32) != 0) {
                        startupRuntimeEnabled = true;
                    }
                } else {
                    if ((i & 1) != 0) {
                        navigateTo = null;
                    }
                    if ((i & 2) != 0) {
                        objRememberedValue2 = $composer2.rememberedValue();
                        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                            Object value$iv11111111119 = AppKt::App$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv11111111119);
                            obj2 = value$iv11111111119;
                        } else {
                            obj2 = objRememberedValue2;
                        }
                        function0 = (Function0) obj2;
                    }
                    if ((i & 4) != 0) {
                        objRememberedValue = $composer2.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            Object value$iv111111111110 = AppKt::App$lambda$1$0;
                            $composer2.updateRememberedValue(value$iv111111111110);
                            obj = value$iv111111111110;
                        } else {
                            obj = objRememberedValue;
                        }
                        function1 = (Function0) obj;
                    }
                    if ((i & 8) != 0) {
                        isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                        $dirty &= -7169;
                    }
                    if ((i & 16) != 0) {
                        startSplashAnimation = true;
                    }
                    if ((i & 32) != 0) {
                        startupRuntimeEnabled = true;
                    }
                }
                $composer2.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(724205523, $dirty, -1, "com.darkdeveloper.kawaiianimes.App (App.kt:54)");
                }
                boolean z11111111111111114 = startupRuntimeEnabled;
                String str111115 = navigateTo;
                Function0<Unit> function111111111110 = function0;
                Function0<Unit> function111111111111 = function1;
                boolean z11111111111111115 = isChristmasSeason;
                boolean z11111111111111116 = startSplashAnimation;
                KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(-909250731, true, (v6, v7) -> {
                    return App$lambda$2(r2, r3, r4, r5, r6, r7, v6, v7);
                }, $composer2, 54), $composer2, 6);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                String str111116 = navigateTo;
                Function0<Unit> function111111111112 = function0;
                Function0<Unit> function111111111113 = function1;
                boolean z11111111111111117 = isChristmasSeason;
                boolean z11111111111111118 = startSplashAnimation;
                boolean z11111111111111119 = startupRuntimeEnabled;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return App$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i6 = $dirty;
        i7 = 384;
        $dirty = i6 | i7;
        if (($changed & 3072) == 0) {
            int i110 = $dirty;
            if ((i & 8) == 0) {
                i12 = 1024;
            } else {
                i12 = 1024;
            }
            $dirty = i110 | i12;
        }
        if ((i & 16) != 0) {
            if (($changed & 24576) == 0) {
                i8 = $dirty;
                if ($composer2.changed(startSplashAnimation)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
            }
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i10 = $dirty;
                    if ($composer2.changed(startupRuntimeEnabled)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                }
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    $composer2.startDefaults();
                    if (($changed & 1) != 0) {
                        if ((i & 1) != 0) {
                            navigateTo = null;
                        }
                        if ((i & 2) != 0) {
                            objRememberedValue2 = $composer2.rememberedValue();
                            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                Object value$iv111111111111 = AppKt::App$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv111111111111);
                                obj2 = value$iv111111111111;
                            } else {
                                obj2 = objRememberedValue2;
                            }
                            function0 = (Function0) obj2;
                        }
                        if ((i & 4) != 0) {
                            objRememberedValue = $composer2.rememberedValue();
                            if (objRememberedValue == Composer.Companion.getEmpty()) {
                                Object value$iv111111111112 = AppKt::App$lambda$1$0;
                                $composer2.updateRememberedValue(value$iv111111111112);
                                obj = value$iv111111111112;
                            } else {
                                obj = objRememberedValue;
                            }
                            function1 = (Function0) obj;
                        }
                        if ((i & 8) != 0) {
                            isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                            $dirty &= -7169;
                        }
                        if ((i & 16) != 0) {
                            startSplashAnimation = true;
                        }
                        if ((i & 32) != 0) {
                            startupRuntimeEnabled = true;
                        }
                    } else {
                        if ((i & 1) != 0) {
                            navigateTo = null;
                        }
                        if ((i & 2) != 0) {
                            objRememberedValue2 = $composer2.rememberedValue();
                            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                Object value$iv111111111113 = AppKt::App$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv111111111113);
                                obj2 = value$iv111111111113;
                            } else {
                                obj2 = objRememberedValue2;
                            }
                            function0 = (Function0) obj2;
                        }
                        if ((i & 4) != 0) {
                            objRememberedValue = $composer2.rememberedValue();
                            if (objRememberedValue == Composer.Companion.getEmpty()) {
                                Object value$iv111111111114 = AppKt::App$lambda$1$0;
                                $composer2.updateRememberedValue(value$iv111111111114);
                                obj = value$iv111111111114;
                            } else {
                                obj = objRememberedValue;
                            }
                            function1 = (Function0) obj;
                        }
                        if ((i & 8) != 0) {
                            isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                            $dirty &= -7169;
                        }
                        if ((i & 16) != 0) {
                            startSplashAnimation = true;
                        }
                        if ((i & 32) != 0) {
                            startupRuntimeEnabled = true;
                        }
                    }
                    $composer2.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(724205523, $dirty, -1, "com.darkdeveloper.kawaiianimes.App (App.kt:54)");
                    }
                    boolean z111111111111111110 = startupRuntimeEnabled;
                    String str111117 = navigateTo;
                    Function0<Unit> function111111111114 = function0;
                    Function0<Unit> function111111111115 = function1;
                    boolean z111111111111111111 = isChristmasSeason;
                    boolean z111111111111111112 = startSplashAnimation;
                    KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(-909250731, true, (v6, v7) -> {
                        return App$lambda$2(r2, r3, r4, r5, r6, r7, v6, v7);
                    }, $composer2, 54), $composer2, 6);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    String str111118 = navigateTo;
                    Function0<Unit> function111111111116 = function0;
                    Function0<Unit> function111111111117 = function1;
                    boolean z111111111111111113 = isChristmasSeason;
                    boolean z111111111111111114 = startSplashAnimation;
                    boolean z111111111111111115 = startupRuntimeEnabled;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return App$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i10 = $dirty;
            i11 = 196608;
            $dirty = i10 | i11;
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                $composer2.startDefaults();
                if (($changed & 1) != 0) {
                    if ((i & 1) != 0) {
                        navigateTo = null;
                    }
                    if ((i & 2) != 0) {
                        objRememberedValue2 = $composer2.rememberedValue();
                        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                            Object value$iv111111111115 = AppKt::App$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv111111111115);
                            obj2 = value$iv111111111115;
                        } else {
                            obj2 = objRememberedValue2;
                        }
                        function0 = (Function0) obj2;
                    }
                    if ((i & 4) != 0) {
                        objRememberedValue = $composer2.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            Object value$iv111111111116 = AppKt::App$lambda$1$0;
                            $composer2.updateRememberedValue(value$iv111111111116);
                            obj = value$iv111111111116;
                        } else {
                            obj = objRememberedValue;
                        }
                        function1 = (Function0) obj;
                    }
                    if ((i & 8) != 0) {
                        isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                        $dirty &= -7169;
                    }
                    if ((i & 16) != 0) {
                        startSplashAnimation = true;
                    }
                    if ((i & 32) != 0) {
                        startupRuntimeEnabled = true;
                    }
                } else {
                    if ((i & 1) != 0) {
                        navigateTo = null;
                    }
                    if ((i & 2) != 0) {
                        objRememberedValue2 = $composer2.rememberedValue();
                        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                            Object value$iv111111111117 = AppKt::App$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv111111111117);
                            obj2 = value$iv111111111117;
                        } else {
                            obj2 = objRememberedValue2;
                        }
                        function0 = (Function0) obj2;
                    }
                    if ((i & 4) != 0) {
                        objRememberedValue = $composer2.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            Object value$iv111111111118 = AppKt::App$lambda$1$0;
                            $composer2.updateRememberedValue(value$iv111111111118);
                            obj = value$iv111111111118;
                        } else {
                            obj = objRememberedValue;
                        }
                        function1 = (Function0) obj;
                    }
                    if ((i & 8) != 0) {
                        isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                        $dirty &= -7169;
                    }
                    if ((i & 16) != 0) {
                        startSplashAnimation = true;
                    }
                    if ((i & 32) != 0) {
                        startupRuntimeEnabled = true;
                    }
                }
                $composer2.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(724205523, $dirty, -1, "com.darkdeveloper.kawaiianimes.App (App.kt:54)");
                }
                boolean z111111111111111116 = startupRuntimeEnabled;
                String str111119 = navigateTo;
                Function0<Unit> function111111111118 = function0;
                Function0<Unit> function111111111119 = function1;
                boolean z111111111111111117 = isChristmasSeason;
                boolean z111111111111111118 = startSplashAnimation;
                KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(-909250731, true, (v6, v7) -> {
                    return App$lambda$2(r2, r3, r4, r5, r6, r7, v6, v7);
                }, $composer2, 54), $composer2, 6);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                String str1111110 = navigateTo;
                Function0<Unit> function1111111111110 = function0;
                Function0<Unit> function1111111111111 = function1;
                boolean z111111111111111119 = isChristmasSeason;
                boolean z1111111111111111110 = startSplashAnimation;
                boolean z1111111111111111111 = startupRuntimeEnabled;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return App$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i8 = $dirty;
        i9 = 24576;
        $dirty = i8 | i9;
        if ((i & 32) != 0) {
            if (($changed & 196608) == 0) {
                i10 = $dirty;
                if ($composer2.changed(startupRuntimeEnabled)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
            }
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                $composer2.startDefaults();
                if (($changed & 1) != 0) {
                    if ((i & 1) != 0) {
                        navigateTo = null;
                    }
                    if ((i & 2) != 0) {
                        objRememberedValue2 = $composer2.rememberedValue();
                        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                            Object value$iv111111111119 = AppKt::App$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv111111111119);
                            obj2 = value$iv111111111119;
                        } else {
                            obj2 = objRememberedValue2;
                        }
                        function0 = (Function0) obj2;
                    }
                    if ((i & 4) != 0) {
                        objRememberedValue = $composer2.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            Object value$iv1111111111110 = AppKt::App$lambda$1$0;
                            $composer2.updateRememberedValue(value$iv1111111111110);
                            obj = value$iv1111111111110;
                        } else {
                            obj = objRememberedValue;
                        }
                        function1 = (Function0) obj;
                    }
                    if ((i & 8) != 0) {
                        isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                        $dirty &= -7169;
                    }
                    if ((i & 16) != 0) {
                        startSplashAnimation = true;
                    }
                    if ((i & 32) != 0) {
                        startupRuntimeEnabled = true;
                    }
                } else {
                    if ((i & 1) != 0) {
                        navigateTo = null;
                    }
                    if ((i & 2) != 0) {
                        objRememberedValue2 = $composer2.rememberedValue();
                        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                            Object value$iv1111111111111 = AppKt::App$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv1111111111111);
                            obj2 = value$iv1111111111111;
                        } else {
                            obj2 = objRememberedValue2;
                        }
                        function0 = (Function0) obj2;
                    }
                    if ((i & 4) != 0) {
                        objRememberedValue = $composer2.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            Object value$iv1111111111112 = AppKt::App$lambda$1$0;
                            $composer2.updateRememberedValue(value$iv1111111111112);
                            obj = value$iv1111111111112;
                        } else {
                            obj = objRememberedValue;
                        }
                        function1 = (Function0) obj;
                    }
                    if ((i & 8) != 0) {
                        isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                        $dirty &= -7169;
                    }
                    if ((i & 16) != 0) {
                        startSplashAnimation = true;
                    }
                    if ((i & 32) != 0) {
                        startupRuntimeEnabled = true;
                    }
                }
                $composer2.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(724205523, $dirty, -1, "com.darkdeveloper.kawaiianimes.App (App.kt:54)");
                }
                boolean z1111111111111111112 = startupRuntimeEnabled;
                String str1111111 = navigateTo;
                Function0<Unit> function1111111111112 = function0;
                Function0<Unit> function1111111111113 = function1;
                boolean z1111111111111111113 = isChristmasSeason;
                boolean z1111111111111111114 = startSplashAnimation;
                KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(-909250731, true, (v6, v7) -> {
                    return App$lambda$2(r2, r3, r4, r5, r6, r7, v6, v7);
                }, $composer2, 54), $composer2, 6);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                String str1111112 = navigateTo;
                Function0<Unit> function1111111111114 = function0;
                Function0<Unit> function1111111111115 = function1;
                boolean z1111111111111111115 = isChristmasSeason;
                boolean z1111111111111111116 = startSplashAnimation;
                boolean z1111111111111111117 = startupRuntimeEnabled;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return App$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i10 = $dirty;
        i11 = 196608;
        $dirty = i10 | i11;
        if (($dirty & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            $composer2.startDefaults();
            if (($changed & 1) != 0) {
                if ((i & 1) != 0) {
                    navigateTo = null;
                }
                if ((i & 2) != 0) {
                    objRememberedValue2 = $composer2.rememberedValue();
                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                        Object value$iv1111111111113 = AppKt::App$lambda$0$0;
                        $composer2.updateRememberedValue(value$iv1111111111113);
                        obj2 = value$iv1111111111113;
                    } else {
                        obj2 = objRememberedValue2;
                    }
                    function0 = (Function0) obj2;
                }
                if ((i & 4) != 0) {
                    objRememberedValue = $composer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        Object value$iv1111111111114 = AppKt::App$lambda$1$0;
                        $composer2.updateRememberedValue(value$iv1111111111114);
                        obj = value$iv1111111111114;
                    } else {
                        obj = objRememberedValue;
                    }
                    function1 = (Function0) obj;
                }
                if ((i & 8) != 0) {
                    isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                    $dirty &= -7169;
                }
                if ((i & 16) != 0) {
                    startSplashAnimation = true;
                }
                if ((i & 32) != 0) {
                    startupRuntimeEnabled = true;
                }
            } else {
                if ((i & 1) != 0) {
                    navigateTo = null;
                }
                if ((i & 2) != 0) {
                    objRememberedValue2 = $composer2.rememberedValue();
                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                        Object value$iv1111111111115 = AppKt::App$lambda$0$0;
                        $composer2.updateRememberedValue(value$iv1111111111115);
                        obj2 = value$iv1111111111115;
                    } else {
                        obj2 = objRememberedValue2;
                    }
                    function0 = (Function0) obj2;
                }
                if ((i & 4) != 0) {
                    objRememberedValue = $composer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        Object value$iv1111111111116 = AppKt::App$lambda$1$0;
                        $composer2.updateRememberedValue(value$iv1111111111116);
                        obj = value$iv1111111111116;
                    } else {
                        obj = objRememberedValue;
                    }
                    function1 = (Function0) obj;
                }
                if ((i & 8) != 0) {
                    isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                    $dirty &= -7169;
                }
                if ((i & 16) != 0) {
                    startSplashAnimation = true;
                }
                if ((i & 32) != 0) {
                    startupRuntimeEnabled = true;
                }
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(724205523, $dirty, -1, "com.darkdeveloper.kawaiianimes.App (App.kt:54)");
            }
            boolean z1111111111111111118 = startupRuntimeEnabled;
            String str1111113 = navigateTo;
            Function0<Unit> function1111111111116 = function0;
            Function0<Unit> function1111111111117 = function1;
            boolean z1111111111111111119 = isChristmasSeason;
            boolean z11111111111111111110 = startSplashAnimation;
            KawaiiThemeKt.KawaiiTheme(ComposableLambdaKt.rememberComposableLambda(-909250731, true, (v6, v7) -> {
                return App$lambda$2(r2, r3, r4, r5, r6, r7, v6, v7);
            }, $composer2, 54), $composer2, 6);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            String str1111114 = navigateTo;
            Function0<Unit> function1111111111118 = function0;
            Function0<Unit> function1111111111119 = function1;
            boolean z11111111111111111111 = isChristmasSeason;
            boolean z11111111111111111112 = startSplashAnimation;
            boolean z11111111111111111113 = startupRuntimeEnabled;
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return App$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -909250731, startOffset = 2266, endOffset = 3263)
    @Composable
    private static final Unit App$lambda$2(boolean $startupRuntimeEnabled, String $navigateTo, Function0 $onNavigationConsumed, Function0 $onSplashAnimationFinished, boolean $isChristmasSeason, boolean $startSplashAnimation, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-909250731, $changed, -1, "com.darkdeveloper.kawaiianimes.App.<anonymous> (App.kt:56)");
            }
            CatalogStartupGateKt.CatalogStartupGate($startupRuntimeEnabled, ComposableLambdaKt.rememberComposableLambda(-598072718, true, (v6, v7) -> {
                return App$lambda$2$0(r3, r4, r5, r6, r7, r8, v6, v7);
            }, $composer, 54), $composer, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -598072718, startOffset = 2328, endOffset = 3257)
    @Composable
    private static final Unit App$lambda$2$0(boolean $startupRuntimeEnabled, String $navigateTo, Function0 $onNavigationConsumed, Function0 $onSplashAnimationFinished, boolean $isChristmasSeason, boolean $startSplashAnimation, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        StartupRuntimeState startupRuntimeState;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-598072718, $changed, -1, "com.darkdeveloper.kawaiianimes.App.<anonymous>.<anonymous> (App.kt:57)");
            }
            if ($startupRuntimeEnabled) {
                $composer.startReplaceGroup(777737615);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(44653780, 0, -1, "com.darkdeveloper.kawaiianimes.rememberStartupRuntimeState (App.kt:90)");
                }
                Scope scopeCurrentKoinScope = KoinApplicationKt.currentKoinScope($composer, 0);
                boolean zChanged = $composer.changed((Object) null) | $composer.changed(scopeCurrentKoinScope);
                Object objRememberedValue = $composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                    $composer.updateRememberedValue(Scope.get$default(scopeCurrentKoinScope, Reflection.getOrCreateKotlinClass(DohRuntimeConfig.class), (Qualifier) null, (Function0) null, 4, (Object) null));
                }
                Scope scopeCurrentKoinScope2 = KoinApplicationKt.currentKoinScope($composer, 0);
                boolean zChanged2 = $composer.changed((Object) null) | $composer.changed(scopeCurrentKoinScope2);
                Object objRememberedValue2 = $composer.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                    Object obj8 = Scope.get$default(scopeCurrentKoinScope2, Reflection.getOrCreateKotlinClass(FirebaseService.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                    $composer.updateRememberedValue(obj8);
                    obj = obj8;
                } else {
                    obj = objRememberedValue2;
                }
                FirebaseService firebaseService = (FirebaseService) obj;
                Scope scopeCurrentKoinScope3 = KoinApplicationKt.currentKoinScope($composer, 0);
                boolean zChanged3 = $composer.changed((Object) null) | $composer.changed(scopeCurrentKoinScope3);
                Object objRememberedValue3 = $composer.rememberedValue();
                if (zChanged3 || objRememberedValue3 == Composer.Companion.getEmpty()) {
                    Object obj9 = Scope.get$default(scopeCurrentKoinScope3, Reflection.getOrCreateKotlinClass(UpdateChecker.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                    $composer.updateRememberedValue(obj9);
                    obj2 = obj9;
                } else {
                    obj2 = objRememberedValue3;
                }
                UpdateChecker updateChecker = (UpdateChecker) obj2;
                Scope scopeCurrentKoinScope4 = KoinApplicationKt.currentKoinScope($composer, 0);
                boolean zChanged4 = $composer.changed((Object) null) | $composer.changed(scopeCurrentKoinScope4);
                Object objRememberedValue4 = $composer.rememberedValue();
                if (zChanged4 || objRememberedValue4 == Composer.Companion.getEmpty()) {
                    Object obj10 = Scope.get$default(scopeCurrentKoinScope4, Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                    $composer.updateRememberedValue(obj10);
                    obj3 = obj10;
                } else {
                    obj3 = objRememberedValue4;
                }
                State stateCollectAsState = SnapshotStateKt.collectAsState(((SessionManager) obj3).getSessionState(), (CoroutineContext) null, (SnapshotMutationPolicy) null, $composer, 0, 3);
                Object objRememberedValue5 = $composer.rememberedValue();
                if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer.updateRememberedValue(mutableStateMutableStateOf$default);
                    obj4 = mutableStateMutableStateOf$default;
                } else {
                    obj4 = objRememberedValue5;
                }
                State state = (MutableState) obj4;
                Object objRememberedValue6 = $composer.rememberedValue();
                if (objRememberedValue6 == Composer.Companion.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer.updateRememberedValue(mutableStateMutableStateOf$default2);
                    obj5 = mutableStateMutableStateOf$default2;
                } else {
                    obj5 = objRememberedValue6;
                }
                State state2 = (MutableState) obj5;
                FirebaseService firebaseService2 = firebaseService;
                boolean zChangedInstance = $composer.changedInstance(firebaseService);
                Object objRememberedValue7 = $composer.rememberedValue();
                if (zChangedInstance || objRememberedValue7 == Composer.Companion.getEmpty()) {
                    AppKt$rememberStartupRuntimeState$1$1 appKt$rememberStartupRuntimeState$1$1 = new AppKt$rememberStartupRuntimeState$1$1(firebaseService, null);
                    firebaseService2 = firebaseService2;
                    $composer.updateRememberedValue(appKt$rememberStartupRuntimeState$1$1);
                    obj6 = appKt$rememberStartupRuntimeState$1$1;
                } else {
                    obj6 = objRememberedValue7;
                }
                EffectsKt.LaunchedEffect(firebaseService2, (Function2) obj6, $composer, 0);
                Unit unit = Unit.INSTANCE;
                boolean zChangedInstance2 = $composer.changedInstance(updateChecker);
                Object objRememberedValue8 = $composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue8 == Composer.Companion.getEmpty()) {
                    AppKt$rememberStartupRuntimeState$2$1 appKt$rememberStartupRuntimeState$2$1 = new AppKt$rememberStartupRuntimeState$2$1(updateChecker, state, state2, null);
                    unit = unit;
                    $composer.updateRememberedValue(appKt$rememberStartupRuntimeState$2$1);
                    obj7 = appKt$rememberStartupRuntimeState$2$1;
                } else {
                    obj7 = objRememberedValue8;
                }
                EffectsKt.LaunchedEffect(unit, (Function2) obj7, $composer, 6);
                StartupRuntimeState startupRuntimeState2 = new StartupRuntimeState((UpdateInfo) state.getValue(), ((Boolean) state2.getValue()).booleanValue(), !(((SessionState) stateCollectAsState.getValue()) instanceof SessionState.Loading));
                $composer.endReplaceGroup();
                startupRuntimeState = startupRuntimeState2;
            } else {
                $composer.startReplaceGroup(777738727);
                $composer.endReplaceGroup();
                startupRuntimeState = new StartupRuntimeState(null, false, false, 7);
            }
            StartupRuntimeState startupState = startupRuntimeState;
            if (startupRuntimeState.getUpdateInfo() != null) {
                $composer.startReplaceGroup(-1659681804);
                UpdateScreenKt.UpdateScreen(startupState.getUpdateInfo(), null, $composer, UpdateInfo.$stable, 2);
                $composer.endReplaceGroup();
                return Unit.INSTANCE;
            }
            $composer.startReplaceGroup(-1659562640);
            $composer.endReplaceGroup();
            AppNavigationKt.AppNavigation($navigateTo, $onNavigationConsumed, $onSplashAnimationFinished, startupState.getUpdateChecked() && startupState.getSessionReady(), $isChristmasSeason, $startSplashAnimation, $startupRuntimeEnabled, $composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
