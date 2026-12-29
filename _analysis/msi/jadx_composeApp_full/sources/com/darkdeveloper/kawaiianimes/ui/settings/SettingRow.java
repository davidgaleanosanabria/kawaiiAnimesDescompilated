package com.darkdeveloper.kawaiianimes.ui.settings;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SettingsModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/SettingRow.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0003\u000e\u000f\u0010R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u0082\u0001\u0003\u0011\u0012\u0013¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingRow;", "", "id", "", "getId", "()Ljava/lang/String;", "title", "getTitle", "subtitle", "getSubtitle", "enabled", "", "getEnabled", "()Z", "Toggle", "Choice", "Action", "Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingRow$Action;", "Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingRow$Choice;", "Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingRow$Toggle;", "KawaiiAnimesKMP:composeApp"})
public interface SettingRow {
    String getId();

    String getTitle();

    String getSubtitle();

    boolean getEnabled();

    /* JADX INFO: compiled from: SettingsModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/SettingRow$Toggle.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u0015\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003JQ\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u000b\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013Ê\u0001\f\b%\u0012\b\b&\u0012\u0004\b\u0003\u0010\u0002¨\u0006$"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingRow$Toggle;", "Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingRow;", "id", "", "title", "subtitle", "checked", "", "onChange", "Lkotlin/Function1;", "", "enabled", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Z)V", "getId", "()Ljava/lang/String;", "getTitle", "getSubtitle", "getChecked", "()Z", "getOnChange", "()Lkotlin/jvm/functions/Function1;", "getEnabled", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Toggle implements SettingRow {
        private final String id;
        private final String title;
        private final String subtitle;
        private final boolean checked;
        private final Function1<Boolean, Unit> onChange;
        private final boolean enabled;

        @JvmField
        private static int $stable;

        private String component1() {
            return this.id;
        }

        private String component2() {
            return this.title;
        }

        private String component3() {
            return this.subtitle;
        }

        private boolean component4() {
            return this.checked;
        }

        private Function1<Boolean, Unit> component5() {
            return this.onChange;
        }

        private boolean component6() {
            return this.enabled;
        }

        private static Toggle copy(String id, String title, String subtitle, boolean checked, Function1<? super Boolean, Unit> onChange, boolean enabled) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(onChange, "onChange");
            return new Toggle(id, title, subtitle, checked, onChange, enabled);
        }

        public final String toString() {
            return "Toggle(id=" + this.id + ", title=" + this.title + ", subtitle=" + this.subtitle + ", checked=" + this.checked + ", onChange=" + this.onChange + ", enabled=" + this.enabled + ")";
        }

        public final int hashCode() {
            return (((((((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + Boolean.hashCode(this.checked)) * 31) + this.onChange.hashCode()) * 31) + Boolean.hashCode(this.enabled);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Toggle)) {
                return false;
            }
            Toggle toggle = (Toggle) other;
            return Intrinsics.areEqual(this.id, toggle.id) && Intrinsics.areEqual(this.title, toggle.title) && Intrinsics.areEqual(this.subtitle, toggle.subtitle) && this.checked == toggle.checked && Intrinsics.areEqual(this.onChange, toggle.onChange) && this.enabled == toggle.enabled;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Toggle(String id, String title, String subtitle, boolean checked, Function1<? super Boolean, Unit> function1, boolean enabled) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(function1, "onChange");
            this.id = id;
            this.title = title;
            this.subtitle = subtitle;
            this.checked = checked;
            this.onChange = function1;
            this.enabled = enabled;
        }

        public /* synthetic */ Toggle(String str, String str2, String str3, boolean z, Function1 function1, boolean z2, int i) {
            this(str, str2, str3, z, function1, true);
        }

        @Override // com.darkdeveloper.kawaiianimes.ui.settings.SettingRow
        public final String getId() {
            return this.id;
        }

        @Override // com.darkdeveloper.kawaiianimes.ui.settings.SettingRow
        public final String getTitle() {
            return this.title;
        }

