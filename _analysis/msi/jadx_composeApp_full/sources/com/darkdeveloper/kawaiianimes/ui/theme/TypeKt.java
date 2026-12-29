package com.darkdeveloper.kawaiianimes.ui.theme;

import androidx.compose.material3.Typography;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.Font;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontFamilyKt;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontVariation;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.TextUnitKt;
import kawaiianimeskmp.composeapp.generated.resources.Font0_commonMainKt;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.compose.resources.FontResources_skikoKt;

/* JADX INFO: compiled from: Type.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/theme/TypeKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0000\u001a\u00020\u0001H\u0007b\u0002\b\u0003¢\u0006\u0002\u0010\u0002\u001a\u0011\u0010\u0004\u001a\u00020\u0005H\u0007b\u0002\b\u0003¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"RubikFontFamily", "Landroidx/compose/ui/text/font/FontFamily;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/text/font/FontFamily;", "Landroidx/compose/runtime/Composable;", "KawaiiTypography", "Landroidx/compose/material3/Typography;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;", "KawaiiAnimesKMP:composeApp"})
public final class TypeKt {
    @FunctionKeyMeta(key = -911612358, startOffset = 976, endOffset = 1342)
    @Composable
    private static FontFamily RubikFontFamily(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-911612358, 0, -1, "com.darkdeveloper.kawaiianimes.ui.theme.RubikFontFamily (Type.kt:22)");
        }
        return FontFamilyKt.FontFamily(new Font[]{FontResources_skikoKt.Font-r4zq5rk(Font0_commonMainKt.getRubik_light(Res.font.INSTANCE), FontWeight.Companion.getLight(), 0, (FontVariation.Settings) null, $composer, 48, 12), FontResources_skikoKt.Font-r4zq5rk(Font0_commonMainKt.getRubik_regular(Res.font.INSTANCE), FontWeight.Companion.getNormal(), 0, (FontVariation.Settings) null, $composer, 48, 12), FontResources_skikoKt.Font-r4zq5rk(Font0_commonMainKt.getRubik_medium(Res.font.INSTANCE), FontWeight.Companion.getMedium(), 0, (FontVariation.Settings) null, $composer, 48, 12), FontResources_skikoKt.Font-r4zq5rk(Font0_commonMainKt.getRubik_semibold(Res.font.INSTANCE), FontWeight.Companion.getSemiBold(), 0, (FontVariation.Settings) null, $composer, 48, 12), FontResources_skikoKt.Font-r4zq5rk(Font0_commonMainKt.getRubik_bold(Res.font.INSTANCE), FontWeight.Companion.getBold(), 0, (FontVariation.Settings) null, $composer, 48, 12), FontResources_skikoKt.Font-r4zq5rk(Font0_commonMainKt.getRubik_extrabold(Res.font.INSTANCE), FontWeight.Companion.getExtraBold(), 0, (FontVariation.Settings) null, $composer, 48, 12)});
    }

    @FunctionKeyMeta(key = -1054639449, startOffset = 1499, endOffset = 4065)
    @Composable
    public static final Typography KawaiiTypography(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1054639449, 0, -1, "com.darkdeveloper.kawaiianimes.ui.theme.KawaiiTypography (Type.kt:36)");
        }
        FontFamily rubik = RubikFontFamily($composer, 0);
        return new Typography(new TextStyle(0L, TextUnitKt.getSp(57), FontWeight.Companion.getNormal(), (FontStyle) null, (FontSynthesis) null, rubik, (String) null, TextUnitKt.getSp(-0.5d), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(64), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16645977, (DefaultConstructorMarker) null), new TextStyle(0L, TextUnitKt.getSp(45), FontWeight.Companion.getNormal(), (FontStyle) null, (FontSynthesis) null, rubik, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(52), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646105, (DefaultConstructorMarker) null), new TextStyle(0L, TextUnitKt.getSp(36), FontWeight.Companion.getNormal(), (FontStyle) null, (FontSynthesis) null, rubik, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(44), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646105, (DefaultConstructorMarker) null), new TextStyle(0L, TextUnitKt.getSp(32), FontWeight.Companion.getNormal(), (FontStyle) null, (FontSynthesis) null, rubik, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(40), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646105, (DefaultConstructorMarker) null), new TextStyle(0L, TextUnitKt.getSp(28), FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, rubik, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(36), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646105, (DefaultConstructorMarker) null), new TextStyle(0L, TextUnitKt.getSp(24), FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, rubik, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(32), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646105, (DefaultConstructorMarker) null), new TextStyle(0L, TextUnitKt.getSp(20), FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, rubik, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(24), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646105, (DefaultConstructorMarker) null), new TextStyle(0L, TextUnitKt.getSp(18), FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, rubik, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(24), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646105, (DefaultConstructorMarker) null), new TextStyle(0L, TextUnitKt.getSp(14), FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, rubik, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777177, (DefaultConstructorMarker) null), new TextStyle(0L, TextUnitKt.getSp(16), FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, rubik, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777177, (DefaultConstructorMarker) null), new TextStyle(0L, TextUnitKt.getSp(14), FontWeight.Companion.getNormal(), (FontStyle) null, (FontSynthesis) null, rubik, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(20), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646105, (DefaultConstructorMarker) null), (TextStyle) null, new TextStyle(0L, TextUnitKt.getSp(13), FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, rubik, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777177, (DefaultConstructorMarker) null), new TextStyle(0L, TextUnitKt.getSp(12), FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, rubik, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777177, (DefaultConstructorMarker) null), new TextStyle(0L, TextUnitKt.getSp(11), FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, rubik, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(16), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646105, (DefaultConstructorMarker) null), 2048, (DefaultConstructorMarker) null);
    }
}
