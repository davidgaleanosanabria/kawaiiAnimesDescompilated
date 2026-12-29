package defpackage;

import android.text.Layout;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class dya {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public zfa r;
    public String t;
    public String u;
    public String v;
    public int f = -1;
    public int g = -1;
    public int h = -1;
    public int i = -1;
    public int j = -1;
    public int m = -1;
    public int n = -1;
    public int q = -1;
    public float s = Float.MAX_VALUE;

    public final void a(dya dyaVar) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (dyaVar != null) {
            if (!this.c && dyaVar.c) {
                this.b = dyaVar.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = dyaVar.h;
            }
            if (this.i == -1) {
                this.i = dyaVar.i;
            }
            if (this.a == null && (str = dyaVar.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = dyaVar.f;
            }
            if (this.g == -1) {
                this.g = dyaVar.g;
            }
            if (this.n == -1) {
                this.n = dyaVar.n;
            }
            if (this.o == null && (alignment2 = dyaVar.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = dyaVar.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = dyaVar.q;
            }
            if (this.j == -1) {
                this.j = dyaVar.j;
                this.k = dyaVar.k;
            }
            if (this.r == null) {
                this.r = dyaVar.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = dyaVar.s;
            }
            if (this.t == null) {
                this.t = dyaVar.t;
            }
            if (this.u == null) {
                this.u = dyaVar.u;
            }
            if (this.v == null) {
                this.v = dyaVar.v;
            }
            if (!this.e && dyaVar.e) {
                this.d = dyaVar.d;
                this.e = true;
            }
            if (this.m != -1 || (i = dyaVar.m) == -1) {
                return;
            }
            this.m = i;
        }
    }
}
