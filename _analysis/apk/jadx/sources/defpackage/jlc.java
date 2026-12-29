package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jlc extends pzb implements IInterface {
    public final int c;

    public jlc(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", (byte) 2);
        c6c.f(bArr.length == 25);
        this.c = Arrays.hashCode(bArr);
    }

    @Override // defpackage.pzb
    public final boolean E(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            vf7 vf7Var = new vf7(F());
            parcel2.writeNoException();
            fdc.b(parcel2, vf7Var);
            return true;
        }
        if (i != 2) {
            return false;
        }
        parcel2.writeNoException();
        parcel2.writeInt(this.c);
        return true;
    }

    public abstract byte[] F();

    public final boolean equals(Object obj) {
        if (!(obj instanceof jlc)) {
            return false;
        }
        try {
            jlc jlcVar = (jlc) obj;
            if (jlcVar.c != this.c) {
                return false;
            }
            return Arrays.equals(F(), (byte[]) vf7.G(new vf7(jlcVar.F())));
        } catch (RemoteException unused) {
            return false;
        }
    }

    public final int hashCode() {
        return this.c;
    }
}
