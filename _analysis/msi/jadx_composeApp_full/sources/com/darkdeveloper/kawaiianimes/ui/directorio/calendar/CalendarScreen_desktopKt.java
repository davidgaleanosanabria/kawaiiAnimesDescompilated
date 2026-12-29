package com.darkdeveloper.kawaiianimes.ui.directorio.calendar;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* JADX INFO: compiled from: CalendarScreen.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarScreen_desktopKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aU\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0007b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0002\u0010\u000b¨\u0006\u0010"}, d2 = {"CalendarScreen", "", "onAnimeClick", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "onBack", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarViewModel;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarViewModel;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nCalendarScreen.desktop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarScreen.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarScreen_desktopKt\n+ 2 ViewModel.kt\norg/koin/compose/viewmodel/ViewModelKt\n*L\n1#1,14:1\n54#2:15\n48#2,9:16\n*S KotlinDebug\n*F\n+ 1 CalendarScreen.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarScreen_desktopKt\n*L\n14#1:15\n14#1:16,9\n*E\n"})
public final class CalendarScreen_desktopKt {
    private static final Unit CalendarScreen$lambda$0(Function1 $onAnimeClick, Function0 $onBack, Modifier $modifier, CalendarViewModel $viewModel, int $$changed, int $$default, Composer $composer, int $force) {
        CalendarScreen($onAnimeClick, $onBack, $modifier, $viewModel, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0091  */
    /* JADX WARN: Code duplicated, block: B:30:0x009b  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00af  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:50:0x0104  */
    /* JADX WARN: Code duplicated, block: B:53:0x0113  */
    /* JADX WARN: Code duplicated, block: B:55:0x0127  */
    /* JADX WARN: Code duplicated, block: B:57:0x0134  */
    /* JADX WARN: Code duplicated, block: B:63:0x018d  */
    /* JADX WARN: Code duplicated, block: B:67:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:70:0x01db  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ef A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -120937568, startOffset = 219, endOffset = 424)
    @Composable
    public static final void CalendarScreen(Function1<? super Anime, Unit> function1, Function0<Unit> function0, Modifier modifier, CalendarViewModel viewModel, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        ViewModelStoreOwner viewModelStoreOwner$iv;
        int i4;
        boolean zChangedInstance;
        Intrinsics.checkNotNullParameter(function1, "onAnimeClick");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer2 = $composer.startRestartGroup(-120937568);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 4) == 0) {
            if (($changed & 384) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 256 : 128;
            }
            if (($changed & 3072) == 0) {
                int i5 = $dirty;
                if ((i & 8) != 0) {
                    i4 = 1024;
                } else {
                    if (($changed & 4096) == 0) {
                        zChangedInstance = $composer2.changed(viewModel);
                    } else {
                        zChangedInstance = $composer2.changedInstance(viewModel);
                    }
                    if (zChangedInstance) {
                        i4 = 2048;
                    } else {
                        i4 = 1024;
                    }
                }
                $dirty = i5 | i4;
            }
            if (($dirty & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                $composer2.startDefaults();
                if (($changed & 1) != 0 || $composer2.getDefaultsInvalid()) {
                    if ((i & 4) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 8) != 0) {
                        viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                        if (viewModelStoreOwner$iv == null) {
                            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                        }
                        CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                        Scope scope$iv = KoinApplicationKt.currentKoinScope($composer2, 0);
                        viewModel = (CalendarViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(CalendarViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), (String) null, extras$iv, (Qualifier) null, scope$iv, (Function0) null);
                        $dirty &= -7169;
                    }
                } else {
                    $composer2.skipToGroupEnd();
                    if ((i & 8) != 0) {
                        $dirty &= -7169;
                    }
                }
                $composer2.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-120937568, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarScreen (CalendarScreen.desktop.kt:12)");
                }
                DesktopCalendarScreenKt.DesktopCalendarScreen(function1, function0, modifier, viewModel, $composer2, (14 & $dirty) | (112 & $dirty) | (896 & $dirty) | (CalendarViewModel.$stable << 9) | (7168 & $dirty));
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                CalendarViewModel calendarViewModel = viewModel;
                scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                    return CalendarScreen$lambda$0(r1, r2, r3, r4, r5, r6, v6, v7);
                });
            }
        }
        i2 = $dirty;
        i3 = 384;
        $dirty = i2 | i3;
        if (($changed & 3072) == 0) {
            int i6 = $dirty;
            if ((i & 8) != 0) {
                i4 = 1024;
            } else {
                if (($changed & 4096) == 0) {
                    zChangedInstance = $composer2.changed(viewModel);
                } else {
                    zChangedInstance = $composer2.changedInstance(viewModel);
                }
                if (zChangedInstance) {
                    i4 = 2048;
                } else {
                    i4 = 1024;
                }
            }
            $dirty = i6 | i4;
        }
        if (($dirty & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            $composer2.startDefaults();
            if (($changed & 1) != 0) {
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 8) != 0) {
                    viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                    if (viewModelStoreOwner$iv == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    CreationExtras extras$iv2 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                    Scope scope$iv2 = KoinApplicationKt.currentKoinScope($composer2, 0);
                    viewModel = (CalendarViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(CalendarViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), (String) null, extras$iv2, (Qualifier) null, scope$iv2, (Function0) null);
                    $dirty &= -7169;
                }
            } else {
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 8) != 0) {
                    viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                    if (viewModelStoreOwner$iv == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    CreationExtras extras$iv3 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                    Scope scope$iv3 = KoinApplicationKt.currentKoinScope($composer2, 0);
                    viewModel = (CalendarViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(CalendarViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), (String) null, extras$iv3, (Qualifier) null, scope$iv3, (Function0) null);
                    $dirty &= -7169;
                }
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-120937568, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarScreen (CalendarScreen.desktop.kt:12)");
            }
            DesktopCalendarScreenKt.DesktopCalendarScreen(function1, function0, modifier, viewModel, $composer2, (14 & $dirty) | (112 & $dirty) | (896 & $dirty) | (CalendarViewModel.$stable << 9) | (7168 & $dirty));
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            CalendarViewModel calendarViewModel2 = viewModel;
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return CalendarScreen$lambda$0(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }
}
