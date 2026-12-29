package com.darkdeveloper.kawaiianimes.ui.components.common;

import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.TileMode;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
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
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSize;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ProfileUsername.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/common/ProfileUsernameKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\u001a\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0000\u001aQ\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007b\u0002\b\u0013b\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016¢\u0006\u0004\b\u0011\u0010\u0012\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017²\u0006\n\u0010\u0018\u001a\u00020\u0019X\u008a\u008e\u0002"}, d2 = {"profileNameWords", "Lkotlin/text/Regex;", "capitalizedProfileName", "", "name", "ProfileUsername", "", "user", "Lcom/darkdeveloper/kawaiianimes/domain/model/User;", "style", "Landroidx/compose/ui/text/TextStyle;", "modifier", "Landroidx/compose/ui/Modifier;", "textAlign", "Landroidx/compose/ui/text/style/TextAlign;", "maxLines", "", "ProfileUsername-nW1ISZY", "(Lcom/darkdeveloper/kawaiianimes/domain/model/User;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/style/TextAlign;ILandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "width", ""})
@SourceDebugExtension({"SMAP\nProfileUsername.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileUsername.kt\ncom/darkdeveloper/kawaiianimes/ui/components/common/ProfileUsernameKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,96:1\n1047#2,6:97\n1047#2,6:103\n1047#2,6:129\n75#3:109\n1745#4:110\n1820#4,3:111\n1945#4,3:118\n1745#4:125\n1820#4,3:126\n30#5:114\n30#5:121\n53#6,3:115\n53#6,3:122\n85#6:140\n85#7:135\n117#7,2:136\n1#8:138\n55#9:139\n*S KotlinDebug\n*F\n+ 1 ProfileUsername.kt\ncom/darkdeveloper/kawaiianimes/ui/components/common/ProfileUsernameKt\n*L\n41#1:97,6\n51#1:103,6\n92#1:129,6\n52#1:109\n53#1:110\n53#1:111,3\n68#1:118,3\n87#1:125\n87#1:126,3\n62#1:114\n75#1:121\n62#1:115,3\n75#1:122,3\n92#1:140\n51#1:135\n51#1:136,2\n92#1:139\n*E\n"})
public final class ProfileUsernameKt {
    private static final Regex profileNameWords = new Regex("\\S+");

