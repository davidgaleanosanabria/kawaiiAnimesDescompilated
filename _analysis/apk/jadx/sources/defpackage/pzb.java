package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pzb extends Binder implements IInterface {
    public final /* synthetic */ byte b;

    public pzb(String str, byte b) {
        this.b = b;
        switch (b) {
            case 2:
                attachInterface(this, str);
                break;
            default:
                attachInterface(this, str);
                break;
        }
    }

    public boolean E(int i, Parcel parcel, Parcel parcel2) {
        return false;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        byte b = this.b;
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (this.b) {
            case 0:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                g0c g0cVar = (g0c) this;
                boolean z = false;
                switch (i) {
                    case 3:
                        b0c.c(parcel);
                        break;
                    case 4:
                        b0c.c(parcel);
                        break;
                    case 5:
                    default:
                        return false;
                    case 6:
                        b0c.c(parcel);
                        break;
                    case 7:
                        b0c.c(parcel);
                        break;
                    case 8:
                        r0c r0cVar = (r0c) b0c.a(parcel, r0c.CREATOR);
                        b0c.c(parcel);
                        g0cVar.d.post(new q7((byte) 9, g0cVar, r0cVar, z));
                        break;
                    case 9:
                        b0c.c(parcel);
                        break;
                }
                parcel2.writeNoException();
                return true;
            case 1:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return E(i, parcel, parcel2);
            default:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return E(i, parcel, parcel2);
        }
    }
}
