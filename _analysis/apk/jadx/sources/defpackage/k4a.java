package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k4a {
    public static final zq8 a = new zq8("[0-9.]+");

    public static final String a(String str) {
        str.getClass();
        byte[] bytes = str.getBytes(kr1.a);
        bytes.getClass();
        byte[] bArrCopyOf = Arrays.copyOf(bytes, bytes.length);
        td1 td1Var = td1.G;
        String strF = new td1(Arrays.copyOf(bArrCopyOf, bArrCopyOf.length)).d("SHA-256").f();
        strF.getClass();
        return strF;
    }
}
