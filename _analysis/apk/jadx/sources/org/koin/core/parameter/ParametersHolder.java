package org.koin.core.parameter;

import defpackage.e02;
import defpackage.fu2;
import defpackage.oh0;
import defpackage.ql5;
import defpackage.rl5;
import defpackage.vc5;
import defpackage.vec;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010 \n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B%\u0012\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\u0006\u0010\n\u001a\u00020\t2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\u00028\u0000\"\u0006\b\u0000\u0010\b\u0018\u0001H\u0086\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0011\u001a\u00028\u0000\"\u0006\b\u0000\u0010\b\u0018\u0001H\u0086\n¢\u0006\u0004\b\u0011\u0010\u0010J\u0018\u0010\u0012\u001a\u00028\u0000\"\u0006\b\u0000\u0010\b\u0018\u0001H\u0086\n¢\u0006\u0004\b\u0012\u0010\u0010J\u0018\u0010\u0013\u001a\u00028\u0000\"\u0006\b\u0000\u0010\b\u0018\u0001H\u0086\n¢\u0006\u0004\b\u0013\u0010\u0010J\u0018\u0010\u0014\u001a\u00028\u0000\"\u0006\b\u0000\u0010\b\u0018\u0001H\u0086\n¢\u0006\u0004\b\u0014\u0010\u0010J\u001e\u0010\u0015\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\u0006\u0010\n\u001a\u00020\tH\u0086\u0002¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0019\u001a\u00020\u0018\"\u0004\b\u0000\u0010\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00028\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010\u001eJ\u001d\u0010\"\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\u0001¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u0001¢\u0006\u0004\b$\u0010%J\u001c\u0010\u0015\u001a\u00028\u0000\"\n\b\u0000\u0010\b\u0018\u0001*\u00020\u0001H\u0086\b¢\u0006\u0004\b\u0015\u0010\u0010J\u001e\u0010&\u001a\u0004\u0018\u00018\u0000\"\n\b\u0000\u0010\b\u0018\u0001*\u00020\u0001H\u0086\b¢\u0006\u0004\b&\u0010\u0010J#\u0010&\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\b2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0018H\u0001¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u001a\u0010.\u001a\u00020\u00042\b\u0010-\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\tH\u0016¢\u0006\u0004\b0\u0010\u001cJ#\u00101\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\b2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0002¢\u0006\u0004\b1\u0010'J#\u00102\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\b2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0002¢\u0006\u0004\b2\u0010'R(\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0003\u00103\u0012\u0004\b6\u0010)\u001a\u0004\b4\u00105R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00107\u001a\u0004\b8\u00109R\"\u0010 \u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010:\u001a\u0004\b;\u0010\u001c\"\u0004\b<\u0010=R\u0019\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010>8F¢\u0006\u0006\u001a\u0004\b?\u00105¨\u0006A"}, d2 = {"Lorg/koin/core/parameter/ParametersHolder;", "", "", "_values", "", "useIndexedValues", "<init>", "(Ljava/util/List;Ljava/lang/Boolean;)V", "T", "", "i", "Lql5;", "clazz", "elementAt", "(ILql5;)Ljava/lang/Object;", "component1", "()Ljava/lang/Object;", "component2", "component3", "component4", "component5", "get", "(I)Ljava/lang/Object;", "t", "Loab;", "set", "(ILjava/lang/Object;)V", "size", "()I", "isEmpty", "()Z", "isNotEmpty", "index", "value", "insert", "(ILjava/lang/Object;)Lorg/koin/core/parameter/ParametersHolder;", "add", "(Ljava/lang/Object;)Lorg/koin/core/parameter/ParametersHolder;", "getOrNull", "(Lql5;)Ljava/lang/Object;", "increaseIndex", "()V", "", "toString", "()Ljava/lang/String;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "getFirstValue", "getIndexedValue", "Ljava/util/List;", "get_values", "()Ljava/util/List;", "get_values$annotations", "Ljava/lang/Boolean;", "getUseIndexedValues", "()Ljava/lang/Boolean;", "I", "getIndex", "setIndex", "(I)V", "", "getValues", "values", "koin-core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ParametersHolder {
    private final List<Object> _values;
    private int index;
    private final Boolean useIndexedValues;

    public /* synthetic */ ParametersHolder(List list, Boolean bool, int i, fu2 fu2Var) {
        this((i & 1) != 0 ? new ArrayList() : list, (i & 2) != 0 ? null : bool);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:11:0x001c A[RETURN] */
    private final <T> T getFirstValue(ql5 clazz) {
        for (T t : this._values) {
            if (clazz.x(t)) {
                if (t == null) {
                    return null;
                }
                return t;
            }
        }
        t = null;
        if (t == null) {
            return null;
        }
        return t;
    }

    private final <T> T getIndexedValue(ql5 clazz) {
        Object obj = this._values.get(this.index);
        T t = null;
        if (!clazz.x(obj)) {
            obj = null;
        }
        if (obj != null) {
            t = (T) obj;
        }
        if (t != null) {
            increaseIndex();
        }
        return t;
    }

    public final ParametersHolder add(Object value) {
        value.getClass();
        this._values.add(value);
        return this;
    }

    public final <T> T component1() {
        vc5.a0();
        throw null;
    }

    public final <T> T component2() {
        vc5.a0();
        throw null;
    }

    public final <T> T component3() {
        vc5.a0();
        throw null;
    }

    public final <T> T component4() {
        vc5.a0();
        throw null;
    }

    public final <T> T component5() {
        vc5.a0();
        throw null;
    }

    public <T> T elementAt(int i, ql5 clazz) throws oh0 {
        clazz.getClass();
        if (i < this._values.size()) {
            return (T) this._values.get(i);
        }
        StringBuilder sb = new StringBuilder("Can't get injected parameter #");
        sb.append(i);
        sb.append(" from ");
        sb.append(this);
        String strA = rl5.a(clazz);
        sb.append(" for type '");
        sb.append(strA);
        sb.append('\'');
        throw new oh0(sb.toString(), (byte) 14);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParametersHolder)) {
            return false;
        }
        ParametersHolder parametersHolder = (ParametersHolder) other;
        return vc5.c(getValues(), parametersHolder.getValues()) && vc5.c(this.useIndexedValues, parametersHolder.useIndexedValues);
    }

    public final <T> T get(int i) {
        return (T) this._values.get(i);
    }

    public final int getIndex() {
        return this.index;
    }

    public <T> T getOrNull(ql5 clazz) {
        clazz.getClass();
        if (this._values.isEmpty()) {
            return null;
        }
        Boolean bool = this.useIndexedValues;
        if (bool != null) {
            return bool.equals(Boolean.TRUE) ? (T) getIndexedValue(clazz) : (T) getFirstValue(clazz);
        }
        T t = (T) getIndexedValue(clazz);
        return t == null ? (T) getFirstValue(clazz) : t;
    }

    public final Boolean getUseIndexedValues() {
        return this.useIndexedValues;
    }

    public final List<Object> getValues() {
        return this._values;
    }

    public final List<Object> get_values() {
        return this._values;
    }

    public int hashCode() {
        int iHashCode = getValues().hashCode() * 31;
        Boolean bool = this.useIndexedValues;
        return iHashCode + (bool != null ? Boolean.hashCode(bool.booleanValue()) : 0);
    }

    public final void increaseIndex() {
        if (this.index < vec.A(this._values)) {
            this.index++;
        }
    }

    public final ParametersHolder insert(int index, Object value) {
        value.getClass();
        this._values.add(index, value);
        return this;
    }

    public final boolean isEmpty() {
        return this._values.isEmpty();
    }

    public final boolean isNotEmpty() {
        return !this._values.isEmpty();
    }

    public final <T> void set(int i, T t) {
        List<Object> list = this._values;
        t.getClass();
        list.set(i, t);
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    public final int size() {
        return this._values.size();
    }

    public String toString() {
        return "DefinitionParameters" + e02.a1(this._values);
    }

    public final <T> T get() {
        vc5.a0();
        throw null;
    }

    public ParametersHolder(List<Object> list, Boolean bool) {
        list.getClass();
        this._values = list;
        this.useIndexedValues = bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ParametersHolder() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ void get_values$annotations() {
    }

    public final <T> T getOrNull() {
        vc5.a0();
        throw null;
    }
}
