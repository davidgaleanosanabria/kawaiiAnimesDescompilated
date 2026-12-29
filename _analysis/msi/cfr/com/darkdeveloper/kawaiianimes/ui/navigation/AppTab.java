/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.material.icons.Icons
 *  androidx.compose.material.icons.Icons$Filled
 *  androidx.compose.material.icons.filled.CalendarMonthKt
 *  androidx.compose.material.icons.filled.CategoryKt
 *  androidx.compose.material.icons.filled.ExploreKt
 *  androidx.compose.material.icons.filled.HomeKt
 *  androidx.compose.material.icons.filled.ManageAccountsKt
 *  androidx.compose.material.icons.filled.SearchKt
 *  androidx.compose.material.icons.filled.SettingsKt
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.compose.resources.StringResource
 */
package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CalendarMonthKt;
import androidx.compose.material.icons.filled.CategoryKt;
import androidx.compose.material.icons.filled.ExploreKt;
import androidx.compose.material.icons.filled.HomeKt;
import androidx.compose.material.icons.filled.ManageAccountsKt;
import androidx.compose.material.icons.filled.SearchKt;
import androidx.compose.material.icons.filled.SettingsKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String1_commonMainKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.compose.resources.StringResource;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppTab;", "", "id", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "labelResource", "Lorg/jetbrains/compose/resources/StringResource;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;Lorg/jetbrains/compose/resources/StringResource;)V", "getId", "()Ljava/lang/String;", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getLabelResource", "()Lorg/jetbrains/compose/resources/StringResource;", "HOME", "SEARCH", "DIRECTORY", "CALENDAR", "GENRES", "PROFILE", "SETTINGS", "KawaiiAnimesKMP:composeApp"})
public final class AppTab
extends Enum<AppTab> {
    private final String id;
    private final ImageVector icon;
    private final StringResource labelResource;
    public static final /* enum */ AppTab HOME = new AppTab("home", HomeKt.getHome((Icons.Filled)Icons.INSTANCE.getDefault()), String1_commonMainKt.getNav_home(Res.string.INSTANCE));
    public static final /* enum */ AppTab SEARCH = new AppTab("search", SearchKt.getSearch((Icons.Filled)Icons.INSTANCE.getDefault()), String1_commonMainKt.getNav_search(Res.string.INSTANCE));
    public static final /* enum */ AppTab DIRECTORY = new AppTab("explore", ExploreKt.getExplore((Icons.Filled)Icons.INSTANCE.getDefault()), String1_commonMainKt.getNav_explore(Res.string.INSTANCE));
    public static final /* enum */ AppTab CALENDAR = new AppTab("calendar", CalendarMonthKt.getCalendarMonth((Icons.Filled)Icons.INSTANCE.getDefault()), String1_commonMainKt.getNav_calendar(Res.string.INSTANCE));
    public static final /* enum */ AppTab GENRES = new AppTab("genres", CategoryKt.getCategory((Icons.Filled)Icons.INSTANCE.getDefault()), String1_commonMainKt.getNav_genres(Res.string.INSTANCE));
    public static final /* enum */ AppTab PROFILE = new AppTab("profile", ManageAccountsKt.getManageAccounts((Icons.Filled)Icons.INSTANCE.getDefault()), String1_commonMainKt.getNav_profile(Res.string.INSTANCE));
    public static final /* enum */ AppTab SETTINGS = new AppTab("settings", SettingsKt.getSettings((Icons.Filled)Icons.INSTANCE.getDefault()), String1_commonMainKt.getNav_settings(Res.string.INSTANCE));
    private static final /* synthetic */ AppTab[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private AppTab(String id, ImageVector icon, StringResource labelResource) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.id = var3_3;
        this.icon = icon;
        this.labelResource = labelResource;
    }

    public final String getId() {
        return this.id;
    }

    public final ImageVector getIcon() {
        return this.icon;
    }

    public final StringResource getLabelResource() {
        return this.labelResource;
    }

    public static AppTab[] values() {
        return (AppTab[])$VALUES.clone();
    }

    public static AppTab valueOf(String value) {
        String string2;
        return Enum.valueOf(AppTab.class, string2);
    }

    private static EnumEntries<AppTab> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ AppTab[] $values() {
        AppTab[] appTabArray = new AppTab[7];
        AppTab[] appTabArray2 = appTabArray;
        appTabArray[0] = HOME;
        appTabArray2[1] = SEARCH;
        appTabArray2[2] = DIRECTORY;
        appTabArray2[3] = CALENDAR;
        appTabArray2[4] = GENRES;
        appTabArray2[5] = PROFILE;
        appTabArray2[6] = SETTINGS;
        return appTabArray2;
    }

    static {
        AppTab[] appTabArray = new AppTab[7];
        AppTab[] appTabArray2 = appTabArray;
        appTabArray[0] = HOME;
        appTabArray2[1] = SEARCH;
        appTabArray2[2] = DIRECTORY;
        appTabArray2[3] = CALENDAR;
        appTabArray2[4] = GENRES;
        appTabArray2[5] = PROFILE;
        appTabArray2[6] = SETTINGS;
        $VALUES = appTabArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])appTabArray2);
    }
}

