package defpackage;

import com.darkdeveloper.kawaiianimes.db.AnimeEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class g80 implements u54 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ u54 E;
    public final /* synthetic */ a90 F;

    public /* synthetic */ g80(u54 u54Var, a90 a90Var, byte b) {
        this.D = b;
        this.E = u54Var;
        this.F = a90Var;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01db  */
    /* JADX WARN: Code duplicated, block: B:124:0x0248  */
    /* JADX WARN: Code duplicated, block: B:154:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:32:0x0094  */
    /* JADX WARN: Code duplicated, block: B:55:0x0101  */
    /* JADX WARN: Code duplicated, block: B:78:0x016e  */
    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    @Override // defpackage.u54
    public final Object emit(Object obj, mj2 mj2Var) {
        f80 f80Var;
        j80 j80Var;
        m80 m80Var;
        o80 o80Var;
        q80 q80Var;
        s80 s80Var;
        u80 u80Var;
        byte b = this.D;
        oab oabVar = oab.a;
        a90 a90Var = this.F;
        u54 u54Var = this.E;
        il2 il2Var = il2.D;
        switch (b) {
            case 0:
                if (mj2Var instanceof f80) {
                    f80Var = (f80) mj2Var;
                    int i = f80Var.E;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        f80Var.E = i - Integer.MIN_VALUE;
                    } else {
                        f80Var = new f80(this, mj2Var);
                    }
                } else {
                    f80Var = new f80(this, mj2Var);
                }
                Object objB = f80Var.D;
                int i2 = f80Var.E;
                if (i2 == 0) {
                    jy0.F(objB);
                    List list = (List) obj;
                    ArrayList arrayList = new ArrayList(f02.a0(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(rk3.G((AnimeEntity) it.next()));
                    }
                    f80Var.F = u54Var;
                    f80Var.E = 1;
                    int i3 = a90.c;
                    objB = a90Var.b(arrayList, f80Var);
                    if (objB != il2Var) {
                    }
                    return il2Var;
                }
                if (i2 != 1) {
                    if (i2 == 2) {
                        jy0.F(objB);
                        return oabVar;
                    }
                    fi3.n("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u54Var = f80Var.F;
                jy0.F(objB);
                f80Var.F = null;
                f80Var.E = 2;
                if (u54Var.emit(objB, f80Var) != il2Var) {
                    return oabVar;
                }
                return il2Var;
            case 1:
                if (mj2Var instanceof j80) {
                    j80Var = (j80) mj2Var;
                    int i4 = j80Var.E;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        j80Var.E = i4 - Integer.MIN_VALUE;
                    } else {
                        j80Var = new j80(this, mj2Var);
                    }
                } else {
                    j80Var = new j80(this, mj2Var);
                }
                Object objB2 = j80Var.D;
                int i5 = j80Var.E;
                if (i5 == 0) {
                    jy0.F(objB2);
                    List list2 = (List) obj;
                    ArrayList arrayList2 = new ArrayList(f02.a0(list2, 10));
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(rk3.G((AnimeEntity) it2.next()));
                    }
                    j80Var.F = u54Var;
                    j80Var.E = 1;
                    int i6 = a90.c;
                    objB2 = a90Var.b(arrayList2, j80Var);
                    if (objB2 != il2Var) {
                    }
                    return il2Var;
                }
                if (i5 != 1) {
                    if (i5 == 2) {
                        jy0.F(objB2);
                        return oabVar;
                    }
                    fi3.n("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u54Var = j80Var.F;
                jy0.F(objB2);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj2 : (Iterable) objB2) {
                    Integer num = new Integer(((n60) obj2).n);
                    Object arrayList3 = linkedHashMap.get(num);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        linkedHashMap.put(num, arrayList3);
                    }
                    ((List) arrayList3).add(obj2);
                }
                j80Var.F = null;
                j80Var.E = 2;
                if (u54Var.emit(linkedHashMap, j80Var) != il2Var) {
                    return oabVar;
                }
                return il2Var;
            case 2:
                if (mj2Var instanceof m80) {
                    m80Var = (m80) mj2Var;
                    int i7 = m80Var.E;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        m80Var.E = i7 - Integer.MIN_VALUE;
                    } else {
                        m80Var = new m80(this, mj2Var);
                    }
                } else {
                    m80Var = new m80(this, mj2Var);
                }
                Object objB3 = m80Var.D;
                int i8 = m80Var.E;
                if (i8 == 0) {
                    jy0.F(objB3);
                    List list3 = (List) obj;
                    ArrayList arrayList4 = new ArrayList(f02.a0(list3, 10));
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        arrayList4.add(rk3.G((AnimeEntity) it3.next()));
                    }
                    m80Var.F = u54Var;
                    m80Var.E = 1;
                    int i9 = a90.c;
                    objB3 = a90Var.b(arrayList4, m80Var);
                    if (objB3 != il2Var) {
                    }
                    return il2Var;
                }
                if (i8 != 1) {
                    if (i8 == 2) {
                        jy0.F(objB3);
                        return oabVar;
                    }
                    fi3.n("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u54Var = m80Var.F;
                jy0.F(objB3);
                m80Var.F = null;
                m80Var.E = 2;
                if (u54Var.emit(objB3, m80Var) != il2Var) {
                    return oabVar;
                }
                return il2Var;
            case 3:
                if (mj2Var instanceof o80) {
                    o80Var = (o80) mj2Var;
                    int i10 = o80Var.E;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        o80Var.E = i10 - Integer.MIN_VALUE;
                    } else {
                        o80Var = new o80(this, mj2Var);
                    }
                } else {
                    o80Var = new o80(this, mj2Var);
                }
                Object objB4 = o80Var.D;
                int i11 = o80Var.E;
                if (i11 == 0) {
                    jy0.F(objB4);
                    List list4 = (List) obj;
                    ArrayList arrayList5 = new ArrayList(f02.a0(list4, 10));
                    Iterator it4 = list4.iterator();
                    while (it4.hasNext()) {
                        arrayList5.add(rk3.G((AnimeEntity) it4.next()));
                    }
                    o80Var.F = u54Var;
                    o80Var.E = 1;
                    int i12 = a90.c;
                    objB4 = a90Var.b(arrayList5, o80Var);
                    if (objB4 != il2Var) {
                    }
                    return il2Var;
                }
                if (i11 != 1) {
                    if (i11 == 2) {
                        jy0.F(objB4);
                        return oabVar;
                    }
                    fi3.n("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u54Var = o80Var.F;
                jy0.F(objB4);
                o80Var.F = null;
                o80Var.E = 2;
                if (u54Var.emit(objB4, o80Var) != il2Var) {
                    return oabVar;
                }
                return il2Var;
            case 4:
                if (mj2Var instanceof q80) {
                    q80Var = (q80) mj2Var;
                    int i13 = q80Var.E;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        q80Var.E = i13 - Integer.MIN_VALUE;
                    } else {
                        q80Var = new q80(this, mj2Var);
                    }
                } else {
                    q80Var = new q80(this, mj2Var);
                }
                Object objB5 = q80Var.D;
                int i14 = q80Var.E;
                if (i14 == 0) {
                    jy0.F(objB5);
                    List list5 = (List) obj;
                    ArrayList arrayList6 = new ArrayList(f02.a0(list5, 10));
                    Iterator it5 = list5.iterator();
                    while (it5.hasNext()) {
                        arrayList6.add(rk3.G((AnimeEntity) it5.next()));
                    }
                    q80Var.F = u54Var;
                    q80Var.E = 1;
                    int i15 = a90.c;
                    objB5 = a90Var.b(arrayList6, q80Var);
                    if (objB5 != il2Var) {
                    }
                    return il2Var;
                }
                if (i14 != 1) {
                    if (i14 == 2) {
                        jy0.F(objB5);
                        return oabVar;
                    }
                    fi3.n("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u54Var = q80Var.F;
                jy0.F(objB5);
                q80Var.F = null;
                q80Var.E = 2;
                if (u54Var.emit(objB5, q80Var) != il2Var) {
                    return oabVar;
                }
                return il2Var;
            case 5:
                if (mj2Var instanceof s80) {
                    s80Var = (s80) mj2Var;
                    int i16 = s80Var.E;
                    if ((i16 & Integer.MIN_VALUE) != 0) {
                        s80Var.E = i16 - Integer.MIN_VALUE;
                    } else {
                        s80Var = new s80(this, mj2Var);
                    }
                } else {
                    s80Var = new s80(this, mj2Var);
                }
                Object objB6 = s80Var.D;
                int i17 = s80Var.E;
                if (i17 == 0) {
                    jy0.F(objB6);
                    List list6 = (List) obj;
                    ArrayList arrayList7 = new ArrayList(f02.a0(list6, 10));
                    Iterator it6 = list6.iterator();
                    while (it6.hasNext()) {
                        arrayList7.add(rk3.G((AnimeEntity) it6.next()));
                    }
                    s80Var.F = u54Var;
                    s80Var.E = 1;
                    int i18 = a90.c;
                    objB6 = a90Var.b(arrayList7, s80Var);
                    if (objB6 != il2Var) {
                    }
                    return il2Var;
                }
                if (i17 != 1) {
                    if (i17 == 2) {
                        jy0.F(objB6);
                        return oabVar;
                    }
                    fi3.n("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u54Var = s80Var.F;
                jy0.F(objB6);
                s80Var.F = null;
                s80Var.E = 2;
                if (u54Var.emit(objB6, s80Var) != il2Var) {
                    return oabVar;
                }
                return il2Var;
            default:
                if (mj2Var instanceof u80) {
                    u80Var = (u80) mj2Var;
                    int i19 = u80Var.E;
                    if ((i19 & Integer.MIN_VALUE) != 0) {
                        u80Var.E = i19 - Integer.MIN_VALUE;
                    } else {
                        u80Var = new u80(this, mj2Var);
                    }
                } else {
                    u80Var = new u80(this, mj2Var);
                }
                Object objB7 = u80Var.D;
                int i20 = u80Var.E;
                if (i20 == 0) {
                    jy0.F(objB7);
                    List list7 = (List) obj;
                    ArrayList arrayList8 = new ArrayList(f02.a0(list7, 10));
                    Iterator it7 = list7.iterator();
                    while (it7.hasNext()) {
                        arrayList8.add(rk3.G((AnimeEntity) it7.next()));
                    }
                    u80Var.F = u54Var;
                    u80Var.E = 1;
                    int i21 = a90.c;
                    objB7 = a90Var.b(arrayList8, u80Var);
                    if (objB7 != il2Var) {
                    }
                    return il2Var;
                }
                if (i20 != 1) {
                    if (i20 == 2) {
                        jy0.F(objB7);
                        return oabVar;
                    }
                    fi3.n("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u54Var = u80Var.F;
                jy0.F(objB7);
                u80Var.F = null;
                u80Var.E = 2;
                if (u54Var.emit(objB7, u80Var) != il2Var) {
                    return oabVar;
                }
                return il2Var;
        }
    }
}
