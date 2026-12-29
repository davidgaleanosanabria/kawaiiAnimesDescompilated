package defpackage;

import android.content.res.Resources;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d5a {
    public static final String pluralStringResource(int i, int i2, Object[] objArr, ae2 ae2Var, int i3) {
        return ((Resources) ((yf4) ae2Var).l(pl.c)).getQuantityString(i, i2, Arrays.copyOf(objArr, objArr.length));
    }

    public static final String[] stringArrayResource(int i, ae2 ae2Var, int i2) {
        return ((Resources) ((yf4) ae2Var).l(pl.c)).getStringArray(i);
    }

    public static final String stringResource(int i, Object[] objArr, ae2 ae2Var, int i2) {
        return ((Resources) ((yf4) ae2Var).l(pl.c)).getString(i, Arrays.copyOf(objArr, objArr.length));
    }

    public static final String pluralStringResource(int i, int i2, ae2 ae2Var, int i3) {
        return ((Resources) ((yf4) ae2Var).l(pl.c)).getQuantityString(i, i2);
    }

    public static final String stringResource(int i, ae2 ae2Var, int i2) {
        return ((Resources) ((yf4) ae2Var).l(pl.c)).getString(i);
    }
}
