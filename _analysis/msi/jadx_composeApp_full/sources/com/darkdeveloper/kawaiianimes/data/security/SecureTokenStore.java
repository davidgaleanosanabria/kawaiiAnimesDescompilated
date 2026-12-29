package com.darkdeveloper.kawaiianimes.data.security;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: SecureTokenStore.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/SecureTokenStore.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005H¦@¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\bJ\u001e\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\rJ\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0016\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/security/SecureTokenStore;", "", "saveToken", "", "token", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getToken", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearToken", "saveSecret", "key", "value", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSecret", "clearSecret", "KawaiiAnimesKMP:composeApp"})
public interface SecureTokenStore {
    Object saveToken$176a1fff(String str, Continuation<? super Unit> continuation);

    Object getToken(Continuation<? super String> continuation);

    Object clearToken(Continuation<? super Unit> continuation);

    Object saveSecret(String str, String str2, Continuation<? super Unit> continuation);

    Object getSecret$176a1fff(String str, Continuation<? super String> continuation);

    Object clearSecret$176a1fff(String str, Continuation<? super Unit> continuation);
}
