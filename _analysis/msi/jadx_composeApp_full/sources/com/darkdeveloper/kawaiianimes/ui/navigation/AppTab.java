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

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v8 com.darkdeveloper.kawaiianimes.ui.navigation.AppTab[], still in use, count: 1, list:
  (r0v8 com.darkdeveloper.kawaiianimes.ui.navigation.AppTab[]) from 0x010c: INVOKE (r0v8 com.darkdeveloper.kawaiianimes.ui.navigation.AppTab[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[WRAPPED]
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
/* JADX INFO: compiled from: AppTab.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppTab.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppTab;", "", "id", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "labelResource", "Lorg/jetbrains/compose/resources/StringResource;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;Lorg/jetbrains/compose/resources/StringResource;)V", "getId", "()Ljava/lang/String;", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getLabelResource", "()Lorg/jetbrains/compose/resources/StringResource;", "HOME", "SEARCH", "DIRECTORY", "CALENDAR", "GENRES", "PROFILE", "SETTINGS", "KawaiiAnimesKMP:composeApp"})
public final class AppTab {
    HOME("home", HomeKt.getHome(Icons.INSTANCE.getDefault()), String1_commonMainKt.getNav_home(Res.string.INSTANCE)),
    SEARCH("search", SearchKt.getSearch(Icons.INSTANCE.getDefault()), String1_commonMainKt.getNav_search(Res.string.INSTANCE)),
    DIRECTORY("explore", ExploreKt.getExplore(Icons.INSTANCE.getDefault()), String1_commonMainKt.getNav_explore(Res.string.INSTANCE)),
    CALENDAR("calendar", CalendarMonthKt.getCalendarMonth(Icons.INSTANCE.getDefault()), String1_commonMainKt.getNav_calendar(Res.string.INSTANCE)),
    GENRES("genres", CategoryKt.getCategory(Icons.INSTANCE.getDefault()), String1_commonMainKt.getNav_genres(Res.string.INSTANCE)),
    PROFILE("profile", ManageAccountsKt.getManageAccounts(Icons.INSTANCE.getDefault()), String1_commonMainKt.getNav_profile(Res.string.INSTANCE)),
    SETTINGS("settings", SettingsKt.getSettings(Icons.INSTANCE.getDefault()), String1_commonMainKt.getNav_settings(Res.string.INSTANCE));

    private final String id;
    private final ImageVector icon;
    private final StringResource labelResource;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(new AppTab[]{HOME, SEARCH, DIRECTORY, CALENDAR, GENRES, PROFILE, SETTINGS});

    public static AppTab[] values() {
        return (AppTab[]) $VALUES.clone();
    }

    public static AppTab valueOf(String value) {
        return (AppTab) Enum.valueOf(AppTab.class, value);
    }

    private static EnumEntries<AppTab> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ AppTab[] $values() {
        return new AppTab[]{HOME, SEARCH, DIRECTORY, CALENDAR, GENRES, PROFILE, SETTINGS};
    }

    private AppTab(String id, ImageVector icon, StringResource labelResource) {
        super($enum$name, $enum$ordinal);
        this.id = id;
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

    static {
    }
}
