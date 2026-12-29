/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.compose.resources.DrawableResource
 */
package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasEffects;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasEffectsKt;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileListType;
import kawaiianimeskmp.composeapp.generated.resources.Drawable0_commonMainKt;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.compose.resources.DrawableResource;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0019\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007b\u0002\b\u0005\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0006"}, d2={"profileListMascot", "Lorg/jetbrains/compose/resources/DrawableResource;", "type", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListType;", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListType;Landroidx/compose/runtime/Composer;I)Lorg/jetbrains/compose/resources/DrawableResource;", "Landroidx/compose/runtime/Composable;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nProfileListMascot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileListMascot.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileListMascotKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,30:1\n75#2:31\n*S KotlinDebug\n*F\n+ 1 ProfileListMascot.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileListMascotKt\n*L\n18#1:31\n*E\n"})
public final class ProfileListMascotKt {
    @Composable
    @FunctionKeyMeta(key=-1336871222, startOffset=939, endOffset=1693)
    public static final DrawableResource profileListMascot(ProfileListType type, Composer $composer, int $changed2) {
        ProfileListType profileListType;
        DrawableResource drawableResource;
        Intrinsics.checkNotNullParameter((Object)((Object)type), (String)"type");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-1336871222, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.profileListMascot (ProfileListMascot.kt:16)");
        }
        CompositionLocal $changed2 = (CompositionLocal)ChristmasEffectsKt.getLocalChristmasEffects();
        $composer = $composer.consume((CompositionLocal)drawableResource);
        boolean christmas = ((ChristmasEffects)$composer).getDecorations();
        DrawableResource drawableResource2 = switch (WhenMappings.$EnumSwitchMapping$0[profileListType.ordinal()]) {
            case 1 -> {
                if (christmas) {
                    yield Drawable0_commonMainKt.getProfile_favorites_christmas(Res.drawable.INSTANCE);
                }
                yield Drawable0_commonMainKt.getProfile_favorites_mascot(Res.drawable.INSTANCE);
            }
            case 2 -> {
                if (christmas) {
                    yield Drawable0_commonMainKt.getProfile_watching_christmas(Res.drawable.INSTANCE);
                }
                yield Drawable0_commonMainKt.getProfile_watching_mascot(Res.drawable.INSTANCE);
            }
            case 3 -> {
                if (christmas) {
                    yield Drawable0_commonMainKt.getProfile_completed_christmas(Res.drawable.INSTANCE);
                }
                yield Drawable0_commonMainKt.getProfile_completed_mascot(Res.drawable.INSTANCE);
            }
            case 4 -> {
                void var1_2;
                if (var1_2 != false) {
                    yield Drawable0_commonMainKt.getProfile_watch_later_christmas(Res.drawable.INSTANCE);
                }
                yield Drawable0_commonMainKt.getProfile_watch_later_mascot(Res.drawable.INSTANCE);
            }
            default -> throw new NoWhenBranchMatchedException();
        };
        drawableResource = drawableResource2;
        return drawableResource2;
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[ProfileListType.values().length];
            try {
                nArray[ProfileListType.FAVORITES.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ProfileListType.WATCHING.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ProfileListType.COMPLETED.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ProfileListType.WATCH_LATER.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

