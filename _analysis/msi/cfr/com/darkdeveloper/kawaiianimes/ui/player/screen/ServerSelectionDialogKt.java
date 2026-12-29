/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.ScrollKt
 *  androidx.compose.foundation.ScrollState
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.rounded.BoltKt
 *  androidx.compose.material3.ButtonKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableInferredTarget
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.focus.FocusRequester
 *  androidx.compose.ui.focus.FocusRequesterModifierKt
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.CoroutineScope
 */
package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.BoltKt;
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
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.player.screen.ComposableSingletons$ServerSelectionDialogKt;
import com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerPanelStyleKt;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.ResolvedServer;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000T\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a{\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u00a2\u0006\u0002\u0010\u0011\u001ae\u0010\u0016\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\nH\u0001b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u00a2\u0006\u0002\u0010\u0018\u001ac\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u001c\u0010\u001c\u001a\u0018\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00010\n\u00a2\u0006\u0002\b\u0012\u00a2\u0006\u0002\b\u001eH\u0001b\u0002\b\u0012b\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u00a2\u0006\u0002\u0010\u001f\u00a8\u0006#"}, d2={"ServerSelectionDialog", "", "servers", "", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/ResolvedServer;", "currentServer", "cachedServerNames", "", "", "onServerSelected", "Lkotlin/Function1;", "onDismiss", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "focusSelected", "", "(Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/ResolvedServer;Ljava/util/Set;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "PlayerServerOptions", "onSelectServer", "(Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/ResolvedServer;Ljava/util/Set;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "PlayerSelectionCard", "title", "subtitle", "content", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nServerSelectionDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServerSelectionDialog.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/ServerSelectionDialogKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,105:1\n363#2,7:106\n2208#2,2:125\n2210#2:133\n1047#3,6:113\n1047#3,6:119\n1047#3,6:127\n142#4:134\n142#4:135\n142#4:136\n142#4:137\n142#4:169\n142#4:170\n142#4:210\n87#5:138\n85#5,8:139\n87#5:171\n85#5,8:172\n94#5:205\n94#5:209\n81#6,6:147\n88#6,6:162\n81#6,6:180\n88#6,6:195\n96#6:204\n96#6:208\n402#7,9:153\n411#7:168\n402#7,9:186\n411#7,3:201\n412#7,2:206\n*S KotlinDebug\n*F\n+ 1 ServerSelectionDialog.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/ServerSelectionDialogKt\n*L\n56#1:106,7\n61#1:125,2\n61#1:133\n57#1:113,6\n58#1:119,6\n67#1:127,6\n88#1:134\n89#1:135\n90#1:136\n91#1:137\n96#1:169\n97#1:170\n72#1:210\n87#1:138\n87#1:139,8\n95#1:171\n95#1:172,8\n95#1:205\n87#1:209\n87#1:147,6\n87#1:162,6\n95#1:180,6\n95#1:195,6\n95#1:204\n87#1:208\n87#1:153,9\n87#1:168\n95#1:186,9\n95#1:201,3\n87#1:206,2\n*E\n"})
public final class ServerSelectionDialogKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1407875744, startOffset=1386, endOffset=1895)
    private static void ServerSelectionDialog(List<ResolvedServer> servers, ResolvedServer currentServer, Set<String> cachedServerNames, Function1<? super ResolvedServer, Unit> onServerSelected, Function0<Unit> onDismiss, Modifier modifier, boolean focusSelected, Composer $composer, int $changed, int n) {
        int $dirty;
        block25: {
            int n2;
            int n3;
            block24: {
                block23: {
                    block22: {
                        int n4;
                        int n5;
                        block21: {
                            block20: {
                                Intrinsics.checkNotNullParameter(servers, (String)"servers");
                                Intrinsics.checkNotNullParameter(cachedServerNames, (String)"cachedServerNames");
                                Intrinsics.checkNotNullParameter(onServerSelected, (String)"onServerSelected");
                                Intrinsics.checkNotNullParameter(onDismiss, (String)"onDismiss");
                                $composer = $composer.startRestartGroup(1407875744);
                                $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    $dirty |= (($changed & 8) == 0 ? $composer.changed(servers) : $composer.changedInstance(servers)) ? 4 : 2;
                                }
                                if (($changed & 0x30) == 0) {
                                    $dirty |= (($changed & 0x40) == 0 ? $composer.changed((Object)currentServer) : $composer.changedInstance((Object)currentServer)) ? 32 : 16;
                                }
                                if (($changed & 0x180) == 0) {
                                    $dirty |= (($changed & 0x200) == 0 ? $composer.changed(cachedServerNames) : $composer.changedInstance(cachedServerNames)) ? 256 : 128;
                                }
                                if (($changed & 0xC00) == 0) {
                                    $dirty |= $composer.changedInstance(onServerSelected) ? 2048 : 1024;
                                }
                                if (($changed & 0x6000) == 0) {
                                    $dirty |= $composer.changedInstance(onDismiss) ? 16384 : 8192;
                                }
                                if ((n & 0x20) == 0) break block20;
                                n5 = $dirty;
                                n4 = 196608;
                                break block21;
                            }
                            if (($changed & 0x30000) != 0) break block22;
                            n5 = $dirty;
                            n4 = $composer.changed((Object)modifier) ? 131072 : 65536;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 0x40) == 0) break block23;
                    n3 = $dirty;
                    n2 = 0x180000;
                    break block24;
                }
                if (($changed & 0x180000) != 0) break block25;
                n3 = $dirty;
                n2 = $composer.changed(focusSelected) ? 0x100000 : 524288;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x92493) != 599186, $dirty & 1)) {
            if ((n & 0x20) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if ((n & 0x40) != 0) {
                focusSelected = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1407875744, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.ServerSelectionDialog (ServerSelectionDialog.kt:40)");
            }
            ServerSelectionDialogKt.PlayerSelectionCard("Seleccionar Servidor", "Elige de d\u00f3nde se reproduce el episodio", onDismiss, modifier, (Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit>)((Function3)ComposableLambdaKt.rememberComposableLambda((int)2120099004, (boolean)true, (arg_0, arg_1, arg_2) -> ServerSelectionDialogKt.ServerSelectionDialog$lambda$0(servers, currentServer, cachedServerNames, focusSelected, onServerSelected, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), $composer, 0x6036 | 0x380 & $dirty >> 6 | 0x1C00 & $dirty >> 6);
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
            List<ResolvedServer> list;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ServerSelectionDialogKt.ServerSelectionDialog$lambda$1(list, (ResolvedServer)var1_1, (Set)var2_2, (Function1)var3_3, onDismiss, modifier, focusSelected, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=101047808, startOffset=1918, endOffset=3294)
    public static final void PlayerServerOptions(List<ResolvedServer> servers, ResolvedServer currentServer, Set<String> cachedServerNames, boolean focusSelected, Function1<? super ResolvedServer, Unit> onSelectServer, Composer $composer, int $changed, int n) {
        int $dirty;
        block36: {
            int n2;
            int n3;
            block35: {
                block34: {
                    block33: {
                        int n4;
                        int n5;
                        block32: {
                            block31: {
                                Intrinsics.checkNotNullParameter(servers, (String)"servers");
                                Intrinsics.checkNotNullParameter(onSelectServer, (String)"onSelectServer");
                                $composer = $composer.startRestartGroup(101047808);
                                $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    $dirty |= (($changed & 8) == 0 ? $composer.changed(servers) : $composer.changedInstance(servers)) ? 4 : 2;
                                }
                                if (($changed & 0x30) == 0) {
                                    $dirty |= (($changed & 0x40) == 0 ? $composer.changed((Object)currentServer) : $composer.changedInstance((Object)currentServer)) ? 32 : 16;
                                }
                                if ((n & 4) == 0) break block31;
                                n5 = $dirty;
                                n4 = 384;
                                break block32;
                            }
                            if (($changed & 0x180) != 0) break block33;
                            n5 = $dirty;
                            n4 = (($changed & 0x200) == 0 ? $composer.changed((Object)cachedServerNames) : $composer.changedInstance((Object)cachedServerNames)) ? 256 : 128;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 8) == 0) break block34;
                    n3 = $dirty;
                    n2 = 3072;
                    break block35;
                }
                if (($changed & 0xC00) != 0) break block36;
                n3 = $dirty;
                n2 = $composer.changed(focusSelected) ? 2048 : 1024;
            }
            $dirty = n3 | n2;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changedInstance(onSelectServer) ? 16384 : 8192;
        }
        if ($composer.shouldExecute(($dirty & 0x2493) != 9362, $dirty & 1)) {
            Object object;
            Function2 function2;
            FocusRequester focusRequester;
            int n6;
            long accent;
            block30: {
                if ((n & 4) != 0) {
                    cachedServerNames = SetsKt.emptySet();
                }
                if ((n & 8) != 0) {
                    focusSelected = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)101047808, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerServerOptions (ServerSelectionDialog.kt:53)");
                }
                accent = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getPrimary-0d7_KjU();
                List<ResolvedServer> $this$indexOfFirst$iv = servers;
                int index$iv = 0;
                Iterator<ResolvedServer> iterator = $this$indexOfFirst$iv.iterator();
                while (iterator.hasNext()) {
                    ResolvedServer iterator2;
                    ResolvedServer resolvedServer = iterator2 = iterator.next();
                    ResolvedServer resolvedServer2 = currentServer;
                    if (Intrinsics.areEqual((Object)iterator2.getServerName(), (Object)(resolvedServer2 != null ? resolvedServer2.getServerName() : null))) {
                        n6 = index$iv;
                        break block30;
                    }
                    ++index$iv;
                }
                n6 = -1;
            }
            int initial = RangesKt.coerceAtLeast((int)n6, (int)0);
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                value$iv = new FocusRequester();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                focusRequester = value$iv;
            } else {
                focusRequester = value$iv;
            }
            $this$cache$iv = focusRequester;
            FocusRequester focus = $this$cache$iv;
            Boolean bl = focusSelected;
            Integer n7 = initial;
            Object object2 = !((Collection)servers).isEmpty();
            $this$cache$iv = $composer;
            boolean invalid$iv22 = ($dirty & 0x1C00) == 2048 | (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance(servers));
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv22 || it$iv == Composer.Companion.getEmpty()) {
                it$iv = object2;
                Integer n8 = n7;
                Boolean invalid$iv22 = bl;
                function2 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(focusSelected, servers, focus, null){
                    private int label;
                    private /* synthetic */ boolean $focusSelected;
                    private /* synthetic */ List<ResolvedServer> $servers;
                    private /* synthetic */ FocusRequester $focus;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$focusSelected = var1_1;
                        this.$servers = var2_2;
                        this.$focus = var3_3;
                        super(2, $completion);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        if (this.$focusSelected && !((Collection)this.$servers).isEmpty()) {
                            FocusRequester.requestFocus-3ESFkO8$default((FocusRequester)this.$focus, (int)0, (int)1, null);
                        }
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var2_2;
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                };
                bl = invalid$iv22;
                n7 = n8;
                object2 = it$iv;
                Function2 value$iv = function2;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            $this$cache$iv = (Function2)object;
            EffectsKt.LaunchedEffect((Object)bl, (Object)n7, (Object)object2, (Function2)$this$cache$iv, (Composer)$composer, (int)(0xE & $dirty >> 9));
            Iterable $this$forEachIndexed$iv = servers;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                Object object3;
                void $this$cache$iv2;
                void server;
                if (($this$forEachIndexed$iv = index$iv++) < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                item$iv = (ResolvedServer)item$iv;
                int index232 = $this$forEachIndexed$iv;
                ResolvedServer resolvedServer = currentServer;
                boolean selected = Intrinsics.areEqual((Object)server.getServerName(), (Object)(resolvedServer != null ? resolvedServer.getServerName() : null));
                long l = accent;
                Object object4 = focusSelected && index232 == initial ? FocusRequesterModifierKt.focusRequester((Modifier)((Modifier)Modifier.Companion), (FocusRequester)focus) : (Modifier)Modifier.Companion;
                Boolean bl2 = selected;
                boolean bl3 = false;
                Composer index232 = $composer;
                boolean invalid$iv322 = ($dirty & 0xE000) == 16384 | $composer.changedInstance((Object)server);
                Object it$iv2 = $this$cache$iv2.rememberedValue();
                if (invalid$iv322 || it$iv2 == Composer.Companion.getEmpty()) {
                    Boolean invalid$iv322 = bl2;
                    it$iv2 = object4;
                    long l2 = l;
                    Function0 function0 = () -> ServerSelectionDialogKt.PlayerServerOptions$lambda$3$0$0(onSelectServer, (ResolvedServer)server);
                    l = l2;
                    object4 = it$iv2;
                    bl2 = invalid$iv322;
                    bl3 = false;
                    Function0 value$iv = function0;
                    $this$cache$iv2.updateRememberedValue((Object)value$iv);
                    object3 = value$iv;
                } else {
                    object3 = it$iv2;
                }
                function2 = (Function0)object3;
                PlayerPanelStyleKt.PlayerPanelRow-ZPw9REg(l, object4, bl2, bl3, (Function0<Unit>)function2, (Function3<? super RowScope, ? super Composer, ? super Integer, Unit>)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1649887341, (boolean)true, (arg_0, arg_1, arg_2) -> ServerSelectionDialogKt.PlayerServerOptions$lambda$3$1(accent, (ResolvedServer)server, cachedServerNames, selected, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), $composer, 196608, 8);
            }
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
            List<ResolvedServer> list;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ServerSelectionDialogKt.PlayerServerOptions$lambda$4(list, (ResolvedServer)var1_1, (Set)var2_2, (boolean)var3_3, onSelectServer, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableInferredTarget(scheme="[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @FunctionKeyMeta(key=1265724838, startOffset=3317, endOffset=4249)
    public static final void PlayerSelectionCard(String title, String subtitle, Function0<Unit> onDismiss, Modifier modifier, Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> content, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
        Intrinsics.checkNotNullParameter((Object)subtitle, (String)"subtitle");
        Intrinsics.checkNotNullParameter(onDismiss, (String)"onDismiss");
        Intrinsics.checkNotNullParameter((Object)modifier, (String)"modifier");
        Intrinsics.checkNotNullParameter(content, (String)"content");
        $composer = $composer.startRestartGroup(1265724838);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)title) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed((Object)subtitle) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changedInstance(onDismiss) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changed((Object)modifier) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changedInstance(content) ? 16384 : 8192;
        }
        if ($composer.shouldExecute(($dirty & 0x2493) != 9362, $dirty & 1)) {
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void $composer$iv;
            void verticalArrangement$iv;
            void $composer2;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            void verticalArrangement$iv2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1265724838, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerSelectionCard (ServerSelectionDialog.kt:85)");
            }
            Modifier modifier2 = PaddingKt.padding-3ABfNKs((Modifier)PlayerPanelStyleKt.playerPanelStyle(SizeKt.fillMaxWidth$default((Modifier)SizeKt.widthIn-VpY3zN4$default((Modifier)PaddingKt.padding-VpY3zN4((Modifier)modifier, (float)Dp.constructor-impl((float)20.0f), (float)Dp.constructor-impl((float)12.0f)), (float)0.0f, (float)Dp.constructor-impl((float)470.0f), (int)1, null), (float)0.0f, (int)1, null)), (float)Dp.constructor-impl((float)20.0f));
            Arrangement.Vertical vertical = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
            Composer $composer$iv2 = $composer;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv2, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv2, (int)6);
            Composer $composer$iv$iv = $composer$iv2;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv3 = $composer$iv$iv$iv;
            ColumnScope $this$PlayerSelectionCard_u24lambda_u240 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)title, null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)22), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)(0x186180 | 0xE & $dirty), (int)0, (int)262058);
            TextKt.Text-Nvy7gAk((String)subtitle, null, (long)PlayerPanelStyleKt.getPlayerPanelMuted(), null, (long)TextUnitKt.getSp((int)14), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)(0x6000 | 0xE & $dirty >> 3), (int)0, (int)262122);
            Modifier compositeKeyHash$iv$iv22 = ScrollKt.verticalScroll$default((Modifier)SizeKt.heightIn-VpY3zN4$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)0.0f, (float)Dp.constructor-impl((float)340.0f), (int)1, null), (ScrollState)ScrollKt.rememberScrollState((int)0, (Composer)$composer2, (int)0, (int)1), (boolean)false, null, (boolean)false, (int)14, null);
            localMap$iv$iv = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            void var14_16 = $composer2;
            int $changed$iv = 0x30 | 0x1C00 & $dirty >> 3;
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv2, (Composer)$composer$iv, (int)(0xE & $changed$iv >> 3 | 0x70 & $changed$iv >> 3));
            void $composer$iv$iv2 = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv22 = $composer$iv$iv$iv2;
            content.invoke((Object)ColumnScopeInstance.INSTANCE, (Object)$composer$iv22, (Object)(6 | 0x70 & $changed$iv >> 6));
            $composer$iv$iv$iv2.endNode();
            ButtonKt.TextButton(onDismiss, (Modifier)$this$PlayerSelectionCard_u24lambda_u240.align((Modifier)Modifier.Companion, Alignment.Companion.getEnd()), (boolean)false, null, null, null, null, null, null, ComposableSingletons$ServerSelectionDialogKt.INSTANCE.getLambda$908856729$KawaiiAnimesKMP_composeApp(), (Composer)$composer2, (int)(0x30000000 | 0xE & $dirty >> 6), (int)508);
            $composer$iv$iv$iv.endNode();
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
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ServerSelectionDialogKt.PlayerSelectionCard$lambda$1(string2, (String)var1_1, (Function0)var2_2, (Modifier)var3_3, content, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=2120099004, startOffset=1782, endOffset=1893)
    private static final Unit ServerSelectionDialog$lambda$0(List $servers, ResolvedServer $currentServer, Set $cachedServerNames, boolean $focusSelected, Function1 $onServerSelected, ColumnScope $this$PlayerSelectionCard, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$PlayerSelectionCard, (String)"$this$PlayerSelectionCard");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            void var3_3;
            void var2_2;
            void var1_1;
            List list;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)2120099004, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.ServerSelectionDialog.<anonymous> (ServerSelectionDialog.kt:42)");
            }
            ServerSelectionDialogKt.PlayerServerOptions(list, (ResolvedServer)var1_1, (Set<String>)var2_2, (boolean)var3_3, (Function1<? super ResolvedServer, Unit>)$onServerSelected, $composer, ResolvedServer.$stable << 3, 0);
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
    private static final Unit ServerSelectionDialog$lambda$1(List $servers, ResolvedServer $currentServer, Set $cachedServerNames, Function1 $onServerSelected, Function0 $onDismiss, Modifier $modifier, boolean $focusSelected, int $$changed, int $$default, Composer $composer, int $force) {
        block25: {
            void var1_1;
            int n;
            void var3_3;
            void var2_2;
            List list;
            Function0 function0;
            Modifier modifier;
            boolean bl;
            Composer composer;
            int n2;
            int n3;
            block24: {
                int n4;
                int n5;
                block23: {
                    block22: {
                        block21: {
                            int n6;
                            int n7;
                            block20: {
                                block19: {
                                    n3 = $$default;
                                    n2 = RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1));
                                    composer = $composer;
                                    bl = $focusSelected;
                                    modifier = $modifier;
                                    function0 = $onDismiss;
                                    list = $servers;
                                    Intrinsics.checkNotNullParameter((Object)list, (String)"servers");
                                    Intrinsics.checkNotNullParameter((Object)var2_2, (String)"cachedServerNames");
                                    Intrinsics.checkNotNullParameter((Object)var3_3, (String)"onServerSelected");
                                    Intrinsics.checkNotNullParameter((Object)function0, (String)"onDismiss");
                                    composer = composer.startRestartGroup(1407875744);
                                    n = n2;
                                    if ((n2 & 6) == 0) {
                                        n |= ((n2 & 8) == 0 ? composer.changed((Object)list) : composer.changedInstance((Object)list)) ? 4 : 2;
                                    }
                                    if ((n2 & 0x30) == 0) {
                                        n |= ((n2 & 0x40) == 0 ? composer.changed((Object)var1_1) : composer.changedInstance((Object)var1_1)) ? 32 : 16;
                                    }
                                    if ((n2 & 0x180) == 0) {
                                        n |= ((n2 & 0x200) == 0 ? composer.changed((Object)var2_2) : composer.changedInstance((Object)var2_2)) ? 256 : 128;
                                    }
                                    if ((n2 & 0xC00) == 0) {
                                        n |= composer.changedInstance((Object)var3_3) ? 2048 : 1024;
                                    }
                                    if ((n2 & 0x6000) == 0) {
                                        n |= composer.changedInstance((Object)function0) ? 16384 : 8192;
                                    }
                                    if ((n3 & 0x20) == 0) break block19;
                                    n7 = n;
                                    n6 = 196608;
                                    break block20;
                                }
                                if ((n2 & 0x30000) != 0) break block21;
                                n7 = n;
                                n6 = composer.changed((Object)modifier) ? 131072 : 65536;
                            }
                            n = n7 | n6;
                        }
                        if ((n3 & 0x40) == 0) break block22;
                        n5 = n;
                        n4 = 0x180000;
                        break block23;
                    }
                    if ((n2 & 0x180000) != 0) break block24;
                    n5 = n;
                    n4 = composer.changed(bl) ? 0x100000 : 524288;
                }
                n = n5 | n4;
            }
            if (composer.shouldExecute((n & 0x92493) != 599186, n & 1)) {
                if ((n3 & 0x20) != 0) {
                    modifier = (Modifier)Modifier.Companion;
                }
                if ((n3 & 0x40) != 0) {
                    bl = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)1407875744, (int)n, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.ServerSelectionDialog (ServerSelectionDialog.kt:40)");
                }
                ServerSelectionDialogKt.PlayerSelectionCard("Seleccionar Servidor", "Elige de d\u00f3nde se reproduce el episodio", (Function0<Unit>)function0, modifier, (Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit>)((Function3)ComposableLambdaKt.rememberComposableLambda((int)2120099004, (boolean)true, (arg_0, arg_1, arg_2) -> ServerSelectionDialogKt.ServerSelectionDialog$lambda$0(list, (ResolvedServer)var1_1, (Set)var2_2, bl, (Function1)var3_3, arg_0, arg_1, arg_2), (Composer)composer, (int)54)), composer, 0x6036 | 0x380 & n >> 6 | 0x1C00 & n >> 6);
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
            } else {
                composer.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScope = composer.endRestartGroup();
            if (scopeUpdateScope == null) break block25;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ServerSelectionDialogKt.ServerSelectionDialog$lambda$1(list, (ResolvedServer)var1_1, (Set)var2_2, (Function1)var3_3, function0, modifier, bl, n2, n3, arg_0, arg_1));
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerServerOptions$lambda$3$0$0(Function1 $onSelectServer, ResolvedServer $server) {
        void var1_1;
        $onSelectServer.invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1678162201, startOffset=2887, endOffset=2964)
    private static final Unit PlayerServerOptions$lambda$3$1$0(ResolvedServer $server, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            ResolvedServer resolvedServer;
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)1678162201, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerServerOptions.<anonymous>.<anonymous>.<anonymous> (ServerSelectionDialog.kt:68)");
            }
            String string2 = StringsKt.take((String)resolvedServer.getServerName(), (int)1).toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toUpperCase(...)");
            TextKt.Text-Nvy7gAk((String)string2, null, (long)0L, null, (long)0L, null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0x180000, (int)0, (int)262078);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_1;
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1649887341, startOffset=2855, endOffset=3286)
    private static final Unit PlayerServerOptions$lambda$3$1(long $accent, ResolvedServer $server, Set $cachedServerNames, boolean $selected, RowScope $this$PlayerPanelRow, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$PlayerPanelRow, (String)"$this$PlayerPanelRow");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)$this$PlayerPanelRow) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            void var2_1;
            void var3_2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1649887341, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerServerOptions.<anonymous>.<anonymous> (ServerSelectionDialog.kt:68)");
            }
            PlayerPanelStyleKt.PanelTile-Iv8Zu3U($accent, (Function2<? super Composer, ? super Integer, Unit>)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1678162201, (boolean)true, (arg_0, arg_1) -> ServerSelectionDialogKt.PlayerServerOptions$lambda$3$1$0($server, arg_0, arg_1), (Composer)$composer, (int)54)), $composer, 48);
            PlayerPanelStyleKt.PanelRowText($server.getServerName(), null, RowScope.weight$default((RowScope)$this$PlayerPanelRow, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), $composer, 0, 2);
            if (var3_2.contains(var2_1.getServerName())) {
                $composer.startReplaceGroup(-187796397);
                IconKt.Icon-ww6aTOc((ImageVector)BoltKt.getBolt((Icons.Rounded)Icons.Rounded.INSTANCE), (String)"Servidor preparado", (Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)19.0f)), (long)PlayerPanelStyleKt.getPlayerPanelGold(), (Composer)$composer, (int)432, (int)0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-187677233);
                $composer.endReplaceGroup();
            }
            if ($selected) {
                long l;
                $composer.startReplaceGroup(-698789873);
                PlayerPanelStyleKt.PanelBadge-RPmYEkk("En uso", l, $composer, 6);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-187622673);
                $composer.endReplaceGroup();
            }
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
    private static final Unit PlayerServerOptions$lambda$4(List $servers, ResolvedServer $currentServer, Set $cachedServerNames, boolean $focusSelected, Function1 $onSelectServer, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        ServerSelectionDialogKt.PlayerServerOptions($servers, (ResolvedServer)var1_1, (Set<String>)var2_2, (boolean)var3_3, (Function1<? super ResolvedServer, Unit>)$onSelectServer, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerSelectionCard$lambda$1(String $title, String $subtitle, Function0 $onDismiss, Modifier $modifier, Function3 $content, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        ServerSelectionDialogKt.PlayerSelectionCard($title, (String)var1_1, (Function0<Unit>)var2_2, (Modifier)var3_3, (Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit>)$content, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }
}

