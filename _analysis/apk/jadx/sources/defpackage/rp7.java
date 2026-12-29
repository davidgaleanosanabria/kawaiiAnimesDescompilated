package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class rp7 implements Parcelable.ClassLoaderCreator {
    public final /* synthetic */ byte a;

    public /* synthetic */ rp7(byte b) {
        this.a = b;
    }

    public static np7 a(Parcel parcel, ClassLoader classLoader) {
        if (classLoader == null) {
            classLoader = np7.class.getClassLoader();
        }
        int i = parcel.readInt();
        z27 z27Var = new z27(i);
        for (int i2 = 0; i2 < i; i2++) {
            String string = parcel.readString();
            if (string != null) {
                Object value = parcel.readValue(classLoader);
                value.getClass();
                z27Var.m(string, (List) value);
            }
        }
        kl6 kl6Var = z27Var.f;
        if (kl6Var == null) {
            kl6Var = new kl6(z27Var);
            z27Var.f = kl6Var;
        }
        return new np7(kl6Var);
    }

    public static sp7 b(Parcel parcel, ClassLoader classLoader) {
        uv9 uv9Var;
        if (classLoader == null) {
            classLoader = rp7.class.getClassLoader();
        }
        Object value = parcel.readValue(classLoader);
        int i = parcel.readInt();
        if (i == 0) {
            uv9Var = pob.G;
        } else if (i == 1) {
            uv9Var = zf7.I;
        } else {
            if (i != 2) {
                fi3.n(dl4.h(i, "Unsupported MutableState policy ", " was restored"));
                return null;
            }
            uv9Var = bg7.G;
        }
        return new sp7(value, uv9Var);
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.a) {
            case 0:
                return b(parcel, classLoader);
            default:
                return a(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new sp7[i];
            default:
                return new np7[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                return b(parcel, null);
            default:
                return a(parcel, null);
        }
    }
}
