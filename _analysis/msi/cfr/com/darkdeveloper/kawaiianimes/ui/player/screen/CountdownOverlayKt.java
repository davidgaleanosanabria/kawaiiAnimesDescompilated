/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.PaddingValues
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.foundation.shape.RoundedCornerShape
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons
 *  androidx.compose.material.icons.Icons$Filled
 *  androidx.compose.material.icons.filled.PlayArrowKt
 *  androidx.compose.material3.ButtonColors
 *  androidx.compose.material3.ButtonDefaults
 *  androidx.compose.material3.ButtonKt
 *  androidx.compose.material3.CardColors
 *  androidx.compose.material3.CardDefaults
 *  androidx.compose.material3.CardElevation
 *  androidx.compose.material3.CardKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.ProgressIndicatorKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnit
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.PlayArrowKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardColors;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardElevation;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIconKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000@\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001as\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007b\u0002\b\u0013b\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u00a2\u0006\u0004\b\u0011\u0010\u0012\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2={"COUNTDOWN_TOTAL_SECONDS", "", "CountdownOverlay", "", "nextEpisodeNumber", "", "secondsRemaining", "selectedLanguage", "", "onPlayNow", "Lkotlin/Function0;", "onCancel", "modifier", "Landroidx/compose/ui/Modifier;", "controlScale", "verticalPadding", "Landroidx/compose/ui/unit/Dp;", "CountdownOverlay-egy_3UM", "(IILjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;FFLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nCountdownOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CountdownOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CountdownOverlayKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 TextUnit.kt\nandroidx/compose/ui/unit/TextUnit\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,147:1\n142#2:148\n142#2:149\n142#2:151\n142#2:152\n142#2:153\n142#2:155\n142#2:156\n142#2:255\n142#2:257\n142#2:271\n142#2:273\n142#2:312\n142#2:320\n142#2:322\n142#2:357\n142#2:359\n142#2:360\n142#2:362\n82#3:150\n82#3:154\n82#3:157\n82#3:256\n82#3:258\n82#3:272\n82#3:274\n82#3:313\n82#3:321\n82#3:323\n82#3:358\n82#3:361\n99#4:158\n96#4,9:159\n99#4:222\n95#4,10:223\n106#4:264\n106#4:370\n81#5,6:168\n88#5,6:183\n81#5,6:200\n88#5,6:215\n81#5,6:233\n88#5,6:248\n96#5:263\n96#5:269\n81#5,6:284\n88#5,6:299\n96#5:318\n81#5,6:335\n88#5,6:350\n96#5:365\n96#5:369\n402#6,9:174\n411#6:189\n402#6,9:206\n411#6:221\n402#6,9:239\n411#6:254\n412#6,2:261\n412#6,2:267\n402#6,9:290\n411#6:305\n412#6,2:316\n402#6,9:341\n411#6:356\n412#6,2:363\n412#6,2:367\n87#7:190\n84#7,9:191\n94#7:270\n87#7:324\n83#7,10:325\n94#7:366\n152#8,2:259\n152#8,2:265\n152#8,2:314\n70#9:275\n68#9,8:276\n77#9:319\n1047#10,6:306\n*S KotlinDebug\n*F\n+ 1 CountdownOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CountdownOverlayKt\n*L\n56#1:148\n61#1:149\n65#1:151\n66#1:152\n131#1:153\n133#1:155\n71#1:156\n77#1:255\n78#1:257\n93#1:271\n98#1:273\n104#1:312\n115#1:320\n120#1:322\n125#1:357\n126#1:359\n138#1:360\n139#1:362\n61#1:150\n131#1:154\n71#1:157\n77#1:256\n78#1:258\n93#1:272\n98#1:274\n104#1:313\n115#1:321\n120#1:323\n125#1:358\n138#1:361\n68#1:158\n68#1:159,9\n76#1:222\n76#1:223,10\n76#1:264\n68#1:370\n68#1:168,6\n68#1:183,6\n75#1:200,6\n75#1:215,6\n76#1:233,6\n76#1:248,6\n76#1:263\n75#1:269\n96#1:284,6\n96#1:299,6\n96#1:318\n118#1:335,6\n118#1:350,6\n118#1:365\n68#1:369\n68#1:174,9\n68#1:189\n75#1:206,9\n75#1:221\n76#1:239,9\n76#1:254\n76#1:261,2\n75#1:267,2\n96#1:290,9\n96#1:305\n96#1:316,2\n118#1:341,9\n118#1:356\n118#1:363,2\n68#1:367,2\n75#1:190\n75#1:191,9\n75#1:270\n118#1:324\n118#1:325,10\n118#1:366\n82#1:259,2\n89#1:265,2\n110#1:314,2\n96#1:275\n96#1:276,8\n96#1:319\n101#1:306,6\n*E\n"})
public final class CountdownOverlayKt {
    private static final float COUNTDOWN_TOTAL_SECONDS = 10.0f;

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1730056299, startOffset=1920, endOffset=6034)
    public static final void CountdownOverlay-egy_3UM(int nextEpisodeNumber, int secondsRemaining, String selectedLanguage, Function0<Unit> onPlayNow, Function0<Unit> onCancel, Modifier modifier, float controlScale, float verticalPadding, Composer $composer, int $changed, int n) {
        int $dirty;
        block34: {
            int n2;
            int n3;
            block33: {
                block32: {
                    block31: {
                        int n4;
                        int n5;
                        block30: {
                            block29: {
                                block28: {
                                    int n6;
                                    int n7;
                                    block27: {
                                        block26: {
                                            Intrinsics.checkNotNullParameter((Object)selectedLanguage, (String)"selectedLanguage");
                                            Intrinsics.checkNotNullParameter(onPlayNow, (String)"onPlayNow");
                                            Intrinsics.checkNotNullParameter(onCancel, (String)"onCancel");
                                            $composer = $composer.startRestartGroup(-1730056299);
                                            $dirty = $changed;
                                            if (($changed & 6) == 0) {
                                                $dirty |= $composer.changed(nextEpisodeNumber) ? 4 : 2;
                                            }
                                            if (($changed & 0x30) == 0) {
                                                $dirty |= $composer.changed(secondsRemaining) ? 32 : 16;
                                            }
                                            if (($changed & 0x180) == 0) {
                                                $dirty |= $composer.changed((Object)selectedLanguage) ? 256 : 128;
                                            }
                                            if (($changed & 0xC00) == 0) {
                                                $dirty |= $composer.changedInstance(onPlayNow) ? 2048 : 1024;
                                            }
                                            if (($changed & 0x6000) == 0) {
                                                $dirty |= $composer.changedInstance(onCancel) ? 16384 : 8192;
                                            }
                                            if ((n & 0x20) == 0) break block26;
                                            n7 = $dirty;
                                            n6 = 196608;
                                            break block27;
                                        }
                                        if (($changed & 0x30000) != 0) break block28;
                                        n7 = $dirty;
                                        n6 = $composer.changed((Object)modifier) ? 131072 : 65536;
                                    }
                                    $dirty = n7 | n6;
                                }
                                if ((n & 0x40) == 0) break block29;
                                n5 = $dirty;
                                n4 = 0x180000;
                                break block30;
                            }
                            if (($changed & 0x180000) != 0) break block31;
                            n5 = $dirty;
                            n4 = $composer.changed(controlScale) ? 0x100000 : 524288;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 0x80) == 0) break block32;
                    n3 = $dirty;
                    n2 = 0xC00000;
                    break block33;
                }
                if (($changed & 0xC00000) != 0) break block34;
                n3 = $dirty;
                n2 = $composer.changed(verticalPadding) ? 0x800000 : 0x400000;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x492493) != 0x492492, $dirty & 1)) {
            void arg0$iv;
            AnimeLanguage animeLanguage;
            if ((n & 0x20) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if ((n & 0x40) != 0) {
                controlScale = 1.0f;
            }
            if ((n & 0x80) != 0) {
                verticalPadding = Dp.constructor-impl((float)13.0f);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1730056299, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.CountdownOverlay (CountdownOverlay.kt:56)");
            }
            if ((animeLanguage = AnimeLanguage.Companion.fromCode(selectedLanguage)) == null) {
                animeLanguage = AnimeLanguage.SUBTITULADO;
            }
            AnimeLanguage lang = animeLanguage;
            float f = Dp.constructor-impl((float)320.0f);
            float other$iv = controlScale;
            Modifier modifier2 = SizeKt.width-3ABfNKs((Modifier)modifier, (float)Dp.constructor-impl((float)(arg0$iv * other$iv + 0.0f)));
            CardColors cardColors = CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.85f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), 0L, 0L, 0L, $composer, 24582, 14);
            CardElevation cardElevation = CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl((float)8.0f), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, $composer, 1572870, 62);
            RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)12.0f));
            CardKt.Card((Modifier)modifier2, (Shape)((Shape)roundedCornerShape), (CardColors)cardColors, (CardElevation)cardElevation, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1877074297, (boolean)true, (arg_0, arg_1, arg_2) -> CountdownOverlayKt.CountdownOverlay_egy_3UM$lambda$0(controlScale, verticalPadding, secondsRemaining, lang, nextEpisodeNumber, onPlayNow, onCancel, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)196608, (int)16);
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
            int n8;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> CountdownOverlayKt.CountdownOverlay_egy_3UM$lambda$1(n8, (int)var1_1, (String)var2_2, (Function0)var3_3, onCancel, modifier, controlScale, verticalPadding, $changed, n, arg_0, arg_1));
            return;
        }
    }

    private static final float CountdownOverlay_egy_3UM$lambda$0$0$1$0$0(int $secondsRemaining) {
        int n;
        return 1.0f - (float)n / 10.0f;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1403261368, startOffset=5241, endOffset=5643)
    private static final Unit CountdownOverlay_egy_3UM$lambda$0$0$2$0(float $controlScale, RowScope $this$Button2, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Button2, (String)"$this$Button");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            float f;
            void var3_5;
            void var1_2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1403261368, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.CountdownOverlay.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CountdownOverlay.kt:127)");
            }
            float $this$Button2 = Dp.constructor-impl((float)14.0f);
            float other$iv = $controlScale;
            IconKt.Icon-ww6aTOc((ImageVector)PlayArrowKt.getPlayArrow((Icons.Filled)Icons.INSTANCE.getDefault()), null, (Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)(var1_2 * var3_5 + 0.0f))), (long)0L, (Composer)$composer, (int)48, (int)8);
            SpacerKt.Spacer((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)4.0f)), (Composer)$composer, (int)6);
            TextKt.Text-Nvy7gAk((String)"Ahora", null, (long)0L, null, (long)TextUnitKt.getSp((float)RangesKt.coerceAtLeast((float)(12.0f * f), (float)10.0f)), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)6, (int)0, (int)262126);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var2_3;
            var2_3.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1916878357, startOffset=5871, endOffset=6002)
    private static final Unit CountdownOverlay_egy_3UM$lambda$0$0$2$1(float $controlScale, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            float f;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)1916878357, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.CountdownOverlay.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CountdownOverlay.kt:140)");
            }
            TextKt.Text-Nvy7gAk((String)"Cancelar", null, (long)Color.Companion.getGray-0d7_KjU(), null, (long)TextUnitKt.getSp((float)RangesKt.coerceAtLeast((float)(11.0f * f), (float)10.0f)), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)390, (int)0, (int)262122);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var2_2;
            var2_2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1877074297, startOffset=2573, endOffset=6032)
    private static final Unit CountdownOverlay_egy_3UM$lambda$0(float $controlScale, float $verticalPadding2, int $secondsRemaining2, AnimeLanguage $lang, int $nextEpisodeNumber, Function0 $onPlayNow, Function0 $onCancel, ColumnScope $this$Card2, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Card2, (String)"$this$Card");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            float f;
            void arg0$iv;
            float arg0$iv2;
            void $composer2;
            void var3_5;
            void var2_4;
            Modifier verticalArrangement$iv;
            void var1_2;
            void arg0$iv52;
            void arg0$iv3;
            float arg0$iv4;
            Object object;
            void $this$cache$iv;
            void $composer32;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            Function0 modifier$iv22;
            void contentAlignment$iv;
            void arg0$iv422;
            void arg0$iv322;
            void arg0$iv6;
            void arg0$iv7;
            void $composer4;
            void arg0$iv8;
            void $composer$iv;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            Modifier verticalAlignment$iv;
            void $composer222;
            Alignment.Vertical measurePolicy$iv$iv3;
            void $composer5;
            void measurePolicy$iv$iv4;
            void modifier$iv$iv3;
            void verticalAlignment$iv2;
            void arg0$iv222;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1877074297, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.CountdownOverlay.<anonymous> (CountdownOverlay.kt:67)");
            }
            float $this$Card2 = Dp.constructor-impl((float)13.0f);
            float other$iv22 = $controlScale;
            Modifier arg0$iv222 = PaddingKt.padding-VpY3zN4((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)(arg0$iv222 * other$iv22 + 0.0f)), (float)$verticalPadding2);
            Alignment.Vertical $verticalPadding2 = Alignment.Companion.getCenterVertically();
            Composer $composer$iv2 = $composer;
            Arrangement.Horizontal other$iv22 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)other$iv22, (Alignment.Vertical)verticalAlignment$iv2, (Composer)$composer$iv2, (int)48);
            Composer $composer$iv$iv = $composer$iv2;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv3);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv4, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv3 = $composer$iv$iv$iv;
            materialized$iv$iv = (RowScope)RowScopeInstance.INSTANCE;
            materialized$iv$iv = RowScope.weight$default((RowScope)materialized$iv$iv, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
            void $composer$iv4 = $composer5;
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv2, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv4, (int)0);
            void $composer$iv$iv2 = $composer$iv4;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv3);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv5 = $composer$iv$iv$iv2;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            measurePolicy$iv$iv3 = Alignment.Companion.getCenterVertically();
            void $composer$iv6 = $composer222;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            materialized$iv$iv2 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)materialized$iv$iv2, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv6, (int)48);
            verticalAlignment$iv = modifier$iv;
            modifier$iv = measurePolicy$iv3;
            void $composer$iv$iv222 = $composer$iv6;
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv222, (int)0));
            CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv222.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv222, (Modifier)modifier$iv$iv2);
            Function0 function03 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv3 = $composer$iv$iv222;
            if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv3.startReusableNode();
            if ($composer$iv$iv$iv3.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv3.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv3, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
            void var69_57 = $composer$iv = $composer$iv$iv$iv3;
            RowScope cfr_ignored_1 = (RowScope)RowScopeInstance.INSTANCE;
            float f2 = Dp.constructor-impl((float)20.0f);
            float other$iv = $controlScale;
            float f3 = Dp.constructor-impl((float)(arg0$iv8 * other$iv + 0.0f));
            float $this$dp$iv = Dp.constructor-impl((float)14.0f);
            other$iv = $controlScale;
            LanguageFlagIconKt.LanguageFlagIcon-mkeQTyY($lang, null, f3, Dp.constructor-impl((float)(arg0$iv8 * other$iv + 0.0f)), Dp.constructor-impl((float)2.0f), (Composer)$composer4, 24576, 2);
            $this$dp$iv = Dp.constructor-impl((float)6.0f);
            other$iv = $controlScale;
            SpacerKt.Spacer((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)(arg0$iv8 * other$iv + 0.0f))), (Composer)$composer4, (int)0);
            String string2 = "Episodio " + $nextEpisodeNumber;
            long l = Color.Companion.getWhite-0d7_KjU();
            long l2 = TextUnitKt.getSp((int)13);
            float other$iv3 = $controlScale;
            TextUnitKt.checkArithmetic--R2X_6o((long)arg0$iv7);
            TextKt.Text-Nvy7gAk((String)string2, null, (long)l, null, (long)TextUnitKt.pack((long)TextUnit.getRawType-impl((long)arg0$iv7), (float)(TextUnit.getValue-impl((long)arg0$iv7) * other$iv3)), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer4, (int)0x180180, (int)0, (int)262058);
            $composer$iv$iv$iv3.endNode();
            Object object2 = $secondsRemaining2 > 0 ? "inicia en " + $secondsRemaining2 + "s" : "Cambiando...";
            long l3 = $secondsRemaining2 > 0 ? Color.Companion.getGray-0d7_KjU() : $lang.getPrimaryColor-0d7_KjU();
            long l4 = TextUnitKt.getSp((int)13);
            float other$iv4 = $controlScale;
            TextUnitKt.checkArithmetic--R2X_6o((long)arg0$iv6);
            TextKt.Text-Nvy7gAk((String)object2, null, (long)l3, null, (long)TextUnitKt.pack((long)TextUnit.getRawType-impl((long)arg0$iv6), (float)(TextUnit.getValue-impl((long)arg0$iv6) * other$iv4)), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer222, (int)0, (int)0, (int)262122);
            $composer$iv$iv$iv2.endNode();
            float $composer222 = Dp.constructor-impl((float)12.0f);
            other$iv4 = $controlScale;
            SpacerKt.Spacer((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)(arg0$iv322 * other$iv4 + 0.0f))), (Composer)$composer5, (int)0);
            Alignment arg0$iv322 = Alignment.Companion.getCenter();
            float $composer$iv$iv222 = Dp.constructor-impl((float)50.0f);
            float other$iv322 = $controlScale;
            Modifier arg0$iv422 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)(arg0$iv422 * other$iv322 + 0.0f)));
            Alignment other$iv322 = arg0$iv322;
            void $composer$iv7 = $composer5;
            measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            contentAlignment$iv = modifier$iv22;
            arg0$iv322 = measurePolicy$iv;
            void $composer$iv$iv3 = $composer$iv7;
            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
            localMap$iv$iv3 = $composer$iv$iv3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv);
            measurePolicy$iv = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv4 = $composer$iv$iv3;
            if (!($composer$iv$iv$iv4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv4.startReusableNode();
            if ($composer$iv$iv$iv4.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv4.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv4.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl((Composer)$composer$iv$iv$iv4);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)compositeKeyHash$iv$iv3, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)materialized$iv$iv4, (Function2)ComposeUiNode.Companion.getSetModifier());
            $composer$iv = $composer$iv$iv$iv4;
            BoxScope cfr_ignored_2 = (BoxScope)BoxScopeInstance.INSTANCE;
            materialized$iv$iv4 = $composer32;
            boolean invalid$iv = $composer32.changed($secondsRemaining2);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Function0 value$iv = () -> CountdownOverlayKt.CountdownOverlay_egy_3UM$lambda$0$0$1$0$0($secondsRemaining2);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            modifier$iv22 = (Function0)object;
            float modifier$iv22 = Dp.constructor-impl((float)3.0f);
            float other$iv5 = $controlScale;
            ProgressIndicatorKt.CircularProgressIndicator-IyT6zlY((Function0)modifier$iv22, (Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (long)$lang.getPrimaryColor-0d7_KjU(), (float)Dp.constructor-impl((float)(arg0$iv4 * other$iv5 + 0.0f)), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getGray-0d7_KjU(), (float)0.3f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (int)0, (float)0.0f, (Composer)$composer32, (int)24624, (int)96);
            String string3 = String.valueOf($secondsRemaining2);
            long l5 = Color.Companion.getWhite-0d7_KjU();
            long l6 = TextUnitKt.getSp((int)18);
            other$iv = $controlScale;
            TextUnitKt.checkArithmetic--R2X_6o((long)arg0$iv3);
            TextKt.Text-Nvy7gAk((String)string3, null, (long)l5, null, (long)TextUnitKt.pack((long)TextUnit.getRawType-impl((long)arg0$iv3), (float)(TextUnit.getValue-impl((long)arg0$iv3) * other$iv)), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer32, (int)0x180180, (int)0, (int)262058);
            $composer$iv$iv$iv4.endNode();
            float $composer32 = Dp.constructor-impl((float)12.0f);
            other$iv = $controlScale;
            SpacerKt.Spacer((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)(arg0$iv52 * other$iv + 0.0f))), (Composer)$composer5, (int)0);
            Alignment.Horizontal arg0$iv52 = Alignment.Companion.getEnd();
            arg0$iv4 = Dp.constructor-impl((float)6.0f);
            other$iv5 = $controlScale;
            Arrangement.Vertical other$iv42 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)(arg0$iv4 * other$iv5 + 0.0f)));
            Alignment.Horizontal $secondsRemaining2 = arg0$iv52;
            $composer$iv7 = var1_2;
            Modifier modifier$iv3 = (Modifier)Modifier.Companion;
            measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)var2_4, (Composer)$composer$iv7, (int)48);
            verticalArrangement$iv = modifier$iv3;
            arg0$iv52 = measurePolicy$iv;
            $composer$iv$iv3 = $composer$iv7;
            compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
            localMap$iv$iv3 = $composer$iv$iv3.getCurrentCompositionLocalMap();
            materialized$iv$iv22 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv);
            measurePolicy$iv = ComposeUiNode.Companion.getConstructor();
            $composer$iv$iv$iv4 = $composer$iv$iv3;
            if (!($composer$iv$iv$iv4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv4.startReusableNode();
            if ($composer$iv$iv$iv4.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv4.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv4.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv22 = Updater.constructor-impl((Composer)$composer$iv$iv$iv4);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv22, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv22, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv22, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv22, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv22, (Object)materialized$iv$iv22, (Function2)ComposeUiNode.Companion.getSetModifier());
            $composer$iv = $composer$iv$iv$iv4;
            ColumnScope cfr_ignored_3 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            materialized$iv$iv22 = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(var3_5.getPrimaryColor-0d7_KjU(), 0L, 0L, 0L, (Composer)$composer2, 24576, 14);
            float $this$Layout_u24lambda_u240$iv$iv22 = Dp.constructor-impl((float)32.0f);
            float other$iv6 = $controlScale;
            Modifier modifier = SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)(arg0$iv2 * other$iv6 + 0.0f)));
            arg0$iv2 = Dp.constructor-impl((float)100.0f);
            other$iv6 = $controlScale;
            Modifier compositeKeyHash$iv$iv22 = SizeKt.width-3ABfNKs((Modifier)modifier, (float)Dp.constructor-impl((float)(arg0$iv2 * other$iv6 + 0.0f)));
            PaddingValues paddingValues = PaddingKt.PaddingValues-YgX7TsA$default((float)Dp.constructor-impl((float)8.0f), (float)0.0f, (int)2, null);
            ButtonKt.Button((Function0)$onPlayNow, (Modifier)compositeKeyHash$iv$iv22, (boolean)false, null, (ButtonColors)materialized$iv$iv22, null, null, (PaddingValues)paddingValues, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1403261368, (boolean)true, (arg_0, arg_1, arg_2) -> CountdownOverlayKt.CountdownOverlay_egy_3UM$lambda$0$0$2$0($controlScale, arg_0, arg_1, arg_2), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)0x30C00000, (int)364);
            float materialized$iv$iv22 = Dp.constructor-impl((float)28.0f);
            float other$iv7 = $controlScale;
            ButtonKt.TextButton((Function0)$onCancel, (Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)(arg0$iv * other$iv7 + 0.0f))), (boolean)false, null, null, null, null, (PaddingValues)PaddingKt.PaddingValues-YgX7TsA$default((float)Dp.constructor-impl((float)8.0f), (float)0.0f, (int)2, null), null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)1916878357, (boolean)true, (arg_0, arg_1, arg_2) -> CountdownOverlayKt.CountdownOverlay_egy_3UM$lambda$0$0$2$1(f, arg_0, arg_1, arg_2), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)0x30C00000, (int)380);
            $composer$iv$iv$iv4.endNode();
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var8_17;
            var8_17.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CountdownOverlay_egy_3UM$lambda$1(int $nextEpisodeNumber, int $secondsRemaining, String $selectedLanguage, Function0 $onPlayNow, Function0 $onCancel, Modifier $modifier, float $controlScale, float $verticalPadding, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        CountdownOverlayKt.CountdownOverlay-egy_3UM($nextEpisodeNumber, (int)var1_1, (String)var2_2, (Function0<Unit>)var3_3, (Function0<Unit>)$onCancel, $modifier, $controlScale, $verticalPadding, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }
}

