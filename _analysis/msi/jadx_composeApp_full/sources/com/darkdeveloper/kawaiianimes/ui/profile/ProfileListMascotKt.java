package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasEffects;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasEffectsKt;
import kawaiianimeskmp.composeapp.generated.resources.Drawable0_commonMainKt;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.compose.resources.DrawableResource;

/* JADX INFO: compiled from: ProfileListMascot.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileListMascotKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0019\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007b\u0002\b\u0005¢\u0006\u0002\u0010\u0004¨\u0006\u0006"}, d2 = {"profileListMascot", "Lorg/jetbrains/compose/resources/DrawableResource;", "type", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListType;", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListType;Landroidx/compose/runtime/Composer;I)Lorg/jetbrains/compose/resources/DrawableResource;", "Landroidx/compose/runtime/Composable;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nProfileListMascot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileListMascot.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileListMascotKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,30:1\n75#2:31\n*S KotlinDebug\n*F\n+ 1 ProfileListMascot.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileListMascotKt\n*L\n18#1:31\n*E\n"})
public final class ProfileListMascotKt {

    /* JADX INFO: compiled from: ProfileListMascot.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileListMascotKt$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProfileListType.values().length];
            try {
                iArr[ProfileListType.FAVORITES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProfileListType.WATCHING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProfileListType.COMPLETED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProfileListType.WATCH_LATER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @FunctionKeyMeta(key = -1336871222, startOffset = 939, endOffset = 1693)
    @Composable
    public static final DrawableResource profileListMascot(ProfileListType type, Composer $composer, int $changed) {
        DrawableResource profile_watch_later_mascot;
        Intrinsics.checkNotNullParameter(type, "type");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1336871222, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.profileListMascot (ProfileListMascot.kt:16)");
        }
        CompositionLocal this_$iv = ChristmasEffectsKt.getLocalChristmasEffects();
        boolean christmas = ((ChristmasEffects) $composer.consume(this_$iv)).getDecorations();
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                profile_watch_later_mascot = !christmas ? Drawable0_commonMainKt.getProfile_favorites_mascot(Res.drawable.INSTANCE) : Drawable0_commonMainKt.getProfile_favorites_christmas(Res.drawable.INSTANCE);
                break;
            case 2:
                profile_watch_later_mascot = !christmas ? Drawable0_commonMainKt.getProfile_watching_mascot(Res.drawable.INSTANCE) : Drawable0_commonMainKt.getProfile_watching_christmas(Res.drawable.INSTANCE);
                break;
            case 3:
                profile_watch_later_mascot = !christmas ? Drawable0_commonMainKt.getProfile_completed_mascot(Res.drawable.INSTANCE) : Drawable0_commonMainKt.getProfile_completed_christmas(Res.drawable.INSTANCE);
                break;
            case 4:
                profile_watch_later_mascot = !christmas ? Drawable0_commonMainKt.getProfile_watch_later_mascot(Res.drawable.INSTANCE) : Drawable0_commonMainKt.getProfile_watch_later_christmas(Res.drawable.INSTANCE);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return profile_watch_later_mascot;
    }
}
