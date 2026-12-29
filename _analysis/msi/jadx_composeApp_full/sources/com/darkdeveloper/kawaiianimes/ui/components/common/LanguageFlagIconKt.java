package com.darkdeveloper.kawaiianimes.ui.components.common;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import kawaiianimeskmp.composeapp.generated.resources.Drawable0_commonMainKt;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.compose.resources.DrawableResource;
import org.jetbrains.compose.resources.ImageResourcesKt;

/* JADX INFO: compiled from: LanguageFlagIcon.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/common/LanguageFlagIconKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aS\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007H\u0007b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u0010"}, d2 = {"LanguageFlagIcon", "", "language", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "modifier", "Landroidx/compose/ui/Modifier;", "width", "Landroidx/compose/ui/unit/Dp;", "height", "cornerRadius", "LanguageFlagIcon-mkeQTyY", "(Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;Landroidx/compose/ui/Modifier;FFFLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nLanguageFlagIcon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanguageFlagIcon.kt\ncom/darkdeveloper/kawaiianimes/ui/components/common/LanguageFlagIconKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,46:1\n142#2:47\n142#2:48\n142#2:49\n*S KotlinDebug\n*F\n+ 1 LanguageFlagIcon.kt\ncom/darkdeveloper/kawaiianimes/ui/components/common/LanguageFlagIconKt\n*L\n24#1:47\n25#1:48\n26#1:49\n*E\n"})
public final class LanguageFlagIconKt {

    /* JADX INFO: compiled from: LanguageFlagIcon.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/common/LanguageFlagIconKt$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AnimeLanguage.values().length];
            try {
                iArr[AnimeLanguage.SUBTITULADO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnimeLanguage.LATINO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AnimeLanguage.CASTELLANO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit LanguageFlagIcon_mkeQTyY$lambda$0(AnimeLanguage $language, Modifier $modifier, float $width, float $height, float $cornerRadius, int $$changed, int $$default, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        m1014LanguageFlagIconmkeQTyY($language, $modifier, $width, $height, $cornerRadius, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit LanguageFlagIcon_mkeQTyY$lambda$1(AnimeLanguage $language, Modifier $modifier, float $width, float $height, float $cornerRadius, int $$changed, int $$default, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        m1014LanguageFlagIconmkeQTyY($language, $modifier, $width, $height, $cornerRadius, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:25:0x006f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0077  */
    /* JADX WARN: Code duplicated, block: B:28:0x0080  */
    /* JADX WARN: Code duplicated, block: B:30:0x008d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0093  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:40:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00db  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:55:0x010c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0110  */
    /* JADX WARN: Code duplicated, block: B:59:0x011d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0124  */
    /* JADX WARN: Code duplicated, block: B:64:0x0132  */
    /* JADX WARN: Code duplicated, block: B:67:0x0140  */
    /* JADX WARN: Code duplicated, block: B:70:0x014e  */
    /* JADX WARN: Code duplicated, block: B:73:0x015a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0168  */
    /* JADX WARN: Code duplicated, block: B:78:0x0173  */
    /* JADX WARN: Code duplicated, block: B:81:0x0189 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:82:0x018a  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:86:0x01be  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:92:0x0210  */
    /* JADX WARN: Code duplicated, block: B:95:0x0222  */
    /* JADX WARN: Code duplicated, block: B:98:0x0238 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -859336658, startOffset = 869, endOffset = 1569)
    @Composable
    /* JADX INFO: renamed from: LanguageFlagIcon-mkeQTyY, reason: not valid java name */
    public static final void m1014LanguageFlagIconmkeQTyY(AnimeLanguage language, Modifier modifier, float width, float height, float cornerRadius, Composer $composer, int $changed, int i) throws NoWhenBranchMatchedException {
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
        DrawableResource flag_es;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2;
        Composer $composer2 = $composer.startRestartGroup(-859336658);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(language == null ? -1 : language.ordinal()) ? 4 : 2;
        }
        if ((i & 2) == 0) {
            if (($changed & 48) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 32 : 16;
            }
            if ((i & 4) != 0) {
                if (($changed & 384) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(width)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                }
                if ((i & 8) != 0) {
                    if (($changed & 3072) == 0) {
                        i6 = $dirty;
                        if ($composer2.changed(height)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                    }
                    if ((i & 16) != 0) {
                        if (($changed & 24576) == 0) {
                            i8 = $dirty;
                            if ($composer2.changed(cornerRadius)) {
                                i9 = 16384;
                            } else {
                                i9 = 8192;
                            }
                        }
                        if (($dirty & 9363) != 9362) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            $composer2.skipToGroupEnd();
                        } else {
                            if ((i & 2) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 4) != 0) {
                                width = Dp.constructor-impl(24.0f);
                            }
                            if ((i & 8) != 0) {
                                height = Dp.constructor-impl(16.0f);
                            }
                            if ((i & 16) != 0) {
                                cornerRadius = Dp.constructor-impl(2.0f);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-859336658, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIcon (LanguageFlagIcon.kt:26)");
                            }
                            if (language == null) {
                                switch (WhenMappings.$EnumSwitchMapping$0[language.ordinal()]) {
                                    case 1:
                                        flag_es = Drawable0_commonMainKt.getFlag_jp(Res.drawable.INSTANCE);
                                        break;
                                    case 2:
                                        flag_es = Drawable0_commonMainKt.getFlag_mx(Res.drawable.INSTANCE);
                                        break;
                                    case 3:
                                        flag_es = Drawable0_commonMainKt.getFlag_es(Res.drawable.INSTANCE);
                                        break;
                                    default:
                                        throw new NoWhenBranchMatchedException();
                                }
                                ImageKt.Image(ImageResourcesKt.painterResource(flag_es, $composer2, 0), language.getDisplayName(), ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(modifier, width), height), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(cornerRadius)), (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, $composer2, 24576 | Painter.$stable, 104);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                            } else {
                                scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup2 != null) {
                                    Modifier modifier2 = modifier;
                                    float f = width;
                                    float f2 = height;
                                    float f3 = cornerRadius;
                                    scopeUpdateScopeEndRestartGroup2.updateScope((v7, v8) -> {
                                        return LanguageFlagIcon_mkeQTyY$lambda$0(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                                    });
                                    return;
                                }
                                return;
                            }
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier3 = modifier;
                            float f4 = width;
                            float f5 = height;
                            float f6 = cornerRadius;
                            scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                                return LanguageFlagIcon_mkeQTyY$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                            });
                        }
                    }
                    i8 = $dirty;
                    i9 = 24576;
                    $dirty = i8 | i9;
                    if (($dirty & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        $composer2.skipToGroupEnd();
                    } else {
                        if ((i & 2) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 4) != 0) {
                            width = Dp.constructor-impl(24.0f);
                        }
                        if ((i & 8) != 0) {
                            height = Dp.constructor-impl(16.0f);
                        }
                        if ((i & 16) != 0) {
                            cornerRadius = Dp.constructor-impl(2.0f);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-859336658, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIcon (LanguageFlagIcon.kt:26)");
                        }
                        if (language == null) {
                            switch (WhenMappings.$EnumSwitchMapping$0[language.ordinal()]) {
                                case 1:
                                    flag_es = Drawable0_commonMainKt.getFlag_jp(Res.drawable.INSTANCE);
                                    break;
                                case 2:
                                    flag_es = Drawable0_commonMainKt.getFlag_mx(Res.drawable.INSTANCE);
                                    break;
                                case 3:
                                    flag_es = Drawable0_commonMainKt.getFlag_es(Res.drawable.INSTANCE);
                                    break;
                                default:
                                    throw new NoWhenBranchMatchedException();
                            }
                            ImageKt.Image(ImageResourcesKt.painterResource(flag_es, $composer2, 0), language.getDisplayName(), ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(modifier, width), height), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(cornerRadius)), (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, $composer2, 24576 | Painter.$stable, 104);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup2 != null) {
                                Modifier modifier4 = modifier;
                                float f7 = width;
                                float f8 = height;
                                float f9 = cornerRadius;
                                scopeUpdateScopeEndRestartGroup2.updateScope((v7, v8) -> {
                                    return LanguageFlagIcon_mkeQTyY$lambda$0(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                                });
                                return;
                            }
                            return;
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier5 = modifier;
                        float f10 = width;
                        float f11 = height;
                        float f12 = cornerRadius;
                        scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                            return LanguageFlagIcon_mkeQTyY$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                        });
                    }
                }
                i6 = $dirty;
                i7 = 3072;
                $dirty = i6 | i7;
                if ((i & 16) != 0) {
                    if (($changed & 24576) == 0) {
                        i8 = $dirty;
                        if ($composer2.changed(cornerRadius)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                    }
                    if (($dirty & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        $composer2.skipToGroupEnd();
                    } else {
                        if ((i & 2) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 4) != 0) {
                            width = Dp.constructor-impl(24.0f);
                        }
                        if ((i & 8) != 0) {
                            height = Dp.constructor-impl(16.0f);
                        }
                        if ((i & 16) != 0) {
                            cornerRadius = Dp.constructor-impl(2.0f);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-859336658, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIcon (LanguageFlagIcon.kt:26)");
                        }
                        if (language == null) {
                            switch (WhenMappings.$EnumSwitchMapping$0[language.ordinal()]) {
                                case 1:
                                    flag_es = Drawable0_commonMainKt.getFlag_jp(Res.drawable.INSTANCE);
                                    break;
                                case 2:
                                    flag_es = Drawable0_commonMainKt.getFlag_mx(Res.drawable.INSTANCE);
                                    break;
                                case 3:
                                    flag_es = Drawable0_commonMainKt.getFlag_es(Res.drawable.INSTANCE);
                                    break;
                                default:
                                    throw new NoWhenBranchMatchedException();
                            }
                            ImageKt.Image(ImageResourcesKt.painterResource(flag_es, $composer2, 0), language.getDisplayName(), ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(modifier, width), height), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(cornerRadius)), (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, $composer2, 24576 | Painter.$stable, 104);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup2 != null) {
                                Modifier modifier6 = modifier;
                                float f13 = width;
                                float f14 = height;
                                float f15 = cornerRadius;
                                scopeUpdateScopeEndRestartGroup2.updateScope((v7, v8) -> {
                                    return LanguageFlagIcon_mkeQTyY$lambda$0(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                                });
                                return;
                            }
                            return;
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier7 = modifier;
                        float f16 = width;
                        float f17 = height;
                        float f18 = cornerRadius;
                        scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                            return LanguageFlagIcon_mkeQTyY$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                        });
                    }
                }
                i8 = $dirty;
                i9 = 24576;
                $dirty = i8 | i9;
                if (($dirty & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 2) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 4) != 0) {
                        width = Dp.constructor-impl(24.0f);
                    }
                    if ((i & 8) != 0) {
                        height = Dp.constructor-impl(16.0f);
                    }
                    if ((i & 16) != 0) {
                        cornerRadius = Dp.constructor-impl(2.0f);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-859336658, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIcon (LanguageFlagIcon.kt:26)");
                    }
                    if (language == null) {
                        switch (WhenMappings.$EnumSwitchMapping$0[language.ordinal()]) {
                            case 1:
                                flag_es = Drawable0_commonMainKt.getFlag_jp(Res.drawable.INSTANCE);
                                break;
                            case 2:
                                flag_es = Drawable0_commonMainKt.getFlag_mx(Res.drawable.INSTANCE);
                                break;
                            case 3:
                                flag_es = Drawable0_commonMainKt.getFlag_es(Res.drawable.INSTANCE);
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        ImageKt.Image(ImageResourcesKt.painterResource(flag_es, $composer2, 0), language.getDisplayName(), ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(modifier, width), height), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(cornerRadius)), (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, $composer2, 24576 | Painter.$stable, 104);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup2 != null) {
                            Modifier modifier8 = modifier;
                            float f19 = width;
                            float f110 = height;
                            float f111 = cornerRadius;
                            scopeUpdateScopeEndRestartGroup2.updateScope((v7, v8) -> {
                                return LanguageFlagIcon_mkeQTyY$lambda$0(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                            });
                            return;
                        }
                        return;
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier9 = modifier;
                    float f112 = width;
                    float f113 = height;
                    float f114 = cornerRadius;
                    scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                        return LanguageFlagIcon_mkeQTyY$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                    });
                }
            }
            i4 = $dirty;
            i5 = 384;
            $dirty = i4 | i5;
            if ((i & 8) != 0) {
                if (($changed & 3072) == 0) {
                    i6 = $dirty;
                    if ($composer2.changed(height)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                }
                if ((i & 16) != 0) {
                    if (($changed & 24576) == 0) {
                        i8 = $dirty;
                        if ($composer2.changed(cornerRadius)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                    }
                    if (($dirty & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        $composer2.skipToGroupEnd();
                    } else {
                        if ((i & 2) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 4) != 0) {
                            width = Dp.constructor-impl(24.0f);
                        }
                        if ((i & 8) != 0) {
                            height = Dp.constructor-impl(16.0f);
                        }
                        if ((i & 16) != 0) {
                            cornerRadius = Dp.constructor-impl(2.0f);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-859336658, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIcon (LanguageFlagIcon.kt:26)");
                        }
                        if (language == null) {
                            switch (WhenMappings.$EnumSwitchMapping$0[language.ordinal()]) {
                                case 1:
                                    flag_es = Drawable0_commonMainKt.getFlag_jp(Res.drawable.INSTANCE);
                                    break;
                                case 2:
                                    flag_es = Drawable0_commonMainKt.getFlag_mx(Res.drawable.INSTANCE);
                                    break;
                                case 3:
                                    flag_es = Drawable0_commonMainKt.getFlag_es(Res.drawable.INSTANCE);
                                    break;
                                default:
                                    throw new NoWhenBranchMatchedException();
                            }
                            ImageKt.Image(ImageResourcesKt.painterResource(flag_es, $composer2, 0), language.getDisplayName(), ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(modifier, width), height), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(cornerRadius)), (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, $composer2, 24576 | Painter.$stable, 104);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup2 != null) {
                                Modifier modifier10 = modifier;
                                float f115 = width;
                                float f116 = height;
                                float f117 = cornerRadius;
                                scopeUpdateScopeEndRestartGroup2.updateScope((v7, v8) -> {
                                    return LanguageFlagIcon_mkeQTyY$lambda$0(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                                });
                                return;
                            }
                            return;
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier11 = modifier;
                        float f118 = width;
                        float f119 = height;
                        float f1110 = cornerRadius;
                        scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                            return LanguageFlagIcon_mkeQTyY$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                        });
                    }
                }
                i8 = $dirty;
                i9 = 24576;
                $dirty = i8 | i9;
                if (($dirty & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 2) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 4) != 0) {
                        width = Dp.constructor-impl(24.0f);
                    }
                    if ((i & 8) != 0) {
                        height = Dp.constructor-impl(16.0f);
                    }
                    if ((i & 16) != 0) {
                        cornerRadius = Dp.constructor-impl(2.0f);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-859336658, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIcon (LanguageFlagIcon.kt:26)");
                    }
                    if (language == null) {
                        switch (WhenMappings.$EnumSwitchMapping$0[language.ordinal()]) {
                            case 1:
                                flag_es = Drawable0_commonMainKt.getFlag_jp(Res.drawable.INSTANCE);
                                break;
                            case 2:
                                flag_es = Drawable0_commonMainKt.getFlag_mx(Res.drawable.INSTANCE);
                                break;
                            case 3:
                                flag_es = Drawable0_commonMainKt.getFlag_es(Res.drawable.INSTANCE);
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        ImageKt.Image(ImageResourcesKt.painterResource(flag_es, $composer2, 0), language.getDisplayName(), ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(modifier, width), height), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(cornerRadius)), (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, $composer2, 24576 | Painter.$stable, 104);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup2 != null) {
                            Modifier modifier12 = modifier;
                            float f1111 = width;
                            float f1112 = height;
                            float f1113 = cornerRadius;
                            scopeUpdateScopeEndRestartGroup2.updateScope((v7, v8) -> {
                                return LanguageFlagIcon_mkeQTyY$lambda$0(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                            });
                            return;
                        }
                        return;
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier13 = modifier;
                    float f1114 = width;
                    float f1115 = height;
                    float f1116 = cornerRadius;
                    scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                        return LanguageFlagIcon_mkeQTyY$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                    });
                }
            }
            i6 = $dirty;
            i7 = 3072;
            $dirty = i6 | i7;
            if ((i & 16) != 0) {
                if (($changed & 24576) == 0) {
                    i8 = $dirty;
                    if ($composer2.changed(cornerRadius)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                }
                if (($dirty & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 2) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 4) != 0) {
                        width = Dp.constructor-impl(24.0f);
                    }
                    if ((i & 8) != 0) {
                        height = Dp.constructor-impl(16.0f);
                    }
                    if ((i & 16) != 0) {
                        cornerRadius = Dp.constructor-impl(2.0f);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-859336658, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIcon (LanguageFlagIcon.kt:26)");
                    }
                    if (language == null) {
                        switch (WhenMappings.$EnumSwitchMapping$0[language.ordinal()]) {
                            case 1:
                                flag_es = Drawable0_commonMainKt.getFlag_jp(Res.drawable.INSTANCE);
                                break;
                            case 2:
                                flag_es = Drawable0_commonMainKt.getFlag_mx(Res.drawable.INSTANCE);
                                break;
                            case 3:
                                flag_es = Drawable0_commonMainKt.getFlag_es(Res.drawable.INSTANCE);
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        ImageKt.Image(ImageResourcesKt.painterResource(flag_es, $composer2, 0), language.getDisplayName(), ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(modifier, width), height), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(cornerRadius)), (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, $composer2, 24576 | Painter.$stable, 104);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup2 != null) {
                            Modifier modifier14 = modifier;
                            float f1117 = width;
                            float f1118 = height;
                            float f1119 = cornerRadius;
                            scopeUpdateScopeEndRestartGroup2.updateScope((v7, v8) -> {
                                return LanguageFlagIcon_mkeQTyY$lambda$0(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                            });
                            return;
                        }
                        return;
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier15 = modifier;
                    float f11110 = width;
                    float f11111 = height;
                    float f11112 = cornerRadius;
                    scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                        return LanguageFlagIcon_mkeQTyY$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                    });
                }
            }
            i8 = $dirty;
            i9 = 24576;
            $dirty = i8 | i9;
            if (($dirty & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 2) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 4) != 0) {
                    width = Dp.constructor-impl(24.0f);
                }
                if ((i & 8) != 0) {
                    height = Dp.constructor-impl(16.0f);
                }
                if ((i & 16) != 0) {
                    cornerRadius = Dp.constructor-impl(2.0f);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-859336658, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIcon (LanguageFlagIcon.kt:26)");
                }
                if (language == null) {
                    switch (WhenMappings.$EnumSwitchMapping$0[language.ordinal()]) {
                        case 1:
                            flag_es = Drawable0_commonMainKt.getFlag_jp(Res.drawable.INSTANCE);
                            break;
                        case 2:
                            flag_es = Drawable0_commonMainKt.getFlag_mx(Res.drawable.INSTANCE);
                            break;
                        case 3:
                            flag_es = Drawable0_commonMainKt.getFlag_es(Res.drawable.INSTANCE);
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    ImageKt.Image(ImageResourcesKt.painterResource(flag_es, $composer2, 0), language.getDisplayName(), ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(modifier, width), height), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(cornerRadius)), (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, $composer2, 24576 | Painter.$stable, 104);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup2 != null) {
                        Modifier modifier16 = modifier;
                        float f11113 = width;
                        float f11114 = height;
                        float f11115 = cornerRadius;
                        scopeUpdateScopeEndRestartGroup2.updateScope((v7, v8) -> {
                            return LanguageFlagIcon_mkeQTyY$lambda$0(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                        });
                        return;
                    }
                    return;
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier17 = modifier;
                float f11116 = width;
                float f11117 = height;
                float f11118 = cornerRadius;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return LanguageFlagIcon_mkeQTyY$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
        }
        i2 = $dirty;
        i3 = 48;
        $dirty = i2 | i3;
        if ((i & 4) != 0) {
            if (($changed & 384) == 0) {
                i4 = $dirty;
                if ($composer2.changed(width)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
            }
            if ((i & 8) != 0) {
                if (($changed & 3072) == 0) {
                    i6 = $dirty;
                    if ($composer2.changed(height)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                }
                if ((i & 16) != 0) {
                    if (($changed & 24576) == 0) {
                        i8 = $dirty;
                        if ($composer2.changed(cornerRadius)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                    }
                    if (($dirty & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        $composer2.skipToGroupEnd();
                    } else {
                        if ((i & 2) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 4) != 0) {
                            width = Dp.constructor-impl(24.0f);
                        }
                        if ((i & 8) != 0) {
                            height = Dp.constructor-impl(16.0f);
                        }
                        if ((i & 16) != 0) {
                            cornerRadius = Dp.constructor-impl(2.0f);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-859336658, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIcon (LanguageFlagIcon.kt:26)");
                        }
                        if (language == null) {
                            switch (WhenMappings.$EnumSwitchMapping$0[language.ordinal()]) {
                                case 1:
                                    flag_es = Drawable0_commonMainKt.getFlag_jp(Res.drawable.INSTANCE);
                                    break;
                                case 2:
                                    flag_es = Drawable0_commonMainKt.getFlag_mx(Res.drawable.INSTANCE);
                                    break;
                                case 3:
                                    flag_es = Drawable0_commonMainKt.getFlag_es(Res.drawable.INSTANCE);
                                    break;
                                default:
                                    throw new NoWhenBranchMatchedException();
                            }
                            ImageKt.Image(ImageResourcesKt.painterResource(flag_es, $composer2, 0), language.getDisplayName(), ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(modifier, width), height), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(cornerRadius)), (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, $composer2, 24576 | Painter.$stable, 104);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup2 != null) {
                                Modifier modifier18 = modifier;
                                float f11119 = width;
                                float f111110 = height;
                                float f111111 = cornerRadius;
                                scopeUpdateScopeEndRestartGroup2.updateScope((v7, v8) -> {
                                    return LanguageFlagIcon_mkeQTyY$lambda$0(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                                });
                                return;
                            }
                            return;
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier19 = modifier;
                        float f111112 = width;
                        float f111113 = height;
                        float f111114 = cornerRadius;
                        scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                            return LanguageFlagIcon_mkeQTyY$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                        });
                    }
                }
                i8 = $dirty;
                i9 = 24576;
                $dirty = i8 | i9;
                if (($dirty & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 2) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 4) != 0) {
                        width = Dp.constructor-impl(24.0f);
                    }
                    if ((i & 8) != 0) {
                        height = Dp.constructor-impl(16.0f);
                    }
                    if ((i & 16) != 0) {
                        cornerRadius = Dp.constructor-impl(2.0f);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-859336658, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIcon (LanguageFlagIcon.kt:26)");
                    }
                    if (language == null) {
                        switch (WhenMappings.$EnumSwitchMapping$0[language.ordinal()]) {
                            case 1:
                                flag_es = Drawable0_commonMainKt.getFlag_jp(Res.drawable.INSTANCE);
                                break;
                            case 2:
                                flag_es = Drawable0_commonMainKt.getFlag_mx(Res.drawable.INSTANCE);
                                break;
                            case 3:
                                flag_es = Drawable0_commonMainKt.getFlag_es(Res.drawable.INSTANCE);
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        ImageKt.Image(ImageResourcesKt.painterResource(flag_es, $composer2, 0), language.getDisplayName(), ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(modifier, width), height), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(cornerRadius)), (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, $composer2, 24576 | Painter.$stable, 104);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup2 != null) {
                            Modifier modifier110 = modifier;
                            float f111115 = width;
                            float f111116 = height;
                            float f111117 = cornerRadius;
                            scopeUpdateScopeEndRestartGroup2.updateScope((v7, v8) -> {
                                return LanguageFlagIcon_mkeQTyY$lambda$0(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                            });
                            return;
                        }
                        return;
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier111 = modifier;
                    float f111118 = width;
                    float f111119 = height;
                    float f1111110 = cornerRadius;
                    scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                        return LanguageFlagIcon_mkeQTyY$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                    });
                }
            }
            i6 = $dirty;
            i7 = 3072;
            $dirty = i6 | i7;
            if ((i & 16) != 0) {
                if (($changed & 24576) == 0) {
                    i8 = $dirty;
                    if ($composer2.changed(cornerRadius)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                }
                if (($dirty & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 2) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 4) != 0) {
                        width = Dp.constructor-impl(24.0f);
                    }
                    if ((i & 8) != 0) {
                        height = Dp.constructor-impl(16.0f);
                    }
                    if ((i & 16) != 0) {
                        cornerRadius = Dp.constructor-impl(2.0f);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-859336658, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIcon (LanguageFlagIcon.kt:26)");
                    }
                    if (language == null) {
                        switch (WhenMappings.$EnumSwitchMapping$0[language.ordinal()]) {
                            case 1:
                                flag_es = Drawable0_commonMainKt.getFlag_jp(Res.drawable.INSTANCE);
                                break;
                            case 2:
                                flag_es = Drawable0_commonMainKt.getFlag_mx(Res.drawable.INSTANCE);
                                break;
                            case 3:
                                flag_es = Drawable0_commonMainKt.getFlag_es(Res.drawable.INSTANCE);
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        ImageKt.Image(ImageResourcesKt.painterResource(flag_es, $composer2, 0), language.getDisplayName(), ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(modifier, width), height), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(cornerRadius)), (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, $composer2, 24576 | Painter.$stable, 104);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup2 != null) {
                            Modifier modifier112 = modifier;
                            float f1111111 = width;
                            float f1111112 = height;
                            float f1111113 = cornerRadius;
                            scopeUpdateScopeEndRestartGroup2.updateScope((v7, v8) -> {
                                return LanguageFlagIcon_mkeQTyY$lambda$0(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                            });
                            return;
                        }
                        return;
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier113 = modifier;
                    float f1111114 = width;
                    float f1111115 = height;
                    float f1111116 = cornerRadius;
                    scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                        return LanguageFlagIcon_mkeQTyY$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                    });
                }
            }
            i8 = $dirty;
            i9 = 24576;
            $dirty = i8 | i9;
            if (($dirty & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 2) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 4) != 0) {
                    width = Dp.constructor-impl(24.0f);
                }
                if ((i & 8) != 0) {
                    height = Dp.constructor-impl(16.0f);
                }
                if ((i & 16) != 0) {
                    cornerRadius = Dp.constructor-impl(2.0f);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-859336658, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIcon (LanguageFlagIcon.kt:26)");
                }
                if (language == null) {
                    switch (WhenMappings.$EnumSwitchMapping$0[language.ordinal()]) {
                        case 1:
                            flag_es = Drawable0_commonMainKt.getFlag_jp(Res.drawable.INSTANCE);
                            break;
                        case 2:
                            flag_es = Drawable0_commonMainKt.getFlag_mx(Res.drawable.INSTANCE);
                            break;
                        case 3:
                            flag_es = Drawable0_commonMainKt.getFlag_es(Res.drawable.INSTANCE);
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    ImageKt.Image(ImageResourcesKt.painterResource(flag_es, $composer2, 0), language.getDisplayName(), ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(modifier, width), height), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(cornerRadius)), (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, $composer2, 24576 | Painter.$stable, 104);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup2 != null) {
                        Modifier modifier114 = modifier;
                        float f1111117 = width;
                        float f1111118 = height;
                        float f1111119 = cornerRadius;
                        scopeUpdateScopeEndRestartGroup2.updateScope((v7, v8) -> {
                            return LanguageFlagIcon_mkeQTyY$lambda$0(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                        });
                        return;
                    }
                    return;
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier115 = modifier;
                float f11111110 = width;
                float f11111111 = height;
                float f11111112 = cornerRadius;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return LanguageFlagIcon_mkeQTyY$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
        }
        i4 = $dirty;
        i5 = 384;
        $dirty = i4 | i5;
        if ((i & 8) != 0) {
            if (($changed & 3072) == 0) {
                i6 = $dirty;
                if ($composer2.changed(height)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
            }
            if ((i & 16) != 0) {
                if (($changed & 24576) == 0) {
                    i8 = $dirty;
                    if ($composer2.changed(cornerRadius)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                }
                if (($dirty & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 2) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 4) != 0) {
                        width = Dp.constructor-impl(24.0f);
                    }
                    if ((i & 8) != 0) {
                        height = Dp.constructor-impl(16.0f);
                    }
                    if ((i & 16) != 0) {
                        cornerRadius = Dp.constructor-impl(2.0f);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-859336658, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIcon (LanguageFlagIcon.kt:26)");
                    }
                    if (language == null) {
                        switch (WhenMappings.$EnumSwitchMapping$0[language.ordinal()]) {
                            case 1:
                                flag_es = Drawable0_commonMainKt.getFlag_jp(Res.drawable.INSTANCE);
                                break;
                            case 2:
                                flag_es = Drawable0_commonMainKt.getFlag_mx(Res.drawable.INSTANCE);
                                break;
                            case 3:
                                flag_es = Drawable0_commonMainKt.getFlag_es(Res.drawable.INSTANCE);
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        ImageKt.Image(ImageResourcesKt.painterResource(flag_es, $composer2, 0), language.getDisplayName(), ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(modifier, width), height), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(cornerRadius)), (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, $composer2, 24576 | Painter.$stable, 104);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup2 != null) {
                            Modifier modifier116 = modifier;
                            float f11111113 = width;
                            float f11111114 = height;
                            float f11111115 = cornerRadius;
                            scopeUpdateScopeEndRestartGroup2.updateScope((v7, v8) -> {
                                return LanguageFlagIcon_mkeQTyY$lambda$0(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                            });
                            return;
                        }
                        return;
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier117 = modifier;
                    float f11111116 = width;
                    float f11111117 = height;
                    float f11111118 = cornerRadius;
                    scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                        return LanguageFlagIcon_mkeQTyY$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                    });
                }
            }
            i8 = $dirty;
            i9 = 24576;
            $dirty = i8 | i9;
            if (($dirty & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 2) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 4) != 0) {
                    width = Dp.constructor-impl(24.0f);
                }
                if ((i & 8) != 0) {
                    height = Dp.constructor-impl(16.0f);
                }
                if ((i & 16) != 0) {
                    cornerRadius = Dp.constructor-impl(2.0f);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-859336658, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIcon (LanguageFlagIcon.kt:26)");
                }
                if (language == null) {
                    switch (WhenMappings.$EnumSwitchMapping$0[language.ordinal()]) {
                        case 1:
                            flag_es = Drawable0_commonMainKt.getFlag_jp(Res.drawable.INSTANCE);
                            break;
                        case 2:
                            flag_es = Drawable0_commonMainKt.getFlag_mx(Res.drawable.INSTANCE);
                            break;
                        case 3:
                            flag_es = Drawable0_commonMainKt.getFlag_es(Res.drawable.INSTANCE);
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    ImageKt.Image(ImageResourcesKt.painterResource(flag_es, $composer2, 0), language.getDisplayName(), ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(modifier, width), height), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(cornerRadius)), (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, $composer2, 24576 | Painter.$stable, 104);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup2 != null) {
                        Modifier modifier118 = modifier;
                        float f11111119 = width;
                        float f111111110 = height;
                        float f111111111 = cornerRadius;
                        scopeUpdateScopeEndRestartGroup2.updateScope((v7, v8) -> {
                            return LanguageFlagIcon_mkeQTyY$lambda$0(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                        });
                        return;
                    }
                    return;
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier119 = modifier;
                float f111111112 = width;
                float f111111113 = height;
                float f111111114 = cornerRadius;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return LanguageFlagIcon_mkeQTyY$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
        }
        i6 = $dirty;
        i7 = 3072;
        $dirty = i6 | i7;
        if ((i & 16) != 0) {
            if (($changed & 24576) == 0) {
                i8 = $dirty;
                if ($composer2.changed(cornerRadius)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
            }
            if (($dirty & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 2) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 4) != 0) {
                    width = Dp.constructor-impl(24.0f);
                }
                if ((i & 8) != 0) {
                    height = Dp.constructor-impl(16.0f);
                }
                if ((i & 16) != 0) {
                    cornerRadius = Dp.constructor-impl(2.0f);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-859336658, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIcon (LanguageFlagIcon.kt:26)");
                }
                if (language == null) {
                    switch (WhenMappings.$EnumSwitchMapping$0[language.ordinal()]) {
                        case 1:
                            flag_es = Drawable0_commonMainKt.getFlag_jp(Res.drawable.INSTANCE);
                            break;
                        case 2:
                            flag_es = Drawable0_commonMainKt.getFlag_mx(Res.drawable.INSTANCE);
                            break;
                        case 3:
                            flag_es = Drawable0_commonMainKt.getFlag_es(Res.drawable.INSTANCE);
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    ImageKt.Image(ImageResourcesKt.painterResource(flag_es, $composer2, 0), language.getDisplayName(), ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(modifier, width), height), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(cornerRadius)), (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, $composer2, 24576 | Painter.$stable, 104);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup2 != null) {
                        Modifier modifier1110 = modifier;
                        float f111111115 = width;
                        float f111111116 = height;
                        float f111111117 = cornerRadius;
                        scopeUpdateScopeEndRestartGroup2.updateScope((v7, v8) -> {
                            return LanguageFlagIcon_mkeQTyY$lambda$0(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                        });
                        return;
                    }
                    return;
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier1111 = modifier;
                float f111111118 = width;
                float f111111119 = height;
                float f1111111110 = cornerRadius;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return LanguageFlagIcon_mkeQTyY$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
        }
        i8 = $dirty;
        i9 = 24576;
        $dirty = i8 | i9;
        if (($dirty & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 2) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if ((i & 4) != 0) {
                width = Dp.constructor-impl(24.0f);
            }
            if ((i & 8) != 0) {
                height = Dp.constructor-impl(16.0f);
            }
            if ((i & 16) != 0) {
                cornerRadius = Dp.constructor-impl(2.0f);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-859336658, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIcon (LanguageFlagIcon.kt:26)");
            }
            if (language == null) {
                switch (WhenMappings.$EnumSwitchMapping$0[language.ordinal()]) {
                    case 1:
                        flag_es = Drawable0_commonMainKt.getFlag_jp(Res.drawable.INSTANCE);
                        break;
                    case 2:
                        flag_es = Drawable0_commonMainKt.getFlag_mx(Res.drawable.INSTANCE);
                        break;
                    case 3:
                        flag_es = Drawable0_commonMainKt.getFlag_es(Res.drawable.INSTANCE);
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                ImageKt.Image(ImageResourcesKt.painterResource(flag_es, $composer2, 0), language.getDisplayName(), ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(modifier, width), height), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(cornerRadius)), (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, $composer2, 24576 | Painter.$stable, 104);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    Modifier modifier1112 = modifier;
                    float f1111111111 = width;
                    float f1111111112 = height;
                    float f1111111113 = cornerRadius;
                    scopeUpdateScopeEndRestartGroup2.updateScope((v7, v8) -> {
                        return LanguageFlagIcon_mkeQTyY$lambda$0(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                    });
                    return;
                }
                return;
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier1113 = modifier;
            float f1111111114 = width;
            float f1111111115 = height;
            float f1111111116 = cornerRadius;
            scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                return LanguageFlagIcon_mkeQTyY$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
    }
}