        @Override // com.darkdeveloper.kawaiianimes.ui.settings.SettingRow
        public final String getSubtitle() {
            return this.subtitle;
        }

        public final boolean getChecked() {
            return this.checked;
        }

        public final Function1<Boolean, Unit> getOnChange() {
            return this.onChange;
        }

        @Override // com.darkdeveloper.kawaiianimes.ui.settings.SettingRow
        public final boolean getEnabled() {
            return this.enabled;
        }

        private static /* synthetic */ Toggle copy$default$c028dea(Toggle toggle, String str, String str2, String str3, boolean z, Function1 function1, boolean z2, int i) {
            if ((i & 1) != 0) {
                str = toggle.id;
            }
            if ((i & 2) != 0) {
                str2 = toggle.title;
            }
            if ((i & 4) != 0) {
                str3 = toggle.subtitle;
            }
            if ((i & 8) != 0) {
                z = toggle.checked;
            }
            if ((i & 16) != 0) {
                function1 = toggle.onChange;
            }
            if ((i & 32) != 0) {
                z2 = toggle.enabled;
            }
            String str4 = str;
            String str5 = str2;
            String str6 = str3;
            Function1 function2 = function1;
            Intrinsics.checkNotNullParameter(str4, "id");
            Intrinsics.checkNotNullParameter(str5, "title");
            Intrinsics.checkNotNullParameter(str6, "subtitle");
            Intrinsics.checkNotNullParameter(function2, "onChange");
            return new Toggle(str4, str5, str6, z, function2, z2);
        }
    }

    /* JADX INFO: compiled from: SettingsModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/SettingRow$Choice.class */
    @StabilityInferred(parameters = 0)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\u0015\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\t\u0010%\u001a\u00020\u000eHÆ\u0003Ja\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0014\u0010'\u001a\u00020\u000e2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0083\u0004J\n\u0010*\u001a\u00020\tHÖ\u0081\u0004J\n\u0010+\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0012Ê\u0001\f\b-\u0012\b\b.\u0012\u0004\b\u0003\u0010\u0000¨\u0006,"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingRow$Choice;", "Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingRow;", "id", "", "title", "subtitle", "options", "", "selected", "", "onSelect", "Lkotlin/Function1;", "", "enabled", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ILkotlin/jvm/functions/Function1;Z)V", "getId", "()Ljava/lang/String;", "getTitle", "getSubtitle", "getOptions", "()Ljava/util/List;", "getSelected", "()I", "getOnSelect", "()Lkotlin/jvm/functions/Function1;", "getEnabled", "()Z", "valueLabel", "getValueLabel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @SourceDebugExtension({"SMAP\nSettingsModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingsModel.kt\ncom/darkdeveloper/kawaiianimes/ui/settings/SettingRow$Choice\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,65:1\n1#2:66\n*E\n"})
    public static final /* data */ class Choice implements SettingRow {
        private final String id;
        private final String title;
        private final String subtitle;
        private final List<String> options;
        private final int selected;
        private final Function1<Integer, Unit> onSelect;
        private final boolean enabled;

        @JvmField
        private static int $stable;

        private String component1() {
            return this.id;
        }

        private String component2() {
            return this.title;
        }

        private String component3() {
            return this.subtitle;
        }

        private List<String> component4() {
            return this.options;
        }

        private int component5() {
            return this.selected;
        }

        private Function1<Integer, Unit> component6() {
            return this.onSelect;
        }

        private boolean component7() {
            return this.enabled;
        }

        private static Choice copy(String id, String title, String subtitle, List<String> options, int selected, Function1<? super Integer, Unit> onSelect, boolean enabled) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(onSelect, "onSelect");
            return new Choice(id, title, subtitle, options, selected, onSelect, enabled);
        }

        public final String toString() {
            return "Choice(id=" + this.id + ", title=" + this.title + ", subtitle=" + this.subtitle + ", options=" + this.options + ", selected=" + this.selected + ", onSelect=" + this.onSelect + ", enabled=" + this.enabled + ")";
        }

        public final int hashCode() {
            return (((((((((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + this.options.hashCode()) * 31) + Integer.hashCode(this.selected)) * 31) + this.onSelect.hashCode()) * 31) + Boolean.hashCode(this.enabled);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Choice)) {
                return false;
            }
            Choice choice = (Choice) other;
            return Intrinsics.areEqual(this.id, choice.id) && Intrinsics.areEqual(this.title, choice.title) && Intrinsics.areEqual(this.subtitle, choice.subtitle) && Intrinsics.areEqual(this.options, choice.options) && this.selected == choice.selected && Intrinsics.areEqual(this.onSelect, choice.onSelect) && this.enabled == choice.enabled;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Choice(String id, String title, String subtitle, List<String> list, int selected, Function1<? super Integer, Unit> function1, boolean enabled) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(list, "options");
            Intrinsics.checkNotNullParameter(function1, "onSelect");
            this.id = id;
            this.title = title;
            this.subtitle = subtitle;
            this.options = list;
            this.selected = selected;
            this.onSelect = function1;
            this.enabled = enabled;
        }

        public /* synthetic */ Choice(String str, String str2, String str3, List list, int i, Function1 function1, boolean z, int i2) {
            this(str, str2, str3, list, i, function1, true);
        }

        @Override // com.darkdeveloper.kawaiianimes.ui.settings.SettingRow
        public final String getId() {
            return this.id;
        }

        @Override // com.darkdeveloper.kawaiianimes.ui.settings.SettingRow
        public final String getTitle() {
            return this.title;
        }

        @Override // com.darkdeveloper.kawaiianimes.ui.settings.SettingRow
        public final String getSubtitle() {
            return this.subtitle;
        }

        public final List<String> getOptions() {
            return this.options;
        }

        public final int getSelected() {
            return this.selected;
        }

        public final Function1<Integer, Unit> getOnSelect() {
            return this.onSelect;
        }

        @Override // com.darkdeveloper.kawaiianimes.ui.settings.SettingRow
        public final boolean getEnabled() {
            return this.enabled;
        }

        public final String getValueLabel() {
            String str;
            List<String> list = this.options;
            int i = this.selected;
            boolean z = i >= 0 && i < list.size();
            if (z) {
                str = list.get(i);
            } else {
                str = (String) CollectionsKt.firstOrNull(this.options);
                if (str == null) {
                    str = "";
                }
            }
            return str;
        }

        private static /* synthetic */ Choice copy$default$123966a2(Choice choice, String str, String str2, String str3, List list, int i, Function1 function1, boolean z, int i2) {
            if ((i2 & 1) != 0) {
                str = choice.id;
            }
            if ((i2 & 2) != 0) {
                str2 = choice.title;
            }
            if ((i2 & 4) != 0) {
                str3 = choice.subtitle;
            }
            if ((i2 & 8) != 0) {
                list = choice.options;
            }
            if ((i2 & 16) != 0) {
                i = choice.selected;
            }
            if ((i2 & 32) != 0) {
                function1 = choice.onSelect;
            }
            if ((i2 & 64) != 0) {
                z = choice.enabled;
            }
            String str4 = str;
            String str5 = str2;
            String str6 = str3;
            List list2 = list;
            Function1 function2 = function1;
            Intrinsics.checkNotNullParameter(str4, "id");
            Intrinsics.checkNotNullParameter(str5, "title");
            Intrinsics.checkNotNullParameter(str6, "subtitle");
            Intrinsics.checkNotNullParameter(list2, "options");
            Intrinsics.checkNotNullParameter(function2, "onSelect");
            return new Choice(str4, str5, str6, list2, i, function2, z);
        }
    }

    /* JADX INFO: compiled from: SettingsModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/SettingRow$Action.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\u000bHÆ\u0003JK\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016Ê\u0001\f\b%\u0012\b\b&\u0012\u0004\b\u0003\u0010\u0002¨\u0006$"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingRow$Action;", "Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingRow;", "id", "", "title", "subtitle", "label", "onRun", "Lkotlin/Function0;", "", "enabled", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Z)V", "getId", "()Ljava/lang/String;", "getTitle", "getSubtitle", "getLabel", "getOnRun", "()Lkotlin/jvm/functions/Function0;", "getEnabled", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Action implements SettingRow {
        private final String id;
        private final String title;
        private final String subtitle;
        private final String label;
        private final Function0<Unit> onRun;
        private final boolean enabled;

        @JvmField
        private static int $stable;

        private String component1() {
            return this.id;
        }

        private String component2() {
            return this.title;
        }

        private String component3() {
            return this.subtitle;
        }

        private String component4() {
            return this.label;
        }

        private Function0<Unit> component5() {
            return this.onRun;
        }

        private boolean component6() {
            return this.enabled;
        }

        private static Action copy(String id, String title, String subtitle, String label, Function0<Unit> onRun, boolean enabled) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(onRun, "onRun");
            return new Action(id, title, subtitle, label, onRun, enabled);
        }

        public final String toString() {
            return "Action(id=" + this.id + ", title=" + this.title + ", subtitle=" + this.subtitle + ", label=" + this.label + ", onRun=" + this.onRun + ", enabled=" + this.enabled + ")";
        }

        public final int hashCode() {
            return (((((((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + this.label.hashCode()) * 31) + this.onRun.hashCode()) * 31) + Boolean.hashCode(this.enabled);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.areEqual(this.id, action.id) && Intrinsics.areEqual(this.title, action.title) && Intrinsics.areEqual(this.subtitle, action.subtitle) && Intrinsics.areEqual(this.label, action.label) && Intrinsics.areEqual(this.onRun, action.onRun) && this.enabled == action.enabled;
        }

        public Action(String id, String title, String subtitle, String label, Function0<Unit> function0, boolean enabled) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(function0, "onRun");
            this.id = id;
            this.title = title;
            this.subtitle = subtitle;
            this.label = label;
            this.onRun = function0;
            this.enabled = enabled;
        }

        private /* synthetic */ Action(String str, String str2, String str3, String str4, Function0 function0, boolean z, int i) {
            this(str, str2, str3, str4, function0, (i & 32) != 0 ? true : z);
        }

        @Override // com.darkdeveloper.kawaiianimes.ui.settings.SettingRow
        public final String getId() {
            return this.id;
        }

        @Override // com.darkdeveloper.kawaiianimes.ui.settings.SettingRow
        public final String getTitle() {
            return this.title;
        }

        @Override // com.darkdeveloper.kawaiianimes.ui.settings.SettingRow
        public final String getSubtitle() {
            return this.subtitle;
        }

        public final String getLabel() {
            return this.label;
        }

        public final Function0<Unit> getOnRun() {
            return this.onRun;
        }

        @Override // com.darkdeveloper.kawaiianimes.ui.settings.SettingRow
        public final boolean getEnabled() {
            return this.enabled;
        }

        private static /* synthetic */ Action copy$default$7682fbc7(Action action, String str, String str2, String str3, String str4, Function0 function0, boolean z, int i) {
            if ((i & 1) != 0) {
                str = action.id;
            }
            if ((i & 2) != 0) {
                str2 = action.title;
            }
            if ((i & 4) != 0) {
                str3 = action.subtitle;
            }
            if ((i & 8) != 0) {
                str4 = action.label;
            }
            if ((i & 16) != 0) {
                function0 = action.onRun;
            }
            if ((i & 32) != 0) {
                z = action.enabled;
            }
            String str5 = str;
            String str6 = str2;
            String str7 = str3;
            String str8 = str4;
            Function0 function1 = function0;
            Intrinsics.checkNotNullParameter(str5, "id");
            Intrinsics.checkNotNullParameter(str6, "title");
            Intrinsics.checkNotNullParameter(str7, "subtitle");
            Intrinsics.checkNotNullParameter(str8, "label");
            Intrinsics.checkNotNullParameter(function1, "onRun");
            return new Action(str5, str6, str7, str8, function1, z);
        }
    }
}
