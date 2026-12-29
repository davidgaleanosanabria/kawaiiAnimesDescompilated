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
 *  org.koin.core.scope.Scope
 *  org.koin.viewmodel.CreationExtrasExtKt
 *  org.koin.viewmodel.GetViewModelKt
 */
package com.darkdeveloper.kawaiianimes.ui.directorio.calendar;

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
import com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarViewModel;
import com.darkdeveloper.kawaiianimes.ui.directorio.calendar.DesktopCalendarScreenKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aU\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0007b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u00a2\u0006\u0002\u0010\u000b\u00a8\u0006\u0010"}, d2={"CalendarScreen", "", "onAnimeClick", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "onBack", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarViewModel;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarViewModel;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nCalendarScreen.desktop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarScreen.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarScreen_desktopKt\n+ 2 ViewModel.kt\norg/koin/compose/viewmodel/ViewModelKt\n*L\n1#1,14:1\n54#2:15\n48#2,9:16\n*S KotlinDebug\n*F\n+ 1 CalendarScreen.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarScreen_desktopKt\n*L\n14#1:15\n14#1:16,9\n*E\n"})
public final class CalendarScreen_desktopKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-120937568, startOffset=219, endOffset=424)
    public static final void CalendarScreen(Function1<? super Anime, Unit> onAnimeClick, Function0<Unit> onBack, Modifier modifier, CalendarViewModel viewModel, Composer $composer, int $changed, int n) {
        ViewModel viewModel2;
        int $dirty;
        block20: {
            int n2;
            int n3;
            block19: {
                block18: {
                    Intrinsics.checkNotNullParameter(onAnimeClick, (String)"onAnimeClick");
                    Intrinsics.checkNotNullParameter(onBack, (String)"onBack");
                    $composer = $composer.startRestartGroup(-120937568);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changedInstance(onAnimeClick) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changedInstance(onBack) ? 32 : 16;
                    }
                    if ((n & 4) == 0) break block18;
                    n3 = $dirty;
                    n2 = 384;
                    break block19;
                }
                if (($changed & 0x180) != 0) break block20;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 256 : 128;
            }
            $dirty = n3 | n2;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= (n & 8) == 0 && (($changed & 0x1000) == 0 ? $composer.changed((Object)viewModel) : $composer.changedInstance((Object)viewModel)) ? 2048 : 1024;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            $composer.startDefaults();
            if (($changed & 1) == 0 || $composer.getDefaultsInvalid()) {
                if ((n & 4) != 0) {
                    modifier = (Modifier)Modifier.Companion;
                }
                if ((n & 8) != 0) {
                    Composer $composer$iv = $composer;
                    ViewModelStoreOwner viewModelStoreOwner = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer$iv, LocalViewModelStoreOwner.$stable);
                    if (viewModelStoreOwner == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    ViewModelStoreOwner viewModelStoreOwner$iv = viewModelStoreOwner;
                    CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras((ViewModelStoreOwner)viewModelStoreOwner);
                    Scope scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
                    viewModel2 = GetViewModelKt.resolveViewModel((KClass)Reflection.getOrCreateKotlinClass(CalendarViewModel.class), (ViewModelStore)viewModel2.getViewModelStore(), null, (CreationExtras)extras$iv, null, (Scope)scope$iv, null);
                    viewModel2 = (CalendarViewModel)viewModel2;
                    $dirty &= 0xFFFFE3FF;
                }
            } else {
                $composer.skipToGroupEnd();
                if ((n & 8) != 0) {
                    $dirty &= 0xFFFFE3FF;
                }
            }
            $composer.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-120937568, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarScreen (CalendarScreen.desktop.kt:12)");
            }
            DesktopCalendarScreenKt.DesktopCalendarScreen(onAnimeClick, onBack, modifier, (CalendarViewModel)viewModel2, $composer, 0xE & $dirty | 0x70 & $dirty | 0x380 & $dirty | CalendarViewModel.$stable << 9 | 0x1C00 & $dirty);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            void var1_1;
            Function1<? super Anime, Unit> function1;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> CalendarScreen_desktopKt.CalendarScreen$lambda$0(function1, (Function0)var1_1, (Modifier)var2_2, (CalendarViewModel)viewModel2, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CalendarScreen$lambda$0(Function1 $onAnimeClick, Function0 $onBack, Modifier $modifier, CalendarViewModel $viewModel, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        CalendarScreen_desktopKt.CalendarScreen((Function1<? super Anime, Unit>)$onAnimeClick, (Function0<Unit>)var1_1, (Modifier)var2_2, (CalendarViewModel)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }
}

