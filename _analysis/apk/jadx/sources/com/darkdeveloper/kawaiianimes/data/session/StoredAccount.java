package com.darkdeveloper.kawaiianimes.data.session;

import defpackage.fu2;
import defpackage.hb6;
import defpackage.je2;
import defpackage.ll7;
import defpackage.of9;
import defpackage.qh8;
import defpackage.r5a;
import defpackage.rz1;
import defpackage.sf9;
import defpackage.vc5;
import kotlin.Metadata;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\n\b\u0083\b\u0018\u0000 '2\u00020\u0001:\u0002()B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007B9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J.\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0017J\u0010\u0010\u001d\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b%\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b&\u0010\u0017¨\u0006*"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/session/StoredAccount;", "", "", "email", "password", "displayName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lsf9;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lsf9;)V", "self", "Lje2;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "Loab;", "write$Self$KawaiiAnimesKMP_composeApp", "(Lcom/darkdeveloper/kawaiianimes/data/session/StoredAccount;Lje2;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/darkdeveloper/kawaiianimes/data/session/StoredAccount;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEmail", "getPassword", "getDisplayName", "Companion", "$serializer", "com/darkdeveloper/kawaiianimes/data/session/d", "KawaiiAnimesKMP:composeApp"}, k = 1, mv = {2, 4, 0}, xi = 48)
@of9
final /* data */ class StoredAccount {
    public static final d Companion = new d();
    private final String displayName;
    private final String email;
    private final String password;

    public /* synthetic */ StoredAccount(int i, String str, String str2, String str3, sf9 sf9Var) {
        if (3 != (i & 3)) {
            qh8.L(StoredAccount$$serializer.INSTANCE.getDescriptor(), i, 3);
            throw null;
        }
        this.email = str;
        this.password = str2;
        if ((i & 4) == 0) {
            this.displayName = r5a.t1(str, "@");
        } else {
            this.displayName = str3;
        }
    }

    public static /* synthetic */ StoredAccount copy$default(StoredAccount storedAccount, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = storedAccount.email;
        }
        if ((i & 2) != 0) {
            str2 = storedAccount.password;
        }
        if ((i & 4) != 0) {
            str3 = storedAccount.displayName;
        }
        return storedAccount.copy(str, str2, str3);
    }

    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(StoredAccount self, je2 output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.email);
        output.encodeStringElement(serialDesc, 1, self.password);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !vc5.c(self.displayName, r5a.t1(self.email, "@"))) {
            output.encodeStringElement(serialDesc, 2, self.displayName);
        }
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPassword() {
        return this.password;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    public final StoredAccount copy(String email, String password, String displayName) {
        email.getClass();
        password.getClass();
        displayName.getClass();
        return new StoredAccount(email, password, displayName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoredAccount)) {
            return false;
        }
        StoredAccount storedAccount = (StoredAccount) other;
        return vc5.c(this.email, storedAccount.email) && vc5.c(this.password, storedAccount.password) && vc5.c(this.displayName, storedAccount.displayName);
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getPassword() {
        return this.password;
    }

    public int hashCode() {
        return this.displayName.hashCode() + ll7.e(this.email.hashCode() * 31, 31, this.password);
    }

    public String toString() {
        String str = this.email;
        String str2 = this.password;
        return rz1.o(rz1.s("StoredAccount(email=", str, ", password=", str2, ", displayName="), this.displayName, ")");
    }

    public StoredAccount(String str, String str2, String str3) {
        hb6.v(str, str2, str3);
        this.email = str;
        this.password = str2;
        this.displayName = str3;
    }

    public /* synthetic */ StoredAccount(String str, String str2, String str3, int i, fu2 fu2Var) {
        this(str, str2, (i & 4) != 0 ? r5a.t1(str, "@") : str3);
    }
}
