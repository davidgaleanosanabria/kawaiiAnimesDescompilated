package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.PlayArrowKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardDefaults;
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
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIconKt;
import com.darkdeveloper.kawaiianimes.utils.User32;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CountdownOverlay.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/CountdownOverlayKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001as\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007b\u0002\b\u0013b\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016¢\u0006\u0004\b\u0011\u0010\u0012\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"COUNTDOWN_TOTAL_SECONDS", "", "CountdownOverlay", "", "nextEpisodeNumber", "", "secondsRemaining", "selectedLanguage", "", "onPlayNow", "Lkotlin/Function0;", "onCancel", "modifier", "Landroidx/compose/ui/Modifier;", "controlScale", "verticalPadding", "Landroidx/compose/ui/unit/Dp;", "CountdownOverlay-egy_3UM", "(IILjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;FFLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nCountdownOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CountdownOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CountdownOverlayKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 TextUnit.kt\nandroidx/compose/ui/unit/TextUnit\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,147:1\n142#2:148\n142#2:149\n142#2:151\n142#2:152\n142#2:153\n142#2:155\n142#2:156\n142#2:255\n142#2:257\n142#2:271\n142#2:273\n142#2:312\n142#2:320\n142#2:322\n142#2:357\n142#2:359\n142#2:360\n142#2:362\n82#3:150\n82#3:154\n82#3:157\n82#3:256\n82#3:258\n82#3:272\n82#3:274\n82#3:313\n82#3:321\n82#3:323\n82#3:358\n82#3:361\n99#4:158\n96#4,9:159\n99#4:222\n95#4,10:223\n106#4:264\n106#4:370\n81#5,6:168\n88#5,6:183\n81#5,6:200\n88#5,6:215\n81#5,6:233\n88#5,6:248\n96#5:263\n96#5:269\n81#5,6:284\n88#5,6:299\n96#5:318\n81#5,6:335\n88#5,6:350\n96#5:365\n96#5:369\n402#6,9:174\n411#6:189\n402#6,9:206\n411#6:221\n402#6,9:239\n411#6:254\n412#6,2:261\n412#6,2:267\n402#6,9:290\n411#6:305\n412#6,2:316\n402#6,9:341\n411#6:356\n412#6,2:363\n412#6,2:367\n87#7:190\n84#7,9:191\n94#7:270\n87#7:324\n83#7,10:325\n94#7:366\n152#8,2:259\n152#8,2:265\n152#8,2:314\n70#9:275\n68#9,8:276\n77#9:319\n1047#10,6:306\n*S KotlinDebug\n*F\n+ 1 CountdownOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CountdownOverlayKt\n*L\n56#1:148\n61#1:149\n65#1:151\n66#1:152\n131#1:153\n133#1:155\n71#1:156\n77#1:255\n78#1:257\n93#1:271\n98#1:273\n104#1:312\n115#1:320\n120#1:322\n125#1:357\n126#1:359\n138#1:360\n139#1:362\n61#1:150\n131#1:154\n71#1:157\n77#1:256\n78#1:258\n93#1:272\n98#1:274\n104#1:313\n115#1:321\n120#1:323\n125#1:358\n138#1:361\n68#1:158\n68#1:159,9\n76#1:222\n76#1:223,10\n76#1:264\n68#1:370\n68#1:168,6\n68#1:183,6\n75#1:200,6\n75#1:215,6\n76#1:233,6\n76#1:248,6\n76#1:263\n75#1:269\n96#1:284,6\n96#1:299,6\n96#1:318\n118#1:335,6\n118#1:350,6\n118#1:365\n68#1:369\n68#1:174,9\n68#1:189\n75#1:206,9\n75#1:221\n76#1:239,9\n76#1:254\n76#1:261,2\n75#1:267,2\n96#1:290,9\n96#1:305\n96#1:316,2\n118#1:341,9\n118#1:356\n118#1:363,2\n68#1:367,2\n75#1:190\n75#1:191,9\n75#1:270\n118#1:324\n118#1:325,10\n118#1:366\n82#1:259,2\n89#1:265,2\n110#1:314,2\n96#1:275\n96#1:276,8\n96#1:319\n101#1:306,6\n*E\n"})
public final class CountdownOverlayKt {
    private static final float COUNTDOWN_TOTAL_SECONDS = 10.0f;

