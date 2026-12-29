/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  kotlinx.coroutines.CoroutineScope
 *  org.koin.compose.KoinApplicationKt
 *  org.koin.core.scope.Scope
 */
package com.darkdeveloper.kawaiianimes;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import com.darkdeveloper.kawaiianimes.StartupRuntimeState;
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
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.coroutines.CoroutineScope;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001ai\u0010\u0000\u001a\u00020\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bH\u0007b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u00a2\u0006\u0002\u0010\u000b\u001a\u0011\u0010\u0010\u001a\u00020\u0011H\u0003b\u0002\b\f\u00a2\u0006\u0002\u0010\u0012\u00a8\u0006\u0013\u00b2\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u0084\u0002\u00b2\u0006\f\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u008a\u008e\u0002\u00b2\u0006\n\u0010\u0018\u001a\u00020\bX\u008a\u008e\u0002"}, d2={"App", "", "navigateTo", "", "onNavigationConsumed", "Lkotlin/Function0;", "onSplashAnimationFinished", "isChristmasSeason", "", "startSplashAnimation", "startupRuntimeEnabled", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZZZLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "rememberStartupRuntimeState", "Lcom/darkdeveloper/kawaiianimes/StartupRuntimeState;", "(Landroidx/compose/runtime/Composer;I)Lcom/darkdeveloper/kawaiianimes/StartupRuntimeState;", "KawaiiAnimesKMP:composeApp", "sessionState", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionState;", "updateInfo", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInfo;", "updateChecked"})
@SourceDebugExtension(value={"SMAP\nApp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 App.kt\ncom/darkdeveloper/kawaiianimes/AppKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Inject.kt\norg/koin/compose/InjectKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,121:1\n1047#2,6:122\n1047#2,6:128\n1128#2,3:139\n1131#2,3:143\n1128#2,3:151\n1131#2,3:155\n1128#2,3:163\n1131#2,3:167\n1128#2,3:175\n1131#2,3:179\n1047#2,6:182\n1047#2,6:188\n1047#2,6:194\n1047#2,6:200\n90#3:134\n88#3,4:135\n92#3:142\n90#3:146\n88#3,4:147\n92#3:154\n90#3:158\n88#3,4:159\n92#3:166\n90#3:170\n88#3,4:171\n92#3:178\n85#4:206\n85#4:207\n117#4,2:208\n85#4:210\n117#4,2:211\n*S KotlinDebug\n*F\n+ 1 App.kt\ncom/darkdeveloper/kawaiianimes/AppKt\n*L\n50#1:122,6\n51#1:128,6\n94#1:139,3\n94#1:143,3\n95#1:151,3\n95#1:155,3\n96#1:163,3\n96#1:167,3\n97#1:175,3\n97#1:179,3\n99#1:182,6\n100#1:188,6\n102#1:194,6\n106#1:200,6\n94#1:134\n94#1:135,4\n94#1:142\n95#1:146\n95#1:147,4\n95#1:154\n96#1:158\n96#1:159,4\n96#1:166\n97#1:170\n97#1:171,4\n97#1:178\n98#1:206\n99#1:207\n99#1:208,2\n100#1:210\n100#1:211,2\n*E\n"})
public final class AppKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=724205523, startOffset=1972, endOffset=3265)
    public static final void App(String navigateTo, Function0<Unit> onNavigationConsumed, Function0<Unit> onSplashAnimationFinished, boolean isChristmasSeason, boolean startSplashAnimation, boolean startupRuntimeEnabled, Composer $composer, int $changed, int n) {
        int $dirty;
        block53: {
            int n2;
            int n3;
            block52: {
                block51: {
                    block50: {
                        int n4;
                        int n5;
                        block49: {
                            block48: {
                                block47: {
                                    int n6;
                                    int n7;
                                    block46: {
                                        block45: {
                                            block44: {
                                                int n8;
                                                int n9;
                                                block43: {
                                                    block42: {
                                                        block41: {
                                                            int n10;
                                                            int n11;
                                                            block40: {
                                                                block39: {
                                                                    $composer = $composer.startRestartGroup(724205523);
                                                                    $dirty = $changed;
                                                                    if ((n & 1) == 0) break block39;
                                                                    n11 = $dirty;
                                                                    n10 = 6;
                                                                    break block40;
                                                                }
                                                                if (($changed & 6) != 0) break block41;
                                                                n11 = $dirty;
                                                                n10 = $composer.changed((Object)navigateTo) ? 4 : 2;
                                                            }
                                                            $dirty = n11 | n10;
                                                        }
                                                        if ((n & 2) == 0) break block42;
                                                        n9 = $dirty;
                                                        n8 = 48;
                                                        break block43;
                                                    }
                                                    if (($changed & 0x30) != 0) break block44;
                                                    n9 = $dirty;
                                                    n8 = $composer.changedInstance(onNavigationConsumed) ? 32 : 16;
                                                }
                                                $dirty = n9 | n8;
                                            }
                                            if ((n & 4) == 0) break block45;
                                            n7 = $dirty;
                                            n6 = 384;
                                            break block46;
                                        }
                                        if (($changed & 0x180) != 0) break block47;
                                        n7 = $dirty;
                                        n6 = $composer.changedInstance(onSplashAnimationFinished) ? 256 : 128;
                                    }
                                    $dirty = n7 | n6;
                                }
                                if (($changed & 0xC00) == 0) {
                                    $dirty |= (n & 8) == 0 && $composer.changed(isChristmasSeason) ? 2048 : 1024;
                                }
                                if ((n & 0x10) == 0) break block48;
                                n5 = $dirty;
                                n4 = 24576;
                                break block49;
                            }
                            if (($changed & 0x6000) != 0) break block50;
                            n5 = $dirty;
                            n4 = $composer.changed(startSplashAnimation) ? 16384 : 8192;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 0x20) == 0) break block51;
                    n3 = $dirty;
                    n2 = 196608;
                    break block52;
                }
                if (($changed & 0x30000) != 0) break block53;
                n3 = $dirty;
                n2 = $composer.changed(startupRuntimeEnabled) ? 131072 : 65536;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x12493) != 74898, $dirty & 1)) {
            $composer.startDefaults();
            if (($changed & 1) == 0 || $composer.getDefaultsInvalid()) {
                Function0 value$iv;
                Object it$iv;
                Composer $this$cache$iv;
                if ((n & 1) != 0) {
                    navigateTo = null;
                }
                if ((n & 2) != 0) {
                    Function0 function0;
                    $this$cache$iv = $composer;
                    it$iv = $this$cache$iv.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        value$iv = AppKt::App$lambda$0$0;
                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                        function0 = value$iv;
                    } else {
                        function0 = value$iv;
                    }
                    $this$cache$iv = function0;
                    onNavigationConsumed = $this$cache$iv;
                }
                if ((n & 4) != 0) {
                    Function0 function0;
                    Function0 function02;
                    $this$cache$iv = $composer;
                    it$iv = $this$cache$iv.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        value$iv = AppKt::App$lambda$1$0;
                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                        function02 = value$iv;
                    } else {
                        void var11_11;
                        function02 = var11_11;
                    }
                    onSplashAnimationFinished = function0 = (Function0)function02;
                }
                if ((n & 8) != 0) {
                    isChristmasSeason = SeasonalBranding_desktopKt.isChristmasSeasonNow();
                    $dirty &= 0xFFFFE3FF;
                }
                if ((n & 0x10) != 0) {
                    startSplashAnimation = true;
                }
                if ((n & 0x20) != 0) {
                    startupRuntimeEnabled = true;
                }
            } else {
                $composer.skipToGroupEnd();
                if ((n & 8) != 0) {
                    $dirty &= 0xFFFFE3FF;
                }
            }
            $composer.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)724205523, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.App (App.kt:54)");
            }
            KawaiiThemeKt.KawaiiTheme((Function2<? super Composer, ? super Integer, Unit>)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-909250731, (boolean)true, (arg_0, arg_1) -> AppKt.App$lambda$2(startupRuntimeEnabled, navigateTo, onNavigationConsumed, onSplashAnimationFinished, isChristmasSeason, startSplashAnimation, arg_0, arg_1), (Composer)$composer, (int)54)), $composer, 6);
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
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AppKt.App$lambda$3(string2, (Function0)var1_1, (Function0)var2_2, (boolean)var3_3, startSplashAnimation, startupRuntimeEnabled, $changed, n, arg_0, arg_1));
            return;
        }
    }

    private static final Unit App$lambda$0$0() {
        return Unit.INSTANCE;
    }

    private static final Unit App$lambda$1$0() {
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-598072718, startOffset=2328, endOffset=3257)
    private static final Unit App$lambda$2$0(boolean $startupRuntimeEnabled, String $navigateTo, Function0 $onNavigationConsumed, Function0 $onSplashAnimationFinished, boolean $isChristmasSeason, boolean $startSplashAnimation, Composer $composer, int $changed2) {
        if ($composer.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
            boolean bl;
            void var3_3;
            void var2_2;
            void var1_1;
            StartupRuntimeState startupState;
            StartupRuntimeState startupRuntimeState;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-598072718, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.App.<anonymous>.<anonymous> (App.kt:57)");
            }
            if ($startupRuntimeEnabled) {
                Object object;
                Object object2;
                Object object3;
                Object object4;
                Object object5;
                Object object6;
                Object object7;
                $composer.startReplaceGroup(777737615);
                $changed2 = 0;
                Object $changed2 = $composer;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)44653780, (int)0, (int)-1, (String)"com.darkdeveloper.kawaiianimes.rememberStartupRuntimeState (App.kt:90)");
                }
                Object object8 = $changed2;
                Object object9 = KoinApplicationKt.currentKoinScope((Composer)object8, (int)0);
                Object object10 = object8;
                boolean bl2 = object8.changed(null) | object8.changed(object9);
                Object object11 = object10.rememberedValue();
                if (bl2 || object11 == Composer.Companion.getEmpty()) {
                    Object object12 = Scope.get$default((Scope)object9, (KClass)Reflection.getOrCreateKotlinClass(DohRuntimeConfig.class), null, null, (int)4, null);
                    object10.updateRememberedValue(object12);
                }
                Composer composer = $changed2;
                object8 = KoinApplicationKt.currentKoinScope((Composer)composer, (int)0);
                Object object13 = composer;
                boolean bl3 = composer.changed(null) | composer.changed(object8);
                object10 = object13.rememberedValue();
                if (bl3 || object10 == Composer.Companion.getEmpty()) {
                    object10 = Scope.get$default((Scope)object8, (KClass)Reflection.getOrCreateKotlinClass(FirebaseService.class), null, null, (int)4, null);
                    object13.updateRememberedValue(object10);
                    object7 = object10;
                } else {
                    object7 = object10;
                }
                object13 = object7;
                object8 = object7;
                FirebaseService firebaseService = (FirebaseService)object7;
                object8 = $changed2;
                composer = KoinApplicationKt.currentKoinScope((Composer)object8, (int)0);
                Object object14 = object8;
                boolean bl4 = object8.changed(null) | object8.changed((Object)composer);
                object13 = object14.rememberedValue();
                if (bl4 || object13 == Composer.Companion.getEmpty()) {
                    object13 = Scope.get$default((Scope)composer, (KClass)Reflection.getOrCreateKotlinClass(UpdateChecker.class), null, null, (int)4, null);
                    object14.updateRememberedValue(object13);
                    object6 = object13;
                } else {
                    object6 = object13;
                }
                object8 = object6;
                object8 = object6;
                object9 = (UpdateChecker)object6;
                object10 = $changed2;
                object8 = KoinApplicationKt.currentKoinScope((Composer)object10, (int)0);
                Object object15 = object10;
                boolean bl5 = object10.changed(null) | object10.changed(object8);
                object14 = object15.rememberedValue();
                if (bl5 || object14 == Composer.Companion.getEmpty()) {
                    object8 = Scope.get$default((Scope)object8, (KClass)Reflection.getOrCreateKotlinClass(SessionManager.class), null, null, (int)4, null);
                    object15.updateRememberedValue(object8);
                    object5 = object8;
                } else {
                    object5 = object14;
                }
                object8 = object5;
                object8 = object5;
                object8 = (SessionManager)object5;
                composer = SnapshotStateKt.collectAsState(object8.getSessionState(), null, null, (Composer)$changed2, (int)0, (int)3);
                object13 = $changed2;
                Object object16 = object13.rememberedValue();
                if (object16 == Composer.Companion.getEmpty()) {
                    object14 = SnapshotStateKt.mutableStateOf$default(null, null, (int)2, null);
                    object13.updateRememberedValue(object14);
                    object4 = object14;
                } else {
                    object4 = object16;
                }
                object16 = (MutableState)object4;
                object8 = object16;
                object14 = $changed2;
                object13 = object14.rememberedValue();
                if (object13 == Composer.Companion.getEmpty()) {
                    object16 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                    object14.updateRememberedValue(object16);
                    object3 = object16;
                } else {
                    object3 = object13;
                }
                object13 = (MutableState)object3;
                object16 = object13;
                FirebaseService firebaseService2 = firebaseService;
                object14 = $changed2;
                boolean bl6 = $changed2.changedInstance((Object)firebaseService);
                object13 = object14.rememberedValue();
                if (bl6 || object13 == Composer.Companion.getEmpty()) {
                    object13 = firebaseService2;
                    firebaseService2 = object13;
                    object13 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(firebaseService, null){
                        private int label;
                        private /* synthetic */ FirebaseService $firebaseService;
                        {
                            void var2_2;
                            void var1_1;
                            this.$firebaseService = var1_1;
                            super(2, (Continuation)var2_2);
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Object invokeSuspend(Object $result) {
                            void var1_1;
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            ResultKt.throwOnFailure((Object)var1_1);
                            return Unit.INSTANCE;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                            void var2_2;
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }
                    };
                    object14.updateRememberedValue(object13);
                    object2 = object13;
                } else {
                    object2 = object13;
                }
                object13 = (Function2)object2;
                EffectsKt.LaunchedEffect((Object)firebaseService2, (Function2)object13, (Composer)$changed2, (int)0);
                Unit unit = Unit.INSTANCE;
                object14 = $changed2;
                bl6 = $changed2.changedInstance(object9);
                object13 = object14.rememberedValue();
                if (bl6 || object13 == Composer.Companion.getEmpty()) {
                    object13 = unit;
                    unit = object13;
                    object13 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((UpdateChecker)object9, (MutableState<UpdateInfo>)object8, (MutableState<Boolean>)object16, null){
                        private MutableState L$0$5f790d9c;
                        private int label;
                        private /* synthetic */ UpdateChecker $updateChecker;
                        private /* synthetic */ MutableState<UpdateInfo> $updateInfo$delegate;
                        private /* synthetic */ MutableState<Boolean> $updateChecked$delegate;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$updateChecker = var1_1;
                            this.$updateInfo$delegate = var2_2;
                            this.$updateChecked$delegate = var3_3;
                            super(2, $completion);
                        }

                        /*
                         * Unable to fully structure code
                         */
                        public final Object invokeSuspend(Object $result) {
                            var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    this.L$0$5f790d9c = var3_4 = this.$updateInfo$delegate;
                                    this.label = 1;
                                    v0 = this.$updateChecker.checkForUpdate((Continuation<? super UpdateInfo>)((Continuation)this));
                                    ** if (v0 != var2_2) goto lbl11
lbl10:
                                    // 1 sources

                                    return var2_2;
lbl11:
                                    // 1 sources

                                    ** GOTO lbl17
                                }
                                case 1: {
                                    var3_4 = this.L$0$5f790d9c;
                                    try {
                                        ResultKt.throwOnFailure((Object)$result);
                                        v0 = var1_1;
lbl17:
                                        // 2 sources

                                        v1 = var3_4;
                                        v2 = (UpdateInfo)v0;
                                        if (v2 != null) {
                                            var1_1 = v2;
                                            it = v2;
                                            var3_4 = v1;
                                            var2_3 = var2_2.isRequired();
                                            v1 = var3_4;
                                            v3 = var2_3 ? var1_1 : null;
                                        } else {
                                            v3 = null;
                                        }
                                        AppKt.access$rememberStartupRuntimeState$lambda$3(v1, v3);
                                    }
                                    catch (Exception v4) {}
                                    AppKt.access$rememberStartupRuntimeState$lambda$6(this.$updateChecked$delegate, true);
                                    return Unit.INSTANCE;
                                }
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                            void var2_2;
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }
                    };
                    object14.updateRememberedValue(object13);
                    object = object13;
                } else {
                    object = object13;
                }
                object13 = (Function2)object;
                EffectsKt.LaunchedEffect((Object)unit, (Function2)object13, (Composer)$changed2, (int)6);
                $changed2 = object8;
                $changed2 = (State)$changed2;
                UpdateInfo updateInfo = (UpdateInfo)$changed2.getValue();
                $changed2 = object16;
                $changed2 = (State)$changed2;
                boolean bl7 = (Boolean)$changed2.getValue();
                Composer composer2 = composer;
                $changed2 = composer2;
                $changed2 = composer2;
                $changed2 = object13 = new StartupRuntimeState(updateInfo, bl7, !((SessionState)composer2.getValue() instanceof SessionState.Loading));
                $composer.endReplaceGroup();
                startupRuntimeState = $changed2;
            } else {
                $composer.startReplaceGroup(777738727);
                $composer.endReplaceGroup();
                startupRuntimeState = startupState = new StartupRuntimeState(null, false, false, 7);
            }
            if (startupRuntimeState.getUpdateInfo() != null) {
                $composer.startReplaceGroup(-1659681804);
                UpdateScreenKt.UpdateScreen(startupState.getUpdateInfo(), null, $composer, UpdateInfo.$stable, 2);
                $composer.endReplaceGroup();
                return Unit.INSTANCE;
            }
            $composer.startReplaceGroup(-1659562640);
            $composer.endReplaceGroup();
            AppNavigationKt.AppNavigation((String)var1_1, (Function0<Unit>)var2_2, (Function0<Unit>)var3_3, startupState.getUpdateChecked() && startupState.getSessionReady(), $isChristmasSeason, $startSplashAnimation, bl, $composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-909250731, startOffset=2266, endOffset=3263)
    private static final Unit App$lambda$2(boolean $startupRuntimeEnabled, String $navigateTo, Function0 $onNavigationConsumed, Function0 $onSplashAnimationFinished, boolean $isChristmasSeason, boolean $startSplashAnimation, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void var3_3;
            void var2_2;
            void var1_1;
            boolean bl;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-909250731, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.App.<anonymous> (App.kt:56)");
            }
            CatalogStartupGateKt.CatalogStartupGate($startupRuntimeEnabled, (Function2<? super Composer, ? super Integer, Unit>)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-598072718, (boolean)true, (arg_0, arg_1) -> AppKt.App$lambda$2$0(bl, (String)var1_1, (Function0)var2_2, (Function0)var3_3, $isChristmasSeason, $startSplashAnimation, arg_0, arg_1), (Composer)$composer, (int)54)), $composer, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit App$lambda$3(String $navigateTo, Function0 $onNavigationConsumed, Function0 $onSplashAnimationFinished, boolean $isChristmasSeason, boolean $startSplashAnimation, boolean $startupRuntimeEnabled, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        AppKt.App($navigateTo, (Function0<Unit>)var1_1, (Function0<Unit>)var2_2, (boolean)var3_3, $startSplashAnimation, $startupRuntimeEnabled, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$rememberStartupRuntimeState$lambda$3(MutableState $updateInfo$delegate, UpdateInfo updateInfo) {
        void var1_1;
        MutableState mutableState = $updateInfo$delegate;
        mutableState.setValue((Object)var1_1);
    }

    public static final /* synthetic */ void access$rememberStartupRuntimeState$lambda$6(MutableState $updateChecked$delegate, boolean bl) {
        boolean bl2 = true;
        MutableState mutableState = $updateChecked$delegate;
        Boolean bl3 = bl2;
        mutableState.setValue((Object)bl3);
    }
}

