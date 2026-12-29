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
 *  androidx.compose.ui.Modifier
 *  androidx.lifecycle.ViewModel
 *  androidx.lifecycle.ViewModelStore
 *  androidx.lifecycle.ViewModelStoreOwner
 *  androidx.lifecycle.viewmodel.CreationExtras
 *  androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  org.koin.compose.KoinApplicationKt
 *  org.koin.core.parameter.ParametersHolder
 *  org.koin.core.parameter.ParametersHolderKt
 *  org.koin.core.scope.Scope
 *  org.koin.viewmodel.CreationExtrasExtKt
 *  org.koin.viewmodel.GetViewModelKt
 */
package com.darkdeveloper.kawaiianimes.ui.explore;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.ui.explore.DesktopExploreScreenKt;
import com.darkdeveloper.kawaiianimes.ui.explore.ExploreViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aw\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007b\u0002\b\u0011b\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u00a2\u0006\u0002\u0010\u0010\u00a8\u0006\u0015"}, d2={"ExploreScreen", "", "initialCategory", "", "showChips", "", "showCalendarChip", "onAnimeClick", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "onBack", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreViewModel;", "(Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreViewModel;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nPlatformExploreScreen.desktop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformExploreScreen.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/explore/PlatformExploreScreen_desktopKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 ViewModel.kt\norg/koin/compose/viewmodel/ViewModelKt\n*L\n1#1,17:1\n1047#2,6:18\n54#3:24\n48#3,9:25\n*S KotlinDebug\n*F\n+ 1 PlatformExploreScreen.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/explore/PlatformExploreScreen_desktopKt\n*L\n17#1:18,6\n17#1:24\n17#1:25,9\n*E\n"})
public final class PlatformExploreScreen_desktopKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=876202314, startOffset=207, endOffset=507)
    public static final void ExploreScreen(String initialCategory, boolean showChips, boolean showCalendarChip, Function1<? super Anime, Unit> onAnimeClick, Function0<Unit> onBack, Modifier modifier, ExploreViewModel viewModel, Composer $composer, int $changed, int n) {
        ExploreViewModel exploreViewModel;
        int $dirty;
        block46: {
            int n2;
            int n3;
            block45: {
                block44: {
                    block43: {
                        int n4;
                        int n5;
                        block42: {
                            block41: {
                                block40: {
                                    int n6;
                                    int n7;
                                    block39: {
                                        block38: {
                                            block37: {
                                                int n8;
                                                int n9;
                                                block36: {
                                                    block35: {
                                                        Intrinsics.checkNotNullParameter(onAnimeClick, (String)"onAnimeClick");
                                                        $composer = $composer.startRestartGroup(876202314);
                                                        $dirty = $changed;
                                                        if ((n & 1) == 0) break block35;
                                                        n9 = $dirty;
                                                        n8 = 6;
                                                        break block36;
                                                    }
                                                    if (($changed & 6) != 0) break block37;
                                                    n9 = $dirty;
                                                    n8 = $composer.changed((Object)initialCategory) ? 4 : 2;
                                                }
                                                $dirty = n9 | n8;
                                            }
                                            if ((n & 2) == 0) break block38;
                                            n7 = $dirty;
                                            n6 = 48;
                                            break block39;
                                        }
                                        if (($changed & 0x30) != 0) break block40;
                                        n7 = $dirty;
                                        n6 = $composer.changed(showChips) ? 32 : 16;
                                    }
                                    $dirty = n7 | n6;
                                }
                                if (($changed & 0xC00) == 0) {
                                    $dirty |= $composer.changedInstance(onAnimeClick) ? 2048 : 1024;
                                }
                                if ((n & 0x10) == 0) break block41;
                                n5 = $dirty;
                                n4 = 24576;
                                break block42;
                            }
                            if (($changed & 0x6000) != 0) break block43;
                            n5 = $dirty;
                            n4 = $composer.changedInstance(onBack) ? 16384 : 8192;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 0x20) == 0) break block44;
                    n3 = $dirty;
                    n2 = 196608;
                    break block45;
                }
                if (($changed & 0x30000) != 0) break block46;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 131072 : 65536;
            }
            $dirty = n3 | n2;
        }
        if (($changed & 0x180000) == 0) {
            $dirty |= (n & 0x40) == 0 && (($changed & 0x200000) == 0 ? $composer.changed((Object)viewModel) : $composer.changedInstance((Object)viewModel)) ? 0x100000 : 524288;
        }
        if ($composer.shouldExecute(($dirty & 0x92413) != 599058, $dirty & 1)) {
            $composer.startDefaults();
            if (($changed & 1) == 0 || $composer.getDefaultsInvalid()) {
                if ((n & 1) != 0) {
                    initialCategory = "en_emision";
                }
                if ((n & 2) != 0) {
                    showChips = true;
                }
                if ((n & 4) != 0) {
                    showCalendarChip = false;
                }
                if ((n & 0x10) != 0) {
                    onBack = null;
                }
                if ((n & 0x20) != 0) {
                    modifier = (Modifier)Modifier.Companion;
                }
                if ((n & 0x40) != 0) {
                    void parameters$iv;
                    void key$iv;
                    Object object;
                    void $this$cache$iv;
                    String string2 = "explore_" + initialCategory;
                    Composer composer = $composer;
                    boolean invalid$iv = ($dirty & 0xE) == 4;
                    Object it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Function0 value$iv = () -> PlatformExploreScreen_desktopKt.ExploreScreen$lambda$0$0(initialCategory);
                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                        object = value$iv;
                    } else {
                        object = it$iv;
                    }
                    Function0 function0 = (Function0)object;
                    Composer $composer$iv = $composer;
                    ViewModelStoreOwner viewModelStoreOwner = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer$iv, LocalViewModelStoreOwner.$stable);
                    if (viewModelStoreOwner == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    ViewModelStoreOwner viewModelStoreOwner$iv = viewModelStoreOwner;
                    CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras((ViewModelStoreOwner)viewModelStoreOwner);
                    Scope scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
                    ViewModel viewModel2 = GetViewModelKt.resolveViewModel((KClass)Reflection.getOrCreateKotlinClass(ExploreViewModel.class), (ViewModelStore)viewModelStoreOwner$iv.getViewModelStore(), (String)key$iv, (CreationExtras)extras$iv, null, (Scope)scope$iv, (Function0)parameters$iv);
                    exploreViewModel = (ExploreViewModel)viewModel2;
                    $dirty &= 0xFFC7FFFF;
                }
            } else {
                $composer.skipToGroupEnd();
                if ((n & 0x40) != 0) {
                    $dirty &= 0xFFC7FFFF;
                }
            }
            $composer.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)876202314, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.explore.ExploreScreen (PlatformExploreScreen.desktop.kt:15)");
            }
            DesktopExploreScreenKt.DesktopExploreScreen(showChips, onAnimeClick, onBack, modifier, exploreViewModel, $composer, 0xE & $dirty >> 3 | 0x70 & $dirty >> 6 | 0x380 & $dirty >> 6 | 0x1C00 & $dirty >> 6 | ExploreViewModel.$stable << 12 | 0xE000 & $dirty >> 6);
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
            String string3;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PlatformExploreScreen_desktopKt.ExploreScreen$lambda$1(string3, (boolean)var1_1, (boolean)var2_2, (Function1)var3_3, onBack, modifier, exploreViewModel, $changed, n, arg_0, arg_1));
            return;
        }
    }

    private static final ParametersHolder ExploreScreen$lambda$0$0(String $initialCategory) {
        String string2;
        Object[] objectArray = new Object[1];
        Object[] objectArray2 = objectArray;
        objectArray[0] = string2;
        return ParametersHolderKt.parametersOf((Object[])objectArray2);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ExploreScreen$lambda$1(String $initialCategory, boolean $showChips, boolean $showCalendarChip, Function1 $onAnimeClick, Function0 $onBack, Modifier $modifier, ExploreViewModel $viewModel, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        PlatformExploreScreen_desktopKt.ExploreScreen($initialCategory, (boolean)var1_1, (boolean)var2_2, (Function1<? super Anime, Unit>)var3_3, (Function0<Unit>)$onBack, $modifier, $viewModel, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }
}

