/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.material.icons.Icons
 *  androidx.compose.material.icons.Icons$AutoMirrored$Filled
 *  androidx.compose.material.icons.Icons$Filled
 *  androidx.compose.material.icons.automirrored.filled.ExitToAppKt
 *  androidx.compose.material.icons.filled.BrushKt
 *  androidx.compose.material.icons.filled.CloudDownloadKt
 *  androidx.compose.material.icons.filled.DevicesKt
 *  androidx.compose.material.icons.filled.EditKt
 *  androidx.compose.material.icons.filled.SettingsKt
 *  androidx.compose.material.icons.filled.StarsKt
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.input.key.Key
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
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

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B1\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u00020\n\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0015\u0010\u0011j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001c\u00a8\u0006\u001d"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileAction;", "", "label", "", "keyLabel", "key", "Landroidx/compose/ui/input/key/Key;", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "accent", "Landroidx/compose/ui/graphics/Color;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;JLandroidx/compose/ui/graphics/vector/ImageVector;J)V", "getLabel", "()Ljava/lang/String;", "getKeyLabel", "getKey-EK5gGoQ", "()J", "J", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getAccent-0d7_KjU", "Edit", "Appearance", "Devices", "Settings", "Downloads", "Points", "Logout", "KawaiiAnimesKMP:composeApp"})
public final class ProfileAction
extends Enum<ProfileAction> {
    private final String label;
    private final String keyLabel;
    private final long key;
    private final ImageVector icon;
    private final long accent;
    public static final /* enum */ ProfileAction Edit = new ProfileAction("Editar perfil", "E", Key.Companion.getE-EK5gGoQ(), EditKt.getEdit((Icons.Filled)Icons.INSTANCE.getDefault()), ColorKt.Color((long)4282557941L));
    public static final /* enum */ ProfileAction Appearance = new ProfileAction("Apariencia", "A", Key.Companion.getA-EK5gGoQ(), BrushKt.getBrush((Icons.Filled)Icons.INSTANCE.getDefault()), ColorKt.Color((long)4289956095L));
    public static final /* enum */ ProfileAction Devices = new ProfileAction("Dispositivos", "P", Key.Companion.getP-EK5gGoQ(), DevicesKt.getDevices((Icons.Filled)Icons.INSTANCE.getDefault()), ColorKt.Color((long)4294951175L));
    public static final /* enum */ ProfileAction Settings = new ProfileAction("Ajustes", "S", Key.Companion.getS-EK5gGoQ(), SettingsKt.getSettings((Icons.Filled)Icons.INSTANCE.getDefault()), ColorKt.Color((long)4289773253L));
    public static final /* enum */ ProfileAction Downloads = new ProfileAction("Descargas", "D", Key.Companion.getD-EK5gGoQ(), CloudDownloadKt.getCloudDownload((Icons.Filled)Icons.INSTANCE.getDefault()), ColorKt.Color((long)4293467747L));
    public static final /* enum */ ProfileAction Points = new ProfileAction("Kawaii Points", "K", Key.Companion.getK-EK5gGoQ(), StarsKt.getStars((Icons.Filled)Icons.INSTANCE.getDefault()), ColorKt.Color((long)4294951175L));
    public static final /* enum */ ProfileAction Logout = new ProfileAction("Cerrar sesi\u00f3n", "Q", Key.Companion.getQ-EK5gGoQ(), ExitToAppKt.getExitToApp((Icons.AutoMirrored.Filled)Icons.AutoMirrored.Filled.INSTANCE), ColorKt.Color((long)4293874512L));
    private static final /* synthetic */ ProfileAction[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private ProfileAction(String label, String keyLabel, long key, ImageVector icon, long accent) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.label = var3_3;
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

    public final long getKey-EK5gGoQ() {
        return this.key;
    }

    public final ImageVector getIcon() {
        return this.icon;
    }

    public final long getAccent-0d7_KjU() {
        return this.accent;
    }

    public static ProfileAction[] values() {
        return (ProfileAction[])$VALUES.clone();
    }

    public static ProfileAction valueOf(String value) {
        String string2;
        return Enum.valueOf(ProfileAction.class, string2);
    }

    public static EnumEntries<ProfileAction> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ ProfileAction[] $values() {
        ProfileAction[] profileActionArray = new ProfileAction[7];
        ProfileAction[] profileActionArray2 = profileActionArray;
        profileActionArray[0] = Edit;
        profileActionArray2[1] = Appearance;
        profileActionArray2[2] = Devices;
        profileActionArray2[3] = Settings;
        profileActionArray2[4] = Downloads;
        profileActionArray2[5] = Points;
        profileActionArray2[6] = Logout;
        return profileActionArray2;
    }

    static {
        ProfileAction[] profileActionArray = new ProfileAction[7];
        ProfileAction[] profileActionArray2 = profileActionArray;
        profileActionArray[0] = Edit;
        profileActionArray2[1] = Appearance;
        profileActionArray2[2] = Devices;
        profileActionArray2[3] = Settings;
        profileActionArray2[4] = Downloads;
        profileActionArray2[5] = Points;
        profileActionArray2[6] = Logout;
        $VALUES = profileActionArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])profileActionArray2);
    }
}

