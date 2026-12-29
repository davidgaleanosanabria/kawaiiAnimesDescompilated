/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthAction;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0002\b\tR\u0012\u0010\u0002\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005\u0082\u0001\u0002\n\u000b\u00a8\u0006\f\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthFeedback;", "", "title", "", "getTitle", "()Ljava/lang/String;", "detail", "getDetail", "Working", "Done", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthFeedback$Done;", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthFeedback$Working;", "KawaiiAnimesKMP:composeApp"})
public sealed interface AuthFeedback {
    public String getTitle();

    public String getDetail();

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u00d6\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017H\u00d6\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00ca\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthFeedback$Done;", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthFeedback;", "title", "", "detail", "action", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthAction;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthAction;)V", "getTitle", "()Ljava/lang/String;", "getDetail", "getAction", "()Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthAction;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Done
    implements AuthFeedback {
        private final String title;
        private final String detail;
        private final AuthAction action;
        @JvmField
        public static final int $stable;

        /*
         * WARNING - void declaration
         */
        public Done(String title, String detail, AuthAction action) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)title, (String)"title");
            Intrinsics.checkNotNullParameter((Object)detail, (String)"detail");
            this.title = var1_1;
            this.detail = var2_2;
            this.action = var3_3;
        }

        public /* synthetic */ Done(String string2, String string3, AuthAction authAction, int n) {
            this(string2, string3, null);
        }

        @Override
        public final String getTitle() {
            return this.title;
        }

        @Override
        public final String getDetail() {
            return this.detail;
        }

        public final AuthAction getAction() {
            return this.action;
        }

        private String component1() {
            return this.title;
        }

        private String component2() {
            return this.detail;
        }

        private AuthAction component3() {
            return this.action;
        }

        /*
         * WARNING - void declaration
         */
        private static Done copy(String title, String detail, AuthAction action) {
            void var2_2;
            void var1_1;
            String string2;
            Intrinsics.checkNotNullParameter((Object)title, (String)"title");
            Intrinsics.checkNotNullParameter((Object)detail, (String)"detail");
            return new Done(string2, (String)var1_1, (AuthAction)var2_2);
        }

        private static /* synthetic */ Done copy$default$14775e7e(Done object, String string2, String object2, AuthAction authAction, int n) {
            if ((n & 1) != 0) {
                string2 = ((Done)object).title;
            }
            if ((n & 2) != 0) {
                object2 = ((Done)object).detail;
            }
            if ((n & 4) != 0) {
                authAction = ((Done)object).action;
            }
            String string3 = string2;
            String string4 = object2;
            object2 = authAction;
            string2 = string4;
            object = string3;
            Intrinsics.checkNotNullParameter((Object)string3, (String)"title");
            Intrinsics.checkNotNullParameter((Object)string2, (String)"detail");
            return new Done((String)object, string2, (AuthAction)object2);
        }

        public final String toString() {
            return "Done(title=" + this.title + ", detail=" + this.detail + ", action=" + this.action + ")";
        }

        public final int hashCode() {
            int n = this.title.hashCode();
            n = n * 31 + this.detail.hashCode();
            n = n * 31 + (this.action == null ? 0 : this.action.hashCode());
            return n;
        }

        public final boolean equals(Object other) {
            Done done;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Done)) {
                return false;
            }
            done = done;
            if (!Intrinsics.areEqual((Object)this.title, (Object)done.title)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.detail, (Object)done.detail)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.action, (Object)done.action);
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u00d6\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012H\u00d6\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u00ca\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0014"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthFeedback$Working;", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthFeedback;", "title", "", "detail", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getDetail", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Working
    implements AuthFeedback {
        private final String title;
        private final String detail;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Working(String title, String detail) {
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)title, (String)"title");
            Intrinsics.checkNotNullParameter((Object)detail, (String)"detail");
            this.title = var1_1;
            this.detail = var2_2;
        }

        @Override
        public final String getTitle() {
            return this.title;
        }

        @Override
        public final String getDetail() {
            return this.detail;
        }

        private String component1() {
            return this.title;
        }

        private String component2() {
            return this.detail;
        }

        /*
         * WARNING - void declaration
         */
        private static Working copy(String title, String detail) {
            void var1_1;
            String string2;
            Intrinsics.checkNotNullParameter((Object)title, (String)"title");
            Intrinsics.checkNotNullParameter((Object)detail, (String)"detail");
            return new Working(string2, (String)var1_1);
        }

        private static /* synthetic */ Working copy$default$64f67cb0(Working object, String string2, String string3, int n) {
            if ((n & 1) != 0) {
                string2 = ((Working)object).title;
            }
            if ((n & 2) != 0) {
                string3 = ((Working)object).detail;
            }
            String string4 = string2;
            string2 = string3;
            object = string4;
            Intrinsics.checkNotNullParameter((Object)string4, (String)"title");
            Intrinsics.checkNotNullParameter((Object)string2, (String)"detail");
            return new Working((String)object, string2);
        }

        public final String toString() {
            return "Working(title=" + this.title + ", detail=" + this.detail + ")";
        }

        public final int hashCode() {
            int n = this.title.hashCode();
            n = n * 31 + this.detail.hashCode();
            return n;
        }

        public final boolean equals(Object other) {
            Working working;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Working)) {
                return false;
            }
            working = working;
            if (!Intrinsics.areEqual((Object)this.title, (Object)working.title)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.detail, (Object)working.detail);
        }
    }
}

