package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ExitToAppKt;
import androidx.compose.material.icons.filled.BrushKt;
import androidx.compose.material.icons.filled.CloudDownloadKt;
import androidx.compose.material.icons.filled.DevicesKt;
import androidx.compose.material.icons.filled.EditKt;
import androidx.compose.material.icons.filled.SettingsKt;
import androidx.compose.material.icons.filled.StarsKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.key.Key;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v8 com.darkdeveloper.kawaiianimes.ui.profile.ProfileAction[], still in use, count: 1, list:
  (r0v8 com.darkdeveloper.kawaiianimes.ui.profile.ProfileAction[]) from 0x0141: INVOKE (r0v8 com.darkdeveloper.kawaiianimes.ui.profile.ProfileAction[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[WRAPPED]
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
/* JADX INFO: compiled from: ProfileLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileAction.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B1\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u00020\n¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0015\u0010\u0011j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001c¨\u0006\u001d"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileAction;", "", "label", "", "keyLabel", "key", "Landroidx/compose/ui/input/key/Key;", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "accent", "Landroidx/compose/ui/graphics/Color;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;JLandroidx/compose/ui/graphics/vector/ImageVector;J)V", "getLabel", "()Ljava/lang/String;", "getKeyLabel", "getKey-EK5gGoQ", "()J", "J", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getAccent-0d7_KjU", "Edit", "Appearance", "Devices", "Settings", "Downloads", "Points", "Logout", "KawaiiAnimesKMP:composeApp"})
public final class ProfileAction {
    Edit("Editar perfil", "E", Key.Companion.getE-EK5gGoQ(), EditKt.getEdit(Icons.INSTANCE.getDefault()), ColorKt.Color(4282557941L)),
    Appearance("Apariencia", "A", Key.Companion.getA-EK5gGoQ(), BrushKt.getBrush(Icons.INSTANCE.getDefault()), ColorKt.Color(4289956095L)),
    Devices("Dispositivos", "P", Key.Companion.getP-EK5gGoQ(), DevicesKt.getDevices(Icons.INSTANCE.getDefault()), ColorKt.Color(4294951175L)),
    Settings("Ajustes", "S", Key.Companion.getS-EK5gGoQ(), SettingsKt.getSettings(Icons.INSTANCE.getDefault()), ColorKt.Color(4289773253L)),
    Downloads("Descargas", "D", Key.Companion.getD-EK5gGoQ(), CloudDownloadKt.getCloudDownload(Icons.INSTANCE.getDefault()), ColorKt.Color(4293467747L)),
    Points("Kawaii Points", "K", Key.Companion.getK-EK5gGoQ(), StarsKt.getStars(Icons.INSTANCE.getDefault()), ColorKt.Color(4294951175L)),
    Logout("Cerrar sesión", "Q", Key.Companion.getQ-EK5gGoQ(), ExitToAppKt.getExitToApp(Icons.AutoMirrored.Filled.INSTANCE), ColorKt.Color(4293874512L));

    private final String label;
    private final String keyLabel;
    private final long key;
    private final ImageVector icon;
    private final long accent;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(new ProfileAction[]{Edit, Appearance, Devices, Settings, Downloads, Points, Logout});

    public static ProfileAction[] values() {
        return (ProfileAction[]) $VALUES.clone();
    }

    public static ProfileAction valueOf(String value) {
        return (ProfileAction) Enum.valueOf(ProfileAction.class, value);
    }

    public static EnumEntries<ProfileAction> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ ProfileAction[] $values() {
        return new ProfileAction[]{Edit, Appearance, Devices, Settings, Downloads, Points, Logout};
    }

    private ProfileAction(String label, String keyLabel, long key, ImageVector icon, long accent) {
        super($enum$name, $enum$ordinal);
        this.label = label;
        this.keyLabel = keyLabel;
        this.key = key;
        this.icon = icon;
        this.accent = accent;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getKeyLabel() {
        return this.keyLabel;
    }

    /* JADX INFO: renamed from: getKey-EK5gGoQ, reason: not valid java name */
    public final long m1652getKeyEK5gGoQ() {
        return this.key;
    }

    public final ImageVector getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: getAccent-0d7_KjU, reason: not valid java name */
    public final long m1653getAccent0d7_KjU() {
        return this.accent;
    }

    static {
    }
}
