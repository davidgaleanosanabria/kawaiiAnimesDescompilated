package defpackage;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class oj4 extends l3 {
    public static final Parcelable.Creator<oj4> CREATOR = new unc((byte) 9);
    public static final Scope[] R = new Scope[0];
    public static final qy3[] S = new qy3[0];
    public final int D;
    public final int E;
    public final int F;
    public String G;
    public IBinder H;
    public Scope[] I;
    public Bundle J;
    public Account K;
    public qy3[] L;
    public qy3[] M;
    public final boolean N;
    public final int O;
    public boolean P;
    public final String Q;

    public oj4(int i, int i2, int i3, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, qy3[] qy3VarArr, qy3[] qy3VarArr2, boolean z, int i4, boolean z2, String str2) {
        Account account2;
        Scope[] scopeArr2 = scopeArr == null ? R : scopeArr;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        qy3[] qy3VarArr3 = S;
        qy3[] qy3VarArr4 = qy3VarArr == null ? qy3VarArr3 : qy3VarArr;
        qy3VarArr3 = qy3VarArr2 != null ? qy3VarArr2 : qy3VarArr3;
        this.D = i;
        this.E = i2;
        this.F = i3;
        if ("com.google.android.gms".equals(str)) {
            this.G = "com.google.android.gms";
        } else {
            this.G = str;
        }
        if (i < 2) {
            account2 = null;
            if (iBinder != null) {
                int i5 = h6.c;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                zz4 oxcVar = iInterfaceQueryLocalInterface instanceof zz4 ? (zz4) iInterfaceQueryLocalInterface : new oxc(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 2);
                long jClearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    oxc oxcVar2 = (oxc) oxcVar;
                    Parcel parcelB = oxcVar2.b(oxcVar2.E(), 2);
                    Account account3 = (Account) fdc.a(parcelB, Account.CREATOR);
                    parcelB.recycle();
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                    account2 = account3;
                } catch (RemoteException unused) {
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                } catch (Throwable th) {
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                    throw th;
                }
            }
        } else {
            this.H = iBinder;
            account2 = account;
        }
        this.K = account2;
        this.I = scopeArr2;
        this.J = bundle2;
        this.L = qy3VarArr4;
        this.M = qy3VarArr3;
        this.N = z;
        this.O = i4;
        this.P = z2;
        this.Q = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        unc.a(this, parcel, i);
    }
}
