/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.JvmStatic
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  kotlinx.serialization.KSerializer
 *  kotlinx.serialization.Serializable
 *  kotlinx.serialization.descriptors.SerialDescriptor
 *  kotlinx.serialization.encoding.CompositeEncoder
 *  kotlinx.serialization.internal.PluginExceptionsKt
 */
package com.darkdeveloper.kawaiianimes.data.session;

import com.darkdeveloper.kawaiianimes.data.session.StoredAccount$;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0083\b\u0018\u0000 $2\u00020\u0001:\u0002#$B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0006\u0010\u0007B9\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0018\u001a\u00020\tH\u00d6\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003H\u00d6\u0081\u0004J)\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0001b\u0002\b\"\u00a2\u0006\u0002\b!R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e\u00ca\u0001\u0002\b&\u00a8\u0006%"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/session/StoredAccount;", "", "email", "", "password", "displayName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getEmail", "()Ljava/lang/String;", "getPassword", "getDisplayName", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;"})
final class StoredAccount {
    public static final Companion Companion = new Companion(0);
    private final String email;
    private final String password;
    private final String displayName;

    /*
     * WARNING - void declaration
     */
    private StoredAccount(String email, String password, String displayName) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)password, (String)"password");
        Intrinsics.checkNotNullParameter((Object)displayName, (String)"displayName");
        this.email = var1_1;
        this.password = var2_2;
        this.displayName = var3_3;
    }

    public /* synthetic */ StoredAccount(String string2, String string3, String string4, int n) {
        string4 = StringsKt.substringBefore$default((String)string2, (String)"@", null, (int)2, null);
        this(string2, string3, string4);
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getPassword() {
        return this.password;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    private String component1() {
        return this.email;
    }

    private String component2() {
        return this.password;
    }

    private String component3() {
        return this.displayName;
    }

    /*
     * WARNING - void declaration
     */
    private static StoredAccount copy(String email, String password, String displayName) {
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)password, (String)"password");
        Intrinsics.checkNotNullParameter((Object)displayName, (String)"displayName");
        return new StoredAccount(string2, (String)var1_1, (String)var2_2);
    }

    private static /* synthetic */ StoredAccount copy$default$22fd865a(StoredAccount object, String string2, String string3, String string4, int n) {
        if ((n & 1) != 0) {
            string2 = ((StoredAccount)object).email;
        }
        if ((n & 2) != 0) {
            string3 = ((StoredAccount)object).password;
        }
        if ((n & 4) != 0) {
            string4 = ((StoredAccount)object).displayName;
        }
        String string5 = string2;
        String string6 = string3;
        string3 = string4;
        string2 = string6;
        object = string5;
        Intrinsics.checkNotNullParameter((Object)string5, (String)"email");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"password");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"displayName");
        return new StoredAccount((String)object, string2, string3);
    }

    public final String toString() {
        return "StoredAccount(email=" + this.email + ", password=" + this.password + ", displayName=" + this.displayName + ")";
    }

    public final int hashCode() {
        int n = this.email.hashCode();
        n = n * 31 + this.password.hashCode();
        n = n * 31 + this.displayName.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        StoredAccount storedAccount;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoredAccount)) {
            return false;
        }
        storedAccount = storedAccount;
        if (!Intrinsics.areEqual((Object)this.email, (Object)storedAccount.email)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.password, (Object)storedAccount.password)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.displayName, (Object)storedAccount.displayName);
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(StoredAccount self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.email);
        output.encodeStringElement(serialDesc, 1, self.password);
        if (output.shouldEncodeElementDefault(serialDesc, 2) ? true : !Intrinsics.areEqual((Object)self.displayName, (Object)StringsKt.substringBefore$default((String)self.email, (String)"@", null, (int)2, null))) {
            StoredAccount storedAccount;
            void var2_2;
            void var1_1;
            var1_1.encodeStringElement((SerialDescriptor)var2_2, 2, storedAccount.displayName);
        }
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ StoredAccount(int seen0, String email, String password, String displayName) {
        void var1_1;
        void var3_3;
        void var2_2;
        if (3 != (3 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException((int)seen0, (int)3, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.email = var2_2;
        this.password = var3_3;
        if ((var1_1 & 4) == 0) {
            this.displayName = StringsKt.substringBefore$default((String)this.email, (String)"@", null, (int)2, null);
            return;
        }
        this.displayName = displayName;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/session/StoredAccount$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/session/StoredAccount;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<StoredAccount> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

