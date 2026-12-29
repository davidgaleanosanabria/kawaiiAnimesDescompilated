package defpackage;

import androidx.work.WorkInfo;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class zh8 implements pf7 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final xy3 f = new xy3("key", hb6.o(hb6.n(th8.class, new rl0(1))));
    public static final xy3 g = new xy3("value", hb6.o(hb6.n(th8.class, new rl0(2))));
    public static final sg5 h = new sg5((byte) 1);
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final ai8 d = new ai8(this);

    public zh8(ByteArrayOutputStream byteArrayOutputStream, HashMap map, HashMap map2) {
        this.a = byteArrayOutputStream;
        this.b = map;
        this.c = map2;
    }

    public static int k(xy3 xy3Var) {
        th8 th8Var = (th8) ((Annotation) xy3Var.b.get(th8.class));
        if (th8Var != null) {
            return th8Var.tag();
        }
        throw new wm3("Field has no @Protobuf config");
    }

    @Override // defpackage.pf7
    public final pf7 a(xy3 xy3Var, Object obj) throws IOException {
        i(xy3Var, obj, true);
        return this;
    }

    public final void b(xy3 xy3Var, double d, boolean z) throws IOException {
        if (z && d == 0.0d) {
            return;
        }
        l((k(xy3Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(xy3 xy3Var, int i, boolean z) throws IOException {
        if (z && i == 0) {
            return;
        }
        th8 th8Var = (th8) ((Annotation) xy3Var.b.get(th8.class));
        if (th8Var == null) {
            throw new wm3("Field has no @Protobuf config");
        }
        int iOrdinal = th8Var.intEncoding().ordinal();
        if (iOrdinal == 0) {
            l(th8Var.tag() << 3);
            l(i);
        } else if (iOrdinal == 1) {
            l(th8Var.tag() << 3);
            l((i << 1) ^ (i >> 31));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            l((th8Var.tag() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }
    }

    @Override // defpackage.pf7
    public final pf7 d(xy3 xy3Var, boolean z) throws IOException {
        c(xy3Var, z ? 1 : 0, true);
        return this;
    }

    @Override // defpackage.pf7
    public final pf7 e(xy3 xy3Var, int i) throws IOException {
        c(xy3Var, i, true);
        return this;
    }

    @Override // defpackage.pf7
    public final pf7 f(xy3 xy3Var, double d) throws IOException {
        b(xy3Var, d, true);
        return this;
    }

    @Override // defpackage.pf7
    public final pf7 g(xy3 xy3Var, long j) throws IOException {
        h(xy3Var, j, true);
        return this;
    }

    public final void h(xy3 xy3Var, long j, boolean z) throws IOException {
        if (z && j == 0) {
            return;
        }
        th8 th8Var = (th8) ((Annotation) xy3Var.b.get(th8.class));
        if (th8Var == null) {
            throw new wm3("Field has no @Protobuf config");
        }
        int iOrdinal = th8Var.intEncoding().ordinal();
        if (iOrdinal == 0) {
            l(th8Var.tag() << 3);
            m(j);
        } else if (iOrdinal == 1) {
            l(th8Var.tag() << 3);
            m((j << 1) ^ (j >> 63));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            l((th8Var.tag() << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    public final void i(xy3 xy3Var, Object obj, boolean z) throws IOException {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (z && charSequence.length() == 0) {
                    return;
                }
                l((k(xy3Var) << 3) | 2);
                byte[] bytes = charSequence.toString().getBytes(e);
                l(bytes.length);
                this.a.write(bytes);
                return;
            }
            if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    i(xy3Var, it.next(), false);
                }
                return;
            }
            if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    j(h, xy3Var, (Map.Entry) it2.next(), false);
                }
                return;
            }
            if (obj instanceof Double) {
                b(xy3Var, ((Double) obj).doubleValue(), z);
                return;
            }
            if (obj instanceof Float) {
                float fFloatValue = ((Float) obj).floatValue();
                if (z && fFloatValue == 0.0f) {
                    return;
                }
                l((k(xy3Var) << 3) | 5);
                this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(fFloatValue).array());
                return;
            }
            if (obj instanceof Number) {
                h(xy3Var, ((Number) obj).longValue(), z);
                return;
            }
            if (obj instanceof Boolean) {
                c(xy3Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((k(xy3Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
                return;
            }
            of7 of7Var = (of7) this.b.get(obj.getClass());
            if (of7Var != null) {
                j(of7Var, xy3Var, obj, z);
                return;
            }
            ljb ljbVar = (ljb) this.c.get(obj.getClass());
            if (ljbVar != null) {
                ai8 ai8Var = this.d;
                ai8Var.a = false;
                ai8Var.c = xy3Var;
                ai8Var.b = z;
                ljbVar.a(obj, ai8Var);
                return;
            }
            if (obj instanceof mh8) {
                c(xy3Var, ((mh8) obj).a(), true);
            } else if (obj instanceof Enum) {
                c(xy3Var, ((Enum) obj).ordinal(), true);
            } else {
                j(s27.f, xy3Var, obj, z);
            }
        }
    }

    public final void j(of7 of7Var, xy3 xy3Var, Object obj, boolean z) throws IOException {
        m76 m76Var = new m76();
        m76Var.D = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = m76Var;
            try {
                of7Var.a(obj, this);
                this.a = outputStream;
                long j = m76Var.D;
                m76Var.close();
                if (z && j == 0) {
                    return;
                }
                l((k(xy3Var) << 3) | 2);
                m(j);
                of7Var.a(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                m76Var.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final void l(int i) throws IOException {
        while (true) {
            long j = i & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT;
            OutputStream outputStream = this.a;
            if (j == 0) {
                outputStream.write(i & 127);
                return;
            } else {
                outputStream.write((i & 127) | 128);
                i >>>= 7;
            }
        }
    }

    public final void m(long j) throws IOException {
        while (true) {
            long j2 = (-128) & j;
            OutputStream outputStream = this.a;
            if (j2 == 0) {
                outputStream.write(((int) j) & 127);
                return;
            } else {
                outputStream.write((((int) j) & 127) | 128);
                j >>>= 7;
            }
        }
    }
}
