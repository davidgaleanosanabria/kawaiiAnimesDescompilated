package com.darkdeveloper.kawaiianimes.ui.explore;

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
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* JADX INFO: compiled from: PlatformExploreScreen.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/explore/PlatformExploreScreen_desktopKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aw\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007b\u0002\b\u0011b\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014¢\u0006\u0002\u0010\u0010¨\u0006\u0015"}, d2 = {"ExploreScreen", "", "initialCategory", "", "showChips", "", "showCalendarChip", "onAnimeClick", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "onBack", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreViewModel;", "(Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreViewModel;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nPlatformExploreScreen.desktop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformExploreScreen.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/explore/PlatformExploreScreen_desktopKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 ViewModel.kt\norg/koin/compose/viewmodel/ViewModelKt\n*L\n1#1,17:1\n1047#2,6:18\n54#3:24\n48#3,9:25\n*S KotlinDebug\n*F\n+ 1 PlatformExploreScreen.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/explore/PlatformExploreScreen_desktopKt\n*L\n17#1:18,6\n17#1:24\n17#1:25,9\n*E\n"})
public final class PlatformExploreScreen_desktopKt {
    private static final Unit ExploreScreen$lambda$1(String $initialCategory, boolean $showChips, boolean $showCalendarChip, Function1 $onAnimeClick, Function0 $onBack, Modifier $modifier, ExploreViewModel $viewModel, int $$changed, int $$default, Composer $composer, int $force) {
        ExploreScreen($initialCategory, $showChips, $showCalendarChip, $onAnimeClick, $onBack, $modifier, $viewModel, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x020a  */
    /* JADX WARN: Code duplicated, block: B:102:0x0217  */
    /* JADX WARN: Code duplicated, block: B:108:0x0274  */
    /* JADX WARN: Code duplicated, block: B:112:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:115:0x02da  */
    /* JADX WARN: Code duplicated, block: B:118:0x02f4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0047  */
    /* JADX WARN: Code duplicated, block: B:15:0x004e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0056  */
    /* JADX WARN: Code duplicated, block: B:19:0x0063  */
    /* JADX WARN: Code duplicated, block: B:20:0x0068  */
    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
    /* JADX WARN: Code duplicated, block: B:26:0x0083  */
    /* JADX WARN: Code duplicated, block: B:27:0x0089  */
    /* JADX WARN: Code duplicated, block: B:31:0x0097  */
    /* JADX WARN: Code duplicated, block: B:32:0x009f  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:53:0x0103  */
    /* JADX WARN: Code duplicated, block: B:55:0x010b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0117  */
    /* JADX WARN: Code duplicated, block: B:58:0x0123  */
    /* JADX WARN: Code duplicated, block: B:59:0x0128  */
    /* JADX WARN: Code duplicated, block: B:63:0x0139  */
    /* JADX WARN: Code duplicated, block: B:64:0x013d  */
    /* JADX WARN: Code duplicated, block: B:67:0x014a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0158  */
    /* JADX WARN: Code duplicated, block: B:71:0x0162  */
    /* JADX WARN: Code duplicated, block: B:73:0x0169  */
    /* JADX WARN: Code duplicated, block: B:76:0x0173  */
    /* JADX WARN: Code duplicated, block: B:79:0x017c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0186  */
    /* JADX WARN: Code duplicated, block: B:85:0x0191  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:90:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:94:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:96:0x01d6  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 876202314, startOffset = 207, endOffset = 507)
    @Composable
    public static final void ExploreScreen(String initialCategory, boolean showChips, boolean showCalendarChip, Function1<? super Anime, Unit> function1, Function0<Unit> function0, Modifier modifier, ExploreViewModel viewModel, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        String key$iv;
        boolean z2;
        boolean invalid$iv;
        Object obj;
        Function0 parameters$iv;
        ViewModelStoreOwner viewModelStoreOwner$iv;
        int i10;
        boolean zChangedInstance;
        int i11;
        Intrinsics.checkNotNullParameter(function1, "onAnimeClick");
        Composer $composer2 = $composer.startRestartGroup(876202314);
        int $dirty = $changed;
        if ((i & 1) == 0) {
            if (($changed & 6) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(initialCategory) ? 4 : 2;
            }
            if ((i & 2) != 0) {
                if (($changed & 48) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(showChips)) {
                        i5 = 32;
                    } else {
                        i5 = 16;
                    }
                }
                if (($changed & 3072) == 0) {
                    int i12 = $dirty;
                    if ($composer2.changedInstance(function1)) {
                        i11 = 2048;
                    } else {
                        i11 = 1024;
                    }
                    $dirty = i12 | i11;
                }
                if ((i & 16) != 0) {
                    if (($changed & 24576) == 0) {
                        i6 = $dirty;
                        if ($composer2.changedInstance(function0)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                    }
                    if ((i & 32) != 0) {
                        if (($changed & 196608) == 0) {
                            i8 = $dirty;
                            if ($composer2.changed(modifier)) {
                                i9 = 131072;
                            } else {
                                i9 = 65536;
                            }
                        }
                        if (($changed & 1572864) == 0) {
                            int i13 = $dirty;
                            if ((i & 64) != 0) {
                                i10 = 524288;
                            } else {
                                if (($changed & 2097152) == 0) {
                                    zChangedInstance = $composer2.changed(viewModel);
                                } else {
                                    zChangedInstance = $composer2.changedInstance(viewModel);
                                }
                                if (zChangedInstance) {
                                    i10 = 1048576;
                                } else {
                                    i10 = 524288;
                                }
                            }
                            $dirty = i13 | i10;
                        }
                        if (($dirty & 599059) != 599058) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            $composer2.startDefaults();
                            if (($changed & 1) != 0 || $composer2.getDefaultsInvalid()) {
                                if ((i & 1) != 0) {
                                    initialCategory = "en_emision";
                                }
                                if ((i & 2) != 0) {
                                    showChips = true;
                                }
                                if ((i & 4) != 0) {
                                    showCalendarChip = false;
                                }
                                if ((i & 16) != 0) {
                                    function0 = null;
                                }
                                if ((i & 32) != 0) {
                                    modifier = (Modifier) Modifier.Companion;
                                }
                                if ((i & 64) != 0) {
                                    key$iv = "explore_" + initialCategory;
                                    if (($dirty & 14) == 4) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    invalid$iv = z2;
                                    Object it$iv = $composer2.rememberedValue();
                                    if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                        String str = initialCategory;
                                        Object value$iv = () -> {
                                            return ExploreScreen$lambda$0$0(r0);
                                        };
                                        $composer2.updateRememberedValue(value$iv);
                                        obj = value$iv;
                                    } else {
                                        obj = it$iv;
                                    }
                                    parameters$iv = (Function0) obj;
                                    viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                                    if (viewModelStoreOwner$iv == null) {
                                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                                    }
                                    CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                                    Scope scope$iv = KoinApplicationKt.currentKoinScope($composer2, 0);
                                    viewModel = (ExploreViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ExploreViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), key$iv, extras$iv, (Qualifier) null, scope$iv, parameters$iv);
                                    $dirty &= -3670017;
                                }
                            } else {
                                $composer2.skipToGroupEnd();
                                if ((i & 64) != 0) {
                                    $dirty &= -3670017;
                                }
                            }
                            $composer2.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(876202314, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.explore.ExploreScreen (PlatformExploreScreen.desktop.kt:15)");
                            }
                            DesktopExploreScreenKt.DesktopExploreScreen(showChips, function1, function0, modifier, viewModel, $composer2, (14 & ($dirty >> 3)) | (112 & ($dirty >> 6)) | (896 & ($dirty >> 6)) | (7168 & ($dirty >> 6)) | (ExploreViewModel.$stable << 12) | (57344 & ($dirty >> 6)));
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            String str2 = initialCategory;
                            boolean z3 = showChips;
                            boolean z4 = showCalendarChip;
                            Function0<Unit> function2 = function0;
                            Modifier modifier2 = modifier;
                            ExploreViewModel exploreViewModel = viewModel;
                            scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                                return ExploreScreen$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                            });
                        }
                    }
                    i8 = $dirty;
                    i9 = 196608;
                    $dirty = i8 | i9;
                    if (($changed & 1572864) == 0) {
                        int i14 = $dirty;
                        if ((i & 64) != 0) {
                            i10 = 524288;
                        } else {
                            if (($changed & 2097152) == 0) {
                                zChangedInstance = $composer2.changed(viewModel);
                            } else {
                                zChangedInstance = $composer2.changedInstance(viewModel);
                            }
                            if (zChangedInstance) {
                                i10 = 1048576;
                            } else {
                                i10 = 524288;
                            }
                        }
                        $dirty = i14 | i10;
                    }
                    if (($dirty & 599059) != 599058) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        $composer2.startDefaults();
                        if (($changed & 1) != 0) {
                            if ((i & 1) != 0) {
                                initialCategory = "en_emision";
                            }
                            if ((i & 2) != 0) {
                                showChips = true;
                            }
                            if ((i & 4) != 0) {
                                showCalendarChip = false;
                            }
                            if ((i & 16) != 0) {
                                function0 = null;
                            }
                            if ((i & 32) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 64) != 0) {
                                key$iv = "explore_" + initialCategory;
                                if (($dirty & 14) == 4) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                invalid$iv = z2;
                                Object it$iv2 = $composer2.rememberedValue();
                                if (invalid$iv) {
                                    String str3 = initialCategory;
                                    Object value$iv2 = () -> {
                                        return ExploreScreen$lambda$0$0(r0);
                                    };
                                    $composer2.updateRememberedValue(value$iv2);
                                    obj = value$iv2;
                                } else {
                                    String str4 = initialCategory;
                                    Object value$iv3 = () -> {
                                        return ExploreScreen$lambda$0$0(r0);
                                    };
                                    $composer2.updateRememberedValue(value$iv3);
                                    obj = value$iv3;
                                }
                                parameters$iv = (Function0) obj;
                                viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                                if (viewModelStoreOwner$iv == null) {
                                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                                }
                                CreationExtras extras$iv2 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                                Scope scope$iv2 = KoinApplicationKt.currentKoinScope($composer2, 0);
                                viewModel = (ExploreViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ExploreViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), key$iv, extras$iv2, (Qualifier) null, scope$iv2, parameters$iv);
                                $dirty &= -3670017;
                            }
                        } else {
                            if ((i & 1) != 0) {
                                initialCategory = "en_emision";
                            }
                            if ((i & 2) != 0) {
                                showChips = true;
                            }
                            if ((i & 4) != 0) {
                                showCalendarChip = false;
                            }
                            if ((i & 16) != 0) {
                                function0 = null;
                            }
                            if ((i & 32) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 64) != 0) {
                                key$iv = "explore_" + initialCategory;
                                if (($dirty & 14) == 4) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                invalid$iv = z2;
                                Object it$iv3 = $composer2.rememberedValue();
                                if (invalid$iv) {
                                    String str5 = initialCategory;
                                    Object value$iv4 = () -> {
                                        return ExploreScreen$lambda$0$0(r0);
                                    };
                                    $composer2.updateRememberedValue(value$iv4);
                                    obj = value$iv4;
                                } else {
                                    String str6 = initialCategory;
                                    Object value$iv5 = () -> {
                                        return ExploreScreen$lambda$0$0(r0);
                                    };
                                    $composer2.updateRememberedValue(value$iv5);
                                    obj = value$iv5;
                                }
                                parameters$iv = (Function0) obj;
                                viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                                if (viewModelStoreOwner$iv == null) {
                                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                                }
                                CreationExtras extras$iv3 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                                Scope scope$iv3 = KoinApplicationKt.currentKoinScope($composer2, 0);
                                viewModel = (ExploreViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ExploreViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), key$iv, extras$iv3, (Qualifier) null, scope$iv3, parameters$iv);
                                $dirty &= -3670017;
                            }
                        }
                        $composer2.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(876202314, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.explore.ExploreScreen (PlatformExploreScreen.desktop.kt:15)");
                        }
                        DesktopExploreScreenKt.DesktopExploreScreen(showChips, function1, function0, modifier, viewModel, $composer2, (14 & ($dirty >> 3)) | (112 & ($dirty >> 6)) | (896 & ($dirty >> 6)) | (7168 & ($dirty >> 6)) | (ExploreViewModel.$stable << 12) | (57344 & ($dirty >> 6)));
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        String str7 = initialCategory;
                        boolean z5 = showChips;
                        boolean z6 = showCalendarChip;
                        Function0<Unit> function3 = function0;
                        Modifier modifier3 = modifier;
                        ExploreViewModel exploreViewModel2 = viewModel;
                        scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                            return ExploreScreen$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                        });
                    }
                }
                i6 = $dirty;
                i7 = 24576;
                $dirty = i6 | i7;
                if ((i & 32) != 0) {
                    if (($changed & 196608) == 0) {
                        i8 = $dirty;
                        if ($composer2.changed(modifier)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                    }
                    if (($changed & 1572864) == 0) {
                        int i15 = $dirty;
                        if ((i & 64) != 0) {
                            i10 = 524288;
                        } else {
                            if (($changed & 2097152) == 0) {
                                zChangedInstance = $composer2.changed(viewModel);
                            } else {
                                zChangedInstance = $composer2.changedInstance(viewModel);
                            }
                            if (zChangedInstance) {
                                i10 = 1048576;
                            } else {
                                i10 = 524288;
                            }
                        }
                        $dirty = i15 | i10;
                    }
                    if (($dirty & 599059) != 599058) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        $composer2.startDefaults();
                        if (($changed & 1) != 0) {
                            if ((i & 1) != 0) {
                                initialCategory = "en_emision";
                            }
                            if ((i & 2) != 0) {
                                showChips = true;
                            }
                            if ((i & 4) != 0) {
                                showCalendarChip = false;
                            }
                            if ((i & 16) != 0) {
                                function0 = null;
                            }
                            if ((i & 32) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 64) != 0) {
                                key$iv = "explore_" + initialCategory;
                                if (($dirty & 14) == 4) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                invalid$iv = z2;
                                Object it$iv4 = $composer2.rememberedValue();
                                if (invalid$iv) {
                                    String str8 = initialCategory;
                                    Object value$iv6 = () -> {
                                        return ExploreScreen$lambda$0$0(r0);
                                    };
                                    $composer2.updateRememberedValue(value$iv6);
                                    obj = value$iv6;
                                } else {
                                    String str9 = initialCategory;
                                    Object value$iv7 = () -> {
                                        return ExploreScreen$lambda$0$0(r0);
                                    };
                                    $composer2.updateRememberedValue(value$iv7);
                                    obj = value$iv7;
                                }
                                parameters$iv = (Function0) obj;
                                viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                                if (viewModelStoreOwner$iv == null) {
                                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                                }
                                CreationExtras extras$iv4 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                                Scope scope$iv4 = KoinApplicationKt.currentKoinScope($composer2, 0);
                                viewModel = (ExploreViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ExploreViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), key$iv, extras$iv4, (Qualifier) null, scope$iv4, parameters$iv);
                                $dirty &= -3670017;
                            }
                        } else {
                            if ((i & 1) != 0) {
                                initialCategory = "en_emision";
                            }
                            if ((i & 2) != 0) {
                                showChips = true;
                            }
                            if ((i & 4) != 0) {
                                showCalendarChip = false;
                            }
                            if ((i & 16) != 0) {
                                function0 = null;
                            }
                            if ((i & 32) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 64) != 0) {
                                key$iv = "explore_" + initialCategory;
                                if (($dirty & 14) == 4) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                invalid$iv = z2;
                                Object it$iv5 = $composer2.rememberedValue();
                                if (invalid$iv) {
                                    String str10 = initialCategory;
                                    Object value$iv8 = () -> {
                                        return ExploreScreen$lambda$0$0(r0);
                                    };
                                    $composer2.updateRememberedValue(value$iv8);
                                    obj = value$iv8;
                                } else {
                                    String str11 = initialCategory;
                                    Object value$iv9 = () -> {
                                        return ExploreScreen$lambda$0$0(r0);
                                    };
                                    $composer2.updateRememberedValue(value$iv9);
                                    obj = value$iv9;
                                }
                                parameters$iv = (Function0) obj;
                                viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                                if (viewModelStoreOwner$iv == null) {
                                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                                }
                                CreationExtras extras$iv5 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                                Scope scope$iv5 = KoinApplicationKt.currentKoinScope($composer2, 0);
                                viewModel = (ExploreViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ExploreViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), key$iv, extras$iv5, (Qualifier) null, scope$iv5, parameters$iv);
                                $dirty &= -3670017;
                            }
                        }
                        $composer2.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(876202314, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.explore.ExploreScreen (PlatformExploreScreen.desktop.kt:15)");
                        }
                        DesktopExploreScreenKt.DesktopExploreScreen(showChips, function1, function0, modifier, viewModel, $composer2, (14 & ($dirty >> 3)) | (112 & ($dirty >> 6)) | (896 & ($dirty >> 6)) | (7168 & ($dirty >> 6)) | (ExploreViewModel.$stable << 12) | (57344 & ($dirty >> 6)));
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        String str12 = initialCategory;
                        boolean z7 = showChips;
                        boolean z8 = showCalendarChip;
                        Function0<Unit> function4 = function0;
                        Modifier modifier4 = modifier;
                        ExploreViewModel exploreViewModel3 = viewModel;
                        scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                            return ExploreScreen$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                        });
                    }
                }
                i8 = $dirty;
                i9 = 196608;
                $dirty = i8 | i9;
                if (($changed & 1572864) == 0) {
                    int i16 = $dirty;
                    if ((i & 64) != 0) {
                        i10 = 524288;
                    } else {
                        if (($changed & 2097152) == 0) {
                            zChangedInstance = $composer2.changed(viewModel);
                        } else {
                            zChangedInstance = $composer2.changedInstance(viewModel);
                        }
                        if (zChangedInstance) {
                            i10 = 1048576;
                        } else {
                            i10 = 524288;
                        }
                    }
                    $dirty = i16 | i10;
                }
                if (($dirty & 599059) != 599058) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.startDefaults();
                    if (($changed & 1) != 0) {
                        if ((i & 1) != 0) {
                            initialCategory = "en_emision";
                        }
                        if ((i & 2) != 0) {
                            showChips = true;
                        }
                        if ((i & 4) != 0) {
                            showCalendarChip = false;
                        }
                        if ((i & 16) != 0) {
                            function0 = null;
                        }
                        if ((i & 32) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 64) != 0) {
                            key$iv = "explore_" + initialCategory;
                            if (($dirty & 14) == 4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            invalid$iv = z2;
                            Object it$iv6 = $composer2.rememberedValue();
                            if (invalid$iv) {
                                String str13 = initialCategory;
                                Object value$iv10 = () -> {
                                    return ExploreScreen$lambda$0$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv10);
                                obj = value$iv10;
                            } else {
                                String str14 = initialCategory;
                                Object value$iv11 = () -> {
                                    return ExploreScreen$lambda$0$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv11);
                                obj = value$iv11;
                            }
                            parameters$iv = (Function0) obj;
                            viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                            if (viewModelStoreOwner$iv == null) {
                                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                            }
                            CreationExtras extras$iv6 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                            Scope scope$iv6 = KoinApplicationKt.currentKoinScope($composer2, 0);
                            viewModel = (ExploreViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ExploreViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), key$iv, extras$iv6, (Qualifier) null, scope$iv6, parameters$iv);
                            $dirty &= -3670017;
                        }
                    } else {
                        if ((i & 1) != 0) {
                            initialCategory = "en_emision";
                        }
                        if ((i & 2) != 0) {
                            showChips = true;
                        }
                        if ((i & 4) != 0) {
                            showCalendarChip = false;
                        }
                        if ((i & 16) != 0) {
                            function0 = null;
                        }
                        if ((i & 32) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 64) != 0) {
                            key$iv = "explore_" + initialCategory;
                            if (($dirty & 14) == 4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            invalid$iv = z2;
                            Object it$iv7 = $composer2.rememberedValue();
                            if (invalid$iv) {
                                String str15 = initialCategory;
                                Object value$iv12 = () -> {
                                    return ExploreScreen$lambda$0$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv12);
                                obj = value$iv12;
                            } else {
                                String str16 = initialCategory;
                                Object value$iv13 = () -> {
                                    return ExploreScreen$lambda$0$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv13);
                                obj = value$iv13;
                            }
                            parameters$iv = (Function0) obj;
                            viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                            if (viewModelStoreOwner$iv == null) {
                                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                            }
                            CreationExtras extras$iv7 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                            Scope scope$iv7 = KoinApplicationKt.currentKoinScope($composer2, 0);
                            viewModel = (ExploreViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ExploreViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), key$iv, extras$iv7, (Qualifier) null, scope$iv7, parameters$iv);
                            $dirty &= -3670017;
                        }
                    }
                    $composer2.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(876202314, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.explore.ExploreScreen (PlatformExploreScreen.desktop.kt:15)");
                    }
                    DesktopExploreScreenKt.DesktopExploreScreen(showChips, function1, function0, modifier, viewModel, $composer2, (14 & ($dirty >> 3)) | (112 & ($dirty >> 6)) | (896 & ($dirty >> 6)) | (7168 & ($dirty >> 6)) | (ExploreViewModel.$stable << 12) | (57344 & ($dirty >> 6)));
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    String str17 = initialCategory;
                    boolean z9 = showChips;
                    boolean z10 = showCalendarChip;
                    Function0<Unit> function5 = function0;
                    Modifier modifier5 = modifier;
                    ExploreViewModel exploreViewModel4 = viewModel;
                    scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                        return ExploreScreen$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                    });
                }
            }
            i4 = $dirty;
            i5 = 48;
            $dirty = i4 | i5;
            if (($changed & 3072) == 0) {
                int i17 = $dirty;
                if ($composer2.changedInstance(function1)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                $dirty = i17 | i11;
            }
            if ((i & 16) != 0) {
                if (($changed & 24576) == 0) {
                    i6 = $dirty;
                    if ($composer2.changedInstance(function0)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                }
                if ((i & 32) != 0) {
                    if (($changed & 196608) == 0) {
                        i8 = $dirty;
                        if ($composer2.changed(modifier)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                    }
                    if (($changed & 1572864) == 0) {
                        int i18 = $dirty;
                        if ((i & 64) != 0) {
                            i10 = 524288;
                        } else {
                            if (($changed & 2097152) == 0) {
                                zChangedInstance = $composer2.changed(viewModel);
                            } else {
                                zChangedInstance = $composer2.changedInstance(viewModel);
                            }
                            if (zChangedInstance) {
                                i10 = 1048576;
                            } else {
                                i10 = 524288;
                            }
                        }
                        $dirty = i18 | i10;
                    }
                    if (($dirty & 599059) != 599058) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        $composer2.startDefaults();
                        if (($changed & 1) != 0) {
                            if ((i & 1) != 0) {
                                initialCategory = "en_emision";
                            }
                            if ((i & 2) != 0) {
                                showChips = true;
                            }
                            if ((i & 4) != 0) {
                                showCalendarChip = false;
                            }
                            if ((i & 16) != 0) {
                                function0 = null;
                            }
                            if ((i & 32) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 64) != 0) {
                                key$iv = "explore_" + initialCategory;
                                if (($dirty & 14) == 4) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                invalid$iv = z2;
                                Object it$iv8 = $composer2.rememberedValue();
                                if (invalid$iv) {
                                    String str18 = initialCategory;
                                    Object value$iv14 = () -> {
                                        return ExploreScreen$lambda$0$0(r0);
                                    };
                                    $composer2.updateRememberedValue(value$iv14);
                                    obj = value$iv14;
                                } else {
                                    String str19 = initialCategory;
                                    Object value$iv15 = () -> {
                                        return ExploreScreen$lambda$0$0(r0);
                                    };
                                    $composer2.updateRememberedValue(value$iv15);
                                    obj = value$iv15;
                                }
                                parameters$iv = (Function0) obj;
                                viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                                if (viewModelStoreOwner$iv == null) {
                                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                                }
                                CreationExtras extras$iv8 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                                Scope scope$iv8 = KoinApplicationKt.currentKoinScope($composer2, 0);
                                viewModel = (ExploreViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ExploreViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), key$iv, extras$iv8, (Qualifier) null, scope$iv8, parameters$iv);
                                $dirty &= -3670017;
                            }
                        } else {
                            if ((i & 1) != 0) {
                                initialCategory = "en_emision";
                            }
                            if ((i & 2) != 0) {
                                showChips = true;
                            }
                            if ((i & 4) != 0) {
                                showCalendarChip = false;
                            }
                            if ((i & 16) != 0) {
                                function0 = null;
                            }
                            if ((i & 32) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 64) != 0) {
                                key$iv = "explore_" + initialCategory;
                                if (($dirty & 14) == 4) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                invalid$iv = z2;
                                Object it$iv9 = $composer2.rememberedValue();
                                if (invalid$iv) {
                                    String str110 = initialCategory;
                                    Object value$iv16 = () -> {
                                        return ExploreScreen$lambda$0$0(r0);
                                    };
                                    $composer2.updateRememberedValue(value$iv16);
                                    obj = value$iv16;
                                } else {
                                    String str111 = initialCategory;
                                    Object value$iv17 = () -> {
                                        return ExploreScreen$lambda$0$0(r0);
                                    };
                                    $composer2.updateRememberedValue(value$iv17);
                                    obj = value$iv17;
                                }
                                parameters$iv = (Function0) obj;
                                viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                                if (viewModelStoreOwner$iv == null) {
                                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                                }
                                CreationExtras extras$iv9 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                                Scope scope$iv9 = KoinApplicationKt.currentKoinScope($composer2, 0);
                                viewModel = (ExploreViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ExploreViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), key$iv, extras$iv9, (Qualifier) null, scope$iv9, parameters$iv);
                                $dirty &= -3670017;
                            }
                        }
                        $composer2.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(876202314, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.explore.ExploreScreen (PlatformExploreScreen.desktop.kt:15)");
                        }
                        DesktopExploreScreenKt.DesktopExploreScreen(showChips, function1, function0, modifier, viewModel, $composer2, (14 & ($dirty >> 3)) | (112 & ($dirty >> 6)) | (896 & ($dirty >> 6)) | (7168 & ($dirty >> 6)) | (ExploreViewModel.$stable << 12) | (57344 & ($dirty >> 6)));
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        String str112 = initialCategory;
                        boolean z11 = showChips;
                        boolean z12 = showCalendarChip;
                        Function0<Unit> function6 = function0;
                        Modifier modifier6 = modifier;
                        ExploreViewModel exploreViewModel5 = viewModel;
                        scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                            return ExploreScreen$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                        });
                    }
                }
                i8 = $dirty;
                i9 = 196608;
                $dirty = i8 | i9;
                if (($changed & 1572864) == 0) {
                    int i19 = $dirty;
                    if ((i & 64) != 0) {
                        i10 = 524288;
                    } else {
                        if (($changed & 2097152) == 0) {
                            zChangedInstance = $composer2.changed(viewModel);
                        } else {
                            zChangedInstance = $composer2.changedInstance(viewModel);
                        }
                        if (zChangedInstance) {
                            i10 = 1048576;
                        } else {
                            i10 = 524288;
                        }
                    }
                    $dirty = i19 | i10;
                }
                if (($dirty & 599059) != 599058) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.startDefaults();
                    if (($changed & 1) != 0) {
                        if ((i & 1) != 0) {
                            initialCategory = "en_emision";
                        }
                        if ((i & 2) != 0) {
                            showChips = true;
                        }
                        if ((i & 4) != 0) {
                            showCalendarChip = false;
                        }
                        if ((i & 16) != 0) {
                            function0 = null;
                        }
                        if ((i & 32) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 64) != 0) {
                            key$iv = "explore_" + initialCategory;
                            if (($dirty & 14) == 4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            invalid$iv = z2;
                            Object it$iv10 = $composer2.rememberedValue();
                            if (invalid$iv) {
                                String str113 = initialCategory;
                                Object value$iv18 = () -> {
                                    return ExploreScreen$lambda$0$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv18);
                                obj = value$iv18;
                            } else {
                                String str114 = initialCategory;
                                Object value$iv19 = () -> {
                                    return ExploreScreen$lambda$0$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv19);
                                obj = value$iv19;
                            }
                            parameters$iv = (Function0) obj;
                            viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                            if (viewModelStoreOwner$iv == null) {
                                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                            }
                            CreationExtras extras$iv10 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                            Scope scope$iv10 = KoinApplicationKt.currentKoinScope($composer2, 0);
                            viewModel = (ExploreViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ExploreViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), key$iv, extras$iv10, (Qualifier) null, scope$iv10, parameters$iv);
                            $dirty &= -3670017;
                        }
                    } else {
                        if ((i & 1) != 0) {
                            initialCategory = "en_emision";
                        }
                        if ((i & 2) != 0) {
                            showChips = true;
                        }
                        if ((i & 4) != 0) {
                            showCalendarChip = false;
                        }
                        if ((i & 16) != 0) {
                            function0 = null;
                        }
                        if ((i & 32) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 64) != 0) {
                            key$iv = "explore_" + initialCategory;
                            if (($dirty & 14) == 4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            invalid$iv = z2;
                            Object it$iv11 = $composer2.rememberedValue();
                            if (invalid$iv) {
                                String str115 = initialCategory;
                                Object value$iv110 = () -> {
                                    return ExploreScreen$lambda$0$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv110);
                                obj = value$iv110;
                            } else {
                                String str116 = initialCategory;
                                Object value$iv111 = () -> {
                                    return ExploreScreen$lambda$0$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv111);
                                obj = value$iv111;
                            }
                            parameters$iv = (Function0) obj;
                            viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                            if (viewModelStoreOwner$iv == null) {
                                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                            }
                            CreationExtras extras$iv11 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                            Scope scope$iv11 = KoinApplicationKt.currentKoinScope($composer2, 0);
                            viewModel = (ExploreViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ExploreViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), key$iv, extras$iv11, (Qualifier) null, scope$iv11, parameters$iv);
                            $dirty &= -3670017;
                        }
                    }
                    $composer2.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(876202314, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.explore.ExploreScreen (PlatformExploreScreen.desktop.kt:15)");
                    }
                    DesktopExploreScreenKt.DesktopExploreScreen(showChips, function1, function0, modifier, viewModel, $composer2, (14 & ($dirty >> 3)) | (112 & ($dirty >> 6)) | (896 & ($dirty >> 6)) | (7168 & ($dirty >> 6)) | (ExploreViewModel.$stable << 12) | (57344 & ($dirty >> 6)));
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    String str117 = initialCategory;
                    boolean z13 = showChips;
                    boolean z14 = showCalendarChip;
                    Function0<Unit> function7 = function0;
                    Modifier modifier7 = modifier;
                    ExploreViewModel exploreViewModel6 = viewModel;
                    scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                        return ExploreScreen$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                    });
                }
            }
            i6 = $dirty;
            i7 = 24576;
            $dirty = i6 | i7;
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i8 = $dirty;
                    if ($composer2.changed(modifier)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                }
                if (($changed & 1572864) == 0) {
                    int i110 = $dirty;
                    if ((i & 64) != 0) {
                        i10 = 524288;
                    } else {
                        if (($changed & 2097152) == 0) {
                            zChangedInstance = $composer2.changed(viewModel);
                        } else {
                            zChangedInstance = $composer2.changedInstance(viewModel);
                        }
                        if (zChangedInstance) {
                            i10 = 1048576;
                        } else {
                            i10 = 524288;
                        }
                    }
                    $dirty = i110 | i10;
                }
                if (($dirty & 599059) != 599058) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.startDefaults();
                    if (($changed & 1) != 0) {
                        if ((i & 1) != 0) {
                            initialCategory = "en_emision";
                        }
                        if ((i & 2) != 0) {
                            showChips = true;
                        }
                        if ((i & 4) != 0) {
                            showCalendarChip = false;
                        }
                        if ((i & 16) != 0) {
                            function0 = null;
                        }
                        if ((i & 32) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 64) != 0) {
                            key$iv = "explore_" + initialCategory;
                            if (($dirty & 14) == 4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            invalid$iv = z2;
                            Object it$iv12 = $composer2.rememberedValue();
                            if (invalid$iv) {
                                String str118 = initialCategory;
                                Object value$iv112 = () -> {
                                    return ExploreScreen$lambda$0$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv112);
                                obj = value$iv112;
                            } else {
                                String str119 = initialCategory;
                                Object value$iv113 = () -> {
                                    return ExploreScreen$lambda$0$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv113);
                                obj = value$iv113;
                            }
                            parameters$iv = (Function0) obj;
                            viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                            if (viewModelStoreOwner$iv == null) {
                                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                            }
                            CreationExtras extras$iv12 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                            Scope scope$iv12 = KoinApplicationKt.currentKoinScope($composer2, 0);
                            viewModel = (ExploreViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ExploreViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), key$iv, extras$iv12, (Qualifier) null, scope$iv12, parameters$iv);
                            $dirty &= -3670017;
                        }
                    } else {
                        if ((i & 1) != 0) {
                            initialCategory = "en_emision";
                        }
                        if ((i & 2) != 0) {
                            showChips = true;
                        }
                        if ((i & 4) != 0) {
                            showCalendarChip = false;
                        }
                        if ((i & 16) != 0) {
                            function0 = null;
                        }
                        if ((i & 32) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 64) != 0) {
                            key$iv = "explore_" + initialCategory;
                            if (($dirty & 14) == 4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            invalid$iv = z2;
                            Object it$iv13 = $composer2.rememberedValue();
                            if (invalid$iv) {
                                String str1110 = initialCategory;
                                Object value$iv114 = () -> {
                                    return ExploreScreen$lambda$0$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv114);
                                obj = value$iv114;
                            } else {
                                String str1111 = initialCategory;
                                Object value$iv115 = () -> {
                                    return ExploreScreen$lambda$0$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv115);
                                obj = value$iv115;
                            }
                            parameters$iv = (Function0) obj;
                            viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                            if (viewModelStoreOwner$iv == null) {
                                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                            }
                            CreationExtras extras$iv13 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                            Scope scope$iv13 = KoinApplicationKt.currentKoinScope($composer2, 0);
                            viewModel = (ExploreViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ExploreViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), key$iv, extras$iv13, (Qualifier) null, scope$iv13, parameters$iv);
                            $dirty &= -3670017;
                        }
                    }
                    $composer2.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(876202314, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.explore.ExploreScreen (PlatformExploreScreen.desktop.kt:15)");
                    }
                    DesktopExploreScreenKt.DesktopExploreScreen(showChips, function1, function0, modifier, viewModel, $composer2, (14 & ($dirty >> 3)) | (112 & ($dirty >> 6)) | (896 & ($dirty >> 6)) | (7168 & ($dirty >> 6)) | (ExploreViewModel.$stable << 12) | (57344 & ($dirty >> 6)));
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    String str1112 = initialCategory;
                    boolean z15 = showChips;
                    boolean z16 = showCalendarChip;
                    Function0<Unit> function8 = function0;
                    Modifier modifier8 = modifier;
                    ExploreViewModel exploreViewModel7 = viewModel;
                    scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                        return ExploreScreen$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                    });
                }
            }
            i8 = $dirty;
            i9 = 196608;
            $dirty = i8 | i9;
            if (($changed & 1572864) == 0) {
                int i111 = $dirty;
                if ((i & 64) != 0) {
                    i10 = 524288;
                } else {
                    if (($changed & 2097152) == 0) {
                        zChangedInstance = $composer2.changed(viewModel);
                    } else {
                        zChangedInstance = $composer2.changedInstance(viewModel);
                    }
                    if (zChangedInstance) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                }
                $dirty = i111 | i10;
            }
            if (($dirty & 599059) != 599058) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.startDefaults();
                if (($changed & 1) != 0) {
                    if ((i & 1) != 0) {
                        initialCategory = "en_emision";
                    }
                    if ((i & 2) != 0) {
                        showChips = true;
                    }
                    if ((i & 4) != 0) {
                        showCalendarChip = false;
                    }
                    if ((i & 16) != 0) {
                        function0 = null;
                    }
                    if ((i & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 64) != 0) {
                        key$iv = "explore_" + initialCategory;
                        if (($dirty & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        invalid$iv = z2;
                        Object it$iv14 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            String str1113 = initialCategory;
                            Object value$iv116 = () -> {
                                return ExploreScreen$lambda$0$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv116);
                            obj = value$iv116;
                        } else {
                            String str1114 = initialCategory;
                            Object value$iv117 = () -> {
                                return ExploreScreen$lambda$0$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv117);
                            obj = value$iv117;
                        }
                        parameters$iv = (Function0) obj;
                        viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                        if (viewModelStoreOwner$iv == null) {
                            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                        }
                        CreationExtras extras$iv14 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                        Scope scope$iv14 = KoinApplicationKt.currentKoinScope($composer2, 0);
                        viewModel = (ExploreViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ExploreViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), key$iv, extras$iv14, (Qualifier) null, scope$iv14, parameters$iv);
                        $dirty &= -3670017;
                    }
                } else {
                    if ((i & 1) != 0) {
                        initialCategory = "en_emision";
                    }
                    if ((i & 2) != 0) {
                        showChips = true;
                    }
                    if ((i & 4) != 0) {
                        showCalendarChip = false;
                    }
                    if ((i & 16) != 0) {
                        function0 = null;
                    }
                    if ((i & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 64) != 0) {
                        key$iv = "explore_" + initialCategory;
                        if (($dirty & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        invalid$iv = z2;
                        Object it$iv15 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            String str1115 = initialCategory;
                            Object value$iv118 = () -> {
                                return ExploreScreen$lambda$0$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv118);
                            obj = value$iv118;
                        } else {
                            String str1116 = initialCategory;
                            Object value$iv119 = () -> {
                                return ExploreScreen$lambda$0$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv119);
                            obj = value$iv119;
                        }
                        parameters$iv = (Function0) obj;
                        viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                        if (viewModelStoreOwner$iv == null) {
                            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                        }
                        CreationExtras extras$iv15 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                        Scope scope$iv15 = KoinApplicationKt.currentKoinScope($composer2, 0);
                        viewModel = (ExploreViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ExploreViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), key$iv, extras$iv15, (Qualifier) null, scope$iv15, parameters$iv);
                        $dirty &= -3670017;
                    }
                }
                $composer2.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(876202314, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.explore.ExploreScreen (PlatformExploreScreen.desktop.kt:15)");
                }
                DesktopExploreScreenKt.DesktopExploreScreen(showChips, function1, function0, modifier, viewModel, $composer2, (14 & ($dirty >> 3)) | (112 & ($dirty >> 6)) | (896 & ($dirty >> 6)) | (7168 & ($dirty >> 6)) | (ExploreViewModel.$stable << 12) | (57344 & ($dirty >> 6)));
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                String str1117 = initialCategory;
                boolean z17 = showChips;
                boolean z18 = showCalendarChip;
                Function0<Unit> function9 = function0;
                Modifier modifier9 = modifier;
                ExploreViewModel exploreViewModel8 = viewModel;
                scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                    return ExploreScreen$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                });
            }
        }
        i2 = $dirty;
        i3 = 6;
        $dirty = i2 | i3;
        if ((i & 2) != 0) {
            if (($changed & 48) == 0) {
                i4 = $dirty;
                if ($composer2.changed(showChips)) {
                    i5 = 32;
                } else {
                    i5 = 16;
                }
            }
            if (($changed & 3072) == 0) {
                int i112 = $dirty;
                if ($composer2.changedInstance(function1)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                $dirty = i112 | i11;
            }
            if ((i & 16) != 0) {
                if (($changed & 24576) == 0) {
                    i6 = $dirty;
                    if ($composer2.changedInstance(function0)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                }
                if ((i & 32) != 0) {
                    if (($changed & 196608) == 0) {
                        i8 = $dirty;
                        if ($composer2.changed(modifier)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                    }
                    if (($changed & 1572864) == 0) {
                        int i113 = $dirty;
                        if ((i & 64) != 0) {
                            i10 = 524288;
                        } else {
                            if (($changed & 2097152) == 0) {
                                zChangedInstance = $composer2.changed(viewModel);
                            } else {
                                zChangedInstance = $composer2.changedInstance(viewModel);
                            }
                            if (zChangedInstance) {
                                i10 = 1048576;
                            } else {
                                i10 = 524288;
                            }
                        }
                        $dirty = i113 | i10;
                    }
                    if (($dirty & 599059) != 599058) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        $composer2.startDefaults();
                        if (($changed & 1) != 0) {
                            if ((i & 1) != 0) {
                                initialCategory = "en_emision";
                            }
                            if ((i & 2) != 0) {
                                showChips = true;
                            }
                            if ((i & 4) != 0) {
                                showCalendarChip = false;
                            }
                            if ((i & 16) != 0) {
                                function0 = null;
                            }
                            if ((i & 32) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 64) != 0) {
                                key$iv = "explore_" + initialCategory;
                                if (($dirty & 14) == 4) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                invalid$iv = z2;
                                Object it$iv16 = $composer2.rememberedValue();
                                if (invalid$iv) {
                                    String str1118 = initialCategory;
                                    Object value$iv1110 = () -> {
                                        return ExploreScreen$lambda$0$0(r0);
                                    };
                                    $composer2.updateRememberedValue(value$iv1110);
                                    obj = value$iv1110;
                                } else {
                                    String str1119 = initialCategory;
                                    Object value$iv1111 = () -> {
                                        return ExploreScreen$lambda$0$0(r0);
                                    };
                                    $composer2.updateRememberedValue(value$iv1111);
                                    obj = value$iv1111;
                                }
                                parameters$iv = (Function0) obj;
                                viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                                if (viewModelStoreOwner$iv == null) {
                                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                                }
                                CreationExtras extras$iv16 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                                Scope scope$iv16 = KoinApplicationKt.currentKoinScope($composer2, 0);
                                viewModel = (ExploreViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ExploreViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), key$iv, extras$iv16, (Qualifier) null, scope$iv16, parameters$iv);
                                $dirty &= -3670017;
                            }
                        } else {
                            if ((i & 1) != 0) {
                                initialCategory = "en_emision";
                            }
                            if ((i & 2) != 0) {
                                showChips = true;
                            }
                            if ((i & 4) != 0) {
                                showCalendarChip = false;
                            }
                            if ((i & 16) != 0) {
                                function0 = null;
                            }
                            if ((i & 32) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 64) != 0) {
                                key$iv = "explore_" + initialCategory;
                                if (($dirty & 14) == 4) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                invalid$iv = z2;
                                Object it$iv17 = $composer2.rememberedValue();
                                if (invalid$iv) {
                                    String str11110 = initialCategory;
                                    Object value$iv1112 = () -> {
                                        return ExploreScreen$lambda$0$0(r0);
                                    };
                                    $composer2.updateRememberedValue(value$iv1112);
                                    obj = value$iv1112;
                                } else {
                                    String str11111 = initialCategory;
                                    Object value$iv1113 = () -> {
                                        return ExploreScreen$lambda$0$0(r0);
                                    };
                                    $composer2.updateRememberedValue(value$iv1113);
                                    obj = value$iv1113;
                                }
                                parameters$iv = (Function0) obj;
                                viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                                if (viewModelStoreOwner$iv == null) {
                                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                                }
                                CreationExtras extras$iv17 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                                Scope scope$iv17 = KoinApplicationKt.currentKoinScope($composer2, 0);
                                viewModel = (ExploreViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ExploreViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), key$iv, extras$iv17, (Qualifier) null, scope$iv17, parameters$iv);
                                $dirty &= -3670017;
                            }
                        }
                        $composer2.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(876202314, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.explore.ExploreScreen (PlatformExploreScreen.desktop.kt:15)");
                        }
                        DesktopExploreScreenKt.DesktopExploreScreen(showChips, function1, function0, modifier, viewModel, $composer2, (14 & ($dirty >> 3)) | (112 & ($dirty >> 6)) | (896 & ($dirty >> 6)) | (7168 & ($dirty >> 6)) | (ExploreViewModel.$stable << 12) | (57344 & ($dirty >> 6)));
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        String str11112 = initialCategory;
                        boolean z19 = showChips;
                        boolean z110 = showCalendarChip;
                        Function0<Unit> function10 = function0;
                        Modifier modifier10 = modifier;
                        ExploreViewModel exploreViewModel9 = viewModel;
                        scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                            return ExploreScreen$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                        });
                    }
                }
                i8 = $dirty;
                i9 = 196608;
                $dirty = i8 | i9;
                if (($changed & 1572864) == 0) {
                    int i114 = $dirty;
                    if ((i & 64) != 0) {
                        i10 = 524288;
                    } else {
                        if (($changed & 2097152) == 0) {
                            zChangedInstance = $composer2.changed(viewModel);
                        } else {
                            zChangedInstance = $composer2.changedInstance(viewModel);
                        }
                        if (zChangedInstance) {
                            i10 = 1048576;
                        } else {
                            i10 = 524288;
                        }
                    }
                    $dirty = i114 | i10;
                }
                if (($dirty & 599059) != 599058) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.startDefaults();
                    if (($changed & 1) != 0) {
                        if ((i & 1) != 0) {
                            initialCategory = "en_emision";
                        }
                        if ((i & 2) != 0) {
                            showChips = true;
                        }
                        if ((i & 4) != 0) {
                            showCalendarChip = false;
                        }
                        if ((i & 16) != 0) {
                            function0 = null;
                        }
                        if ((i & 32) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 64) != 0) {
                            key$iv = "explore_" + initialCategory;
                            if (($dirty & 14) == 4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            invalid$iv = z2;
                            Object it$iv18 = $composer2.rememberedValue();
                            if (invalid$iv) {
                                String str11113 = initialCategory;
                                Object value$iv1114 = () -> {
                                    return ExploreScreen$lambda$0$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv1114);
                                obj = value$iv1114;
                            } else {
                                String str11114 = initialCategory;
                                Object value$iv1115 = () -> {
                                    return ExploreScreen$lambda$0$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv1115);
                                obj = value$iv1115;
                            }
                            parameters$iv = (Function0) obj;
                            viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                            if (viewModelStoreOwner$iv == null) {
                                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                            }
                            CreationExtras extras$iv18 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                            Scope scope$iv18 = KoinApplicationKt.currentKoinScope($composer2, 0);
                            viewModel = (ExploreViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ExploreViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), key$iv, extras$iv18, (Qualifier) null, scope$iv18, parameters$iv);
                            $dirty &= -3670017;
                        }
                    } else {
                        if ((i & 1) != 0) {
                            initialCategory = "en_emision";
                        }
                        if ((i & 2) != 0) {
                            showChips = true;
                        }
                        if ((i & 4) != 0) {
                            showCalendarChip = false;
                        }
                        if ((i & 16) != 0) {
                            function0 = null;
                        }
                        if ((i & 32) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 64) != 0) {
                            key$iv = "explore_" + initialCategory;
                            if (($dirty & 14) == 4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            invalid$iv = z2;
                            Object it$iv19 = $composer2.rememberedValue();
                            if (invalid$iv) {
                                String str11115 = initialCategory;
                                Object value$iv1116 = () -> {
                                    return ExploreScreen$lambda$0$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv1116);
                                obj = value$iv1116;
                            } else {
                                String str11116 = initialCategory;
                                Object value$iv1117 = () -> {
                                    return ExploreScreen$lambda$0$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv1117);
                                obj = value$iv1117;
                            }
                            parameters$iv = (Function0) obj;
                            viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                            if (viewModelStoreOwner$iv == null) {
                                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                            }
                            CreationExtras extras$iv19 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                            Scope scope$iv19 = KoinApplicationKt.currentKoinScope($composer2, 0);
                            viewModel = (ExploreViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ExploreViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), key$iv, extras$iv19, (Qualifier) null, scope$iv19, parameters$iv);
                            $dirty &= -3670017;
                        }
                    }
                    $composer2.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(876202314, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.explore.ExploreScreen (PlatformExploreScreen.desktop.kt:15)");
                    }
                    DesktopExploreScreenKt.DesktopExploreScreen(showChips, function1, function0, modifier, viewModel, $composer2, (14 & ($dirty >> 3)) | (112 & ($dirty >> 6)) | (896 & ($dirty >> 6)) | (7168 & ($dirty >> 6)) | (ExploreViewModel.$stable << 12) | (57344 & ($dirty >> 6)));
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    String str11117 = initialCategory;
                    boolean z111 = showChips;
                    boolean z112 = showCalendarChip;
                    Function0<Unit> function11 = function0;
                    Modifier modifier11 = modifier;
                    ExploreViewModel exploreViewModel10 = viewModel;
                    scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                        return ExploreScreen$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                    });
                }
            }
            i6 = $dirty;
            i7 = 24576;
            $dirty = i6 | i7;
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i8 = $dirty;
                    if ($composer2.changed(modifier)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                }
                if (($changed & 1572864) == 0) {
                    int i115 = $dirty;
                    if ((i & 64) != 0) {
                        i10 = 524288;
                    } else {
                        if (($changed & 2097152) == 0) {
                            zChangedInstance = $composer2.changed(viewModel);
                        } else {
                            zChangedInstance = $composer2.changedInstance(viewModel);
                        }
                        if (zChangedInstance) {
                            i10 = 1048576;
                        } else {
                            i10 = 524288;
                        }
                    }
                    $dirty = i115 | i10;
                }
                if (($dirty & 599059) != 599058) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.startDefaults();
                    if (($changed & 1) != 0) {
                        if ((i & 1) != 0) {
                            initialCategory = "en_emision";
                        }
                        if ((i & 2) != 0) {
                            showChips = true;
                        }
                        if ((i & 4) != 0) {
                            showCalendarChip = false;
                        }
                        if ((i & 16) != 0) {
                            function0 = null;
                        }
                        if ((i & 32) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 64) != 0) {
                            key$iv = "explore_" + initialCategory;
                            if (($dirty & 14) == 4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            invalid$iv = z2;
                            Object it$iv110 = $composer2.rememberedValue();
                            if (invalid$iv) {
                                String str11118 = initialCategory;
                                Object value$iv1118 = () -> {
                                    return ExploreScreen$lambda$0$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv1118);
                                obj = value$iv1118;
                            } else {
                                String str11119 = initialCategory;
                                Object value$iv1119 = () -> {
                                    return ExploreScreen$lambda$0$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv1119);
                                obj = value$iv1119;
                            }
                            parameters$iv = (Function0) obj;
                            viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                            if (viewModelStoreOwner$iv == null) {
                                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                            }
                            CreationExtras extras$iv110 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                            Scope scope$iv110 = KoinApplicationKt.currentKoinScope($composer2, 0);
                            viewModel = (ExploreViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ExploreViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), key$iv, extras$iv110, (Qualifier) null, scope$iv110, parameters$iv);
                            $dirty &= -3670017;
                        }
                    } else {
                        if ((i & 1) != 0) {
                            initialCategory = "en_emision";
                        }
                        if ((i & 2) != 0) {
                            showChips = true;
                        }
                        if ((i & 4) != 0) {
                            showCalendarChip = false;
                        }
                        if ((i & 16) != 0) {
                            function0 = null;
                        }
                        if ((i & 32) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 64) != 0) {
                            key$iv = "explore_" + initialCategory;
                            if (($dirty & 14) == 4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            invalid$iv = z2;
                            Object it$iv111 = $composer2.rememberedValue();
                            if (invalid$iv) {
                                String str111110 = initialCategory;
                                Object value$iv11110 = () -> {
                                    return ExploreScreen$lambda$0$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv11110);
                                obj = value$iv11110;
                            } else {
                                String str111111 = initialCategory;
                                Object value$iv11111 = () -> {
                                    return ExploreScreen$lambda$0$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv11111);
                                obj = value$iv11111;
                            }
                            parameters$iv = (Function0) obj;
                            viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                            if (viewModelStoreOwner$iv == null) {
                                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                            }
                            CreationExtras extras$iv111 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                            Scope scope$iv111 = KoinApplicationKt.currentKoinScope($composer2, 0);
                            viewModel = (ExploreViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ExploreViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), key$iv, extras$iv111, (Qualifier) null, scope$iv111, parameters$iv);
                            $dirty &= -3670017;
                        }
                    }
                    $composer2.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(876202314, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.explore.ExploreScreen (PlatformExploreScreen.desktop.kt:15)");
                    }
                    DesktopExploreScreenKt.DesktopExploreScreen(showChips, function1, function0, modifier, viewModel, $composer2, (14 & ($dirty >> 3)) | (112 & ($dirty >> 6)) | (896 & ($dirty >> 6)) | (7168 & ($dirty >> 6)) | (ExploreViewModel.$stable << 12) | (57344 & ($dirty >> 6)));
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    String str111112 = initialCategory;
                    boolean z113 = showChips;
                    boolean z114 = showCalendarChip;
                    Function0<Unit> function12 = function0;
                    Modifier modifier12 = modifier;
                    ExploreViewModel exploreViewModel11 = viewModel;
                    scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                        return ExploreScreen$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                    });
                }
            }
            i8 = $dirty;
            i9 = 196608;
            $dirty = i8 | i9;
            if (($changed & 1572864) == 0) {
                int i116 = $dirty;
                if ((i & 64) != 0) {
                    i10 = 524288;
                } else {
                    if (($changed & 2097152) == 0) {
                        zChangedInstance = $composer2.changed(viewModel);
                    } else {
                        zChangedInstance = $composer2.changedInstance(viewModel);
                    }
                    if (zChangedInstance) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                }
                $dirty = i116 | i10;
            }
            if (($dirty & 599059) != 599058) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.startDefaults();
                if (($changed & 1) != 0) {
                    if ((i & 1) != 0) {
                        initialCategory = "en_emision";
                    }
                    if ((i & 2) != 0) {
                        showChips = true;
                    }
                    if ((i & 4) != 0) {
                        showCalendarChip = false;
                    }
                    if ((i & 16) != 0) {
                        function0 = null;
                    }
                    if ((i & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 64) != 0) {
                        key$iv = "explore_" + initialCategory;
                        if (($dirty & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        invalid$iv = z2;
                        Object it$iv112 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            String str111113 = initialCategory;
                            Object value$iv11112 = () -> {
                                return ExploreScreen$lambda$0$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv11112);
                            obj = value$iv11112;
                        } else {
                            String str111114 = initialCategory;
                            Object value$iv11113 = () -> {
                                return ExploreScreen$lambda$0$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv11113);
                            obj = value$iv11113;
                        }
                        parameters$iv = (Function0) obj;
                        viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                        if (viewModelStoreOwner$iv == null) {
                            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                        }
                        CreationExtras extras$iv112 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                        Scope scope$iv112 = KoinApplicationKt.currentKoinScope($composer2, 0);
                        viewModel = (ExploreViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ExploreViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), key$iv, extras$iv112, (Qualifier) null, scope$iv112, parameters$iv);
                        $dirty &= -3670017;
                    }
                } else {
                    if ((i & 1) != 0) {
                        initialCategory = "en_emision";
                    }
                    if ((i & 2) != 0) {
                        showChips = true;
                    }
                    if ((i & 4) != 0) {
                        showCalendarChip = false;
                    }
                    if ((i & 16) != 0) {
                        function0 = null;
                    }
                    if ((i & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 64) != 0) {
                        key$iv = "explore_" + initialCategory;
                        if (($dirty & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        invalid$iv = z2;
                        Object it$iv113 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            String str111115 = initialCategory;
                            Object value$iv11114 = () -> {
                                return ExploreScreen$lambda$0$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv11114);
                            obj = value$iv11114;
                        } else {
                            String str111116 = initialCategory;
                            Object value$iv11115 = () -> {
                                return ExploreScreen$lambda$0$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv11115);
                            obj = value$iv11115;
                        }
                        parameters$iv = (Function0) obj;
                        viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                        if (viewModelStoreOwner$iv == null) {
                            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                        }
                        CreationExtras extras$iv113 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                        Scope scope$iv113 = KoinApplicationKt.currentKoinScope($composer2, 0);
                        viewModel = (ExploreViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ExploreViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), key$iv, extras$iv113, (Qualifier) null, scope$iv113, parameters$iv);
                        $dirty &= -3670017;
                    }
                }
                $composer2.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(876202314, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.explore.ExploreScreen (PlatformExploreScreen.desktop.kt:15)");
                }
                DesktopExploreScreenKt.DesktopExploreScreen(showChips, function1, function0, modifier, viewModel, $composer2, (14 & ($dirty >> 3)) | (112 & ($dirty >> 6)) | (896 & ($dirty >> 6)) | (7168 & ($dirty >> 6)) | (ExploreViewModel.$stable << 12) | (57344 & ($dirty >> 6)));
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                String str111117 = initialCategory;
                boolean z115 = showChips;
                boolean z116 = showCalendarChip;
                Function0<Unit> function13 = function0;
                Modifier modifier13 = modifier;
                ExploreViewModel exploreViewModel12 = viewModel;
                scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                    return ExploreScreen$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                });
            }
        }
        i4 = $dirty;
        i5 = 48;
        $dirty = i4 | i5;
        if (($changed & 3072) == 0) {
            int i117 = $dirty;
            if ($composer2.changedInstance(function1)) {
                i11 = 2048;
            } else {
                i11 = 1024;
            }
            $dirty = i117 | i11;
        }
        if ((i & 16) != 0) {
            if (($changed & 24576) == 0) {
                i6 = $dirty;
                if ($composer2.changedInstance(function0)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
            }
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i8 = $dirty;
                    if ($composer2.changed(modifier)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                }
                if (($changed & 1572864) == 0) {
                    int i118 = $dirty;
                    if ((i & 64) != 0) {
                        i10 = 524288;
                    } else {
                        if (($changed & 2097152) == 0) {
                            zChangedInstance = $composer2.changed(viewModel);
                        } else {
                            zChangedInstance = $composer2.changedInstance(viewModel);
                        }
                        if (zChangedInstance) {
                            i10 = 1048576;
                        } else {
                            i10 = 524288;
                        }
                    }
                    $dirty = i118 | i10;
                }
                if (($dirty & 599059) != 599058) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.startDefaults();
                    if (($changed & 1) != 0) {
                        if ((i & 1) != 0) {
                            initialCategory = "en_emision";
                        }
                        if ((i & 2) != 0) {
                            showChips = true;
                        }
                        if ((i & 4) != 0) {
                            showCalendarChip = false;
                        }
                        if ((i & 16) != 0) {
                            function0 = null;
                        }
                        if ((i & 32) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 64) != 0) {
                            key$iv = "explore_" + initialCategory;
                            if (($dirty & 14) == 4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            invalid$iv = z2;
                            Object it$iv114 = $composer2.rememberedValue();
                            if (invalid$iv) {
                                String str111118 = initialCategory;
                                Object value$iv11116 = () -> {
                                    return ExploreScreen$lambda$0$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv11116);
                                obj = value$iv11116;
                            } else {
                                String str111119 = initialCategory;
                                Object value$iv11117 = () -> {
                                    return ExploreScreen$lambda$0$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv11117);
                                obj = value$iv11117;
                            }
                            parameters$iv = (Function0) obj;
                            viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                            if (viewModelStoreOwner$iv == null) {
                                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                            }
                            CreationExtras extras$iv114 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                            Scope scope$iv114 = KoinApplicationKt.currentKoinScope($composer2, 0);
                            viewModel = (ExploreViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ExploreViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), key$iv, extras$iv114, (Qualifier) null, scope$iv114, parameters$iv);
                            $dirty &= -3670017;
                        }
                    } else {
                        if ((i & 1) != 0) {
                            initialCategory = "en_emision";
                        }
                        if ((i & 2) != 0) {
                            showChips = true;
                        }
                        if ((i & 4) != 0) {
                            showCalendarChip = false;
                        }
                        if ((i & 16) != 0) {
                            function0 = null;
                        }
                        if ((i & 32) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 64) != 0) {
                            key$iv = "explore_" + initialCategory;
                            if (($dirty & 14) == 4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            invalid$iv = z2;
                            Object it$iv115 = $composer2.rememberedValue();
                            if (invalid$iv) {
                                String str1111110 = initialCategory;
                                Object value$iv11118 = () -> {
                                    return ExploreScreen$lambda$0$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv11118);
                                obj = value$iv11118;
                            } else {
                                String str1111111 = initialCategory;
                                Object value$iv11119 = () -> {
                                    return ExploreScreen$lambda$0$0(r0);
                                };
                                $composer2.updateRememberedValue(value$iv11119);
                                obj = value$iv11119;
                            }
                            parameters$iv = (Function0) obj;
                            viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                            if (viewModelStoreOwner$iv == null) {
                                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                            }
                            CreationExtras extras$iv115 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                            Scope scope$iv115 = KoinApplicationKt.currentKoinScope($composer2, 0);
                            viewModel = (ExploreViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ExploreViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), key$iv, extras$iv115, (Qualifier) null, scope$iv115, parameters$iv);
                            $dirty &= -3670017;
                        }
                    }
                    $composer2.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(876202314, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.explore.ExploreScreen (PlatformExploreScreen.desktop.kt:15)");
                    }
                    DesktopExploreScreenKt.DesktopExploreScreen(showChips, function1, function0, modifier, viewModel, $composer2, (14 & ($dirty >> 3)) | (112 & ($dirty >> 6)) | (896 & ($dirty >> 6)) | (7168 & ($dirty >> 6)) | (ExploreViewModel.$stable << 12) | (57344 & ($dirty >> 6)));
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    String str1111112 = initialCategory;
                    boolean z117 = showChips;
                    boolean z118 = showCalendarChip;
                    Function0<Unit> function14 = function0;
                    Modifier modifier14 = modifier;
                    ExploreViewModel exploreViewModel13 = viewModel;
                    scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                        return ExploreScreen$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                    });
                }
            }
            i8 = $dirty;
            i9 = 196608;
            $dirty = i8 | i9;
            if (($changed & 1572864) == 0) {
                int i119 = $dirty;
                if ((i & 64) != 0) {
                    i10 = 524288;
                } else {
                    if (($changed & 2097152) == 0) {
                        zChangedInstance = $composer2.changed(viewModel);
                    } else {
                        zChangedInstance = $composer2.changedInstance(viewModel);
                    }
                    if (zChangedInstance) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                }
                $dirty = i119 | i10;
            }
            if (($dirty & 599059) != 599058) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.startDefaults();
                if (($changed & 1) != 0) {
                    if ((i & 1) != 0) {
                        initialCategory = "en_emision";
                    }
                    if ((i & 2) != 0) {
                        showChips = true;
                    }
                    if ((i & 4) != 0) {
                        showCalendarChip = false;
                    }
                    if ((i & 16) != 0) {
                        function0 = null;
                    }
                    if ((i & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 64) != 0) {
                        key$iv = "explore_" + initialCategory;
                        if (($dirty & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        invalid$iv = z2;
                        Object it$iv116 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            String str1111113 = initialCategory;
                            Object value$iv111110 = () -> {
                                return ExploreScreen$lambda$0$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv111110);
                            obj = value$iv111110;
                        } else {
                            String str1111114 = initialCategory;
                            Object value$iv111111 = () -> {
                                return ExploreScreen$lambda$0$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv111111);
                            obj = value$iv111111;
                        }
                        parameters$iv = (Function0) obj;
                        viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                        if (viewModelStoreOwner$iv == null) {
                            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                        }
                        CreationExtras extras$iv116 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                        Scope scope$iv116 = KoinApplicationKt.currentKoinScope($composer2, 0);
                        viewModel = (ExploreViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ExploreViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), key$iv, extras$iv116, (Qualifier) null, scope$iv116, parameters$iv);
                        $dirty &= -3670017;
                    }
                } else {
                    if ((i & 1) != 0) {
                        initialCategory = "en_emision";
                    }
                    if ((i & 2) != 0) {
                        showChips = true;
                    }
                    if ((i & 4) != 0) {
                        showCalendarChip = false;
                    }
                    if ((i & 16) != 0) {
                        function0 = null;
                    }
                    if ((i & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 64) != 0) {
                        key$iv = "explore_" + initialCategory;
                        if (($dirty & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        invalid$iv = z2;
                        Object it$iv117 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            String str1111115 = initialCategory;
                            Object value$iv111112 = () -> {
                                return ExploreScreen$lambda$0$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv111112);
                            obj = value$iv111112;
                        } else {
                            String str1111116 = initialCategory;
                            Object value$iv111113 = () -> {
                                return ExploreScreen$lambda$0$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv111113);
                            obj = value$iv111113;
                        }
                        parameters$iv = (Function0) obj;
                        viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                        if (viewModelStoreOwner$iv == null) {
                            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                        }
                        CreationExtras extras$iv117 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                        Scope scope$iv117 = KoinApplicationKt.currentKoinScope($composer2, 0);
                        viewModel = (ExploreViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ExploreViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), key$iv, extras$iv117, (Qualifier) null, scope$iv117, parameters$iv);
                        $dirty &= -3670017;
                    }
                }
                $composer2.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(876202314, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.explore.ExploreScreen (PlatformExploreScreen.desktop.kt:15)");
                }
                DesktopExploreScreenKt.DesktopExploreScreen(showChips, function1, function0, modifier, viewModel, $composer2, (14 & ($dirty >> 3)) | (112 & ($dirty >> 6)) | (896 & ($dirty >> 6)) | (7168 & ($dirty >> 6)) | (ExploreViewModel.$stable << 12) | (57344 & ($dirty >> 6)));
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                String str1111117 = initialCategory;
                boolean z119 = showChips;
                boolean z1110 = showCalendarChip;
                Function0<Unit> function15 = function0;
                Modifier modifier15 = modifier;
                ExploreViewModel exploreViewModel14 = viewModel;
                scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                    return ExploreScreen$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                });
            }
        }
        i6 = $dirty;
        i7 = 24576;
        $dirty = i6 | i7;
        if ((i & 32) != 0) {
            if (($changed & 196608) == 0) {
                i8 = $dirty;
                if ($composer2.changed(modifier)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
            }
            if (($changed & 1572864) == 0) {
                int i1110 = $dirty;
                if ((i & 64) != 0) {
                    i10 = 524288;
                } else {
                    if (($changed & 2097152) == 0) {
                        zChangedInstance = $composer2.changed(viewModel);
                    } else {
                        zChangedInstance = $composer2.changedInstance(viewModel);
                    }
                    if (zChangedInstance) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                }
                $dirty = i1110 | i10;
            }
            if (($dirty & 599059) != 599058) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.startDefaults();
                if (($changed & 1) != 0) {
                    if ((i & 1) != 0) {
                        initialCategory = "en_emision";
                    }
                    if ((i & 2) != 0) {
                        showChips = true;
                    }
                    if ((i & 4) != 0) {
                        showCalendarChip = false;
                    }
                    if ((i & 16) != 0) {
                        function0 = null;
                    }
                    if ((i & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 64) != 0) {
                        key$iv = "explore_" + initialCategory;
                        if (($dirty & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        invalid$iv = z2;
                        Object it$iv118 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            String str1111118 = initialCategory;
                            Object value$iv111114 = () -> {
                                return ExploreScreen$lambda$0$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv111114);
                            obj = value$iv111114;
                        } else {
                            String str1111119 = initialCategory;
                            Object value$iv111115 = () -> {
                                return ExploreScreen$lambda$0$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv111115);
                            obj = value$iv111115;
                        }
                        parameters$iv = (Function0) obj;
                        viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                        if (viewModelStoreOwner$iv == null) {
                            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                        }
                        CreationExtras extras$iv118 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                        Scope scope$iv118 = KoinApplicationKt.currentKoinScope($composer2, 0);
                        viewModel = (ExploreViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ExploreViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), key$iv, extras$iv118, (Qualifier) null, scope$iv118, parameters$iv);
                        $dirty &= -3670017;
                    }
                } else {
                    if ((i & 1) != 0) {
                        initialCategory = "en_emision";
                    }
                    if ((i & 2) != 0) {
                        showChips = true;
                    }
                    if ((i & 4) != 0) {
                        showCalendarChip = false;
                    }
                    if ((i & 16) != 0) {
                        function0 = null;
                    }
                    if ((i & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 64) != 0) {
                        key$iv = "explore_" + initialCategory;
                        if (($dirty & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        invalid$iv = z2;
                        Object it$iv119 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            String str11111110 = initialCategory;
                            Object value$iv111116 = () -> {
                                return ExploreScreen$lambda$0$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv111116);
                            obj = value$iv111116;
                        } else {
                            String str11111111 = initialCategory;
                            Object value$iv111117 = () -> {
                                return ExploreScreen$lambda$0$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv111117);
                            obj = value$iv111117;
                        }
                        parameters$iv = (Function0) obj;
                        viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                        if (viewModelStoreOwner$iv == null) {
                            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                        }
                        CreationExtras extras$iv119 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                        Scope scope$iv119 = KoinApplicationKt.currentKoinScope($composer2, 0);
                        viewModel = (ExploreViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ExploreViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), key$iv, extras$iv119, (Qualifier) null, scope$iv119, parameters$iv);
                        $dirty &= -3670017;
                    }
                }
                $composer2.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(876202314, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.explore.ExploreScreen (PlatformExploreScreen.desktop.kt:15)");
                }
                DesktopExploreScreenKt.DesktopExploreScreen(showChips, function1, function0, modifier, viewModel, $composer2, (14 & ($dirty >> 3)) | (112 & ($dirty >> 6)) | (896 & ($dirty >> 6)) | (7168 & ($dirty >> 6)) | (ExploreViewModel.$stable << 12) | (57344 & ($dirty >> 6)));
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                String str11111112 = initialCategory;
                boolean z1111 = showChips;
                boolean z1112 = showCalendarChip;
                Function0<Unit> function16 = function0;
                Modifier modifier16 = modifier;
                ExploreViewModel exploreViewModel15 = viewModel;
                scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                    return ExploreScreen$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                });
            }
        }
        i8 = $dirty;
        i9 = 196608;
        $dirty = i8 | i9;
        if (($changed & 1572864) == 0) {
            int i1111 = $dirty;
            if ((i & 64) != 0) {
                i10 = 524288;
            } else {
                if (($changed & 2097152) == 0) {
                    zChangedInstance = $composer2.changed(viewModel);
                } else {
                    zChangedInstance = $composer2.changedInstance(viewModel);
                }
                if (zChangedInstance) {
                    i10 = 1048576;
                } else {
                    i10 = 524288;
                }
            }
            $dirty = i1111 | i10;
        }
        if (($dirty & 599059) != 599058) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.startDefaults();
            if (($changed & 1) != 0) {
                if ((i & 1) != 0) {
                    initialCategory = "en_emision";
                }
                if ((i & 2) != 0) {
                    showChips = true;
                }
                if ((i & 4) != 0) {
                    showCalendarChip = false;
                }
                if ((i & 16) != 0) {
                    function0 = null;
                }
                if ((i & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 64) != 0) {
                    key$iv = "explore_" + initialCategory;
                    if (($dirty & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invalid$iv = z2;
                    Object it$iv1110 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        String str11111113 = initialCategory;
                        Object value$iv111118 = () -> {
                            return ExploreScreen$lambda$0$0(r0);
                        };
                        $composer2.updateRememberedValue(value$iv111118);
                        obj = value$iv111118;
                    } else {
                        String str11111114 = initialCategory;
                        Object value$iv111119 = () -> {
                            return ExploreScreen$lambda$0$0(r0);
                        };
                        $composer2.updateRememberedValue(value$iv111119);
                        obj = value$iv111119;
                    }
                    parameters$iv = (Function0) obj;
                    viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                    if (viewModelStoreOwner$iv == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    CreationExtras extras$iv1110 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                    Scope scope$iv1110 = KoinApplicationKt.currentKoinScope($composer2, 0);
                    viewModel = (ExploreViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ExploreViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), key$iv, extras$iv1110, (Qualifier) null, scope$iv1110, parameters$iv);
                    $dirty &= -3670017;
                }
            } else {
                if ((i & 1) != 0) {
                    initialCategory = "en_emision";
                }
                if ((i & 2) != 0) {
                    showChips = true;
                }
                if ((i & 4) != 0) {
                    showCalendarChip = false;
                }
                if ((i & 16) != 0) {
                    function0 = null;
                }
                if ((i & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 64) != 0) {
                    key$iv = "explore_" + initialCategory;
                    if (($dirty & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invalid$iv = z2;
                    Object it$iv1111 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        String str11111115 = initialCategory;
                        Object value$iv1111110 = () -> {
                            return ExploreScreen$lambda$0$0(r0);
                        };
                        $composer2.updateRememberedValue(value$iv1111110);
                        obj = value$iv1111110;
                    } else {
                        String str11111116 = initialCategory;
                        Object value$iv1111111 = () -> {
                            return ExploreScreen$lambda$0$0(r0);
                        };
                        $composer2.updateRememberedValue(value$iv1111111);
                        obj = value$iv1111111;
                    }
                    parameters$iv = (Function0) obj;
                    viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                    if (viewModelStoreOwner$iv == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    CreationExtras extras$iv1111 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                    Scope scope$iv1111 = KoinApplicationKt.currentKoinScope($composer2, 0);
                    viewModel = (ExploreViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ExploreViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), key$iv, extras$iv1111, (Qualifier) null, scope$iv1111, parameters$iv);
                    $dirty &= -3670017;
                }
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(876202314, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.explore.ExploreScreen (PlatformExploreScreen.desktop.kt:15)");
            }
            DesktopExploreScreenKt.DesktopExploreScreen(showChips, function1, function0, modifier, viewModel, $composer2, (14 & ($dirty >> 3)) | (112 & ($dirty >> 6)) | (896 & ($dirty >> 6)) | (7168 & ($dirty >> 6)) | (ExploreViewModel.$stable << 12) | (57344 & ($dirty >> 6)));
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            String str11111117 = initialCategory;
            boolean z1113 = showChips;
            boolean z1114 = showCalendarChip;
            Function0<Unit> function17 = function0;
            Modifier modifier17 = modifier;
            ExploreViewModel exploreViewModel16 = viewModel;
            scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                return ExploreScreen$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
            });
        }
    }

    private static final ParametersHolder ExploreScreen$lambda$0$0(String $initialCategory) {
        return ParametersHolderKt.parametersOf(new Object[]{$initialCategory});
    }
}
