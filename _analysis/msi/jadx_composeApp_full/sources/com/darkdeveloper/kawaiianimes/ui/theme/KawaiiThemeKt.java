package com.darkdeveloper.kawaiianimes.ui.theme;

import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.Shapes;
import androidx.compose.material3.Typography;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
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
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.compose.resources.FontResources_skikoKt;

/* JADX INFO: compiled from: KawaiiTheme.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/theme/KawaiiThemeKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a2\u0010\u0002\u001a\u00020\u00032\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\b\u0006H\u0007b\u0002\b\u0006b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"KawaiiColorScheme", "Landroidx/compose/material3/ColorScheme;", "KawaiiTheme", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[0[0]]", "KawaiiAnimesKMP:composeApp"})
public final class KawaiiThemeKt {
    private static final ColorScheme KawaiiColorScheme;

    private static final Unit KawaiiTheme$lambda$0(Function2 $content, int $$changed, Composer $composer, int $force) {
        KawaiiTheme($content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    static {
        long black = ColorKt.getBlack();
        long white = ColorKt.getWhite();
        long gray24 = ColorKt.getGray24();
        long white2 = ColorKt.getWhite();
        long gray25 = ColorKt.getGray24();
        long white3 = ColorKt.getWhite();
        long white4 = ColorKt.getWhite();
        long jColor = androidx.compose.ui.graphics.ColorKt.Color(4280953386L);
        long black2 = ColorKt.getBlack();
        long jColor2 = androidx.compose.ui.graphics.ColorKt.Color(4279374354L);
        long jColor3 = androidx.compose.ui.graphics.ColorKt.Color(4280163870L);
        long gray26 = ColorKt.getGray24();
        long jColor4 = androidx.compose.ui.graphics.ColorKt.Color(4278848010L);
        long black3 = ColorKt.getBlack();
        KawaiiColorScheme = ColorSchemeKt.darkColorScheme-_VG5OTI$default(ColorKt.getRed8(), ColorKt.getWhite(), androidx.compose.ui.graphics.ColorKt.Color(4282187776L), ColorKt.getWhite(), androidx.compose.ui.graphics.ColorKt.Color(4294927961L), ColorKt.getGold(), ColorKt.getBlack(), androidx.compose.ui.graphics.ColorKt.Color(4282200064L), ColorKt.getWhite(), androidx.compose.ui.graphics.ColorKt.Color(4282557941L), ColorKt.getBlack(), androidx.compose.ui.graphics.ColorKt.Color(4278202968L), ColorKt.getWhite(), black, white, gray24, white2, gray25, white3, white4, ColorKt.getWhite(), ColorKt.getBlack(), ColorKt.getRed8(), ColorKt.getWhite(), androidx.compose.ui.graphics.ColorKt.Color(4282187776L), ColorKt.getWhite(), androidx.compose.ui.graphics.ColorKt.Color(4282664004L), androidx.compose.ui.graphics.ColorKt.Color(4280953386L), ColorKt.getBlack(), jColor, jColor2, jColor3, gray26, jColor4, black3, black2, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0, 65520, (Object) null);
    }

    @FunctionKeyMeta(key = 604033670, startOffset = 2123, endOffset = 2309)
    @Composable
    @ComposableInferredTarget(scheme = "[0[0]]")
    public static final void KawaiiTheme(Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(function2, "content");
        Composer $composer2 = $composer.startRestartGroup(604033670);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 4 : 2;
        }
        if ($composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(604033670, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.theme.KawaiiTheme (KawaiiTheme.kt:72)");
            }
            ColorScheme colorScheme = KawaiiColorScheme;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1054639449, 0, -1, "com.darkdeveloper.kawaiianimes.ui.theme.KawaiiTypography (Type.kt:36)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-911612358, 0, -1, "com.darkdeveloper.kawaiianimes.ui.theme.RubikFontFamily (Type.kt:22)");
            }
            FontFamily FontFamily = FontFamilyKt.FontFamily(new Font[]{FontResources_skikoKt.Font-r4zq5rk(Font0_commonMainKt.getRubik_light(Res.font.INSTANCE), FontWeight.Companion.getLight(), 0, (FontVariation.Settings) null, $composer2, 48, 12), FontResources_skikoKt.Font-r4zq5rk(Font0_commonMainKt.getRubik_regular(Res.font.INSTANCE), FontWeight.Companion.getNormal(), 0, (FontVariation.Settings) null, $composer2, 48, 12), FontResources_skikoKt.Font-r4zq5rk(Font0_commonMainKt.getRubik_medium(Res.font.INSTANCE), FontWeight.Companion.getMedium(), 0, (FontVariation.Settings) null, $composer2, 48, 12), FontResources_skikoKt.Font-r4zq5rk(Font0_commonMainKt.getRubik_semibold(Res.font.INSTANCE), FontWeight.Companion.getSemiBold(), 0, (FontVariation.Settings) null, $composer2, 48, 12), FontResources_skikoKt.Font-r4zq5rk(Font0_commonMainKt.getRubik_bold(Res.font.INSTANCE), FontWeight.Companion.getBold(), 0, (FontVariation.Settings) null, $composer2, 48, 12), FontResources_skikoKt.Font-r4zq5rk(Font0_commonMainKt.getRubik_extrabold(Res.font.INSTANCE), FontWeight.Companion.getExtraBold(), 0, (FontVariation.Settings) null, $composer2, 48, 12)});
            MaterialThemeKt.MaterialTheme(colorScheme, (Shapes) null, new Typography(new TextStyle(0L, TextUnitKt.getSp(57), FontWeight.Companion.getNormal(), (FontStyle) null, (FontSynthesis) null, FontFamily, (String) null, TextUnitKt.getSp(-0.5d), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(64), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16645977, (DefaultConstructorMarker) null), new TextStyle(0L, TextUnitKt.getSp(45), FontWeight.Companion.getNormal(), (FontStyle) null, (FontSynthesis) null, FontFamily, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(52), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646105, (DefaultConstructorMarker) null), new TextStyle(0L, TextUnitKt.getSp(36), FontWeight.Companion.getNormal(), (FontStyle) null, (FontSynthesis) null, FontFamily, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(44), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646105, (DefaultConstructorMarker) null), new TextStyle(0L, TextUnitKt.getSp(32), FontWeight.Companion.getNormal(), (FontStyle) null, (FontSynthesis) null, FontFamily, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(40), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646105, (DefaultConstructorMarker) null), new TextStyle(0L, TextUnitKt.getSp(28), FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, FontFamily, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(36), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646105, (DefaultConstructorMarker) null), new TextStyle(0L, TextUnitKt.getSp(24), FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, FontFamily, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(32), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646105, (DefaultConstructorMarker) null), new TextStyle(0L, TextUnitKt.getSp(20), FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, FontFamily, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(24), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646105, (DefaultConstructorMarker) null), new TextStyle(0L, TextUnitKt.getSp(18), FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, FontFamily, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(24), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646105, (DefaultConstructorMarker) null), new TextStyle(0L, TextUnitKt.getSp(14), FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, FontFamily, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777177, (DefaultConstructorMarker) null), new TextStyle(0L, TextUnitKt.getSp(16), FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, FontFamily, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777177, (DefaultConstructorMarker) null), new TextStyle(0L, TextUnitKt.getSp(14), FontWeight.Companion.getNormal(), (FontStyle) null, (FontSynthesis) null, FontFamily, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(20), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646105, (DefaultConstructorMarker) null), (TextStyle) null, new TextStyle(0L, TextUnitKt.getSp(13), FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, FontFamily, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777177, (DefaultConstructorMarker) null), new TextStyle(0L, TextUnitKt.getSp(12), FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, FontFamily, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777177, (DefaultConstructorMarker) null), new TextStyle(0L, TextUnitKt.getSp(11), FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, FontFamily, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(16), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646105, (DefaultConstructorMarker) null), 2048, (DefaultConstructorMarker) null), function2, $composer2, 6 | (7168 & ($dirty << 9)), 2);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v2, v3) -> {
                return KawaiiTheme$lambda$0(r1, r2, v2, v3);
            });
        }
    }
}
