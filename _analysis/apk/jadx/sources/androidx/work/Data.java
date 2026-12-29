package androidx.work;

import defpackage.dl4;
import defpackage.e02;
import defpackage.fi3;
import defpackage.fu2;
import defpackage.ge4;
import defpackage.hib;
import defpackage.jf2;
import defpackage.l24;
import defpackage.ll7;
import defpackage.oj0;
import defpackage.pq8;
import defpackage.ql5;
import defpackage.qq8;
import defpackage.rj6;
import defpackage.rz1;
import defpackage.vc5;
import defpackage.vd4;
import defpackage.z02;
import defpackage.z03;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0018\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 R2\u00020\u0001:\u0002SRB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004B\u001b\b\u0010\u0012\u0010\u0010\u0007\u001a\f\u0012\u0004\u0012\u00020\u0006\u0012\u0002\b\u00030\u0005¢\u0006\u0004\b\u0003\u0010\bJ\u001d\u0010\f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\"J\u001d\u0010$\u001a\u00020#2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020#¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b'\u0010(J\u001d\u0010*\u001a\u00020)2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020)¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b/\u00100J\u001f\u00102\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001012\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b2\u00103J!\u00104\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u0001012\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b4\u00103J\r\u00105\u001a\u00020\u0014¢\u0006\u0004\b5\u00106J)\u0010:\u001a\u00020\n\"\u0004\b\u0000\u001072\u0006\u0010\t\u001a\u00020\u00062\f\u00109\u001a\b\u0012\u0004\u0012\u00028\u000008¢\u0006\u0004\b:\u0010;J \u0010>\u001a\u00020\n\"\u0006\b\u0000\u00107\u0018\u00012\u0006\u0010\t\u001a\u00020\u0006H\u0080\b¢\u0006\u0004\b<\u0010=J\u000f\u0010?\u001a\u00020\u0017H\u0007¢\u0006\u0004\b?\u0010@J\u001a\u0010A\u001a\u00020\n2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u0017H\u0016¢\u0006\u0004\bC\u0010@J\u000f\u0010D\u001a\u00020\u0006H\u0016¢\u0006\u0004\bD\u0010EJ,\u0010F\u001a\u00028\u0000\"\n\b\u0000\u00107\u0018\u0001*\u00020\u00012\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u0000H\u0082\b¢\u0006\u0004\bF\u0010GJT\u0010L\u001a\u0004\u0018\u00018\u0001\"\f\b\u0000\u00107\u0018\u0001*\u0004\u0018\u00010\u0001\"\u0004\b\u0001\u0010H2\u0006\u0010\t\u001a\u00020\u00062$\u0010K\u001a \u0012\u0004\u0012\u00020\u0017\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00028\u00000J\u0012\u0004\u0012\u00028\u00010IH\u0082\b¢\u0006\u0004\bL\u0010MR\"\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010NR\u001f\u0010Q\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00058F¢\u0006\u0006\u001a\u0004\bO\u0010P¨\u0006T"}, d2 = {"Landroidx/work/Data;", "", "other", "<init>", "(Landroidx/work/Data;)V", "", "", "values", "(Ljava/util/Map;)V", "key", "", "defaultValue", "getBoolean", "(Ljava/lang/String;Z)Z", "", "getBooleanArray", "(Ljava/lang/String;)[Z", "", "getByte", "(Ljava/lang/String;B)B", "", "getByteArray", "(Ljava/lang/String;)[B", "", "getInt", "(Ljava/lang/String;I)I", "", "getIntArray", "(Ljava/lang/String;)[I", "", "getLong", "(Ljava/lang/String;J)J", "", "getLongArray", "(Ljava/lang/String;)[J", "", "getFloat", "(Ljava/lang/String;F)F", "", "getFloatArray", "(Ljava/lang/String;)[F", "", "getDouble", "(Ljava/lang/String;D)D", "", "getDoubleArray", "(Ljava/lang/String;)[D", "getString", "(Ljava/lang/String;)Ljava/lang/String;", "", "getStringArray", "(Ljava/lang/String;)[Ljava/lang/String;", "getNullableStringArray", "toByteArray", "()[B", "T", "Ljava/lang/Class;", "klass", "hasKeyWithValueOfType", "(Ljava/lang/String;Ljava/lang/Class;)Z", "hasKey$work_runtime", "(Ljava/lang/String;)Z", "hasKey", "size", "()I", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "()Ljava/lang/String;", "getOrDefault", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "TArray", "Lkotlin/Function2;", "Lkotlin/Function1;", "constructor", "getTypedArray", "(Ljava/lang/String;Lge4;)Ljava/lang/Object;", "Ljava/util/Map;", "getKeyValueMap", "()Ljava/util/Map;", "keyValueMap", "Companion", "Builder", "work-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Data {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Data EMPTY = new Builder().build();
    public static final int MAX_DATA_BYTES = 10240;
    private static final String NULL_STRING_V1 = "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d";
    private static final short STREAM_MAGIC = -21521;
    private static final short STREAM_VERSION = 1;
    private static final byte TYPE_BOOLEAN = 1;
    private static final byte TYPE_BOOLEAN_ARRAY = 8;
    private static final byte TYPE_BYTE = 2;
    private static final byte TYPE_BYTE_ARRAY = 9;
    private static final byte TYPE_DOUBLE = 6;
    private static final byte TYPE_DOUBLE_ARRAY = 13;
    private static final byte TYPE_FLOAT = 5;
    private static final byte TYPE_FLOAT_ARRAY = 12;
    private static final byte TYPE_INTEGER = 3;
    private static final byte TYPE_INTEGER_ARRAY = 10;
    private static final byte TYPE_LONG = 4;
    private static final byte TYPE_LONG_ARRAY = 11;
    private static final byte TYPE_NULL = 0;
    private static final byte TYPE_STRING = 7;
    private static final byte TYPE_STRING_ARRAY = 14;
    private final Map<String, Object> values;

    public Data(Data data) {
        data.getClass();
        this.values = new HashMap(data.values);
    }

    public static final Data fromByteArray(byte[] bArr) {
        return INSTANCE.fromByteArray(bArr);
    }

    private final <T> T getOrDefault(String key, T defaultValue) {
        this.values.get(key);
        vc5.a0();
        throw null;
    }

    private final <T, TArray> TArray getTypedArray(String key, ge4 constructor) {
        if (this.values.get(key) instanceof Object[]) {
            try {
                vc5.a0();
                throw null;
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    @z03
    public static final byte[] toByteArrayInternalV0(Data data) {
        return INSTANCE.toByteArrayInternalV0(data);
    }

    public static final byte[] toByteArrayInternalV1(Data data) {
        return INSTANCE.toByteArrayInternalV1(data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence toString$lambda$0$0(Map.Entry entry) {
        entry.getClass();
        String str = (String) entry.getKey();
        Object value = entry.getValue();
        if (value instanceof Object[]) {
            value = Arrays.toString((Object[]) value);
            value.getClass();
        }
        return str + " : " + value;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005a  */
    public boolean equals(Object other) {
        boolean zEquals;
        if (this == other) {
            return true;
        }
        if (other == null || !Data.class.equals(other.getClass())) {
            return false;
        }
        Data data = (Data) other;
        Set<String> setKeySet = this.values.keySet();
        if (!vc5.c(setKeySet, data.values.keySet())) {
            return false;
        }
        for (String str : setKeySet) {
            Object obj = this.values.get(str);
            Object obj2 = data.values.get(str);
            if (obj == null || obj2 == null) {
                zEquals = obj == obj2;
            } else if (obj instanceof Object[]) {
                Object[] objArr = (Object[]) obj;
                if (obj2 instanceof Object[]) {
                    zEquals = oj0.S(objArr, (Object[]) obj2);
                } else {
                    zEquals = obj.equals(obj2);
                }
            } else {
                zEquals = obj.equals(obj2);
            }
            if (!zEquals) {
                return false;
            }
        }
        return true;
    }

    public final boolean getBoolean(String key, boolean defaultValue) {
        key.getClass();
        Object objValueOf = Boolean.valueOf(defaultValue);
        Object obj = this.values.get(key);
        if (obj instanceof Boolean) {
            objValueOf = obj;
        }
        return ((Boolean) objValueOf).booleanValue();
    }

    public final boolean[] getBooleanArray(String key) {
        key.getClass();
        final Object obj = this.values.get(key);
        if (!(obj instanceof Object[])) {
            return null;
        }
        try {
            int length = ((Object[]) obj).length;
            vd4 vd4Var = new vd4() { // from class: androidx.work.Data$getBooleanArray$$inlined$getTypedArray$1
                public final Boolean invoke(int i) {
                    Object obj2 = ((Object[]) obj)[i];
                    if (obj2 != null) {
                        return (Boolean) obj2;
                    }
                    l24.r("null cannot be cast to non-null type kotlin.Boolean");
                    return null;
                }

                @Override // defpackage.vd4
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    return invoke(((Number) obj2).intValue());
                }
            };
            boolean[] zArr = new boolean[length];
            for (int i = 0; i < length; i++) {
                zArr[i] = ((Boolean) vd4Var.invoke(Integer.valueOf(i))).booleanValue();
            }
            return zArr;
        } catch (ClassCastException unused) {
            return null;
        }
    }

    public final byte getByte(String key, byte defaultValue) {
        key.getClass();
        Object objValueOf = Byte.valueOf(defaultValue);
        Object obj = this.values.get(key);
        if (obj instanceof Byte) {
            objValueOf = obj;
        }
        return ((Number) objValueOf).byteValue();
    }

    public final byte[] getByteArray(String key) {
        key.getClass();
        final Object obj = this.values.get(key);
        if (!(obj instanceof Object[])) {
            return null;
        }
        try {
            int length = ((Object[]) obj).length;
            vd4 vd4Var = new vd4() { // from class: androidx.work.Data$getByteArray$$inlined$getTypedArray$1
                public final Byte invoke(int i) {
                    Object obj2 = ((Object[]) obj)[i];
                    if (obj2 != null) {
                        return (Byte) obj2;
                    }
                    l24.r("null cannot be cast to non-null type kotlin.Byte");
                    return null;
                }

                @Override // defpackage.vd4
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    return invoke(((Number) obj2).intValue());
                }
            };
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                bArr[i] = ((Number) vd4Var.invoke(Integer.valueOf(i))).byteValue();
            }
            return bArr;
        } catch (ClassCastException unused) {
            return null;
        }
    }

    public final double getDouble(String key, double defaultValue) {
        key.getClass();
        Object objValueOf = Double.valueOf(defaultValue);
        Object obj = this.values.get(key);
        if (obj instanceof Double) {
            objValueOf = obj;
        }
        return ((Number) objValueOf).doubleValue();
    }

    public final double[] getDoubleArray(String key) {
        key.getClass();
        final Object obj = this.values.get(key);
        if (!(obj instanceof Object[])) {
            return null;
        }
        try {
            int length = ((Object[]) obj).length;
            vd4 vd4Var = new vd4() { // from class: androidx.work.Data$getDoubleArray$$inlined$getTypedArray$1
                public final Double invoke(int i) {
                    Object obj2 = ((Object[]) obj)[i];
                    if (obj2 != null) {
                        return (Double) obj2;
                    }
                    l24.r("null cannot be cast to non-null type kotlin.Double");
                    return null;
                }

                @Override // defpackage.vd4
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    return invoke(((Number) obj2).intValue());
                }
            };
            double[] dArr = new double[length];
            for (int i = 0; i < length; i++) {
                dArr[i] = ((Number) vd4Var.invoke(Integer.valueOf(i))).doubleValue();
            }
            return dArr;
        } catch (ClassCastException unused) {
            return null;
        }
    }

    public final float getFloat(String key, float defaultValue) {
        key.getClass();
        Object objValueOf = Float.valueOf(defaultValue);
        Object obj = this.values.get(key);
        if (obj instanceof Float) {
            objValueOf = obj;
        }
        return ((Number) objValueOf).floatValue();
    }

    public final float[] getFloatArray(String key) {
        key.getClass();
        final Object obj = this.values.get(key);
        if (!(obj instanceof Object[])) {
            return null;
        }
        try {
            int length = ((Object[]) obj).length;
            vd4 vd4Var = new vd4() { // from class: androidx.work.Data$getFloatArray$$inlined$getTypedArray$1
                public final Float invoke(int i) {
                    Object obj2 = ((Object[]) obj)[i];
                    if (obj2 != null) {
                        return (Float) obj2;
                    }
                    l24.r("null cannot be cast to non-null type kotlin.Float");
                    return null;
                }

                @Override // defpackage.vd4
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    return invoke(((Number) obj2).intValue());
                }
            };
            float[] fArr = new float[length];
            for (int i = 0; i < length; i++) {
                fArr[i] = ((Number) vd4Var.invoke(Integer.valueOf(i))).floatValue();
            }
            return fArr;
        } catch (ClassCastException unused) {
            return null;
        }
    }

    public final int getInt(String key, int defaultValue) {
        key.getClass();
        Object objValueOf = Integer.valueOf(defaultValue);
        Object obj = this.values.get(key);
        if (obj instanceof Integer) {
            objValueOf = obj;
        }
        return ((Number) objValueOf).intValue();
    }

    public final int[] getIntArray(String key) {
        key.getClass();
        final Object obj = this.values.get(key);
        if (!(obj instanceof Object[])) {
            return null;
        }
        try {
            int length = ((Object[]) obj).length;
            vd4 vd4Var = new vd4() { // from class: androidx.work.Data$getIntArray$$inlined$getTypedArray$1
                public final Integer invoke(int i) {
                    Object obj2 = ((Object[]) obj)[i];
                    if (obj2 != null) {
                        return (Integer) obj2;
                    }
                    l24.r("null cannot be cast to non-null type kotlin.Int");
                    return null;
                }

                @Override // defpackage.vd4
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    return invoke(((Number) obj2).intValue());
                }
            };
            int[] iArr = new int[length];
            for (int i = 0; i < length; i++) {
                iArr[i] = ((Number) vd4Var.invoke(Integer.valueOf(i))).intValue();
            }
            return iArr;
        } catch (ClassCastException unused) {
            return null;
        }
    }

    public final Map<String, Object> getKeyValueMap() {
        Map<String, Object> mapUnmodifiableMap = Collections.unmodifiableMap(this.values);
        mapUnmodifiableMap.getClass();
        return mapUnmodifiableMap;
    }

    public final long getLong(String key, long defaultValue) {
        key.getClass();
        Object objValueOf = Long.valueOf(defaultValue);
        Object obj = this.values.get(key);
        if (obj instanceof Long) {
            objValueOf = obj;
        }
        return ((Number) objValueOf).longValue();
    }

    public final long[] getLongArray(String key) {
        key.getClass();
        final Object obj = this.values.get(key);
        if (!(obj instanceof Object[])) {
            return null;
        }
        try {
            int length = ((Object[]) obj).length;
            vd4 vd4Var = new vd4() { // from class: androidx.work.Data$getLongArray$$inlined$getTypedArray$1
                public final Long invoke(int i) {
                    Object obj2 = ((Object[]) obj)[i];
                    if (obj2 != null) {
                        return (Long) obj2;
                    }
                    l24.r("null cannot be cast to non-null type kotlin.Long");
                    return null;
                }

                @Override // defpackage.vd4
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    return invoke(((Number) obj2).intValue());
                }
            };
            long[] jArr = new long[length];
            for (int i = 0; i < length; i++) {
                jArr[i] = ((Number) vd4Var.invoke(Integer.valueOf(i))).longValue();
            }
            return jArr;
        } catch (ClassCastException unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String[] getNullableStringArray(String key) {
        key.getClass();
        final Object obj = this.values.get(key);
        if (!(obj instanceof Object[])) {
            return null;
        }
        try {
            int length = ((Object[]) obj).length;
            vd4 vd4Var = new vd4() { // from class: androidx.work.Data$getNullableStringArray$$inlined$getTypedArray$1
                @Override // defpackage.vd4
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    return invoke(((Number) obj2).intValue());
                }

                public final String invoke(int i) {
                    return (String) ((Object[]) obj)[i];
                }
            };
            String[] strArr = new String[length];
            for (int i = 0; i < length; i++) {
                strArr[i] = vd4Var.invoke(Integer.valueOf(i));
            }
            return strArr;
        } catch (ClassCastException unused) {
            return null;
        }
    }

    public final String getString(String key) {
        key.getClass();
        Object obj = this.values.get(key);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @z03
    public final String[] getStringArray(String key) {
        key.getClass();
        final Object obj = this.values.get(key);
        if (!(obj instanceof Object[])) {
            return null;
        }
        try {
            int length = ((Object[]) obj).length;
            vd4 vd4Var = new vd4() { // from class: androidx.work.Data$getStringArray$$inlined$getTypedArray$1
                public final String invoke(int i) {
                    Object obj2 = ((Object[]) obj)[i];
                    if (obj2 != null) {
                        return (String) obj2;
                    }
                    l24.r("null cannot be cast to non-null type kotlin.String");
                    return null;
                }

                @Override // defpackage.vd4
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    return invoke(((Number) obj2).intValue());
                }
            };
            String[] strArr = new String[length];
            for (int i = 0; i < length; i++) {
                strArr[i] = vd4Var.invoke(Integer.valueOf(i));
            }
            return strArr;
        } catch (ClassCastException unused) {
            return null;
        }
    }

    public final <T> boolean hasKey$work_runtime(String key) {
        key.getClass();
        vc5.a0();
        throw null;
    }

    public final <T> boolean hasKeyWithValueOfType(String key, Class<T> klass) {
        key.getClass();
        klass.getClass();
        Object obj = this.values.get(key);
        return obj != null && klass.isAssignableFrom(obj.getClass());
    }

    public int hashCode() {
        int iHashCode = 0;
        for (Map.Entry<String, Object> entry : this.values.entrySet()) {
            Object value = entry.getValue();
            iHashCode += value instanceof Object[] ? Objects.hashCode(entry.getKey()) ^ Arrays.deepHashCode((Object[]) value) : entry.hashCode();
        }
        return iHashCode * 31;
    }

    public final int size() {
        return this.values.size();
    }

    public final byte[] toByteArray() {
        return INSTANCE.toByteArrayInternalV1(this);
    }

    public String toString() {
        return rz1.o(new StringBuilder("Data {"), e02.z0(this.values.entrySet(), null, null, null, new jf2(TYPE_FLOAT_ARRAY), 31), "}");
    }

    /* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0005H\u0007J\u0010\u0010 \u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0005H\u0007J\u0010\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u001eH\u0007R\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00078\u0006X\u0087T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001bX\u0082T¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Landroidx/work/Data$Companion;", "", "<init>", "()V", "EMPTY", "Landroidx/work/Data;", "MAX_DATA_BYTES", "", "TYPE_NULL", "", "TYPE_BOOLEAN", "TYPE_BYTE", "TYPE_INTEGER", "TYPE_LONG", "TYPE_FLOAT", "TYPE_DOUBLE", "TYPE_STRING", "TYPE_BOOLEAN_ARRAY", "TYPE_BYTE_ARRAY", "TYPE_INTEGER_ARRAY", "TYPE_LONG_ARRAY", "TYPE_FLOAT_ARRAY", "TYPE_DOUBLE_ARRAY", "TYPE_STRING_ARRAY", "NULL_STRING_V1", "", "STREAM_MAGIC", "", "STREAM_VERSION", "toByteArrayInternalV0", "", "data", "toByteArrayInternalV1", "fromByteArray", "bytes", "work-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(fu2 fu2Var) {
            this();
        }

        private static final boolean fromByteArray$isObjectStream(ByteArrayInputStream byteArrayInputStream) throws IOException {
            byte[] bArr = new byte[2];
            byteArrayInputStream.read(bArr);
            boolean z = false;
            if (bArr[0] == -84 && bArr[1] == -19) {
                z = true;
            }
            byteArrayInputStream.reset();
            return z;
        }

        private static final void fromByteArray$readHeader(DataInputStream dataInputStream) throws IOException {
            short s = dataInputStream.readShort();
            if (s != -21521) {
                rj6.l(dl4.g(s, "Magic number doesn't match: "));
                return;
            }
            short s2 = dataInputStream.readShort();
            if (s2 == 1) {
                return;
            }
            rj6.l(dl4.g(s2, "Unsupported version number: "));
        }

        private static final Object fromByteArray$readValue(DataInputStream dataInputStream, byte b) throws IOException {
            if (b == 0) {
                return null;
            }
            if (b == 1) {
                return Boolean.valueOf(dataInputStream.readBoolean());
            }
            if (b == 2) {
                return Byte.valueOf(dataInputStream.readByte());
            }
            if (b == 3) {
                return Integer.valueOf(dataInputStream.readInt());
            }
            if (b == 4) {
                return Long.valueOf(dataInputStream.readLong());
            }
            if (b == 5) {
                return Float.valueOf(dataInputStream.readFloat());
            }
            if (b == 6) {
                return Double.valueOf(dataInputStream.readDouble());
            }
            if (b == 7) {
                return dataInputStream.readUTF();
            }
            int i = 0;
            if (b == 8) {
                int i2 = dataInputStream.readInt();
                Boolean[] boolArr = new Boolean[i2];
                while (i < i2) {
                    boolArr[i] = Boolean.valueOf(dataInputStream.readBoolean());
                    i++;
                }
                return boolArr;
            }
            if (b == 9) {
                int i3 = dataInputStream.readInt();
                Byte[] bArr = new Byte[i3];
                while (i < i3) {
                    bArr[i] = Byte.valueOf(dataInputStream.readByte());
                    i++;
                }
                return bArr;
            }
            if (b == 10) {
                int i4 = dataInputStream.readInt();
                Integer[] numArr = new Integer[i4];
                while (i < i4) {
                    numArr[i] = Integer.valueOf(dataInputStream.readInt());
                    i++;
                }
                return numArr;
            }
            if (b == 11) {
                int i5 = dataInputStream.readInt();
                Long[] lArr = new Long[i5];
                while (i < i5) {
                    lArr[i] = Long.valueOf(dataInputStream.readLong());
                    i++;
                }
                return lArr;
            }
            if (b == 12) {
                int i6 = dataInputStream.readInt();
                Float[] fArr = new Float[i6];
                while (i < i6) {
                    fArr[i] = Float.valueOf(dataInputStream.readFloat());
                    i++;
                }
                return fArr;
            }
            if (b == 13) {
                int i7 = dataInputStream.readInt();
                Double[] dArr = new Double[i7];
                while (i < i7) {
                    dArr[i] = Double.valueOf(dataInputStream.readDouble());
                    i++;
                }
                return dArr;
            }
            if (b != 14) {
                fi3.n(dl4.g(b, "Unsupported type "));
                return null;
            }
            int i8 = dataInputStream.readInt();
            String[] strArr = new String[i8];
            while (i < i8) {
                String utf = dataInputStream.readUTF();
                if (vc5.c(utf, Data.NULL_STRING_V1)) {
                    utf = null;
                }
                strArr[i] = utf;
                i++;
            }
            return strArr;
        }

        private static final void toByteArrayInternalV1$writeArray(DataOutputStream dataOutputStream, Object[] objArr) throws IOException {
            int i;
            Class<?> cls = objArr.getClass();
            qq8 qq8Var = pq8.a;
            ql5 ql5VarB = qq8Var.b(cls);
            if (ql5VarB.equals(qq8Var.b(Boolean[].class))) {
                i = 8;
            } else if (ql5VarB.equals(qq8Var.b(Byte[].class))) {
                i = 9;
            } else if (ql5VarB.equals(qq8Var.b(Integer[].class))) {
                i = 10;
            } else if (ql5VarB.equals(qq8Var.b(Long[].class))) {
                i = 11;
            } else if (ql5VarB.equals(qq8Var.b(Float[].class))) {
                i = 12;
            } else if (ql5VarB.equals(qq8Var.b(Double[].class))) {
                i = 13;
            } else {
                if (!ql5VarB.equals(qq8Var.b(String[].class))) {
                    fi3.j(ll7.n("Unsupported value type ", qq8Var.b(objArr.getClass()).d()));
                    return;
                }
                i = 14;
            }
            dataOutputStream.writeByte(i);
            dataOutputStream.writeInt(objArr.length);
            for (Object obj : objArr) {
                if (i == 8) {
                    Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                    dataOutputStream.writeBoolean(bool != null ? bool.booleanValue() : false);
                } else if (i == 9) {
                    Byte b = obj instanceof Byte ? (Byte) obj : null;
                    dataOutputStream.writeByte(b != null ? b.byteValue() : (byte) 0);
                } else if (i == 10) {
                    Integer num = obj instanceof Integer ? (Integer) obj : null;
                    dataOutputStream.writeInt(num != null ? num.intValue() : 0);
                } else if (i == 11) {
                    Long l = obj instanceof Long ? (Long) obj : null;
                    dataOutputStream.writeLong(l != null ? l.longValue() : 0L);
                } else if (i == 12) {
                    Float f = obj instanceof Float ? (Float) obj : null;
                    dataOutputStream.writeFloat(f != null ? f.floatValue() : 0.0f);
                } else if (i == 13) {
                    Double d = obj instanceof Double ? (Double) obj : null;
                    dataOutputStream.writeDouble(d != null ? d.doubleValue() : 0.0d);
                } else if (i == 14) {
                    String str = obj instanceof String ? (String) obj : null;
                    if (str == null) {
                        str = Data.NULL_STRING_V1;
                    }
                    dataOutputStream.writeUTF(str);
                }
            }
        }

        private static final void toByteArrayInternalV1$writeEntry(DataOutputStream dataOutputStream, String str, Object obj) throws IOException {
            if (obj == null) {
                dataOutputStream.writeByte(0);
            } else if (obj instanceof Boolean) {
                dataOutputStream.writeByte(1);
                dataOutputStream.writeBoolean(((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                dataOutputStream.writeByte(2);
                dataOutputStream.writeByte(((Number) obj).byteValue());
            } else if (obj instanceof Integer) {
                dataOutputStream.writeByte(3);
                dataOutputStream.writeInt(((Number) obj).intValue());
            } else if (obj instanceof Long) {
                dataOutputStream.writeByte(4);
                dataOutputStream.writeLong(((Number) obj).longValue());
            } else if (obj instanceof Float) {
                dataOutputStream.writeByte(5);
                dataOutputStream.writeFloat(((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                dataOutputStream.writeByte(6);
                dataOutputStream.writeDouble(((Number) obj).doubleValue());
            } else if (obj instanceof String) {
                dataOutputStream.writeByte(7);
                dataOutputStream.writeUTF((String) obj);
            } else {
                if (!(obj instanceof Object[])) {
                    fi3.j(ll7.n("Unsupported value type ", pq8.a.b(obj.getClass()).m()));
                    return;
                }
                toByteArrayInternalV1$writeArray(dataOutputStream, (Object[]) obj);
            }
            dataOutputStream.writeUTF(str);
        }

        private static final void toByteArrayInternalV1$writeHeader(DataOutputStream dataOutputStream) throws IOException {
            dataOutputStream.writeShort(-21521);
            dataOutputStream.writeShort(1);
        }

        public final Data fromByteArray(byte[] bytes) {
            bytes.getClass();
            if (bytes.length > 10240) {
                fi3.n("Data cannot occupy more than 10240 bytes when serialized");
                return null;
            }
            if (bytes.length == 0) {
                return Data.EMPTY;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
                int i = 0;
                if (fromByteArray$isObjectStream(byteArrayInputStream)) {
                    ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                    try {
                        int i2 = objectInputStream.readInt();
                        while (i < i2) {
                            linkedHashMap.put(objectInputStream.readUTF(), objectInputStream.readObject());
                            i++;
                        }
                        objectInputStream.close();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            hib.l(objectInputStream, th);
                            throw th2;
                        }
                    }
                } else {
                    DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
                    try {
                        fromByteArray$readHeader(dataInputStream);
                        int i3 = dataInputStream.readInt();
                        while (i < i3) {
                            linkedHashMap.put(dataInputStream.readUTF(), fromByteArray$readValue(dataInputStream, dataInputStream.readByte()));
                            i++;
                        }
                        dataInputStream.close();
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            hib.l(dataInputStream, th3);
                            throw th4;
                        }
                    }
                }
            } catch (IOException e) {
                Logger.get().error(Data_Kt.TAG, "Error in Data#fromByteArray: ", e);
            } catch (ClassNotFoundException e2) {
                Logger.get().error(Data_Kt.TAG, "Error in Data#fromByteArray: ", e2);
            }
            return new Data(linkedHashMap);
        }

        @z03
        public final byte[] toByteArrayInternalV0(Data data) {
            data.getClass();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                    try {
                        objectOutputStream.writeInt(data.size());
                        for (Map.Entry entry : data.values.entrySet()) {
                            String str = (String) entry.getKey();
                            Object value = entry.getValue();
                            objectOutputStream.writeUTF(str);
                            objectOutputStream.writeObject(value);
                        }
                        objectOutputStream.close();
                        byteArrayOutputStream.close();
                        if (byteArrayOutputStream.size() > 10240) {
                            throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArray.getClass();
                        return byteArray;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            hib.l(objectOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        hib.l(byteArrayOutputStream, th3);
                        throw th4;
                    }
                }
            } catch (IOException e) {
                Logger.get().error(Data_Kt.TAG, "Error in Data#toByteArray: ", e);
                return new byte[0];
            }
        }

        public final byte[] toByteArrayInternalV1(Data data) {
            data.getClass();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                try {
                    toByteArrayInternalV1$writeHeader(dataOutputStream);
                    dataOutputStream.writeInt(data.size());
                    for (Map.Entry entry : data.values.entrySet()) {
                        toByteArrayInternalV1$writeEntry(dataOutputStream, (String) entry.getKey(), entry.getValue());
                    }
                    dataOutputStream.flush();
                    if (dataOutputStream.size() > 10240) {
                        throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    dataOutputStream.close();
                    byteArray.getClass();
                    return byteArray;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        hib.l(dataOutputStream, th);
                        throw th2;
                    }
                }
            } catch (IOException e) {
                Logger.get().error(Data_Kt.TAG, "Error in Data#toByteArray: ", e);
                return new byte[0];
            }
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: androidx.work.Data$getTypedArray$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements vd4 {
        final /* synthetic */ Object $value;

        public AnonymousClass1(Object obj) {
            this.$value = obj;
        }

        public final T invoke(int i) {
            Object obj = ((Object[]) this.$value)[i];
            vc5.a0();
            throw null;
        }

        @Override // defpackage.vd4
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }
    }

    public Data(Map<String, ?> map) {
        map.getClass();
        this.values = new HashMap(map);
    }

    /* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
    @Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0018\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0013\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0002J\u0016\u0010\n\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0013J\u0016\u0010\u0014\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0015J\u0016\u0010\u0016\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0017J\u0016\u0010\u0018\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0019J\u0016\u0010\u001a\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u001bJ\u0016\u0010\u001c\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u001dJ\u0016\u0010\u001e\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u001fJ\u0016\u0010 \u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020!J\u0018\u0010\"\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0006J#\u0010#\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00062\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060$¢\u0006\u0002\u0010%J\u000e\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(J\u001c\u0010&\u001a\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010)J\u001a\u0010*\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0007J\u0006\u0010+\u001a\u00020(R\u001c\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Landroidx/work/Data$Builder;", "", "<init>", "()V", "values", "", "", "putDirect", "key", "value", "putBoolean", "", "putBooleanArray", "", "putByte", "", "putByteArray", "", "putInt", "", "putIntArray", "", "putLong", "", "putLongArray", "", "putFloat", "", "putFloatArray", "", "putDouble", "", "putDoubleArray", "", "putString", "putStringArray", "", "(Ljava/lang/String;[Ljava/lang/String;)Landroidx/work/Data$Builder;", "putAll", "data", "Landroidx/work/Data;", "", "put", "build", "work-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Builder {
        private final Map<String, Object> values = new LinkedHashMap();

        private final Builder putDirect(String key, Object value) {
            this.values.put(key, value);
            return this;
        }

        public final Data build() {
            Data data = new Data((Map<String, ?>) this.values);
            Data.INSTANCE.toByteArrayInternalV1(data);
            return data;
        }

        public final Builder put(String key, Object value) {
            key.getClass();
            Map<String, Object> map = this.values;
            if (value == null) {
                value = null;
            } else {
                Class<?> cls = value.getClass();
                qq8 qq8Var = pq8.a;
                ql5 ql5VarB = qq8Var.b(cls);
                if (!ql5VarB.equals(qq8Var.b(Boolean.TYPE)) && !ql5VarB.equals(qq8Var.b(Byte.TYPE)) && !ql5VarB.equals(qq8Var.b(Integer.TYPE)) && !ql5VarB.equals(qq8Var.b(Long.TYPE)) && !ql5VarB.equals(qq8Var.b(Float.TYPE)) && !ql5VarB.equals(qq8Var.b(Double.TYPE)) && !ql5VarB.equals(qq8Var.b(String.class)) && !ql5VarB.equals(qq8Var.b(Boolean[].class)) && !ql5VarB.equals(qq8Var.b(Byte[].class)) && !ql5VarB.equals(qq8Var.b(Integer[].class)) && !ql5VarB.equals(qq8Var.b(Long[].class)) && !ql5VarB.equals(qq8Var.b(Float[].class)) && !ql5VarB.equals(qq8Var.b(Double[].class)) && !ql5VarB.equals(qq8Var.b(String[].class))) {
                    if (ql5VarB.equals(qq8Var.b(boolean[].class))) {
                        value = Data_Kt.convertPrimitiveArray((boolean[]) value);
                    } else if (ql5VarB.equals(qq8Var.b(byte[].class))) {
                        value = Data_Kt.convertPrimitiveArray((byte[]) value);
                    } else if (ql5VarB.equals(qq8Var.b(int[].class))) {
                        value = Data_Kt.convertPrimitiveArray((int[]) value);
                    } else if (ql5VarB.equals(qq8Var.b(long[].class))) {
                        value = Data_Kt.convertPrimitiveArray((long[]) value);
                    } else if (ql5VarB.equals(qq8Var.b(float[].class))) {
                        value = Data_Kt.convertPrimitiveArray((float[]) value);
                    } else {
                        if (!ql5VarB.equals(qq8Var.b(double[].class))) {
                            z02.d("Key ", key, " has invalid type ", ql5VarB);
                            return null;
                        }
                        value = Data_Kt.convertPrimitiveArray((double[]) value);
                    }
                }
            }
            map.put(key, value);
            return this;
        }

        public final Builder putAll(Map<String, ? extends Object> values) {
            values.getClass();
            for (Map.Entry<String, ? extends Object> entry : values.entrySet()) {
                put(entry.getKey(), entry.getValue());
            }
            return this;
        }

        public final Builder putBoolean(String key, boolean value) {
            key.getClass();
            return putDirect(key, Boolean.valueOf(value));
        }

        public final Builder putBooleanArray(String key, boolean[] value) {
            key.getClass();
            value.getClass();
            this.values.put(key, Data_Kt.convertPrimitiveArray(value));
            return this;
        }

        public final Builder putByte(String key, byte value) {
            key.getClass();
            return putDirect(key, Byte.valueOf(value));
        }

        public final Builder putByteArray(String key, byte[] value) {
            key.getClass();
            value.getClass();
            this.values.put(key, Data_Kt.convertPrimitiveArray(value));
            return this;
        }

        public final Builder putDouble(String key, double value) {
            key.getClass();
            return putDirect(key, Double.valueOf(value));
        }

        public final Builder putDoubleArray(String key, double[] value) {
            key.getClass();
            value.getClass();
            this.values.put(key, Data_Kt.convertPrimitiveArray(value));
            return this;
        }

        public final Builder putFloat(String key, float value) {
            key.getClass();
            return putDirect(key, Float.valueOf(value));
        }

        public final Builder putFloatArray(String key, float[] value) {
            key.getClass();
            value.getClass();
            this.values.put(key, Data_Kt.convertPrimitiveArray(value));
            return this;
        }

        public final Builder putInt(String key, int value) {
            key.getClass();
            return putDirect(key, Integer.valueOf(value));
        }

        public final Builder putIntArray(String key, int[] value) {
            key.getClass();
            value.getClass();
            this.values.put(key, Data_Kt.convertPrimitiveArray(value));
            return this;
        }

        public final Builder putLong(String key, long value) {
            key.getClass();
            return putDirect(key, Long.valueOf(value));
        }

        public final Builder putLongArray(String key, long[] value) {
            key.getClass();
            value.getClass();
            this.values.put(key, Data_Kt.convertPrimitiveArray(value));
            return this;
        }

        public final Builder putString(String key, String value) {
            key.getClass();
            return putDirect(key, value);
        }

        public final Builder putStringArray(String key, String[] value) {
            key.getClass();
            value.getClass();
            return putDirect(key, value);
        }

        public final Builder putAll(Data data) {
            data.getClass();
            putAll(data.values);
            return this;
        }
    }
}
