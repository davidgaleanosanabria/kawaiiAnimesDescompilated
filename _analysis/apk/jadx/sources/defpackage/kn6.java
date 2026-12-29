package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public interface kn6 extends oc5 {
    default hn6 r0(int i, int i2, Map map, vd4 vd4Var) {
        return z(i, i2, map, null, vd4Var);
    }

    default hn6 w(int i, int i2, xk xkVar, i0 i0Var, l0 l0Var) {
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            m75.c("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new jn6(i, i2, xkVar, i0Var, this, l0Var);
    }

    default hn6 z(int i, int i2, Map map, he0 he0Var, vd4 vd4Var) {
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            m75.c("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new in6(i, i2, map, he0Var, this, vd4Var);
    }
}
