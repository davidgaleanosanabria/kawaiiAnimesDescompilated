package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class pl6 extends ql6 {
    public static Object S0(Object obj, Map map) {
        map.getClass();
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    public static HashMap T0(no7... no7VarArr) {
        HashMap map = new HashMap(ql6.p0(no7VarArr.length));
        Z0(map, no7VarArr);
        return map;
    }

    public static Map U0(no7... no7VarArr) {
        if (no7VarArr.length <= 0) {
            return km3.D;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ql6.p0(no7VarArr.length));
        Z0(linkedHashMap, no7VarArr);
        return linkedHashMap;
    }

    public static LinkedHashMap V0(no7... no7VarArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(ql6.p0(no7VarArr.length));
        Z0(linkedHashMap, no7VarArr);
        return linkedHashMap;
    }

    public static final Map W0(LinkedHashMap linkedHashMap) {
        int size = linkedHashMap.size();
        if (size == 0) {
            return km3.D;
        }
        if (size != 1) {
            return linkedHashMap;
        }
        Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    public static LinkedHashMap X0(Map map, Map map2) {
        map.getClass();
        map2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    public static Map Y0(Map map, no7 no7Var) {
        Object obj = no7Var.E;
        Object obj2 = no7Var.D;
        map.getClass();
        if (map.isEmpty()) {
            Map mapSingletonMap = Collections.singletonMap(obj2, obj);
            mapSingletonMap.getClass();
            return mapSingletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(obj2, obj);
        return linkedHashMap;
    }

    public static final void Z0(HashMap map, no7[] no7VarArr) {
        for (no7 no7Var : no7VarArr) {
            map.put(no7Var.D, no7Var.E);
        }
    }

    public static List a1(Map map) {
        if (map.size() != 0) {
            Iterator it = map.entrySet().iterator();
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!it.hasNext()) {
                    return vec.G(new no7(entry.getKey(), entry.getValue()));
                }
                ArrayList arrayList = new ArrayList(map.size());
                arrayList.add(new no7(entry.getKey(), entry.getValue()));
                do {
                    Map.Entry entry2 = (Map.Entry) it.next();
                    arrayList.add(new no7(entry2.getKey(), entry2.getValue()));
                } while (it.hasNext());
                return arrayList;
            }
        }
        return im3.D;
    }

    public static Map b1(List list) {
        list.getClass();
        int size = list.size();
        if (size == 0) {
            return km3.D;
        }
        if (size == 1) {
            no7 no7Var = (no7) list.get(0);
            no7Var.getClass();
            Map mapSingletonMap = Collections.singletonMap(no7Var.D, no7Var.E);
            mapSingletonMap.getClass();
            return mapSingletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ql6.p0(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            no7 no7Var2 = (no7) it.next();
            linkedHashMap.put(no7Var2.D, no7Var2.E);
        }
        return linkedHashMap;
    }

    public static Map c1(Map map) {
        map.getClass();
        int size = map.size();
        if (size == 0) {
            return km3.D;
        }
        if (size != 1) {
            return new LinkedHashMap(map);
        }
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }
}
