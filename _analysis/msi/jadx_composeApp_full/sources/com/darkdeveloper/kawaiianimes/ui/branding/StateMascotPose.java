package com.darkdeveloper.kawaiianimes.ui.branding;

import kawaiianimeskmp.composeapp.generated.resources.Drawable0_commonMainKt;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.compose.resources.DrawableResource;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v4 com.darkdeveloper.kawaiianimes.ui.branding.StateMascotPose[], still in use, count: 1, list:
  (r0v4 com.darkdeveloper.kawaiianimes.ui.branding.StateMascotPose[]) from 0x006a: INVOKE (r0v4 com.darkdeveloper.kawaiianimes.ui.branding.StateMascotPose[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[WRAPPED]
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(Unknown Source)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: StateMascot.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/branding/StateMascotPose.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/branding/StateMascotPose;", "", "standard", "Lorg/jetbrains/compose/resources/DrawableResource;", "christmas", "<init>", "(Ljava/lang/String;ILorg/jetbrains/compose/resources/DrawableResource;Lorg/jetbrains/compose/resources/DrawableResource;)V", "getStandard$KawaiiAnimesKMP_composeApp", "()Lorg/jetbrains/compose/resources/DrawableResource;", "getChristmas$KawaiiAnimesKMP_composeApp", "Search", "EmptyBox", "Error", "KawaiiAnimesKMP:composeApp"})
public final class StateMascotPose {
    Search(Drawable0_commonMainKt.getState_mascot_search(Res.drawable.INSTANCE), Drawable0_commonMainKt.getChristmas_empty_search(Res.drawable.INSTANCE)),
    EmptyBox(Drawable0_commonMainKt.getState_mascot_empty_box(Res.drawable.INSTANCE), Drawable0_commonMainKt.getChristmas_empty_box(Res.drawable.INSTANCE)),
    Error(Drawable0_commonMainKt.getState_mascot_error(Res.drawable.INSTANCE), Drawable0_commonMainKt.getChristmas_error_lights(Res.drawable.INSTANCE));

    private final DrawableResource standard;
    private final DrawableResource christmas;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(new StateMascotPose[]{Search, EmptyBox, Error});

    public static StateMascotPose[] values() {
        return (StateMascotPose[]) $VALUES.clone();
    }

    public static StateMascotPose valueOf(String value) {
        return (StateMascotPose) Enum.valueOf(StateMascotPose.class, value);
    }

    private static EnumEntries<StateMascotPose> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ StateMascotPose[] $values() {
        return new StateMascotPose[]{Search, EmptyBox, Error};
    }

    private StateMascotPose(DrawableResource standard, DrawableResource christmas) {
        super($enum$name, $enum$ordinal);
        this.standard = standard;
        this.christmas = christmas;
    }

    public final DrawableResource getStandard$KawaiiAnimesKMP_composeApp() {
        return this.standard;
    }

    public final DrawableResource getChristmas$KawaiiAnimesKMP_composeApp() {
        return this.christmas;
    }

    static {
    }
}