    private static final Unit ProfileUsername_nW1ISZY$lambda$8(User $user, TextStyle $style, Modifier $modifier, TextAlign $textAlign, int $maxLines, int $$changed, int $$default, Composer $composer, int $force) {
        m1036ProfileUsernamenW1ISZY($user, $style, $modifier, $textAlign, $maxLines, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static String capitalizedProfileName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return profileNameWords.replace(name, ProfileUsernameKt::capitalizedProfileName$lambda$0);
    }

    private static final CharSequence capitalizedProfileName$lambda$0(MatchResult it) {
        String string;
        Intrinsics.checkNotNullParameter(it, "it");
        String value = it.getValue();
        if (value.length() > 0) {
            StringBuilder sb = new StringBuilder();
            char first = value.charAt(0);
            StringBuilder sbAppend = sb.append((Object) CharsKt.titlecase(first));
            String strSubstring = value.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            string = sbAppend.append(strSubstring).toString();
        } else {
            string = value;
        }
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:104:0x031b A[LOOP:0: B:102:0x0311->B:104:0x031b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:107:0x0370  */
    /* JADX WARN: Code duplicated, block: B:110:0x0490  */
    /* JADX WARN: Code duplicated, block: B:112:0x049a  */
    /* JADX WARN: Code duplicated, block: B:131:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:133:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:136:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:139:0x060e  */
    /* JADX WARN: Code duplicated, block: B:142:0x0642  */
    /* JADX WARN: Code duplicated, block: B:145:0x064f  */
    /* JADX WARN: Code duplicated, block: B:148:0x0669  */
    /* JADX WARN: Code duplicated, block: B:151:0x0677  */
    /* JADX WARN: Code duplicated, block: B:158:0x06ec  */
    /* JADX WARN: Code duplicated, block: B:161:0x06fa  */
    /* JADX WARN: Code duplicated, block: B:166:0x071d  */
    /* JADX WARN: Code duplicated, block: B:169:0x0725  */
    /* JADX WARN: Code duplicated, block: B:170:0x0749  */
    /* JADX WARN: Code duplicated, block: B:173:0x0784  */
    /* JADX WARN: Code duplicated, block: B:174:0x07a0  */
    /* JADX WARN: Code duplicated, block: B:178:0x07ef  */
    /* JADX WARN: Code duplicated, block: B:181:0x0801  */
    /* JADX WARN: Code duplicated, block: B:184:0x0817 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:51:0x010e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0112  */
    /* JADX WARN: Code duplicated, block: B:55:0x011f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0126  */
    /* JADX WARN: Code duplicated, block: B:60:0x0135  */
    /* JADX WARN: Code duplicated, block: B:63:0x013f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0148  */
    /* JADX WARN: Code duplicated, block: B:69:0x0175  */
    /* JADX WARN: Code duplicated, block: B:71:0x0180  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:76:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:79:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:80:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:83:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:86:0x021c  */
    /* JADX WARN: Code duplicated, block: B:89:0x023d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0243  */
    /* JADX WARN: Code duplicated, block: B:92:0x024d  */
    /* JADX WARN: Code duplicated, block: B:93:0x0253  */
    /* JADX WARN: Code duplicated, block: B:96:0x026a  */
    /* JADX WARN: Code duplicated, block: B:99:0x02a3  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -32707280, startOffset = 1335, endOffset = 4614)
    @Composable
    /* JADX INFO: renamed from: ProfileUsername-nW1ISZY, reason: not valid java name */
    public static final void m1036ProfileUsernamenW1ISZY(User user, TextStyle style, Modifier modifier, TextAlign textAlign, int maxLines, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        boolean invalid$iv;
        Object obj;
        boolean z2;
        boolean premium;
        ProfileAppearance appearance;
        String nameEffectId;
        String effect;
        boolean z3;
        int i8;
        Object it$iv;
        Object obj2;
        MutableState width$delegate;
        Collection destination$iv$iv;
        List colors;
        long base;
        Brush brush;
        boolean z4;
        Brush brush2;
        Shadow shadow;
        Shadow shadow2;
        long j;
        long ink;
        List list;
        Brush brush3;
        Brush visibleBrush;
        TextStyle textStyle;
        Modifier modifier2;
        Object it$iv2;
        Object obj3;
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(style, "style");
        Composer $composer2 = $composer.startRestartGroup(-32707280);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(user) : $composer2.changedInstance(user) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(style) ? 32 : 16;
        }
        if ((i & 4) == 0) {
            if (($changed & 384) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 256 : 128;
            }
            if ((i & 8) != 0) {
                if (($changed & 3072) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(textAlign)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                }
                if ((i & 16) != 0) {
                    if (($changed & 24576) == 0) {
                        i6 = $dirty;
                        if ($composer2.changed(maxLines)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                    }
                    if (($dirty & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 4) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 8) != 0) {
                            textAlign = null;
                        }
                        if ((i & 16) != 0) {
                            maxLines = 1;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-32707280, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.ProfileUsername (ProfileUsername.kt:39)");
                        }
                        invalid$iv = $composer2.changed(user.getName());
                        Object it$iv3 = $composer2.rememberedValue();
                        if (!invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                            String name = user.getName();
                            Intrinsics.checkNotNullParameter(name, "name");
                            Object value$iv = profileNameWords.replace(name, ProfileUsernameKt::capitalizedProfileName$lambda$0);
                            $composer2.updateRememberedValue(value$iv);
                            obj = value$iv;
                        } else {
                            obj = it$iv3;
                        }
                        String displayName = (String) obj;
                        if (user.isPremium() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        premium = z2;
                        appearance = user.getAppearance().forMembership(premium);
                        if (premium) {
                            nameEffectId = appearance.getNameEffectId();
                        } else {
                            nameEffectId = "none";
                        }
                        effect = nameEffectId;
                        if (premium || Intrinsics.areEqual(effect, "none")) {
                            $composer2.startReplaceGroup(575444450);
                            $composer2.endReplaceGroup();
                            z3 = false;
                        } else {
                            $composer2.startReplaceGroup(-1366910637);
                            boolean zAppearanceMotionEnabled = PremiumProfileImageKt.appearanceMotionEnabled(appearance, $composer2, ProfileAppearance.$stable);
                            $composer2.endReplaceGroup();
                            z3 = zAppearanceMotionEnabled;
                        }
                        boolean animated = z3;
                        if (Intrinsics.areEqual(effect, "flow")) {
                            i8 = 3600;
                        } else if (Intrinsics.areEqual(effect, "pulse")) {
                            i8 = 2200;
                        } else {
                            i8 = 2800;
                        }
                        int i9 = i8;
                        boolean z5 = z3;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1875110032, 0, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.appearancePhase (PremiumProfileImage.kt:338)");
                        }
                        float phase = ((Number) PremiumProfileImageKt.rememberAppearancePhase(z5, i9, $composer2, 0).getValue()).floatValue();
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv2 = SnapshotStateKt.mutableStateOf$default(Float.valueOf(1.0f), (SnapshotMutationPolicy) null, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv2);
                            obj2 = value$iv2;
                        } else {
                            obj2 = it$iv;
                        }
                        width$delegate = (MutableState) obj2;
                        CompositionLocal this_$iv = CompositionLocalsKt.getLocalDensity();
                        float density = ((Density) $composer2.consume(this_$iv)).getDensity();
                        Iterable $this$map$iv = appearance.getNameColors();
                        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        for (Object item$iv$iv : $this$map$iv) {
                            destination$iv$iv.add(Color.box-impl(ColorKt.Color(4278190080L | Long.parseLong(StringsKt.drop((String) item$iv$iv, 1), CharsKt.checkRadix(16)))));
                        }
                        colors = (List) destination$iv$iv;
                        base = ((Color) CollectionsKt.first(colors)).unbox-impl();
                        if (!Intrinsics.areEqual(effect, "shimmer") && animated) {
                            Brush.Companion companion = Brush.Companion;
                            Pair[] pairArr = {TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(base)), TuplesKt.to(Float.valueOf(0.3f), Color.box-impl(base)), TuplesKt.to(Float.valueOf(0.42f), Color.box-impl(ColorKt.lerp-jxsXWHM(base, Color.Companion.getBlack-0d7_KjU(), 0.48f))), TuplesKt.to(Float.valueOf(0.5f), Color.box-impl(ColorKt.lerp-jxsXWHM(base, Color.Companion.getWhite-0d7_KjU(), 0.9f))), TuplesKt.to(Float.valueOf(0.58f), Color.box-impl(ColorKt.lerp-jxsXWHM(base, Color.Companion.getBlack-0d7_KjU(), 0.48f))), TuplesKt.to(Float.valueOf(0.7f), CollectionsKt.last(colors)), TuplesKt.to(Float.valueOf(0.85f), CollectionsKt.last(colors)), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(base))};
                            long v1$iv$iv = Float.floatToRawIntBits((-phase) * ProfileUsername_nW1ISZY$lambda$2(width$delegate));
                            long v2$iv$iv = Float.floatToRawIntBits(0.0f);
                            long j2 = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
                            long v1$iv$iv2 = Float.floatToRawIntBits(ProfileUsername_nW1ISZY$lambda$2(width$delegate) - (phase * ProfileUsername_nW1ISZY$lambda$2(width$delegate)));
                            long v2$iv$iv2 = Float.floatToRawIntBits(0.0f);
                            brush = companion.linearGradient-mHitzGk(pairArr, j2, Offset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)), TileMode.Companion.getRepeated-3opZhB0());
                        } else if (!Intrinsics.areEqual(effect, "flow") && animated) {
                            List $this$all$iv = colors;
                            if ($this$all$iv.isEmpty()) {
                                z4 = true;
                                break;
                            }
                            Iterator it = $this$all$iv.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z4 = true;
                                    break;
                                }
                                long it2 = ((Color) it.next()).unbox-impl();
                                if (!(Math.max(Math.abs(Color.getRed-impl(it2) - Color.getRed-impl(base)), Math.max(Math.abs(Color.getGreen-impl(it2) - Color.getGreen-impl(base)), Math.abs(Color.getBlue-impl(it2) - Color.getBlue-impl(base)))) < 0.18f)) {
                                    z4 = false;
                                    break;
                                }
                            }
                            List palette = z4 ? CollectionsKt.plus(CollectionsKt.plus(colors, Color.box-impl(ColorKt.lerp-jxsXWHM(base, Color.Companion.getBlack-0d7_KjU(), 0.5f))), Color.box-impl(ColorKt.lerp-jxsXWHM(base, Color.Companion.getWhite-0d7_KjU(), 0.8f))) : colors;
                            Brush.Companion companion2 = Brush.Companion;
                            List listPlus = CollectionsKt.plus(palette, CollectionsKt.first(palette));
                            long v1$iv$iv3 = Float.floatToRawIntBits((-phase) * ProfileUsername_nW1ISZY$lambda$2(width$delegate));
                            long v2$iv$iv3 = Float.floatToRawIntBits(0.0f);
                            long j3 = Offset.constructor-impl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L));
                            long v1$iv$iv4 = Float.floatToRawIntBits(ProfileUsername_nW1ISZY$lambda$2(width$delegate) - (phase * ProfileUsername_nW1ISZY$lambda$2(width$delegate)));
                            long v2$iv$iv4 = Float.floatToRawIntBits(0.0f);
                            brush = companion2.linearGradient-mHitzGk(listPlus, j3, Offset.constructor-impl((v1$iv$iv4 << 32) | (v2$iv$iv4 & 4294967295L)), TileMode.Companion.getRepeated-3opZhB0());
                        } else if (Intrinsics.areEqual(appearance.getNameStyleId(), "gradient") || !premium) {
                            brush = null;
                        } else {
                            brush = Brush.Companion.linearGradient-mHitzGk$default(Brush.Companion, colors, 0L, 0L, 0, 14, (Object) null);
                        }
                        brush2 = brush;
                        float pulse = (((float) Math.sin(((double) (phase * 2.0f)) * 3.141592653589793d)) + 1.0f) / 2.0f;
                        if (Intrinsics.areEqual(effect, "pulse") || !animated) {
                            shadow = null;
                        } else {
                            shadow = new Shadow(Color.copy-wmQWz5c$default(base, 0.15f + (0.8f * pulse), 0.0f, 0.0f, 0.0f, 14, (Object) null), Offset.Companion.getZero-F1C5BW0(), (3.0f + (13.0f * pulse)) * density, (DefaultConstructorMarker) null);
                        }
                        shadow2 = shadow;
                        if (Intrinsics.areEqual(effect, "pulse") || !animated) {
                            j = base;
                        } else {
                            j = ColorKt.lerp-jxsXWHM(base, Color.Companion.getBlack-0d7_KjU(), 0.35f * (1.0f - pulse));
                        }
                        ink = j;
                        if (Intrinsics.areEqual(effect, "pulse") || !animated) {
                            list = colors;
                        } else {
                            List $this$map$iv2 = colors;
                            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                            for (Object item$iv$iv2 : $this$map$iv2) {
                                destination$iv$iv2.add(Color.box-impl(ColorKt.lerp-jxsXWHM(((Color) item$iv$iv2).unbox-impl(), Color.Companion.getBlack-0d7_KjU(), 0.35f * (1.0f - pulse))));
                            }
                            list = (List) destination$iv$iv2;
                        }
                        List pulseColors = list;
                        if (!Intrinsics.areEqual(effect, "pulse") && animated && Intrinsics.areEqual(appearance.getNameStyleId(), "gradient")) {
                            brush3 = Brush.Companion.linearGradient-mHitzGk$default(Brush.Companion, pulseColors, 0L, 0L, 0, 14, (Object) null);
                        } else {
                            brush3 = brush2;
                        }
                        visibleBrush = brush3;
                        if (brush3 == null) {
                            textStyle = TextStyle.copy-p1EtxEg$default(style, ink, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, shadow2, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769022, (Object) null);
                        } else {
                            textStyle = TextStyle.copy-Ns73l9s$default(style, visibleBrush, 0.0f, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, shadow2, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 33538046, (Object) null);
                        }
                        TextStyle nameStyle = textStyle;
                        modifier2 = modifier;
                        it$iv2 = $composer2.rememberedValue();
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv3 = (v1) -> {
                                return ProfileUsername_nW1ISZY$lambda$7$0(r0, v1);
                            };
                            modifier2 = modifier2;
                            $composer2.updateRememberedValue(value$iv3);
                            obj3 = value$iv3;
                        } else {
                            obj3 = it$iv2;
                        }
                        TextKt.Text-Nvy7gAk(displayName, OnRemeasuredModifierKt.onSizeChanged(modifier2, (Function1) obj3), 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, textAlign, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, maxLines, 0, (Function1) null, nameStyle, $composer2, 0, 384 | (14 & ($dirty >> 9)) | (57344 & $dirty), 109564);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier3 = modifier;
                        TextAlign textAlign2 = textAlign;
                        int i10 = maxLines;
                        scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                            return ProfileUsername_nW1ISZY$lambda$8(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                        });
                    }
                }
                i6 = $dirty;
                i7 = 24576;
                $dirty = i6 | i7;
                if (($dirty & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 4) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 8) != 0) {
                        textAlign = null;
                    }
                    if ((i & 16) != 0) {
                        maxLines = 1;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-32707280, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.ProfileUsername (ProfileUsername.kt:39)");
                    }
                    invalid$iv = $composer2.changed(user.getName());
                    Object it$iv4 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        String name2 = user.getName();
                        Intrinsics.checkNotNullParameter(name2, "name");
                        Object value$iv4 = profileNameWords.replace(name2, ProfileUsernameKt::capitalizedProfileName$lambda$0);
                        $composer2.updateRememberedValue(value$iv4);
                        obj = value$iv4;
                    } else {
                        String name3 = user.getName();
                        Intrinsics.checkNotNullParameter(name3, "name");
                        Object value$iv5 = profileNameWords.replace(name3, ProfileUsernameKt::capitalizedProfileName$lambda$0);
                        $composer2.updateRememberedValue(value$iv5);
                        obj = value$iv5;
                    }
                    String displayName2 = (String) obj;
                    if (user.isPremium() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    premium = z2;
                    appearance = user.getAppearance().forMembership(premium);
                    if (premium) {
                        nameEffectId = appearance.getNameEffectId();
                    } else {
                        nameEffectId = "none";
                    }
                    effect = nameEffectId;
                    if (premium) {
                        $composer2.startReplaceGroup(575444450);
                        $composer2.endReplaceGroup();
                        z3 = false;
                    } else {
                        $composer2.startReplaceGroup(575444450);
                        $composer2.endReplaceGroup();
                        z3 = false;
                    }
                    boolean animated2 = z3;
                    if (Intrinsics.areEqual(effect, "flow")) {
                        i8 = 3600;
                    } else if (Intrinsics.areEqual(effect, "pulse")) {
                        i8 = 2200;
                    } else {
                        i8 = 2800;
                    }
                    int i11 = i8;
                    boolean z6 = z3;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1875110032, 0, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.appearancePhase (PremiumProfileImage.kt:338)");
                    }
                    float phase2 = ((Number) PremiumProfileImageKt.rememberAppearancePhase(z6, i11, $composer2, 0).getValue()).floatValue();
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv6 = SnapshotStateKt.mutableStateOf$default(Float.valueOf(1.0f), (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv6);
                        obj2 = value$iv6;
                    } else {
                        obj2 = it$iv;
                    }
                    width$delegate = (MutableState) obj2;
                    CompositionLocal this_$iv2 = CompositionLocalsKt.getLocalDensity();
                    float density2 = ((Density) $composer2.consume(this_$iv2)).getDensity();
                    Iterable $this$map$iv3 = appearance.getNameColors();
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
                    while (r0.hasNext()) {
                        destination$iv$iv.add(Color.box-impl(ColorKt.Color(4278190080L | Long.parseLong(StringsKt.drop((String) item$iv$iv, 1), CharsKt.checkRadix(16)))));
                    }
                    colors = (List) destination$iv$iv;
                    base = ((Color) CollectionsKt.first(colors)).unbox-impl();
                    if (!Intrinsics.areEqual(effect, "shimmer")) {
                        if (!Intrinsics.areEqual(effect, "flow")) {
                            if (Intrinsics.areEqual(appearance.getNameStyleId(), "gradient")) {
                                brush = null;
                            } else {
                                brush = null;
                            }
                        } else if (Intrinsics.areEqual(appearance.getNameStyleId(), "gradient")) {
                            brush = null;
                        } else {
                            brush = null;
                        }
                    } else if (!Intrinsics.areEqual(effect, "flow")) {
                        if (Intrinsics.areEqual(appearance.getNameStyleId(), "gradient")) {
                            brush = null;
                        } else {
                            brush = null;
                        }
                    } else if (Intrinsics.areEqual(appearance.getNameStyleId(), "gradient")) {
                        brush = null;
                    } else {
                        brush = null;
                    }
                    brush2 = brush;
                    float pulse2 = (((float) Math.sin(((double) (phase2 * 2.0f)) * 3.141592653589793d)) + 1.0f) / 2.0f;
                    if (Intrinsics.areEqual(effect, "pulse")) {
                        shadow = null;
                    } else {
                        shadow = null;
                    }
                    shadow2 = shadow;
                    if (Intrinsics.areEqual(effect, "pulse")) {
                        j = base;
                    } else {
                        j = base;
                    }
                    ink = j;
                    if (Intrinsics.areEqual(effect, "pulse")) {
                        list = colors;
                    } else {
                        list = colors;
                    }
                    List pulseColors2 = list;
                    if (!Intrinsics.areEqual(effect, "pulse")) {
                        brush3 = brush2;
                    } else {
                        brush3 = brush2;
                    }
                    visibleBrush = brush3;
                    if (brush3 == null) {
                        textStyle = TextStyle.copy-p1EtxEg$default(style, ink, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, shadow2, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769022, (Object) null);
                    } else {
                        textStyle = TextStyle.copy-Ns73l9s$default(style, visibleBrush, 0.0f, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, shadow2, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 33538046, (Object) null);
                    }
                    TextStyle nameStyle2 = textStyle;
                    modifier2 = modifier;
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv7 = (v1) -> {
                            return ProfileUsername_nW1ISZY$lambda$7$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv7);
                        obj3 = value$iv7;
                    } else {
                        obj3 = it$iv2;
                    }
                    TextKt.Text-Nvy7gAk(displayName2, OnRemeasuredModifierKt.onSizeChanged(modifier2, (Function1) obj3), 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, textAlign, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, maxLines, 0, (Function1) null, nameStyle2, $composer2, 0, 384 | (14 & ($dirty >> 9)) | (57344 & $dirty), 109564);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier4 = modifier;
                    TextAlign textAlign3 = textAlign;
                    int i12 = maxLines;
                    scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                        return ProfileUsername_nW1ISZY$lambda$8(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                    });
                }
            }
            i4 = $dirty;
            i5 = 3072;
            $dirty = i4 | i5;
            if ((i & 16) != 0) {
                if (($changed & 24576) == 0) {
                    i6 = $dirty;
                    if ($composer2.changed(maxLines)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                }
                if (($dirty & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 4) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 8) != 0) {
                        textAlign = null;
                    }
                    if ((i & 16) != 0) {
                        maxLines = 1;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-32707280, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.ProfileUsername (ProfileUsername.kt:39)");
                    }
                    invalid$iv = $composer2.changed(user.getName());
                    Object it$iv5 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        String name4 = user.getName();
                        Intrinsics.checkNotNullParameter(name4, "name");
                        Object value$iv8 = profileNameWords.replace(name4, ProfileUsernameKt::capitalizedProfileName$lambda$0);
                        $composer2.updateRememberedValue(value$iv8);
                        obj = value$iv8;
                    } else {
                        String name5 = user.getName();
                        Intrinsics.checkNotNullParameter(name5, "name");
                        Object value$iv9 = profileNameWords.replace(name5, ProfileUsernameKt::capitalizedProfileName$lambda$0);
                        $composer2.updateRememberedValue(value$iv9);
                        obj = value$iv9;
                    }
                    String displayName3 = (String) obj;
                    if (user.isPremium() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    premium = z2;
                    appearance = user.getAppearance().forMembership(premium);
                    if (premium) {
                        nameEffectId = appearance.getNameEffectId();
                    } else {
                        nameEffectId = "none";
                    }
                    effect = nameEffectId;
                    if (premium) {
                        $composer2.startReplaceGroup(575444450);
                        $composer2.endReplaceGroup();
                        z3 = false;
                    } else {
                        $composer2.startReplaceGroup(575444450);
                        $composer2.endReplaceGroup();
                        z3 = false;
                    }
                    boolean animated3 = z3;
                    if (Intrinsics.areEqual(effect, "flow")) {
                        i8 = 3600;
                    } else if (Intrinsics.areEqual(effect, "pulse")) {
                        i8 = 2200;
                    } else {
                        i8 = 2800;
                    }
                    int i13 = i8;
                    boolean z7 = z3;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1875110032, 0, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.appearancePhase (PremiumProfileImage.kt:338)");
                    }
                    float phase3 = ((Number) PremiumProfileImageKt.rememberAppearancePhase(z7, i13, $composer2, 0).getValue()).floatValue();
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv10 = SnapshotStateKt.mutableStateOf$default(Float.valueOf(1.0f), (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv10);
                        obj2 = value$iv10;
                    } else {
                        obj2 = it$iv;
                    }
                    width$delegate = (MutableState) obj2;
                    CompositionLocal this_$iv3 = CompositionLocalsKt.getLocalDensity();
                    float density3 = ((Density) $composer2.consume(this_$iv3)).getDensity();
                    Iterable $this$map$iv4 = appearance.getNameColors();
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
                    while (r0.hasNext()) {
                        destination$iv$iv.add(Color.box-impl(ColorKt.Color(4278190080L | Long.parseLong(StringsKt.drop((String) item$iv$iv, 1), CharsKt.checkRadix(16)))));
                    }
                    colors = (List) destination$iv$iv;
                    base = ((Color) CollectionsKt.first(colors)).unbox-impl();
                    if (!Intrinsics.areEqual(effect, "shimmer")) {
                        if (!Intrinsics.areEqual(effect, "flow")) {
                            if (Intrinsics.areEqual(appearance.getNameStyleId(), "gradient")) {
                                brush = null;
                            } else {
                                brush = null;
                            }
                        } else if (Intrinsics.areEqual(appearance.getNameStyleId(), "gradient")) {
                            brush = null;
                        } else {
                            brush = null;
                        }
                    } else if (!Intrinsics.areEqual(effect, "flow")) {
                        if (Intrinsics.areEqual(appearance.getNameStyleId(), "gradient")) {
                            brush = null;
                        } else {
                            brush = null;
                        }
                    } else if (Intrinsics.areEqual(appearance.getNameStyleId(), "gradient")) {
                        brush = null;
                    } else {
                        brush = null;
                    }
                    brush2 = brush;
                    float pulse3 = (((float) Math.sin(((double) (phase3 * 2.0f)) * 3.141592653589793d)) + 1.0f) / 2.0f;
                    if (Intrinsics.areEqual(effect, "pulse")) {
                        shadow = null;
                    } else {
                        shadow = null;
                    }
                    shadow2 = shadow;
                    if (Intrinsics.areEqual(effect, "pulse")) {
                        j = base;
                    } else {
                        j = base;
                    }
                    ink = j;
                    if (Intrinsics.areEqual(effect, "pulse")) {
                        list = colors;
                    } else {
                        list = colors;
                    }
                    List pulseColors3 = list;
                    if (!Intrinsics.areEqual(effect, "pulse")) {
                        brush3 = brush2;
                    } else {
                        brush3 = brush2;
                    }
                    visibleBrush = brush3;
                    if (brush3 == null) {
                        textStyle = TextStyle.copy-p1EtxEg$default(style, ink, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, shadow2, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769022, (Object) null);
                    } else {
                        textStyle = TextStyle.copy-Ns73l9s$default(style, visibleBrush, 0.0f, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, shadow2, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 33538046, (Object) null);
                    }
                    TextStyle nameStyle3 = textStyle;
                    modifier2 = modifier;
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv11 = (v1) -> {
                            return ProfileUsername_nW1ISZY$lambda$7$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv11);
                        obj3 = value$iv11;
                    } else {
                        obj3 = it$iv2;
                    }
                    TextKt.Text-Nvy7gAk(displayName3, OnRemeasuredModifierKt.onSizeChanged(modifier2, (Function1) obj3), 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, textAlign, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, maxLines, 0, (Function1) null, nameStyle3, $composer2, 0, 384 | (14 & ($dirty >> 9)) | (57344 & $dirty), 109564);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier5 = modifier;
                    TextAlign textAlign4 = textAlign;
                    int i14 = maxLines;
                    scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                        return ProfileUsername_nW1ISZY$lambda$8(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                    });
                }
            }
            i6 = $dirty;
            i7 = 24576;
            $dirty = i6 | i7;
            if (($dirty & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 8) != 0) {
                    textAlign = null;
                }
                if ((i & 16) != 0) {
                    maxLines = 1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-32707280, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.ProfileUsername (ProfileUsername.kt:39)");
                }
                invalid$iv = $composer2.changed(user.getName());
                Object it$iv6 = $composer2.rememberedValue();
                if (invalid$iv) {
                    String name6 = user.getName();
                    Intrinsics.checkNotNullParameter(name6, "name");
                    Object value$iv12 = profileNameWords.replace(name6, ProfileUsernameKt::capitalizedProfileName$lambda$0);
                    $composer2.updateRememberedValue(value$iv12);
                    obj = value$iv12;
                } else {
                    String name7 = user.getName();
                    Intrinsics.checkNotNullParameter(name7, "name");
                    Object value$iv13 = profileNameWords.replace(name7, ProfileUsernameKt::capitalizedProfileName$lambda$0);
                    $composer2.updateRememberedValue(value$iv13);
                    obj = value$iv13;
                }
                String displayName4 = (String) obj;
                if (user.isPremium() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                premium = z2;
                appearance = user.getAppearance().forMembership(premium);
                if (premium) {
                    nameEffectId = appearance.getNameEffectId();
                } else {
                    nameEffectId = "none";
                }
                effect = nameEffectId;
                if (premium) {
                    $composer2.startReplaceGroup(575444450);
                    $composer2.endReplaceGroup();
                    z3 = false;
                } else {
                    $composer2.startReplaceGroup(575444450);
                    $composer2.endReplaceGroup();
                    z3 = false;
                }
                boolean animated4 = z3;
                if (Intrinsics.areEqual(effect, "flow")) {
                    i8 = 3600;
                } else if (Intrinsics.areEqual(effect, "pulse")) {
                    i8 = 2200;
                } else {
                    i8 = 2800;
                }
                int i15 = i8;
                boolean z8 = z3;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1875110032, 0, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.appearancePhase (PremiumProfileImage.kt:338)");
                }
                float phase4 = ((Number) PremiumProfileImageKt.rememberAppearancePhase(z8, i15, $composer2, 0).getValue()).floatValue();
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv14 = SnapshotStateKt.mutableStateOf$default(Float.valueOf(1.0f), (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv14);
                    obj2 = value$iv14;
                } else {
                    obj2 = it$iv;
                }
                width$delegate = (MutableState) obj2;
                CompositionLocal this_$iv4 = CompositionLocalsKt.getLocalDensity();
                float density4 = ((Density) $composer2.consume(this_$iv4)).getDensity();
                Iterable $this$map$iv5 = appearance.getNameColors();
                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv5, 10));
                while (r0.hasNext()) {
                    destination$iv$iv.add(Color.box-impl(ColorKt.Color(4278190080L | Long.parseLong(StringsKt.drop((String) item$iv$iv, 1), CharsKt.checkRadix(16)))));
                }
                colors = (List) destination$iv$iv;
                base = ((Color) CollectionsKt.first(colors)).unbox-impl();
                if (!Intrinsics.areEqual(effect, "shimmer")) {
                    if (!Intrinsics.areEqual(effect, "flow")) {
                        if (Intrinsics.areEqual(appearance.getNameStyleId(), "gradient")) {
                            brush = null;
                        } else {
                            brush = null;
                        }
                    } else if (Intrinsics.areEqual(appearance.getNameStyleId(), "gradient")) {
                        brush = null;
                    } else {
                        brush = null;
                    }
                } else if (!Intrinsics.areEqual(effect, "flow")) {
                    if (Intrinsics.areEqual(appearance.getNameStyleId(), "gradient")) {
                        brush = null;
                    } else {
                        brush = null;
                    }
                } else if (Intrinsics.areEqual(appearance.getNameStyleId(), "gradient")) {
                    brush = null;
                } else {
                    brush = null;
                }
                brush2 = brush;
                float pulse4 = (((float) Math.sin(((double) (phase4 * 2.0f)) * 3.141592653589793d)) + 1.0f) / 2.0f;
                if (Intrinsics.areEqual(effect, "pulse")) {
                    shadow = null;
                } else {
                    shadow = null;
                }
                shadow2 = shadow;
                if (Intrinsics.areEqual(effect, "pulse")) {
                    j = base;
                } else {
                    j = base;
                }
                ink = j;
                if (Intrinsics.areEqual(effect, "pulse")) {
                    list = colors;
                } else {
                    list = colors;
                }
                List pulseColors4 = list;
                if (!Intrinsics.areEqual(effect, "pulse")) {
                    brush3 = brush2;
                } else {
                    brush3 = brush2;
                }
                visibleBrush = brush3;
                if (brush3 == null) {
                    textStyle = TextStyle.copy-p1EtxEg$default(style, ink, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, shadow2, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769022, (Object) null);
                } else {
                    textStyle = TextStyle.copy-Ns73l9s$default(style, visibleBrush, 0.0f, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, shadow2, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 33538046, (Object) null);
                }
                TextStyle nameStyle4 = textStyle;
                modifier2 = modifier;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv15 = (v1) -> {
                        return ProfileUsername_nW1ISZY$lambda$7$0(r0, v1);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv15);
                    obj3 = value$iv15;
                } else {
                    obj3 = it$iv2;
                }
                TextKt.Text-Nvy7gAk(displayName4, OnRemeasuredModifierKt.onSizeChanged(modifier2, (Function1) obj3), 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, textAlign, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, maxLines, 0, (Function1) null, nameStyle4, $composer2, 0, 384 | (14 & ($dirty >> 9)) | (57344 & $dirty), 109564);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier6 = modifier;
                TextAlign textAlign5 = textAlign;
                int i16 = maxLines;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return ProfileUsername_nW1ISZY$lambda$8(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
        }
        i2 = $dirty;
        i3 = 384;
        $dirty = i2 | i3;
        if ((i & 8) != 0) {
            if (($changed & 3072) == 0) {
                i4 = $dirty;
                if ($composer2.changed(textAlign)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
            }
            if ((i & 16) != 0) {
                if (($changed & 24576) == 0) {
                    i6 = $dirty;
                    if ($composer2.changed(maxLines)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                }
                if (($dirty & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 4) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 8) != 0) {
                        textAlign = null;
                    }
                    if ((i & 16) != 0) {
                        maxLines = 1;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-32707280, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.ProfileUsername (ProfileUsername.kt:39)");
                    }
                    invalid$iv = $composer2.changed(user.getName());
                    Object it$iv7 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        String name8 = user.getName();
                        Intrinsics.checkNotNullParameter(name8, "name");
                        Object value$iv16 = profileNameWords.replace(name8, ProfileUsernameKt::capitalizedProfileName$lambda$0);
                        $composer2.updateRememberedValue(value$iv16);
                        obj = value$iv16;
                    } else {
                        String name9 = user.getName();
                        Intrinsics.checkNotNullParameter(name9, "name");
                        Object value$iv17 = profileNameWords.replace(name9, ProfileUsernameKt::capitalizedProfileName$lambda$0);
                        $composer2.updateRememberedValue(value$iv17);
                        obj = value$iv17;
                    }
                    String displayName5 = (String) obj;
                    if (user.isPremium() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    premium = z2;
                    appearance = user.getAppearance().forMembership(premium);
                    if (premium) {
                        nameEffectId = appearance.getNameEffectId();
                    } else {
                        nameEffectId = "none";
                    }
                    effect = nameEffectId;
                    if (premium) {
                        $composer2.startReplaceGroup(575444450);
                        $composer2.endReplaceGroup();
                        z3 = false;
                    } else {
                        $composer2.startReplaceGroup(575444450);
                        $composer2.endReplaceGroup();
                        z3 = false;
                    }
                    boolean animated5 = z3;
                    if (Intrinsics.areEqual(effect, "flow")) {
                        i8 = 3600;
                    } else if (Intrinsics.areEqual(effect, "pulse")) {
                        i8 = 2200;
                    } else {
                        i8 = 2800;
                    }
                    int i17 = i8;
                    boolean z9 = z3;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1875110032, 0, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.appearancePhase (PremiumProfileImage.kt:338)");
                    }
                    float phase5 = ((Number) PremiumProfileImageKt.rememberAppearancePhase(z9, i17, $composer2, 0).getValue()).floatValue();
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv18 = SnapshotStateKt.mutableStateOf$default(Float.valueOf(1.0f), (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv18);
                        obj2 = value$iv18;
                    } else {
                        obj2 = it$iv;
                    }
                    width$delegate = (MutableState) obj2;
                    CompositionLocal this_$iv5 = CompositionLocalsKt.getLocalDensity();
                    float density5 = ((Density) $composer2.consume(this_$iv5)).getDensity();
                    Iterable $this$map$iv6 = appearance.getNameColors();
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv6, 10));
                    while (r0.hasNext()) {
                        destination$iv$iv.add(Color.box-impl(ColorKt.Color(4278190080L | Long.parseLong(StringsKt.drop((String) item$iv$iv, 1), CharsKt.checkRadix(16)))));
                    }
                    colors = (List) destination$iv$iv;
                    base = ((Color) CollectionsKt.first(colors)).unbox-impl();
                    if (!Intrinsics.areEqual(effect, "shimmer")) {
                        if (!Intrinsics.areEqual(effect, "flow")) {
                            if (Intrinsics.areEqual(appearance.getNameStyleId(), "gradient")) {
                                brush = null;
                            } else {
                                brush = null;
                            }
                        } else if (Intrinsics.areEqual(appearance.getNameStyleId(), "gradient")) {
                            brush = null;
                        } else {
                            brush = null;
                        }
                    } else if (!Intrinsics.areEqual(effect, "flow")) {
                        if (Intrinsics.areEqual(appearance.getNameStyleId(), "gradient")) {
                            brush = null;
                        } else {
                            brush = null;
                        }
                    } else if (Intrinsics.areEqual(appearance.getNameStyleId(), "gradient")) {
                        brush = null;
                    } else {
                        brush = null;
                    }
                    brush2 = brush;
                    float pulse5 = (((float) Math.sin(((double) (phase5 * 2.0f)) * 3.141592653589793d)) + 1.0f) / 2.0f;
                    if (Intrinsics.areEqual(effect, "pulse")) {
                        shadow = null;
                    } else {
                        shadow = null;
                    }
                    shadow2 = shadow;
                    if (Intrinsics.areEqual(effect, "pulse")) {
                        j = base;
                    } else {
                        j = base;
                    }
                    ink = j;
                    if (Intrinsics.areEqual(effect, "pulse")) {
                        list = colors;
                    } else {
                        list = colors;
                    }
                    List pulseColors5 = list;
                    if (!Intrinsics.areEqual(effect, "pulse")) {
                        brush3 = brush2;
                    } else {
                        brush3 = brush2;
                    }
                    visibleBrush = brush3;
                    if (brush3 == null) {
                        textStyle = TextStyle.copy-p1EtxEg$default(style, ink, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, shadow2, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769022, (Object) null);
                    } else {
                        textStyle = TextStyle.copy-Ns73l9s$default(style, visibleBrush, 0.0f, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, shadow2, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 33538046, (Object) null);
                    }
                    TextStyle nameStyle5 = textStyle;
                    modifier2 = modifier;
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv19 = (v1) -> {
                            return ProfileUsername_nW1ISZY$lambda$7$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv19);
                        obj3 = value$iv19;
                    } else {
                        obj3 = it$iv2;
                    }
                    TextKt.Text-Nvy7gAk(displayName5, OnRemeasuredModifierKt.onSizeChanged(modifier2, (Function1) obj3), 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, textAlign, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, maxLines, 0, (Function1) null, nameStyle5, $composer2, 0, 384 | (14 & ($dirty >> 9)) | (57344 & $dirty), 109564);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier7 = modifier;
                    TextAlign textAlign6 = textAlign;
                    int i18 = maxLines;
                    scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                        return ProfileUsername_nW1ISZY$lambda$8(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                    });
                }
            }
            i6 = $dirty;
            i7 = 24576;
            $dirty = i6 | i7;
            if (($dirty & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 8) != 0) {
                    textAlign = null;
                }
                if ((i & 16) != 0) {
                    maxLines = 1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-32707280, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.ProfileUsername (ProfileUsername.kt:39)");
                }
                invalid$iv = $composer2.changed(user.getName());
                Object it$iv8 = $composer2.rememberedValue();
                if (invalid$iv) {
                    String name10 = user.getName();
                    Intrinsics.checkNotNullParameter(name10, "name");
                    Object value$iv110 = profileNameWords.replace(name10, ProfileUsernameKt::capitalizedProfileName$lambda$0);
                    $composer2.updateRememberedValue(value$iv110);
                    obj = value$iv110;
                } else {
                    String name11 = user.getName();
                    Intrinsics.checkNotNullParameter(name11, "name");
                    Object value$iv111 = profileNameWords.replace(name11, ProfileUsernameKt::capitalizedProfileName$lambda$0);
                    $composer2.updateRememberedValue(value$iv111);
                    obj = value$iv111;
                }
                String displayName6 = (String) obj;
                if (user.isPremium() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                premium = z2;
                appearance = user.getAppearance().forMembership(premium);
                if (premium) {
                    nameEffectId = appearance.getNameEffectId();
                } else {
                    nameEffectId = "none";
                }
                effect = nameEffectId;
                if (premium) {
                    $composer2.startReplaceGroup(575444450);
                    $composer2.endReplaceGroup();
                    z3 = false;
                } else {
                    $composer2.startReplaceGroup(575444450);
                    $composer2.endReplaceGroup();
                    z3 = false;
                }
                boolean animated6 = z3;
                if (Intrinsics.areEqual(effect, "flow")) {
                    i8 = 3600;
                } else if (Intrinsics.areEqual(effect, "pulse")) {
                    i8 = 2200;
                } else {
                    i8 = 2800;
                }
                int i19 = i8;
                boolean z10 = z3;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1875110032, 0, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.appearancePhase (PremiumProfileImage.kt:338)");
                }
                float phase6 = ((Number) PremiumProfileImageKt.rememberAppearancePhase(z10, i19, $composer2, 0).getValue()).floatValue();
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv112 = SnapshotStateKt.mutableStateOf$default(Float.valueOf(1.0f), (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv112);
                    obj2 = value$iv112;
                } else {
                    obj2 = it$iv;
                }
                width$delegate = (MutableState) obj2;
                CompositionLocal this_$iv6 = CompositionLocalsKt.getLocalDensity();
                float density6 = ((Density) $composer2.consume(this_$iv6)).getDensity();
                Iterable $this$map$iv7 = appearance.getNameColors();
                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv7, 10));
                while (r0.hasNext()) {
                    destination$iv$iv.add(Color.box-impl(ColorKt.Color(4278190080L | Long.parseLong(StringsKt.drop((String) item$iv$iv, 1), CharsKt.checkRadix(16)))));
                }
                colors = (List) destination$iv$iv;
                base = ((Color) CollectionsKt.first(colors)).unbox-impl();
                if (!Intrinsics.areEqual(effect, "shimmer")) {
                    if (!Intrinsics.areEqual(effect, "flow")) {
                        if (Intrinsics.areEqual(appearance.getNameStyleId(), "gradient")) {
                            brush = null;
                        } else {
                            brush = null;
                        }
                    } else if (Intrinsics.areEqual(appearance.getNameStyleId(), "gradient")) {
                        brush = null;
                    } else {
                        brush = null;
                    }
                } else if (!Intrinsics.areEqual(effect, "flow")) {
                    if (Intrinsics.areEqual(appearance.getNameStyleId(), "gradient")) {
                        brush = null;
                    } else {
                        brush = null;
                    }
                } else if (Intrinsics.areEqual(appearance.getNameStyleId(), "gradient")) {
                    brush = null;
                } else {
                    brush = null;
                }
                brush2 = brush;
                float pulse6 = (((float) Math.sin(((double) (phase6 * 2.0f)) * 3.141592653589793d)) + 1.0f) / 2.0f;
                if (Intrinsics.areEqual(effect, "pulse")) {
                    shadow = null;
                } else {
                    shadow = null;
                }
                shadow2 = shadow;
                if (Intrinsics.areEqual(effect, "pulse")) {
                    j = base;
                } else {
                    j = base;
                }
                ink = j;
                if (Intrinsics.areEqual(effect, "pulse")) {
                    list = colors;
                } else {
                    list = colors;
                }
                List pulseColors6 = list;
                if (!Intrinsics.areEqual(effect, "pulse")) {
                    brush3 = brush2;
                } else {
                    brush3 = brush2;
                }
                visibleBrush = brush3;
                if (brush3 == null) {
                    textStyle = TextStyle.copy-p1EtxEg$default(style, ink, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, shadow2, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769022, (Object) null);
                } else {
                    textStyle = TextStyle.copy-Ns73l9s$default(style, visibleBrush, 0.0f, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, shadow2, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 33538046, (Object) null);
                }
                TextStyle nameStyle6 = textStyle;
                modifier2 = modifier;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv113 = (v1) -> {
                        return ProfileUsername_nW1ISZY$lambda$7$0(r0, v1);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv113);
                    obj3 = value$iv113;
                } else {
                    obj3 = it$iv2;
                }
                TextKt.Text-Nvy7gAk(displayName6, OnRemeasuredModifierKt.onSizeChanged(modifier2, (Function1) obj3), 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, textAlign, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, maxLines, 0, (Function1) null, nameStyle6, $composer2, 0, 384 | (14 & ($dirty >> 9)) | (57344 & $dirty), 109564);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier8 = modifier;
                TextAlign textAlign7 = textAlign;
                int i110 = maxLines;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return ProfileUsername_nW1ISZY$lambda$8(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
        }
        i4 = $dirty;
        i5 = 3072;
        $dirty = i4 | i5;
        if ((i & 16) != 0) {
            if (($changed & 24576) == 0) {
                i6 = $dirty;
                if ($composer2.changed(maxLines)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
            }
            if (($dirty & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 8) != 0) {
                    textAlign = null;
                }
                if ((i & 16) != 0) {
                    maxLines = 1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-32707280, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.ProfileUsername (ProfileUsername.kt:39)");
                }
                invalid$iv = $composer2.changed(user.getName());
                Object it$iv9 = $composer2.rememberedValue();
                if (invalid$iv) {
                    String name12 = user.getName();
                    Intrinsics.checkNotNullParameter(name12, "name");
                    Object value$iv114 = profileNameWords.replace(name12, ProfileUsernameKt::capitalizedProfileName$lambda$0);
                    $composer2.updateRememberedValue(value$iv114);
                    obj = value$iv114;
                } else {
                    String name13 = user.getName();
                    Intrinsics.checkNotNullParameter(name13, "name");
                    Object value$iv115 = profileNameWords.replace(name13, ProfileUsernameKt::capitalizedProfileName$lambda$0);
                    $composer2.updateRememberedValue(value$iv115);
                    obj = value$iv115;
                }
                String displayName7 = (String) obj;
                if (user.isPremium() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                premium = z2;
                appearance = user.getAppearance().forMembership(premium);
                if (premium) {
                    nameEffectId = appearance.getNameEffectId();
                } else {
                    nameEffectId = "none";
                }
                effect = nameEffectId;
                if (premium) {
                    $composer2.startReplaceGroup(575444450);
                    $composer2.endReplaceGroup();
                    z3 = false;
                } else {
                    $composer2.startReplaceGroup(575444450);
                    $composer2.endReplaceGroup();
                    z3 = false;
                }
                boolean animated7 = z3;
                if (Intrinsics.areEqual(effect, "flow")) {
                    i8 = 3600;
                } else if (Intrinsics.areEqual(effect, "pulse")) {
                    i8 = 2200;
                } else {
                    i8 = 2800;
                }
                int i111 = i8;
                boolean z11 = z3;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1875110032, 0, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.appearancePhase (PremiumProfileImage.kt:338)");
                }
                float phase7 = ((Number) PremiumProfileImageKt.rememberAppearancePhase(z11, i111, $composer2, 0).getValue()).floatValue();
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv116 = SnapshotStateKt.mutableStateOf$default(Float.valueOf(1.0f), (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv116);
                    obj2 = value$iv116;
                } else {
                    obj2 = it$iv;
                }
                width$delegate = (MutableState) obj2;
                CompositionLocal this_$iv7 = CompositionLocalsKt.getLocalDensity();
                float density7 = ((Density) $composer2.consume(this_$iv7)).getDensity();
                Iterable $this$map$iv8 = appearance.getNameColors();
                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv8, 10));
                while (r0.hasNext()) {
                    destination$iv$iv.add(Color.box-impl(ColorKt.Color(4278190080L | Long.parseLong(StringsKt.drop((String) item$iv$iv, 1), CharsKt.checkRadix(16)))));
                }
                colors = (List) destination$iv$iv;
                base = ((Color) CollectionsKt.first(colors)).unbox-impl();
                if (!Intrinsics.areEqual(effect, "shimmer")) {
                    if (!Intrinsics.areEqual(effect, "flow")) {
                        if (Intrinsics.areEqual(appearance.getNameStyleId(), "gradient")) {
                            brush = null;
                        } else {
                            brush = null;
                        }
                    } else if (Intrinsics.areEqual(appearance.getNameStyleId(), "gradient")) {
                        brush = null;
                    } else {
                        brush = null;
                    }
                } else if (!Intrinsics.areEqual(effect, "flow")) {
                    if (Intrinsics.areEqual(appearance.getNameStyleId(), "gradient")) {
                        brush = null;
                    } else {
                        brush = null;
                    }
                } else if (Intrinsics.areEqual(appearance.getNameStyleId(), "gradient")) {
                    brush = null;
                } else {
                    brush = null;
                }
                brush2 = brush;
                float pulse7 = (((float) Math.sin(((double) (phase7 * 2.0f)) * 3.141592653589793d)) + 1.0f) / 2.0f;
                if (Intrinsics.areEqual(effect, "pulse")) {
                    shadow = null;
                } else {
                    shadow = null;
                }
                shadow2 = shadow;
                if (Intrinsics.areEqual(effect, "pulse")) {
                    j = base;
                } else {
                    j = base;
                }
                ink = j;
                if (Intrinsics.areEqual(effect, "pulse")) {
                    list = colors;
                } else {
                    list = colors;
                }
                List pulseColors7 = list;
                if (!Intrinsics.areEqual(effect, "pulse")) {
                    brush3 = brush2;
                } else {
                    brush3 = brush2;
                }
                visibleBrush = brush3;
                if (brush3 == null) {
                    textStyle = TextStyle.copy-p1EtxEg$default(style, ink, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, shadow2, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769022, (Object) null);
                } else {
                    textStyle = TextStyle.copy-Ns73l9s$default(style, visibleBrush, 0.0f, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, shadow2, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 33538046, (Object) null);
                }
                TextStyle nameStyle7 = textStyle;
                modifier2 = modifier;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv117 = (v1) -> {
                        return ProfileUsername_nW1ISZY$lambda$7$0(r0, v1);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv117);
                    obj3 = value$iv117;
                } else {
                    obj3 = it$iv2;
                }
                TextKt.Text-Nvy7gAk(displayName7, OnRemeasuredModifierKt.onSizeChanged(modifier2, (Function1) obj3), 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, textAlign, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, maxLines, 0, (Function1) null, nameStyle7, $composer2, 0, 384 | (14 & ($dirty >> 9)) | (57344 & $dirty), 109564);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier9 = modifier;
                TextAlign textAlign8 = textAlign;
                int i112 = maxLines;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return ProfileUsername_nW1ISZY$lambda$8(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
        }
        i6 = $dirty;
        i7 = 24576;
        $dirty = i6 | i7;
        if (($dirty & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 4) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if ((i & 8) != 0) {
                textAlign = null;
            }
            if ((i & 16) != 0) {
                maxLines = 1;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-32707280, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.ProfileUsername (ProfileUsername.kt:39)");
            }
            invalid$iv = $composer2.changed(user.getName());
            Object it$iv10 = $composer2.rememberedValue();
            if (invalid$iv) {
                String name14 = user.getName();
                Intrinsics.checkNotNullParameter(name14, "name");
                Object value$iv118 = profileNameWords.replace(name14, ProfileUsernameKt::capitalizedProfileName$lambda$0);
                $composer2.updateRememberedValue(value$iv118);
                obj = value$iv118;
            } else {
                String name15 = user.getName();
                Intrinsics.checkNotNullParameter(name15, "name");
                Object value$iv119 = profileNameWords.replace(name15, ProfileUsernameKt::capitalizedProfileName$lambda$0);
                $composer2.updateRememberedValue(value$iv119);
                obj = value$iv119;
            }
            String displayName8 = (String) obj;
            if (user.isPremium() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            premium = z2;
            appearance = user.getAppearance().forMembership(premium);
            if (premium) {
                nameEffectId = appearance.getNameEffectId();
            } else {
                nameEffectId = "none";
            }
            effect = nameEffectId;
            if (premium) {
                $composer2.startReplaceGroup(575444450);
                $composer2.endReplaceGroup();
                z3 = false;
            } else {
                $composer2.startReplaceGroup(575444450);
                $composer2.endReplaceGroup();
                z3 = false;
            }
            boolean animated8 = z3;
            if (Intrinsics.areEqual(effect, "flow")) {
                i8 = 3600;
            } else if (Intrinsics.areEqual(effect, "pulse")) {
                i8 = 2200;
            } else {
                i8 = 2800;
            }
            int i113 = i8;
            boolean z12 = z3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1875110032, 0, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.appearancePhase (PremiumProfileImage.kt:338)");
            }
            float phase8 = ((Number) PremiumProfileImageKt.rememberAppearancePhase(z12, i113, $composer2, 0).getValue()).floatValue();
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv1110 = SnapshotStateKt.mutableStateOf$default(Float.valueOf(1.0f), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv1110);
                obj2 = value$iv1110;
            } else {
                obj2 = it$iv;
            }
            width$delegate = (MutableState) obj2;
            CompositionLocal this_$iv8 = CompositionLocalsKt.getLocalDensity();
            float density8 = ((Density) $composer2.consume(this_$iv8)).getDensity();
            Iterable $this$map$iv9 = appearance.getNameColors();
            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv9, 10));
            while (r0.hasNext()) {
                destination$iv$iv.add(Color.box-impl(ColorKt.Color(4278190080L | Long.parseLong(StringsKt.drop((String) item$iv$iv, 1), CharsKt.checkRadix(16)))));
            }
            colors = (List) destination$iv$iv;
            base = ((Color) CollectionsKt.first(colors)).unbox-impl();
            if (!Intrinsics.areEqual(effect, "shimmer")) {
                if (!Intrinsics.areEqual(effect, "flow")) {
                    if (Intrinsics.areEqual(appearance.getNameStyleId(), "gradient")) {
                        brush = null;
                    } else {
                        brush = null;
                    }
                } else if (Intrinsics.areEqual(appearance.getNameStyleId(), "gradient")) {
                    brush = null;
                } else {
                    brush = null;
                }
            } else if (!Intrinsics.areEqual(effect, "flow")) {
                if (Intrinsics.areEqual(appearance.getNameStyleId(), "gradient")) {
                    brush = null;
                } else {
                    brush = null;
                }
            } else if (Intrinsics.areEqual(appearance.getNameStyleId(), "gradient")) {
                brush = null;
            } else {
                brush = null;
            }
            brush2 = brush;
            float pulse8 = (((float) Math.sin(((double) (phase8 * 2.0f)) * 3.141592653589793d)) + 1.0f) / 2.0f;
            if (Intrinsics.areEqual(effect, "pulse")) {
                shadow = null;
            } else {
                shadow = null;
            }
            shadow2 = shadow;
            if (Intrinsics.areEqual(effect, "pulse")) {
                j = base;
            } else {
                j = base;
            }
            ink = j;
            if (Intrinsics.areEqual(effect, "pulse")) {
                list = colors;
            } else {
                list = colors;
            }
            List pulseColors8 = list;
            if (!Intrinsics.areEqual(effect, "pulse")) {
                brush3 = brush2;
            } else {
                brush3 = brush2;
            }
            visibleBrush = brush3;
            if (brush3 == null) {
                textStyle = TextStyle.copy-p1EtxEg$default(style, ink, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, shadow2, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769022, (Object) null);
            } else {
                textStyle = TextStyle.copy-Ns73l9s$default(style, visibleBrush, 0.0f, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, shadow2, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 33538046, (Object) null);
            }
            TextStyle nameStyle8 = textStyle;
            modifier2 = modifier;
            it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv1111 = (v1) -> {
                    return ProfileUsername_nW1ISZY$lambda$7$0(r0, v1);
                };
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv1111);
                obj3 = value$iv1111;
            } else {
                obj3 = it$iv2;
            }
            TextKt.Text-Nvy7gAk(displayName8, OnRemeasuredModifierKt.onSizeChanged(modifier2, (Function1) obj3), 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, textAlign, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, maxLines, 0, (Function1) null, nameStyle8, $composer2, 0, 384 | (14 & ($dirty >> 9)) | (57344 & $dirty), 109564);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier10 = modifier;
            TextAlign textAlign9 = textAlign;
            int i114 = maxLines;
            scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                return ProfileUsername_nW1ISZY$lambda$8(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
    }

    private static final float ProfileUsername_nW1ISZY$lambda$2(MutableState<Float> mutableState) {
        return ((Number) ((State) mutableState).getValue()).floatValue();
    }

    private static final void ProfileUsername_nW1ISZY$lambda$3(MutableState<Float> mutableState, float f) {
        Object value$iv = Float.valueOf(f);
        mutableState.setValue(value$iv);
    }

    private static final Unit ProfileUsername_nW1ISZY$lambda$7$0(MutableState $width$delegate, IntSize it) {
        $width$delegate.setValue(Float.valueOf(RangesKt.coerceAtLeast((int) (it.unbox-impl() >> 32), 1.0f)));
        return Unit.INSTANCE;
    }
}
