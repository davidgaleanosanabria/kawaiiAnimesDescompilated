/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.player.extract;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.player.extract.ExtractionErrorType;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004\u00a2\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007\u00ca\u0001\f\b\t\u0012\b\b\n\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\b"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult;", "", "<init>", "()V", "Success", "Error", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult$Error;", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult$Success;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public abstract sealed class ExtractionResult {
    @JvmField
    private static int $stable;

    private ExtractionResult() {
    }

    public /* synthetic */ ExtractionResult(byte by) {
        this();
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u00d6\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014H\u00d6\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00ca\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0016"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult$Error;", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult;", "type", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionErrorType;", "message", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionErrorType;Ljava/lang/String;)V", "getType", "()Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionErrorType;", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Error
    extends ExtractionResult {
        private final ExtractionErrorType type;
        private final String message;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Error(ExtractionErrorType type, String message) {
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)((Object)type), (String)"type");
            Intrinsics.checkNotNullParameter((Object)message, (String)"message");
            super((byte)0);
            this.type = var1_1;
            this.message = var2_2;
        }

        public final ExtractionErrorType getType() {
            return this.type;
        }

        public final String getMessage() {
            return this.message;
        }

        private ExtractionErrorType component1() {
            return this.type;
        }

        private String component2() {
            return this.message;
        }

        /*
         * WARNING - void declaration
         */
        private static Error copy(ExtractionErrorType type, String message) {
            void var1_1;
            ExtractionErrorType extractionErrorType;
            Intrinsics.checkNotNullParameter((Object)((Object)type), (String)"type");
            Intrinsics.checkNotNullParameter((Object)message, (String)"message");
            return new Error(extractionErrorType, (String)var1_1);
        }

        private static /* synthetic */ Error copy$default$e7232a2(Error object, ExtractionErrorType object2, String string2, int n) {
            if ((n & 1) != 0) {
                object2 = object.type;
            }
            if ((n & 2) != 0) {
                string2 = object.message;
            }
            ExtractionErrorType extractionErrorType = object2;
            object2 = string2;
            object = extractionErrorType;
            Intrinsics.checkNotNullParameter((Object)((Object)extractionErrorType), (String)"type");
            Intrinsics.checkNotNullParameter((Object)object2, (String)"message");
            return new Error((ExtractionErrorType)((Object)object), (String)object2);
        }

        public final String toString() {
            return "Error(type=" + this.type + ", message=" + this.message + ")";
        }

        public final int hashCode() {
            int n = this.type.hashCode();
            n = n * 31 + this.message.hashCode();
            return n;
        }

        public final boolean equals(Object other) {
            Error error;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            error = error;
            if (this.type != error.type) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.message, (Object)error.message);
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u0015\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003J)\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u00d6\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014H\u00d6\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00ca\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0016"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult$Success;", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult;", "streamUrl", "", "headers", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getStreamUrl", "()Ljava/lang/String;", "getHeaders", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=0)
    public static final class Success
    extends ExtractionResult {
        private final String streamUrl;
        private final Map<String, String> headers;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Success(String streamUrl, Map<String, String> headers) {
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)streamUrl, (String)"streamUrl");
            Intrinsics.checkNotNullParameter(headers, (String)"headers");
            super((byte)0);
            this.streamUrl = var1_1;
            this.headers = var2_2;
        }

        private /* synthetic */ Success(String string2, Map map2, int n) {
            if ((n & 2) != 0) {
                map2 = MapsKt.emptyMap();
            }
            this(string2, map2);
        }

        public final String getStreamUrl() {
            return this.streamUrl;
        }

        public final Map<String, String> getHeaders() {
            return this.headers;
        }

        private String component1() {
            return this.streamUrl;
        }

        private Map<String, String> component2() {
            return this.headers;
        }

        /*
         * WARNING - void declaration
         */
        private static Success copy(String streamUrl, Map<String, String> headers) {
            void var1_1;
            String string2;
            Intrinsics.checkNotNullParameter((Object)streamUrl, (String)"streamUrl");
            Intrinsics.checkNotNullParameter(headers, (String)"headers");
            return new Success(string2, (Map<String, String>)var1_1);
        }

        private static /* synthetic */ Success copy$default$3ab8b675(Success object, String object2, Map map2, int n) {
            if ((n & 1) != 0) {
                object2 = ((Success)object).streamUrl;
            }
            if ((n & 2) != 0) {
                map2 = ((Success)object).headers;
            }
            String string2 = object2;
            object2 = map2;
            object = string2;
            Intrinsics.checkNotNullParameter((Object)string2, (String)"streamUrl");
            Intrinsics.checkNotNullParameter((Object)object2, (String)"headers");
            return new Success((String)object, (Map<String, String>)object2);
        }

        public final String toString() {
            return "Success(streamUrl=" + this.streamUrl + ", headers=" + this.headers + ")";
        }

        public final int hashCode() {
            int n = this.streamUrl.hashCode();
            n = n * 31 + ((Object)this.headers).hashCode();
            return n;
        }

        public final boolean equals(Object other) {
            Success success;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            success = success;
            if (!Intrinsics.areEqual((Object)this.streamUrl, (Object)success.streamUrl)) {
                return false;
            }
            return Intrinsics.areEqual(this.headers, success.headers);
        }
    }
}

