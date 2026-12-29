package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.BoltKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIconKt;
import com.darkdeveloper.kawaiianimes.utils.LanguageMapper;
import com.darkdeveloper.kawaiianimes.utils.User32;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: LanguageSelectionDialog.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/LanguageSelectionDialogKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000H\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0089\u0001\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0007b\u0002\b\u0015b\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018¢\u0006\u0002\u0010\u0014\u001aq\u0010\u0019\u001a\u00020\u00042\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\fH\u0001b\u0002\b\u0015b\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018¢\u0006\u0002\u0010\u001c\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002¨\u0006\u001d"}, d2 = {"DownloadedLanguageGreen", "Landroidx/compose/ui/graphics/Color;", "J", "LanguageSelectionDialog", "", "currentLanguage", "", "availableLanguages", "", "cachedLanguages", "", "onLanguageSelected", "Lkotlin/Function1;", "onDismiss", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "focusSelected", "", "downloadedLanguages", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Set;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLjava/util/Set;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "PlayerLanguageOptions", "languages", "onSelectLanguage", "(Ljava/util/List;Ljava/lang/String;Ljava/util/Set;ZLjava/util/Set;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nLanguageSelectionDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanguageSelectionDialog.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/LanguageSelectionDialogKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,78:1\n1047#2,3:79\n1050#2,3:86\n1047#2,3:89\n1050#2,3:96\n1047#2,6:106\n1047#2,6:112\n1047#2,6:120\n1745#3:82\n1820#3,3:83\n1745#3:92\n1820#3,3:93\n363#3,7:99\n2208#3,2:118\n2210#3:126\n142#4:127\n142#4:128\n*S KotlinDebug\n*F\n+ 1 LanguageSelectionDialog.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/LanguageSelectionDialogKt\n*L\n49#1:79,3\n49#1:86,3\n50#1:89,3\n50#1:96,3\n52#1:106,6\n53#1:112,6\n64#1:120,6\n49#1:82\n49#1:83,3\n50#1:92\n50#1:93,3\n51#1:99,7\n56#1:118,2\n56#1:126\n66#1:127\n71#1:128\n*E\n"})
public final class LanguageSelectionDialogKt {
    private static final long DownloadedLanguageGreen = ColorKt.Color(4283215696L);

    private static final Unit PlayerLanguageOptions$lambda$6(List $languages, String $currentLanguage, Set $cachedLanguages, boolean $focusSelected, Set $downloadedLanguages, Function1 $onSelectLanguage, int $$changed, int $$default, Composer $composer, int $force) {
        PlayerLanguageOptions($languages, $currentLanguage, $cachedLanguages, $focusSelected, $downloadedLanguages, $onSelectLanguage, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0249  */
    /* JADX WARN: Code duplicated, block: B:103:0x0265 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x012f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0136  */
    /* JADX WARN: Code duplicated, block: B:58:0x013e  */
    /* JADX WARN: Code duplicated, block: B:60:0x014c  */
    /* JADX WARN: Code duplicated, block: B:61:0x0151  */
    /* JADX WARN: Code duplicated, block: B:65:0x015f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0166  */
    /* JADX WARN: Code duplicated, block: B:68:0x016e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0178  */
    /* JADX WARN: Code duplicated, block: B:71:0x0184  */
    /* JADX WARN: Code duplicated, block: B:73:0x0190  */
    /* JADX WARN: Code duplicated, block: B:74:0x0195  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:79:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:82:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:84:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:87:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:90:0x01db  */
    /* JADX WARN: Code duplicated, block: B:93:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:97:0x0237  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -889201318, startOffset = 850, endOffset = 1448)
    @Composable
    private static void LanguageSelectionDialog(String currentLanguage, List<String> list, Set<String> set, Function1<? super String, Unit> function1, Function0<Unit> function0, Modifier modifier, boolean focusSelected, Set<String> set2, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean zChangedInstance;
        int i7;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(currentLanguage, "currentLanguage");
        Intrinsics.checkNotNullParameter(list, "availableLanguages");
        Intrinsics.checkNotNullParameter(set, "cachedLanguages");
        Intrinsics.checkNotNullParameter(function1, "onLanguageSelected");
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Composer $composer2 = $composer.startRestartGroup(-889201318);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(currentLanguage) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= ($changed & 512) == 0 ? $composer2.changed(set) : $composer2.changedInstance(set) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        if ((i & 32) == 0) {
            if (($changed & 196608) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 131072 : 65536;
            }
            if ((i & 64) != 0) {
                if (($changed & 1572864) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(focusSelected)) {
                        i5 = 1048576;
                    } else {
                        i5 = 524288;
                    }
                }
                if ((i & 128) != 0) {
                    if (($changed & User32.WS_CAPTION) == 0) {
                        i6 = $dirty;
                        if (($changed & 16777216) == 0) {
                            zChangedInstance = $composer2.changed(set2);
                        } else {
                            zChangedInstance = $composer2.changedInstance(set2);
                        }
                        if (zChangedInstance) {
                            i7 = 8388608;
                        } else {
                            i7 = 4194304;
                        }
                    }
                    if (($dirty & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        $composer2.skipToGroupEnd();
                    } else {
                        if ((i & 32) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 64) != 0) {
                            focusSelected = false;
                        }
                        if ((i & 128) != 0) {
                            set2 = SetsKt.emptySet();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-889201318, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.LanguageSelectionDialog (LanguageSelectionDialog.kt:30)");
                        }
                        boolean z2 = focusSelected;
                        Set<String> set3 = set2;
                        ServerSelectionDialogKt.PlayerSelectionCard("Seleccionar Idioma", "Se conserva el punto donde vas", function0, modifier, ComposableLambdaKt.rememberComposableLambda(-176978058, true, (v6, v7, v8) -> {
                            return LanguageSelectionDialog$lambda$0(r6, r7, r8, r9, r10, r11, v6, v7, v8);
                        }, $composer2, 54), $composer2, 24630 | (896 & ($dirty >> 6)) | (7168 & ($dirty >> 6)));
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier2 = modifier;
                        boolean z3 = focusSelected;
                        Set<String> set4 = set2;
                        scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                            return LanguageSelectionDialog$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                        });
                    }
                }
                i6 = $dirty;
                i7 = User32.WS_CAPTION;
                $dirty = i6 | i7;
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 64) != 0) {
                        focusSelected = false;
                    }
                    if ((i & 128) != 0) {
                        set2 = SetsKt.emptySet();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-889201318, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.LanguageSelectionDialog (LanguageSelectionDialog.kt:30)");
                    }
                    boolean z4 = focusSelected;
                    Set<String> set5 = set2;
                    ServerSelectionDialogKt.PlayerSelectionCard("Seleccionar Idioma", "Se conserva el punto donde vas", function0, modifier, ComposableLambdaKt.rememberComposableLambda(-176978058, true, (v6, v7, v8) -> {
                        return LanguageSelectionDialog$lambda$0(r6, r7, r8, r9, r10, r11, v6, v7, v8);
                    }, $composer2, 54), $composer2, 24630 | (896 & ($dirty >> 6)) | (7168 & ($dirty >> 6)));
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier3 = modifier;
                    boolean z5 = focusSelected;
                    Set<String> set6 = set2;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return LanguageSelectionDialog$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i4 = $dirty;
            i5 = 1572864;
            $dirty = i4 | i5;
            if ((i & 128) != 0) {
                if (($changed & User32.WS_CAPTION) == 0) {
                    i6 = $dirty;
                    if (($changed & 16777216) == 0) {
                        zChangedInstance = $composer2.changed(set2);
                    } else {
                        zChangedInstance = $composer2.changedInstance(set2);
                    }
                    if (zChangedInstance) {
                        i7 = 8388608;
                    } else {
                        i7 = 4194304;
                    }
                }
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 64) != 0) {
                        focusSelected = false;
                    }
                    if ((i & 128) != 0) {
                        set2 = SetsKt.emptySet();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-889201318, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.LanguageSelectionDialog (LanguageSelectionDialog.kt:30)");
                    }
                    boolean z6 = focusSelected;
                    Set<String> set7 = set2;
                    ServerSelectionDialogKt.PlayerSelectionCard("Seleccionar Idioma", "Se conserva el punto donde vas", function0, modifier, ComposableLambdaKt.rememberComposableLambda(-176978058, true, (v6, v7, v8) -> {
                        return LanguageSelectionDialog$lambda$0(r6, r7, r8, r9, r10, r11, v6, v7, v8);
                    }, $composer2, 54), $composer2, 24630 | (896 & ($dirty >> 6)) | (7168 & ($dirty >> 6)));
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier4 = modifier;
                    boolean z7 = focusSelected;
                    Set<String> set8 = set2;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return LanguageSelectionDialog$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i6 = $dirty;
            i7 = User32.WS_CAPTION;
            $dirty = i6 | i7;
            if (($dirty & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 64) != 0) {
                    focusSelected = false;
                }
                if ((i & 128) != 0) {
                    set2 = SetsKt.emptySet();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-889201318, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.LanguageSelectionDialog (LanguageSelectionDialog.kt:30)");
                }
                boolean z8 = focusSelected;
                Set<String> set9 = set2;
                ServerSelectionDialogKt.PlayerSelectionCard("Seleccionar Idioma", "Se conserva el punto donde vas", function0, modifier, ComposableLambdaKt.rememberComposableLambda(-176978058, true, (v6, v7, v8) -> {
                    return LanguageSelectionDialog$lambda$0(r6, r7, r8, r9, r10, r11, v6, v7, v8);
                }, $composer2, 54), $composer2, 24630 | (896 & ($dirty >> 6)) | (7168 & ($dirty >> 6)));
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier5 = modifier;
                boolean z9 = focusSelected;
                Set<String> set10 = set2;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return LanguageSelectionDialog$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
        }
        i2 = $dirty;
        i3 = 196608;
        $dirty = i2 | i3;
        if ((i & 64) != 0) {
            if (($changed & 1572864) == 0) {
                i4 = $dirty;
                if ($composer2.changed(focusSelected)) {
                    i5 = 1048576;
                } else {
                    i5 = 524288;
                }
            }
            if ((i & 128) != 0) {
                if (($changed & User32.WS_CAPTION) == 0) {
                    i6 = $dirty;
                    if (($changed & 16777216) == 0) {
                        zChangedInstance = $composer2.changed(set2);
                    } else {
                        zChangedInstance = $composer2.changedInstance(set2);
                    }
                    if (zChangedInstance) {
                        i7 = 8388608;
                    } else {
                        i7 = 4194304;
                    }
                }
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 64) != 0) {
                        focusSelected = false;
                    }
                    if ((i & 128) != 0) {
                        set2 = SetsKt.emptySet();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-889201318, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.LanguageSelectionDialog (LanguageSelectionDialog.kt:30)");
                    }
                    boolean z10 = focusSelected;
                    Set<String> set11 = set2;
                    ServerSelectionDialogKt.PlayerSelectionCard("Seleccionar Idioma", "Se conserva el punto donde vas", function0, modifier, ComposableLambdaKt.rememberComposableLambda(-176978058, true, (v6, v7, v8) -> {
                        return LanguageSelectionDialog$lambda$0(r6, r7, r8, r9, r10, r11, v6, v7, v8);
                    }, $composer2, 54), $composer2, 24630 | (896 & ($dirty >> 6)) | (7168 & ($dirty >> 6)));
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier6 = modifier;
                    boolean z11 = focusSelected;
                    Set<String> set12 = set2;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return LanguageSelectionDialog$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i6 = $dirty;
            i7 = User32.WS_CAPTION;
            $dirty = i6 | i7;
            if (($dirty & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 64) != 0) {
                    focusSelected = false;
                }
                if ((i & 128) != 0) {
                    set2 = SetsKt.emptySet();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-889201318, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.LanguageSelectionDialog (LanguageSelectionDialog.kt:30)");
                }
                boolean z12 = focusSelected;
                Set<String> set13 = set2;
                ServerSelectionDialogKt.PlayerSelectionCard("Seleccionar Idioma", "Se conserva el punto donde vas", function0, modifier, ComposableLambdaKt.rememberComposableLambda(-176978058, true, (v6, v7, v8) -> {
                    return LanguageSelectionDialog$lambda$0(r6, r7, r8, r9, r10, r11, v6, v7, v8);
                }, $composer2, 54), $composer2, 24630 | (896 & ($dirty >> 6)) | (7168 & ($dirty >> 6)));
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier7 = modifier;
                boolean z13 = focusSelected;
                Set<String> set14 = set2;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return LanguageSelectionDialog$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
        }
        i4 = $dirty;
        i5 = 1572864;
        $dirty = i4 | i5;
        if ((i & 128) != 0) {
            if (($changed & User32.WS_CAPTION) == 0) {
                i6 = $dirty;
                if (($changed & 16777216) == 0) {
                    zChangedInstance = $composer2.changed(set2);
                } else {
                    zChangedInstance = $composer2.changedInstance(set2);
                }
                if (zChangedInstance) {
                    i7 = 8388608;
                } else {
                    i7 = 4194304;
                }
            }
            if (($dirty & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 64) != 0) {
                    focusSelected = false;
                }
                if ((i & 128) != 0) {
                    set2 = SetsKt.emptySet();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-889201318, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.LanguageSelectionDialog (LanguageSelectionDialog.kt:30)");
                }
                boolean z14 = focusSelected;
                Set<String> set15 = set2;
                ServerSelectionDialogKt.PlayerSelectionCard("Seleccionar Idioma", "Se conserva el punto donde vas", function0, modifier, ComposableLambdaKt.rememberComposableLambda(-176978058, true, (v6, v7, v8) -> {
                    return LanguageSelectionDialog$lambda$0(r6, r7, r8, r9, r10, r11, v6, v7, v8);
                }, $composer2, 54), $composer2, 24630 | (896 & ($dirty >> 6)) | (7168 & ($dirty >> 6)));
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier8 = modifier;
                boolean z15 = focusSelected;
                Set<String> set16 = set2;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return LanguageSelectionDialog$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
        }
        i6 = $dirty;
        i7 = User32.WS_CAPTION;
        $dirty = i6 | i7;
        if (($dirty & 4793491) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 32) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if ((i & 64) != 0) {
                focusSelected = false;
            }
            if ((i & 128) != 0) {
                set2 = SetsKt.emptySet();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-889201318, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.LanguageSelectionDialog (LanguageSelectionDialog.kt:30)");
            }
            boolean z16 = focusSelected;
            Set<String> set17 = set2;
            ServerSelectionDialogKt.PlayerSelectionCard("Seleccionar Idioma", "Se conserva el punto donde vas", function0, modifier, ComposableLambdaKt.rememberComposableLambda(-176978058, true, (v6, v7, v8) -> {
                return LanguageSelectionDialog$lambda$0(r6, r7, r8, r9, r10, r11, v6, v7, v8);
            }, $composer2, 54), $composer2, 24630 | (896 & ($dirty >> 6)) | (7168 & ($dirty >> 6)));
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier9 = modifier;
            boolean z17 = focusSelected;
            Set<String> set18 = set2;
            scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                return LanguageSelectionDialog$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -176978058, startOffset = 1276, endOffset = 1446)
    @Composable
    private static final Unit LanguageSelectionDialog$lambda$0(List $availableLanguages, String $currentLanguage, Set $cachedLanguages, boolean $focusSelected, Set $downloadedLanguages, Function1 $onLanguageSelected, ColumnScope $this$PlayerSelectionCard, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$PlayerSelectionCard, "$this$PlayerSelectionCard");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-176978058, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.LanguageSelectionDialog.<anonymous> (LanguageSelectionDialog.kt:32)");
            }
            PlayerLanguageOptions($availableLanguages, $currentLanguage, $cachedLanguages, $focusSelected, $downloadedLanguages, $onLanguageSelected, $composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x028f  */
    /* JADX WARN: Code duplicated, block: B:104:0x029a  */
    /* JADX WARN: Code duplicated, block: B:107:0x02ce A[LOOP:2: B:105:0x02c4->B:107:0x02ce, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x0331  */
    /* JADX WARN: Code duplicated, block: B:116:0x0356 A[LOOP:0: B:111:0x0327->B:116:0x0356, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:120:0x0379  */
    /* JADX WARN: Code duplicated, block: B:121:0x0390  */
    /* JADX WARN: Code duplicated, block: B:124:0x03af  */
    /* JADX WARN: Code duplicated, block: B:125:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:128:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:129:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:132:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:136:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:140:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:142:0x0409  */
    /* JADX WARN: Code duplicated, block: B:147:0x0469  */
    /* JADX WARN: Code duplicated, block: B:149:0x047d  */
    /* JADX WARN: Code duplicated, block: B:152:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:155:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:158:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:161:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:162:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:165:0x0509  */
    /* JADX WARN: Code duplicated, block: B:168:0x0515  */
    /* JADX WARN: Code duplicated, block: B:174:0x0578  */
    /* JADX WARN: Code duplicated, block: B:177:0x058a  */
    /* JADX WARN: Code duplicated, block: B:180:0x05a2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:181:0x035c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x0351 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:46:0x0102  */
    /* JADX WARN: Code duplicated, block: B:47:0x010e  */
    /* JADX WARN: Code duplicated, block: B:49:0x011a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0120  */
    /* JADX WARN: Code duplicated, block: B:54:0x012e  */
    /* JADX WARN: Code duplicated, block: B:56:0x013c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0141  */
    /* JADX WARN: Code duplicated, block: B:61:0x0152  */
    /* JADX WARN: Code duplicated, block: B:62:0x0156  */
    /* JADX WARN: Code duplicated, block: B:65:0x0163  */
    /* JADX WARN: Code duplicated, block: B:67:0x016b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0175  */
    /* JADX WARN: Code duplicated, block: B:73:0x0180  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:84:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:86:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:89:0x020c A[LOOP:3: B:87:0x0202->B:89:0x020c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:94:0x0266  */
    /* JADX WARN: Code duplicated, block: B:98:0x027a  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -869795938, startOffset = 1471, endOffset = 3429)
    @Composable
    public static final void PlayerLanguageOptions(List<String> list, String currentLanguage, Set<String> set, boolean focusSelected, Set<String> set2, Function1<? super String, Unit> function1, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        boolean zChangedInstance;
        int i5;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        String currentCode;
        boolean z2;
        boolean invalid$iv;
        Collection destination$iv$iv;
        Object obj;
        Set downloadedCodes;
        boolean z3;
        boolean invalid$iv2;
        Collection destination$iv$iv2;
        Object obj2;
        Set cachedCodes;
        int index$iv;
        Iterator<String> it;
        int i6;
        Object objRememberedValue;
        Object obj3;
        FocusRequester focus;
        Boolean boolValueOf;
        Integer numValueOf;
        boolean z4;
        Object it$iv;
        boolean z5;
        boolean z6;
        boolean invalid$iv3;
        Object obj4;
        int index$iv2;
        int index;
        String code;
        AnimeLanguage animeLanguageFromCode;
        long jM548getPrimaryColor0d7_KjU;
        Modifier modifierFocusRequester;
        Boolean boolValueOf2;
        boolean z7;
        boolean z8;
        boolean invalid$iv4;
        Object obj5;
        String it2;
        int i7;
        Intrinsics.checkNotNullParameter(list, "languages");
        Intrinsics.checkNotNullParameter(currentLanguage, "currentLanguage");
        Intrinsics.checkNotNullParameter(set, "cachedLanguages");
        Intrinsics.checkNotNullParameter(function1, "onSelectLanguage");
        Composer $composer2 = $composer.startRestartGroup(-869795938);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(currentLanguage) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= ($changed & 512) == 0 ? $composer2.changed(set) : $composer2.changedInstance(set) ? 256 : 128;
        }
        if ((i & 8) == 0) {
            if (($changed & 3072) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(focusSelected) ? 2048 : 1024;
            }
            if ((i & 16) != 0) {
                if (($changed & 24576) == 0) {
                    i4 = $dirty;
                    if (($changed & 32768) == 0) {
                        zChangedInstance = $composer2.changed(set2);
                    } else {
                        zChangedInstance = $composer2.changedInstance(set2);
                    }
                    if (zChangedInstance) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                }
                if (($changed & 196608) == 0) {
                    int i8 = $dirty;
                    if ($composer2.changedInstance(function1)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    $dirty = i8 | i7;
                }
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        focusSelected = false;
                    }
                    if ((i & 16) != 0) {
                        set2 = SetsKt.emptySet();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-869795938, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerLanguageOptions (LanguageSelectionDialog.kt:46)");
                    }
                    LanguageMapper languageMapper = LanguageMapper.INSTANCE;
                    currentCode = LanguageMapper.toDbCode(currentLanguage);
                    if (($dirty & 57344) != 16384 || (($dirty & 32768) != 0 && $composer2.changed(set2))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invalid$iv = z2;
                    Object it$iv2 = $composer2.rememberedValue();
                    if (!invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                        Iterable $this$map$iv = set2;
                        LanguageMapper languageMapper2 = LanguageMapper.INSTANCE;
                        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        for (Object item$iv$iv : $this$map$iv) {
                            String p0 = (String) item$iv$iv;
                            destination$iv$iv.add(LanguageMapper.toDbCode(p0));
                        }
                        Object value$iv = CollectionsKt.toSet((List) destination$iv$iv);
                        $composer2.updateRememberedValue(value$iv);
                        obj = value$iv;
                    } else {
                        obj = it$iv2;
                    }
                    downloadedCodes = (Set) obj;
                    if (($dirty & 896) != 256 || (($dirty & 512) != 0 && $composer2.changed(set))) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv2 = z3;
                    Object it$iv3 = $composer2.rememberedValue();
                    if (!invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                        Set<String> $this$map$iv2 = set;
                        LanguageMapper languageMapper3 = LanguageMapper.INSTANCE;
                        destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                        for (Object item$iv$iv2 : $this$map$iv2) {
                            String p1 = (String) item$iv$iv2;
                            destination$iv$iv2.add(LanguageMapper.toDbCode(p1));
                        }
                        Object value$iv2 = CollectionsKt.toSet((List) destination$iv$iv2);
                        $composer2.updateRememberedValue(value$iv2);
                        obj2 = value$iv2;
                    } else {
                        obj2 = it$iv3;
                    }
                    cachedCodes = (Set) obj2;
                    index$iv = 0;
                    it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            i6 = -1;
                            break;
                        }
                        it2 = it.next();
                        LanguageMapper languageMapper4 = LanguageMapper.INSTANCE;
                        if (Intrinsics.areEqual(LanguageMapper.toDbCode(it2), currentCode)) {
                            i6 = index$iv;
                            break;
                        }
                        index$iv++;
                    }
                    int initial = RangesKt.coerceAtLeast(i6, 0);
                    objRememberedValue = $composer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        Object value$iv3 = new FocusRequester();
                        $composer2.updateRememberedValue(value$iv3);
                        obj3 = value$iv3;
                    } else {
                        obj3 = objRememberedValue;
                    }
                    focus = (FocusRequester) obj3;
                    boolValueOf = Boolean.valueOf(focusSelected);
                    numValueOf = Integer.valueOf(initial);
                    if (list.isEmpty()) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    it$iv = Boolean.valueOf(z4);
                    if (($dirty & 7168) == 2048) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changedInstance(list))) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    invalid$iv3 = z5 | z6;
                    Object it$iv4 = $composer2.rememberedValue();
                    if (!invalid$iv3 || it$iv4 == Composer.Companion.getEmpty()) {
                        Object value$iv4 = (Function2) new LanguageSelectionDialogKt$PlayerLanguageOptions$1$1(focusSelected, list, focus, null);
                        boolValueOf = boolValueOf;
                        numValueOf = numValueOf;
                        it$iv = it$iv;
                        $composer2.updateRememberedValue(value$iv4);
                        obj4 = value$iv4;
                    } else {
                        obj4 = it$iv4;
                    }
                    EffectsKt.LaunchedEffect(boolValueOf, numValueOf, it$iv, (Function2) obj4, $composer2, 14 & ($dirty >> 9));
                    List<String> $this$forEachIndexed$iv = list;
                    index$iv2 = 0;
                    for (Object item$iv : $this$forEachIndexed$iv) {
                        index = index$iv2;
                        index$iv2++;
                        if (index < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        code = (String) item$iv;
                        LanguageMapper languageMapper5 = LanguageMapper.INSTANCE;
                        String canonicalCode = LanguageMapper.toDbCode(code);
                        AnimeLanguage.Companion companion = AnimeLanguage.INSTANCE;
                        animeLanguageFromCode = AnimeLanguage.Companion.fromCode(canonicalCode);
                        if (animeLanguageFromCode == null) {
                            animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                        }
                        AnimeLanguage language = animeLanguageFromCode;
                        boolean selected = Intrinsics.areEqual(canonicalCode, currentCode);
                        jM548getPrimaryColor0d7_KjU = language.m548getPrimaryColor0d7_KjU();
                        if (focusSelected || index != initial) {
                            modifierFocusRequester = Modifier.Companion;
                        } else {
                            modifierFocusRequester = FocusRequesterModifierKt.focusRequester(Modifier.Companion, focus);
                        }
                        boolValueOf2 = Boolean.valueOf(selected);
                        z7 = false;
                        if (($dirty & 458752) == 131072) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        invalid$iv4 = z8 | $composer2.changed(code);
                        Object it$iv5 = $composer2.rememberedValue();
                        if (!invalid$iv4 || it$iv5 == Composer.Companion.getEmpty()) {
                            Object value$iv5 = () -> {
                                return PlayerLanguageOptions$lambda$5$0$0(r0, r1);
                            };
                            jM548getPrimaryColor0d7_KjU = jM548getPrimaryColor0d7_KjU;
                            modifierFocusRequester = modifierFocusRequester;
                            boolValueOf2 = boolValueOf2;
                            z7 = false;
                            $composer2.updateRememberedValue(value$iv5);
                            obj5 = value$iv5;
                        } else {
                            obj5 = it$iv5;
                        }
                        PlayerPanelStyleKt.m1514PlayerPanelRowZPw9REg(jM548getPrimaryColor0d7_KjU, modifierFocusRequester, boolValueOf2, z7, (Function0) obj5, ComposableLambdaKt.rememberComposableLambda(1301090535, true, (v5, v6, v7) -> {
                            return PlayerLanguageOptions$lambda$5$1(r7, r8, r9, r10, r11, v5, v6, v7);
                        }, $composer2, 54), $composer2, 196608, 8);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    boolean z9 = focusSelected;
                    Set<String> set3 = set2;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return PlayerLanguageOptions$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i4 = $dirty;
            i5 = 24576;
            $dirty = i4 | i5;
            if (($changed & 196608) == 0) {
                int i9 = $dirty;
                if ($composer2.changedInstance(function1)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                $dirty = i9 | i7;
            }
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    focusSelected = false;
                }
                if ((i & 16) != 0) {
                    set2 = SetsKt.emptySet();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-869795938, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerLanguageOptions (LanguageSelectionDialog.kt:46)");
                }
                LanguageMapper languageMapper6 = LanguageMapper.INSTANCE;
                currentCode = LanguageMapper.toDbCode(currentLanguage);
                if (($dirty & 57344) != 16384) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                invalid$iv = z2;
                Object it$iv6 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Iterable $this$map$iv3 = set2;
                    LanguageMapper languageMapper7 = LanguageMapper.INSTANCE;
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
                    while (r0.hasNext()) {
                        String p2 = (String) item$iv$iv;
                        destination$iv$iv.add(LanguageMapper.toDbCode(p2));
                    }
                    Object value$iv6 = CollectionsKt.toSet((List) destination$iv$iv);
                    $composer2.updateRememberedValue(value$iv6);
                    obj = value$iv6;
                } else {
                    Iterable $this$map$iv4 = set2;
                    LanguageMapper languageMapper8 = LanguageMapper.INSTANCE;
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
                    while (r0.hasNext()) {
                        String p3 = (String) item$iv$iv;
                        destination$iv$iv.add(LanguageMapper.toDbCode(p3));
                    }
                    Object value$iv7 = CollectionsKt.toSet((List) destination$iv$iv);
                    $composer2.updateRememberedValue(value$iv7);
                    obj = value$iv7;
                }
                downloadedCodes = (Set) obj;
                if (($dirty & 896) != 256) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                invalid$iv2 = z3;
                Object it$iv7 = $composer2.rememberedValue();
                if (invalid$iv2) {
                    Set<String> $this$map$iv5 = set;
                    LanguageMapper languageMapper9 = LanguageMapper.INSTANCE;
                    destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv5, 10));
                    while (r0.hasNext()) {
                        String p4 = (String) item$iv$iv2;
                        destination$iv$iv2.add(LanguageMapper.toDbCode(p4));
                    }
                    Object value$iv8 = CollectionsKt.toSet((List) destination$iv$iv2);
                    $composer2.updateRememberedValue(value$iv8);
                    obj2 = value$iv8;
                } else {
                    Set<String> $this$map$iv6 = set;
                    LanguageMapper languageMapper10 = LanguageMapper.INSTANCE;
                    destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv6, 10));
                    while (r0.hasNext()) {
                        String p5 = (String) item$iv$iv2;
                        destination$iv$iv2.add(LanguageMapper.toDbCode(p5));
                    }
                    Object value$iv9 = CollectionsKt.toSet((List) destination$iv$iv2);
                    $composer2.updateRememberedValue(value$iv9);
                    obj2 = value$iv9;
                }
                cachedCodes = (Set) obj2;
                index$iv = 0;
                it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        i6 = -1;
                        break;
                    }
                    it2 = it.next();
                    LanguageMapper languageMapper11 = LanguageMapper.INSTANCE;
                    if (Intrinsics.areEqual(LanguageMapper.toDbCode(it2), currentCode)) {
                        i6 = index$iv;
                        break;
                    }
                    index$iv++;
                }
                int initial2 = RangesKt.coerceAtLeast(i6, 0);
                objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object value$iv10 = new FocusRequester();
                    $composer2.updateRememberedValue(value$iv10);
                    obj3 = value$iv10;
                } else {
                    obj3 = objRememberedValue;
                }
                focus = (FocusRequester) obj3;
                boolValueOf = Boolean.valueOf(focusSelected);
                numValueOf = Integer.valueOf(initial2);
                if (list.isEmpty()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                it$iv = Boolean.valueOf(z4);
                if (($dirty & 7168) == 2048) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (($dirty & 14) != 4) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                invalid$iv3 = z5 | z6;
                Object it$iv8 = $composer2.rememberedValue();
                if (invalid$iv3) {
                    Object value$iv11 = (Function2) new LanguageSelectionDialogKt$PlayerLanguageOptions$1$1(focusSelected, list, focus, null);
                    boolValueOf = boolValueOf;
                    numValueOf = numValueOf;
                    it$iv = it$iv;
                    $composer2.updateRememberedValue(value$iv11);
                    obj4 = value$iv11;
                } else {
                    Object value$iv12 = (Function2) new LanguageSelectionDialogKt$PlayerLanguageOptions$1$1(focusSelected, list, focus, null);
                    boolValueOf = boolValueOf;
                    numValueOf = numValueOf;
                    it$iv = it$iv;
                    $composer2.updateRememberedValue(value$iv12);
                    obj4 = value$iv12;
                }
                EffectsKt.LaunchedEffect(boolValueOf, numValueOf, it$iv, (Function2) obj4, $composer2, 14 & ($dirty >> 9));
                List<String> $this$forEachIndexed$iv2 = list;
                index$iv2 = 0;
                while (r0.hasNext()) {
                    index = index$iv2;
                    index$iv2++;
                    if (index < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    code = (String) item$iv;
                    LanguageMapper languageMapper12 = LanguageMapper.INSTANCE;
                    String canonicalCode2 = LanguageMapper.toDbCode(code);
                    AnimeLanguage.Companion companion2 = AnimeLanguage.INSTANCE;
                    animeLanguageFromCode = AnimeLanguage.Companion.fromCode(canonicalCode2);
                    if (animeLanguageFromCode == null) {
                        animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                    }
                    AnimeLanguage language2 = animeLanguageFromCode;
                    boolean selected2 = Intrinsics.areEqual(canonicalCode2, currentCode);
                    jM548getPrimaryColor0d7_KjU = language2.m548getPrimaryColor0d7_KjU();
                    if (focusSelected) {
                        modifierFocusRequester = Modifier.Companion;
                    } else {
                        modifierFocusRequester = Modifier.Companion;
                    }
                    boolValueOf2 = Boolean.valueOf(selected2);
                    z7 = false;
                    if (($dirty & 458752) == 131072) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    invalid$iv4 = z8 | $composer2.changed(code);
                    Object it$iv9 = $composer2.rememberedValue();
                    if (invalid$iv4) {
                        Object value$iv13 = () -> {
                            return PlayerLanguageOptions$lambda$5$0$0(r0, r1);
                        };
                        jM548getPrimaryColor0d7_KjU = jM548getPrimaryColor0d7_KjU;
                        modifierFocusRequester = modifierFocusRequester;
                        boolValueOf2 = boolValueOf2;
                        z7 = false;
                        $composer2.updateRememberedValue(value$iv13);
                        obj5 = value$iv13;
                    } else {
                        Object value$iv14 = () -> {
                            return PlayerLanguageOptions$lambda$5$0$0(r0, r1);
                        };
                        jM548getPrimaryColor0d7_KjU = jM548getPrimaryColor0d7_KjU;
                        modifierFocusRequester = modifierFocusRequester;
                        boolValueOf2 = boolValueOf2;
                        z7 = false;
                        $composer2.updateRememberedValue(value$iv14);
                        obj5 = value$iv14;
                    }
                    PlayerPanelStyleKt.m1514PlayerPanelRowZPw9REg(jM548getPrimaryColor0d7_KjU, modifierFocusRequester, boolValueOf2, z7, (Function0) obj5, ComposableLambdaKt.rememberComposableLambda(1301090535, true, (v5, v6, v7) -> {
                        return PlayerLanguageOptions$lambda$5$1(r7, r8, r9, r10, r11, v5, v6, v7);
                    }, $composer2, 54), $composer2, 196608, 8);
                }
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                boolean z10 = focusSelected;
                Set<String> set4 = set2;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return PlayerLanguageOptions$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i2 = $dirty;
        i3 = 3072;
        $dirty = i2 | i3;
        if ((i & 16) != 0) {
            if (($changed & 24576) == 0) {
                i4 = $dirty;
                if (($changed & 32768) == 0) {
                    zChangedInstance = $composer2.changed(set2);
                } else {
                    zChangedInstance = $composer2.changedInstance(set2);
                }
                if (zChangedInstance) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
            }
            if (($changed & 196608) == 0) {
                int i10 = $dirty;
                if ($composer2.changedInstance(function1)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                $dirty = i10 | i7;
            }
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    focusSelected = false;
                }
                if ((i & 16) != 0) {
                    set2 = SetsKt.emptySet();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-869795938, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerLanguageOptions (LanguageSelectionDialog.kt:46)");
                }
                LanguageMapper languageMapper13 = LanguageMapper.INSTANCE;
                currentCode = LanguageMapper.toDbCode(currentLanguage);
                if (($dirty & 57344) != 16384) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                invalid$iv = z2;
                Object it$iv10 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Iterable $this$map$iv7 = set2;
                    LanguageMapper languageMapper14 = LanguageMapper.INSTANCE;
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv7, 10));
                    while (r0.hasNext()) {
                        String p6 = (String) item$iv$iv;
                        destination$iv$iv.add(LanguageMapper.toDbCode(p6));
                    }
                    Object value$iv15 = CollectionsKt.toSet((List) destination$iv$iv);
                    $composer2.updateRememberedValue(value$iv15);
                    obj = value$iv15;
                } else {
                    Iterable $this$map$iv8 = set2;
                    LanguageMapper languageMapper15 = LanguageMapper.INSTANCE;
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv8, 10));
                    while (r0.hasNext()) {
                        String p7 = (String) item$iv$iv;
                        destination$iv$iv.add(LanguageMapper.toDbCode(p7));
                    }
                    Object value$iv16 = CollectionsKt.toSet((List) destination$iv$iv);
                    $composer2.updateRememberedValue(value$iv16);
                    obj = value$iv16;
                }
                downloadedCodes = (Set) obj;
                if (($dirty & 896) != 256) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                invalid$iv2 = z3;
                Object it$iv11 = $composer2.rememberedValue();
                if (invalid$iv2) {
                    Set<String> $this$map$iv9 = set;
                    LanguageMapper languageMapper16 = LanguageMapper.INSTANCE;
                    destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv9, 10));
                    while (r0.hasNext()) {
                        String p8 = (String) item$iv$iv2;
                        destination$iv$iv2.add(LanguageMapper.toDbCode(p8));
                    }
                    Object value$iv17 = CollectionsKt.toSet((List) destination$iv$iv2);
                    $composer2.updateRememberedValue(value$iv17);
                    obj2 = value$iv17;
                } else {
                    Set<String> $this$map$iv10 = set;
                    LanguageMapper languageMapper17 = LanguageMapper.INSTANCE;
                    destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv10, 10));
                    while (r0.hasNext()) {
                        String p9 = (String) item$iv$iv2;
                        destination$iv$iv2.add(LanguageMapper.toDbCode(p9));
                    }
                    Object value$iv18 = CollectionsKt.toSet((List) destination$iv$iv2);
                    $composer2.updateRememberedValue(value$iv18);
                    obj2 = value$iv18;
                }
                cachedCodes = (Set) obj2;
                index$iv = 0;
                it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        i6 = -1;
                        break;
                    }
                    it2 = it.next();
                    LanguageMapper languageMapper18 = LanguageMapper.INSTANCE;
                    if (Intrinsics.areEqual(LanguageMapper.toDbCode(it2), currentCode)) {
                        i6 = index$iv;
                        break;
                    }
                    index$iv++;
                }
                int initial3 = RangesKt.coerceAtLeast(i6, 0);
                objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object value$iv19 = new FocusRequester();
                    $composer2.updateRememberedValue(value$iv19);
                    obj3 = value$iv19;
                } else {
                    obj3 = objRememberedValue;
                }
                focus = (FocusRequester) obj3;
                boolValueOf = Boolean.valueOf(focusSelected);
                numValueOf = Integer.valueOf(initial3);
                if (list.isEmpty()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                it$iv = Boolean.valueOf(z4);
                if (($dirty & 7168) == 2048) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (($dirty & 14) != 4) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                invalid$iv3 = z5 | z6;
                Object it$iv12 = $composer2.rememberedValue();
                if (invalid$iv3) {
                    Object value$iv110 = (Function2) new LanguageSelectionDialogKt$PlayerLanguageOptions$1$1(focusSelected, list, focus, null);
                    boolValueOf = boolValueOf;
                    numValueOf = numValueOf;
                    it$iv = it$iv;
                    $composer2.updateRememberedValue(value$iv110);
                    obj4 = value$iv110;
                } else {
                    Object value$iv111 = (Function2) new LanguageSelectionDialogKt$PlayerLanguageOptions$1$1(focusSelected, list, focus, null);
                    boolValueOf = boolValueOf;
                    numValueOf = numValueOf;
                    it$iv = it$iv;
                    $composer2.updateRememberedValue(value$iv111);
                    obj4 = value$iv111;
                }
                EffectsKt.LaunchedEffect(boolValueOf, numValueOf, it$iv, (Function2) obj4, $composer2, 14 & ($dirty >> 9));
                List<String> $this$forEachIndexed$iv3 = list;
                index$iv2 = 0;
                while (r0.hasNext()) {
                    index = index$iv2;
                    index$iv2++;
                    if (index < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    code = (String) item$iv;
                    LanguageMapper languageMapper19 = LanguageMapper.INSTANCE;
                    String canonicalCode3 = LanguageMapper.toDbCode(code);
                    AnimeLanguage.Companion companion3 = AnimeLanguage.INSTANCE;
                    animeLanguageFromCode = AnimeLanguage.Companion.fromCode(canonicalCode3);
                    if (animeLanguageFromCode == null) {
                        animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                    }
                    AnimeLanguage language3 = animeLanguageFromCode;
                    boolean selected3 = Intrinsics.areEqual(canonicalCode3, currentCode);
                    jM548getPrimaryColor0d7_KjU = language3.m548getPrimaryColor0d7_KjU();
                    if (focusSelected) {
                        modifierFocusRequester = Modifier.Companion;
                    } else {
                        modifierFocusRequester = Modifier.Companion;
                    }
                    boolValueOf2 = Boolean.valueOf(selected3);
                    z7 = false;
                    if (($dirty & 458752) == 131072) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    invalid$iv4 = z8 | $composer2.changed(code);
                    Object it$iv13 = $composer2.rememberedValue();
                    if (invalid$iv4) {
                        Object value$iv112 = () -> {
                            return PlayerLanguageOptions$lambda$5$0$0(r0, r1);
                        };
                        jM548getPrimaryColor0d7_KjU = jM548getPrimaryColor0d7_KjU;
                        modifierFocusRequester = modifierFocusRequester;
                        boolValueOf2 = boolValueOf2;
                        z7 = false;
                        $composer2.updateRememberedValue(value$iv112);
                        obj5 = value$iv112;
                    } else {
                        Object value$iv113 = () -> {
                            return PlayerLanguageOptions$lambda$5$0$0(r0, r1);
                        };
                        jM548getPrimaryColor0d7_KjU = jM548getPrimaryColor0d7_KjU;
                        modifierFocusRequester = modifierFocusRequester;
                        boolValueOf2 = boolValueOf2;
                        z7 = false;
                        $composer2.updateRememberedValue(value$iv113);
                        obj5 = value$iv113;
                    }
                    PlayerPanelStyleKt.m1514PlayerPanelRowZPw9REg(jM548getPrimaryColor0d7_KjU, modifierFocusRequester, boolValueOf2, z7, (Function0) obj5, ComposableLambdaKt.rememberComposableLambda(1301090535, true, (v5, v6, v7) -> {
                        return PlayerLanguageOptions$lambda$5$1(r7, r8, r9, r10, r11, v5, v6, v7);
                    }, $composer2, 54), $composer2, 196608, 8);
                }
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                boolean z11 = focusSelected;
                Set<String> set5 = set2;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return PlayerLanguageOptions$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i4 = $dirty;
        i5 = 24576;
        $dirty = i4 | i5;
        if (($changed & 196608) == 0) {
            int i11 = $dirty;
            if ($composer2.changedInstance(function1)) {
                i7 = 131072;
            } else {
                i7 = 65536;
            }
            $dirty = i11 | i7;
        }
        if (($dirty & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 8) != 0) {
                focusSelected = false;
            }
            if ((i & 16) != 0) {
                set2 = SetsKt.emptySet();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-869795938, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerLanguageOptions (LanguageSelectionDialog.kt:46)");
            }
            LanguageMapper languageMapper110 = LanguageMapper.INSTANCE;
            currentCode = LanguageMapper.toDbCode(currentLanguage);
            if (($dirty & 57344) != 16384) {
                z2 = true;
            } else {
                z2 = true;
            }
            invalid$iv = z2;
            Object it$iv14 = $composer2.rememberedValue();
            if (invalid$iv) {
                Iterable $this$map$iv11 = set2;
                LanguageMapper languageMapper111 = LanguageMapper.INSTANCE;
                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv11, 10));
                while (r0.hasNext()) {
                    String p10 = (String) item$iv$iv;
                    destination$iv$iv.add(LanguageMapper.toDbCode(p10));
                }
                Object value$iv114 = CollectionsKt.toSet((List) destination$iv$iv);
                $composer2.updateRememberedValue(value$iv114);
                obj = value$iv114;
            } else {
                Iterable $this$map$iv12 = set2;
                LanguageMapper languageMapper112 = LanguageMapper.INSTANCE;
                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv12, 10));
                while (r0.hasNext()) {
                    String p11 = (String) item$iv$iv;
                    destination$iv$iv.add(LanguageMapper.toDbCode(p11));
                }
                Object value$iv115 = CollectionsKt.toSet((List) destination$iv$iv);
                $composer2.updateRememberedValue(value$iv115);
                obj = value$iv115;
            }
            downloadedCodes = (Set) obj;
            if (($dirty & 896) != 256) {
                z3 = true;
            } else {
                z3 = true;
            }
            invalid$iv2 = z3;
            Object it$iv15 = $composer2.rememberedValue();
            if (invalid$iv2) {
                Set<String> $this$map$iv13 = set;
                LanguageMapper languageMapper113 = LanguageMapper.INSTANCE;
                destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv13, 10));
                while (r0.hasNext()) {
                    String p12 = (String) item$iv$iv2;
                    destination$iv$iv2.add(LanguageMapper.toDbCode(p12));
                }
                Object value$iv116 = CollectionsKt.toSet((List) destination$iv$iv2);
                $composer2.updateRememberedValue(value$iv116);
                obj2 = value$iv116;
            } else {
                Set<String> $this$map$iv14 = set;
                LanguageMapper languageMapper114 = LanguageMapper.INSTANCE;
                destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv14, 10));
                while (r0.hasNext()) {
                    String p13 = (String) item$iv$iv2;
                    destination$iv$iv2.add(LanguageMapper.toDbCode(p13));
                }
                Object value$iv117 = CollectionsKt.toSet((List) destination$iv$iv2);
                $composer2.updateRememberedValue(value$iv117);
                obj2 = value$iv117;
            }
            cachedCodes = (Set) obj2;
            index$iv = 0;
            it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    i6 = -1;
                    break;
                }
                it2 = it.next();
                LanguageMapper languageMapper115 = LanguageMapper.INSTANCE;
                if (Intrinsics.areEqual(LanguageMapper.toDbCode(it2), currentCode)) {
                    i6 = index$iv;
                    break;
                }
                index$iv++;
            }
            int initial4 = RangesKt.coerceAtLeast(i6, 0);
            objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv118 = new FocusRequester();
                $composer2.updateRememberedValue(value$iv118);
                obj3 = value$iv118;
            } else {
                obj3 = objRememberedValue;
            }
            focus = (FocusRequester) obj3;
            boolValueOf = Boolean.valueOf(focusSelected);
            numValueOf = Integer.valueOf(initial4);
            if (list.isEmpty()) {
                z4 = true;
            } else {
                z4 = false;
            }
            it$iv = Boolean.valueOf(z4);
            if (($dirty & 7168) == 2048) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (($dirty & 14) != 4) {
                z6 = true;
            } else {
                z6 = true;
            }
            invalid$iv3 = z5 | z6;
            Object it$iv16 = $composer2.rememberedValue();
            if (invalid$iv3) {
                Object value$iv119 = (Function2) new LanguageSelectionDialogKt$PlayerLanguageOptions$1$1(focusSelected, list, focus, null);
                boolValueOf = boolValueOf;
                numValueOf = numValueOf;
                it$iv = it$iv;
                $composer2.updateRememberedValue(value$iv119);
                obj4 = value$iv119;
            } else {
                Object value$iv1110 = (Function2) new LanguageSelectionDialogKt$PlayerLanguageOptions$1$1(focusSelected, list, focus, null);
                boolValueOf = boolValueOf;
                numValueOf = numValueOf;
                it$iv = it$iv;
                $composer2.updateRememberedValue(value$iv1110);
                obj4 = value$iv1110;
            }
            EffectsKt.LaunchedEffect(boolValueOf, numValueOf, it$iv, (Function2) obj4, $composer2, 14 & ($dirty >> 9));
            List<String> $this$forEachIndexed$iv4 = list;
            index$iv2 = 0;
            while (r0.hasNext()) {
                index = index$iv2;
                index$iv2++;
                if (index < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                code = (String) item$iv;
                LanguageMapper languageMapper116 = LanguageMapper.INSTANCE;
                String canonicalCode4 = LanguageMapper.toDbCode(code);
                AnimeLanguage.Companion companion4 = AnimeLanguage.INSTANCE;
                animeLanguageFromCode = AnimeLanguage.Companion.fromCode(canonicalCode4);
                if (animeLanguageFromCode == null) {
                    animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                }
                AnimeLanguage language4 = animeLanguageFromCode;
                boolean selected4 = Intrinsics.areEqual(canonicalCode4, currentCode);
                jM548getPrimaryColor0d7_KjU = language4.m548getPrimaryColor0d7_KjU();
                if (focusSelected) {
                    modifierFocusRequester = Modifier.Companion;
                } else {
                    modifierFocusRequester = Modifier.Companion;
                }
                boolValueOf2 = Boolean.valueOf(selected4);
                z7 = false;
                if (($dirty & 458752) == 131072) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                invalid$iv4 = z8 | $composer2.changed(code);
                Object it$iv17 = $composer2.rememberedValue();
                if (invalid$iv4) {
                    Object value$iv1111 = () -> {
                        return PlayerLanguageOptions$lambda$5$0$0(r0, r1);
                    };
                    jM548getPrimaryColor0d7_KjU = jM548getPrimaryColor0d7_KjU;
                    modifierFocusRequester = modifierFocusRequester;
                    boolValueOf2 = boolValueOf2;
                    z7 = false;
                    $composer2.updateRememberedValue(value$iv1111);
                    obj5 = value$iv1111;
                } else {
                    Object value$iv1112 = () -> {
                        return PlayerLanguageOptions$lambda$5$0$0(r0, r1);
                    };
                    jM548getPrimaryColor0d7_KjU = jM548getPrimaryColor0d7_KjU;
                    modifierFocusRequester = modifierFocusRequester;
                    boolValueOf2 = boolValueOf2;
                    z7 = false;
                    $composer2.updateRememberedValue(value$iv1112);
                    obj5 = value$iv1112;
                }
                PlayerPanelStyleKt.m1514PlayerPanelRowZPw9REg(jM548getPrimaryColor0d7_KjU, modifierFocusRequester, boolValueOf2, z7, (Function0) obj5, ComposableLambdaKt.rememberComposableLambda(1301090535, true, (v5, v6, v7) -> {
                    return PlayerLanguageOptions$lambda$5$1(r7, r8, r9, r10, r11, v5, v6, v7);
                }, $composer2, 54), $composer2, 196608, 8);
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            boolean z12 = focusSelected;
            Set<String> set6 = set2;
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return PlayerLanguageOptions$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
    }

    private static final Unit PlayerLanguageOptions$lambda$5$0$0(Function1 $onSelectLanguage, String $code) {
        $onSelectLanguage.invoke($code);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1301090535, startOffset = 2814, endOffset = 3421)
    @Composable
    private static final Unit PlayerLanguageOptions$lambda$5$1(AnimeLanguage $language, Set $downloadedCodes, String $canonicalCode, Set $cachedCodes, boolean $selected, RowScope $this$PlayerPanelRow, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter($this$PlayerPanelRow, "$this$PlayerPanelRow");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed($this$PlayerPanelRow) ? 4 : 2;
        }
        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1301090535, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerLanguageOptions.<anonymous>.<anonymous> (LanguageSelectionDialog.kt:65)");
            }
            LanguageFlagIconKt.m1014LanguageFlagIconmkeQTyY($language, null, Dp.constructor-impl(38.0f), Dp.constructor-impl(26.0f), Dp.constructor-impl(5.0f), $composer, 28032, 2);
            PlayerPanelStyleKt.PanelRowText($language.getDisplayName(), $language.getShortName(), RowScope.weight$default($this$PlayerPanelRow, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer, 0, 0);
            if ($downloadedCodes.contains($canonicalCode)) {
                $composer.startReplaceGroup(-1291486550);
                PlayerPanelStyleKt.m1516PanelBadgeRPmYEkk("Descargado", DownloadedLanguageGreen, $composer, 54);
                $composer.endReplaceGroup();
            } else if ($cachedCodes.contains($canonicalCode)) {
                $composer.startReplaceGroup(-1291363604);
                IconKt.Icon-ww6aTOc(BoltKt.getBolt(Icons.Rounded.INSTANCE), "Idioma preparado", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(19.0f)), PlayerPanelStyleKt.getPlayerPanelGold(), $composer, 432, 0);
                PlayerPanelStyleKt.m1516PanelBadgeRPmYEkk("Listo", PlayerPanelStyleKt.getPlayerPanelGold(), $composer, 6);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1291195429);
                $composer.endReplaceGroup();
            }
            if ($selected) {
                $composer.startReplaceGroup(512538770);
                PlayerPanelStyleKt.m1516PanelBadgeRPmYEkk("En uso", $language.m548getPrimaryColor0d7_KjU(), $composer, 6);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1291125989);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0272  */
    /* JADX WARN: Code duplicated, block: B:55:0x0158  */
    /* JADX WARN: Code duplicated, block: B:56:0x015f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0167  */
    /* JADX WARN: Code duplicated, block: B:60:0x0175  */
    /* JADX WARN: Code duplicated, block: B:61:0x017a  */
    /* JADX WARN: Code duplicated, block: B:65:0x0188  */
    /* JADX WARN: Code duplicated, block: B:66:0x018f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0197  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:74:0x01be  */
    /* JADX WARN: Code duplicated, block: B:78:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:79:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:82:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:90:0x0204  */
    /* JADX WARN: Code duplicated, block: B:93:0x020f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0260  */
    private static final Unit LanguageSelectionDialog$lambda$1(String $currentLanguage, List $availableLanguages, Set $cachedLanguages, Function1 $onLanguageSelected, Function0 $onDismiss, Modifier $modifier, boolean $focusSelected, Set $downloadedLanguages, int $$changed, int $$default, Composer $composer, int $force) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean zChangedInstance;
        int i6;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int iUpdateChangedFlags = RecomposeScopeImplKt.updateChangedFlags($$changed | 1);
        Set setEmptySet = $downloadedLanguages;
        boolean z2 = $focusSelected;
        Modifier modifier = $modifier;
        Intrinsics.checkNotNullParameter($currentLanguage, "currentLanguage");
        Intrinsics.checkNotNullParameter($availableLanguages, "availableLanguages");
        Intrinsics.checkNotNullParameter($cachedLanguages, "cachedLanguages");
        Intrinsics.checkNotNullParameter($onLanguageSelected, "onLanguageSelected");
        Intrinsics.checkNotNullParameter($onDismiss, "onDismiss");
        Composer composerStartRestartGroup = $composer.startRestartGroup(-889201318);
        int i7 = iUpdateChangedFlags;
        if ((iUpdateChangedFlags & 6) == 0) {
            i7 |= composerStartRestartGroup.changed($currentLanguage) ? 4 : 2;
        }
        if ((iUpdateChangedFlags & 48) == 0) {
            i7 |= (iUpdateChangedFlags & 64) == 0 ? composerStartRestartGroup.changed($availableLanguages) : composerStartRestartGroup.changedInstance($availableLanguages) ? 32 : 16;
        }
        if ((iUpdateChangedFlags & 384) == 0) {
            i7 |= (iUpdateChangedFlags & 512) == 0 ? composerStartRestartGroup.changed($cachedLanguages) : composerStartRestartGroup.changedInstance($cachedLanguages) ? 256 : 128;
        }
        if ((iUpdateChangedFlags & 3072) == 0) {
            i7 |= composerStartRestartGroup.changedInstance($onLanguageSelected) ? 2048 : 1024;
        }
        if ((iUpdateChangedFlags & 24576) == 0) {
            i7 |= composerStartRestartGroup.changedInstance($onDismiss) ? 16384 : 8192;
        }
        if (($$default & 32) == 0) {
            if ((iUpdateChangedFlags & 196608) == 0) {
                i = i7;
                i2 = composerStartRestartGroup.changed(modifier) ? 131072 : 65536;
            }
            if (($$default & 64) != 0) {
                if ((iUpdateChangedFlags & 1572864) == 0) {
                    i3 = i7;
                    if (composerStartRestartGroup.changed(z2)) {
                        i4 = 1048576;
                    } else {
                        i4 = 524288;
                    }
                }
                if (($$default & 128) != 0) {
                    if ((iUpdateChangedFlags & User32.WS_CAPTION) == 0) {
                        i5 = i7;
                        if ((iUpdateChangedFlags & 16777216) == 0) {
                            zChangedInstance = composerStartRestartGroup.changed(setEmptySet);
                        } else {
                            zChangedInstance = composerStartRestartGroup.changedInstance(setEmptySet);
                        }
                        if (zChangedInstance) {
                            i6 = 8388608;
                        } else {
                            i6 = 4194304;
                        }
                    }
                    if ((i7 & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i7 & 1)) {
                        if (($$default & 32) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if (($$default & 64) != 0) {
                            z2 = false;
                        }
                        if (($$default & 128) != 0) {
                            setEmptySet = SetsKt.emptySet();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-889201318, i7, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.LanguageSelectionDialog (LanguageSelectionDialog.kt:30)");
                        }
                        boolean z3 = z2;
                        Set set = setEmptySet;
                        ServerSelectionDialogKt.PlayerSelectionCard("Seleccionar Idioma", "Se conserva el punto donde vas", $onDismiss, modifier, ComposableLambdaKt.rememberComposableLambda(-176978058, true, (v6, v7, v8) -> {
                            return LanguageSelectionDialog$lambda$0(r6, r7, r8, r9, r10, r11, v6, v7, v8);
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, 24630 | (896 & (i7 >> 6)) | (7168 & (i7 >> 6)));
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier2 = modifier;
                        boolean z4 = z2;
                        Set set2 = setEmptySet;
                        scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                            return LanguageSelectionDialog$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                        });
                    }
                    return Unit.INSTANCE;
                }
                i5 = i7;
                i6 = User32.WS_CAPTION;
                i7 = i5 | i6;
                if ((i7 & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i7 & 1)) {
                    if (($$default & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if (($$default & 64) != 0) {
                        z2 = false;
                    }
                    if (($$default & 128) != 0) {
                        setEmptySet = SetsKt.emptySet();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-889201318, i7, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.LanguageSelectionDialog (LanguageSelectionDialog.kt:30)");
                    }
                    boolean z5 = z2;
                    Set set3 = setEmptySet;
                    ServerSelectionDialogKt.PlayerSelectionCard("Seleccionar Idioma", "Se conserva el punto donde vas", $onDismiss, modifier, ComposableLambdaKt.rememberComposableLambda(-176978058, true, (v6, v7, v8) -> {
                        return LanguageSelectionDialog$lambda$0(r6, r7, r8, r9, r10, r11, v6, v7, v8);
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 24630 | (896 & (i7 >> 6)) | (7168 & (i7 >> 6)));
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier3 = modifier;
                    boolean z6 = z2;
                    Set set4 = setEmptySet;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return LanguageSelectionDialog$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
                return Unit.INSTANCE;
            }
            i3 = i7;
            i4 = 1572864;
            i7 = i3 | i4;
            if (($$default & 128) != 0) {
                if ((iUpdateChangedFlags & User32.WS_CAPTION) == 0) {
                    i5 = i7;
                    if ((iUpdateChangedFlags & 16777216) == 0) {
                        zChangedInstance = composerStartRestartGroup.changed(setEmptySet);
                    } else {
                        zChangedInstance = composerStartRestartGroup.changedInstance(setEmptySet);
                    }
                    if (zChangedInstance) {
                        i6 = 8388608;
                    } else {
                        i6 = 4194304;
                    }
                }
                if ((i7 & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i7 & 1)) {
                    if (($$default & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if (($$default & 64) != 0) {
                        z2 = false;
                    }
                    if (($$default & 128) != 0) {
                        setEmptySet = SetsKt.emptySet();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-889201318, i7, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.LanguageSelectionDialog (LanguageSelectionDialog.kt:30)");
                    }
                    boolean z7 = z2;
                    Set set5 = setEmptySet;
                    ServerSelectionDialogKt.PlayerSelectionCard("Seleccionar Idioma", "Se conserva el punto donde vas", $onDismiss, modifier, ComposableLambdaKt.rememberComposableLambda(-176978058, true, (v6, v7, v8) -> {
                        return LanguageSelectionDialog$lambda$0(r6, r7, r8, r9, r10, r11, v6, v7, v8);
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 24630 | (896 & (i7 >> 6)) | (7168 & (i7 >> 6)));
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier4 = modifier;
                    boolean z8 = z2;
                    Set set6 = setEmptySet;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return LanguageSelectionDialog$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
                return Unit.INSTANCE;
            }
            i5 = i7;
            i6 = User32.WS_CAPTION;
            i7 = i5 | i6;
            if ((i7 & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i7 & 1)) {
                if (($$default & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (($$default & 64) != 0) {
                    z2 = false;
                }
                if (($$default & 128) != 0) {
                    setEmptySet = SetsKt.emptySet();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-889201318, i7, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.LanguageSelectionDialog (LanguageSelectionDialog.kt:30)");
                }
                boolean z9 = z2;
                Set set7 = setEmptySet;
                ServerSelectionDialogKt.PlayerSelectionCard("Seleccionar Idioma", "Se conserva el punto donde vas", $onDismiss, modifier, ComposableLambdaKt.rememberComposableLambda(-176978058, true, (v6, v7, v8) -> {
                    return LanguageSelectionDialog$lambda$0(r6, r7, r8, r9, r10, r11, v6, v7, v8);
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 24630 | (896 & (i7 >> 6)) | (7168 & (i7 >> 6)));
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier5 = modifier;
                boolean z10 = z2;
                Set set8 = setEmptySet;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return LanguageSelectionDialog$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
            return Unit.INSTANCE;
        }
        i = i7;
        i2 = 196608;
        i7 = i | i2;
        if (($$default & 64) != 0) {
            if ((iUpdateChangedFlags & 1572864) == 0) {
                i3 = i7;
                if (composerStartRestartGroup.changed(z2)) {
                    i4 = 1048576;
                } else {
                    i4 = 524288;
                }
            }
            if (($$default & 128) != 0) {
                if ((iUpdateChangedFlags & User32.WS_CAPTION) == 0) {
                    i5 = i7;
                    if ((iUpdateChangedFlags & 16777216) == 0) {
                        zChangedInstance = composerStartRestartGroup.changed(setEmptySet);
                    } else {
                        zChangedInstance = composerStartRestartGroup.changedInstance(setEmptySet);
                    }
                    if (zChangedInstance) {
                        i6 = 8388608;
                    } else {
                        i6 = 4194304;
                    }
                }
                if ((i7 & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i7 & 1)) {
                    if (($$default & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if (($$default & 64) != 0) {
                        z2 = false;
                    }
                    if (($$default & 128) != 0) {
                        setEmptySet = SetsKt.emptySet();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-889201318, i7, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.LanguageSelectionDialog (LanguageSelectionDialog.kt:30)");
                    }
                    boolean z11 = z2;
                    Set set9 = setEmptySet;
                    ServerSelectionDialogKt.PlayerSelectionCard("Seleccionar Idioma", "Se conserva el punto donde vas", $onDismiss, modifier, ComposableLambdaKt.rememberComposableLambda(-176978058, true, (v6, v7, v8) -> {
                        return LanguageSelectionDialog$lambda$0(r6, r7, r8, r9, r10, r11, v6, v7, v8);
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 24630 | (896 & (i7 >> 6)) | (7168 & (i7 >> 6)));
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier6 = modifier;
                    boolean z12 = z2;
                    Set set10 = setEmptySet;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return LanguageSelectionDialog$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
                return Unit.INSTANCE;
            }
            i5 = i7;
            i6 = User32.WS_CAPTION;
            i7 = i5 | i6;
            if ((i7 & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i7 & 1)) {
                if (($$default & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (($$default & 64) != 0) {
                    z2 = false;
                }
                if (($$default & 128) != 0) {
                    setEmptySet = SetsKt.emptySet();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-889201318, i7, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.LanguageSelectionDialog (LanguageSelectionDialog.kt:30)");
                }
                boolean z13 = z2;
                Set set11 = setEmptySet;
                ServerSelectionDialogKt.PlayerSelectionCard("Seleccionar Idioma", "Se conserva el punto donde vas", $onDismiss, modifier, ComposableLambdaKt.rememberComposableLambda(-176978058, true, (v6, v7, v8) -> {
                    return LanguageSelectionDialog$lambda$0(r6, r7, r8, r9, r10, r11, v6, v7, v8);
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 24630 | (896 & (i7 >> 6)) | (7168 & (i7 >> 6)));
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier7 = modifier;
                boolean z14 = z2;
                Set set12 = setEmptySet;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return LanguageSelectionDialog$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
            return Unit.INSTANCE;
        }
        i3 = i7;
        i4 = 1572864;
        i7 = i3 | i4;
        if (($$default & 128) != 0) {
            if ((iUpdateChangedFlags & User32.WS_CAPTION) == 0) {
                i5 = i7;
                if ((iUpdateChangedFlags & 16777216) == 0) {
                    zChangedInstance = composerStartRestartGroup.changed(setEmptySet);
                } else {
                    zChangedInstance = composerStartRestartGroup.changedInstance(setEmptySet);
                }
                if (zChangedInstance) {
                    i6 = 8388608;
                } else {
                    i6 = 4194304;
                }
            }
            if ((i7 & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i7 & 1)) {
                if (($$default & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (($$default & 64) != 0) {
                    z2 = false;
                }
                if (($$default & 128) != 0) {
                    setEmptySet = SetsKt.emptySet();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-889201318, i7, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.LanguageSelectionDialog (LanguageSelectionDialog.kt:30)");
                }
                boolean z15 = z2;
                Set set13 = setEmptySet;
                ServerSelectionDialogKt.PlayerSelectionCard("Seleccionar Idioma", "Se conserva el punto donde vas", $onDismiss, modifier, ComposableLambdaKt.rememberComposableLambda(-176978058, true, (v6, v7, v8) -> {
                    return LanguageSelectionDialog$lambda$0(r6, r7, r8, r9, r10, r11, v6, v7, v8);
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 24630 | (896 & (i7 >> 6)) | (7168 & (i7 >> 6)));
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier8 = modifier;
                boolean z16 = z2;
                Set set14 = setEmptySet;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return LanguageSelectionDialog$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
            return Unit.INSTANCE;
        }
        i5 = i7;
        i6 = User32.WS_CAPTION;
        i7 = i5 | i6;
        if ((i7 & 4793491) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i7 & 1)) {
            if (($$default & 32) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (($$default & 64) != 0) {
                z2 = false;
            }
            if (($$default & 128) != 0) {
                setEmptySet = SetsKt.emptySet();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-889201318, i7, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.LanguageSelectionDialog (LanguageSelectionDialog.kt:30)");
            }
            boolean z17 = z2;
            Set set15 = setEmptySet;
            ServerSelectionDialogKt.PlayerSelectionCard("Seleccionar Idioma", "Se conserva el punto donde vas", $onDismiss, modifier, ComposableLambdaKt.rememberComposableLambda(-176978058, true, (v6, v7, v8) -> {
                return LanguageSelectionDialog$lambda$0(r6, r7, r8, r9, r10, r11, v6, v7, v8);
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 24630 | (896 & (i7 >> 6)) | (7168 & (i7 >> 6)));
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier9 = modifier;
            boolean z18 = z2;
            Set set16 = setEmptySet;
            scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                return LanguageSelectionDialog$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
            });
        }
        return Unit.INSTANCE;
    }
}
