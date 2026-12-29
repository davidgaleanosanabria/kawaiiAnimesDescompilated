/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007\u00a8\u0006\b\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/AuthState;", "", "Loading", "LoggedIn", "LoggedOut", "Lcom/darkdeveloper/kawaiianimes/domain/model/AuthState$Loading;", "Lcom/darkdeveloper/kawaiianimes/domain/model/AuthState$LoggedIn;", "Lcom/darkdeveloper/kawaiianimes/domain/model/AuthState$LoggedOut;", "KawaiiAnimesKMP:composeApp"})
public sealed interface AuthState {

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\n\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00d6\u0083\u0004J\n\u0010\b\u001a\u00020\tH\u00d6\u0081\u0004J\n\u0010\n\u001a\u00020\u000bH\u00d6\u0081\u0004\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/AuthState$Loading;", "Lcom/darkdeveloper/kawaiianimes/domain/model/AuthState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Loading
    implements AuthState {
        public static final Loading INSTANCE = new Loading();
        @JvmField
        private static int $stable;

        private Loading() {
        }

        public final String toString() {
            return "Loading";
        }

        public final int hashCode() {
            return 1676873392;
        }

        /*
         * WARNING - void declaration
         */
        public final boolean equals(Object other) {
            void var1_1;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Loading)) {
                return false;
            }
            Loading cfr_ignored_0 = (Loading)var1_1;
            return true;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u00d6\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014H\u00d6\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00ca\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0016"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/AuthState$LoggedIn;", "Lcom/darkdeveloper/kawaiianimes/domain/model/AuthState;", "user", "Lcom/darkdeveloper/kawaiianimes/domain/model/User;", "token", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/model/User;Ljava/lang/String;)V", "getUser", "()Lcom/darkdeveloper/kawaiianimes/domain/model/User;", "getToken", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=0)
    public static final class LoggedIn
    implements AuthState {
        private final User user;
        private final String token;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public LoggedIn(User user, String token) {
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)user, (String)"user");
            Intrinsics.checkNotNullParameter((Object)token, (String)"token");
            this.user = var1_1;
            this.token = var2_2;
        }

        public final User getUser() {
            return this.user;
        }

        public final String getToken() {
            return this.token;
        }

        private User component1() {
            return this.user;
        }

        private String component2() {
            return this.token;
        }

        /*
         * WARNING - void declaration
         */
        private static LoggedIn copy(User user, String token) {
            void var1_1;
            User user2;
            Intrinsics.checkNotNullParameter((Object)user, (String)"user");
            Intrinsics.checkNotNullParameter((Object)token, (String)"token");
            return new LoggedIn(user2, (String)var1_1);
        }

        private static /* synthetic */ LoggedIn copy$default$7eaa312a(LoggedIn object, User object2, String string2, int n) {
            if ((n & 1) != 0) {
                object2 = ((LoggedIn)object).user;
            }
            if ((n & 2) != 0) {
                string2 = ((LoggedIn)object).token;
            }
            User user = object2;
            object2 = string2;
            object = user;
            Intrinsics.checkNotNullParameter((Object)user, (String)"user");
            Intrinsics.checkNotNullParameter((Object)object2, (String)"token");
            return new LoggedIn((User)object, (String)object2);
        }

        public final String toString() {
            return "LoggedIn(user=" + this.user + ", token=" + this.token + ")";
        }

        public final int hashCode() {
            int n = this.user.hashCode();
            n = n * 31 + this.token.hashCode();
            return n;
        }

        public final boolean equals(Object other) {
            LoggedIn loggedIn;
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoggedIn)) {
                return false;
            }
            loggedIn = loggedIn;
            if (!Intrinsics.areEqual((Object)this.user, (Object)loggedIn.user)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.token, (Object)loggedIn.token);
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\n\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00d6\u0083\u0004J\n\u0010\b\u001a\u00020\tH\u00d6\u0081\u0004J\n\u0010\n\u001a\u00020\u000bH\u00d6\u0081\u0004\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/AuthState$LoggedOut;", "Lcom/darkdeveloper/kawaiianimes/domain/model/AuthState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class LoggedOut
    implements AuthState {
        public static final LoggedOut INSTANCE = new LoggedOut();
        @JvmField
        private static int $stable;

        private LoggedOut() {
        }

        public final String toString() {
            return "LoggedOut";
        }

        public final int hashCode() {
            return 1974524640;
        }

        /*
         * WARNING - void declaration
         */
        public final boolean equals(Object other) {
            void var1_1;
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoggedOut)) {
                return false;
            }
            LoggedOut cfr_ignored_0 = (LoggedOut)var1_1;
            return true;
        }
    }
}

