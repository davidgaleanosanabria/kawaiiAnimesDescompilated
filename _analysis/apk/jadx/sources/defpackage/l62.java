package defpackage;

import android.os.Bundle;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class l62 extends dh4 {
    public final zm6 a;
    public final yab b;

    public l62(zm6 zm6Var, yab yabVar) {
        yabVar.getClass();
        this.a = zm6Var;
        this.b = yabVar;
    }

    @Override // defpackage.dh4
    public final Class a() {
        return Class.forName("com.applovin.communicator.AppLovinCommunicatorSubscriber");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        obj.getClass();
        method.getClass();
        String name = method.getName();
        if (name != null) {
            boolean z = false;
            switch (name.hashCode()) {
                case -1776922004:
                    if (name.equals("toString")) {
                        return "CommunicatorSubscriber(ilrd_observer)";
                    }
                    break;
                case -1437096151:
                    if (name.equals("onMessageReceived") && objArr != null && objArr.length != 0) {
                        Object obj2 = objArr[0];
                        try {
                            Class<?> cls = Class.forName("com.applovin.communicator.AppLovinCommunicatorMessage");
                            Object objInvoke = cls.getMethod("getTopic", null).invoke(obj2, null);
                            if ("max_revenue_events".equals(objInvoke instanceof String ? (String) objInvoke : null)) {
                                Object objInvoke2 = cls.getMethod("getMessageData", null).invoke(obj2, null);
                                if (objInvoke2 instanceof Bundle) {
                                    this.a.a((Bundle) objInvoke2);
                                }
                            }
                        } catch (Exception unused) {
                            yab yabVar = this.b;
                            yabVar.getClass();
                            yabVar.a(2);
                        }
                    }
                    break;
                case -1295482945:
                    if (name.equals("equals")) {
                        if (objArr != null && objArr.length == 1 && obj == objArr[0]) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    }
                    break;
                case 147696667:
                    if (name.equals("hashCode")) {
                        return Integer.valueOf(System.identityHashCode(obj));
                    }
                    break;
                case 1974057286:
                    if (name.equals("getCommunicatorId")) {
                        return "ilrd_observer";
                    }
                    break;
            }
        }
        return null;
    }
}
