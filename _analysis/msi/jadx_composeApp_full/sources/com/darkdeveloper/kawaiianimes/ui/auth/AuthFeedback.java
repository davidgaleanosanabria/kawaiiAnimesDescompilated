package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AuthFeedback.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/AuthFeedback.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0002\b\tR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005\u0082\u0001\u0002\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthFeedback;", "", "title", "", "getTitle", "()Ljava/lang/String;", "detail", "getDetail", "Working", "Done", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthFeedback$Done;", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthFeedback$Working;", "KawaiiAnimesKMP:composeApp"})
public interface AuthFeedback {
    String getTitle();

    String getDetail();

    /* JADX INFO: compiled from: AuthFeedback.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/AuthFeedback$Working.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bÊ\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0014"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthFeedback$Working;", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthFeedback;", "title", "", "detail", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getDetail", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Working implements AuthFeedback {
        private final String title;
        private final String detail;

        @JvmField
        private static int $stable;

        private String component1() {
            return this.title;
        }

        private String component2() {
            return this.detail;
        }

        private static Working copy(String title, String detail) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(detail, "detail");
            return new Working(title, detail);
        }

        public final String toString() {
            return "Working(title=" + this.title + ", detail=" + this.detail + ")";
        }

        public final int hashCode() {
            return (this.title.hashCode() * 31) + this.detail.hashCode();
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Working)) {
                return false;
            }
            Working working = (Working) other;
            return Intrinsics.areEqual(this.title, working.title) && Intrinsics.areEqual(this.detail, working.detail);
        }

        public Working(String title, String detail) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(detail, "detail");
            this.title = title;
            this.detail = detail;
        }

        @Override // com.darkdeveloper.kawaiianimes.ui.auth.AuthFeedback
        public final String getTitle() {
            return this.title;
        }

        @Override // com.darkdeveloper.kawaiianimes.ui.auth.AuthFeedback
        public final String getDetail() {
            return this.detail;
        }

        private static /* synthetic */ Working copy$default$64f67cb0(Working working, String str, String str2, int i) {
            if ((i & 1) != 0) {
                str = working.title;
            }
            if ((i & 2) != 0) {
                str2 = working.detail;
            }
            String str3 = str;
            String str4 = str2;
            Intrinsics.checkNotNullParameter(str3, "title");
            Intrinsics.checkNotNullParameter(str4, "detail");
            return new Working(str3, str4);
        }
    }

    /* JADX INFO: compiled from: AuthFeedback.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/AuthFeedback$Done.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rÊ\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthFeedback$Done;", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthFeedback;", "title", "", "detail", "action", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthAction;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthAction;)V", "getTitle", "()Ljava/lang/String;", "getDetail", "getAction", "()Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthAction;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Done implements AuthFeedback {
        private final String title;
        private final String detail;
        private final AuthAction action;

        @JvmField
        public static final int $stable = 0;

        private String component1() {
            return this.title;
        }

        private String component2() {
            return this.detail;
        }

        private AuthAction component3() {
            return this.action;
        }

        private static Done copy(String title, String detail, AuthAction action) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(detail, "detail");
            return new Done(title, detail, action);
        }

        public final String toString() {
            return "Done(title=" + this.title + ", detail=" + this.detail + ", action=" + this.action + ")";
        }

        public final int hashCode() {
            return (((this.title.hashCode() * 31) + this.detail.hashCode()) * 31) + (this.action == null ? 0 : this.action.hashCode());
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Done)) {
                return false;
            }
            Done done = (Done) other;
            return Intrinsics.areEqual(this.title, done.title) && Intrinsics.areEqual(this.detail, done.detail) && Intrinsics.areEqual(this.action, done.action);
        }

        public Done(String title, String detail, AuthAction action) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(detail, "detail");
            this.title = title;
            this.detail = detail;
            this.action = action;
        }

        public /* synthetic */ Done(String str, String str2, AuthAction authAction, int i) {
            this(str, str2, null);
        }

        @Override // com.darkdeveloper.kawaiianimes.ui.auth.AuthFeedback
        public final String getTitle() {
            return this.title;
        }

        @Override // com.darkdeveloper.kawaiianimes.ui.auth.AuthFeedback
        public final String getDetail() {
            return this.detail;
        }

        public final AuthAction getAction() {
            return this.action;
        }

        private static /* synthetic */ Done copy$default$14775e7e(Done done, String str, String str2, AuthAction authAction, int i) {
            if ((i & 1) != 0) {
                str = done.title;
            }
            if ((i & 2) != 0) {
                str2 = done.detail;
            }
            if ((i & 4) != 0) {
                authAction = done.action;
            }
            String str3 = str;
            String str4 = str2;
            Intrinsics.checkNotNullParameter(str3, "title");
            Intrinsics.checkNotNullParameter(str4, "detail");
            return new Done(str3, str4, authAction);
        }
    }
}
