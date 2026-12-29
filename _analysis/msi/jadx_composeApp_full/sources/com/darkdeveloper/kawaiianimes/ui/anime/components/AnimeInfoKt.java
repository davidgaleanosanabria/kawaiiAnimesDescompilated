package com.darkdeveloper.kawaiianimes.ui.anime.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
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
import androidx.compose.material3.MaterialTheme;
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
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import com.darkdeveloper.kawaiianimes.ui.util.FormatUtilsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AnimeInfo.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/components/AnimeInfoKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a1\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0006\u001aE\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0003b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"AnimeInfo", "", "anime", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "InfoItem", "label", "", "value", "labelSize", "Landroidx/compose/ui/unit/TextUnit;", "dataSize", "InfoItem-uu3mCfQ", "(Ljava/lang/String;Ljava/lang/String;JJLandroidx/compose/runtime/Composer;II)V", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nAnimeInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeInfo.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/components/AnimeInfoKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,110:1\n87#2:111\n84#2,9:112\n87#2:178\n84#2,9:179\n94#2:213\n87#2:214\n84#2,9:215\n94#2:249\n87#2:256\n84#2,9:257\n94#2:291\n94#2:295\n81#3,6:121\n88#3,6:136\n81#3,6:156\n88#3,6:171\n81#3,6:188\n88#3,6:203\n96#3:212\n81#3,6:224\n88#3,6:239\n96#3:248\n96#3:252\n81#3,6:266\n88#3,6:281\n96#3:290\n96#3:294\n402#4,9:127\n411#4:142\n402#4,9:162\n411#4:177\n402#4,9:194\n411#4,3:209\n402#4,9:230\n411#4,3:245\n412#4,2:250\n402#4,9:272\n411#4,3:287\n412#4,2:292\n142#5:143\n142#5:144\n142#5:145\n142#5:146\n142#5:254\n142#5:255\n142#5:296\n99#6:147\n97#6,8:148\n106#6:253\n*S KotlinDebug\n*F\n+ 1 AnimeInfo.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/components/AnimeInfoKt\n*L\n46#1:111\n46#1:112,9\n64#1:178\n64#1:179,9\n64#1:213\n68#1:214\n68#1:215,9\n68#1:249\n75#1:256\n75#1:257,9\n75#1:291\n46#1:295\n46#1:121,6\n46#1:136,6\n56#1:156,6\n56#1:171,6\n64#1:188,6\n64#1:203,6\n64#1:212\n68#1:224,6\n68#1:239,6\n68#1:248\n56#1:252\n75#1:266,6\n75#1:281,6\n75#1:290\n46#1:294\n46#1:127,9\n46#1:142\n56#1:162,9\n56#1:177\n64#1:194,9\n64#1:209,3\n68#1:230,9\n68#1:245,3\n56#1:250,2\n75#1:272,9\n75#1:287,3\n46#1:292,2\n52#1:143\n59#1:144\n61#1:145\n62#1:146\n78#1:254\n80#1:255\n108#1:296\n56#1:147\n56#1:148,8\n56#1:253\n*E\n"})
public final class AnimeInfoKt {
    private static final Unit InfoItem_uu3mCfQ$lambda$0(String $label, String $value, long $labelSize, long $dataSize, int $$changed, int $$default, Composer $composer, int $force) {
        m769InfoItemuu3mCfQ($label, $value, $labelSize, $dataSize, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0084  */
    /* JADX WARN: Code duplicated, block: B:29:0x008c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0095  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:54:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:57:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:60:0x01f9 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 12988591, startOffset = 3992, endOffset = 4474)
    @Composable
    /* JADX INFO: renamed from: InfoItem-uu3mCfQ, reason: not valid java name */
    private static final void m769InfoItemuu3mCfQ(String label, String value, long labelSize, long dataSize, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer $composer2 = $composer.startRestartGroup(12988591);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(value) ? 32 : 16;
        }
        if ((i & 4) == 0) {
            if (($changed & 384) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(labelSize) ? 256 : 128;
            }
            if ((i & 8) != 0) {
                if (($changed & 3072) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(dataSize)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                }
                if (($dirty & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 4) != 0) {
                        labelSize = TextUnitKt.getSp(14);
                    }
                    if ((i & 8) != 0) {
                        dataSize = TextUnitKt.getSp(12);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(12988591, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.InfoItem (AnimeInfo.kt:96)");
                    }
                    TextKt.Text-Nvy7gAk(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnSurface-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyLarge(), 0L, labelSize, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 14 & $dirty, 0, 131066);
                    TextKt.Text-Nvy7gAk(value, (Modifier) null, Color.Companion.getGray-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), 0L, dataSize, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 384 | (14 & ($dirty >> 3)), 0, 131066);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    long j = labelSize;
                    long j2 = dataSize;
                    scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                        return InfoItem_uu3mCfQ$lambda$0(r1, r2, r3, r4, r5, r6, v6, v7);
                    });
                }
            }
            i4 = $dirty;
            i5 = 3072;
            $dirty = i4 | i5;
            if (($dirty & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 4) != 0) {
                    labelSize = TextUnitKt.getSp(14);
                }
                if ((i & 8) != 0) {
                    dataSize = TextUnitKt.getSp(12);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(12988591, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.InfoItem (AnimeInfo.kt:96)");
                }
                TextKt.Text-Nvy7gAk(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnSurface-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyLarge(), 0L, labelSize, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 14 & $dirty, 0, 131066);
                TextKt.Text-Nvy7gAk(value, (Modifier) null, Color.Companion.getGray-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), 0L, dataSize, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 384 | (14 & ($dirty >> 3)), 0, 131066);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                long j3 = labelSize;
                long j4 = dataSize;
                scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                    return InfoItem_uu3mCfQ$lambda$0(r1, r2, r3, r4, r5, r6, v6, v7);
                });
            }
        }
        i2 = $dirty;
        i3 = 384;
        $dirty = i2 | i3;
        if ((i & 8) != 0) {
            if (($changed & 3072) == 0) {
                i4 = $dirty;
                if ($composer2.changed(dataSize)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
            }
            if (($dirty & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 4) != 0) {
                    labelSize = TextUnitKt.getSp(14);
                }
                if ((i & 8) != 0) {
                    dataSize = TextUnitKt.getSp(12);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(12988591, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.InfoItem (AnimeInfo.kt:96)");
                }
                TextKt.Text-Nvy7gAk(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnSurface-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyLarge(), 0L, labelSize, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 14 & $dirty, 0, 131066);
                TextKt.Text-Nvy7gAk(value, (Modifier) null, Color.Companion.getGray-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), 0L, dataSize, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 384 | (14 & ($dirty >> 3)), 0, 131066);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                long j5 = labelSize;
                long j6 = dataSize;
                scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                    return InfoItem_uu3mCfQ$lambda$0(r1, r2, r3, r4, r5, r6, v6, v7);
                });
            }
        }
        i4 = $dirty;
        i5 = 3072;
        $dirty = i4 | i5;
        if (($dirty & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 4) != 0) {
                labelSize = TextUnitKt.getSp(14);
            }
            if ((i & 8) != 0) {
                dataSize = TextUnitKt.getSp(12);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(12988591, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.InfoItem (AnimeInfo.kt:96)");
            }
            TextKt.Text-Nvy7gAk(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnSurface-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyLarge(), 0L, labelSize, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 14 & $dirty, 0, 131066);
            TextKt.Text-Nvy7gAk(value, (Modifier) null, Color.Companion.getGray-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), 0L, dataSize, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 384 | (14 & ($dirty >> 3)), 0, 131066);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            long j7 = labelSize;
            long j8 = dataSize;
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return InfoItem_uu3mCfQ$lambda$0(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x07a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0074  */
    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    /* JADX WARN: Code duplicated, block: B:28:0x0085  */
    /* JADX WARN: Code duplicated, block: B:30:0x008c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0099  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:43:0x0170  */
    /* JADX WARN: Code duplicated, block: B:46:0x0184  */
    /* JADX WARN: Code duplicated, block: B:47:0x0190  */
    /* JADX WARN: Code duplicated, block: B:50:0x0264  */
    /* JADX WARN: Code duplicated, block: B:52:0x0312  */
    /* JADX WARN: Code duplicated, block: B:55:0x0326  */
    /* JADX WARN: Code duplicated, block: B:56:0x0332  */
    /* JADX WARN: Code duplicated, block: B:59:0x0401  */
    /* JADX WARN: Code duplicated, block: B:62:0x0415  */
    /* JADX WARN: Code duplicated, block: B:63:0x0421  */
    /* JADX WARN: Code duplicated, block: B:66:0x049c  */
    /* JADX WARN: Code duplicated, block: B:69:0x0522  */
    /* JADX WARN: Code duplicated, block: B:72:0x0536  */
    /* JADX WARN: Code duplicated, block: B:73:0x0542  */
    /* JADX WARN: Code duplicated, block: B:76:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:78:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:80:0x068b  */
    /* JADX WARN: Code duplicated, block: B:83:0x069f  */
    /* JADX WARN: Code duplicated, block: B:84:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:87:0x0726  */
    /* JADX WARN: Code duplicated, block: B:90:0x073f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0780  */
    /* JADX WARN: Code duplicated, block: B:98:0x0790  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1508980417, startOffset = 1291, endOffset = 3970)
    @Composable
    private static void AnimeInfo(Anime anime, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        boolean z2;
        boolean isWide;
        long labelSize;
        long dataSize;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        String nameAlternative;
        String rating;
        Function0 factory$iv$iv$iv3;
        Function0 factory$iv$iv$iv4;
        String rating2;
        Function0 factory$iv$iv$iv5;
        String nameAlternative2;
        Intrinsics.checkNotNullParameter(anime, "anime");
        Composer $composer2 = $composer.startRestartGroup(-1508980417);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(anime) : $composer2.changedInstance(anime) ? 4 : 2;
        }
        if ((i & 2) == 0) {
            if (($changed & 48) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 32 : 16;
            }
            if (($dirty & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 2) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1508980417, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.AnimeInfo (AnimeInfo.kt:37)");
                }
                Dimens dimens = Dimens.INSTANCE;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1852953550, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.isCompactWindow (Dimens.kt:137)");
                }
                if (Dimens.layoutInfo($composer2, 6).isCompactWidth()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                isWide = z2;
                long titleSize = Dimens.INSTANCE.m1855sectionTitleSize5XXgJZs($composer2, 6);
                labelSize = Dimens.INSTANCE.m1860overviewTextSize5XXgJZs($composer2, 6);
                dataSize = Dimens.INSTANCE.m1859subtitleTextSize5XXgJZs($composer2, 6);
                Modifier modifier$iv = modifier;
                int $changed$iv = 14 & ($dirty >> 3);
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, (14 & ($changed$iv >> 3)) | (112 & ($changed$iv >> 3)));
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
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
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk("Datos Sobre el Anime", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleMedium(), 0L, titleSize, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 6, 0, 131066);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                if (isWide) {
                    $composer2.startReplaceGroup(-1962794875);
                    Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(12.0f), Dp.constructor-impl(15.0f));
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(24.0f));
                    Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                    MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 6);
                    int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                    factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv3);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                    RowScope $this$AnimeInfo_u24lambda_u240_u240 = RowScopeInstance.INSTANCE;
                    Modifier modifier$iv3 = RowScope.weight$default($this$AnimeInfo_u24lambda_u240_u240, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 0);
                    int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                    factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv4);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                    m769InfoItemuu3mCfQ("Titulo", anime.getName(), labelSize, dataSize, $composer2, 6, 0);
                    rating2 = anime.getRating();
                    if (rating2 == null) {
                        rating2 = "—";
                    }
                    m769InfoItemuu3mCfQ("Clasificación", rating2, labelSize, dataSize, $composer2, 6, 0);
                    $composer2.endNode();
                    Modifier modifier$iv4 = RowScope.weight$default($this$AnimeInfo_u24lambda_u240_u240, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer2, 0);
                    int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
                    factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv5);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, Integer.valueOf(compositeKeyHash$iv$iv4), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                    nameAlternative2 = anime.getNameAlternative();
                    if (nameAlternative2 == null) {
                        nameAlternative2 = "—";
                    }
                    m769InfoItemuu3mCfQ("Titulos Alternativos", nameAlternative2, labelSize, dataSize, $composer2, 6, 0);
                    m769InfoItemuu3mCfQ("Fecha de estreno", FormatUtilsKt.dateEsp(anime.getAired()), labelSize, dataSize, $composer2, 6, 0);
                    $composer2.endNode();
                    $composer2.endNode();
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1961729095);
                    Modifier modifier$iv5 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(12.0f), Dp.constructor-impl(15.0f));
                    Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer2, 0);
                    int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
                    factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv2);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, Integer.valueOf(compositeKeyHash$iv$iv5), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
                    m769InfoItemuu3mCfQ("Titulo", anime.getName(), labelSize, dataSize, $composer2, 6, 0);
                    nameAlternative = anime.getNameAlternative();
                    if (nameAlternative == null) {
                        nameAlternative = "—";
                    }
                    m769InfoItemuu3mCfQ("Titulos Alternativos", nameAlternative, labelSize, dataSize, $composer2, 6, 0);
                    rating = anime.getRating();
                    if (rating == null) {
                        rating = "—";
                    }
                    m769InfoItemuu3mCfQ("Clasificación", rating, labelSize, dataSize, $composer2, 6, 0);
                    m769InfoItemuu3mCfQ("Fecha de estreno", FormatUtilsKt.dateEsp(anime.getAired()), labelSize, dataSize, $composer2, 6, 0);
                    $composer2.endNode();
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                    return AnimeInfo$lambda$1(r1, r2, r3, r4, v4, v5);
                });
            }
        }
        i2 = $dirty;
        i3 = 48;
        $dirty = i2 | i3;
        if (($dirty & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 2) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1508980417, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.AnimeInfo (AnimeInfo.kt:37)");
            }
            Dimens dimens2 = Dimens.INSTANCE;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1852953550, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.isCompactWindow (Dimens.kt:137)");
            }
            if (Dimens.layoutInfo($composer2, 6).isCompactWidth()) {
                z2 = true;
            } else {
                z2 = false;
            }
            isWide = z2;
            long titleSize2 = Dimens.INSTANCE.m1855sectionTitleSize5XXgJZs($composer2, 6);
            labelSize = Dimens.INSTANCE.m1860overviewTextSize5XXgJZs($composer2, 6);
            dataSize = Dimens.INSTANCE.m1859subtitleTextSize5XXgJZs($composer2, 6);
            Modifier modifier$iv6 = modifier;
            int $changed$iv2 = 14 & ($dirty >> 3);
            Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv5 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer2, (14 & ($changed$iv2 >> 3)) | (112 & ($changed$iv2 >> 3)));
            int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, Integer.valueOf(compositeKeyHash$iv$iv6), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope5 = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk("Datos Sobre el Anime", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleMedium(), 0L, titleSize2, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 6, 0, 131066);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
            if (isWide) {
                $composer2.startReplaceGroup(-1962794875);
                Modifier modifier$iv7 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(12.0f), Dp.constructor-impl(15.0f));
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(24.0f));
                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 6);
                int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv3);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, Integer.valueOf(compositeKeyHash$iv$iv7), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                RowScope $this$AnimeInfo_u24lambda_u240_u241 = RowScopeInstance.INSTANCE;
                Modifier modifier$iv8 = RowScope.weight$default($this$AnimeInfo_u24lambda_u240_u241, Modifier.Companion, 1.0f, false, 2, (Object) null);
                Arrangement.Vertical verticalArrangement$iv6 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv6 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv8 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv6, horizontalAlignment$iv6, $composer2, 0);
                int compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv4);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, Integer.valueOf(compositeKeyHash$iv$iv8), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope6 = ColumnScopeInstance.INSTANCE;
                m769InfoItemuu3mCfQ("Titulo", anime.getName(), labelSize, dataSize, $composer2, 6, 0);
                rating2 = anime.getRating();
                if (rating2 == null) {
                    rating2 = "—";
                }
                m769InfoItemuu3mCfQ("Clasificación", rating2, labelSize, dataSize, $composer2, 6, 0);
                $composer2.endNode();
                Modifier modifier$iv9 = RowScope.weight$default($this$AnimeInfo_u24lambda_u240_u241, Modifier.Companion, 1.0f, false, 2, (Object) null);
                Arrangement.Vertical verticalArrangement$iv7 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv7 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv9 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv7, horizontalAlignment$iv7, $composer2, 0);
                int compositeKeyHash$iv$iv9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv9 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer2, modifier$iv9);
                factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv5);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv9 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, Integer.valueOf(compositeKeyHash$iv$iv9), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv9, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope7 = ColumnScopeInstance.INSTANCE;
                nameAlternative2 = anime.getNameAlternative();
                if (nameAlternative2 == null) {
                    nameAlternative2 = "—";
                }
                m769InfoItemuu3mCfQ("Titulos Alternativos", nameAlternative2, labelSize, dataSize, $composer2, 6, 0);
                m769InfoItemuu3mCfQ("Fecha de estreno", FormatUtilsKt.dateEsp(anime.getAired()), labelSize, dataSize, $composer2, 6, 0);
                $composer2.endNode();
                $composer2.endNode();
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1961729095);
                Modifier modifier$iv10 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(12.0f), Dp.constructor-impl(15.0f));
                Arrangement.Vertical verticalArrangement$iv8 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv8 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv10 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv8, horizontalAlignment$iv8, $composer2, 0);
                int compositeKeyHash$iv$iv10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv10 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer2, modifier$iv10);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv2);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv10 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, Integer.valueOf(compositeKeyHash$iv$iv10), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv10, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope8 = ColumnScopeInstance.INSTANCE;
                m769InfoItemuu3mCfQ("Titulo", anime.getName(), labelSize, dataSize, $composer2, 6, 0);
                nameAlternative = anime.getNameAlternative();
                if (nameAlternative == null) {
                    nameAlternative = "—";
                }
                m769InfoItemuu3mCfQ("Titulos Alternativos", nameAlternative, labelSize, dataSize, $composer2, 6, 0);
                rating = anime.getRating();
                if (rating == null) {
                    rating = "—";
                }
                m769InfoItemuu3mCfQ("Clasificación", rating, labelSize, dataSize, $composer2, 6, 0);
                m769InfoItemuu3mCfQ("Fecha de estreno", FormatUtilsKt.dateEsp(anime.getAired()), labelSize, dataSize, $composer2, 6, 0);
                $composer2.endNode();
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return AnimeInfo$lambda$1(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0085  */
    /* JADX WARN: Code duplicated, block: B:25:0x0089  */
    /* JADX WARN: Code duplicated, block: B:28:0x0096  */
    /* JADX WARN: Code duplicated, block: B:30:0x009d  */
    /* JADX WARN: Code duplicated, block: B:33:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:43:0x0181  */
    /* JADX WARN: Code duplicated, block: B:46:0x0195  */
    /* JADX WARN: Code duplicated, block: B:47:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:50:0x0275  */
    /* JADX WARN: Code duplicated, block: B:52:0x0323  */
    /* JADX WARN: Code duplicated, block: B:55:0x0337  */
    /* JADX WARN: Code duplicated, block: B:56:0x0343  */
    /* JADX WARN: Code duplicated, block: B:59:0x0412  */
    /* JADX WARN: Code duplicated, block: B:62:0x0426  */
    /* JADX WARN: Code duplicated, block: B:63:0x0432  */
    /* JADX WARN: Code duplicated, block: B:66:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:69:0x0533  */
    /* JADX WARN: Code duplicated, block: B:72:0x0547  */
    /* JADX WARN: Code duplicated, block: B:73:0x0553  */
    /* JADX WARN: Code duplicated, block: B:76:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:78:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:80:0x069c  */
    /* JADX WARN: Code duplicated, block: B:83:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:84:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:87:0x0737  */
    /* JADX WARN: Code duplicated, block: B:90:0x0750  */
    /* JADX WARN: Code duplicated, block: B:95:0x0791  */
    /* JADX WARN: Code duplicated, block: B:98:0x07a1  */
    private static final Unit AnimeInfo$lambda$1(Anime $anime, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        int i;
        int i2;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        boolean z2;
        boolean z3;
        long jM1860overviewTextSize5XXgJZs;
        long jM1859subtitleTextSize5XXgJZs;
        Function0 constructor;
        Function0 constructor2;
        String nameAlternative;
        String rating;
        Function0 constructor3;
        Function0 constructor4;
        String rating2;
        Function0 constructor5;
        String nameAlternative2;
        int iUpdateChangedFlags = RecomposeScopeImplKt.updateChangedFlags($$changed | 1);
        Modifier modifier = $modifier;
        Intrinsics.checkNotNullParameter($anime, "anime");
        Composer composerStartRestartGroup = $composer.startRestartGroup(-1508980417);
        int i3 = iUpdateChangedFlags;
        if ((iUpdateChangedFlags & 6) == 0) {
            i3 |= (iUpdateChangedFlags & 8) == 0 ? composerStartRestartGroup.changed($anime) : composerStartRestartGroup.changedInstance($anime) ? 4 : 2;
        }
        if (($$default & 2) == 0) {
            if ((iUpdateChangedFlags & 48) == 0) {
                i = i3;
                i2 = composerStartRestartGroup.changed(modifier) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                if (($$default & 2) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1508980417, i3, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.AnimeInfo (AnimeInfo.kt:37)");
                }
                Dimens dimens = Dimens.INSTANCE;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1852953550, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.isCompactWindow (Dimens.kt:137)");
                }
                if (Dimens.layoutInfo(composerStartRestartGroup, 6).isCompactWidth()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                z3 = z2;
                long jM1855sectionTitleSize5XXgJZs = Dimens.INSTANCE.m1855sectionTitleSize5XXgJZs(composerStartRestartGroup, 6);
                jM1860overviewTextSize5XXgJZs = Dimens.INSTANCE.m1860overviewTextSize5XXgJZs(composerStartRestartGroup, 6);
                jM1859subtitleTextSize5XXgJZs = Dimens.INSTANCE.m1859subtitleTextSize5XXgJZs(composerStartRestartGroup, 6);
                int i4 = 14 & (i3 >> 3);
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, (14 & (i4 >> 3)) | (112 & (i4 >> 3)));
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
                constructor = ComposeUiNode.Companion.getConstructor();
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composer = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer, Integer.valueOf(iHashCode), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk("Datos Sobre el Anime", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getTitleMedium(), 0L, jM1855sectionTitleSize5XXgJZs, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), composerStartRestartGroup, 6, 0, 131066);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), composerStartRestartGroup, 6);
                if (z3) {
                    composerStartRestartGroup.startReplaceGroup(-1962794875);
                    Modifier modifier2 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0f))), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(12.0f), Dp.constructor-impl(15.0f));
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(24.0f)), Alignment.Companion.getTop(), composerStartRestartGroup, 6);
                    int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier2);
                    constructor3 = ComposeUiNode.Companion.getConstructor();
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor3);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composer2 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer2, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer2, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl(composer2, Integer.valueOf(iHashCode2), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl(composer2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl(composer2, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope = RowScopeInstance.INSTANCE;
                    Modifier modifierWeight$default = RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
                    int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default);
                    constructor4 = ComposeUiNode.Companion.getConstructor();
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor4);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composer3 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer3, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl(composer3, Integer.valueOf(iHashCode3), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl(composer3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl(composer3, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                    m769InfoItemuu3mCfQ("Titulo", $anime.getName(), jM1860overviewTextSize5XXgJZs, jM1859subtitleTextSize5XXgJZs, composerStartRestartGroup, 6, 0);
                    rating2 = $anime.getRating();
                    if (rating2 == null) {
                        rating2 = "—";
                    }
                    m769InfoItemuu3mCfQ("Clasificación", rating2, jM1860overviewTextSize5XXgJZs, jM1859subtitleTextSize5XXgJZs, composerStartRestartGroup, 6, 0);
                    composerStartRestartGroup.endNode();
                    Modifier modifierWeight$default2 = RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
                    int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default2);
                    constructor5 = ComposeUiNode.Companion.getConstructor();
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor5);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composer4 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer4, measurePolicyColumnMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer4, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl(composer4, Integer.valueOf(iHashCode4), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl(composer4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl(composer4, modifierMaterializeModifier4, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                    nameAlternative2 = $anime.getNameAlternative();
                    if (nameAlternative2 == null) {
                        nameAlternative2 = "—";
                    }
                    m769InfoItemuu3mCfQ("Titulos Alternativos", nameAlternative2, jM1860overviewTextSize5XXgJZs, jM1859subtitleTextSize5XXgJZs, composerStartRestartGroup, 6, 0);
                    m769InfoItemuu3mCfQ("Fecha de estreno", FormatUtilsKt.dateEsp($anime.getAired()), jM1860overviewTextSize5XXgJZs, jM1859subtitleTextSize5XXgJZs, composerStartRestartGroup, 6, 0);
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1961729095);
                    Modifier modifier3 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0f))), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(12.0f), Dp.constructor-impl(15.0f));
                    MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
                    int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier3);
                    constructor2 = ComposeUiNode.Companion.getConstructor();
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composer5 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer5, measurePolicyColumnMeasurePolicy4, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer5, currentCompositionLocalMap5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl(composer5, Integer.valueOf(iHashCode5), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl(composer5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl(composer5, modifierMaterializeModifier5, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
                    m769InfoItemuu3mCfQ("Titulo", $anime.getName(), jM1860overviewTextSize5XXgJZs, jM1859subtitleTextSize5XXgJZs, composerStartRestartGroup, 6, 0);
                    nameAlternative = $anime.getNameAlternative();
                    if (nameAlternative == null) {
                        nameAlternative = "—";
                    }
                    m769InfoItemuu3mCfQ("Titulos Alternativos", nameAlternative, jM1860overviewTextSize5XXgJZs, jM1859subtitleTextSize5XXgJZs, composerStartRestartGroup, 6, 0);
                    rating = $anime.getRating();
                    if (rating == null) {
                        rating = "—";
                    }
                    m769InfoItemuu3mCfQ("Clasificación", rating, jM1860overviewTextSize5XXgJZs, jM1859subtitleTextSize5XXgJZs, composerStartRestartGroup, 6, 0);
                    m769InfoItemuu3mCfQ("Fecha de estreno", FormatUtilsKt.dateEsp($anime.getAired()), jM1860overviewTextSize5XXgJZs, jM1859subtitleTextSize5XXgJZs, composerStartRestartGroup, 6, 0);
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceGroup();
                }
                composerStartRestartGroup.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier4 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                    return AnimeInfo$lambda$1(r1, r2, r3, r4, v4, v5);
                });
            }
            return Unit.INSTANCE;
        }
        i = i3;
        i2 = 48;
        i3 = i | i2;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            if (($$default & 2) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1508980417, i3, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.AnimeInfo (AnimeInfo.kt:37)");
            }
            Dimens dimens2 = Dimens.INSTANCE;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1852953550, 6, -1, "com.darkdeveloper.kawaiianimes.ui.theme.Dimens.isCompactWindow (Dimens.kt:137)");
            }
            if (Dimens.layoutInfo(composerStartRestartGroup, 6).isCompactWidth()) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = z2;
            long jM1855sectionTitleSize5XXgJZs2 = Dimens.INSTANCE.m1855sectionTitleSize5XXgJZs(composerStartRestartGroup, 6);
            jM1860overviewTextSize5XXgJZs = Dimens.INSTANCE.m1860overviewTextSize5XXgJZs(composerStartRestartGroup, 6);
            jM1859subtitleTextSize5XXgJZs = Dimens.INSTANCE.m1859subtitleTextSize5XXgJZs(composerStartRestartGroup, 6);
            int i5 = 14 & (i3 >> 3);
            MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, (14 & (i5 >> 3)) | (112 & (i5 >> 3)));
            int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
            constructor = ComposeUiNode.Companion.getConstructor();
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composer6 = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer6, measurePolicyColumnMeasurePolicy5, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer6, currentCompositionLocalMap6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(composer6, Integer.valueOf(iHashCode6), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(composer6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(composer6, modifierMaterializeModifier6, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope5 = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk("Datos Sobre el Anime", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getTitleMedium(), 0L, jM1855sectionTitleSize5XXgJZs2, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), composerStartRestartGroup, 6, 0, 131066);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), composerStartRestartGroup, 6);
            if (z3) {
                composerStartRestartGroup.startReplaceGroup(-1962794875);
                Modifier modifier5 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0f))), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(12.0f), Dp.constructor-impl(15.0f));
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(24.0f)), Alignment.Companion.getTop(), composerStartRestartGroup, 6);
                int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier5);
                constructor3 = ComposeUiNode.Companion.getConstructor();
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor3);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composer7 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer7, measurePolicyRowMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer7, currentCompositionLocalMap7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer7, Integer.valueOf(iHashCode7), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer7, modifierMaterializeModifier7, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope2 = RowScopeInstance.INSTANCE;
                Modifier modifierWeight$default3 = RowScope.weight$default(rowScope2, Modifier.Companion, 1.0f, false, 2, (Object) null);
                MeasurePolicy measurePolicyColumnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
                int iHashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default3);
                constructor4 = ComposeUiNode.Companion.getConstructor();
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor4);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composer8 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer8, measurePolicyColumnMeasurePolicy6, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer8, currentCompositionLocalMap8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer8, Integer.valueOf(iHashCode8), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer8, modifierMaterializeModifier8, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope6 = ColumnScopeInstance.INSTANCE;
                m769InfoItemuu3mCfQ("Titulo", $anime.getName(), jM1860overviewTextSize5XXgJZs, jM1859subtitleTextSize5XXgJZs, composerStartRestartGroup, 6, 0);
                rating2 = $anime.getRating();
                if (rating2 == null) {
                    rating2 = "—";
                }
                m769InfoItemuu3mCfQ("Clasificación", rating2, jM1860overviewTextSize5XXgJZs, jM1859subtitleTextSize5XXgJZs, composerStartRestartGroup, 6, 0);
                composerStartRestartGroup.endNode();
                Modifier modifierWeight$default4 = RowScope.weight$default(rowScope2, Modifier.Companion, 1.0f, false, 2, (Object) null);
                MeasurePolicy measurePolicyColumnMeasurePolicy7 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
                int iHashCode9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default4);
                constructor5 = ComposeUiNode.Companion.getConstructor();
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor5);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composer9 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer9, measurePolicyColumnMeasurePolicy7, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer9, currentCompositionLocalMap9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer9, Integer.valueOf(iHashCode9), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer9, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer9, modifierMaterializeModifier9, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope7 = ColumnScopeInstance.INSTANCE;
                nameAlternative2 = $anime.getNameAlternative();
                if (nameAlternative2 == null) {
                    nameAlternative2 = "—";
                }
                m769InfoItemuu3mCfQ("Titulos Alternativos", nameAlternative2, jM1860overviewTextSize5XXgJZs, jM1859subtitleTextSize5XXgJZs, composerStartRestartGroup, 6, 0);
                m769InfoItemuu3mCfQ("Fecha de estreno", FormatUtilsKt.dateEsp($anime.getAired()), jM1860overviewTextSize5XXgJZs, jM1859subtitleTextSize5XXgJZs, composerStartRestartGroup, 6, 0);
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1961729095);
                Modifier modifier6 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0f))), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(12.0f), Dp.constructor-impl(15.0f));
                MeasurePolicy measurePolicyColumnMeasurePolicy8 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
                int iHashCode10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier6);
                constructor2 = ComposeUiNode.Companion.getConstructor();
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composer10 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer10, measurePolicyColumnMeasurePolicy8, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer10, currentCompositionLocalMap10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer10, Integer.valueOf(iHashCode10), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer10, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer10, modifierMaterializeModifier10, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope8 = ColumnScopeInstance.INSTANCE;
                m769InfoItemuu3mCfQ("Titulo", $anime.getName(), jM1860overviewTextSize5XXgJZs, jM1859subtitleTextSize5XXgJZs, composerStartRestartGroup, 6, 0);
                nameAlternative = $anime.getNameAlternative();
                if (nameAlternative == null) {
                    nameAlternative = "—";
                }
                m769InfoItemuu3mCfQ("Titulos Alternativos", nameAlternative, jM1860overviewTextSize5XXgJZs, jM1859subtitleTextSize5XXgJZs, composerStartRestartGroup, 6, 0);
                rating = $anime.getRating();
                if (rating == null) {
                    rating = "—";
                }
                m769InfoItemuu3mCfQ("Clasificación", rating, jM1860overviewTextSize5XXgJZs, jM1859subtitleTextSize5XXgJZs, composerStartRestartGroup, 6, 0);
                m769InfoItemuu3mCfQ("Fecha de estreno", FormatUtilsKt.dateEsp($anime.getAired()), jM1860overviewTextSize5XXgJZs, jM1859subtitleTextSize5XXgJZs, composerStartRestartGroup, 6, 0);
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceGroup();
            }
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier7 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return AnimeInfo$lambda$1(r1, r2, r3, r4, v4, v5);
            });
        }
        return Unit.INSTANCE;
    }
}
