/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0003\u000e\u000f\u0010R\u0012\u0010\u0002\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0012\u0010\n\u001a\u00020\u000bX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\r\u0082\u0001\u0003\u0011\u0012\u0013\u00a8\u0006\u0014\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingRow;", "", "id", "", "getId", "()Ljava/lang/String;", "title", "getTitle", "subtitle", "getSubtitle", "enabled", "", "getEnabled", "()Z", "Toggle", "Choice", "Action", "Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingRow$Action;", "Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingRow$Choice;", "Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingRow$Toggle;", "KawaiiAnimesKMP:composeApp"})
public sealed interface SettingRow {
    public String getId();

    public String getTitle();

    public String getSubtitle();

    public boolean getEnabled();

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u000bH\u00c6\u0003JK\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u00c6\u0001J\u0014\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u00d6\u0083\u0004J\n\u0010!\u001a\u00020\"H\u00d6\u0081\u0004J\n\u0010#\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u00ca\u0001\f\b%\u0012\b\b&\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006$"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingRow$Action;", "Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingRow;", "id", "", "title", "subtitle", "label", "onRun", "Lkotlin/Function0;", "", "enabled", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Z)V", "getId", "()Ljava/lang/String;", "getTitle", "getSubtitle", "getLabel", "getOnRun", "()Lkotlin/jvm/functions/Function0;", "getEnabled", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Action
    implements SettingRow {
        private final String id;
        private final String title;
        private final String subtitle;
        private final String label;
        private final Function0<Unit> onRun;
        private final boolean enabled;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Action(String id, String title, String subtitle, String label, Function0<Unit> onRun, boolean enabled) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)id, (String)"id");
            Intrinsics.checkNotNullParameter((Object)title, (String)"title");
            Intrinsics.checkNotNullParameter((Object)subtitle, (String)"subtitle");
            Intrinsics.checkNotNullParameter((Object)label, (String)"label");
            Intrinsics.checkNotNullParameter(onRun, (String)"onRun");
            this.id = var1_1;
            this.title = var2_2;
            this.subtitle = var3_3;
            this.label = label;
            this.onRun = onRun;
            this.enabled = enabled;
        }

        private /* synthetic */ Action(String string2, String string3, String string4, String string5, Function0 function0, boolean bl, int n) {
            if ((n & 0x20) != 0) {
                bl = true;
            }
            this(string2, string3, string4, string5, (Function0<Unit>)function0, bl);
        }

        @Override
        public final String getId() {
            return this.id;
        }

        @Override
        public final String getTitle() {
            return this.title;
        }

        @Override
        public final String getSubtitle() {
            return this.subtitle;
        }

        public final String getLabel() {
            return this.label;
        }

        public final Function0<Unit> getOnRun() {
            return this.onRun;
        }

        @Override
        public final boolean getEnabled() {
            return this.enabled;
        }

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

        /*
         * WARNING - void declaration
         */
        private static Action copy(String id, String title, String subtitle, String label, Function0<Unit> onRun, boolean enabled) {
            void var3_3;
            void var2_2;
            void var1_1;
            String string2;
            Intrinsics.checkNotNullParameter((Object)id, (String)"id");
            Intrinsics.checkNotNullParameter((Object)title, (String)"title");
            Intrinsics.checkNotNullParameter((Object)subtitle, (String)"subtitle");
            Intrinsics.checkNotNullParameter((Object)label, (String)"label");
            Intrinsics.checkNotNullParameter(onRun, (String)"onRun");
            return new Action(string2, (String)var1_1, (String)var2_2, (String)var3_3, onRun, enabled);
        }

        private static /* synthetic */ Action copy$default$7682fbc7(Action function0, String function02, String function03, String function04, String function05, Function0 function06, boolean bl, int n) {
            if ((n & 1) != 0) {
                function02 = function0.id;
            }
            if ((n & 2) != 0) {
                function03 = function0.title;
            }
            if ((n & 4) != 0) {
                function04 = function0.subtitle;
            }
            if ((n & 8) != 0) {
                function05 = function0.label;
            }
            if ((n & 0x10) != 0) {
                function06 = function0.onRun;
            }
            if ((n & 0x20) != 0) {
                bl = function0.enabled;
            }
            Function0<Unit> function07 = function02;
            Function0<Unit> function08 = function03;
            Function0<Unit> function09 = function04;
            Function0<Unit> function010 = function05;
            boolean bl2 = bl;
            function05 = function06;
            function04 = function010;
            function03 = function09;
            function02 = function08;
            function0 = function07;
            Intrinsics.checkNotNullParameter(function07, (String)"id");
            Intrinsics.checkNotNullParameter(function02, (String)"title");
            Intrinsics.checkNotNullParameter(function03, (String)"subtitle");
            Intrinsics.checkNotNullParameter(function04, (String)"label");
            Intrinsics.checkNotNullParameter(function05, (String)"onRun");
            return new Action((String)function0, (String)function02, (String)function03, (String)function04, function05, bl2);
        }

        public final String toString() {
            return "Action(id=" + this.id + ", title=" + this.title + ", subtitle=" + this.subtitle + ", label=" + this.label + ", onRun=" + this.onRun + ", enabled=" + this.enabled + ")";
        }

        public final int hashCode() {
            int n = this.id.hashCode();
            n = n * 31 + this.title.hashCode();
            n = n * 31 + this.subtitle.hashCode();
            n = n * 31 + this.label.hashCode();
            n = n * 31 + this.onRun.hashCode();
            n = n * 31 + Boolean.hashCode(this.enabled);
            return n;
        }

        public final boolean equals(Object other) {
            Action action;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Action)) {
                return false;
            }
            action = action;
            if (!Intrinsics.areEqual((Object)this.id, (Object)action.id)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.title, (Object)action.title)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.subtitle, (Object)action.subtitle)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.label, (Object)action.label)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.onRun, action.onRun)) {
                return false;
            }
            return this.enabled == action.enabled;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u00a2\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u00c6\u0003J\t\u0010#\u001a\u00020\tH\u00c6\u0003J\u0015\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000bH\u00c6\u0003J\t\u0010%\u001a\u00020\u000eH\u00c6\u0003Ja\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u00c6\u0001J\u0014\u0010'\u001a\u00020\u000e2\b\u0010(\u001a\u0004\u0018\u00010)H\u00d6\u0083\u0004J\n\u0010*\u001a\u00020\tH\u00d6\u0081\u0004J\n\u0010+\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b\u001e\u0010\u0012\u00ca\u0001\f\b-\u0012\b\b.\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006,"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingRow$Choice;", "Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingRow;", "id", "", "title", "subtitle", "options", "", "selected", "", "onSelect", "Lkotlin/Function1;", "", "enabled", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ILkotlin/jvm/functions/Function1;Z)V", "getId", "()Ljava/lang/String;", "getTitle", "getSubtitle", "getOptions", "()Ljava/util/List;", "getSelected", "()I", "getOnSelect", "()Lkotlin/jvm/functions/Function1;", "getEnabled", "()Z", "valueLabel", "getValueLabel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=0)
    @SourceDebugExtension(value={"SMAP\nSettingsModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingsModel.kt\ncom/darkdeveloper/kawaiianimes/ui/settings/SettingRow$Choice\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,65:1\n1#2:66\n*E\n"})
    public static final class Choice
    implements SettingRow {
        private final String id;
        private final String title;
        private final String subtitle;
        private final List<String> options;
        private final int selected;
        private final Function1<Integer, Unit> onSelect;
        private final boolean enabled;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Choice(String id, String title, String subtitle, List<String> options, int selected, Function1<? super Integer, Unit> onSelect, boolean enabled) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)id, (String)"id");
            Intrinsics.checkNotNullParameter((Object)title, (String)"title");
            Intrinsics.checkNotNullParameter((Object)subtitle, (String)"subtitle");
            Intrinsics.checkNotNullParameter(options, (String)"options");
            Intrinsics.checkNotNullParameter(onSelect, (String)"onSelect");
            this.id = var1_1;
            this.title = var2_2;
            this.subtitle = var3_3;
            this.options = options;
            this.selected = selected;
            this.onSelect = onSelect;
            this.enabled = enabled;
        }

        public /* synthetic */ Choice(String string2, String string3, String string4, List list, int n, Function1 function1, boolean bl, int n2) {
            this(string2, string3, string4, list, n, (Function1<? super Integer, Unit>)function1, true);
        }

        @Override
        public final String getId() {
            return this.id;
        }

        @Override
        public final String getTitle() {
            return this.title;
        }

        @Override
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

        @Override
        public final boolean getEnabled() {
            return this.enabled;
        }

        public final String getValueLabel() {
            String string2;
            List<String> list = this.options;
            int n = this.selected;
            boolean bl = n >= 0 ? n < list.size() : false;
            if (bl) {
                string2 = list.get(n);
            } else {
                string2 = (String)CollectionsKt.firstOrNull(this.options);
                if (string2 == null) {
                    string2 = "";
                }
            }
            return string2;
        }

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

        /*
         * WARNING - void declaration
         */
        private static Choice copy(String id, String title, String subtitle, List<String> options, int selected, Function1<? super Integer, Unit> onSelect, boolean enabled) {
            void var3_3;
            void var2_2;
            void var1_1;
            String string2;
            Intrinsics.checkNotNullParameter((Object)id, (String)"id");
            Intrinsics.checkNotNullParameter((Object)title, (String)"title");
            Intrinsics.checkNotNullParameter((Object)subtitle, (String)"subtitle");
            Intrinsics.checkNotNullParameter(options, (String)"options");
            Intrinsics.checkNotNullParameter(onSelect, (String)"onSelect");
            return new Choice(string2, (String)var1_1, (String)var2_2, (List<String>)var3_3, selected, onSelect, enabled);
        }

        private static /* synthetic */ Choice copy$default$123966a2(Choice object, String string2, String string3, String object2, List list, int n, Function1 function1, boolean bl, int n2) {
            if ((n2 & 1) != 0) {
                string2 = ((Choice)object).id;
            }
            if ((n2 & 2) != 0) {
                string3 = ((Choice)object).title;
            }
            if ((n2 & 4) != 0) {
                object2 = ((Choice)object).subtitle;
            }
            if ((n2 & 8) != 0) {
                list = ((Choice)object).options;
            }
            if ((n2 & 0x10) != 0) {
                n = ((Choice)object).selected;
            }
            if ((n2 & 0x20) != 0) {
                function1 = ((Choice)object).onSelect;
            }
            if ((n2 & 0x40) != 0) {
                bl = ((Choice)object).enabled;
            }
            String string4 = string2;
            String string5 = string3;
            String string6 = object2;
            boolean bl2 = bl;
            Function1<Integer, Unit> function12 = function1;
            int n3 = n;
            object2 = list;
            string3 = string6;
            string2 = string5;
            object = string4;
            Intrinsics.checkNotNullParameter((Object)string4, (String)"id");
            Intrinsics.checkNotNullParameter((Object)string2, (String)"title");
            Intrinsics.checkNotNullParameter((Object)string3, (String)"subtitle");
            Intrinsics.checkNotNullParameter((Object)object2, (String)"options");
            Intrinsics.checkNotNullParameter(function12, (String)"onSelect");
            return new Choice((String)object, string2, string3, (List<String>)object2, n3, function12, bl2);
        }

        public final String toString() {
            return "Choice(id=" + this.id + ", title=" + this.title + ", subtitle=" + this.subtitle + ", options=" + this.options + ", selected=" + this.selected + ", onSelect=" + this.onSelect + ", enabled=" + this.enabled + ")";
        }

        public final int hashCode() {
            int n = this.id.hashCode();
            n = n * 31 + this.title.hashCode();
            n = n * 31 + this.subtitle.hashCode();
            n = n * 31 + ((Object)this.options).hashCode();
            n = n * 31 + Integer.hashCode(this.selected);
            n = n * 31 + this.onSelect.hashCode();
            n = n * 31 + Boolean.hashCode(this.enabled);
            return n;
        }

        public final boolean equals(Object other) {
            Choice choice;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Choice)) {
                return false;
            }
            choice = choice;
            if (!Intrinsics.areEqual((Object)this.id, (Object)choice.id)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.title, (Object)choice.title)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.subtitle, (Object)choice.subtitle)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.options, choice.options)) {
                return false;
            }
            if (this.selected != choice.selected) {
                return false;
            }
            if (!Intrinsics.areEqual(this.onSelect, choice.onSelect)) {
                return false;
            }
            return this.enabled == choice.enabled;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u00a2\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0007H\u00c6\u0003J\u0015\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\tH\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0007H\u00c6\u0003JQ\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0007H\u00c6\u0001J\u0014\u0010\u001e\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u00d6\u0083\u0004J\n\u0010!\u001a\u00020\"H\u00d6\u0081\u0004J\n\u0010#\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u000b\u001a\u00020\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013\u00ca\u0001\f\b%\u0012\b\b&\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006$"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingRow$Toggle;", "Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingRow;", "id", "", "title", "subtitle", "checked", "", "onChange", "Lkotlin/Function1;", "", "enabled", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Z)V", "getId", "()Ljava/lang/String;", "getTitle", "getSubtitle", "getChecked", "()Z", "getOnChange", "()Lkotlin/jvm/functions/Function1;", "getEnabled", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Toggle
    implements SettingRow {
        private final String id;
        private final String title;
        private final String subtitle;
        private final boolean checked;
        private final Function1<Boolean, Unit> onChange;
        private final boolean enabled;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Toggle(String id, String title, String subtitle, boolean checked, Function1<? super Boolean, Unit> onChange, boolean enabled) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)id, (String)"id");
            Intrinsics.checkNotNullParameter((Object)title, (String)"title");
            Intrinsics.checkNotNullParameter((Object)subtitle, (String)"subtitle");
            Intrinsics.checkNotNullParameter(onChange, (String)"onChange");
            this.id = var1_1;
            this.title = var2_2;
            this.subtitle = var3_3;
            this.checked = checked;
            this.onChange = onChange;
            this.enabled = enabled;
        }

        public /* synthetic */ Toggle(String string2, String string3, String string4, boolean bl, Function1 function1, boolean bl2, int n) {
            this(string2, string3, string4, bl, (Function1<? super Boolean, Unit>)function1, true);
        }

        @Override
        public final String getId() {
            return this.id;
        }

        @Override
        public final String getTitle() {
            return this.title;
        }

        @Override
        public final String getSubtitle() {
            return this.subtitle;
        }

        public final boolean getChecked() {
            return this.checked;
        }

        public final Function1<Boolean, Unit> getOnChange() {
            return this.onChange;
        }

        @Override
        public final boolean getEnabled() {
            return this.enabled;
        }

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

        /*
         * WARNING - void declaration
         */
        private static Toggle copy(String id, String title, String subtitle, boolean checked, Function1<? super Boolean, Unit> onChange, boolean enabled) {
            void var3_3;
            void var2_2;
            void var1_1;
            String string2;
            Intrinsics.checkNotNullParameter((Object)id, (String)"id");
            Intrinsics.checkNotNullParameter((Object)title, (String)"title");
            Intrinsics.checkNotNullParameter((Object)subtitle, (String)"subtitle");
            Intrinsics.checkNotNullParameter(onChange, (String)"onChange");
            return new Toggle(string2, (String)var1_1, (String)var2_2, (boolean)var3_3, onChange, enabled);
        }

        private static /* synthetic */ Toggle copy$default$c028dea(Toggle object, String string2, String string3, String string4, boolean bl, Function1 function1, boolean bl2, int n) {
            if ((n & 1) != 0) {
                string2 = ((Toggle)object).id;
            }
            if ((n & 2) != 0) {
                string3 = ((Toggle)object).title;
            }
            if ((n & 4) != 0) {
                string4 = ((Toggle)object).subtitle;
            }
            if ((n & 8) != 0) {
                bl = ((Toggle)object).checked;
            }
            if ((n & 0x10) != 0) {
                function1 = ((Toggle)object).onChange;
            }
            if ((n & 0x20) != 0) {
                bl2 = ((Toggle)object).enabled;
            }
            String string5 = string2;
            String string6 = string3;
            boolean bl3 = bl2;
            Function1<Boolean, Unit> function12 = function1;
            boolean bl4 = bl;
            string3 = string4;
            string2 = string6;
            object = string5;
            Intrinsics.checkNotNullParameter((Object)string5, (String)"id");
            Intrinsics.checkNotNullParameter((Object)string2, (String)"title");
            Intrinsics.checkNotNullParameter((Object)string3, (String)"subtitle");
            Intrinsics.checkNotNullParameter(function12, (String)"onChange");
            return new Toggle((String)object, string2, string3, bl4, function12, bl3);
        }

        public final String toString() {
            return "Toggle(id=" + this.id + ", title=" + this.title + ", subtitle=" + this.subtitle + ", checked=" + this.checked + ", onChange=" + this.onChange + ", enabled=" + this.enabled + ")";
        }

        public final int hashCode() {
            int n = this.id.hashCode();
            n = n * 31 + this.title.hashCode();
            n = n * 31 + this.subtitle.hashCode();
            n = n * 31 + Boolean.hashCode(this.checked);
            n = n * 31 + this.onChange.hashCode();
            n = n * 31 + Boolean.hashCode(this.enabled);
            return n;
        }

        public final boolean equals(Object other) {
            Toggle toggle;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Toggle)) {
                return false;
            }
            toggle = toggle;
            if (!Intrinsics.areEqual((Object)this.id, (Object)toggle.id)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.title, (Object)toggle.title)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.subtitle, (Object)toggle.subtitle)) {
                return false;
            }
            if (this.checked != toggle.checked) {
                return false;
            }
            if (!Intrinsics.areEqual(this.onChange, toggle.onChange)) {
                return false;
            }
            return this.enabled == toggle.enabled;
        }
    }
}

