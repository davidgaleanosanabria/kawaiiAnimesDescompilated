package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.BoltKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.ResolvedServer;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ServerSelectionDialog.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/ServerSelectionDialogKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000T\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a{\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015¢\u0006\u0002\u0010\u0011\u001ae\u0010\u0016\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\nH\u0001b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015¢\u0006\u0002\u0010\u0018\u001ac\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u001c\u0010\u001c\u001a\u0018\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00010\n¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u001eH\u0001b\u0002\b\u0012b\f\b \u0012\b\b!\u0012\u0004\b\b(\"¢\u0006\u0002\u0010\u001f¨\u0006#"}, d2 = {"ServerSelectionDialog", "", "servers", "", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/ResolvedServer;", "currentServer", "cachedServerNames", "", "", "onServerSelected", "Lkotlin/Function1;", "onDismiss", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "focusSelected", "", "(Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/ResolvedServer;Ljava/util/Set;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "PlayerServerOptions", "onSelectServer", "(Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/ResolvedServer;Ljava/util/Set;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "PlayerSelectionCard", "title", "subtitle", "content", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nServerSelectionDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServerSelectionDialog.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/ServerSelectionDialogKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,105:1\n363#2,7:106\n2208#2,2:125\n2210#2:133\n1047#3,6:113\n1047#3,6:119\n1047#3,6:127\n142#4:134\n142#4:135\n142#4:136\n142#4:137\n142#4:169\n142#4:170\n142#4:210\n87#5:138\n85#5,8:139\n87#5:171\n85#5,8:172\n94#5:205\n94#5:209\n81#6,6:147\n88#6,6:162\n81#6,6:180\n88#6,6:195\n96#6:204\n96#6:208\n402#7,9:153\n411#7:168\n402#7,9:186\n411#7,3:201\n412#7,2:206\n*S KotlinDebug\n*F\n+ 1 ServerSelectionDialog.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/ServerSelectionDialogKt\n*L\n56#1:106,7\n61#1:125,2\n61#1:133\n57#1:113,6\n58#1:119,6\n67#1:127,6\n88#1:134\n89#1:135\n90#1:136\n91#1:137\n96#1:169\n97#1:170\n72#1:210\n87#1:138\n87#1:139,8\n95#1:171\n95#1:172,8\n95#1:205\n87#1:209\n87#1:147,6\n87#1:162,6\n95#1:180,6\n95#1:195,6\n95#1:204\n87#1:208\n87#1:153,9\n87#1:168\n95#1:186,9\n95#1:201,3\n87#1:206,2\n*E\n"})
public final class ServerSelectionDialogKt {
    private static final Unit PlayerServerOptions$lambda$4(List $servers, ResolvedServer $currentServer, Set $cachedServerNames, boolean $focusSelected, Function1 $onSelectServer, int $$changed, int $$default, Composer $composer, int $force) {
        PlayerServerOptions($servers, $currentServer, $cachedServerNames, $focusSelected, $onSelectServer, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit PlayerSelectionCard$lambda$1(String $title, String $subtitle, Function0 $onDismiss, Modifier $modifier, Function3 $content, int $$changed, Composer $composer, int $force) {
        PlayerSelectionCard($title, $subtitle, $onDismiss, $modifier, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x013c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0143  */
    /* JADX WARN: Code duplicated, block: B:61:0x014b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0159  */
    /* JADX WARN: Code duplicated, block: B:64:0x015e  */
    /* JADX WARN: Code duplicated, block: B:68:0x016f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0173  */
    /* JADX WARN: Code duplicated, block: B:72:0x0180  */
    /* JADX WARN: Code duplicated, block: B:74:0x0188  */
    /* JADX WARN: Code duplicated, block: B:77:0x0198  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:87:0x0202  */
    /* JADX WARN: Code duplicated, block: B:90:0x021c A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1407875744, startOffset = 1386, endOffset = 1895)
    @Composable
    private static void ServerSelectionDialog(List<ResolvedServer> list, ResolvedServer currentServer, Set<String> set, Function1<? super ResolvedServer, Unit> function1, Function0<Unit> function0, Modifier modifier, boolean focusSelected, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(list, "servers");
        Intrinsics.checkNotNullParameter(set, "cachedServerNames");
        Intrinsics.checkNotNullParameter(function1, "onServerSelected");
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Composer $composer2 = $composer.startRestartGroup(1407875744);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(currentServer) : $composer2.changedInstance(currentServer) ? 32 : 16;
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
                if (($dirty & 599187) != 599186) {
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
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1407875744, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.ServerSelectionDialog (ServerSelectionDialog.kt:40)");
                    }
                    boolean z2 = focusSelected;
                    PlayerSelectionCard("Seleccionar Servidor", "Elige de dónde se reproduce el episodio", function0, modifier, ComposableLambdaKt.rememberComposableLambda(2120099004, true, (v5, v6, v7) -> {
                        return ServerSelectionDialog$lambda$0(r6, r7, r8, r9, r10, v5, v6, v7);
                    }, $composer2, 54), $composer2, 24630 | (896 & ($dirty >> 6)) | (7168 & ($dirty >> 6)));
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier2 = modifier;
                    boolean z3 = focusSelected;
                    scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                        return ServerSelectionDialog$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                    });
                }
            }
            i4 = $dirty;
            i5 = 1572864;
            $dirty = i4 | i5;
            if (($dirty & 599187) != 599186) {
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
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1407875744, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.ServerSelectionDialog (ServerSelectionDialog.kt:40)");
                }
                boolean z4 = focusSelected;
                PlayerSelectionCard("Seleccionar Servidor", "Elige de dónde se reproduce el episodio", function0, modifier, ComposableLambdaKt.rememberComposableLambda(2120099004, true, (v5, v6, v7) -> {
                    return ServerSelectionDialog$lambda$0(r6, r7, r8, r9, r10, v5, v6, v7);
                }, $composer2, 54), $composer2, 24630 | (896 & ($dirty >> 6)) | (7168 & ($dirty >> 6)));
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier3 = modifier;
                boolean z5 = focusSelected;
                scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                    return ServerSelectionDialog$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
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
            if (($dirty & 599187) != 599186) {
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
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1407875744, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.ServerSelectionDialog (ServerSelectionDialog.kt:40)");
                }
                boolean z6 = focusSelected;
                PlayerSelectionCard("Seleccionar Servidor", "Elige de dónde se reproduce el episodio", function0, modifier, ComposableLambdaKt.rememberComposableLambda(2120099004, true, (v5, v6, v7) -> {
                    return ServerSelectionDialog$lambda$0(r6, r7, r8, r9, r10, v5, v6, v7);
                }, $composer2, 54), $composer2, 24630 | (896 & ($dirty >> 6)) | (7168 & ($dirty >> 6)));
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier4 = modifier;
                boolean z7 = focusSelected;
                scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                    return ServerSelectionDialog$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                });
            }
        }
        i4 = $dirty;
        i5 = 1572864;
        $dirty = i4 | i5;
        if (($dirty & 599187) != 599186) {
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
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1407875744, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.ServerSelectionDialog (ServerSelectionDialog.kt:40)");
            }
            boolean z8 = focusSelected;
            PlayerSelectionCard("Seleccionar Servidor", "Elige de dónde se reproduce el episodio", function0, modifier, ComposableLambdaKt.rememberComposableLambda(2120099004, true, (v5, v6, v7) -> {
                return ServerSelectionDialog$lambda$0(r6, r7, r8, r9, r10, v5, v6, v7);
            }, $composer2, 54), $composer2, 24630 | (896 & ($dirty >> 6)) | (7168 & ($dirty >> 6)));
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier5 = modifier;
            boolean z9 = focusSelected;
            scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                return ServerSelectionDialog$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 2120099004, startOffset = 1782, endOffset = 1893)
    @Composable
    private static final Unit ServerSelectionDialog$lambda$0(List $servers, ResolvedServer $currentServer, Set $cachedServerNames, boolean $focusSelected, Function1 $onServerSelected, ColumnScope $this$PlayerSelectionCard, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$PlayerSelectionCard, "$this$PlayerSelectionCard");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2120099004, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.ServerSelectionDialog.<anonymous> (ServerSelectionDialog.kt:42)");
            }
            PlayerServerOptions($servers, $currentServer, $cachedServerNames, $focusSelected, $onServerSelected, $composer, ResolvedServer.$stable << 3, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0257  */
    /* JADX WARN: Code duplicated, block: B:103:0x0262  */
    /* JADX WARN: Code duplicated, block: B:108:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:110:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:113:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:114:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:117:0x0301  */
    /* JADX WARN: Code duplicated, block: B:120:0x0316  */
    /* JADX WARN: Code duplicated, block: B:123:0x0331  */
    /* JADX WARN: Code duplicated, block: B:124:0x0335  */
    /* JADX WARN: Code duplicated, block: B:127:0x0350  */
    /* JADX WARN: Code duplicated, block: B:130:0x035c  */
    /* JADX WARN: Code duplicated, block: B:136:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:139:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:142:0x03e4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:143:0x01b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x01aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:49:0x010c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0112  */
    /* JADX WARN: Code duplicated, block: B:54:0x0126  */
    /* JADX WARN: Code duplicated, block: B:55:0x012a  */
    /* JADX WARN: Code duplicated, block: B:58:0x0137  */
    /* JADX WARN: Code duplicated, block: B:60:0x013e  */
    /* JADX WARN: Code duplicated, block: B:63:0x014a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0152  */
    /* JADX WARN: Code duplicated, block: B:70:0x0184  */
    /* JADX WARN: Code duplicated, block: B:72:0x019c  */
    /* JADX WARN: Code duplicated, block: B:73:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:77:0x01af A[LOOP:0: B:68:0x017a->B:77:0x01af, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:81:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:82:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:85:0x0208  */
    /* JADX WARN: Code duplicated, block: B:86:0x020c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0220  */
    /* JADX WARN: Code duplicated, block: B:90:0x0224  */
    /* JADX WARN: Code duplicated, block: B:93:0x022e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0241  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 101047808, startOffset = 1918, endOffset = 3294)
    @Composable
    public static final void PlayerServerOptions(List<ResolvedServer> list, ResolvedServer currentServer, Set<String> set, boolean focusSelected, Function1<? super ResolvedServer, Unit> function1, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        long accent;
        int index$iv;
        Iterator<ResolvedServer> it;
        int i6;
        Object objRememberedValue;
        Object obj;
        FocusRequester focus;
        Boolean boolValueOf;
        Integer numValueOf;
        boolean z2;
        Object it$iv;
        boolean z3;
        boolean z4;
        boolean invalid$iv;
        Object obj2;
        int index$iv2;
        int index;
        ResolvedServer server;
        String serverName;
        long j;
        Modifier modifierFocusRequester;
        Boolean boolValueOf2;
        boolean z5;
        boolean z6;
        boolean invalid$iv2;
        Object obj3;
        String serverName2;
        String serverName3;
        int i7;
        Intrinsics.checkNotNullParameter(list, "servers");
        Intrinsics.checkNotNullParameter(function1, "onSelectServer");
        Composer $composer2 = $composer.startRestartGroup(101047808);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(currentServer) : $composer2.changedInstance(currentServer) ? 32 : 16;
        }
        if ((i & 4) == 0) {
            if (($changed & 384) == 0) {
                i2 = $dirty;
                i3 = ($changed & 512) == 0 ? $composer2.changed(set) : $composer2.changedInstance(set) ? 256 : 128;
            }
            if ((i & 8) != 0) {
                if (($changed & 3072) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(focusSelected)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                }
                if (($changed & 24576) == 0) {
                    int i8 = $dirty;
                    if ($composer2.changedInstance(function1)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    $dirty = i8 | i7;
                }
                if (($dirty & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 4) != 0) {
                        set = SetsKt.emptySet();
                    }
                    if ((i & 8) != 0) {
                        focusSelected = false;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(101047808, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerServerOptions (ServerSelectionDialog.kt:53)");
                    }
                    accent = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU();
                    index$iv = 0;
                    it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            serverName2 = it.next().getServerName();
                            if (currentServer != null) {
                                serverName3 = currentServer.getServerName();
                            } else {
                                serverName3 = null;
                            }
                            if (Intrinsics.areEqual(serverName2, serverName3)) {
                                i6 = index$iv;
                                break;
                            }
                            index$iv++;
                        } else {
                            i6 = -1;
                            break;
                        }
                    }
                    int initial = RangesKt.coerceAtLeast(i6, 0);
                    objRememberedValue = $composer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        Object value$iv = new FocusRequester();
                        $composer2.updateRememberedValue(value$iv);
                        obj = value$iv;
                    } else {
                        obj = objRememberedValue;
                    }
                    focus = (FocusRequester) obj;
                    boolValueOf = Boolean.valueOf(focusSelected);
                    numValueOf = Integer.valueOf(initial);
                    if (list.isEmpty()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    it$iv = Boolean.valueOf(z2);
                    if (($dirty & 7168) == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changedInstance(list))) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv = z3 | z4;
                    Object it$iv2 = $composer2.rememberedValue();
                    if (!invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv2 = (Function2) new ServerSelectionDialogKt$PlayerServerOptions$1$1(focusSelected, list, focus, null);
                        boolValueOf = boolValueOf;
                        numValueOf = numValueOf;
                        it$iv = it$iv;
                        $composer2.updateRememberedValue(value$iv2);
                        obj2 = value$iv2;
                    } else {
                        obj2 = it$iv2;
                    }
                    EffectsKt.LaunchedEffect(boolValueOf, numValueOf, it$iv, (Function2) obj2, $composer2, 14 & ($dirty >> 9));
                    List<ResolvedServer> $this$forEachIndexed$iv = list;
                    index$iv2 = 0;
                    for (Object item$iv : $this$forEachIndexed$iv) {
                        index = index$iv2;
                        index$iv2++;
                        if (index < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        server = (ResolvedServer) item$iv;
                        String serverName4 = server.getServerName();
                        if (currentServer != null) {
                            serverName = currentServer.getServerName();
                        } else {
                            serverName = null;
                        }
                        boolean selected = Intrinsics.areEqual(serverName4, serverName);
                        j = accent;
                        if (focusSelected || index != initial) {
                            modifierFocusRequester = Modifier.Companion;
                        } else {
                            modifierFocusRequester = FocusRequesterModifierKt.focusRequester(Modifier.Companion, focus);
                        }
                        boolValueOf2 = Boolean.valueOf(selected);
                        z5 = false;
                        if (($dirty & 57344) == 16384) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        invalid$iv2 = z6 | $composer2.changedInstance(server);
                        Object it$iv3 = $composer2.rememberedValue();
                        if (!invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                            Object value$iv3 = () -> {
                                return PlayerServerOptions$lambda$3$0$0(r0, r1);
                            };
                            j = j;
                            modifierFocusRequester = modifierFocusRequester;
                            boolValueOf2 = boolValueOf2;
                            z5 = false;
                            $composer2.updateRememberedValue(value$iv3);
                            obj3 = value$iv3;
                        } else {
                            obj3 = it$iv3;
                        }
                        Set<String> set2 = set;
                        PlayerPanelStyleKt.m1514PlayerPanelRowZPw9REg(j, modifierFocusRequester, boolValueOf2, z5, (Function0) obj3, ComposableLambdaKt.rememberComposableLambda(-1649887341, true, (v4, v5, v6) -> {
                            return PlayerServerOptions$lambda$3$1(r7, r8, r9, r10, v4, v5, v6);
                        }, $composer2, 54), $composer2, 196608, 8);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Set<String> set3 = set;
                    boolean z7 = focusSelected;
                    scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                        return PlayerServerOptions$lambda$4(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                    });
                }
            }
            i4 = $dirty;
            i5 = 3072;
            $dirty = i4 | i5;
            if (($changed & 24576) == 0) {
                int i9 = $dirty;
                if ($composer2.changedInstance(function1)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                $dirty = i9 | i7;
            }
            if (($dirty & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 4) != 0) {
                    set = SetsKt.emptySet();
                }
                if ((i & 8) != 0) {
                    focusSelected = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(101047808, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerServerOptions (ServerSelectionDialog.kt:53)");
                }
                accent = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU();
                index$iv = 0;
                it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        serverName2 = it.next().getServerName();
                        if (currentServer != null) {
                            serverName3 = currentServer.getServerName();
                        } else {
                            serverName3 = null;
                        }
                        if (Intrinsics.areEqual(serverName2, serverName3)) {
                            i6 = index$iv;
                            break;
                        }
                        index$iv++;
                    } else {
                        i6 = -1;
                        break;
                    }
                }
                int initial2 = RangesKt.coerceAtLeast(i6, 0);
                objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object value$iv4 = new FocusRequester();
                    $composer2.updateRememberedValue(value$iv4);
                    obj = value$iv4;
                } else {
                    obj = objRememberedValue;
                }
                focus = (FocusRequester) obj;
                boolValueOf = Boolean.valueOf(focusSelected);
                numValueOf = Integer.valueOf(initial2);
                if (list.isEmpty()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                it$iv = Boolean.valueOf(z2);
                if (($dirty & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (($dirty & 14) != 4) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                invalid$iv = z3 | z4;
                Object it$iv4 = $composer2.rememberedValue();
                if (!invalid$iv) {
                    Object value$iv5 = (Function2) new ServerSelectionDialogKt$PlayerServerOptions$1$1(focusSelected, list, focus, null);
                    boolValueOf = boolValueOf;
                    numValueOf = numValueOf;
                    it$iv = it$iv;
                    $composer2.updateRememberedValue(value$iv5);
                    obj2 = value$iv5;
                } else {
                    Object value$iv6 = (Function2) new ServerSelectionDialogKt$PlayerServerOptions$1$1(focusSelected, list, focus, null);
                    boolValueOf = boolValueOf;
                    numValueOf = numValueOf;
                    it$iv = it$iv;
                    $composer2.updateRememberedValue(value$iv6);
                    obj2 = value$iv6;
                }
                EffectsKt.LaunchedEffect(boolValueOf, numValueOf, it$iv, (Function2) obj2, $composer2, 14 & ($dirty >> 9));
                List<ResolvedServer> $this$forEachIndexed$iv2 = list;
                index$iv2 = 0;
                while (r0.hasNext()) {
                    index = index$iv2;
                    index$iv2++;
                    if (index < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    server = (ResolvedServer) item$iv;
                    String serverName5 = server.getServerName();
                    if (currentServer != null) {
                        serverName = currentServer.getServerName();
                    } else {
                        serverName = null;
                    }
                    boolean selected2 = Intrinsics.areEqual(serverName5, serverName);
                    j = accent;
                    if (focusSelected) {
                        modifierFocusRequester = Modifier.Companion;
                    } else {
                        modifierFocusRequester = Modifier.Companion;
                    }
                    boolValueOf2 = Boolean.valueOf(selected2);
                    z5 = false;
                    if (($dirty & 57344) == 16384) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    invalid$iv2 = z6 | $composer2.changedInstance(server);
                    Object it$iv5 = $composer2.rememberedValue();
                    if (!invalid$iv2) {
                        Object value$iv7 = () -> {
                            return PlayerServerOptions$lambda$3$0$0(r0, r1);
                        };
                        j = j;
                        modifierFocusRequester = modifierFocusRequester;
                        boolValueOf2 = boolValueOf2;
                        z5 = false;
                        $composer2.updateRememberedValue(value$iv7);
                        obj3 = value$iv7;
                    } else {
                        Object value$iv8 = () -> {
                            return PlayerServerOptions$lambda$3$0$0(r0, r1);
                        };
                        j = j;
                        modifierFocusRequester = modifierFocusRequester;
                        boolValueOf2 = boolValueOf2;
                        z5 = false;
                        $composer2.updateRememberedValue(value$iv8);
                        obj3 = value$iv8;
                    }
                    Set<String> set4 = set;
                    PlayerPanelStyleKt.m1514PlayerPanelRowZPw9REg(j, modifierFocusRequester, boolValueOf2, z5, (Function0) obj3, ComposableLambdaKt.rememberComposableLambda(-1649887341, true, (v4, v5, v6) -> {
                        return PlayerServerOptions$lambda$3$1(r7, r8, r9, r10, v4, v5, v6);
                    }, $composer2, 54), $composer2, 196608, 8);
                }
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Set<String> set5 = set;
                boolean z8 = focusSelected;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return PlayerServerOptions$lambda$4(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
        }
        i2 = $dirty;
        i3 = 384;
        $dirty = i2 | i3;
        if ((i & 8) != 0) {
            if (($changed & 3072) == 0) {
                i4 = $dirty;
                if ($composer2.changed(focusSelected)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
            }
            if (($changed & 24576) == 0) {
                int i10 = $dirty;
                if ($composer2.changedInstance(function1)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                $dirty = i10 | i7;
            }
            if (($dirty & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 4) != 0) {
                    set = SetsKt.emptySet();
                }
                if ((i & 8) != 0) {
                    focusSelected = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(101047808, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerServerOptions (ServerSelectionDialog.kt:53)");
                }
                accent = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU();
                index$iv = 0;
                it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        serverName2 = it.next().getServerName();
                        if (currentServer != null) {
                            serverName3 = currentServer.getServerName();
                        } else {
                            serverName3 = null;
                        }
                        if (Intrinsics.areEqual(serverName2, serverName3)) {
                            i6 = index$iv;
                            break;
                        }
                        index$iv++;
                    } else {
                        i6 = -1;
                        break;
                    }
                }
                int initial3 = RangesKt.coerceAtLeast(i6, 0);
                objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object value$iv9 = new FocusRequester();
                    $composer2.updateRememberedValue(value$iv9);
                    obj = value$iv9;
                } else {
                    obj = objRememberedValue;
                }
                focus = (FocusRequester) obj;
                boolValueOf = Boolean.valueOf(focusSelected);
                numValueOf = Integer.valueOf(initial3);
                if (list.isEmpty()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                it$iv = Boolean.valueOf(z2);
                if (($dirty & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (($dirty & 14) != 4) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                invalid$iv = z3 | z4;
                Object it$iv6 = $composer2.rememberedValue();
                if (!invalid$iv) {
                    Object value$iv10 = (Function2) new ServerSelectionDialogKt$PlayerServerOptions$1$1(focusSelected, list, focus, null);
                    boolValueOf = boolValueOf;
                    numValueOf = numValueOf;
                    it$iv = it$iv;
                    $composer2.updateRememberedValue(value$iv10);
                    obj2 = value$iv10;
                } else {
                    Object value$iv11 = (Function2) new ServerSelectionDialogKt$PlayerServerOptions$1$1(focusSelected, list, focus, null);
                    boolValueOf = boolValueOf;
                    numValueOf = numValueOf;
                    it$iv = it$iv;
                    $composer2.updateRememberedValue(value$iv11);
                    obj2 = value$iv11;
                }
                EffectsKt.LaunchedEffect(boolValueOf, numValueOf, it$iv, (Function2) obj2, $composer2, 14 & ($dirty >> 9));
                List<ResolvedServer> $this$forEachIndexed$iv3 = list;
                index$iv2 = 0;
                while (r0.hasNext()) {
                    index = index$iv2;
                    index$iv2++;
                    if (index < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    server = (ResolvedServer) item$iv;
                    String serverName6 = server.getServerName();
                    if (currentServer != null) {
                        serverName = currentServer.getServerName();
                    } else {
                        serverName = null;
                    }
                    boolean selected3 = Intrinsics.areEqual(serverName6, serverName);
                    j = accent;
                    if (focusSelected) {
                        modifierFocusRequester = Modifier.Companion;
                    } else {
                        modifierFocusRequester = Modifier.Companion;
                    }
                    boolValueOf2 = Boolean.valueOf(selected3);
                    z5 = false;
                    if (($dirty & 57344) == 16384) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    invalid$iv2 = z6 | $composer2.changedInstance(server);
                    Object it$iv7 = $composer2.rememberedValue();
                    if (!invalid$iv2) {
                        Object value$iv12 = () -> {
                            return PlayerServerOptions$lambda$3$0$0(r0, r1);
                        };
                        j = j;
                        modifierFocusRequester = modifierFocusRequester;
                        boolValueOf2 = boolValueOf2;
                        z5 = false;
                        $composer2.updateRememberedValue(value$iv12);
                        obj3 = value$iv12;
                    } else {
                        Object value$iv13 = () -> {
                            return PlayerServerOptions$lambda$3$0$0(r0, r1);
                        };
                        j = j;
                        modifierFocusRequester = modifierFocusRequester;
                        boolValueOf2 = boolValueOf2;
                        z5 = false;
                        $composer2.updateRememberedValue(value$iv13);
                        obj3 = value$iv13;
                    }
                    Set<String> set6 = set;
                    PlayerPanelStyleKt.m1514PlayerPanelRowZPw9REg(j, modifierFocusRequester, boolValueOf2, z5, (Function0) obj3, ComposableLambdaKt.rememberComposableLambda(-1649887341, true, (v4, v5, v6) -> {
                        return PlayerServerOptions$lambda$3$1(r7, r8, r9, r10, v4, v5, v6);
                    }, $composer2, 54), $composer2, 196608, 8);
                }
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Set<String> set7 = set;
                boolean z9 = focusSelected;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return PlayerServerOptions$lambda$4(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
        }
        i4 = $dirty;
        i5 = 3072;
        $dirty = i4 | i5;
        if (($changed & 24576) == 0) {
            int i11 = $dirty;
            if ($composer2.changedInstance(function1)) {
                i7 = 16384;
            } else {
                i7 = 8192;
            }
            $dirty = i11 | i7;
        }
        if (($dirty & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 4) != 0) {
                set = SetsKt.emptySet();
            }
            if ((i & 8) != 0) {
                focusSelected = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(101047808, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerServerOptions (ServerSelectionDialog.kt:53)");
            }
            accent = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU();
            index$iv = 0;
            it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    serverName2 = it.next().getServerName();
                    if (currentServer != null) {
                        serverName3 = currentServer.getServerName();
                    } else {
                        serverName3 = null;
                    }
                    if (Intrinsics.areEqual(serverName2, serverName3)) {
                        i6 = index$iv;
                        break;
                    }
                    index$iv++;
                } else {
                    i6 = -1;
                    break;
                }
            }
            int initial4 = RangesKt.coerceAtLeast(i6, 0);
            objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv14 = new FocusRequester();
                $composer2.updateRememberedValue(value$iv14);
                obj = value$iv14;
            } else {
                obj = objRememberedValue;
            }
            focus = (FocusRequester) obj;
            boolValueOf = Boolean.valueOf(focusSelected);
            numValueOf = Integer.valueOf(initial4);
            if (list.isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            it$iv = Boolean.valueOf(z2);
            if (($dirty & 7168) == 2048) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (($dirty & 14) != 4) {
                z4 = true;
            } else {
                z4 = true;
            }
            invalid$iv = z3 | z4;
            Object it$iv8 = $composer2.rememberedValue();
            if (!invalid$iv) {
                Object value$iv15 = (Function2) new ServerSelectionDialogKt$PlayerServerOptions$1$1(focusSelected, list, focus, null);
                boolValueOf = boolValueOf;
                numValueOf = numValueOf;
                it$iv = it$iv;
                $composer2.updateRememberedValue(value$iv15);
                obj2 = value$iv15;
            } else {
                Object value$iv16 = (Function2) new ServerSelectionDialogKt$PlayerServerOptions$1$1(focusSelected, list, focus, null);
                boolValueOf = boolValueOf;
                numValueOf = numValueOf;
                it$iv = it$iv;
                $composer2.updateRememberedValue(value$iv16);
                obj2 = value$iv16;
            }
            EffectsKt.LaunchedEffect(boolValueOf, numValueOf, it$iv, (Function2) obj2, $composer2, 14 & ($dirty >> 9));
            List<ResolvedServer> $this$forEachIndexed$iv4 = list;
            index$iv2 = 0;
            while (r0.hasNext()) {
                index = index$iv2;
                index$iv2++;
                if (index < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                server = (ResolvedServer) item$iv;
                String serverName7 = server.getServerName();
                if (currentServer != null) {
                    serverName = currentServer.getServerName();
                } else {
                    serverName = null;
                }
                boolean selected4 = Intrinsics.areEqual(serverName7, serverName);
                j = accent;
                if (focusSelected) {
                    modifierFocusRequester = Modifier.Companion;
                } else {
                    modifierFocusRequester = Modifier.Companion;
                }
                boolValueOf2 = Boolean.valueOf(selected4);
                z5 = false;
                if (($dirty & 57344) == 16384) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                invalid$iv2 = z6 | $composer2.changedInstance(server);
                Object it$iv9 = $composer2.rememberedValue();
                if (!invalid$iv2) {
                    Object value$iv17 = () -> {
                        return PlayerServerOptions$lambda$3$0$0(r0, r1);
                    };
                    j = j;
                    modifierFocusRequester = modifierFocusRequester;
                    boolValueOf2 = boolValueOf2;
                    z5 = false;
                    $composer2.updateRememberedValue(value$iv17);
                    obj3 = value$iv17;
                } else {
                    Object value$iv18 = () -> {
                        return PlayerServerOptions$lambda$3$0$0(r0, r1);
                    };
                    j = j;
                    modifierFocusRequester = modifierFocusRequester;
                    boolValueOf2 = boolValueOf2;
                    z5 = false;
                    $composer2.updateRememberedValue(value$iv18);
                    obj3 = value$iv18;
                }
                Set<String> set8 = set;
                PlayerPanelStyleKt.m1514PlayerPanelRowZPw9REg(j, modifierFocusRequester, boolValueOf2, z5, (Function0) obj3, ComposableLambdaKt.rememberComposableLambda(-1649887341, true, (v4, v5, v6) -> {
                    return PlayerServerOptions$lambda$3$1(r7, r8, r9, r10, v4, v5, v6);
                }, $composer2, 54), $composer2, 196608, 8);
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Set<String> set9 = set;
            boolean z10 = focusSelected;
            scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                return PlayerServerOptions$lambda$4(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
    }

    private static final Unit PlayerServerOptions$lambda$3$0$0(Function1 $onSelectServer, ResolvedServer $server) {
        $onSelectServer.invoke($server);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1678162201, startOffset = 2887, endOffset = 2964)
    @Composable
    private static final Unit PlayerServerOptions$lambda$3$1$0(ResolvedServer $server, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1678162201, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerServerOptions.<anonymous>.<anonymous>.<anonymous> (ServerSelectionDialog.kt:68)");
            }
            String upperCase = StringsKt.take($server.getServerName(), 1).toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            TextKt.Text-Nvy7gAk(upperCase, (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1572864, 0, 262078);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1649887341, startOffset = 2855, endOffset = 3286)
    @Composable
    private static final Unit PlayerServerOptions$lambda$3$1(long $accent, ResolvedServer $server, Set $cachedServerNames, boolean $selected, RowScope $this$PlayerPanelRow, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$PlayerPanelRow, "$this$PlayerPanelRow");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed($this$PlayerPanelRow) ? 4 : 2;
        }
        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1649887341, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerServerOptions.<anonymous>.<anonymous> (ServerSelectionDialog.kt:68)");
            }
            PlayerPanelStyleKt.m1515PanelTileIv8Zu3U($accent, ComposableLambdaKt.rememberComposableLambda(1678162201, true, (v1, v2) -> {
                return PlayerServerOptions$lambda$3$1$0(r3, v1, v2);
            }, $composer, 54), $composer, 48);
            PlayerPanelStyleKt.PanelRowText($server.getServerName(), null, RowScope.weight$default($this$PlayerPanelRow, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer, 0, 2);
            if ($cachedServerNames.contains($server.getServerName())) {
                $composer.startReplaceGroup(-187796397);
                IconKt.Icon-ww6aTOc(BoltKt.getBolt(Icons.Rounded.INSTANCE), "Servidor preparado", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(19.0f)), PlayerPanelStyleKt.getPlayerPanelGold(), $composer, 432, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-187677233);
                $composer.endReplaceGroup();
            }
            if ($selected) {
                $composer.startReplaceGroup(-698789873);
                PlayerPanelStyleKt.m1516PanelBadgeRPmYEkk("En uso", $accent, $composer, 6);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-187622673);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @FunctionKeyMeta(key = 1265724838, startOffset = 3317, endOffset = 4249)
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    public static final void PlayerSelectionCard(String title, String subtitle, Function0<Unit> function0, Modifier modifier, Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(function3, "content");
        Composer $composer2 = $composer.startRestartGroup(1265724838);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(subtitle) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(modifier) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 16384 : 8192;
        }
        if (!$composer2.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1265724838, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerSelectionCard (ServerSelectionDialog.kt:85)");
            }
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(PlayerPanelStyleKt.playerPanelStyle(SizeKt.fillMaxWidth$default(SizeKt.widthIn-VpY3zN4$default(PaddingKt.padding-VpY3zN4(modifier, Dp.constructor-impl(20.0f), Dp.constructor-impl(12.0f)), 0.0f, Dp.constructor-impl(470.0f), 1, (Object) null), 0.0f, 1, (Object) null)), Dp.constructor-impl(20.0f));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 6);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            ColumnScope $this$PlayerSelectionCard_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(title, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(22), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & $dirty), 0, 262058);
            TextKt.Text-Nvy7gAk(subtitle, (Modifier) null, PlayerPanelStyleKt.getPlayerPanelMuted(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24576 | (14 & ($dirty >> 3)), 0, 262122);
            Modifier modifier$iv2 = ScrollKt.verticalScroll$default(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(340.0f), 1, (Object) null), ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            int $changed$iv = 48 | (7168 & ($dirty >> 3));
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, (14 & ($changed$iv >> 3)) | (112 & ($changed$iv >> 3)));
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            function3.invoke(ColumnScopeInstance.INSTANCE, $composer2, Integer.valueOf(6 | (112 & ($changed$iv >> 6))));
            $composer2.endNode();
            Modifier modifierAlign = $this$PlayerSelectionCard_u24lambda_u240.align(Modifier.Companion, Alignment.Companion.getEnd());
            ComposableSingletons$ServerSelectionDialogKt composableSingletons$ServerSelectionDialogKt = ComposableSingletons$ServerSelectionDialogKt.INSTANCE;
            ButtonKt.TextButton(function0, modifierAlign, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ServerSelectionDialogKt.lambda$908856729, $composer2, 805306368 | (14 & ($dirty >> 6)), 508);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return PlayerSelectionCard$lambda$1(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0161  */
    /* JADX WARN: Code duplicated, block: B:59:0x0168  */
    /* JADX WARN: Code duplicated, block: B:61:0x0170  */
    /* JADX WARN: Code duplicated, block: B:63:0x017e  */
    /* JADX WARN: Code duplicated, block: B:64:0x0183  */
    /* JADX WARN: Code duplicated, block: B:68:0x0194  */
    /* JADX WARN: Code duplicated, block: B:69:0x0198  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:77:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:84:0x0215  */
    /* JADX WARN: Code duplicated, block: B:87:0x0227  */
    private static final Unit ServerSelectionDialog$lambda$1(List $servers, ResolvedServer $currentServer, Set $cachedServerNames, Function1 $onServerSelected, Function0 $onDismiss, Modifier $modifier, boolean $focusSelected, int $$changed, int $$default, Composer $composer, int $force) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int iUpdateChangedFlags = RecomposeScopeImplKt.updateChangedFlags($$changed | 1);
        boolean z2 = $focusSelected;
        Modifier modifier = $modifier;
        Intrinsics.checkNotNullParameter($servers, "servers");
        Intrinsics.checkNotNullParameter($cachedServerNames, "cachedServerNames");
        Intrinsics.checkNotNullParameter($onServerSelected, "onServerSelected");
        Intrinsics.checkNotNullParameter($onDismiss, "onDismiss");
        Composer composerStartRestartGroup = $composer.startRestartGroup(1407875744);
        int i5 = iUpdateChangedFlags;
        if ((iUpdateChangedFlags & 6) == 0) {
            i5 |= (iUpdateChangedFlags & 8) == 0 ? composerStartRestartGroup.changed($servers) : composerStartRestartGroup.changedInstance($servers) ? 4 : 2;
        }
        if ((iUpdateChangedFlags & 48) == 0) {
            i5 |= (iUpdateChangedFlags & 64) == 0 ? composerStartRestartGroup.changed($currentServer) : composerStartRestartGroup.changedInstance($currentServer) ? 32 : 16;
        }
        if ((iUpdateChangedFlags & 384) == 0) {
            i5 |= (iUpdateChangedFlags & 512) == 0 ? composerStartRestartGroup.changed($cachedServerNames) : composerStartRestartGroup.changedInstance($cachedServerNames) ? 256 : 128;
        }
        if ((iUpdateChangedFlags & 3072) == 0) {
            i5 |= composerStartRestartGroup.changedInstance($onServerSelected) ? 2048 : 1024;
        }
        if ((iUpdateChangedFlags & 24576) == 0) {
            i5 |= composerStartRestartGroup.changedInstance($onDismiss) ? 16384 : 8192;
        }
        if (($$default & 32) == 0) {
            if ((iUpdateChangedFlags & 196608) == 0) {
                i = i5;
                i2 = composerStartRestartGroup.changed(modifier) ? 131072 : 65536;
            }
            if (($$default & 64) != 0) {
                if ((iUpdateChangedFlags & 1572864) == 0) {
                    i3 = i5;
                    if (composerStartRestartGroup.changed(z2)) {
                        i4 = 1048576;
                    } else {
                        i4 = 524288;
                    }
                }
                if ((i5 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i5 & 1)) {
                    if (($$default & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if (($$default & 64) != 0) {
                        z2 = false;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1407875744, i5, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.ServerSelectionDialog (ServerSelectionDialog.kt:40)");
                    }
                    boolean z3 = z2;
                    PlayerSelectionCard("Seleccionar Servidor", "Elige de dónde se reproduce el episodio", $onDismiss, modifier, ComposableLambdaKt.rememberComposableLambda(2120099004, true, (v5, v6, v7) -> {
                        return ServerSelectionDialog$lambda$0(r6, r7, r8, r9, r10, v5, v6, v7);
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 24630 | (896 & (i5 >> 6)) | (7168 & (i5 >> 6)));
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier2 = modifier;
                    boolean z4 = z2;
                    scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                        return ServerSelectionDialog$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                    });
                }
                return Unit.INSTANCE;
            }
            i3 = i5;
            i4 = 1572864;
            i5 = i3 | i4;
            if ((i5 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i5 & 1)) {
                if (($$default & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (($$default & 64) != 0) {
                    z2 = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1407875744, i5, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.ServerSelectionDialog (ServerSelectionDialog.kt:40)");
                }
                boolean z5 = z2;
                PlayerSelectionCard("Seleccionar Servidor", "Elige de dónde se reproduce el episodio", $onDismiss, modifier, ComposableLambdaKt.rememberComposableLambda(2120099004, true, (v5, v6, v7) -> {
                    return ServerSelectionDialog$lambda$0(r6, r7, r8, r9, r10, v5, v6, v7);
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 24630 | (896 & (i5 >> 6)) | (7168 & (i5 >> 6)));
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier3 = modifier;
                boolean z6 = z2;
                scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                    return ServerSelectionDialog$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                });
            }
            return Unit.INSTANCE;
        }
        i = i5;
        i2 = 196608;
        i5 = i | i2;
        if (($$default & 64) != 0) {
            if ((iUpdateChangedFlags & 1572864) == 0) {
                i3 = i5;
                if (composerStartRestartGroup.changed(z2)) {
                    i4 = 1048576;
                } else {
                    i4 = 524288;
                }
            }
            if ((i5 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i5 & 1)) {
                if (($$default & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (($$default & 64) != 0) {
                    z2 = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1407875744, i5, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.ServerSelectionDialog (ServerSelectionDialog.kt:40)");
                }
                boolean z7 = z2;
                PlayerSelectionCard("Seleccionar Servidor", "Elige de dónde se reproduce el episodio", $onDismiss, modifier, ComposableLambdaKt.rememberComposableLambda(2120099004, true, (v5, v6, v7) -> {
                    return ServerSelectionDialog$lambda$0(r6, r7, r8, r9, r10, v5, v6, v7);
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 24630 | (896 & (i5 >> 6)) | (7168 & (i5 >> 6)));
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier4 = modifier;
                boolean z8 = z2;
                scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                    return ServerSelectionDialog$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                });
            }
            return Unit.INSTANCE;
        }
        i3 = i5;
        i4 = 1572864;
        i5 = i3 | i4;
        if ((i5 & 599187) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i5 & 1)) {
            if (($$default & 32) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (($$default & 64) != 0) {
                z2 = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1407875744, i5, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.ServerSelectionDialog (ServerSelectionDialog.kt:40)");
            }
            boolean z9 = z2;
            PlayerSelectionCard("Seleccionar Servidor", "Elige de dónde se reproduce el episodio", $onDismiss, modifier, ComposableLambdaKt.rememberComposableLambda(2120099004, true, (v5, v6, v7) -> {
                return ServerSelectionDialog$lambda$0(r6, r7, r8, r9, r10, v5, v6, v7);
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 24630 | (896 & (i5 >> 6)) | (7168 & (i5 >> 6)));
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier5 = modifier;
            boolean z10 = z2;
            scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                return ServerSelectionDialog$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
            });
        }
        return Unit.INSTANCE;
    }
}