    private static final Unit CountdownOverlay_egy_3UM$lambda$1(int $nextEpisodeNumber, int $secondsRemaining, String $selectedLanguage, Function0 $onPlayNow, Function0 $onCancel, Modifier $modifier, float $controlScale, float $verticalPadding, int $$changed, int $$default, Composer $composer, int $force) {
        m1490CountdownOverlayegy_3UM($nextEpisodeNumber, $secondsRemaining, $selectedLanguage, $onPlayNow, $onCancel, $modifier, $controlScale, $verticalPadding, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:50:0x0103  */
    /* JADX WARN: Code duplicated, block: B:52:0x010b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0119  */
    /* JADX WARN: Code duplicated, block: B:55:0x011e  */
    /* JADX WARN: Code duplicated, block: B:59:0x012c  */
    /* JADX WARN: Code duplicated, block: B:60:0x0133  */
    /* JADX WARN: Code duplicated, block: B:62:0x013b  */
    /* JADX WARN: Code duplicated, block: B:64:0x0149  */
    /* JADX WARN: Code duplicated, block: B:65:0x014e  */
    /* JADX WARN: Code duplicated, block: B:69:0x015f  */
    /* JADX WARN: Code duplicated, block: B:70:0x0163  */
    /* JADX WARN: Code duplicated, block: B:73:0x0170  */
    /* JADX WARN: Code duplicated, block: B:75:0x0178  */
    /* JADX WARN: Code duplicated, block: B:78:0x0188  */
    /* JADX WARN: Code duplicated, block: B:81:0x0194  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:91:0x0259  */
    /* JADX WARN: Code duplicated, block: B:94:0x026b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0287 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1730056299, startOffset = 1920, endOffset = 6034)
    @Composable
    /* JADX INFO: renamed from: CountdownOverlay-egy_3UM, reason: not valid java name */
    public static final void m1490CountdownOverlayegy_3UM(int nextEpisodeNumber, int secondsRemaining, String selectedLanguage, Function0<Unit> function0, Function0<Unit> function1, Modifier modifier, float controlScale, float verticalPadding, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        AnimeLanguage animeLanguageFromCode;
        Intrinsics.checkNotNullParameter(selectedLanguage, "selectedLanguage");
        Intrinsics.checkNotNullParameter(function0, "onPlayNow");
        Intrinsics.checkNotNullParameter(function1, "onCancel");
        Composer $composer2 = $composer.startRestartGroup(-1730056299);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(nextEpisodeNumber) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(secondsRemaining) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(selectedLanguage) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 16384 : 8192;
        }
        if ((i & 32) == 0) {
            if (($changed & 196608) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 131072 : 65536;
            }
            if ((i & 64) != 0) {
                if (($changed & 1572864) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(controlScale)) {
                        i5 = 1048576;
                    } else {
                        i5 = 524288;
                    }
                }
                if ((i & 128) != 0) {
                    if (($changed & User32.WS_CAPTION) == 0) {
                        i6 = $dirty;
                        if ($composer2.changed(verticalPadding)) {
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
                        if ((i & 32) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 64) != 0) {
                            controlScale = 1.0f;
                        }
                        if ((i & 128) != 0) {
                            verticalPadding = Dp.constructor-impl(13.0f);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1730056299, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CountdownOverlay (CountdownOverlay.kt:56)");
                        }
                        AnimeLanguage.Companion companion = AnimeLanguage.INSTANCE;
                        animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                        if (animeLanguageFromCode == null) {
                            animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                        }
                        AnimeLanguage lang = animeLanguageFromCode;
                        float arg0$iv = Dp.constructor-impl(320.0f);
                        float other$iv = controlScale;
                        float f = controlScale;
                        float f2 = verticalPadding;
                        CardKt.Card(SizeKt.width-3ABfNKs(modifier, Dp.constructor-impl((arg0$iv * other$iv) + 0.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, $composer2, 24582, 14), CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl(8.0f), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, $composer2, 1572870, 62), (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-1877074297, true, (v7, v8, v9) -> {
                            return CountdownOverlay_egy_3UM$lambda$0(r7, r8, r9, r10, r11, r12, r13, v7, v8, v9);
                        }, $composer2, 54), $composer2, 196608, 16);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier2 = modifier;
                        float f3 = controlScale;
                        float f4 = verticalPadding;
                        scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                            return CountdownOverlay_egy_3UM$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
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
                    if ((i & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 64) != 0) {
                        controlScale = 1.0f;
                    }
                    if ((i & 128) != 0) {
                        verticalPadding = Dp.constructor-impl(13.0f);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1730056299, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CountdownOverlay (CountdownOverlay.kt:56)");
                    }
                    AnimeLanguage.Companion companion2 = AnimeLanguage.INSTANCE;
                    animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                    if (animeLanguageFromCode == null) {
                        animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                    }
                    AnimeLanguage lang2 = animeLanguageFromCode;
                    float arg0$iv2 = Dp.constructor-impl(320.0f);
                    float other$iv2 = controlScale;
                    float f5 = controlScale;
                    float f6 = verticalPadding;
                    CardKt.Card(SizeKt.width-3ABfNKs(modifier, Dp.constructor-impl((arg0$iv2 * other$iv2) + 0.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, $composer2, 24582, 14), CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl(8.0f), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, $composer2, 1572870, 62), (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-1877074297, true, (v7, v8, v9) -> {
                        return CountdownOverlay_egy_3UM$lambda$0(r7, r8, r9, r10, r11, r12, r13, v7, v8, v9);
                    }, $composer2, 54), $composer2, 196608, 16);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier3 = modifier;
                    float f7 = controlScale;
                    float f8 = verticalPadding;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return CountdownOverlay_egy_3UM$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i4 = $dirty;
            i5 = 1572864;
            $dirty = i4 | i5;
            if ((i & 128) != 0) {
                if (($changed & User32.WS_CAPTION) == 0) {
                    i6 = $dirty;
                    if ($composer2.changed(verticalPadding)) {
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
                    if ((i & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 64) != 0) {
                        controlScale = 1.0f;
                    }
                    if ((i & 128) != 0) {
                        verticalPadding = Dp.constructor-impl(13.0f);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1730056299, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CountdownOverlay (CountdownOverlay.kt:56)");
                    }
                    AnimeLanguage.Companion companion3 = AnimeLanguage.INSTANCE;
                    animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                    if (animeLanguageFromCode == null) {
                        animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                    }
                    AnimeLanguage lang3 = animeLanguageFromCode;
                    float arg0$iv3 = Dp.constructor-impl(320.0f);
                    float other$iv3 = controlScale;
                    float f9 = controlScale;
                    float f10 = verticalPadding;
                    CardKt.Card(SizeKt.width-3ABfNKs(modifier, Dp.constructor-impl((arg0$iv3 * other$iv3) + 0.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, $composer2, 24582, 14), CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl(8.0f), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, $composer2, 1572870, 62), (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-1877074297, true, (v7, v8, v9) -> {
                        return CountdownOverlay_egy_3UM$lambda$0(r7, r8, r9, r10, r11, r12, r13, v7, v8, v9);
                    }, $composer2, 54), $composer2, 196608, 16);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier4 = modifier;
                    float f11 = controlScale;
                    float f12 = verticalPadding;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return CountdownOverlay_egy_3UM$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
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
                if ((i & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 64) != 0) {
                    controlScale = 1.0f;
                }
                if ((i & 128) != 0) {
                    verticalPadding = Dp.constructor-impl(13.0f);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1730056299, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CountdownOverlay (CountdownOverlay.kt:56)");
                }
                AnimeLanguage.Companion companion4 = AnimeLanguage.INSTANCE;
                animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                if (animeLanguageFromCode == null) {
                    animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                }
                AnimeLanguage lang4 = animeLanguageFromCode;
                float arg0$iv4 = Dp.constructor-impl(320.0f);
                float other$iv4 = controlScale;
                float f13 = controlScale;
                float f14 = verticalPadding;
                CardKt.Card(SizeKt.width-3ABfNKs(modifier, Dp.constructor-impl((arg0$iv4 * other$iv4) + 0.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, $composer2, 24582, 14), CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl(8.0f), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, $composer2, 1572870, 62), (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-1877074297, true, (v7, v8, v9) -> {
                    return CountdownOverlay_egy_3UM$lambda$0(r7, r8, r9, r10, r11, r12, r13, v7, v8, v9);
                }, $composer2, 54), $composer2, 196608, 16);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier5 = modifier;
                float f15 = controlScale;
                float f16 = verticalPadding;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return CountdownOverlay_egy_3UM$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
        }
        i2 = $dirty;
        i3 = 196608;
        $dirty = i2 | i3;
        if ((i & 64) != 0) {
            if (($changed & 1572864) == 0) {
                i4 = $dirty;
                if ($composer2.changed(controlScale)) {
                    i5 = 1048576;
                } else {
                    i5 = 524288;
                }
            }
            if ((i & 128) != 0) {
                if (($changed & User32.WS_CAPTION) == 0) {
                    i6 = $dirty;
                    if ($composer2.changed(verticalPadding)) {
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
                    if ((i & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 64) != 0) {
                        controlScale = 1.0f;
                    }
                    if ((i & 128) != 0) {
                        verticalPadding = Dp.constructor-impl(13.0f);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1730056299, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CountdownOverlay (CountdownOverlay.kt:56)");
                    }
                    AnimeLanguage.Companion companion5 = AnimeLanguage.INSTANCE;
                    animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                    if (animeLanguageFromCode == null) {
                        animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                    }
                    AnimeLanguage lang5 = animeLanguageFromCode;
                    float arg0$iv5 = Dp.constructor-impl(320.0f);
                    float other$iv5 = controlScale;
                    float f17 = controlScale;
                    float f18 = verticalPadding;
                    CardKt.Card(SizeKt.width-3ABfNKs(modifier, Dp.constructor-impl((arg0$iv5 * other$iv5) + 0.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, $composer2, 24582, 14), CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl(8.0f), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, $composer2, 1572870, 62), (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-1877074297, true, (v7, v8, v9) -> {
                        return CountdownOverlay_egy_3UM$lambda$0(r7, r8, r9, r10, r11, r12, r13, v7, v8, v9);
                    }, $composer2, 54), $composer2, 196608, 16);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier6 = modifier;
                    float f19 = controlScale;
                    float f110 = verticalPadding;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return CountdownOverlay_egy_3UM$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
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
                if ((i & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 64) != 0) {
                    controlScale = 1.0f;
                }
                if ((i & 128) != 0) {
                    verticalPadding = Dp.constructor-impl(13.0f);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1730056299, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CountdownOverlay (CountdownOverlay.kt:56)");
                }
                AnimeLanguage.Companion companion6 = AnimeLanguage.INSTANCE;
                animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                if (animeLanguageFromCode == null) {
                    animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                }
                AnimeLanguage lang6 = animeLanguageFromCode;
                float arg0$iv6 = Dp.constructor-impl(320.0f);
                float other$iv6 = controlScale;
                float f111 = controlScale;
                float f112 = verticalPadding;
                CardKt.Card(SizeKt.width-3ABfNKs(modifier, Dp.constructor-impl((arg0$iv6 * other$iv6) + 0.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, $composer2, 24582, 14), CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl(8.0f), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, $composer2, 1572870, 62), (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-1877074297, true, (v7, v8, v9) -> {
                    return CountdownOverlay_egy_3UM$lambda$0(r7, r8, r9, r10, r11, r12, r13, v7, v8, v9);
                }, $composer2, 54), $composer2, 196608, 16);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier7 = modifier;
                float f113 = controlScale;
                float f114 = verticalPadding;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return CountdownOverlay_egy_3UM$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
        }
        i4 = $dirty;
        i5 = 1572864;
        $dirty = i4 | i5;
        if ((i & 128) != 0) {
            if (($changed & User32.WS_CAPTION) == 0) {
                i6 = $dirty;
                if ($composer2.changed(verticalPadding)) {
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
                if ((i & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 64) != 0) {
                    controlScale = 1.0f;
                }
                if ((i & 128) != 0) {
                    verticalPadding = Dp.constructor-impl(13.0f);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1730056299, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CountdownOverlay (CountdownOverlay.kt:56)");
                }
                AnimeLanguage.Companion companion7 = AnimeLanguage.INSTANCE;
                animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                if (animeLanguageFromCode == null) {
                    animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                }
                AnimeLanguage lang7 = animeLanguageFromCode;
                float arg0$iv7 = Dp.constructor-impl(320.0f);
                float other$iv7 = controlScale;
                float f115 = controlScale;
                float f116 = verticalPadding;
                CardKt.Card(SizeKt.width-3ABfNKs(modifier, Dp.constructor-impl((arg0$iv7 * other$iv7) + 0.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, $composer2, 24582, 14), CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl(8.0f), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, $composer2, 1572870, 62), (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-1877074297, true, (v7, v8, v9) -> {
                    return CountdownOverlay_egy_3UM$lambda$0(r7, r8, r9, r10, r11, r12, r13, v7, v8, v9);
                }, $composer2, 54), $composer2, 196608, 16);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier8 = modifier;
                float f117 = controlScale;
                float f118 = verticalPadding;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return CountdownOverlay_egy_3UM$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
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
            if ((i & 32) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if ((i & 64) != 0) {
                controlScale = 1.0f;
            }
            if ((i & 128) != 0) {
                verticalPadding = Dp.constructor-impl(13.0f);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1730056299, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CountdownOverlay (CountdownOverlay.kt:56)");
            }
            AnimeLanguage.Companion companion8 = AnimeLanguage.INSTANCE;
            animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
            if (animeLanguageFromCode == null) {
                animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
            }
            AnimeLanguage lang8 = animeLanguageFromCode;
            float arg0$iv8 = Dp.constructor-impl(320.0f);
            float other$iv8 = controlScale;
            float f119 = controlScale;
            float f1110 = verticalPadding;
            CardKt.Card(SizeKt.width-3ABfNKs(modifier, Dp.constructor-impl((arg0$iv8 * other$iv8) + 0.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, $composer2, 24582, 14), CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl(8.0f), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, $composer2, 1572870, 62), (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-1877074297, true, (v7, v8, v9) -> {
                return CountdownOverlay_egy_3UM$lambda$0(r7, r8, r9, r10, r11, r12, r13, v7, v8, v9);
            }, $composer2, 54), $composer2, 196608, 16);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier9 = modifier;
            float f1111 = controlScale;
            float f1112 = verticalPadding;
            scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                return CountdownOverlay_egy_3UM$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1877074297, startOffset = 2573, endOffset = 6032)
    @Composable
    private static final Unit CountdownOverlay_egy_3UM$lambda$0(float $controlScale, float $verticalPadding, int $secondsRemaining, AnimeLanguage $lang, int $nextEpisodeNumber, Function0 $onPlayNow, Function0 $onCancel, ColumnScope $this$Card, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Object obj;
        Intrinsics.checkNotNullParameter($this$Card, "$this$Card");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1877074297, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CountdownOverlay.<anonymous> (CountdownOverlay.kt:67)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            float arg0$iv = Dp.constructor-impl(13.0f);
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(modifierFillMaxWidth$default, Dp.constructor-impl((arg0$iv * $controlScale) + 0.0f), $verticalPadding);
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv, $composer, 48);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            Modifier modifier$iv2 = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, (Object) null);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 0);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv2);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv3 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv2, $composer, 48);
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv3);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope = RowScopeInstance.INSTANCE;
            float arg0$iv2 = Dp.constructor-impl(20.0f);
            float f = Dp.constructor-impl((arg0$iv2 * $controlScale) + 0.0f);
            float arg0$iv3 = Dp.constructor-impl(14.0f);
            LanguageFlagIconKt.m1014LanguageFlagIconmkeQTyY($lang, null, f, Dp.constructor-impl((arg0$iv3 * $controlScale) + 0.0f), Dp.constructor-impl(2.0f), $composer, 24576, 2);
            Modifier modifier = Modifier.Companion;
            float arg0$iv4 = Dp.constructor-impl(6.0f);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(modifier, Dp.constructor-impl((arg0$iv4 * $controlScale) + 0.0f)), $composer, 0);
            long j = Color.Companion.getWhite-0d7_KjU();
            long arg0$iv5 = TextUnitKt.getSp(13);
            TextUnitKt.checkArithmetic--R2X_6o(arg0$iv5);
            TextKt.Text-Nvy7gAk("Episodio " + $nextEpisodeNumber, (Modifier) null, j, (TextAutoSize) null, TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv5), TextUnit.getValue-impl(arg0$iv5) * $controlScale), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1573248, 0, 262058);
            $composer.endNode();
            String str = $secondsRemaining > 0 ? "inicia en " + $secondsRemaining + "s" : "Cambiando...";
            long j2 = $secondsRemaining > 0 ? Color.Companion.getGray-0d7_KjU() : $lang.m548getPrimaryColor0d7_KjU();
            long arg0$iv6 = TextUnitKt.getSp(13);
            TextUnitKt.checkArithmetic--R2X_6o(arg0$iv6);
            TextKt.Text-Nvy7gAk(str, (Modifier) null, j2, (TextAutoSize) null, TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv6), TextUnit.getValue-impl(arg0$iv6) * $controlScale), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262122);
            $composer.endNode();
            Modifier modifier2 = Modifier.Companion;
            float arg0$iv7 = Dp.constructor-impl(12.0f);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(modifier2, Dp.constructor-impl((arg0$iv7 * $controlScale) + 0.0f)), $composer, 0);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            Modifier modifier3 = Modifier.Companion;
            float arg0$iv8 = Dp.constructor-impl(50.0f);
            Modifier modifier$iv4 = SizeKt.size-3ABfNKs(modifier3, Dp.constructor-impl((arg0$iv8 * $controlScale) + 0.0f));
            MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer, modifier$iv4);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv4);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, Integer.valueOf(compositeKeyHash$iv$iv4), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            boolean invalid$iv = $composer.changed($secondsRemaining);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return CountdownOverlay_egy_3UM$lambda$0$0$1$0$0(r0);
                };
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            long jM548getPrimaryColor0d7_KjU = $lang.m548getPrimaryColor0d7_KjU();
            float arg0$iv9 = Dp.constructor-impl(3.0f);
            ProgressIndicatorKt.CircularProgressIndicator-IyT6zlY((Function0) obj, modifierFillMaxSize$default, jM548getPrimaryColor0d7_KjU, Dp.constructor-impl((arg0$iv9 * $controlScale) + 0.0f), Color.copy-wmQWz5c$default(Color.Companion.getGray-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0, 0.0f, $composer, 24624, 96);
            String strValueOf = String.valueOf($secondsRemaining);
            long j3 = Color.Companion.getWhite-0d7_KjU();
            long arg0$iv10 = TextUnitKt.getSp(18);
            TextUnitKt.checkArithmetic--R2X_6o(arg0$iv10);
            TextKt.Text-Nvy7gAk(strValueOf, (Modifier) null, j3, (TextAutoSize) null, TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv10), TextUnit.getValue-impl(arg0$iv10) * $controlScale), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1573248, 0, 262058);
            $composer.endNode();
            Modifier modifier4 = Modifier.Companion;
            float arg0$iv11 = Dp.constructor-impl(12.0f);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(modifier4, Dp.constructor-impl((arg0$iv11 * $controlScale) + 0.0f)), $composer, 0);
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getEnd();
            Arrangement arrangement = Arrangement.INSTANCE;
            float arg0$iv12 = Dp.constructor-impl(6.0f);
            Arrangement.Vertical verticalArrangement$iv2 = arrangement.spacedBy-0680j_4(Dp.constructor-impl((arg0$iv12 * $controlScale) + 0.0f));
            Modifier modifier$iv5 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, 48);
            int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer, modifier$iv5);
            Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv5);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, Integer.valueOf(compositeKeyHash$iv$iv5), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            ButtonColors buttonColors = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88($lang.m548getPrimaryColor0d7_KjU(), 0L, 0L, 0L, $composer, 24576, 14);
            Modifier modifier5 = Modifier.Companion;
            float arg0$iv13 = Dp.constructor-impl(32.0f);
            Modifier modifier6 = SizeKt.height-3ABfNKs(modifier5, Dp.constructor-impl((arg0$iv13 * $controlScale) + 0.0f));
            float arg0$iv14 = Dp.constructor-impl(100.0f);
            ButtonKt.Button($onPlayNow, SizeKt.width-3ABfNKs(modifier6, Dp.constructor-impl((arg0$iv14 * $controlScale) + 0.0f)), false, (Shape) null, buttonColors, (ButtonElevation) null, (BorderStroke) null, PaddingKt.PaddingValues-YgX7TsA$default(Dp.constructor-impl(8.0f), 0.0f, 2, (Object) null), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1403261368, true, (v1, v2, v3) -> {
                return CountdownOverlay_egy_3UM$lambda$0$0$2$0(r11, v1, v2, v3);
            }, $composer, 54), $composer, 817889280, 364);
            Modifier modifier7 = Modifier.Companion;
            float arg0$iv15 = Dp.constructor-impl(28.0f);
            ButtonKt.TextButton($onCancel, SizeKt.height-3ABfNKs(modifier7, Dp.constructor-impl((arg0$iv15 * $controlScale) + 0.0f)), false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, PaddingKt.PaddingValues-YgX7TsA$default(Dp.constructor-impl(8.0f), 0.0f, 2, (Object) null), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1916878357, true, (v1, v2, v3) -> {
                return CountdownOverlay_egy_3UM$lambda$0$0$2$1(r11, v1, v2, v3);
            }, $composer, 54), $composer, 817889280, 380);
            $composer.endNode();
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final float CountdownOverlay_egy_3UM$lambda$0$0$1$0$0(int $secondsRemaining) {
        return 1.0f - ($secondsRemaining / COUNTDOWN_TOTAL_SECONDS);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1403261368, startOffset = 5241, endOffset = 5643)
    @Composable
    private static final Unit CountdownOverlay_egy_3UM$lambda$0$0$2$0(float $controlScale, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1403261368, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CountdownOverlay.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CountdownOverlay.kt:127)");
            }
            ImageVector playArrow = PlayArrowKt.getPlayArrow(Icons.INSTANCE.getDefault());
            Modifier modifier = Modifier.Companion;
            float arg0$iv = Dp.constructor-impl(14.0f);
            IconKt.Icon-ww6aTOc(playArrow, (String) null, SizeKt.size-3ABfNKs(modifier, Dp.constructor-impl((arg0$iv * $controlScale) + 0.0f)), 0L, $composer, 48, 8);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer, 6);
            TextKt.Text-Nvy7gAk("Ahora", (Modifier) null, 0L, (TextAutoSize) null, TextUnitKt.getSp(RangesKt.coerceAtLeast(12.0f * $controlScale, COUNTDOWN_TOTAL_SECONDS)), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262126);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1916878357, startOffset = 5871, endOffset = 6002)
    @Composable
    private static final Unit CountdownOverlay_egy_3UM$lambda$0$0$2$1(float $controlScale, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1916878357, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CountdownOverlay.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CountdownOverlay.kt:140)");
            }
            TextKt.Text-Nvy7gAk("Cancelar", (Modifier) null, Color.Companion.getGray-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(RangesKt.coerceAtLeast(11.0f * $controlScale, COUNTDOWN_TOTAL_SECONDS)), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 390, 0, 262122);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
