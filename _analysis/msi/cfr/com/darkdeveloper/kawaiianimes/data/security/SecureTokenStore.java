/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 */
package com.darkdeveloper.kawaiianimes.data.security;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u00a6@\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\bJ\u001e\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\rJ\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0010\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/security/SecureTokenStore;", "", "saveToken", "", "token", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getToken", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearToken", "saveSecret", "key", "value", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSecret", "clearSecret", "KawaiiAnimesKMP:composeApp"})
public interface SecureTokenStore {
    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public Object saveToken$176a1fff(String var1, ContinuationImpl var2);

    public Object getToken(Continuation<? super String> var1);

    public Object clearToken(Continuation<? super Unit> var1);

    public Object saveSecret(String var1, String var2, Continuation<? super Unit> var3);

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public Object getSecret$176a1fff(String var1, ContinuationImpl var2);

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public Object clearSecret$176a1fff(String var1, ContinuationImpl var2);
}

