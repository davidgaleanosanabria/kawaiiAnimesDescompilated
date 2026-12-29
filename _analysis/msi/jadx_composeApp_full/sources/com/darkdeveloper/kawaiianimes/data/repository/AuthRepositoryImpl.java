package com.darkdeveloper.kawaiianimes.data.repository;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKeys;
import androidx.datastore.preferences.core.PreferencesKt;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.mappers.DtoMappersKt;
import com.darkdeveloper.kawaiianimes.data.remote.api.ApiErrorPolicyKt;
import com.darkdeveloper.kawaiianimes.data.remote.api.ApiException;
import com.darkdeveloper.kawaiianimes.data.remote.api.InvalidTokenException;
import com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService;
import com.darkdeveloper.kawaiianimes.data.remote.api.SessionRejections;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiPremiumSessionDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.AuthResponseDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.PointsResponseDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.PremiumEntitlementResponseDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.UserDto;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementClaims;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementVerifier;
import com.darkdeveloper.kawaiianimes.data.security.PremiumTimeReference;
import com.darkdeveloper.kawaiianimes.data.security.PremiumTimeReferenceKt;
import com.darkdeveloper.kawaiianimes.data.security.SecureTokenStore;
import com.darkdeveloper.kawaiianimes.di.ApplicationScope;
import com.darkdeveloper.kawaiianimes.domain.model.AuthState;
import com.darkdeveloper.kawaiianimes.domain.model.PointsStatus;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumDevice;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumSessionStatus;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance;
import com.darkdeveloper.kawaiianimes.domain.model.RemoteProfileFrameIdsKt;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository;
import com.darkdeveloper.kawaiianimes.utils.AvatarStorage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: AuthRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 ´\u00012\u00020\u0001:\u0006²\u0001³\u0001´\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001fH\u0016J\u0010\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u001fH\u0016J\u000e\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u001fH\u0016J&\u0010.\u001a\b\u0012\u0004\u0012\u0002000/2\u0006\u00101\u001a\u00020\u00172\u0006\u00102\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b3\u00104J4\u00105\u001a\b\u0012\u0004\u0012\u0002000/2\u0006\u00101\u001a\u00020\u00172\u0006\u00102\u001a\u00020\u00172\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u001707H\u0096@¢\u0006\u0004\b8\u00109J\b\u0010:\u001a\u00020)H\u0016J6\u0010;\u001a\b\u0012\u0004\u0012\u0002000/2\u0006\u00101\u001a\u00020\u00172\u0006\u00102\u001a\u00020\u00172\u000e\b\u0002\u00106\u001a\b\u0012\u0004\u0012\u00020\u001707H\u0082@¢\u0006\u0004\b<\u00109J.\u0010=\u001a\b\u0012\u0004\u0012\u0002000/2\u0006\u0010>\u001a\u00020\u00172\u0006\u00101\u001a\u00020\u00172\u0006\u00102\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b?\u0010@J\u0016\u0010A\u001a\b\u0012\u0004\u0012\u00020B0/H\u0096@¢\u0006\u0004\bC\u0010DJ\u0016\u0010E\u001a\b\u0012\u0004\u0012\u0002000/H\u0096@¢\u0006\u0004\bF\u0010DJ\u0016\u0010G\u001a\u00020B2\u0006\u0010H\u001a\u000200H\u0096@¢\u0006\u0002\u0010IJ\u001e\u0010J\u001a\b\u0012\u0004\u0012\u0002000/2\u0006\u0010K\u001a\u00020LH\u0096@¢\u0006\u0004\bM\u0010NJH\u0010O\u001a\b\u0012\u0004\u0012\u0002000/2\b\u0010>\u001a\u0004\u0018\u00010\u00172\b\u00101\u001a\u0004\u0018\u00010\u00172\b\u0010P\u001a\u0004\u0018\u00010\u00172\b\u00102\u001a\u0004\u0018\u00010\u00172\b\u0010Q\u001a\u0004\u0018\u00010\u0017H\u0096@¢\u0006\u0004\bR\u0010SJ\u001e\u0010T\u001a\b\u0012\u0004\u0012\u00020B0/2\u0006\u00101\u001a\u00020\u0017H\u0096@¢\u0006\u0004\bU\u0010VJ.\u0010W\u001a\b\u0012\u0004\u0012\u00020B0/2\u0006\u00101\u001a\u00020\u00172\u0006\u0010X\u001a\u00020\u00172\u0006\u0010Y\u001a\u00020\u0017H\u0096@¢\u0006\u0004\bZ\u0010@J\u0016\u0010[\u001a\b\u0012\u0004\u0012\u00020\\0/H\u0096@¢\u0006\u0004\b]\u0010DJ\u0016\u0010^\u001a\b\u0012\u0004\u0012\u00020\\0/H\u0096@¢\u0006\u0004\b_\u0010DJ\u0016\u0010`\u001a\b\u0012\u0004\u0012\u0002000/H\u0096@¢\u0006\u0004\ba\u0010DJ\u0010\u0010b\u001a\u0004\u0018\u00010\u0017H\u0096@¢\u0006\u0002\u0010DJ\u0010\u0010c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u001fH\u0016J\u0010\u0010d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u001fH\u0016J\u0018\u0010e\u001a\u00020)2\u0006\u0010f\u001a\u00020\u00172\u0006\u0010g\u001a\u00020\u0017H\u0016J\u0018\u0010h\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170/H\u0096@¢\u0006\u0004\bi\u0010DJ \u0010j\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170/2\u0006\u0010k\u001a\u00020lH\u0082@¢\u0006\u0004\bm\u0010nJ \u0010o\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170/2\u0006\u0010k\u001a\u00020lH\u0082@¢\u0006\u0004\bp\u0010nJ\f\u0010q\u001a\u00020\u001a*\u00020rH\u0002J,\u0010s\u001a\b\u0012\u0004\u0012\u00020B0/2\u0006\u0010t\u001a\u00020\u001a2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00170uH\u0096@¢\u0006\u0004\bv\u0010wJ\u001e\u0010x\u001a\u00020\u001a2\u0006\u0010k\u001a\u00020l2\u0006\u0010y\u001a\u00020\u0017H\u0082@¢\u0006\u0002\u0010zJ\u001e\u0010{\u001a\u00020B2\u0006\u0010k\u001a\u00020l2\u0006\u0010|\u001a\u00020\u001aH\u0082@¢\u0006\u0002\u0010}J\u001e\u0010~\u001a\b\u0012\u0004\u0012\u00020\u001a0/2\u0006\u0010y\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b\u007f\u0010VJ\u0018\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u001a0/H\u0096@¢\u0006\u0005\b\u0081\u0001\u0010DJ\u0018\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\u001a0/H\u0096@¢\u0006\u0005\b\u0083\u0001\u0010DJ\u000e\u0010\u0084\u0001\u001a\u00020\u001a*\u00030\u0085\u0001H\u0002J\u000f\u0010\u0086\u0001\u001a\u00020BH\u0096@¢\u0006\u0002\u0010DJ\u000f\u0010\u0087\u0001\u001a\u00020\u0017H\u0082@¢\u0006\u0002\u0010DJ\u000f\u0010\u0088\u0001\u001a\u00020lH\u0082@¢\u0006\u0002\u0010DJ!\u0010\u0089\u0001\u001a\u00020B2\u0006\u0010k\u001a\u00020l2\u0007\u0010\u008a\u0001\u001a\u00020\u001dH\u0082@¢\u0006\u0003\u0010\u008b\u0001J\u0017\u0010\u008c\u0001\u001a\u00020B2\u0006\u0010k\u001a\u00020lH\u0082@¢\u0006\u0002\u0010nJ\"\u0010\u008d\u0001\u001a\u00020\\2\b\u0010\u008e\u0001\u001a\u00030\u008f\u00012\u0006\u0010k\u001a\u00020lH\u0082@¢\u0006\u0003\u0010\u0090\u0001J\u001a\u0010\u0091\u0001\u001a\u0002002\b\u0010\u0092\u0001\u001a\u00030\u0093\u0001H\u0082@¢\u0006\u0003\u0010\u0094\u0001J8\u0010\u0095\u0001\u001a\u00020B2\u0006\u0010f\u001a\u00020\u00172\u0006\u0010H\u001a\u0002002\t\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00172\u000b\b\u0002\u0010\u0097\u0001\u001a\u0004\u0018\u00010lH\u0082@¢\u0006\u0003\u0010\u0098\u0001J<\u0010\u0099\u0001\u001a\u00020B2\u0006\u0010H\u001a\u0002002\n\b\u0002\u0010k\u001a\u0004\u0018\u00010l2\u000b\b\u0002\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u00172\t\b\u0002\u0010\u009b\u0001\u001a\u00020)H\u0082@¢\u0006\u0003\u0010\u009c\u0001J\u0015\u0010\u009d\u0001\u001a\b\u0012\u0004\u0012\u00020'07H\u0096@¢\u0006\u0002\u0010DJ\u001f\u0010\u009e\u0001\u001a\u00020B2\r\u0010\u009f\u0001\u001a\b\u0012\u0004\u0012\u00020'07H\u0096@¢\u0006\u0003\u0010 \u0001J\u000f\u0010¡\u0001\u001a\u00020'H\u0096@¢\u0006\u0002\u0010DJ\u0019\u0010¢\u0001\u001a\u00020B2\u0007\u0010£\u0001\u001a\u00020'H\u0096@¢\u0006\u0003\u0010¤\u0001J\u0017\u0010¥\u0001\u001a\u00020B2\u0006\u0010k\u001a\u00020lH\u0082@¢\u0006\u0002\u0010nJ\u0011\u0010¦\u0001\u001a\u0004\u0018\u00010\u0017H\u0082@¢\u0006\u0002\u0010DJ\u001a\u0010§\u0001\u001a\t\u0012\u0004\u0012\u00020\u00170¨\u00012\b\u0010©\u0001\u001a\u00030\u0093\u0001H\u0002J\u001a\u0010ª\u0001\u001a\t\u0012\u0004\u0012\u00020\u00170¨\u00012\b\u0010©\u0001\u001a\u00030\u0093\u0001H\u0002J\u001c\u0010«\u0001\u001a\u00020L2\u0007\u0010¬\u0001\u001a\u00020\u00062\b\u0010©\u0001\u001a\u00030\u0093\u0001H\u0002J\u0017\u0010\u00ad\u0001\u001a\u0002002\u0006\u0010H\u001a\u000200H\u0082@¢\u0006\u0002\u0010IJ\u0012\u0010®\u0001\u001a\u00020L2\u0007\u0010¬\u0001\u001a\u00020\u0006H\u0002J\u0011\u0010¯\u0001\u001a\u0004\u0018\u00010\u0017H\u0082@¢\u0006\u0002\u0010DJ\u001a\u0010°\u0001\u001a\u00020B2\t\u0010±\u0001\u001a\u0004\u0018\u00010\u0017H\u0082@¢\u0006\u0002\u0010VR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\u000e\b¶\u0001\u0012\t\b·\u0001\u0012\u0004\b\u0003\u0010\u0000¨\u0006µ\u0001"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;", "apiService", "Lcom/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService;", "dataStore", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "secureTokenStore", "Lcom/darkdeveloper/kawaiianimes/data/security/SecureTokenStore;", "applicationScope", "Lcom/darkdeveloper/kawaiianimes/di/ApplicationScope;", "premiumTime", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumTimeReference;", "sessionRejections", "Lcom/darkdeveloper/kawaiianimes/data/remote/api/SessionRejections;", "remoteProfileFrames", "Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteProfileFrames;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService;Landroidx/datastore/core/DataStore;Lcom/darkdeveloper/kawaiianimes/data/security/SecureTokenStore;Lcom/darkdeveloper/kawaiianimes/di/ApplicationScope;Lcom/darkdeveloper/kawaiianimes/data/security/PremiumTimeReference;Lcom/darkdeveloper/kawaiianimes/data/remote/api/SessionRejections;Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteProfileFrames;)V", "log", "Lco/touchlab/kermit/Logger;", "tokenState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "premiumEntitlementState", "premiumDeviceConflict", "Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumSessionStatus;", "sessionExpirations", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "", "observeSessionExpirations", "Lkotlinx/coroutines/flow/Flow;", "observePremiumDeviceConflict", "tokenLoadMutex", "Lkotlinx/coroutines/sync/Mutex;", "premiumRenewalMutex", "premiumRenewal", "Lcom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$PremiumRenewal;", "sessionGeneration", "", "pendingNetworkLoginNotice", "", "tokenLoaded", "premiumEntitlementLoaded", "observeAuthState", "Lcom/darkdeveloper/kawaiianimes/domain/model/AuthState;", "login", "Lkotlin/Result;", "Lcom/darkdeveloper/kawaiianimes/domain/model/User;", "email", "password", "login-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "replacePremiumDevices", "deviceIds", "", "replacePremiumDevices-BWLJW6A", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "consumeNetworkLoginNotice", "loginInternal", "loginInternal-BWLJW6A", "register", "name", "register-BWLJW6A", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logout", "", "logout-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserData", "getUserData-IoAF18A", "updateLocalUser", "user", "(Lcom/darkdeveloper/kawaiianimes/domain/model/User;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAppearance", "appearance", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "updateAppearance-gIAlu-s", "(Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateProfile", "currentPassword", "avatar", "updateProfile-hUnOzRk", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestPasswordCode", "requestPasswordCode-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restorePassword", "code", "newPassword", "restorePassword-BWLJW6A", "getPointsStatus", "Lcom/darkdeveloper/kawaiianimes/domain/model/PointsStatus;", "getPointsStatus-IoAF18A", "earnPoint", "earnPoint-IoAF18A", "spendPoint", "spendPoint-IoAF18A", "getToken", "observeToken", "observePremiumEntitlement", "isCurrentPremiumLicense", "token", "license", "renewPremiumEntitlement", "renewPremiumEntitlement-IoAF18A", "renewPremiumForSession", "session", "Lcom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$SessionSnapshot;", "renewPremiumForSession-gIAlu-s", "(Lcom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$SessionSnapshot;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "renewPremiumIfNeeded", "renewPremiumIfNeeded-gIAlu-s", "toPremiumDeviceConflict", "Lcom/darkdeveloper/kawaiianimes/data/remote/api/ApiException;", "resolvePremiumDeviceConflict", "conflict", "", "resolvePremiumDeviceConflict-0E7RQCE", "(Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumSessionStatus;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "revokeOtherDevice", "deviceId", "(Lcom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$SessionSnapshot;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePremiumDeviceConflict", "status", "(Lcom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$SessionSnapshot;Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumSessionStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "revokePremiumDevice", "revokePremiumDevice-gIAlu-s", "getPremiumSession", "getPremiumSession-IoAF18A", "activatePremiumSession", "activatePremiumSession-IoAF18A", "toDomainStatus", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiPremiumSessionDto;", "attemptLegacyMigration", "requireToken", "captureSession", "closeRejectedSession", "error", "(Lcom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$SessionSnapshot;Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkSession", "mapAndSavePointsStatus", "response", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/PointsResponseDto;", "(Lcom/darkdeveloper/kawaiianimes/data/remote/dto/PointsResponseDto;Lcom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$SessionSnapshot;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "currentUserWithBalance", "balance", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveAuth", "premiumEntitlement", "expected", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/domain/model/User;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$SessionSnapshot;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveUser", "entitlement", "updateEntitlement", "(Lcom/darkdeveloper/kawaiianimes/domain/model/User;Lcom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$SessionSnapshot;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAdTimestamps", "saveAdTimestamps", "timestamps", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getServerCooldownUntil", "saveServerCooldownUntil", "timestamp", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAuth", "ensureTokenLoaded", "localFrameKey", "Landroidx/datastore/preferences/core/Preferences$Key;", "userId", "localNameColorKey", "readLocalFreeAppearance", "prefs", "restoreLocalFrame", "readAppearance", "ensurePremiumEntitlementLoaded", "savePremiumEntitlement", "value", "PremiumRenewal", "SessionSnapshot", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nAuthRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 4 Json.kt\nkotlinx/serialization/json/JsonKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 Logger.kt\nco/touchlab/kermit/Logger\n+ 7 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,721:1\n1#2:722\n1#2:878\n117#3,10:723\n117#3,10:733\n117#3,10:743\n117#3,10:753\n117#3,10:763\n117#3,10:773\n117#3,7:787\n125#3,2:800\n117#3,10:817\n117#3,10:827\n117#3,10:837\n117#3,10:847\n117#3,10:857\n117#3,10:881\n117#3,10:891\n117#3,10:901\n335#4:783\n2091#5,3:784\n1945#5,2:794\n2091#5,3:796\n1947#5:799\n3076#5,3:802\n3076#5,3:805\n2091#5,3:808\n2091#5,3:811\n2091#5,3:814\n1801#5,10:867\n2199#5:877\n2200#5:879\n1811#5:880\n102#6,2:911\n104#6:922\n102#6,2:923\n104#6:934\n31#7,9:913\n31#7,9:925\n*S KotlinDebug\n*F\n+ 1 AuthRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl\n*L\n603#1:878\n216#1:723,10\n227#1:733,10\n321#1:743,10\n333#1:753,10\n357#1:763,10\n367#1:773,10\n392#1:787,7\n392#1:800,2\n429#1:817,10\n434#1:827,10\n488#1:837,10\n552#1:847,10\n576#1:857,10\n622#1:881,10\n654#1:891,10\n697#1:901,10\n379#1:783\n383#1:784,3\n395#1:794,2\n395#1:796,3\n395#1:799\n400#1:802,3\n401#1:805,3\n409#1:808,3\n410#1:811,3\n416#1:814,3\n603#1:867,10\n603#1:877\n603#1:879\n603#1:880\n710#1:911,2\n710#1:922\n716#1:923,2\n716#1:934\n710#1:913,9\n716#1:925,9\n*E\n"})
public final class AuthRepositoryImpl implements AuthRepository {
    private static Companion Companion;
    private final KawaiiApiService apiService;
    private final DataStore<Preferences> dataStore;
    private final SecureTokenStore secureTokenStore;
    private final ApplicationScope applicationScope;
    private final PremiumTimeReference premiumTime;
    private final SessionRejections sessionRejections;
    private final RemoteProfileFrames remoteProfileFrames;
    private final Logger log;
    private final MutableStateFlow<String> tokenState;
    private final MutableStateFlow<String> premiumEntitlementState;
    private final MutableStateFlow<PremiumSessionStatus> premiumDeviceConflict;
    private final MutableSharedFlow<Throwable> sessionExpirations;
    private final Mutex tokenLoadMutex;
    private final Mutex premiumRenewalMutex;
    private PremiumRenewal premiumRenewal;
    private long sessionGeneration;
    private boolean pendingNetworkLoginNotice;
    private boolean tokenLoaded;
    private boolean premiumEntitlementLoaded;

    @JvmField
    private static int $stable;
    private static final long PREMIUM_RENEWAL_WINDOW_SECONDS = 60;
    private static final Preferences.Key<String> KEY_TOKEN;
    private static final Preferences.Key<String> KEY_USER_ID;
    private static final Preferences.Key<String> KEY_USER_NAME;
    private static final Preferences.Key<String> KEY_USER_EMAIL;
    private static final Preferences.Key<String> KEY_USER_AVATAR;
    private static final Preferences.Key<String> KEY_USER_PREMIUM;
    private static final Preferences.Key<String> KEY_USER_POINTS;
    private static final Preferences.Key<String> KEY_USER_LAST_AD_AT;
    private static final Preferences.Key<String> KEY_USER_APPEARANCE;
    private static final Json AUTH_JSON;
    private static final Preferences.Key<String> KEY_AD_TIMESTAMPS;
    private static final Preferences.Key<String> KEY_SERVER_COOLDOWN_UNTIL;
    private static final String PREMIUM_ENTITLEMENT_SECRET = "premium_entitlement_v3";

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$attemptLegacyMigration$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$attemptLegacyMigration$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AuthRepositoryImpl.kt", l = {457, 458, 460, 466, 467, 476}, nl = {458, 459, 461, 467, 470, 477}, i = {2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, n = {"session", "legacyToken", "session", "legacyToken", "$this$attemptLegacyMigration_u24lambda_u240", "existingUserId", "session", "legacyToken", "$this$attemptLegacyMigration_u24lambda_u240", "userDto", "existingUserId", "session", "legacyToken", "$this$attemptLegacyMigration_u24lambda_u240", "userDto", "user", "existingUserId"}, m = "attemptLegacyMigration", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
    static final class C02031 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int I$0;
        /* synthetic */ Object result;
        int label;

        C02031(Continuation<? super C02031> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AuthRepositoryImpl.this.attemptLegacyMigration((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$captureSession$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$captureSession$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AuthRepositoryImpl.kt", l = {487, 726, 489}, nl = {488, 727, 728}, i = {1, 2}, s = {"L$0", "L$0"}, n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, m = "captureSession", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
    static final class C02041 extends ContinuationImpl {
        Mutex L$0$5f790d9c;
        Object L$1;
        /* synthetic */ Object result;
        int label;

        C02041(Continuation<? super C02041> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AuthRepositoryImpl.this.captureSession((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$checkSession$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$checkSession$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AuthRepositoryImpl.kt", l = {503}, nl = {504}, i = {0}, s = {"L$0"}, n = {"session"}, m = "checkSession", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
    static final class C02051 extends ContinuationImpl {
        SessionSnapshot L$0$5f790d9c;
        /* synthetic */ Object result;
        int label;

        C02051(Continuation<? super C02051> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AuthRepositoryImpl.access$checkSession(AuthRepositoryImpl.this, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$clearAuth$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$clearAuth$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AuthRepositoryImpl.kt", l = {726, 623, 624, 625, 633}, nl = {727, 624, 625, 626, 646}, i = {0, 0, 1, 1, 2, 2, 3, 3, 4, 4}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"}, n = {"session", "$this$withLock_u24default$iv", "session", "$this$withLock_u24default$iv", "session", "$this$withLock_u24default$iv", "session", "$this$withLock_u24default$iv", "session", "$this$withLock_u24default$iv"}, m = "clearAuth", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
    static final class C02061 extends ContinuationImpl {
        Object L$0;
        Mutex L$1$5f790d9c;
        /* synthetic */ Object result;
        int label;

        C02061(Continuation<? super C02061> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AuthRepositoryImpl.this.clearAuth(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$currentUserWithBalance$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$currentUserWithBalance$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AuthRepositoryImpl.kt", l = {535}, nl = {536}, i = {0}, s = {"I$0"}, n = {"balance"}, m = "currentUserWithBalance", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
    static final class C02071 extends ContinuationImpl {
        int I$0;
        /* synthetic */ Object result;
        int label;

        C02071(Continuation<? super C02071> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AuthRepositoryImpl.access$currentUserWithBalance(AuthRepositoryImpl.this, 0, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$ensurePremiumEntitlementLoaded$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$ensurePremiumEntitlementLoaded$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AuthRepositoryImpl.kt", l = {726, 700}, nl = {727, 699}, i = {0, 1, 1}, s = {"L$0", "L$0", "L$2"}, n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$ensurePremiumEntitlementLoaded_u24lambda_u240_u240"}, m = "ensurePremiumEntitlementLoaded", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
    static final class C02081 extends ContinuationImpl {
        Mutex L$0$5f790d9c;
        MutableStateFlow L$1$5f790d9c;
        Object L$2;
        /* synthetic */ Object result;
        int label;

        C02081(Continuation<? super C02081> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AuthRepositoryImpl.this.ensurePremiumEntitlementLoaded((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$ensureTokenLoaded$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$ensureTokenLoaded$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AuthRepositoryImpl.kt", l = {726, 657, 658, 662, 665}, nl = {727, 657, 659, 662, 668}, i = {0, 1, 1, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3"}, n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$ensureTokenLoaded_u24lambda_u240_u240", "$this$withLock_u24default$iv", "secureToken", "$this$withLock_u24default$iv", "legacyToken", "resolvedToken", "secureToken", "$this$ensureTokenLoaded_u24lambda_u240_u241", "$this$withLock_u24default$iv", "legacyToken", "resolvedToken", "secureToken"}, m = "ensureTokenLoaded", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
    static final class C02091 extends ContinuationImpl {
        Mutex L$0$5f790d9c;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        /* synthetic */ Object result;
        int label;

        C02091(Continuation<? super C02091> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AuthRepositoryImpl.this.ensureTokenLoaded((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$getAdTimestamps$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$getAdTimestamps$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AuthRepositoryImpl.kt", l = {601}, nl = {602}, i = {}, s = {}, n = {}, m = "getAdTimestamps", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
    static final class C02101 extends ContinuationImpl {
        /* synthetic */ Object result;
        int label;

        C02101(Continuation<? super C02101> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AuthRepositoryImpl.this.getAdTimestamps((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$getServerCooldownUntil$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$getServerCooldownUntil$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AuthRepositoryImpl.kt", l = {613}, nl = {-1}, i = {}, s = {}, n = {}, m = "getServerCooldownUntil", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
    static final class C02111 extends ContinuationImpl {
        /* synthetic */ Object result;
        int label;

        C02111(Continuation<? super C02111> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AuthRepositoryImpl.this.getServerCooldownUntil((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$mapAndSavePointsStatus$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$mapAndSavePointsStatus$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AuthRepositoryImpl.kt", l = {512, 512, 515, 522}, nl = {512, 514, 516, 523}, i = {0, 0, 1, 1, 2, 2, 2, 3, 3, 3}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"}, n = {"response", "session", "response", "session", "response", "session", "user", "response", "session", "user"}, m = "mapAndSavePointsStatus", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
    static final class C02121 extends ContinuationImpl {
        PointsResponseDto L$0$5f790d9c;
        Object L$1;
        Object L$2;
        /* synthetic */ Object result;
        int label;

        C02121(Continuation<? super C02121> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AuthRepositoryImpl.access$mapAndSavePointsStatus(AuthRepositoryImpl.this, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$requireToken$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$requireToken$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AuthRepositoryImpl.kt", l = {484}, nl = {-1}, i = {}, s = {}, n = {}, m = "requireToken", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
    static final class C02161 extends ContinuationImpl {
        /* synthetic */ Object result;
        int label;

        C02161(Continuation<? super C02161> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AuthRepositoryImpl.this.requireToken((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$restoreLocalFrame$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$restoreLocalFrame$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AuthRepositoryImpl.kt", l = {684}, nl = {-1}, i = {0}, s = {"L$0"}, n = {"user"}, m = "restoreLocalFrame", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
    static final class C02171 extends ContinuationImpl {
        User L$0$5f790d9c;
        User L$1$5f790d9c;
        AuthRepositoryImpl L$2$5f790d9c;
        int I$0;
        int I$1;
        int I$2;
        /* synthetic */ Object result;
        int label;

        C02171(Continuation<? super C02171> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AuthRepositoryImpl.access$restoreLocalFrame(AuthRepositoryImpl.this, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$revokeOtherDevice$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$revokeOtherDevice$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AuthRepositoryImpl.kt", l = {726, 429, 430}, nl = {727, 728, -1}, i = {0, 0, 0, 1, 1, 1, 2, 2}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1"}, n = {"session", "deviceId", "$this$withLock_u24default$iv", "session", "deviceId", "$this$withLock_u24default$iv", "session", "deviceId"}, m = "revokeOtherDevice", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
    static final class C02181 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        /* synthetic */ Object result;
        int label;

        C02181(Continuation<? super C02181> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AuthRepositoryImpl.access$revokeOtherDevice(AuthRepositoryImpl.this, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$saveAdTimestamps$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$saveAdTimestamps$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AuthRepositoryImpl.kt", l = {607}, nl = {610}, i = {0}, s = {"L$0"}, n = {"timestamps"}, m = "saveAdTimestamps", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
    static final class C02191 extends ContinuationImpl {
        Object L$0;
        /* synthetic */ Object result;
        int label;

        C02191(Continuation<? super C02191> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AuthRepositoryImpl.this.saveAdTimestamps(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$saveAuth$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$saveAuth$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AuthRepositoryImpl.kt", l = {551, 726, 553, 555, 556, 557}, nl = {552, 727, 555, 556, 557, 569}, i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4"}, n = {"token", "user", "premiumEntitlement", "expected", "token", "user", "premiumEntitlement", "expected", "$this$withLock_u24default$iv", "token", "user", "premiumEntitlement", "expected", "$this$withLock_u24default$iv", "token", "user", "premiumEntitlement", "expected", "$this$withLock_u24default$iv", "token", "user", "premiumEntitlement", "expected", "$this$withLock_u24default$iv", "token", "user", "premiumEntitlement", "expected", "$this$withLock_u24default$iv"}, m = "saveAuth", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
    static final class C02211 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Mutex L$4$5f790d9c;
        /* synthetic */ Object result;
        int label;

        C02211(Continuation<? super C02211> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AuthRepositoryImpl.access$saveAuth(AuthRepositoryImpl.this, null, null, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$savePremiumEntitlement$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$savePremiumEntitlement$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AuthRepositoryImpl.kt", l = {708, 712}, nl = {709, 713}, i = {0, 1}, s = {"L$0", "L$0"}, n = {"value", "value"}, m = "savePremiumEntitlement", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
    static final class C02221 extends ContinuationImpl {
        Object L$0;
        /* synthetic */ Object result;
        int label;

        C02221(Continuation<? super C02221> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AuthRepositoryImpl.access$savePremiumEntitlement(AuthRepositoryImpl.this, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$saveServerCooldownUntil$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$saveServerCooldownUntil$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AuthRepositoryImpl.kt", l = {617}, nl = {620}, i = {0}, s = {"J$0"}, n = {"timestamp"}, m = "saveServerCooldownUntil", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
    static final class C02231 extends ContinuationImpl {
        long J$0;
        /* synthetic */ Object result;
        int label;

        C02231(Continuation<? super C02231> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AuthRepositoryImpl.this.saveServerCooldownUntil(0L, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$saveUser$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$saveUser$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AuthRepositoryImpl.kt", l = {726, 578, 582, 585, 587}, nl = {727, 579, 583, 586, 598}, i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0"}, n = {"user", "session", "entitlement", "$this$withLock_u24default$iv", "updateEntitlement", "user", "session", "entitlement", "$this$withLock_u24default$iv", "updateEntitlement", "user", "session", "entitlement", "$this$withLock_u24default$iv", "updateEntitlement", "user", "session", "entitlement", "$this$withLock_u24default$iv", "updateEntitlement", "user", "session", "entitlement", "$this$withLock_u24default$iv", "updateEntitlement"}, m = "saveUser", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
    static final class C02251 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Mutex L$3$5f790d9c;
        boolean Z$0;
        /* synthetic */ Object result;
        int label;

        C02251(Continuation<? super C02251> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AuthRepositoryImpl.access$saveUser(AuthRepositoryImpl.this, null, null, null, false, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$updateLocalUser$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$updateLocalUser$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AuthRepositoryImpl.kt", l = {205, 206}, nl = {206, 207}, i = {0, 1}, s = {"L$0", "L$0"}, n = {"user", "user"}, m = "updateLocalUser", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
    static final class C02261 extends ContinuationImpl {
        Object L$0;
        /* synthetic */ Object result;
        int label;

        C02261(Continuation<? super C02261> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AuthRepositoryImpl.this.updateLocalUser(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$updatePremiumDeviceConflict$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$updatePremiumDeviceConflict$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AuthRepositoryImpl.kt", l = {726, 435}, nl = {727, 436}, i = {0, 0, 0, 1, 1, 1}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"}, n = {"session", "status", "$this$withLock_u24default$iv", "session", "status", "$this$withLock_u24default$iv"}, m = "updatePremiumDeviceConflict", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
    static final class C02271 extends ContinuationImpl {
        Object L$0;
        PremiumSessionStatus L$1$5f790d9c;
        Mutex L$2$5f790d9c;
        /* synthetic */ Object result;
        int label;

        C02271(Continuation<? super C02271> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AuthRepositoryImpl.access$updatePremiumDeviceConflict(AuthRepositoryImpl.this, null, null, (Continuation) this);
        }
    }

    private AuthRepositoryImpl(KawaiiApiService apiService, DataStore<Preferences> dataStore, SecureTokenStore secureTokenStore, ApplicationScope applicationScope, PremiumTimeReference premiumTime, SessionRejections sessionRejections, RemoteProfileFrames remoteProfileFrames) {
        Intrinsics.checkNotNullParameter(apiService, "apiService");
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        Intrinsics.checkNotNullParameter(secureTokenStore, "secureTokenStore");
        Intrinsics.checkNotNullParameter(applicationScope, "applicationScope");
        Intrinsics.checkNotNullParameter(premiumTime, "premiumTime");
        Intrinsics.checkNotNullParameter(sessionRejections, "sessionRejections");
        this.apiService = apiService;
        this.dataStore = dataStore;
        this.secureTokenStore = secureTokenStore;
        this.applicationScope = applicationScope;
        this.premiumTime = premiumTime;
        this.sessionRejections = sessionRejections;
        this.remoteProfileFrames = remoteProfileFrames;
        this.log = Logger.Companion.withTag("AuthRepository");
        this.tokenState = StateFlowKt.MutableStateFlow((Object) null);
        this.premiumEntitlementState = StateFlowKt.MutableStateFlow((Object) null);
        this.premiumDeviceConflict = StateFlowKt.MutableStateFlow((Object) null);
        this.sessionExpirations = SharedFlowKt.MutableSharedFlow$default(0, 1, (BufferOverflow) null, 5, (Object) null);
        this.tokenLoadMutex = MutexKt.Mutex$default(false, 1, (Object) null);
        this.premiumRenewalMutex = MutexKt.Mutex$default(false, 1, (Object) null);
        BuildersKt.launch$default(this.applicationScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    public static final /* synthetic */ Object access$revokeOtherDevice(AuthRepositoryImpl $this, SessionSnapshot session, String deviceId, Continuation $completion) {
        return $this.revokeOtherDevice(null, null, $completion);
    }

    public static final /* synthetic */ Object access$updatePremiumDeviceConflict(AuthRepositoryImpl $this, SessionSnapshot session, PremiumSessionStatus status, Continuation $completion) {
        return $this.updatePremiumDeviceConflict(null, null, $completion);
    }

    public static final /* synthetic */ Object access$checkSession(AuthRepositoryImpl $this, SessionSnapshot session, Continuation $completion) {
        return $this.checkSession(null, $completion);
    }

    public static final /* synthetic */ Object access$mapAndSavePointsStatus(AuthRepositoryImpl $this, PointsResponseDto response, SessionSnapshot session, Continuation $completion) {
        return $this.mapAndSavePointsStatus(null, null, $completion);
    }

    public static final /* synthetic */ Object access$currentUserWithBalance(AuthRepositoryImpl $this, int balance, Continuation $completion) {
        return $this.currentUserWithBalance(0, $completion);
    }

    public static final /* synthetic */ Object access$saveAuth(AuthRepositoryImpl $this, String token, User user, String premiumEntitlement, SessionSnapshot expected, Continuation $completion) {
        return $this.saveAuth(null, null, null, null, $completion);
    }

    public static final /* synthetic */ Object access$saveUser(AuthRepositoryImpl $this, User user, SessionSnapshot session, String entitlement, boolean updateEntitlement, Continuation $completion) {
        return $this.saveUser(null, null, null, false, $completion);
    }

    public static final /* synthetic */ Object access$restoreLocalFrame(AuthRepositoryImpl $this, User user, Continuation $completion) {
        return $this.restoreLocalFrame(null, $completion);
    }

    public static final /* synthetic */ Object access$savePremiumEntitlement(AuthRepositoryImpl $this, String value, Continuation $completion) {
        return $this.savePremiumEntitlement(null, $completion);
    }

    public /* synthetic */ AuthRepositoryImpl(KawaiiApiService kawaiiApiService, DataStore dataStore, SecureTokenStore secureTokenStore, ApplicationScope applicationScope, PremiumTimeReference premiumTimeReference, SessionRejections sessionRejections, RemoteProfileFrames remoteProfileFrames, int i) {
        this(kawaiiApiService, dataStore, secureTokenStore, applicationScope, PremiumTimeReferenceKt.getAppPremiumTime(), sessionRejections, remoteProfileFrames);
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository
    public final Flow<Throwable> observeSessionExpirations() {
        return FlowKt.asSharedFlow(this.sessionExpirations);
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository
    public final Flow<PremiumSessionStatus> observePremiumDeviceConflict() {
        return this.premiumDeviceConflict;
    }

    /* JADX INFO: compiled from: AuthRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$PremiumRenewal.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060\u0005HÆ\u0003J+\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001f\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$PremiumRenewal;", "", "session", "Lcom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$SessionSnapshot;", "request", "Lkotlinx/coroutines/Deferred;", "Lkotlin/Result;", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$SessionSnapshot;Lkotlinx/coroutines/Deferred;)V", "getSession", "()Lcom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$SessionSnapshot;", "getRequest", "()Lkotlinx/coroutines/Deferred;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp"})
    private static final /* data */ class PremiumRenewal {
        private final SessionSnapshot session;
        private final Deferred<Result<String>> request;

        private SessionSnapshot component1() {
            return this.session;
        }

        private Deferred<Result<String>> component2() {
            return this.request;
        }

        private static PremiumRenewal copy(SessionSnapshot session, Deferred<Result<String>> request) {
            Intrinsics.checkNotNullParameter(session, "session");
            Intrinsics.checkNotNullParameter(request, "request");
            return new PremiumRenewal(session, request);
        }

        public final String toString() {
            return "PremiumRenewal(session=" + this.session + ", request=" + this.request + ")";
        }

        public final int hashCode() {
            return (this.session.hashCode() * 31) + this.request.hashCode();
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PremiumRenewal)) {
                return false;
            }
            PremiumRenewal premiumRenewal = (PremiumRenewal) other;
            return Intrinsics.areEqual(this.session, premiumRenewal.session) && Intrinsics.areEqual(this.request, premiumRenewal.request);
        }

        public PremiumRenewal(SessionSnapshot session, Deferred<Result<String>> deferred) {
            Intrinsics.checkNotNullParameter(session, "session");
            Intrinsics.checkNotNullParameter(deferred, "request");
            this.session = session;
            this.request = deferred;
        }

        public final SessionSnapshot getSession() {
            return this.session;
        }

        public final Deferred<Result<String>> getRequest() {
            return this.request;
        }

        private static /* synthetic */ PremiumRenewal copy$default$ef9e17a(PremiumRenewal premiumRenewal, SessionSnapshot sessionSnapshot, Deferred deferred, int i) {
            if ((i & 1) != 0) {
                sessionSnapshot = premiumRenewal.session;
            }
            if ((i & 2) != 0) {
                deferred = premiumRenewal.request;
            }
            SessionSnapshot sessionSnapshot2 = sessionSnapshot;
            Deferred deferred2 = deferred;
            Intrinsics.checkNotNullParameter(sessionSnapshot2, "session");
            Intrinsics.checkNotNullParameter(deferred2, "request");
            return new PremiumRenewal(sessionSnapshot2, deferred2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AuthRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$SessionSnapshot.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$SessionSnapshot;", "", "token", "", "userId", "generation", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "getToken", "()Ljava/lang/String;", "getUserId", "getGeneration", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp"})
    static final /* data */ class SessionSnapshot {
        private final String token;
        private final String userId;
        private final long generation;

        private String component1() {
            return this.token;
        }

        private String component2() {
            return this.userId;
        }

        private long component3() {
            return this.generation;
        }

        private static SessionSnapshot copy(String token, String userId, long generation) {
            Intrinsics.checkNotNullParameter(token, "token");
            return new SessionSnapshot(token, userId, generation);
        }

        public final String toString() {
            return "SessionSnapshot(token=" + this.token + ", userId=" + this.userId + ", generation=" + this.generation + ")";
        }

        public final int hashCode() {
            return (((this.token.hashCode() * 31) + (this.userId == null ? 0 : this.userId.hashCode())) * 31) + Long.hashCode(this.generation);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SessionSnapshot)) {
                return false;
            }
            SessionSnapshot sessionSnapshot = (SessionSnapshot) other;
            return Intrinsics.areEqual(this.token, sessionSnapshot.token) && Intrinsics.areEqual(this.userId, sessionSnapshot.userId) && this.generation == sessionSnapshot.generation;
        }

        public SessionSnapshot(String token, String userId, long generation) {
            Intrinsics.checkNotNullParameter(token, "token");
            this.token = token;
            this.userId = userId;
            this.generation = generation;
        }

        public final String getToken() {
            return this.token;
        }

        public final String getUserId() {
            return this.userId;
        }

        public final long getGeneration() {
            return this.generation;
        }

        private static /* synthetic */ SessionSnapshot copy$default$25a01bae(SessionSnapshot sessionSnapshot, String str, String str2, long j, int i) {
            if ((i & 1) != 0) {
                str = sessionSnapshot.token;
            }
            if ((i & 2) != 0) {
                str2 = sessionSnapshot.userId;
            }
            if ((i & 4) != 0) {
                j = sessionSnapshot.generation;
            }
            String str3 = str;
            Intrinsics.checkNotNullParameter(str3, "token");
            return new SessionSnapshot(str3, str2, j);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: AuthRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "AuthRepositoryImpl.kt", l = {88}, nl = {94}, i = {0}, s = {"L$0"}, n = {"$this$launch"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$1", v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass1 = AuthRepositoryImpl.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = value;
            return anonymousClass1;
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: AuthRepositoryImpl.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$1$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
        @SourceDebugExtension({"SMAP\nAuthRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,721:1\n1#2:722\n*E\n"})
        static final class C00101<T> implements FlowCollector {
            private /* synthetic */ CoroutineScope $$this$launch;
            private /* synthetic */ AuthRepositoryImpl this$0;

            C00101(CoroutineScope $$this$launch, AuthRepositoryImpl $receiver) {
                this.$$this$launch = $$this$launch;
                this.this$0 = $receiver;
            }

            /* JADX WARN: Code duplicated, block: B:23:0x00cc  */
            /* JADX WARN: Code duplicated, block: B:24:0x00d0  */
            /* JADX WARN: Code duplicated, block: B:27:0x00da  */
            /* JADX WARN: Code duplicated, block: B:28:0x00e0  */
            /* JADX WARN: Code duplicated, block: B:31:0x00ec  */
            /* JADX WARN: Code duplicated, block: B:34:0x0131  */
            /* JADX WARN: Code duplicated, block: B:7:0x0026  */
            public final Object emit(SessionRejections.Rejection rejection, Continuation<? super Unit> continuation) {
                AuthRepositoryImpl$1$1$emit$1 authRepositoryImpl$1$1$emit$1;
                Object obj;
                Object obj2;
                Object obj3;
                SessionSnapshot session;
                String token;
                AuthRepositoryImpl authRepositoryImpl;
                InvalidTokenException error;
                AuthRepositoryImpl$1$1$emit$1 authRepositoryImpl$1$1$emit$2;
                Object objCaptureSession;
                if (continuation instanceof AuthRepositoryImpl$1$1$emit$1) {
                    AuthRepositoryImpl$1$1$emit$1 authRepositoryImpl$1$1$emit$3 = (AuthRepositoryImpl$1$1$emit$1) continuation;
                    authRepositoryImpl$1$1$emit$1 = authRepositoryImpl$1$1$emit$3;
                    if ((authRepositoryImpl$1$1$emit$3.label & Integer.MIN_VALUE) != 0) {
                        authRepositoryImpl$1$1$emit$1.label -= Integer.MIN_VALUE;
                    } else {
                        authRepositoryImpl$1$1$emit$1 = new AuthRepositoryImpl$1$1$emit$1(this, continuation);
                    }
                } else {
                    authRepositoryImpl$1$1$emit$1 = new AuthRepositoryImpl$1$1$emit$1(this, continuation);
                }
                Object $result = authRepositoryImpl$1$1$emit$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                try {
                    try {
                        switch (authRepositoryImpl$1$1$emit$1.label) {
                            case 0:
                                ResultKt.throwOnFailure($result);
                                CoroutineScope $this$emit_u24lambda_u240 = this.$$this$launch;
                                AuthRepositoryImpl authRepositoryImpl2 = this.this$0;
                                Result.Companion companion = Result.Companion;
                                AuthRepositoryImpl$1$1$emit$1 authRepositoryImpl$1$1$emit$4 = authRepositoryImpl$1$1$emit$1;
                                authRepositoryImpl$1$1$emit$4.L$0 = rejection;
                                authRepositoryImpl$1$1$emit$1.L$1 = SpillingKt.nullOutSpilledVariable($this$emit_u24lambda_u240);
                                authRepositoryImpl$1$1$emit$1.label = 1;
                                objCaptureSession = authRepositoryImpl2.captureSession(authRepositoryImpl$1$1$emit$4);
                                if (objCaptureSession == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                obj = Result.constructor-impl((SessionSnapshot) objCaptureSession);
                                obj2 = obj;
                                if (Result.isFailure-impl(obj2)) {
                                    obj3 = null;
                                } else {
                                    obj3 = obj2;
                                }
                                session = (SessionSnapshot) obj3;
                                if (session != null) {
                                    token = session.getToken();
                                } else {
                                    token = null;
                                }
                                if (Intrinsics.areEqual(token, rejection.getToken())) {
                                    CoroutineScope $this$emit_u24lambda_u241 = this.$$this$launch;
                                    authRepositoryImpl = this.this$0;
                                    Result.Companion companion2 = Result.Companion;
                                    error = rejection.getError();
                                    authRepositoryImpl$1$1$emit$2 = authRepositoryImpl$1$1$emit$1;
                                    authRepositoryImpl$1$1$emit$2.L$0 = SpillingKt.nullOutSpilledVariable(rejection);
                                    authRepositoryImpl$1$1$emit$1.L$1 = SpillingKt.nullOutSpilledVariable(session);
                                    authRepositoryImpl$1$1$emit$1.L$2 = SpillingKt.nullOutSpilledVariable($this$emit_u24lambda_u241);
                                    authRepositoryImpl$1$1$emit$1.label = 2;
                                    if (authRepositoryImpl.closeRejectedSession(session, error, authRepositoryImpl$1$1$emit$2) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    Result.constructor-impl(Unit.INSTANCE);
                                    break;
                                }
                                return Unit.INSTANCE;
                            case 1:
                                rejection = (SessionRejections.Rejection) authRepositoryImpl$1$1$emit$1.L$0;
                                ResultKt.throwOnFailure($result);
                                objCaptureSession = $result;
                                obj = Result.constructor-impl((SessionSnapshot) objCaptureSession);
                                obj2 = obj;
                                if (Result.isFailure-impl(obj2)) {
                                    obj3 = null;
                                } else {
                                    obj3 = obj2;
                                }
                                session = (SessionSnapshot) obj3;
                                if (session != null) {
                                    token = session.getToken();
                                } else {
                                    token = null;
                                }
                                if (Intrinsics.areEqual(token, rejection.getToken())) {
                                    CoroutineScope $this$emit_u24lambda_u242 = this.$$this$launch;
                                    authRepositoryImpl = this.this$0;
                                    Result.Companion companion3 = Result.Companion;
                                    error = rejection.getError();
                                    authRepositoryImpl$1$1$emit$2 = authRepositoryImpl$1$1$emit$1;
                                    authRepositoryImpl$1$1$emit$2.L$0 = SpillingKt.nullOutSpilledVariable(rejection);
                                    authRepositoryImpl$1$1$emit$1.L$1 = SpillingKt.nullOutSpilledVariable(session);
                                    authRepositoryImpl$1$1$emit$1.L$2 = SpillingKt.nullOutSpilledVariable($this$emit_u24lambda_u242);
                                    authRepositoryImpl$1$1$emit$1.label = 2;
                                    if (authRepositoryImpl.closeRejectedSession(session, error, authRepositoryImpl$1$1$emit$2) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    Result.constructor-impl(Unit.INSTANCE);
                                    break;
                                }
                                return Unit.INSTANCE;
                            case 2:
                                ResultKt.throwOnFailure($result);
                                Result.constructor-impl(Unit.INSTANCE);
                                return Unit.INSTANCE;
                            default:
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } catch (Throwable th) {
                        Result.Companion companion4 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th2) {
                    Result.Companion companion5 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th2));
                }
            }

            public final /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                return emit((SessionRejections.Rejection) value, (Continuation<? super Unit>) $completion);
            }
        }

        public final Object invokeSuspend(Object $result) {
            CoroutineScope $this$launch = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                    this.label = 1;
                    if (AuthRepositoryImpl.this.sessionRejections.getEvents().collect(new C00101($this$launch, AuthRepositoryImpl.this), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: AuthRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$Companion;", "", "<init>", "()V", "PREMIUM_RENEWAL_WINDOW_SECONDS", "", "KEY_TOKEN", "Landroidx/datastore/preferences/core/Preferences$Key;", "", "KEY_USER_ID", "KEY_USER_NAME", "KEY_USER_EMAIL", "KEY_USER_AVATAR", "KEY_USER_PREMIUM", "KEY_USER_POINTS", "KEY_USER_LAST_AD_AT", "KEY_USER_APPEARANCE", "AUTH_JSON", "Lkotlinx/serialization/json/Json;", "KEY_AD_TIMESTAMPS", "KEY_SERVER_COOLDOWN_UNTIL", "PREMIUM_ENTITLEMENT_SECRET", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion((byte) 0);
        KEY_TOKEN = PreferencesKeys.stringKey("auth_token");
        KEY_USER_ID = PreferencesKeys.stringKey("user_id");
        KEY_USER_NAME = PreferencesKeys.stringKey("user_name");
        KEY_USER_EMAIL = PreferencesKeys.stringKey("user_email");
        KEY_USER_AVATAR = PreferencesKeys.stringKey("user_avatar");
        KEY_USER_PREMIUM = PreferencesKeys.stringKey("user_premium");
        KEY_USER_POINTS = PreferencesKeys.stringKey("user_points");
        KEY_USER_LAST_AD_AT = PreferencesKeys.stringKey("user_last_ad_at");
        KEY_USER_APPEARANCE = PreferencesKeys.stringKey("user_appearance_v1");
        AUTH_JSON = JsonKt.Json$default((Json) null, AuthRepositoryImpl::AUTH_JSON$lambda$0, 1, (Object) null);
        KEY_AD_TIMESTAMPS = PreferencesKeys.stringKey("ad_timestamps");
        KEY_SERVER_COOLDOWN_UNTIL = PreferencesKeys.stringKey("server_cooldown_until");
    }

    private static final Unit AUTH_JSON$lambda$0(JsonBuilder $this$Json) {
        Intrinsics.checkNotNullParameter($this$Json, "$this$Json");
        $this$Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$observeAuthState$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$observeAuthState$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/darkdeveloper/kawaiianimes/domain/model/AuthState;"})
    @DebugMetadata(f = "AuthRepositoryImpl.kt", l = {117, 118}, nl = {118, 140}, i = {0, 1}, s = {"L$0", "L$0"}, n = {"$this$flow", "$this$flow"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$observeAuthState$1", v = 2)
    static final class C02131 extends SuspendLambda implements Function2<FlowCollector<? super AuthState>, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;

        C02131(Continuation<? super C02131> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c02131 = AuthRepositoryImpl.this.new C02131(continuation);
            c02131.L$0 = value;
            return c02131;
        }

        private Object invoke(FlowCollector<? super AuthState> flowCollector, Continuation<? super Unit> continuation) {
            return create(flowCollector, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0090  */
        public final Object invokeSuspend(Object $result) {
            FlowCollector $this$flow = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.L$0 = $this$flow;
                    this.label = 1;
                    if (AuthRepositoryImpl.this.ensureTokenLoaded((Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable($this$flow);
                    this.label = 2;
                    if (FlowKt.emitAll($this$flow, FlowKt.combine(AuthRepositoryImpl.this.dataStore.getData(), AuthRepositoryImpl.this.tokenState, new C00111(AuthRepositoryImpl.this, null)), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    this.L$0 = SpillingKt.nullOutSpilledVariable($this$flow);
                    this.label = 2;
                    if (FlowKt.emitAll($this$flow, FlowKt.combine(AuthRepositoryImpl.this.dataStore.getData(), AuthRepositoryImpl.this.tokenState, new C00111(AuthRepositoryImpl.this, null)), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$observeAuthState$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: AuthRepositoryImpl.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$observeAuthState$1$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n"}, d2 = {"<anonymous>", "Lcom/darkdeveloper/kawaiianimes/domain/model/AuthState;", "prefs", "Landroidx/datastore/preferences/core/Preferences;", "token", ""})
        @DebugMetadata(f = "AuthRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$observeAuthState$1$1", v = 2)
        static final class C00111 extends SuspendLambda implements Function3<Preferences, String, Continuation<? super AuthState>, Object> {
            private int label;
            private /* synthetic */ Preferences L$0$5f790d9c;
            private /* synthetic */ Object L$1;
            private /* synthetic */ AuthRepositoryImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00111(AuthRepositoryImpl $receiver, Continuation<? super C00111> continuation) {
                super(3, continuation);
                this.this$0 = $receiver;
            }

            private Object invoke(Preferences p1, String p2, Continuation<? super AuthState> continuation) {
                C00111 c00111 = new C00111(this.this$0, continuation);
                c00111.L$0$5f790d9c = p1;
                c00111.L$1 = p2;
                return c00111.invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:23:0x0093  */
            /* JADX WARN: Code duplicated, block: B:29:0x00b0  */
            /* JADX WARN: Code duplicated, block: B:7:0x0038  */
            public final Object invokeSuspend(Object $result) {
                int iIntValue;
                int iIntValue2;
                int iIntValue3;
                Preferences prefs = this.L$0$5f790d9c;
                String token = (String) this.L$1;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                ResultKt.throwOnFailure($result);
                String str = (String) prefs.get(AuthRepositoryImpl.KEY_USER_ID);
                if (str != null) {
                    Integer intOrNull = StringsKt.toIntOrNull(str);
                    if (intOrNull != null) {
                        iIntValue = intOrNull.intValue();
                    } else {
                        iIntValue = 0;
                    }
                } else {
                    iIntValue = 0;
                }
                int userId = iIntValue;
                if (token != null && userId > 0) {
                    String str2 = (String) prefs.get(AuthRepositoryImpl.KEY_USER_NAME);
                    if (str2 == null) {
                        str2 = "";
                    }
                    String str3 = (String) prefs.get(AuthRepositoryImpl.KEY_USER_EMAIL);
                    if (str3 == null) {
                        str3 = "";
                    }
                    String str4 = (String) prefs.get(AuthRepositoryImpl.KEY_USER_AVATAR);
                    String str5 = (String) prefs.get(AuthRepositoryImpl.KEY_USER_PREMIUM);
                    if (str5 != null) {
                        Integer intOrNull2 = StringsKt.toIntOrNull(str5);
                        if (intOrNull2 != null) {
                            iIntValue2 = intOrNull2.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                    } else {
                        iIntValue2 = 0;
                    }
                    String str6 = (String) prefs.get(AuthRepositoryImpl.KEY_USER_POINTS);
                    if (str6 != null) {
                        Integer intOrNull3 = StringsKt.toIntOrNull(str6);
                        if (intOrNull3 != null) {
                            iIntValue3 = intOrNull3.intValue();
                        } else {
                            iIntValue3 = 0;
                        }
                    } else {
                        iIntValue3 = 0;
                    }
                    return new AuthState.LoggedIn(new User(userId, str2, str3, str4, iIntValue2, iIntValue3, (String) prefs.get(AuthRepositoryImpl.KEY_USER_LAST_AD_AT), this.this$0.readAppearance(prefs)), token);
                }
                return AuthState.LoggedOut.INSTANCE;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                C00111 c00111 = new C00111(this.this$0, (Continuation) p3);
                c00111.L$0$5f790d9c = (Preferences) p1;
                c00111.L$1 = (String) p2;
                return c00111.invokeSuspend(Unit.INSTANCE);
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((FlowCollector) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository
    public final Flow<AuthState> observeAuthState() {
        return FlowKt.flow(new C02131(null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository
    /* JADX INFO: renamed from: replacePremiumDevices-BWLJW6A, reason: not valid java name */
    public final Object mo232replacePremiumDevicesBWLJW6A(String email, String password, List<String> list, Continuation<? super Result<User>> continuation) {
        AuthRepositoryImpl$replacePremiumDevices$1 authRepositoryImpl$replacePremiumDevices$1;
        if (continuation instanceof AuthRepositoryImpl$replacePremiumDevices$1) {
            AuthRepositoryImpl$replacePremiumDevices$1 authRepositoryImpl$replacePremiumDevices$2 = (AuthRepositoryImpl$replacePremiumDevices$1) continuation;
            authRepositoryImpl$replacePremiumDevices$1 = authRepositoryImpl$replacePremiumDevices$2;
            if ((authRepositoryImpl$replacePremiumDevices$2.label & Integer.MIN_VALUE) != 0) {
                authRepositoryImpl$replacePremiumDevices$1.label -= Integer.MIN_VALUE;
            } else {
                authRepositoryImpl$replacePremiumDevices$1 = new AuthRepositoryImpl$replacePremiumDevices$1(this, continuation);
            }
        } else {
            authRepositoryImpl$replacePremiumDevices$1 = new AuthRepositoryImpl$replacePremiumDevices$1(this, continuation);
        }
        Object $result = authRepositoryImpl$replacePremiumDevices$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (authRepositoryImpl$replacePremiumDevices$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                AuthRepositoryImpl$replacePremiumDevices$1 authRepositoryImpl$replacePremiumDevices$3 = authRepositoryImpl$replacePremiumDevices$1;
                authRepositoryImpl$replacePremiumDevices$3.L$0 = SpillingKt.nullOutSpilledVariable(email);
                authRepositoryImpl$replacePremiumDevices$1.L$1 = SpillingKt.nullOutSpilledVariable(password);
                authRepositoryImpl$replacePremiumDevices$1.L$2 = SpillingKt.nullOutSpilledVariable(list);
                authRepositoryImpl$replacePremiumDevices$1.label = 1;
                Object objM233loginInternalBWLJW6A = m233loginInternalBWLJW6A(email, password, list, authRepositoryImpl$replacePremiumDevices$3);
                if (objM233loginInternalBWLJW6A == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objM233loginInternalBWLJW6A;
            case 1:
                ResultKt.throwOnFailure($result);
                return ((Result) $result).unbox-impl();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository
    public final boolean consumeNetworkLoginNotice() {
        boolean z = this.pendingNetworkLoginNotice;
        this.pendingNetworkLoginNotice = false;
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x0131  */
    /* JADX WARN: Code duplicated, block: B:27:0x0176 A[Catch: Throwable -> 0x0260, TryCatch #0 {Throwable -> 0x0260, blocks: (B:11:0x006c, B:18:0x00df, B:25:0x016a, B:27:0x0176, B:29:0x0187, B:30:0x019a, B:36:0x022f, B:38:0x0237, B:39:0x0256, B:17:0x00d8, B:24:0x0163, B:35:0x022a), top: B:46:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:38:0x0237 A[Catch: Throwable -> 0x0260, TryCatch #0 {Throwable -> 0x0260, blocks: (B:11:0x006c, B:18:0x00df, B:25:0x016a, B:27:0x0176, B:29:0x0187, B:30:0x019a, B:36:0x022f, B:38:0x0237, B:39:0x0256, B:17:0x00d8, B:24:0x0163, B:35:0x022a), top: B:46:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    /* JADX INFO: renamed from: loginInternal-BWLJW6A, reason: not valid java name */
    public final Object m233loginInternalBWLJW6A(String email, String password, List<String> list, Continuation<? super Result<User>> continuation) {
        AuthRepositoryImpl$loginInternal$1 authRepositoryImpl$loginInternal$1;
        Object obj;
        User user;
        AuthResponseDto response;
        AuthRepositoryImpl $this$loginInternal_BWLJW6A_u24lambda_u240;
        Object objRestoreLocalFrame;
        Object objLogin;
        User user2;
        String localAvatar;
        if (continuation instanceof AuthRepositoryImpl$loginInternal$1) {
            AuthRepositoryImpl$loginInternal$1 authRepositoryImpl$loginInternal$2 = (AuthRepositoryImpl$loginInternal$1) continuation;
            authRepositoryImpl$loginInternal$1 = authRepositoryImpl$loginInternal$2;
            if ((authRepositoryImpl$loginInternal$2.label & Integer.MIN_VALUE) != 0) {
                authRepositoryImpl$loginInternal$1.label -= Integer.MIN_VALUE;
            } else {
                authRepositoryImpl$loginInternal$1 = new AuthRepositoryImpl$loginInternal$1(this, continuation);
            }
        } else {
            authRepositoryImpl$loginInternal$1 = new AuthRepositoryImpl$loginInternal$1(this, continuation);
        }
        Object $result = authRepositoryImpl$loginInternal$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (authRepositoryImpl$loginInternal$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Result.Companion companion = Result.Companion;
                    AuthRepositoryImpl authRepositoryImpl = this;
                    $this$loginInternal_BWLJW6A_u24lambda_u240 = authRepositoryImpl;
                    KawaiiApiService kawaiiApiService = authRepositoryImpl.apiService;
                    AuthRepositoryImpl$loginInternal$1 authRepositoryImpl$loginInternal$3 = authRepositoryImpl$loginInternal$1;
                    authRepositoryImpl$loginInternal$3.L$0 = SpillingKt.nullOutSpilledVariable(email);
                    authRepositoryImpl$loginInternal$1.L$1 = SpillingKt.nullOutSpilledVariable(password);
                    authRepositoryImpl$loginInternal$1.L$2 = SpillingKt.nullOutSpilledVariable(list);
                    authRepositoryImpl$loginInternal$1.L$3$5f790d9c = $this$loginInternal_BWLJW6A_u24lambda_u240;
                    authRepositoryImpl$loginInternal$1.label = 1;
                    objLogin = kawaiiApiService.login(email, password, list, authRepositoryImpl$loginInternal$3);
                    if (objLogin == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    response = (AuthResponseDto) objLogin;
                    $this$loginInternal_BWLJW6A_u24lambda_u240.pendingNetworkLoginNotice = response.getPreviousSessionsClosed();
                    User domain = DtoMappersKt.toDomain(response.getUser());
                    AuthRepositoryImpl$loginInternal$1 authRepositoryImpl$loginInternal$4 = authRepositoryImpl$loginInternal$1;
                    authRepositoryImpl$loginInternal$4.L$0 = SpillingKt.nullOutSpilledVariable(email);
                    authRepositoryImpl$loginInternal$1.L$1 = SpillingKt.nullOutSpilledVariable(password);
                    authRepositoryImpl$loginInternal$1.L$2 = SpillingKt.nullOutSpilledVariable(list);
                    authRepositoryImpl$loginInternal$1.L$3$5f790d9c = $this$loginInternal_BWLJW6A_u24lambda_u240;
                    authRepositoryImpl$loginInternal$1.L$4$5f790d9c = response;
                    authRepositoryImpl$loginInternal$1.label = 2;
                    objRestoreLocalFrame = $this$loginInternal_BWLJW6A_u24lambda_u240.restoreLocalFrame(domain, authRepositoryImpl$loginInternal$4);
                    if (objRestoreLocalFrame == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    user2 = (User) objRestoreLocalFrame;
                    user = user2;
                    if (user2.isPremium() == 0 && (localAvatar = AvatarStorage.INSTANCE.getAvatarPath(user.getId())) != null) {
                        user = User.copy$default$5a04726d(user, 0, null, null, localAvatar, 0, 0, null, null, 247);
                    }
                    authRepositoryImpl$loginInternal$1.L$0 = SpillingKt.nullOutSpilledVariable(email);
                    authRepositoryImpl$loginInternal$1.L$1 = SpillingKt.nullOutSpilledVariable(password);
                    authRepositoryImpl$loginInternal$1.L$2 = SpillingKt.nullOutSpilledVariable(list);
                    authRepositoryImpl$loginInternal$1.L$3$5f790d9c = $this$loginInternal_BWLJW6A_u24lambda_u240;
                    authRepositoryImpl$loginInternal$1.L$4$5f790d9c = response;
                    authRepositoryImpl$loginInternal$1.L$5$5f790d9c = user;
                    authRepositoryImpl$loginInternal$1.label = 3;
                    if (saveAuth$default$11b25ca$637d9d52($this$loginInternal_BWLJW6A_u24lambda_u240, response.getToken(), user, response.getUser().getPremiumEntitlement(), null, authRepositoryImpl$loginInternal$1, 8) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (user.isPremium() > 0) {
                        BuildersKt.launch$default($this$loginInternal_BWLJW6A_u24lambda_u240.applicationScope, (CoroutineContext) null, (CoroutineStart) null, new AuthRepositoryImpl$loginInternal$2$1(response, $this$loginInternal_BWLJW6A_u24lambda_u240, null), 3, (Object) null);
                    }
                    obj = Result.constructor-impl(user);
                    return obj;
                case 1:
                    $this$loginInternal_BWLJW6A_u24lambda_u240 = authRepositoryImpl$loginInternal$1.L$3$5f790d9c;
                    list = (List) authRepositoryImpl$loginInternal$1.L$2;
                    password = (String) authRepositoryImpl$loginInternal$1.L$1;
                    email = (String) authRepositoryImpl$loginInternal$1.L$0;
                    ResultKt.throwOnFailure($result);
                    objLogin = $result;
                    response = (AuthResponseDto) objLogin;
                    $this$loginInternal_BWLJW6A_u24lambda_u240.pendingNetworkLoginNotice = response.getPreviousSessionsClosed();
                    User domain2 = DtoMappersKt.toDomain(response.getUser());
                    AuthRepositoryImpl$loginInternal$1 authRepositoryImpl$loginInternal$5 = authRepositoryImpl$loginInternal$1;
                    authRepositoryImpl$loginInternal$5.L$0 = SpillingKt.nullOutSpilledVariable(email);
                    authRepositoryImpl$loginInternal$1.L$1 = SpillingKt.nullOutSpilledVariable(password);
                    authRepositoryImpl$loginInternal$1.L$2 = SpillingKt.nullOutSpilledVariable(list);
                    authRepositoryImpl$loginInternal$1.L$3$5f790d9c = $this$loginInternal_BWLJW6A_u24lambda_u240;
                    authRepositoryImpl$loginInternal$1.L$4$5f790d9c = response;
                    authRepositoryImpl$loginInternal$1.label = 2;
                    objRestoreLocalFrame = $this$loginInternal_BWLJW6A_u24lambda_u240.restoreLocalFrame(domain2, authRepositoryImpl$loginInternal$5);
                    if (objRestoreLocalFrame == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    user2 = (User) objRestoreLocalFrame;
                    user = user2;
                    if (user2.isPremium() == 0) {
                        user = User.copy$default$5a04726d(user, 0, null, null, localAvatar, 0, 0, null, null, 247);
                    }
                    authRepositoryImpl$loginInternal$1.L$0 = SpillingKt.nullOutSpilledVariable(email);
                    authRepositoryImpl$loginInternal$1.L$1 = SpillingKt.nullOutSpilledVariable(password);
                    authRepositoryImpl$loginInternal$1.L$2 = SpillingKt.nullOutSpilledVariable(list);
                    authRepositoryImpl$loginInternal$1.L$3$5f790d9c = $this$loginInternal_BWLJW6A_u24lambda_u240;
                    authRepositoryImpl$loginInternal$1.L$4$5f790d9c = response;
                    authRepositoryImpl$loginInternal$1.L$5$5f790d9c = user;
                    authRepositoryImpl$loginInternal$1.label = 3;
                    if (saveAuth$default$11b25ca$637d9d52($this$loginInternal_BWLJW6A_u24lambda_u240, response.getToken(), user, response.getUser().getPremiumEntitlement(), null, authRepositoryImpl$loginInternal$1, 8) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (user.isPremium() > 0) {
                        BuildersKt.launch$default($this$loginInternal_BWLJW6A_u24lambda_u240.applicationScope, (CoroutineContext) null, (CoroutineStart) null, new AuthRepositoryImpl$loginInternal$2$1(response, $this$loginInternal_BWLJW6A_u24lambda_u240, null), 3, (Object) null);
                    }
                    obj = Result.constructor-impl(user);
                    return obj;
                case 2:
                    response = authRepositoryImpl$loginInternal$1.L$4$5f790d9c;
                    $this$loginInternal_BWLJW6A_u24lambda_u240 = authRepositoryImpl$loginInternal$1.L$3$5f790d9c;
                    list = (List) authRepositoryImpl$loginInternal$1.L$2;
                    password = (String) authRepositoryImpl$loginInternal$1.L$1;
                    email = (String) authRepositoryImpl$loginInternal$1.L$0;
                    ResultKt.throwOnFailure($result);
                    objRestoreLocalFrame = $result;
                    user2 = (User) objRestoreLocalFrame;
                    user = user2;
                    if (user2.isPremium() == 0) {
                        user = User.copy$default$5a04726d(user, 0, null, null, localAvatar, 0, 0, null, null, 247);
                    }
                    authRepositoryImpl$loginInternal$1.L$0 = SpillingKt.nullOutSpilledVariable(email);
                    authRepositoryImpl$loginInternal$1.L$1 = SpillingKt.nullOutSpilledVariable(password);
                    authRepositoryImpl$loginInternal$1.L$2 = SpillingKt.nullOutSpilledVariable(list);
                    authRepositoryImpl$loginInternal$1.L$3$5f790d9c = $this$loginInternal_BWLJW6A_u24lambda_u240;
                    authRepositoryImpl$loginInternal$1.L$4$5f790d9c = response;
                    authRepositoryImpl$loginInternal$1.L$5$5f790d9c = user;
                    authRepositoryImpl$loginInternal$1.label = 3;
                    if (saveAuth$default$11b25ca$637d9d52($this$loginInternal_BWLJW6A_u24lambda_u240, response.getToken(), user, response.getUser().getPremiumEntitlement(), null, authRepositoryImpl$loginInternal$1, 8) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (user.isPremium() > 0) {
                        BuildersKt.launch$default($this$loginInternal_BWLJW6A_u24lambda_u240.applicationScope, (CoroutineContext) null, (CoroutineStart) null, new AuthRepositoryImpl$loginInternal$2$1(response, $this$loginInternal_BWLJW6A_u24lambda_u240, null), 3, (Object) null);
                    }
                    obj = Result.constructor-impl(user);
                    return obj;
                case 3:
                    user = authRepositoryImpl$loginInternal$1.L$5$5f790d9c;
                    response = authRepositoryImpl$loginInternal$1.L$4$5f790d9c;
                    $this$loginInternal_BWLJW6A_u24lambda_u240 = authRepositoryImpl$loginInternal$1.L$3$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    if (user.isPremium() > 0) {
                        BuildersKt.launch$default($this$loginInternal_BWLJW6A_u24lambda_u240.applicationScope, (CoroutineContext) null, (CoroutineStart) null, new AuthRepositoryImpl$loginInternal$2$1(response, $this$loginInternal_BWLJW6A_u24lambda_u240, null), 3, (Object) null);
                    }
                    obj = Result.constructor-impl(user);
                    return obj;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0127  */
    /* JADX WARN: Code duplicated, block: B:27:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository
    /* JADX INFO: renamed from: register-BWLJW6A, reason: not valid java name */
    public final Object mo235registerBWLJW6A(String name, String email, String password, Continuation<? super Result<User>> continuation) {
        AuthRepositoryImpl$register$1 authRepositoryImpl$register$1;
        Object obj;
        User user;
        AuthResponseDto response;
        AuthRepositoryImpl $this$register_BWLJW6A_u24lambda_u240;
        Object objRestoreLocalFrame;
        Object objRegister;
        if (continuation instanceof AuthRepositoryImpl$register$1) {
            AuthRepositoryImpl$register$1 authRepositoryImpl$register$2 = (AuthRepositoryImpl$register$1) continuation;
            authRepositoryImpl$register$1 = authRepositoryImpl$register$2;
            if ((authRepositoryImpl$register$2.label & Integer.MIN_VALUE) != 0) {
                authRepositoryImpl$register$1.label -= Integer.MIN_VALUE;
            } else {
                authRepositoryImpl$register$1 = new AuthRepositoryImpl$register$1(this, continuation);
            }
        } else {
            authRepositoryImpl$register$1 = new AuthRepositoryImpl$register$1(this, continuation);
        }
        Object $result = authRepositoryImpl$register$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (authRepositoryImpl$register$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Result.Companion companion = Result.Companion;
                    AuthRepositoryImpl authRepositoryImpl = this;
                    $this$register_BWLJW6A_u24lambda_u240 = authRepositoryImpl;
                    KawaiiApiService kawaiiApiService = authRepositoryImpl.apiService;
                    AuthRepositoryImpl$register$1 authRepositoryImpl$register$3 = authRepositoryImpl$register$1;
                    authRepositoryImpl$register$3.L$0 = SpillingKt.nullOutSpilledVariable(name);
                    authRepositoryImpl$register$1.L$1 = SpillingKt.nullOutSpilledVariable(email);
                    authRepositoryImpl$register$1.L$2 = SpillingKt.nullOutSpilledVariable(password);
                    authRepositoryImpl$register$1.L$3 = $this$register_BWLJW6A_u24lambda_u240;
                    authRepositoryImpl$register$1.label = 1;
                    objRegister = kawaiiApiService.register(name, email, password, authRepositoryImpl$register$3);
                    if (objRegister == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    response = (AuthResponseDto) objRegister;
                    User domain = DtoMappersKt.toDomain(response.getUser());
                    AuthRepositoryImpl$register$1 authRepositoryImpl$register$4 = authRepositoryImpl$register$1;
                    authRepositoryImpl$register$4.L$0 = SpillingKt.nullOutSpilledVariable(name);
                    authRepositoryImpl$register$1.L$1 = SpillingKt.nullOutSpilledVariable(email);
                    authRepositoryImpl$register$1.L$2 = SpillingKt.nullOutSpilledVariable(password);
                    authRepositoryImpl$register$1.L$3 = $this$register_BWLJW6A_u24lambda_u240;
                    authRepositoryImpl$register$1.L$4 = response;
                    authRepositoryImpl$register$1.label = 2;
                    objRestoreLocalFrame = $this$register_BWLJW6A_u24lambda_u240.restoreLocalFrame(domain, authRepositoryImpl$register$4);
                    if (objRestoreLocalFrame == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    user = (User) objRestoreLocalFrame;
                    authRepositoryImpl$register$1.L$0 = SpillingKt.nullOutSpilledVariable(name);
                    authRepositoryImpl$register$1.L$1 = SpillingKt.nullOutSpilledVariable(email);
                    authRepositoryImpl$register$1.L$2 = SpillingKt.nullOutSpilledVariable(password);
                    authRepositoryImpl$register$1.L$3 = SpillingKt.nullOutSpilledVariable($this$register_BWLJW6A_u24lambda_u240);
                    authRepositoryImpl$register$1.L$4 = SpillingKt.nullOutSpilledVariable(response);
                    authRepositoryImpl$register$1.L$5$5f790d9c = user;
                    authRepositoryImpl$register$1.label = 3;
                    if (saveAuth$default$11b25ca$637d9d52($this$register_BWLJW6A_u24lambda_u240, response.getToken(), user, response.getUser().getPremiumEntitlement(), null, authRepositoryImpl$register$1, 8) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = Result.constructor-impl(user);
                    return obj;
                case 1:
                    $this$register_BWLJW6A_u24lambda_u240 = (AuthRepositoryImpl) authRepositoryImpl$register$1.L$3;
                    password = (String) authRepositoryImpl$register$1.L$2;
                    email = (String) authRepositoryImpl$register$1.L$1;
                    name = (String) authRepositoryImpl$register$1.L$0;
                    ResultKt.throwOnFailure($result);
                    objRegister = $result;
                    response = (AuthResponseDto) objRegister;
                    User domain2 = DtoMappersKt.toDomain(response.getUser());
                    AuthRepositoryImpl$register$1 authRepositoryImpl$register$5 = authRepositoryImpl$register$1;
                    authRepositoryImpl$register$5.L$0 = SpillingKt.nullOutSpilledVariable(name);
                    authRepositoryImpl$register$1.L$1 = SpillingKt.nullOutSpilledVariable(email);
                    authRepositoryImpl$register$1.L$2 = SpillingKt.nullOutSpilledVariable(password);
                    authRepositoryImpl$register$1.L$3 = $this$register_BWLJW6A_u24lambda_u240;
                    authRepositoryImpl$register$1.L$4 = response;
                    authRepositoryImpl$register$1.label = 2;
                    objRestoreLocalFrame = $this$register_BWLJW6A_u24lambda_u240.restoreLocalFrame(domain2, authRepositoryImpl$register$5);
                    if (objRestoreLocalFrame == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    user = (User) objRestoreLocalFrame;
                    authRepositoryImpl$register$1.L$0 = SpillingKt.nullOutSpilledVariable(name);
                    authRepositoryImpl$register$1.L$1 = SpillingKt.nullOutSpilledVariable(email);
                    authRepositoryImpl$register$1.L$2 = SpillingKt.nullOutSpilledVariable(password);
                    authRepositoryImpl$register$1.L$3 = SpillingKt.nullOutSpilledVariable($this$register_BWLJW6A_u24lambda_u240);
                    authRepositoryImpl$register$1.L$4 = SpillingKt.nullOutSpilledVariable(response);
                    authRepositoryImpl$register$1.L$5$5f790d9c = user;
                    authRepositoryImpl$register$1.label = 3;
                    if (saveAuth$default$11b25ca$637d9d52($this$register_BWLJW6A_u24lambda_u240, response.getToken(), user, response.getUser().getPremiumEntitlement(), null, authRepositoryImpl$register$1, 8) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = Result.constructor-impl(user);
                    return obj;
                case 2:
                    response = (AuthResponseDto) authRepositoryImpl$register$1.L$4;
                    $this$register_BWLJW6A_u24lambda_u240 = (AuthRepositoryImpl) authRepositoryImpl$register$1.L$3;
                    password = (String) authRepositoryImpl$register$1.L$2;
                    email = (String) authRepositoryImpl$register$1.L$1;
                    name = (String) authRepositoryImpl$register$1.L$0;
                    ResultKt.throwOnFailure($result);
                    objRestoreLocalFrame = $result;
                    user = (User) objRestoreLocalFrame;
                    authRepositoryImpl$register$1.L$0 = SpillingKt.nullOutSpilledVariable(name);
                    authRepositoryImpl$register$1.L$1 = SpillingKt.nullOutSpilledVariable(email);
                    authRepositoryImpl$register$1.L$2 = SpillingKt.nullOutSpilledVariable(password);
                    authRepositoryImpl$register$1.L$3 = SpillingKt.nullOutSpilledVariable($this$register_BWLJW6A_u24lambda_u240);
                    authRepositoryImpl$register$1.L$4 = SpillingKt.nullOutSpilledVariable(response);
                    authRepositoryImpl$register$1.L$5$5f790d9c = user;
                    authRepositoryImpl$register$1.label = 3;
                    if (saveAuth$default$11b25ca$637d9d52($this$register_BWLJW6A_u24lambda_u240, response.getToken(), user, response.getUser().getPremiumEntitlement(), null, authRepositoryImpl$register$1, 8) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = Result.constructor-impl(user);
                    return obj;
                case 3:
                    user = authRepositoryImpl$register$1.L$5$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    obj = Result.constructor-impl(user);
                    return obj;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:30:0x0131  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository
    /* JADX INFO: renamed from: logout-IoAF18A, reason: not valid java name */
    public final Object mo236logoutIoAF18A(Continuation<? super Result<Unit>> continuation) {
        AuthRepositoryImpl$logout$1 authRepositoryImpl$logout$1;
        Object obj;
        AuthRepositoryImpl$logout$1 authRepositoryImpl$logout$2;
        SessionSnapshot session;
        Object objCaptureSession;
        KawaiiApiService kawaiiApiService;
        String token;
        AuthRepositoryImpl$logout$1 authRepositoryImpl$logout$3;
        if (continuation instanceof AuthRepositoryImpl$logout$1) {
            AuthRepositoryImpl$logout$1 authRepositoryImpl$logout$4 = (AuthRepositoryImpl$logout$1) continuation;
            authRepositoryImpl$logout$1 = authRepositoryImpl$logout$4;
            if ((authRepositoryImpl$logout$4.label & Integer.MIN_VALUE) != 0) {
                authRepositoryImpl$logout$1.label -= Integer.MIN_VALUE;
            } else {
                authRepositoryImpl$logout$1 = new AuthRepositoryImpl$logout$1(this, continuation);
            }
        } else {
            authRepositoryImpl$logout$1 = new AuthRepositoryImpl$logout$1(this, continuation);
        }
        Object $result = authRepositoryImpl$logout$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                switch (authRepositoryImpl$logout$1.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        Result.Companion companion = Result.Companion;
                        AuthRepositoryImpl authRepositoryImpl = this;
                        continuation = authRepositoryImpl;
                        AuthRepositoryImpl$logout$1 authRepositoryImpl$logout$5 = authRepositoryImpl$logout$1;
                        authRepositoryImpl$logout$5.L$0 = continuation;
                        authRepositoryImpl$logout$1.label = 1;
                        objCaptureSession = authRepositoryImpl.captureSession(authRepositoryImpl$logout$5);
                        if (objCaptureSession == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        session = (SessionSnapshot) objCaptureSession;
                        Continuation<? super Result<Unit>> continuation2 = continuation;
                        Result.Companion companion2 = Result.Companion;
                        kawaiiApiService = continuation2.apiService;
                        token = session.getToken();
                        authRepositoryImpl$logout$3 = authRepositoryImpl$logout$1;
                        authRepositoryImpl$logout$3.L$0 = continuation;
                        authRepositoryImpl$logout$1.L$1 = session;
                        authRepositoryImpl$logout$1.L$2 = SpillingKt.nullOutSpilledVariable(continuation2);
                        authRepositoryImpl$logout$1.label = 2;
                        if (kawaiiApiService.logout(token, authRepositoryImpl$logout$3) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Result.constructor-impl(Unit.INSTANCE);
                        authRepositoryImpl$logout$2 = authRepositoryImpl$logout$1;
                        authRepositoryImpl$logout$2.L$0 = SpillingKt.nullOutSpilledVariable(continuation);
                        authRepositoryImpl$logout$1.L$1 = SpillingKt.nullOutSpilledVariable(session);
                        authRepositoryImpl$logout$1.L$2 = null;
                        authRepositoryImpl$logout$1.label = 3;
                        if (continuation.clearAuth(session, authRepositoryImpl$logout$2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj = Result.constructor-impl(Unit.INSTANCE);
                        return obj;
                    case 1:
                        continuation = (AuthRepositoryImpl) authRepositoryImpl$logout$1.L$0;
                        ResultKt.throwOnFailure($result);
                        objCaptureSession = $result;
                        session = (SessionSnapshot) objCaptureSession;
                        Continuation<? super Result<Unit>> continuation3 = continuation;
                        Result.Companion companion3 = Result.Companion;
                        kawaiiApiService = continuation3.apiService;
                        token = session.getToken();
                        authRepositoryImpl$logout$3 = authRepositoryImpl$logout$1;
                        authRepositoryImpl$logout$3.L$0 = continuation;
                        authRepositoryImpl$logout$1.L$1 = session;
                        authRepositoryImpl$logout$1.L$2 = SpillingKt.nullOutSpilledVariable(continuation3);
                        authRepositoryImpl$logout$1.label = 2;
                        if (kawaiiApiService.logout(token, authRepositoryImpl$logout$3) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Result.constructor-impl(Unit.INSTANCE);
                        authRepositoryImpl$logout$2 = authRepositoryImpl$logout$1;
                        authRepositoryImpl$logout$2.L$0 = SpillingKt.nullOutSpilledVariable(continuation);
                        authRepositoryImpl$logout$1.L$1 = SpillingKt.nullOutSpilledVariable(session);
                        authRepositoryImpl$logout$1.L$2 = null;
                        authRepositoryImpl$logout$1.label = 3;
                        if (continuation.clearAuth(session, authRepositoryImpl$logout$2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj = Result.constructor-impl(Unit.INSTANCE);
                        return obj;
                    case 2:
                        session = (SessionSnapshot) authRepositoryImpl$logout$1.L$1;
                        continuation = (AuthRepositoryImpl) authRepositoryImpl$logout$1.L$0;
                        ResultKt.throwOnFailure($result);
                        Result.constructor-impl(Unit.INSTANCE);
                        authRepositoryImpl$logout$2 = authRepositoryImpl$logout$1;
                        authRepositoryImpl$logout$2.L$0 = SpillingKt.nullOutSpilledVariable(continuation);
                        authRepositoryImpl$logout$1.L$1 = SpillingKt.nullOutSpilledVariable(session);
                        authRepositoryImpl$logout$1.L$2 = null;
                        authRepositoryImpl$logout$1.label = 3;
                        if (continuation.clearAuth(session, authRepositoryImpl$logout$2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj = Result.constructor-impl(Unit.INSTANCE);
                        return obj;
                    case 3:
                        ResultKt.throwOnFailure($result);
                        obj = Result.constructor-impl(Unit.INSTANCE);
                        return obj;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        } catch (Throwable th2) {
            Result.Companion companion5 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:28:0x0111  */
    /* JADX WARN: Code duplicated, block: B:34:0x0142 A[Catch: Throwable -> 0x0270, TRY_LEAVE, TryCatch #0 {Throwable -> 0x0270, blocks: (B:11:0x006f, B:18:0x00a2, B:25:0x00e6, B:32:0x0136, B:34:0x0142, B:41:0x01a3, B:43:0x01b4, B:44:0x01bf, B:46:0x01cb, B:51:0x01db, B:52:0x01ee, B:54:0x01fd, B:58:0x0209, B:64:0x0267, B:17:0x009b, B:24:0x00df, B:31:0x012f, B:40:0x019c, B:63:0x0262), top: B:71:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0174  */
    /* JADX WARN: Code duplicated, block: B:43:0x01b4 A[Catch: Throwable -> 0x0270, TryCatch #0 {Throwable -> 0x0270, blocks: (B:11:0x006f, B:18:0x00a2, B:25:0x00e6, B:32:0x0136, B:34:0x0142, B:41:0x01a3, B:43:0x01b4, B:44:0x01bf, B:46:0x01cb, B:51:0x01db, B:52:0x01ee, B:54:0x01fd, B:58:0x0209, B:64:0x0267, B:17:0x009b, B:24:0x00df, B:31:0x012f, B:40:0x019c, B:63:0x0262), top: B:71:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x01cb A[Catch: Throwable -> 0x0270, TryCatch #0 {Throwable -> 0x0270, blocks: (B:11:0x006f, B:18:0x00a2, B:25:0x00e6, B:32:0x0136, B:34:0x0142, B:41:0x01a3, B:43:0x01b4, B:44:0x01bf, B:46:0x01cb, B:51:0x01db, B:52:0x01ee, B:54:0x01fd, B:58:0x0209, B:64:0x0267, B:17:0x009b, B:24:0x00df, B:31:0x012f, B:40:0x019c, B:63:0x0262), top: B:71:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:51:0x01db A[Catch: Throwable -> 0x0270, TryCatch #0 {Throwable -> 0x0270, blocks: (B:11:0x006f, B:18:0x00a2, B:25:0x00e6, B:32:0x0136, B:34:0x0142, B:41:0x01a3, B:43:0x01b4, B:44:0x01bf, B:46:0x01cb, B:51:0x01db, B:52:0x01ee, B:54:0x01fd, B:58:0x0209, B:64:0x0267, B:17:0x009b, B:24:0x00df, B:31:0x012f, B:40:0x019c, B:63:0x0262), top: B:71:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x01fd A[Catch: Throwable -> 0x0270, TryCatch #0 {Throwable -> 0x0270, blocks: (B:11:0x006f, B:18:0x00a2, B:25:0x00e6, B:32:0x0136, B:34:0x0142, B:41:0x01a3, B:43:0x01b4, B:44:0x01bf, B:46:0x01cb, B:51:0x01db, B:52:0x01ee, B:54:0x01fd, B:58:0x0209, B:64:0x0267, B:17:0x009b, B:24:0x00df, B:31:0x012f, B:40:0x019c, B:63:0x0262), top: B:71:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0204  */
    /* JADX WARN: Code duplicated, block: B:60:0x023a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository
    /* JADX INFO: renamed from: getUserData-IoAF18A, reason: not valid java name */
    public final Object mo237getUserDataIoAF18A(Continuation<? super Result<User>> continuation) {
        AuthRepositoryImpl$getUserData$1 authRepositoryImpl$getUserData$1;
        Object obj;
        User user;
        UserDto userDto;
        SessionSnapshot session;
        AuthRepositoryImpl $this$getUserData_IoAF18A_u24lambda_u240;
        Object objFirst;
        Object objRestoreLocalFrame;
        Object userData;
        Object objCaptureSession;
        AuthRepositoryImpl authRepositoryImpl;
        User user2;
        SessionSnapshot sessionSnapshot;
        String premiumEntitlement;
        boolean z;
        AuthRepositoryImpl$getUserData$1 authRepositoryImpl$getUserData$2;
        String avatarPath;
        String localAvatar;
        String str;
        boolean z2;
        User user3;
        if (continuation instanceof AuthRepositoryImpl$getUserData$1) {
            AuthRepositoryImpl$getUserData$1 authRepositoryImpl$getUserData$3 = (AuthRepositoryImpl$getUserData$1) continuation;
            authRepositoryImpl$getUserData$1 = authRepositoryImpl$getUserData$3;
            if ((authRepositoryImpl$getUserData$3.label & Integer.MIN_VALUE) != 0) {
                authRepositoryImpl$getUserData$1.label -= Integer.MIN_VALUE;
            } else {
                authRepositoryImpl$getUserData$1 = new AuthRepositoryImpl$getUserData$1(this, continuation);
            }
        } else {
            authRepositoryImpl$getUserData$1 = new AuthRepositoryImpl$getUserData$1(this, continuation);
        }
        Object $result = authRepositoryImpl$getUserData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (authRepositoryImpl$getUserData$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Result.Companion companion = Result.Companion;
                    AuthRepositoryImpl authRepositoryImpl2 = this;
                    $this$getUserData_IoAF18A_u24lambda_u240 = authRepositoryImpl2;
                    AuthRepositoryImpl$getUserData$1 authRepositoryImpl$getUserData$4 = authRepositoryImpl$getUserData$1;
                    authRepositoryImpl$getUserData$4.L$0 = $this$getUserData_IoAF18A_u24lambda_u240;
                    authRepositoryImpl$getUserData$1.label = 1;
                    objCaptureSession = authRepositoryImpl2.captureSession(authRepositoryImpl$getUserData$4);
                    if (objCaptureSession == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    session = (SessionSnapshot) objCaptureSession;
                    KawaiiApiService kawaiiApiService = $this$getUserData_IoAF18A_u24lambda_u240.apiService;
                    String token = session.getToken();
                    AuthRepositoryImpl$getUserData$1 authRepositoryImpl$getUserData$5 = authRepositoryImpl$getUserData$1;
                    authRepositoryImpl$getUserData$5.L$0 = $this$getUserData_IoAF18A_u24lambda_u240;
                    authRepositoryImpl$getUserData$1.L$1 = session;
                    authRepositoryImpl$getUserData$1.label = 2;
                    userData = kawaiiApiService.getUserData(token, authRepositoryImpl$getUserData$5);
                    if (userData == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    userDto = (UserDto) userData;
                    User domain = DtoMappersKt.toDomain(userDto);
                    AuthRepositoryImpl$getUserData$1 authRepositoryImpl$getUserData$6 = authRepositoryImpl$getUserData$1;
                    authRepositoryImpl$getUserData$6.L$0 = $this$getUserData_IoAF18A_u24lambda_u240;
                    authRepositoryImpl$getUserData$1.L$1 = session;
                    authRepositoryImpl$getUserData$1.L$2 = userDto;
                    authRepositoryImpl$getUserData$1.label = 3;
                    objRestoreLocalFrame = $this$getUserData_IoAF18A_u24lambda_u240.restoreLocalFrame(domain, authRepositoryImpl$getUserData$6);
                    if (objRestoreLocalFrame == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    user3 = (User) objRestoreLocalFrame;
                    user = user3;
                    if (user3.isPremium() == 0) {
                        Flow data = $this$getUserData_IoAF18A_u24lambda_u240.dataStore.getData();
                        AuthRepositoryImpl$getUserData$1 authRepositoryImpl$getUserData$7 = authRepositoryImpl$getUserData$1;
                        authRepositoryImpl$getUserData$7.L$0 = $this$getUserData_IoAF18A_u24lambda_u240;
                        authRepositoryImpl$getUserData$1.L$1 = session;
                        authRepositoryImpl$getUserData$1.L$2 = userDto;
                        authRepositoryImpl$getUserData$1.L$3$5f790d9c = user;
                        authRepositoryImpl$getUserData$1.label = 4;
                        objFirst = FlowKt.first(data, authRepositoryImpl$getUserData$7);
                        if (objFirst == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        avatarPath = (String) ((Preferences) objFirst).get(KEY_USER_AVATAR);
                        if (avatarPath == null) {
                            avatarPath = AvatarStorage.INSTANCE.getAvatarPath(user.getId());
                        }
                        localAvatar = avatarPath;
                        str = avatarPath;
                        if (str != null || StringsKt.isBlank(str)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            user = User.copy$default$5a04726d(user, 0, null, null, localAvatar, 0, 0, null, null, 247);
                        }
                    }
                    authRepositoryImpl = $this$getUserData_IoAF18A_u24lambda_u240;
                    user2 = user;
                    sessionSnapshot = session;
                    premiumEntitlement = userDto.getPremiumEntitlement();
                    if (userDto.getPremiumEntitlement() == null || userDto.isPremium() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    authRepositoryImpl$getUserData$2 = authRepositoryImpl$getUserData$1;
                    authRepositoryImpl$getUserData$2.L$0 = SpillingKt.nullOutSpilledVariable($this$getUserData_IoAF18A_u24lambda_u240);
                    authRepositoryImpl$getUserData$1.L$1 = SpillingKt.nullOutSpilledVariable(session);
                    authRepositoryImpl$getUserData$1.L$2 = SpillingKt.nullOutSpilledVariable(userDto);
                    authRepositoryImpl$getUserData$1.L$3$5f790d9c = user;
                    authRepositoryImpl$getUserData$1.label = 5;
                    if (authRepositoryImpl.saveUser(user2, sessionSnapshot, premiumEntitlement, z, authRepositoryImpl$getUserData$2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = Result.constructor-impl(user);
                    return obj;
                case 1:
                    $this$getUserData_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl) authRepositoryImpl$getUserData$1.L$0;
                    ResultKt.throwOnFailure($result);
                    objCaptureSession = $result;
                    session = (SessionSnapshot) objCaptureSession;
                    KawaiiApiService kawaiiApiService2 = $this$getUserData_IoAF18A_u24lambda_u240.apiService;
                    String token2 = session.getToken();
                    AuthRepositoryImpl$getUserData$1 authRepositoryImpl$getUserData$8 = authRepositoryImpl$getUserData$1;
                    authRepositoryImpl$getUserData$8.L$0 = $this$getUserData_IoAF18A_u24lambda_u240;
                    authRepositoryImpl$getUserData$1.L$1 = session;
                    authRepositoryImpl$getUserData$1.label = 2;
                    userData = kawaiiApiService2.getUserData(token2, authRepositoryImpl$getUserData$8);
                    if (userData == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    userDto = (UserDto) userData;
                    User domain2 = DtoMappersKt.toDomain(userDto);
                    AuthRepositoryImpl$getUserData$1 authRepositoryImpl$getUserData$9 = authRepositoryImpl$getUserData$1;
                    authRepositoryImpl$getUserData$9.L$0 = $this$getUserData_IoAF18A_u24lambda_u240;
                    authRepositoryImpl$getUserData$1.L$1 = session;
                    authRepositoryImpl$getUserData$1.L$2 = userDto;
                    authRepositoryImpl$getUserData$1.label = 3;
                    objRestoreLocalFrame = $this$getUserData_IoAF18A_u24lambda_u240.restoreLocalFrame(domain2, authRepositoryImpl$getUserData$9);
                    if (objRestoreLocalFrame == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    user3 = (User) objRestoreLocalFrame;
                    user = user3;
                    if (user3.isPremium() == 0) {
                        Flow data2 = $this$getUserData_IoAF18A_u24lambda_u240.dataStore.getData();
                        AuthRepositoryImpl$getUserData$1 authRepositoryImpl$getUserData$10 = authRepositoryImpl$getUserData$1;
                        authRepositoryImpl$getUserData$10.L$0 = $this$getUserData_IoAF18A_u24lambda_u240;
                        authRepositoryImpl$getUserData$1.L$1 = session;
                        authRepositoryImpl$getUserData$1.L$2 = userDto;
                        authRepositoryImpl$getUserData$1.L$3$5f790d9c = user;
                        authRepositoryImpl$getUserData$1.label = 4;
                        objFirst = FlowKt.first(data2, authRepositoryImpl$getUserData$10);
                        if (objFirst == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        avatarPath = (String) ((Preferences) objFirst).get(KEY_USER_AVATAR);
                        if (avatarPath == null) {
                            avatarPath = AvatarStorage.INSTANCE.getAvatarPath(user.getId());
                        }
                        localAvatar = avatarPath;
                        str = avatarPath;
                        if (str != null) {
                            z2 = true;
                        } else {
                            z2 = true;
                        }
                        if (!z2) {
                            user = User.copy$default$5a04726d(user, 0, null, null, localAvatar, 0, 0, null, null, 247);
                        }
                    }
                    authRepositoryImpl = $this$getUserData_IoAF18A_u24lambda_u240;
                    user2 = user;
                    sessionSnapshot = session;
                    premiumEntitlement = userDto.getPremiumEntitlement();
                    if (userDto.getPremiumEntitlement() == null) {
                        z = true;
                    } else {
                        z = true;
                    }
                    authRepositoryImpl$getUserData$2 = authRepositoryImpl$getUserData$1;
                    authRepositoryImpl$getUserData$2.L$0 = SpillingKt.nullOutSpilledVariable($this$getUserData_IoAF18A_u24lambda_u240);
                    authRepositoryImpl$getUserData$1.L$1 = SpillingKt.nullOutSpilledVariable(session);
                    authRepositoryImpl$getUserData$1.L$2 = SpillingKt.nullOutSpilledVariable(userDto);
                    authRepositoryImpl$getUserData$1.L$3$5f790d9c = user;
                    authRepositoryImpl$getUserData$1.label = 5;
                    if (authRepositoryImpl.saveUser(user2, sessionSnapshot, premiumEntitlement, z, authRepositoryImpl$getUserData$2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = Result.constructor-impl(user);
                    return obj;
                case 2:
                    session = (SessionSnapshot) authRepositoryImpl$getUserData$1.L$1;
                    $this$getUserData_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl) authRepositoryImpl$getUserData$1.L$0;
                    ResultKt.throwOnFailure($result);
                    userData = $result;
                    userDto = (UserDto) userData;
                    User domain3 = DtoMappersKt.toDomain(userDto);
                    AuthRepositoryImpl$getUserData$1 authRepositoryImpl$getUserData$11 = authRepositoryImpl$getUserData$1;
                    authRepositoryImpl$getUserData$11.L$0 = $this$getUserData_IoAF18A_u24lambda_u240;
                    authRepositoryImpl$getUserData$1.L$1 = session;
                    authRepositoryImpl$getUserData$1.L$2 = userDto;
                    authRepositoryImpl$getUserData$1.label = 3;
                    objRestoreLocalFrame = $this$getUserData_IoAF18A_u24lambda_u240.restoreLocalFrame(domain3, authRepositoryImpl$getUserData$11);
                    if (objRestoreLocalFrame == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    user3 = (User) objRestoreLocalFrame;
                    user = user3;
                    if (user3.isPremium() == 0) {
                        Flow data3 = $this$getUserData_IoAF18A_u24lambda_u240.dataStore.getData();
                        AuthRepositoryImpl$getUserData$1 authRepositoryImpl$getUserData$12 = authRepositoryImpl$getUserData$1;
                        authRepositoryImpl$getUserData$12.L$0 = $this$getUserData_IoAF18A_u24lambda_u240;
                        authRepositoryImpl$getUserData$1.L$1 = session;
                        authRepositoryImpl$getUserData$1.L$2 = userDto;
                        authRepositoryImpl$getUserData$1.L$3$5f790d9c = user;
                        authRepositoryImpl$getUserData$1.label = 4;
                        objFirst = FlowKt.first(data3, authRepositoryImpl$getUserData$12);
                        if (objFirst == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        avatarPath = (String) ((Preferences) objFirst).get(KEY_USER_AVATAR);
                        if (avatarPath == null) {
                            avatarPath = AvatarStorage.INSTANCE.getAvatarPath(user.getId());
                        }
                        localAvatar = avatarPath;
                        str = avatarPath;
                        if (str != null) {
                            z2 = true;
                        } else {
                            z2 = true;
                        }
                        if (!z2) {
                            user = User.copy$default$5a04726d(user, 0, null, null, localAvatar, 0, 0, null, null, 247);
                        }
                    }
                    authRepositoryImpl = $this$getUserData_IoAF18A_u24lambda_u240;
                    user2 = user;
                    sessionSnapshot = session;
                    premiumEntitlement = userDto.getPremiumEntitlement();
                    if (userDto.getPremiumEntitlement() == null) {
                        z = true;
                    } else {
                        z = true;
                    }
                    authRepositoryImpl$getUserData$2 = authRepositoryImpl$getUserData$1;
                    authRepositoryImpl$getUserData$2.L$0 = SpillingKt.nullOutSpilledVariable($this$getUserData_IoAF18A_u24lambda_u240);
                    authRepositoryImpl$getUserData$1.L$1 = SpillingKt.nullOutSpilledVariable(session);
                    authRepositoryImpl$getUserData$1.L$2 = SpillingKt.nullOutSpilledVariable(userDto);
                    authRepositoryImpl$getUserData$1.L$3$5f790d9c = user;
                    authRepositoryImpl$getUserData$1.label = 5;
                    if (authRepositoryImpl.saveUser(user2, sessionSnapshot, premiumEntitlement, z, authRepositoryImpl$getUserData$2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = Result.constructor-impl(user);
                    return obj;
                case 3:
                    userDto = (UserDto) authRepositoryImpl$getUserData$1.L$2;
                    session = (SessionSnapshot) authRepositoryImpl$getUserData$1.L$1;
                    $this$getUserData_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl) authRepositoryImpl$getUserData$1.L$0;
                    ResultKt.throwOnFailure($result);
                    objRestoreLocalFrame = $result;
                    user3 = (User) objRestoreLocalFrame;
                    user = user3;
                    if (user3.isPremium() == 0) {
                        Flow data4 = $this$getUserData_IoAF18A_u24lambda_u240.dataStore.getData();
                        AuthRepositoryImpl$getUserData$1 authRepositoryImpl$getUserData$13 = authRepositoryImpl$getUserData$1;
                        authRepositoryImpl$getUserData$13.L$0 = $this$getUserData_IoAF18A_u24lambda_u240;
                        authRepositoryImpl$getUserData$1.L$1 = session;
                        authRepositoryImpl$getUserData$1.L$2 = userDto;
                        authRepositoryImpl$getUserData$1.L$3$5f790d9c = user;
                        authRepositoryImpl$getUserData$1.label = 4;
                        objFirst = FlowKt.first(data4, authRepositoryImpl$getUserData$13);
                        if (objFirst == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        avatarPath = (String) ((Preferences) objFirst).get(KEY_USER_AVATAR);
                        if (avatarPath == null) {
                            avatarPath = AvatarStorage.INSTANCE.getAvatarPath(user.getId());
                        }
                        localAvatar = avatarPath;
                        str = avatarPath;
                        if (str != null) {
                            z2 = true;
                        } else {
                            z2 = true;
                        }
                        if (!z2) {
                            user = User.copy$default$5a04726d(user, 0, null, null, localAvatar, 0, 0, null, null, 247);
                        }
                    }
                    authRepositoryImpl = $this$getUserData_IoAF18A_u24lambda_u240;
                    user2 = user;
                    sessionSnapshot = session;
                    premiumEntitlement = userDto.getPremiumEntitlement();
                    if (userDto.getPremiumEntitlement() == null) {
                        z = true;
                    } else {
                        z = true;
                    }
                    authRepositoryImpl$getUserData$2 = authRepositoryImpl$getUserData$1;
                    authRepositoryImpl$getUserData$2.L$0 = SpillingKt.nullOutSpilledVariable($this$getUserData_IoAF18A_u24lambda_u240);
                    authRepositoryImpl$getUserData$1.L$1 = SpillingKt.nullOutSpilledVariable(session);
                    authRepositoryImpl$getUserData$1.L$2 = SpillingKt.nullOutSpilledVariable(userDto);
                    authRepositoryImpl$getUserData$1.L$3$5f790d9c = user;
                    authRepositoryImpl$getUserData$1.label = 5;
                    if (authRepositoryImpl.saveUser(user2, sessionSnapshot, premiumEntitlement, z, authRepositoryImpl$getUserData$2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = Result.constructor-impl(user);
                    return obj;
                case 4:
                    user = authRepositoryImpl$getUserData$1.L$3$5f790d9c;
                    userDto = (UserDto) authRepositoryImpl$getUserData$1.L$2;
                    session = (SessionSnapshot) authRepositoryImpl$getUserData$1.L$1;
                    $this$getUserData_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl) authRepositoryImpl$getUserData$1.L$0;
                    ResultKt.throwOnFailure($result);
                    objFirst = $result;
                    avatarPath = (String) ((Preferences) objFirst).get(KEY_USER_AVATAR);
                    if (avatarPath == null) {
                        avatarPath = AvatarStorage.INSTANCE.getAvatarPath(user.getId());
                    }
                    localAvatar = avatarPath;
                    str = avatarPath;
                    if (str != null) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (!z2) {
                        user = User.copy$default$5a04726d(user, 0, null, null, localAvatar, 0, 0, null, null, 247);
                    }
                    authRepositoryImpl = $this$getUserData_IoAF18A_u24lambda_u240;
                    user2 = user;
                    sessionSnapshot = session;
                    premiumEntitlement = userDto.getPremiumEntitlement();
                    if (userDto.getPremiumEntitlement() == null) {
                        z = true;
                    } else {
                        z = true;
                    }
                    authRepositoryImpl$getUserData$2 = authRepositoryImpl$getUserData$1;
                    authRepositoryImpl$getUserData$2.L$0 = SpillingKt.nullOutSpilledVariable($this$getUserData_IoAF18A_u24lambda_u240);
                    authRepositoryImpl$getUserData$1.L$1 = SpillingKt.nullOutSpilledVariable(session);
                    authRepositoryImpl$getUserData$1.L$2 = SpillingKt.nullOutSpilledVariable(userDto);
                    authRepositoryImpl$getUserData$1.L$3$5f790d9c = user;
                    authRepositoryImpl$getUserData$1.label = 5;
                    if (authRepositoryImpl.saveUser(user2, sessionSnapshot, premiumEntitlement, z, authRepositoryImpl$getUserData$2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = Result.constructor-impl(user);
                    return obj;
                case 5:
                    user = authRepositoryImpl$getUserData$1.L$3$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    obj = Result.constructor-impl(user);
                    return obj;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x009c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository
    public final Object updateLocalUser(User user, Continuation<? super Unit> continuation) {
        C02261 c02261;
        if (continuation instanceof C02261) {
            C02261 c02262 = (C02261) continuation;
            c02261 = c02262;
            if ((c02262.label & Integer.MIN_VALUE) != 0) {
                c02261.label -= Integer.MIN_VALUE;
            } else {
                c02261 = new C02261(continuation);
            }
        } else {
            c02261 = new C02261(continuation);
        }
        Object $result = c02261.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c02261.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                C02261 c02263 = c02261;
                c02263.L$0 = user;
                c02261.label = 1;
                if (ensureTokenLoaded(c02263) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                c02261.L$0 = SpillingKt.nullOutSpilledVariable(user);
                c02261.label = 2;
                if (saveUser$default$2171806a$16479506(this, user, null, null, false, c02261, 14) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                user = (User) c02261.L$0;
                ResultKt.throwOnFailure($result);
                c02261.L$0 = SpillingKt.nullOutSpilledVariable(user);
                c02261.label = 2;
                if (saveUser$default$2171806a$16479506(this, user, null, null, false, c02261, 14) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:112:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:118:0x072e  */
    /* JADX WARN: Code duplicated, block: B:21:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:27:0x0130 A[Catch: Throwable -> 0x0773, TryCatch #1 {Throwable -> 0x0773, blocks: (B:11:0x0087, B:18:0x00c9, B:25:0x011d, B:27:0x0130, B:29:0x0137, B:32:0x014b, B:34:0x015c, B:36:0x0163, B:39:0x016e, B:41:0x0181, B:42:0x0191, B:43:0x0192, B:49:0x0245, B:55:0x02e6, B:61:0x039c, B:63:0x03ac, B:65:0x03b3, B:67:0x03bb, B:74:0x0463, B:75:0x0469, B:123:0x076c, B:77:0x0473, B:78:0x047c, B:80:0x0481, B:82:0x0490, B:84:0x0499, B:85:0x04a9, B:86:0x04aa, B:92:0x0515, B:98:0x05b1, B:104:0x063e, B:105:0x0644, B:107:0x064e, B:108:0x0657, B:109:0x0658, B:116:0x06da, B:30:0x013d, B:31:0x014a, B:17:0x00c2, B:24:0x0116, B:48:0x0240, B:54:0x02e1, B:60:0x0397, B:73:0x045c, B:91:0x0510, B:97:0x05ac, B:103:0x0639, B:115:0x06d3, B:121:0x0765), top: B:130:0x0042, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0137 A[Catch: Throwable -> 0x0773, TryCatch #1 {Throwable -> 0x0773, blocks: (B:11:0x0087, B:18:0x00c9, B:25:0x011d, B:27:0x0130, B:29:0x0137, B:32:0x014b, B:34:0x015c, B:36:0x0163, B:39:0x016e, B:41:0x0181, B:42:0x0191, B:43:0x0192, B:49:0x0245, B:55:0x02e6, B:61:0x039c, B:63:0x03ac, B:65:0x03b3, B:67:0x03bb, B:74:0x0463, B:75:0x0469, B:123:0x076c, B:77:0x0473, B:78:0x047c, B:80:0x0481, B:82:0x0490, B:84:0x0499, B:85:0x04a9, B:86:0x04aa, B:92:0x0515, B:98:0x05b1, B:104:0x063e, B:105:0x0644, B:107:0x064e, B:108:0x0657, B:109:0x0658, B:116:0x06da, B:30:0x013d, B:31:0x014a, B:17:0x00c2, B:24:0x0116, B:48:0x0240, B:54:0x02e1, B:60:0x0397, B:73:0x045c, B:91:0x0510, B:97:0x05ac, B:103:0x0639, B:115:0x06d3, B:121:0x0765), top: B:130:0x0042, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x015c A[Catch: Throwable -> 0x0773, TryCatch #1 {Throwable -> 0x0773, blocks: (B:11:0x0087, B:18:0x00c9, B:25:0x011d, B:27:0x0130, B:29:0x0137, B:32:0x014b, B:34:0x015c, B:36:0x0163, B:39:0x016e, B:41:0x0181, B:42:0x0191, B:43:0x0192, B:49:0x0245, B:55:0x02e6, B:61:0x039c, B:63:0x03ac, B:65:0x03b3, B:67:0x03bb, B:74:0x0463, B:75:0x0469, B:123:0x076c, B:77:0x0473, B:78:0x047c, B:80:0x0481, B:82:0x0490, B:84:0x0499, B:85:0x04a9, B:86:0x04aa, B:92:0x0515, B:98:0x05b1, B:104:0x063e, B:105:0x0644, B:107:0x064e, B:108:0x0657, B:109:0x0658, B:116:0x06da, B:30:0x013d, B:31:0x014a, B:17:0x00c2, B:24:0x0116, B:48:0x0240, B:54:0x02e1, B:60:0x0397, B:73:0x045c, B:91:0x0510, B:97:0x05ac, B:103:0x0639, B:115:0x06d3, B:121:0x0765), top: B:130:0x0042, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0163 A[Catch: Throwable -> 0x0773, TryCatch #1 {Throwable -> 0x0773, blocks: (B:11:0x0087, B:18:0x00c9, B:25:0x011d, B:27:0x0130, B:29:0x0137, B:32:0x014b, B:34:0x015c, B:36:0x0163, B:39:0x016e, B:41:0x0181, B:42:0x0191, B:43:0x0192, B:49:0x0245, B:55:0x02e6, B:61:0x039c, B:63:0x03ac, B:65:0x03b3, B:67:0x03bb, B:74:0x0463, B:75:0x0469, B:123:0x076c, B:77:0x0473, B:78:0x047c, B:80:0x0481, B:82:0x0490, B:84:0x0499, B:85:0x04a9, B:86:0x04aa, B:92:0x0515, B:98:0x05b1, B:104:0x063e, B:105:0x0644, B:107:0x064e, B:108:0x0657, B:109:0x0658, B:116:0x06da, B:30:0x013d, B:31:0x014a, B:17:0x00c2, B:24:0x0116, B:48:0x0240, B:54:0x02e1, B:60:0x0397, B:73:0x045c, B:91:0x0510, B:97:0x05ac, B:103:0x0639, B:115:0x06d3, B:121:0x0765), top: B:130:0x0042, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0169  */
    /* JADX WARN: Code duplicated, block: B:39:0x016e A[Catch: Throwable -> 0x0773, TryCatch #1 {Throwable -> 0x0773, blocks: (B:11:0x0087, B:18:0x00c9, B:25:0x011d, B:27:0x0130, B:29:0x0137, B:32:0x014b, B:34:0x015c, B:36:0x0163, B:39:0x016e, B:41:0x0181, B:42:0x0191, B:43:0x0192, B:49:0x0245, B:55:0x02e6, B:61:0x039c, B:63:0x03ac, B:65:0x03b3, B:67:0x03bb, B:74:0x0463, B:75:0x0469, B:123:0x076c, B:77:0x0473, B:78:0x047c, B:80:0x0481, B:82:0x0490, B:84:0x0499, B:85:0x04a9, B:86:0x04aa, B:92:0x0515, B:98:0x05b1, B:104:0x063e, B:105:0x0644, B:107:0x064e, B:108:0x0657, B:109:0x0658, B:116:0x06da, B:30:0x013d, B:31:0x014a, B:17:0x00c2, B:24:0x0116, B:48:0x0240, B:54:0x02e1, B:60:0x0397, B:73:0x045c, B:91:0x0510, B:97:0x05ac, B:103:0x0639, B:115:0x06d3, B:121:0x0765), top: B:130:0x0042, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0181 A[Catch: Throwable -> 0x0773, TryCatch #1 {Throwable -> 0x0773, blocks: (B:11:0x0087, B:18:0x00c9, B:25:0x011d, B:27:0x0130, B:29:0x0137, B:32:0x014b, B:34:0x015c, B:36:0x0163, B:39:0x016e, B:41:0x0181, B:42:0x0191, B:43:0x0192, B:49:0x0245, B:55:0x02e6, B:61:0x039c, B:63:0x03ac, B:65:0x03b3, B:67:0x03bb, B:74:0x0463, B:75:0x0469, B:123:0x076c, B:77:0x0473, B:78:0x047c, B:80:0x0481, B:82:0x0490, B:84:0x0499, B:85:0x04a9, B:86:0x04aa, B:92:0x0515, B:98:0x05b1, B:104:0x063e, B:105:0x0644, B:107:0x064e, B:108:0x0657, B:109:0x0658, B:116:0x06da, B:30:0x013d, B:31:0x014a, B:17:0x00c2, B:24:0x0116, B:48:0x0240, B:54:0x02e1, B:60:0x0397, B:73:0x045c, B:91:0x0510, B:97:0x05ac, B:103:0x0639, B:115:0x06d3, B:121:0x0765), top: B:130:0x0042, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0192 A[Catch: Throwable -> 0x0773, TRY_LEAVE, TryCatch #1 {Throwable -> 0x0773, blocks: (B:11:0x0087, B:18:0x00c9, B:25:0x011d, B:27:0x0130, B:29:0x0137, B:32:0x014b, B:34:0x015c, B:36:0x0163, B:39:0x016e, B:41:0x0181, B:42:0x0191, B:43:0x0192, B:49:0x0245, B:55:0x02e6, B:61:0x039c, B:63:0x03ac, B:65:0x03b3, B:67:0x03bb, B:74:0x0463, B:75:0x0469, B:123:0x076c, B:77:0x0473, B:78:0x047c, B:80:0x0481, B:82:0x0490, B:84:0x0499, B:85:0x04a9, B:86:0x04aa, B:92:0x0515, B:98:0x05b1, B:104:0x063e, B:105:0x0644, B:107:0x064e, B:108:0x0657, B:109:0x0658, B:116:0x06da, B:30:0x013d, B:31:0x014a, B:17:0x00c2, B:24:0x0116, B:48:0x0240, B:54:0x02e1, B:60:0x0397, B:73:0x045c, B:91:0x0510, B:97:0x05ac, B:103:0x0639, B:115:0x06d3, B:121:0x0765), top: B:130:0x0042, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:51:0x0294  */
    /* JADX WARN: Code duplicated, block: B:57:0x034a  */
    /* JADX WARN: Code duplicated, block: B:63:0x03ac A[Catch: all -> 0x0472, Throwable -> 0x0773, TryCatch #0 {all -> 0x0472, blocks: (B:49:0x0245, B:55:0x02e6, B:61:0x039c, B:63:0x03ac, B:65:0x03b3, B:67:0x03bb, B:74:0x0463, B:54:0x02e1, B:60:0x0397, B:73:0x045c), top: B:130:0x0042, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x03b3 A[Catch: all -> 0x0472, Throwable -> 0x0773, TryCatch #0 {all -> 0x0472, blocks: (B:49:0x0245, B:55:0x02e6, B:61:0x039c, B:63:0x03ac, B:65:0x03b3, B:67:0x03bb, B:74:0x0463, B:54:0x02e1, B:60:0x0397, B:73:0x045c), top: B:130:0x0042, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:70:0x0413  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /* JADX WARN: Code duplicated, block: B:80:0x0481 A[Catch: Throwable -> 0x0773, TryCatch #1 {Throwable -> 0x0773, blocks: (B:11:0x0087, B:18:0x00c9, B:25:0x011d, B:27:0x0130, B:29:0x0137, B:32:0x014b, B:34:0x015c, B:36:0x0163, B:39:0x016e, B:41:0x0181, B:42:0x0191, B:43:0x0192, B:49:0x0245, B:55:0x02e6, B:61:0x039c, B:63:0x03ac, B:65:0x03b3, B:67:0x03bb, B:74:0x0463, B:75:0x0469, B:123:0x076c, B:77:0x0473, B:78:0x047c, B:80:0x0481, B:82:0x0490, B:84:0x0499, B:85:0x04a9, B:86:0x04aa, B:92:0x0515, B:98:0x05b1, B:104:0x063e, B:105:0x0644, B:107:0x064e, B:108:0x0657, B:109:0x0658, B:116:0x06da, B:30:0x013d, B:31:0x014a, B:17:0x00c2, B:24:0x0116, B:48:0x0240, B:54:0x02e1, B:60:0x0397, B:73:0x045c, B:91:0x0510, B:97:0x05ac, B:103:0x0639, B:115:0x06d3, B:121:0x0765), top: B:130:0x0042, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0490 A[Catch: Throwable -> 0x0773, TryCatch #1 {Throwable -> 0x0773, blocks: (B:11:0x0087, B:18:0x00c9, B:25:0x011d, B:27:0x0130, B:29:0x0137, B:32:0x014b, B:34:0x015c, B:36:0x0163, B:39:0x016e, B:41:0x0181, B:42:0x0191, B:43:0x0192, B:49:0x0245, B:55:0x02e6, B:61:0x039c, B:63:0x03ac, B:65:0x03b3, B:67:0x03bb, B:74:0x0463, B:75:0x0469, B:123:0x076c, B:77:0x0473, B:78:0x047c, B:80:0x0481, B:82:0x0490, B:84:0x0499, B:85:0x04a9, B:86:0x04aa, B:92:0x0515, B:98:0x05b1, B:104:0x063e, B:105:0x0644, B:107:0x064e, B:108:0x0657, B:109:0x0658, B:116:0x06da, B:30:0x013d, B:31:0x014a, B:17:0x00c2, B:24:0x0116, B:48:0x0240, B:54:0x02e1, B:60:0x0397, B:73:0x045c, B:91:0x0510, B:97:0x05ac, B:103:0x0639, B:115:0x06d3, B:121:0x0765), top: B:130:0x0042, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0499 A[Catch: Throwable -> 0x0773, TryCatch #1 {Throwable -> 0x0773, blocks: (B:11:0x0087, B:18:0x00c9, B:25:0x011d, B:27:0x0130, B:29:0x0137, B:32:0x014b, B:34:0x015c, B:36:0x0163, B:39:0x016e, B:41:0x0181, B:42:0x0191, B:43:0x0192, B:49:0x0245, B:55:0x02e6, B:61:0x039c, B:63:0x03ac, B:65:0x03b3, B:67:0x03bb, B:74:0x0463, B:75:0x0469, B:123:0x076c, B:77:0x0473, B:78:0x047c, B:80:0x0481, B:82:0x0490, B:84:0x0499, B:85:0x04a9, B:86:0x04aa, B:92:0x0515, B:98:0x05b1, B:104:0x063e, B:105:0x0644, B:107:0x064e, B:108:0x0657, B:109:0x0658, B:116:0x06da, B:30:0x013d, B:31:0x014a, B:17:0x00c2, B:24:0x0116, B:48:0x0240, B:54:0x02e1, B:60:0x0397, B:73:0x045c, B:91:0x0510, B:97:0x05ac, B:103:0x0639, B:115:0x06d3, B:121:0x0765), top: B:130:0x0042, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x04aa A[Catch: Throwable -> 0x0773, TRY_LEAVE, TryCatch #1 {Throwable -> 0x0773, blocks: (B:11:0x0087, B:18:0x00c9, B:25:0x011d, B:27:0x0130, B:29:0x0137, B:32:0x014b, B:34:0x015c, B:36:0x0163, B:39:0x016e, B:41:0x0181, B:42:0x0191, B:43:0x0192, B:49:0x0245, B:55:0x02e6, B:61:0x039c, B:63:0x03ac, B:65:0x03b3, B:67:0x03bb, B:74:0x0463, B:75:0x0469, B:123:0x076c, B:77:0x0473, B:78:0x047c, B:80:0x0481, B:82:0x0490, B:84:0x0499, B:85:0x04a9, B:86:0x04aa, B:92:0x0515, B:98:0x05b1, B:104:0x063e, B:105:0x0644, B:107:0x064e, B:108:0x0657, B:109:0x0658, B:116:0x06da, B:30:0x013d, B:31:0x014a, B:17:0x00c2, B:24:0x0116, B:48:0x0240, B:54:0x02e1, B:60:0x0397, B:73:0x045c, B:91:0x0510, B:97:0x05ac, B:103:0x0639, B:115:0x06d3, B:121:0x0765), top: B:130:0x0042, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:94:0x0569  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository
    /* JADX INFO: renamed from: updateAppearance-gIAlu-s, reason: not valid java name */
    public final Object mo238updateAppearancegIAlus(ProfileAppearance appearance, Continuation<? super Result<User>> continuation) {
        AuthRepositoryImpl$updateAppearance$1 authRepositoryImpl$updateAppearance$1;
        Object obj;
        User user;
        int localId;
        Preferences current;
        SessionSnapshot session;
        AuthRepositoryImpl $this$updateAppearance_gIAlu_s_u24lambda_u240;
        Object objUpdateAppearance;
        Mutex $this$withLock_u24default$iv;
        AuthRepositoryImpl$updateAppearance$1 authRepositoryImpl$updateAppearance$2;
        Mutex $this$withLock_u24default$iv2;
        Object objCurrentUserWithBalance;
        AuthRepositoryImpl$updateAppearance$1 authRepositoryImpl$updateAppearance$3;
        ProfileAppearance freeChoice;
        Object objFirst;
        Object objCaptureSession;
        User user2;
        AuthRepositoryImpl$updateAppearance$1 authRepositoryImpl$updateAppearance$4;
        String str;
        int iIntValue;
        Integer intOrNull;
        DataStore<Preferences> dataStore;
        AuthRepositoryImpl$updateAppearance$2$2$1 authRepositoryImpl$updateAppearance$2$2$1;
        AuthRepositoryImpl$updateAppearance$1 authRepositoryImpl$updateAppearance$5;
        AuthRepositoryImpl$updateAppearance$1 authRepositoryImpl$updateAppearance$6;
        String str2;
        Integer intOrNull2;
        String str3;
        int iIntValue2;
        RemoteProfileFrames remoteProfileFrames;
        String avatarFrameId;
        AuthRepositoryImpl$updateAppearance$1 authRepositoryImpl$updateAppearance$7;
        Integer intOrNull3;
        if (continuation instanceof AuthRepositoryImpl$updateAppearance$1) {
            AuthRepositoryImpl$updateAppearance$1 authRepositoryImpl$updateAppearance$8 = (AuthRepositoryImpl$updateAppearance$1) continuation;
            authRepositoryImpl$updateAppearance$1 = authRepositoryImpl$updateAppearance$8;
            if ((authRepositoryImpl$updateAppearance$8.label & Integer.MIN_VALUE) != 0) {
                authRepositoryImpl$updateAppearance$1.label -= Integer.MIN_VALUE;
            } else {
                authRepositoryImpl$updateAppearance$1 = new AuthRepositoryImpl$updateAppearance$1(this, continuation);
            }
        } else {
            authRepositoryImpl$updateAppearance$1 = new AuthRepositoryImpl$updateAppearance$1(this, continuation);
        }
        Object $result = authRepositoryImpl$updateAppearance$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                try {
                    switch (authRepositoryImpl$updateAppearance$1.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            Result.Companion companion = Result.Companion;
                            AuthRepositoryImpl authRepositoryImpl = this;
                            $this$updateAppearance_gIAlu_s_u24lambda_u240 = authRepositoryImpl;
                            AuthRepositoryImpl$updateAppearance$1 authRepositoryImpl$updateAppearance$9 = authRepositoryImpl$updateAppearance$1;
                            authRepositoryImpl$updateAppearance$9.L$0 = appearance;
                            authRepositoryImpl$updateAppearance$1.L$1 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                            authRepositoryImpl$updateAppearance$1.label = 1;
                            objCaptureSession = authRepositoryImpl.captureSession(authRepositoryImpl$updateAppearance$9);
                            if (objCaptureSession == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            session = (SessionSnapshot) objCaptureSession;
                            Flow data = $this$updateAppearance_gIAlu_s_u24lambda_u240.dataStore.getData();
                            AuthRepositoryImpl$updateAppearance$1 authRepositoryImpl$updateAppearance$10 = authRepositoryImpl$updateAppearance$1;
                            authRepositoryImpl$updateAppearance$10.L$0 = appearance;
                            authRepositoryImpl$updateAppearance$1.L$1 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                            authRepositoryImpl$updateAppearance$1.L$2 = session;
                            authRepositoryImpl$updateAppearance$1.label = 2;
                            objFirst = FlowKt.first(data, authRepositoryImpl$updateAppearance$10);
                            if (objFirst == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            Preferences preferences = (Preferences) objFirst;
                            current = preferences;
                            str2 = (String) preferences.get(KEY_USER_ID);
                            if (str2 != null) {
                                intOrNull2 = StringsKt.toIntOrNull(str2);
                                if (intOrNull2 != null) {
                                    localId = intOrNull2.intValue();
                                    str3 = (String) current.get(KEY_USER_PREMIUM);
                                    if (str3 != null) {
                                        intOrNull3 = StringsKt.toIntOrNull(str3);
                                        if (intOrNull3 != null) {
                                            iIntValue2 = intOrNull3.intValue();
                                        } else {
                                            iIntValue2 = 0;
                                        }
                                    } else {
                                        iIntValue2 = 0;
                                    }
                                    if (iIntValue2 > 0) {
                                        if (RemoteProfileFrameIdsKt.getRemoteProfileFrameIds().contains(appearance.getAvatarFrameId())) {
                                            remoteProfileFrames = $this$updateAppearance_gIAlu_s_u24lambda_u240.remoteProfileFrames;
                                            if (remoteProfileFrames == null) {
                                                throw new IllegalStateException("Required value was null.".toString());
                                            }
                                            avatarFrameId = appearance.getAvatarFrameId();
                                            authRepositoryImpl$updateAppearance$7 = authRepositoryImpl$updateAppearance$1;
                                            authRepositoryImpl$updateAppearance$7.L$0 = appearance;
                                            authRepositoryImpl$updateAppearance$1.L$1 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                                            authRepositoryImpl$updateAppearance$1.L$2 = session;
                                            authRepositoryImpl$updateAppearance$1.L$3 = SpillingKt.nullOutSpilledVariable(current);
                                            authRepositoryImpl$updateAppearance$1.I$0 = localId;
                                            authRepositoryImpl$updateAppearance$1.label = 7;
                                            if (remoteProfileFrames.load$KawaiiAnimesKMP_composeApp$176a1fff(avatarFrameId, authRepositoryImpl$updateAppearance$7) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            $this$withLock_u24default$iv = $this$updateAppearance_gIAlu_s_u24lambda_u240.tokenLoadMutex;
                                            authRepositoryImpl$updateAppearance$2 = authRepositoryImpl$updateAppearance$1;
                                            authRepositoryImpl$updateAppearance$1.L$0 = appearance;
                                            authRepositoryImpl$updateAppearance$1.L$1 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                                            authRepositoryImpl$updateAppearance$1.L$2 = session;
                                            authRepositoryImpl$updateAppearance$1.L$3 = SpillingKt.nullOutSpilledVariable(current);
                                            authRepositoryImpl$updateAppearance$1.L$4 = $this$withLock_u24default$iv;
                                            authRepositoryImpl$updateAppearance$1.L$5 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$updateAppearance$2);
                                            authRepositoryImpl$updateAppearance$1.I$0 = localId;
                                            authRepositoryImpl$updateAppearance$1.label = 8;
                                            if ($this$withLock_u24default$iv.lock((Object) null, authRepositoryImpl$updateAppearance$2) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            authRepositoryImpl$updateAppearance$4 = authRepositoryImpl$updateAppearance$1;
                                            authRepositoryImpl$updateAppearance$4.L$0 = appearance;
                                            authRepositoryImpl$updateAppearance$1.L$1 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                                            authRepositoryImpl$updateAppearance$1.L$2 = session;
                                            authRepositoryImpl$updateAppearance$1.L$3 = SpillingKt.nullOutSpilledVariable(current);
                                            authRepositoryImpl$updateAppearance$1.L$4 = $this$withLock_u24default$iv;
                                            authRepositoryImpl$updateAppearance$1.L$5 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$updateAppearance$2);
                                            authRepositoryImpl$updateAppearance$1.I$0 = localId;
                                            authRepositoryImpl$updateAppearance$1.label = 9;
                                            if ($this$updateAppearance_gIAlu_s_u24lambda_u240.checkSession(session, authRepositoryImpl$updateAppearance$4) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            Unit unit = Unit.INSTANCE;
                                            $this$withLock_u24default$iv.unlock((Object) null);
                                        }
                                        AuthRepositoryImpl$updateAppearance$1 authRepositoryImpl$updateAppearance$11 = authRepositoryImpl$updateAppearance$1;
                                        authRepositoryImpl$updateAppearance$11.L$0 = SpillingKt.nullOutSpilledVariable(appearance);
                                        authRepositoryImpl$updateAppearance$1.L$1 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                                        authRepositoryImpl$updateAppearance$1.L$2 = session;
                                        authRepositoryImpl$updateAppearance$1.L$3 = SpillingKt.nullOutSpilledVariable(current);
                                        authRepositoryImpl$updateAppearance$1.L$4 = null;
                                        authRepositoryImpl$updateAppearance$1.L$5 = null;
                                        authRepositoryImpl$updateAppearance$1.I$0 = localId;
                                        authRepositoryImpl$updateAppearance$1.label = 10;
                                        objUpdateAppearance = $this$updateAppearance_gIAlu_s_u24lambda_u240.apiService.updateAppearance(session.getToken(), appearance, authRepositoryImpl$updateAppearance$11);
                                        if (objUpdateAppearance == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        user = DtoMappersKt.toDomain((UserDto) objUpdateAppearance);
                                        authRepositoryImpl$updateAppearance$1.L$0 = SpillingKt.nullOutSpilledVariable(appearance);
                                        authRepositoryImpl$updateAppearance$1.L$1 = SpillingKt.nullOutSpilledVariable($this$updateAppearance_gIAlu_s_u24lambda_u240);
                                        authRepositoryImpl$updateAppearance$1.L$2 = SpillingKt.nullOutSpilledVariable(session);
                                        authRepositoryImpl$updateAppearance$1.L$3 = SpillingKt.nullOutSpilledVariable(current);
                                        authRepositoryImpl$updateAppearance$1.L$4 = user;
                                        authRepositoryImpl$updateAppearance$1.I$0 = localId;
                                        authRepositoryImpl$updateAppearance$1.label = 11;
                                        if (saveUser$default$2171806a$16479506($this$updateAppearance_gIAlu_s_u24lambda_u240, user, session, null, false, authRepositoryImpl$updateAppearance$1, 12) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        user2 = user;
                                        obj = Result.constructor-impl(user2);
                                        return obj;
                                    }
                                    ProfileAppearance.Companion companion2 = ProfileAppearance.INSTANCE;
                                    if (!ProfileAppearance.Companion.getFREE_FRAME_IDS().contains(appearance.getAvatarFrameId())) {
                                        throw new IllegalArgumentException("This frame requires Premium".toString());
                                    }
                                    freeChoice = appearance.forMembership(false);
                                    $this$withLock_u24default$iv2 = $this$updateAppearance_gIAlu_s_u24lambda_u240.tokenLoadMutex;
                                    authRepositoryImpl$updateAppearance$3 = authRepositoryImpl$updateAppearance$1;
                                    authRepositoryImpl$updateAppearance$1.L$0 = SpillingKt.nullOutSpilledVariable(appearance);
                                    authRepositoryImpl$updateAppearance$1.L$1 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                                    authRepositoryImpl$updateAppearance$1.L$2 = session;
                                    authRepositoryImpl$updateAppearance$1.L$3 = current;
                                    authRepositoryImpl$updateAppearance$1.L$4 = freeChoice;
                                    authRepositoryImpl$updateAppearance$1.L$5 = $this$withLock_u24default$iv2;
                                    authRepositoryImpl$updateAppearance$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$updateAppearance$3);
                                    authRepositoryImpl$updateAppearance$1.I$0 = localId;
                                    authRepositoryImpl$updateAppearance$1.label = 3;
                                    if ($this$withLock_u24default$iv2.lock((Object) null, authRepositoryImpl$updateAppearance$3) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    authRepositoryImpl$updateAppearance$6 = authRepositoryImpl$updateAppearance$1;
                                    authRepositoryImpl$updateAppearance$6.L$0 = SpillingKt.nullOutSpilledVariable(appearance);
                                    authRepositoryImpl$updateAppearance$1.L$1 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                                    authRepositoryImpl$updateAppearance$1.L$2 = SpillingKt.nullOutSpilledVariable(session);
                                    authRepositoryImpl$updateAppearance$1.L$3 = current;
                                    authRepositoryImpl$updateAppearance$1.L$4 = freeChoice;
                                    authRepositoryImpl$updateAppearance$1.L$5 = $this$withLock_u24default$iv2;
                                    authRepositoryImpl$updateAppearance$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$updateAppearance$3);
                                    authRepositoryImpl$updateAppearance$1.I$0 = localId;
                                    authRepositoryImpl$updateAppearance$1.label = 4;
                                    if ($this$updateAppearance_gIAlu_s_u24lambda_u240.checkSession(session, authRepositoryImpl$updateAppearance$6) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    dataStore = $this$updateAppearance_gIAlu_s_u24lambda_u240.dataStore;
                                    authRepositoryImpl$updateAppearance$2$2$1 = new AuthRepositoryImpl$updateAppearance$2$2$1($this$updateAppearance_gIAlu_s_u24lambda_u240, localId, freeChoice, null);
                                    authRepositoryImpl$updateAppearance$5 = authRepositoryImpl$updateAppearance$1;
                                    authRepositoryImpl$updateAppearance$5.L$0 = SpillingKt.nullOutSpilledVariable(appearance);
                                    authRepositoryImpl$updateAppearance$1.L$1 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                                    authRepositoryImpl$updateAppearance$1.L$2 = SpillingKt.nullOutSpilledVariable(session);
                                    authRepositoryImpl$updateAppearance$1.L$3 = current;
                                    authRepositoryImpl$updateAppearance$1.L$4 = SpillingKt.nullOutSpilledVariable(freeChoice);
                                    authRepositoryImpl$updateAppearance$1.L$5 = $this$withLock_u24default$iv2;
                                    authRepositoryImpl$updateAppearance$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$updateAppearance$3);
                                    authRepositoryImpl$updateAppearance$1.I$0 = localId;
                                    authRepositoryImpl$updateAppearance$1.label = 5;
                                    if (PreferencesKt.edit(dataStore, authRepositoryImpl$updateAppearance$2$2$1, authRepositoryImpl$updateAppearance$5) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    AuthRepositoryImpl authRepositoryImpl2 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                                    str = (String) current.get(KEY_USER_POINTS);
                                    if (str != null) {
                                        intOrNull = StringsKt.toIntOrNull(str);
                                        if (intOrNull != null) {
                                            iIntValue = intOrNull.intValue();
                                        } else {
                                            iIntValue = 0;
                                        }
                                    } else {
                                        iIntValue = 0;
                                    }
                                    AuthRepositoryImpl$updateAppearance$1 authRepositoryImpl$updateAppearance$12 = authRepositoryImpl$updateAppearance$1;
                                    authRepositoryImpl$updateAppearance$12.L$0 = SpillingKt.nullOutSpilledVariable(appearance);
                                    authRepositoryImpl$updateAppearance$1.L$1 = SpillingKt.nullOutSpilledVariable($this$updateAppearance_gIAlu_s_u24lambda_u240);
                                    authRepositoryImpl$updateAppearance$1.L$2 = SpillingKt.nullOutSpilledVariable(session);
                                    authRepositoryImpl$updateAppearance$1.L$3 = SpillingKt.nullOutSpilledVariable(current);
                                    authRepositoryImpl$updateAppearance$1.L$4 = SpillingKt.nullOutSpilledVariable(freeChoice);
                                    authRepositoryImpl$updateAppearance$1.L$5 = $this$withLock_u24default$iv2;
                                    authRepositoryImpl$updateAppearance$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$updateAppearance$3);
                                    authRepositoryImpl$updateAppearance$1.I$0 = localId;
                                    authRepositoryImpl$updateAppearance$1.label = 6;
                                    objCurrentUserWithBalance = authRepositoryImpl2.currentUserWithBalance(iIntValue, authRepositoryImpl$updateAppearance$12);
                                    if (objCurrentUserWithBalance == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    User user3 = (User) objCurrentUserWithBalance;
                                    $this$withLock_u24default$iv2.unlock((Object) null);
                                    user2 = user3;
                                    obj = Result.constructor-impl(user2);
                                    return obj;
                                }
                            }
                            throw new IllegalStateException("No authenticated user".toString());
                        case 1:
                            $this$updateAppearance_gIAlu_s_u24lambda_u240 = (AuthRepositoryImpl) authRepositoryImpl$updateAppearance$1.L$1;
                            appearance = (ProfileAppearance) authRepositoryImpl$updateAppearance$1.L$0;
                            ResultKt.throwOnFailure($result);
                            objCaptureSession = $result;
                            session = (SessionSnapshot) objCaptureSession;
                            Flow data2 = $this$updateAppearance_gIAlu_s_u24lambda_u240.dataStore.getData();
                            AuthRepositoryImpl$updateAppearance$1 authRepositoryImpl$updateAppearance$13 = authRepositoryImpl$updateAppearance$1;
                            authRepositoryImpl$updateAppearance$13.L$0 = appearance;
                            authRepositoryImpl$updateAppearance$1.L$1 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                            authRepositoryImpl$updateAppearance$1.L$2 = session;
                            authRepositoryImpl$updateAppearance$1.label = 2;
                            objFirst = FlowKt.first(data2, authRepositoryImpl$updateAppearance$13);
                            if (objFirst == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            Preferences preferences2 = (Preferences) objFirst;
                            current = preferences2;
                            str2 = (String) preferences2.get(KEY_USER_ID);
                            if (str2 != null) {
                                intOrNull2 = StringsKt.toIntOrNull(str2);
                                if (intOrNull2 != null) {
                                    localId = intOrNull2.intValue();
                                    str3 = (String) current.get(KEY_USER_PREMIUM);
                                    if (str3 != null) {
                                        intOrNull3 = StringsKt.toIntOrNull(str3);
                                        if (intOrNull3 != null) {
                                            iIntValue2 = intOrNull3.intValue();
                                        } else {
                                            iIntValue2 = 0;
                                        }
                                    } else {
                                        iIntValue2 = 0;
                                    }
                                    if (iIntValue2 > 0) {
                                        if (RemoteProfileFrameIdsKt.getRemoteProfileFrameIds().contains(appearance.getAvatarFrameId())) {
                                            remoteProfileFrames = $this$updateAppearance_gIAlu_s_u24lambda_u240.remoteProfileFrames;
                                            if (remoteProfileFrames == null) {
                                                throw new IllegalStateException("Required value was null.".toString());
                                            }
                                            avatarFrameId = appearance.getAvatarFrameId();
                                            authRepositoryImpl$updateAppearance$7 = authRepositoryImpl$updateAppearance$1;
                                            authRepositoryImpl$updateAppearance$7.L$0 = appearance;
                                            authRepositoryImpl$updateAppearance$1.L$1 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                                            authRepositoryImpl$updateAppearance$1.L$2 = session;
                                            authRepositoryImpl$updateAppearance$1.L$3 = SpillingKt.nullOutSpilledVariable(current);
                                            authRepositoryImpl$updateAppearance$1.I$0 = localId;
                                            authRepositoryImpl$updateAppearance$1.label = 7;
                                            if (remoteProfileFrames.load$KawaiiAnimesKMP_composeApp$176a1fff(avatarFrameId, authRepositoryImpl$updateAppearance$7) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            $this$withLock_u24default$iv = $this$updateAppearance_gIAlu_s_u24lambda_u240.tokenLoadMutex;
                                            authRepositoryImpl$updateAppearance$2 = authRepositoryImpl$updateAppearance$1;
                                            authRepositoryImpl$updateAppearance$1.L$0 = appearance;
                                            authRepositoryImpl$updateAppearance$1.L$1 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                                            authRepositoryImpl$updateAppearance$1.L$2 = session;
                                            authRepositoryImpl$updateAppearance$1.L$3 = SpillingKt.nullOutSpilledVariable(current);
                                            authRepositoryImpl$updateAppearance$1.L$4 = $this$withLock_u24default$iv;
                                            authRepositoryImpl$updateAppearance$1.L$5 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$updateAppearance$2);
                                            authRepositoryImpl$updateAppearance$1.I$0 = localId;
                                            authRepositoryImpl$updateAppearance$1.label = 8;
                                            if ($this$withLock_u24default$iv.lock((Object) null, authRepositoryImpl$updateAppearance$2) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            authRepositoryImpl$updateAppearance$4 = authRepositoryImpl$updateAppearance$1;
                                            authRepositoryImpl$updateAppearance$4.L$0 = appearance;
                                            authRepositoryImpl$updateAppearance$1.L$1 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                                            authRepositoryImpl$updateAppearance$1.L$2 = session;
                                            authRepositoryImpl$updateAppearance$1.L$3 = SpillingKt.nullOutSpilledVariable(current);
                                            authRepositoryImpl$updateAppearance$1.L$4 = $this$withLock_u24default$iv;
                                            authRepositoryImpl$updateAppearance$1.L$5 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$updateAppearance$2);
                                            authRepositoryImpl$updateAppearance$1.I$0 = localId;
                                            authRepositoryImpl$updateAppearance$1.label = 9;
                                            if ($this$updateAppearance_gIAlu_s_u24lambda_u240.checkSession(session, authRepositoryImpl$updateAppearance$4) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            Unit unit2 = Unit.INSTANCE;
                                            $this$withLock_u24default$iv.unlock((Object) null);
                                        }
                                        AuthRepositoryImpl$updateAppearance$1 authRepositoryImpl$updateAppearance$14 = authRepositoryImpl$updateAppearance$1;
                                        authRepositoryImpl$updateAppearance$14.L$0 = SpillingKt.nullOutSpilledVariable(appearance);
                                        authRepositoryImpl$updateAppearance$1.L$1 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                                        authRepositoryImpl$updateAppearance$1.L$2 = session;
                                        authRepositoryImpl$updateAppearance$1.L$3 = SpillingKt.nullOutSpilledVariable(current);
                                        authRepositoryImpl$updateAppearance$1.L$4 = null;
                                        authRepositoryImpl$updateAppearance$1.L$5 = null;
                                        authRepositoryImpl$updateAppearance$1.I$0 = localId;
                                        authRepositoryImpl$updateAppearance$1.label = 10;
                                        objUpdateAppearance = $this$updateAppearance_gIAlu_s_u24lambda_u240.apiService.updateAppearance(session.getToken(), appearance, authRepositoryImpl$updateAppearance$14);
                                        if (objUpdateAppearance == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        user = DtoMappersKt.toDomain((UserDto) objUpdateAppearance);
                                        authRepositoryImpl$updateAppearance$1.L$0 = SpillingKt.nullOutSpilledVariable(appearance);
                                        authRepositoryImpl$updateAppearance$1.L$1 = SpillingKt.nullOutSpilledVariable($this$updateAppearance_gIAlu_s_u24lambda_u240);
                                        authRepositoryImpl$updateAppearance$1.L$2 = SpillingKt.nullOutSpilledVariable(session);
                                        authRepositoryImpl$updateAppearance$1.L$3 = SpillingKt.nullOutSpilledVariable(current);
                                        authRepositoryImpl$updateAppearance$1.L$4 = user;
                                        authRepositoryImpl$updateAppearance$1.I$0 = localId;
                                        authRepositoryImpl$updateAppearance$1.label = 11;
                                        if (saveUser$default$2171806a$16479506($this$updateAppearance_gIAlu_s_u24lambda_u240, user, session, null, false, authRepositoryImpl$updateAppearance$1, 12) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        user2 = user;
                                        obj = Result.constructor-impl(user2);
                                        return obj;
                                    }
                                    ProfileAppearance.Companion companion3 = ProfileAppearance.INSTANCE;
                                    if (!ProfileAppearance.Companion.getFREE_FRAME_IDS().contains(appearance.getAvatarFrameId())) {
                                        throw new IllegalArgumentException("This frame requires Premium".toString());
                                    }
                                    freeChoice = appearance.forMembership(false);
                                    $this$withLock_u24default$iv2 = $this$updateAppearance_gIAlu_s_u24lambda_u240.tokenLoadMutex;
                                    authRepositoryImpl$updateAppearance$3 = authRepositoryImpl$updateAppearance$1;
                                    authRepositoryImpl$updateAppearance$1.L$0 = SpillingKt.nullOutSpilledVariable(appearance);
                                    authRepositoryImpl$updateAppearance$1.L$1 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                                    authRepositoryImpl$updateAppearance$1.L$2 = session;
                                    authRepositoryImpl$updateAppearance$1.L$3 = current;
                                    authRepositoryImpl$updateAppearance$1.L$4 = freeChoice;
                                    authRepositoryImpl$updateAppearance$1.L$5 = $this$withLock_u24default$iv2;
                                    authRepositoryImpl$updateAppearance$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$updateAppearance$3);
                                    authRepositoryImpl$updateAppearance$1.I$0 = localId;
                                    authRepositoryImpl$updateAppearance$1.label = 3;
                                    if ($this$withLock_u24default$iv2.lock((Object) null, authRepositoryImpl$updateAppearance$3) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    authRepositoryImpl$updateAppearance$6 = authRepositoryImpl$updateAppearance$1;
                                    authRepositoryImpl$updateAppearance$6.L$0 = SpillingKt.nullOutSpilledVariable(appearance);
                                    authRepositoryImpl$updateAppearance$1.L$1 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                                    authRepositoryImpl$updateAppearance$1.L$2 = SpillingKt.nullOutSpilledVariable(session);
                                    authRepositoryImpl$updateAppearance$1.L$3 = current;
                                    authRepositoryImpl$updateAppearance$1.L$4 = freeChoice;
                                    authRepositoryImpl$updateAppearance$1.L$5 = $this$withLock_u24default$iv2;
                                    authRepositoryImpl$updateAppearance$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$updateAppearance$3);
                                    authRepositoryImpl$updateAppearance$1.I$0 = localId;
                                    authRepositoryImpl$updateAppearance$1.label = 4;
                                    if ($this$updateAppearance_gIAlu_s_u24lambda_u240.checkSession(session, authRepositoryImpl$updateAppearance$6) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    dataStore = $this$updateAppearance_gIAlu_s_u24lambda_u240.dataStore;
                                    authRepositoryImpl$updateAppearance$2$2$1 = new AuthRepositoryImpl$updateAppearance$2$2$1($this$updateAppearance_gIAlu_s_u24lambda_u240, localId, freeChoice, null);
                                    authRepositoryImpl$updateAppearance$5 = authRepositoryImpl$updateAppearance$1;
                                    authRepositoryImpl$updateAppearance$5.L$0 = SpillingKt.nullOutSpilledVariable(appearance);
                                    authRepositoryImpl$updateAppearance$1.L$1 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                                    authRepositoryImpl$updateAppearance$1.L$2 = SpillingKt.nullOutSpilledVariable(session);
                                    authRepositoryImpl$updateAppearance$1.L$3 = current;
                                    authRepositoryImpl$updateAppearance$1.L$4 = SpillingKt.nullOutSpilledVariable(freeChoice);
                                    authRepositoryImpl$updateAppearance$1.L$5 = $this$withLock_u24default$iv2;
                                    authRepositoryImpl$updateAppearance$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$updateAppearance$3);
                                    authRepositoryImpl$updateAppearance$1.I$0 = localId;
                                    authRepositoryImpl$updateAppearance$1.label = 5;
                                    if (PreferencesKt.edit(dataStore, authRepositoryImpl$updateAppearance$2$2$1, authRepositoryImpl$updateAppearance$5) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    AuthRepositoryImpl authRepositoryImpl3 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                                    str = (String) current.get(KEY_USER_POINTS);
                                    if (str != null) {
                                        intOrNull = StringsKt.toIntOrNull(str);
                                        if (intOrNull != null) {
                                            iIntValue = intOrNull.intValue();
                                        } else {
                                            iIntValue = 0;
                                        }
                                    } else {
                                        iIntValue = 0;
                                    }
                                    AuthRepositoryImpl$updateAppearance$1 authRepositoryImpl$updateAppearance$15 = authRepositoryImpl$updateAppearance$1;
                                    authRepositoryImpl$updateAppearance$15.L$0 = SpillingKt.nullOutSpilledVariable(appearance);
                                    authRepositoryImpl$updateAppearance$1.L$1 = SpillingKt.nullOutSpilledVariable($this$updateAppearance_gIAlu_s_u24lambda_u240);
                                    authRepositoryImpl$updateAppearance$1.L$2 = SpillingKt.nullOutSpilledVariable(session);
                                    authRepositoryImpl$updateAppearance$1.L$3 = SpillingKt.nullOutSpilledVariable(current);
                                    authRepositoryImpl$updateAppearance$1.L$4 = SpillingKt.nullOutSpilledVariable(freeChoice);
                                    authRepositoryImpl$updateAppearance$1.L$5 = $this$withLock_u24default$iv2;
                                    authRepositoryImpl$updateAppearance$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$updateAppearance$3);
                                    authRepositoryImpl$updateAppearance$1.I$0 = localId;
                                    authRepositoryImpl$updateAppearance$1.label = 6;
                                    objCurrentUserWithBalance = authRepositoryImpl3.currentUserWithBalance(iIntValue, authRepositoryImpl$updateAppearance$15);
                                    if (objCurrentUserWithBalance == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    User user4 = (User) objCurrentUserWithBalance;
                                    $this$withLock_u24default$iv2.unlock((Object) null);
                                    user2 = user4;
                                    obj = Result.constructor-impl(user2);
                                    return obj;
                                }
                            }
                            throw new IllegalStateException("No authenticated user".toString());
                        case 2:
                            session = (SessionSnapshot) authRepositoryImpl$updateAppearance$1.L$2;
                            $this$updateAppearance_gIAlu_s_u24lambda_u240 = (AuthRepositoryImpl) authRepositoryImpl$updateAppearance$1.L$1;
                            appearance = (ProfileAppearance) authRepositoryImpl$updateAppearance$1.L$0;
                            ResultKt.throwOnFailure($result);
                            objFirst = $result;
                            Preferences preferences3 = (Preferences) objFirst;
                            current = preferences3;
                            str2 = (String) preferences3.get(KEY_USER_ID);
                            if (str2 != null) {
                                intOrNull2 = StringsKt.toIntOrNull(str2);
                                if (intOrNull2 != null) {
                                    localId = intOrNull2.intValue();
                                    str3 = (String) current.get(KEY_USER_PREMIUM);
                                    if (str3 != null) {
                                        intOrNull3 = StringsKt.toIntOrNull(str3);
                                        if (intOrNull3 != null) {
                                            iIntValue2 = intOrNull3.intValue();
                                        } else {
                                            iIntValue2 = 0;
                                        }
                                    } else {
                                        iIntValue2 = 0;
                                    }
                                    if (iIntValue2 > 0) {
                                        if (RemoteProfileFrameIdsKt.getRemoteProfileFrameIds().contains(appearance.getAvatarFrameId())) {
                                            remoteProfileFrames = $this$updateAppearance_gIAlu_s_u24lambda_u240.remoteProfileFrames;
                                            if (remoteProfileFrames == null) {
                                                throw new IllegalStateException("Required value was null.".toString());
                                            }
                                            avatarFrameId = appearance.getAvatarFrameId();
                                            authRepositoryImpl$updateAppearance$7 = authRepositoryImpl$updateAppearance$1;
                                            authRepositoryImpl$updateAppearance$7.L$0 = appearance;
                                            authRepositoryImpl$updateAppearance$1.L$1 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                                            authRepositoryImpl$updateAppearance$1.L$2 = session;
                                            authRepositoryImpl$updateAppearance$1.L$3 = SpillingKt.nullOutSpilledVariable(current);
                                            authRepositoryImpl$updateAppearance$1.I$0 = localId;
                                            authRepositoryImpl$updateAppearance$1.label = 7;
                                            if (remoteProfileFrames.load$KawaiiAnimesKMP_composeApp$176a1fff(avatarFrameId, authRepositoryImpl$updateAppearance$7) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            $this$withLock_u24default$iv = $this$updateAppearance_gIAlu_s_u24lambda_u240.tokenLoadMutex;
                                            authRepositoryImpl$updateAppearance$2 = authRepositoryImpl$updateAppearance$1;
                                            authRepositoryImpl$updateAppearance$1.L$0 = appearance;
                                            authRepositoryImpl$updateAppearance$1.L$1 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                                            authRepositoryImpl$updateAppearance$1.L$2 = session;
                                            authRepositoryImpl$updateAppearance$1.L$3 = SpillingKt.nullOutSpilledVariable(current);
                                            authRepositoryImpl$updateAppearance$1.L$4 = $this$withLock_u24default$iv;
                                            authRepositoryImpl$updateAppearance$1.L$5 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$updateAppearance$2);
                                            authRepositoryImpl$updateAppearance$1.I$0 = localId;
                                            authRepositoryImpl$updateAppearance$1.label = 8;
                                            if ($this$withLock_u24default$iv.lock((Object) null, authRepositoryImpl$updateAppearance$2) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            authRepositoryImpl$updateAppearance$4 = authRepositoryImpl$updateAppearance$1;
                                            authRepositoryImpl$updateAppearance$4.L$0 = appearance;
                                            authRepositoryImpl$updateAppearance$1.L$1 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                                            authRepositoryImpl$updateAppearance$1.L$2 = session;
                                            authRepositoryImpl$updateAppearance$1.L$3 = SpillingKt.nullOutSpilledVariable(current);
                                            authRepositoryImpl$updateAppearance$1.L$4 = $this$withLock_u24default$iv;
                                            authRepositoryImpl$updateAppearance$1.L$5 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$updateAppearance$2);
                                            authRepositoryImpl$updateAppearance$1.I$0 = localId;
                                            authRepositoryImpl$updateAppearance$1.label = 9;
                                            if ($this$updateAppearance_gIAlu_s_u24lambda_u240.checkSession(session, authRepositoryImpl$updateAppearance$4) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            Unit unit3 = Unit.INSTANCE;
                                            $this$withLock_u24default$iv.unlock((Object) null);
                                        }
                                        AuthRepositoryImpl$updateAppearance$1 authRepositoryImpl$updateAppearance$16 = authRepositoryImpl$updateAppearance$1;
                                        authRepositoryImpl$updateAppearance$16.L$0 = SpillingKt.nullOutSpilledVariable(appearance);
                                        authRepositoryImpl$updateAppearance$1.L$1 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                                        authRepositoryImpl$updateAppearance$1.L$2 = session;
                                        authRepositoryImpl$updateAppearance$1.L$3 = SpillingKt.nullOutSpilledVariable(current);
                                        authRepositoryImpl$updateAppearance$1.L$4 = null;
                                        authRepositoryImpl$updateAppearance$1.L$5 = null;
                                        authRepositoryImpl$updateAppearance$1.I$0 = localId;
                                        authRepositoryImpl$updateAppearance$1.label = 10;
                                        objUpdateAppearance = $this$updateAppearance_gIAlu_s_u24lambda_u240.apiService.updateAppearance(session.getToken(), appearance, authRepositoryImpl$updateAppearance$16);
                                        if (objUpdateAppearance == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        user = DtoMappersKt.toDomain((UserDto) objUpdateAppearance);
                                        authRepositoryImpl$updateAppearance$1.L$0 = SpillingKt.nullOutSpilledVariable(appearance);
                                        authRepositoryImpl$updateAppearance$1.L$1 = SpillingKt.nullOutSpilledVariable($this$updateAppearance_gIAlu_s_u24lambda_u240);
                                        authRepositoryImpl$updateAppearance$1.L$2 = SpillingKt.nullOutSpilledVariable(session);
                                        authRepositoryImpl$updateAppearance$1.L$3 = SpillingKt.nullOutSpilledVariable(current);
                                        authRepositoryImpl$updateAppearance$1.L$4 = user;
                                        authRepositoryImpl$updateAppearance$1.I$0 = localId;
                                        authRepositoryImpl$updateAppearance$1.label = 11;
                                        if (saveUser$default$2171806a$16479506($this$updateAppearance_gIAlu_s_u24lambda_u240, user, session, null, false, authRepositoryImpl$updateAppearance$1, 12) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        user2 = user;
                                        obj = Result.constructor-impl(user2);
                                        return obj;
                                    }
                                    ProfileAppearance.Companion companion4 = ProfileAppearance.INSTANCE;
                                    if (!ProfileAppearance.Companion.getFREE_FRAME_IDS().contains(appearance.getAvatarFrameId())) {
                                        throw new IllegalArgumentException("This frame requires Premium".toString());
                                    }
                                    freeChoice = appearance.forMembership(false);
                                    $this$withLock_u24default$iv2 = $this$updateAppearance_gIAlu_s_u24lambda_u240.tokenLoadMutex;
                                    authRepositoryImpl$updateAppearance$3 = authRepositoryImpl$updateAppearance$1;
                                    authRepositoryImpl$updateAppearance$1.L$0 = SpillingKt.nullOutSpilledVariable(appearance);
                                    authRepositoryImpl$updateAppearance$1.L$1 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                                    authRepositoryImpl$updateAppearance$1.L$2 = session;
                                    authRepositoryImpl$updateAppearance$1.L$3 = current;
                                    authRepositoryImpl$updateAppearance$1.L$4 = freeChoice;
                                    authRepositoryImpl$updateAppearance$1.L$5 = $this$withLock_u24default$iv2;
                                    authRepositoryImpl$updateAppearance$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$updateAppearance$3);
                                    authRepositoryImpl$updateAppearance$1.I$0 = localId;
                                    authRepositoryImpl$updateAppearance$1.label = 3;
                                    if ($this$withLock_u24default$iv2.lock((Object) null, authRepositoryImpl$updateAppearance$3) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    authRepositoryImpl$updateAppearance$6 = authRepositoryImpl$updateAppearance$1;
                                    authRepositoryImpl$updateAppearance$6.L$0 = SpillingKt.nullOutSpilledVariable(appearance);
                                    authRepositoryImpl$updateAppearance$1.L$1 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                                    authRepositoryImpl$updateAppearance$1.L$2 = SpillingKt.nullOutSpilledVariable(session);
                                    authRepositoryImpl$updateAppearance$1.L$3 = current;
                                    authRepositoryImpl$updateAppearance$1.L$4 = freeChoice;
                                    authRepositoryImpl$updateAppearance$1.L$5 = $this$withLock_u24default$iv2;
                                    authRepositoryImpl$updateAppearance$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$updateAppearance$3);
                                    authRepositoryImpl$updateAppearance$1.I$0 = localId;
                                    authRepositoryImpl$updateAppearance$1.label = 4;
                                    if ($this$updateAppearance_gIAlu_s_u24lambda_u240.checkSession(session, authRepositoryImpl$updateAppearance$6) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    dataStore = $this$updateAppearance_gIAlu_s_u24lambda_u240.dataStore;
                                    authRepositoryImpl$updateAppearance$2$2$1 = new AuthRepositoryImpl$updateAppearance$2$2$1($this$updateAppearance_gIAlu_s_u24lambda_u240, localId, freeChoice, null);
                                    authRepositoryImpl$updateAppearance$5 = authRepositoryImpl$updateAppearance$1;
                                    authRepositoryImpl$updateAppearance$5.L$0 = SpillingKt.nullOutSpilledVariable(appearance);
                                    authRepositoryImpl$updateAppearance$1.L$1 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                                    authRepositoryImpl$updateAppearance$1.L$2 = SpillingKt.nullOutSpilledVariable(session);
                                    authRepositoryImpl$updateAppearance$1.L$3 = current;
                                    authRepositoryImpl$updateAppearance$1.L$4 = SpillingKt.nullOutSpilledVariable(freeChoice);
                                    authRepositoryImpl$updateAppearance$1.L$5 = $this$withLock_u24default$iv2;
                                    authRepositoryImpl$updateAppearance$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$updateAppearance$3);
                                    authRepositoryImpl$updateAppearance$1.I$0 = localId;
                                    authRepositoryImpl$updateAppearance$1.label = 5;
                                    if (PreferencesKt.edit(dataStore, authRepositoryImpl$updateAppearance$2$2$1, authRepositoryImpl$updateAppearance$5) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    AuthRepositoryImpl authRepositoryImpl4 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                                    str = (String) current.get(KEY_USER_POINTS);
                                    if (str != null) {
                                        intOrNull = StringsKt.toIntOrNull(str);
                                        if (intOrNull != null) {
                                            iIntValue = intOrNull.intValue();
                                        } else {
                                            iIntValue = 0;
                                        }
                                    } else {
                                        iIntValue = 0;
                                    }
                                    AuthRepositoryImpl$updateAppearance$1 authRepositoryImpl$updateAppearance$17 = authRepositoryImpl$updateAppearance$1;
                                    authRepositoryImpl$updateAppearance$17.L$0 = SpillingKt.nullOutSpilledVariable(appearance);
                                    authRepositoryImpl$updateAppearance$1.L$1 = SpillingKt.nullOutSpilledVariable($this$updateAppearance_gIAlu_s_u24lambda_u240);
                                    authRepositoryImpl$updateAppearance$1.L$2 = SpillingKt.nullOutSpilledVariable(session);
                                    authRepositoryImpl$updateAppearance$1.L$3 = SpillingKt.nullOutSpilledVariable(current);
                                    authRepositoryImpl$updateAppearance$1.L$4 = SpillingKt.nullOutSpilledVariable(freeChoice);
                                    authRepositoryImpl$updateAppearance$1.L$5 = $this$withLock_u24default$iv2;
                                    authRepositoryImpl$updateAppearance$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$updateAppearance$3);
                                    authRepositoryImpl$updateAppearance$1.I$0 = localId;
                                    authRepositoryImpl$updateAppearance$1.label = 6;
                                    objCurrentUserWithBalance = authRepositoryImpl4.currentUserWithBalance(iIntValue, authRepositoryImpl$updateAppearance$17);
                                    if (objCurrentUserWithBalance == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    User user5 = (User) objCurrentUserWithBalance;
                                    $this$withLock_u24default$iv2.unlock((Object) null);
                                    user2 = user5;
                                    obj = Result.constructor-impl(user2);
                                    return obj;
                                }
                            }
                            throw new IllegalStateException("No authenticated user".toString());
                        case 3:
                            localId = authRepositoryImpl$updateAppearance$1.I$0;
                            authRepositoryImpl$updateAppearance$3 = (AuthRepositoryImpl$updateAppearance$1) authRepositoryImpl$updateAppearance$1.L$6;
                            $this$withLock_u24default$iv2 = (Mutex) authRepositoryImpl$updateAppearance$1.L$5;
                            freeChoice = (ProfileAppearance) authRepositoryImpl$updateAppearance$1.L$4;
                            current = (Preferences) authRepositoryImpl$updateAppearance$1.L$3;
                            session = (SessionSnapshot) authRepositoryImpl$updateAppearance$1.L$2;
                            $this$updateAppearance_gIAlu_s_u24lambda_u240 = (AuthRepositoryImpl) authRepositoryImpl$updateAppearance$1.L$1;
                            appearance = (ProfileAppearance) authRepositoryImpl$updateAppearance$1.L$0;
                            ResultKt.throwOnFailure($result);
                            authRepositoryImpl$updateAppearance$6 = authRepositoryImpl$updateAppearance$1;
                            authRepositoryImpl$updateAppearance$6.L$0 = SpillingKt.nullOutSpilledVariable(appearance);
                            authRepositoryImpl$updateAppearance$1.L$1 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                            authRepositoryImpl$updateAppearance$1.L$2 = SpillingKt.nullOutSpilledVariable(session);
                            authRepositoryImpl$updateAppearance$1.L$3 = current;
                            authRepositoryImpl$updateAppearance$1.L$4 = freeChoice;
                            authRepositoryImpl$updateAppearance$1.L$5 = $this$withLock_u24default$iv2;
                            authRepositoryImpl$updateAppearance$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$updateAppearance$3);
                            authRepositoryImpl$updateAppearance$1.I$0 = localId;
                            authRepositoryImpl$updateAppearance$1.label = 4;
                            if ($this$updateAppearance_gIAlu_s_u24lambda_u240.checkSession(session, authRepositoryImpl$updateAppearance$6) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            dataStore = $this$updateAppearance_gIAlu_s_u24lambda_u240.dataStore;
                            authRepositoryImpl$updateAppearance$2$2$1 = new AuthRepositoryImpl$updateAppearance$2$2$1($this$updateAppearance_gIAlu_s_u24lambda_u240, localId, freeChoice, null);
                            authRepositoryImpl$updateAppearance$5 = authRepositoryImpl$updateAppearance$1;
                            authRepositoryImpl$updateAppearance$5.L$0 = SpillingKt.nullOutSpilledVariable(appearance);
                            authRepositoryImpl$updateAppearance$1.L$1 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                            authRepositoryImpl$updateAppearance$1.L$2 = SpillingKt.nullOutSpilledVariable(session);
                            authRepositoryImpl$updateAppearance$1.L$3 = current;
                            authRepositoryImpl$updateAppearance$1.L$4 = SpillingKt.nullOutSpilledVariable(freeChoice);
                            authRepositoryImpl$updateAppearance$1.L$5 = $this$withLock_u24default$iv2;
                            authRepositoryImpl$updateAppearance$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$updateAppearance$3);
                            authRepositoryImpl$updateAppearance$1.I$0 = localId;
                            authRepositoryImpl$updateAppearance$1.label = 5;
                            if (PreferencesKt.edit(dataStore, authRepositoryImpl$updateAppearance$2$2$1, authRepositoryImpl$updateAppearance$5) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            AuthRepositoryImpl authRepositoryImpl5 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                            str = (String) current.get(KEY_USER_POINTS);
                            if (str != null) {
                                intOrNull = StringsKt.toIntOrNull(str);
                                if (intOrNull != null) {
                                    iIntValue = intOrNull.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                            } else {
                                iIntValue = 0;
                            }
                            AuthRepositoryImpl$updateAppearance$1 authRepositoryImpl$updateAppearance$18 = authRepositoryImpl$updateAppearance$1;
                            authRepositoryImpl$updateAppearance$18.L$0 = SpillingKt.nullOutSpilledVariable(appearance);
                            authRepositoryImpl$updateAppearance$1.L$1 = SpillingKt.nullOutSpilledVariable($this$updateAppearance_gIAlu_s_u24lambda_u240);
                            authRepositoryImpl$updateAppearance$1.L$2 = SpillingKt.nullOutSpilledVariable(session);
                            authRepositoryImpl$updateAppearance$1.L$3 = SpillingKt.nullOutSpilledVariable(current);
                            authRepositoryImpl$updateAppearance$1.L$4 = SpillingKt.nullOutSpilledVariable(freeChoice);
                            authRepositoryImpl$updateAppearance$1.L$5 = $this$withLock_u24default$iv2;
                            authRepositoryImpl$updateAppearance$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$updateAppearance$3);
                            authRepositoryImpl$updateAppearance$1.I$0 = localId;
                            authRepositoryImpl$updateAppearance$1.label = 6;
                            objCurrentUserWithBalance = authRepositoryImpl5.currentUserWithBalance(iIntValue, authRepositoryImpl$updateAppearance$18);
                            if (objCurrentUserWithBalance == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            User user6 = (User) objCurrentUserWithBalance;
                            $this$withLock_u24default$iv2.unlock((Object) null);
                            user2 = user6;
                            obj = Result.constructor-impl(user2);
                            return obj;
                        case 4:
                            localId = authRepositoryImpl$updateAppearance$1.I$0;
                            authRepositoryImpl$updateAppearance$3 = (AuthRepositoryImpl$updateAppearance$1) authRepositoryImpl$updateAppearance$1.L$6;
                            $this$withLock_u24default$iv2 = (Mutex) authRepositoryImpl$updateAppearance$1.L$5;
                            freeChoice = (ProfileAppearance) authRepositoryImpl$updateAppearance$1.L$4;
                            current = (Preferences) authRepositoryImpl$updateAppearance$1.L$3;
                            session = (SessionSnapshot) authRepositoryImpl$updateAppearance$1.L$2;
                            $this$updateAppearance_gIAlu_s_u24lambda_u240 = (AuthRepositoryImpl) authRepositoryImpl$updateAppearance$1.L$1;
                            appearance = (ProfileAppearance) authRepositoryImpl$updateAppearance$1.L$0;
                            ResultKt.throwOnFailure($result);
                            dataStore = $this$updateAppearance_gIAlu_s_u24lambda_u240.dataStore;
                            authRepositoryImpl$updateAppearance$2$2$1 = new AuthRepositoryImpl$updateAppearance$2$2$1($this$updateAppearance_gIAlu_s_u24lambda_u240, localId, freeChoice, null);
                            authRepositoryImpl$updateAppearance$5 = authRepositoryImpl$updateAppearance$1;
                            authRepositoryImpl$updateAppearance$5.L$0 = SpillingKt.nullOutSpilledVariable(appearance);
                            authRepositoryImpl$updateAppearance$1.L$1 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                            authRepositoryImpl$updateAppearance$1.L$2 = SpillingKt.nullOutSpilledVariable(session);
                            authRepositoryImpl$updateAppearance$1.L$3 = current;
                            authRepositoryImpl$updateAppearance$1.L$4 = SpillingKt.nullOutSpilledVariable(freeChoice);
                            authRepositoryImpl$updateAppearance$1.L$5 = $this$withLock_u24default$iv2;
                            authRepositoryImpl$updateAppearance$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$updateAppearance$3);
                            authRepositoryImpl$updateAppearance$1.I$0 = localId;
                            authRepositoryImpl$updateAppearance$1.label = 5;
                            if (PreferencesKt.edit(dataStore, authRepositoryImpl$updateAppearance$2$2$1, authRepositoryImpl$updateAppearance$5) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            AuthRepositoryImpl authRepositoryImpl6 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                            str = (String) current.get(KEY_USER_POINTS);
                            if (str != null) {
                                intOrNull = StringsKt.toIntOrNull(str);
                                if (intOrNull != null) {
                                    iIntValue = intOrNull.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                            } else {
                                iIntValue = 0;
                            }
                            AuthRepositoryImpl$updateAppearance$1 authRepositoryImpl$updateAppearance$19 = authRepositoryImpl$updateAppearance$1;
                            authRepositoryImpl$updateAppearance$19.L$0 = SpillingKt.nullOutSpilledVariable(appearance);
                            authRepositoryImpl$updateAppearance$1.L$1 = SpillingKt.nullOutSpilledVariable($this$updateAppearance_gIAlu_s_u24lambda_u240);
                            authRepositoryImpl$updateAppearance$1.L$2 = SpillingKt.nullOutSpilledVariable(session);
                            authRepositoryImpl$updateAppearance$1.L$3 = SpillingKt.nullOutSpilledVariable(current);
                            authRepositoryImpl$updateAppearance$1.L$4 = SpillingKt.nullOutSpilledVariable(freeChoice);
                            authRepositoryImpl$updateAppearance$1.L$5 = $this$withLock_u24default$iv2;
                            authRepositoryImpl$updateAppearance$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$updateAppearance$3);
                            authRepositoryImpl$updateAppearance$1.I$0 = localId;
                            authRepositoryImpl$updateAppearance$1.label = 6;
                            objCurrentUserWithBalance = authRepositoryImpl6.currentUserWithBalance(iIntValue, authRepositoryImpl$updateAppearance$19);
                            if (objCurrentUserWithBalance == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            User user7 = (User) objCurrentUserWithBalance;
                            $this$withLock_u24default$iv2.unlock((Object) null);
                            user2 = user7;
                            obj = Result.constructor-impl(user2);
                            return obj;
                        case 5:
                            localId = authRepositoryImpl$updateAppearance$1.I$0;
                            authRepositoryImpl$updateAppearance$3 = (AuthRepositoryImpl$updateAppearance$1) authRepositoryImpl$updateAppearance$1.L$6;
                            $this$withLock_u24default$iv2 = (Mutex) authRepositoryImpl$updateAppearance$1.L$5;
                            freeChoice = (ProfileAppearance) authRepositoryImpl$updateAppearance$1.L$4;
                            current = (Preferences) authRepositoryImpl$updateAppearance$1.L$3;
                            session = (SessionSnapshot) authRepositoryImpl$updateAppearance$1.L$2;
                            $this$updateAppearance_gIAlu_s_u24lambda_u240 = (AuthRepositoryImpl) authRepositoryImpl$updateAppearance$1.L$1;
                            appearance = (ProfileAppearance) authRepositoryImpl$updateAppearance$1.L$0;
                            ResultKt.throwOnFailure($result);
                            AuthRepositoryImpl authRepositoryImpl7 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                            str = (String) current.get(KEY_USER_POINTS);
                            if (str != null) {
                                intOrNull = StringsKt.toIntOrNull(str);
                                if (intOrNull != null) {
                                    iIntValue = intOrNull.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                            } else {
                                iIntValue = 0;
                            }
                            AuthRepositoryImpl$updateAppearance$1 authRepositoryImpl$updateAppearance$110 = authRepositoryImpl$updateAppearance$1;
                            authRepositoryImpl$updateAppearance$110.L$0 = SpillingKt.nullOutSpilledVariable(appearance);
                            authRepositoryImpl$updateAppearance$1.L$1 = SpillingKt.nullOutSpilledVariable($this$updateAppearance_gIAlu_s_u24lambda_u240);
                            authRepositoryImpl$updateAppearance$1.L$2 = SpillingKt.nullOutSpilledVariable(session);
                            authRepositoryImpl$updateAppearance$1.L$3 = SpillingKt.nullOutSpilledVariable(current);
                            authRepositoryImpl$updateAppearance$1.L$4 = SpillingKt.nullOutSpilledVariable(freeChoice);
                            authRepositoryImpl$updateAppearance$1.L$5 = $this$withLock_u24default$iv2;
                            authRepositoryImpl$updateAppearance$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$updateAppearance$3);
                            authRepositoryImpl$updateAppearance$1.I$0 = localId;
                            authRepositoryImpl$updateAppearance$1.label = 6;
                            objCurrentUserWithBalance = authRepositoryImpl7.currentUserWithBalance(iIntValue, authRepositoryImpl$updateAppearance$110);
                            if (objCurrentUserWithBalance == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            User user8 = (User) objCurrentUserWithBalance;
                            $this$withLock_u24default$iv2.unlock((Object) null);
                            user2 = user8;
                            obj = Result.constructor-impl(user2);
                            return obj;
                        case 6:
                            int i = authRepositoryImpl$updateAppearance$1.I$0;
                            $this$withLock_u24default$iv2 = (Mutex) authRepositoryImpl$updateAppearance$1.L$5;
                            ResultKt.throwOnFailure($result);
                            objCurrentUserWithBalance = $result;
                            User user9 = (User) objCurrentUserWithBalance;
                            $this$withLock_u24default$iv2.unlock((Object) null);
                            user2 = user9;
                            obj = Result.constructor-impl(user2);
                            return obj;
                        case 7:
                            localId = authRepositoryImpl$updateAppearance$1.I$0;
                            current = (Preferences) authRepositoryImpl$updateAppearance$1.L$3;
                            session = (SessionSnapshot) authRepositoryImpl$updateAppearance$1.L$2;
                            $this$updateAppearance_gIAlu_s_u24lambda_u240 = (AuthRepositoryImpl) authRepositoryImpl$updateAppearance$1.L$1;
                            appearance = (ProfileAppearance) authRepositoryImpl$updateAppearance$1.L$0;
                            ResultKt.throwOnFailure($result);
                            $this$withLock_u24default$iv = $this$updateAppearance_gIAlu_s_u24lambda_u240.tokenLoadMutex;
                            authRepositoryImpl$updateAppearance$2 = authRepositoryImpl$updateAppearance$1;
                            authRepositoryImpl$updateAppearance$1.L$0 = appearance;
                            authRepositoryImpl$updateAppearance$1.L$1 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                            authRepositoryImpl$updateAppearance$1.L$2 = session;
                            authRepositoryImpl$updateAppearance$1.L$3 = SpillingKt.nullOutSpilledVariable(current);
                            authRepositoryImpl$updateAppearance$1.L$4 = $this$withLock_u24default$iv;
                            authRepositoryImpl$updateAppearance$1.L$5 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$updateAppearance$2);
                            authRepositoryImpl$updateAppearance$1.I$0 = localId;
                            authRepositoryImpl$updateAppearance$1.label = 8;
                            if ($this$withLock_u24default$iv.lock((Object) null, authRepositoryImpl$updateAppearance$2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            authRepositoryImpl$updateAppearance$4 = authRepositoryImpl$updateAppearance$1;
                            authRepositoryImpl$updateAppearance$4.L$0 = appearance;
                            authRepositoryImpl$updateAppearance$1.L$1 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                            authRepositoryImpl$updateAppearance$1.L$2 = session;
                            authRepositoryImpl$updateAppearance$1.L$3 = SpillingKt.nullOutSpilledVariable(current);
                            authRepositoryImpl$updateAppearance$1.L$4 = $this$withLock_u24default$iv;
                            authRepositoryImpl$updateAppearance$1.L$5 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$updateAppearance$2);
                            authRepositoryImpl$updateAppearance$1.I$0 = localId;
                            authRepositoryImpl$updateAppearance$1.label = 9;
                            if ($this$updateAppearance_gIAlu_s_u24lambda_u240.checkSession(session, authRepositoryImpl$updateAppearance$4) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            Unit unit4 = Unit.INSTANCE;
                            $this$withLock_u24default$iv.unlock((Object) null);
                            AuthRepositoryImpl$updateAppearance$1 authRepositoryImpl$updateAppearance$111 = authRepositoryImpl$updateAppearance$1;
                            authRepositoryImpl$updateAppearance$111.L$0 = SpillingKt.nullOutSpilledVariable(appearance);
                            authRepositoryImpl$updateAppearance$1.L$1 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                            authRepositoryImpl$updateAppearance$1.L$2 = session;
                            authRepositoryImpl$updateAppearance$1.L$3 = SpillingKt.nullOutSpilledVariable(current);
                            authRepositoryImpl$updateAppearance$1.L$4 = null;
                            authRepositoryImpl$updateAppearance$1.L$5 = null;
                            authRepositoryImpl$updateAppearance$1.I$0 = localId;
                            authRepositoryImpl$updateAppearance$1.label = 10;
                            objUpdateAppearance = $this$updateAppearance_gIAlu_s_u24lambda_u240.apiService.updateAppearance(session.getToken(), appearance, authRepositoryImpl$updateAppearance$111);
                            if (objUpdateAppearance == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            user = DtoMappersKt.toDomain((UserDto) objUpdateAppearance);
                            authRepositoryImpl$updateAppearance$1.L$0 = SpillingKt.nullOutSpilledVariable(appearance);
                            authRepositoryImpl$updateAppearance$1.L$1 = SpillingKt.nullOutSpilledVariable($this$updateAppearance_gIAlu_s_u24lambda_u240);
                            authRepositoryImpl$updateAppearance$1.L$2 = SpillingKt.nullOutSpilledVariable(session);
                            authRepositoryImpl$updateAppearance$1.L$3 = SpillingKt.nullOutSpilledVariable(current);
                            authRepositoryImpl$updateAppearance$1.L$4 = user;
                            authRepositoryImpl$updateAppearance$1.I$0 = localId;
                            authRepositoryImpl$updateAppearance$1.label = 11;
                            if (saveUser$default$2171806a$16479506($this$updateAppearance_gIAlu_s_u24lambda_u240, user, session, null, false, authRepositoryImpl$updateAppearance$1, 12) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            user2 = user;
                            obj = Result.constructor-impl(user2);
                            return obj;
                        case 8:
                            localId = authRepositoryImpl$updateAppearance$1.I$0;
                            authRepositoryImpl$updateAppearance$2 = (AuthRepositoryImpl$updateAppearance$1) authRepositoryImpl$updateAppearance$1.L$5;
                            $this$withLock_u24default$iv = (Mutex) authRepositoryImpl$updateAppearance$1.L$4;
                            current = (Preferences) authRepositoryImpl$updateAppearance$1.L$3;
                            session = (SessionSnapshot) authRepositoryImpl$updateAppearance$1.L$2;
                            $this$updateAppearance_gIAlu_s_u24lambda_u240 = (AuthRepositoryImpl) authRepositoryImpl$updateAppearance$1.L$1;
                            appearance = (ProfileAppearance) authRepositoryImpl$updateAppearance$1.L$0;
                            ResultKt.throwOnFailure($result);
                            authRepositoryImpl$updateAppearance$4 = authRepositoryImpl$updateAppearance$1;
                            authRepositoryImpl$updateAppearance$4.L$0 = appearance;
                            authRepositoryImpl$updateAppearance$1.L$1 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                            authRepositoryImpl$updateAppearance$1.L$2 = session;
                            authRepositoryImpl$updateAppearance$1.L$3 = SpillingKt.nullOutSpilledVariable(current);
                            authRepositoryImpl$updateAppearance$1.L$4 = $this$withLock_u24default$iv;
                            authRepositoryImpl$updateAppearance$1.L$5 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$updateAppearance$2);
                            authRepositoryImpl$updateAppearance$1.I$0 = localId;
                            authRepositoryImpl$updateAppearance$1.label = 9;
                            if ($this$updateAppearance_gIAlu_s_u24lambda_u240.checkSession(session, authRepositoryImpl$updateAppearance$4) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            Unit unit5 = Unit.INSTANCE;
                            $this$withLock_u24default$iv.unlock((Object) null);
                            AuthRepositoryImpl$updateAppearance$1 authRepositoryImpl$updateAppearance$112 = authRepositoryImpl$updateAppearance$1;
                            authRepositoryImpl$updateAppearance$112.L$0 = SpillingKt.nullOutSpilledVariable(appearance);
                            authRepositoryImpl$updateAppearance$1.L$1 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                            authRepositoryImpl$updateAppearance$1.L$2 = session;
                            authRepositoryImpl$updateAppearance$1.L$3 = SpillingKt.nullOutSpilledVariable(current);
                            authRepositoryImpl$updateAppearance$1.L$4 = null;
                            authRepositoryImpl$updateAppearance$1.L$5 = null;
                            authRepositoryImpl$updateAppearance$1.I$0 = localId;
                            authRepositoryImpl$updateAppearance$1.label = 10;
                            objUpdateAppearance = $this$updateAppearance_gIAlu_s_u24lambda_u240.apiService.updateAppearance(session.getToken(), appearance, authRepositoryImpl$updateAppearance$112);
                            if (objUpdateAppearance == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            user = DtoMappersKt.toDomain((UserDto) objUpdateAppearance);
                            authRepositoryImpl$updateAppearance$1.L$0 = SpillingKt.nullOutSpilledVariable(appearance);
                            authRepositoryImpl$updateAppearance$1.L$1 = SpillingKt.nullOutSpilledVariable($this$updateAppearance_gIAlu_s_u24lambda_u240);
                            authRepositoryImpl$updateAppearance$1.L$2 = SpillingKt.nullOutSpilledVariable(session);
                            authRepositoryImpl$updateAppearance$1.L$3 = SpillingKt.nullOutSpilledVariable(current);
                            authRepositoryImpl$updateAppearance$1.L$4 = user;
                            authRepositoryImpl$updateAppearance$1.I$0 = localId;
                            authRepositoryImpl$updateAppearance$1.label = 11;
                            if (saveUser$default$2171806a$16479506($this$updateAppearance_gIAlu_s_u24lambda_u240, user, session, null, false, authRepositoryImpl$updateAppearance$1, 12) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            user2 = user;
                            obj = Result.constructor-impl(user2);
                            return obj;
                        case 9:
                            localId = authRepositoryImpl$updateAppearance$1.I$0;
                            $this$withLock_u24default$iv = (Mutex) authRepositoryImpl$updateAppearance$1.L$4;
                            current = (Preferences) authRepositoryImpl$updateAppearance$1.L$3;
                            session = (SessionSnapshot) authRepositoryImpl$updateAppearance$1.L$2;
                            $this$updateAppearance_gIAlu_s_u24lambda_u240 = (AuthRepositoryImpl) authRepositoryImpl$updateAppearance$1.L$1;
                            appearance = (ProfileAppearance) authRepositoryImpl$updateAppearance$1.L$0;
                            ResultKt.throwOnFailure($result);
                            Unit unit6 = Unit.INSTANCE;
                            $this$withLock_u24default$iv.unlock((Object) null);
                            AuthRepositoryImpl$updateAppearance$1 authRepositoryImpl$updateAppearance$113 = authRepositoryImpl$updateAppearance$1;
                            authRepositoryImpl$updateAppearance$113.L$0 = SpillingKt.nullOutSpilledVariable(appearance);
                            authRepositoryImpl$updateAppearance$1.L$1 = $this$updateAppearance_gIAlu_s_u24lambda_u240;
                            authRepositoryImpl$updateAppearance$1.L$2 = session;
                            authRepositoryImpl$updateAppearance$1.L$3 = SpillingKt.nullOutSpilledVariable(current);
                            authRepositoryImpl$updateAppearance$1.L$4 = null;
                            authRepositoryImpl$updateAppearance$1.L$5 = null;
                            authRepositoryImpl$updateAppearance$1.I$0 = localId;
                            authRepositoryImpl$updateAppearance$1.label = 10;
                            objUpdateAppearance = $this$updateAppearance_gIAlu_s_u24lambda_u240.apiService.updateAppearance(session.getToken(), appearance, authRepositoryImpl$updateAppearance$113);
                            if (objUpdateAppearance == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            user = DtoMappersKt.toDomain((UserDto) objUpdateAppearance);
                            authRepositoryImpl$updateAppearance$1.L$0 = SpillingKt.nullOutSpilledVariable(appearance);
                            authRepositoryImpl$updateAppearance$1.L$1 = SpillingKt.nullOutSpilledVariable($this$updateAppearance_gIAlu_s_u24lambda_u240);
                            authRepositoryImpl$updateAppearance$1.L$2 = SpillingKt.nullOutSpilledVariable(session);
                            authRepositoryImpl$updateAppearance$1.L$3 = SpillingKt.nullOutSpilledVariable(current);
                            authRepositoryImpl$updateAppearance$1.L$4 = user;
                            authRepositoryImpl$updateAppearance$1.I$0 = localId;
                            authRepositoryImpl$updateAppearance$1.label = 11;
                            if (saveUser$default$2171806a$16479506($this$updateAppearance_gIAlu_s_u24lambda_u240, user, session, null, false, authRepositoryImpl$updateAppearance$1, 12) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            user2 = user;
                            obj = Result.constructor-impl(user2);
                            return obj;
                        case 10:
                            localId = authRepositoryImpl$updateAppearance$1.I$0;
                            current = (Preferences) authRepositoryImpl$updateAppearance$1.L$3;
                            session = (SessionSnapshot) authRepositoryImpl$updateAppearance$1.L$2;
                            $this$updateAppearance_gIAlu_s_u24lambda_u240 = (AuthRepositoryImpl) authRepositoryImpl$updateAppearance$1.L$1;
                            appearance = (ProfileAppearance) authRepositoryImpl$updateAppearance$1.L$0;
                            ResultKt.throwOnFailure($result);
                            objUpdateAppearance = $result;
                            user = DtoMappersKt.toDomain((UserDto) objUpdateAppearance);
                            authRepositoryImpl$updateAppearance$1.L$0 = SpillingKt.nullOutSpilledVariable(appearance);
                            authRepositoryImpl$updateAppearance$1.L$1 = SpillingKt.nullOutSpilledVariable($this$updateAppearance_gIAlu_s_u24lambda_u240);
                            authRepositoryImpl$updateAppearance$1.L$2 = SpillingKt.nullOutSpilledVariable(session);
                            authRepositoryImpl$updateAppearance$1.L$3 = SpillingKt.nullOutSpilledVariable(current);
                            authRepositoryImpl$updateAppearance$1.L$4 = user;
                            authRepositoryImpl$updateAppearance$1.I$0 = localId;
                            authRepositoryImpl$updateAppearance$1.label = 11;
                            if (saveUser$default$2171806a$16479506($this$updateAppearance_gIAlu_s_u24lambda_u240, user, session, null, false, authRepositoryImpl$updateAppearance$1, 12) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            user2 = user;
                            obj = Result.constructor-impl(user2);
                            return obj;
                        case 11:
                            int i2 = authRepositoryImpl$updateAppearance$1.I$0;
                            user = (User) authRepositoryImpl$updateAppearance$1.L$4;
                            ResultKt.throwOnFailure($result);
                            user2 = user;
                            obj = Result.constructor-impl(user2);
                            return obj;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (Throwable th) {
                    $this$withLock_u24default$iv2.unlock((Object) null);
                    throw th;
                }
            } catch (Throwable th2) {
                $this$withLock_u24default$iv.unlock((Object) null);
                throw th2;
            }
        } catch (Throwable th3) {
            Result.Companion companion5 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th3));
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x015d  */
    /* JADX WARN: Code duplicated, block: B:28:0x020a  */
    /* JADX WARN: Code duplicated, block: B:34:0x026d A[Catch: Throwable -> 0x0465, TRY_LEAVE, TryCatch #0 {Throwable -> 0x0465, blocks: (B:11:0x0074, B:18:0x00fa, B:25:0x01aa, B:32:0x0261, B:34:0x026d, B:41:0x0333, B:43:0x0344, B:44:0x034f, B:46:0x035b, B:51:0x036b, B:52:0x037e, B:54:0x0391, B:58:0x039e, B:64:0x045b, B:17:0x00f3, B:24:0x01a3, B:31:0x025a, B:40:0x032c, B:63:0x0456), top: B:71:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:43:0x0344 A[Catch: Throwable -> 0x0465, TryCatch #0 {Throwable -> 0x0465, blocks: (B:11:0x0074, B:18:0x00fa, B:25:0x01aa, B:32:0x0261, B:34:0x026d, B:41:0x0333, B:43:0x0344, B:44:0x034f, B:46:0x035b, B:51:0x036b, B:52:0x037e, B:54:0x0391, B:58:0x039e, B:64:0x045b, B:17:0x00f3, B:24:0x01a3, B:31:0x025a, B:40:0x032c, B:63:0x0456), top: B:71:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x035b A[Catch: Throwable -> 0x0465, TryCatch #0 {Throwable -> 0x0465, blocks: (B:11:0x0074, B:18:0x00fa, B:25:0x01aa, B:32:0x0261, B:34:0x026d, B:41:0x0333, B:43:0x0344, B:44:0x034f, B:46:0x035b, B:51:0x036b, B:52:0x037e, B:54:0x0391, B:58:0x039e, B:64:0x045b, B:17:0x00f3, B:24:0x01a3, B:31:0x025a, B:40:0x032c, B:63:0x0456), top: B:71:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0363  */
    /* JADX WARN: Code duplicated, block: B:51:0x036b A[Catch: Throwable -> 0x0465, TryCatch #0 {Throwable -> 0x0465, blocks: (B:11:0x0074, B:18:0x00fa, B:25:0x01aa, B:32:0x0261, B:34:0x026d, B:41:0x0333, B:43:0x0344, B:44:0x034f, B:46:0x035b, B:51:0x036b, B:52:0x037e, B:54:0x0391, B:58:0x039e, B:64:0x045b, B:17:0x00f3, B:24:0x01a3, B:31:0x025a, B:40:0x032c, B:63:0x0456), top: B:71:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0391 A[Catch: Throwable -> 0x0465, TryCatch #0 {Throwable -> 0x0465, blocks: (B:11:0x0074, B:18:0x00fa, B:25:0x01aa, B:32:0x0261, B:34:0x026d, B:41:0x0333, B:43:0x0344, B:44:0x034f, B:46:0x035b, B:51:0x036b, B:52:0x037e, B:54:0x0391, B:58:0x039e, B:64:0x045b, B:17:0x00f3, B:24:0x01a3, B:31:0x025a, B:40:0x032c, B:63:0x0456), top: B:71:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0399  */
    /* JADX WARN: Code duplicated, block: B:60:0x0401  */
    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository
    /* JADX INFO: renamed from: updateProfile-hUnOzRk, reason: not valid java name */
    public final Object mo239updateProfilehUnOzRk(String name, String email, String currentPassword, String password, String avatar, Continuation<? super Result<User>> continuation) {
        AuthRepositoryImpl$updateProfile$1 authRepositoryImpl$updateProfile$1;
        Object obj;
        User user;
        UserDto userDto;
        SessionSnapshot session;
        AuthRepositoryImpl $this$updateProfile_hUnOzRk_u24lambda_u240;
        Object objFirst;
        Object objRestoreLocalFrame;
        Object objUpdateProfile;
        Object objCaptureSession;
        AuthRepositoryImpl authRepositoryImpl;
        User user2;
        SessionSnapshot sessionSnapshot;
        String premiumEntitlement;
        boolean z;
        AuthRepositoryImpl$updateProfile$1 authRepositoryImpl$updateProfile$2;
        String avatarPath;
        String localAvatar;
        String str;
        boolean z2;
        User user3;
        if (continuation instanceof AuthRepositoryImpl$updateProfile$1) {
            AuthRepositoryImpl$updateProfile$1 authRepositoryImpl$updateProfile$3 = (AuthRepositoryImpl$updateProfile$1) continuation;
            authRepositoryImpl$updateProfile$1 = authRepositoryImpl$updateProfile$3;
            if ((authRepositoryImpl$updateProfile$3.label & Integer.MIN_VALUE) != 0) {
                authRepositoryImpl$updateProfile$1.label -= Integer.MIN_VALUE;
            } else {
                authRepositoryImpl$updateProfile$1 = new AuthRepositoryImpl$updateProfile$1(this, continuation);
            }
        } else {
            authRepositoryImpl$updateProfile$1 = new AuthRepositoryImpl$updateProfile$1(this, continuation);
        }
        Object $result = authRepositoryImpl$updateProfile$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (authRepositoryImpl$updateProfile$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Result.Companion companion = Result.Companion;
                    AuthRepositoryImpl authRepositoryImpl2 = this;
                    $this$updateProfile_hUnOzRk_u24lambda_u240 = authRepositoryImpl2;
                    AuthRepositoryImpl$updateProfile$1 authRepositoryImpl$updateProfile$4 = authRepositoryImpl$updateProfile$1;
                    authRepositoryImpl$updateProfile$4.L$0 = name;
                    authRepositoryImpl$updateProfile$1.L$1 = email;
                    authRepositoryImpl$updateProfile$1.L$2 = currentPassword;
                    authRepositoryImpl$updateProfile$1.L$3 = password;
                    authRepositoryImpl$updateProfile$1.L$4 = avatar;
                    authRepositoryImpl$updateProfile$1.L$5 = $this$updateProfile_hUnOzRk_u24lambda_u240;
                    authRepositoryImpl$updateProfile$1.label = 1;
                    objCaptureSession = authRepositoryImpl2.captureSession(authRepositoryImpl$updateProfile$4);
                    if (objCaptureSession == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    session = (SessionSnapshot) objCaptureSession;
                    AuthRepositoryImpl$updateProfile$1 authRepositoryImpl$updateProfile$5 = authRepositoryImpl$updateProfile$1;
                    authRepositoryImpl$updateProfile$5.L$0 = SpillingKt.nullOutSpilledVariable(name);
                    authRepositoryImpl$updateProfile$1.L$1 = SpillingKt.nullOutSpilledVariable(email);
                    authRepositoryImpl$updateProfile$1.L$2 = SpillingKt.nullOutSpilledVariable(currentPassword);
                    authRepositoryImpl$updateProfile$1.L$3 = SpillingKt.nullOutSpilledVariable(password);
                    authRepositoryImpl$updateProfile$1.L$4 = SpillingKt.nullOutSpilledVariable(avatar);
                    authRepositoryImpl$updateProfile$1.L$5 = $this$updateProfile_hUnOzRk_u24lambda_u240;
                    authRepositoryImpl$updateProfile$1.L$6 = session;
                    authRepositoryImpl$updateProfile$1.label = 2;
                    objUpdateProfile = $this$updateProfile_hUnOzRk_u24lambda_u240.apiService.updateProfile(session.getToken(), name, email, currentPassword, password, avatar, authRepositoryImpl$updateProfile$5);
                    if (objUpdateProfile == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    userDto = (UserDto) objUpdateProfile;
                    User domain = DtoMappersKt.toDomain(userDto);
                    AuthRepositoryImpl$updateProfile$1 authRepositoryImpl$updateProfile$6 = authRepositoryImpl$updateProfile$1;
                    authRepositoryImpl$updateProfile$6.L$0 = SpillingKt.nullOutSpilledVariable(name);
                    authRepositoryImpl$updateProfile$1.L$1 = SpillingKt.nullOutSpilledVariable(email);
                    authRepositoryImpl$updateProfile$1.L$2 = SpillingKt.nullOutSpilledVariable(currentPassword);
                    authRepositoryImpl$updateProfile$1.L$3 = SpillingKt.nullOutSpilledVariable(password);
                    authRepositoryImpl$updateProfile$1.L$4 = SpillingKt.nullOutSpilledVariable(avatar);
                    authRepositoryImpl$updateProfile$1.L$5 = $this$updateProfile_hUnOzRk_u24lambda_u240;
                    authRepositoryImpl$updateProfile$1.L$6 = session;
                    authRepositoryImpl$updateProfile$1.L$7 = userDto;
                    authRepositoryImpl$updateProfile$1.label = 3;
                    objRestoreLocalFrame = $this$updateProfile_hUnOzRk_u24lambda_u240.restoreLocalFrame(domain, authRepositoryImpl$updateProfile$6);
                    if (objRestoreLocalFrame == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    user3 = (User) objRestoreLocalFrame;
                    user = user3;
                    if (user3.isPremium() == 0) {
                        Flow data = $this$updateProfile_hUnOzRk_u24lambda_u240.dataStore.getData();
                        AuthRepositoryImpl$updateProfile$1 authRepositoryImpl$updateProfile$7 = authRepositoryImpl$updateProfile$1;
                        authRepositoryImpl$updateProfile$7.L$0 = SpillingKt.nullOutSpilledVariable(name);
                        authRepositoryImpl$updateProfile$1.L$1 = SpillingKt.nullOutSpilledVariable(email);
                        authRepositoryImpl$updateProfile$1.L$2 = SpillingKt.nullOutSpilledVariable(currentPassword);
                        authRepositoryImpl$updateProfile$1.L$3 = SpillingKt.nullOutSpilledVariable(password);
                        authRepositoryImpl$updateProfile$1.L$4 = SpillingKt.nullOutSpilledVariable(avatar);
                        authRepositoryImpl$updateProfile$1.L$5 = $this$updateProfile_hUnOzRk_u24lambda_u240;
                        authRepositoryImpl$updateProfile$1.L$6 = session;
                        authRepositoryImpl$updateProfile$1.L$7 = userDto;
                        authRepositoryImpl$updateProfile$1.L$8$5f790d9c = user;
                        authRepositoryImpl$updateProfile$1.label = 4;
                        objFirst = FlowKt.first(data, authRepositoryImpl$updateProfile$7);
                        if (objFirst == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        avatarPath = (String) ((Preferences) objFirst).get(KEY_USER_AVATAR);
                        if (avatarPath == null) {
                            avatarPath = AvatarStorage.INSTANCE.getAvatarPath(user.getId());
                        }
                        localAvatar = avatarPath;
                        str = avatarPath;
                        if (str != null || StringsKt.isBlank(str)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            user = User.copy$default$5a04726d(user, 0, null, null, localAvatar, 0, 0, null, null, 247);
                        }
                    }
                    authRepositoryImpl = $this$updateProfile_hUnOzRk_u24lambda_u240;
                    user2 = user;
                    sessionSnapshot = session;
                    premiumEntitlement = userDto.getPremiumEntitlement();
                    if (userDto.getPremiumEntitlement() == null || userDto.isPremium() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    authRepositoryImpl$updateProfile$2 = authRepositoryImpl$updateProfile$1;
                    authRepositoryImpl$updateProfile$2.L$0 = SpillingKt.nullOutSpilledVariable(name);
                    authRepositoryImpl$updateProfile$1.L$1 = SpillingKt.nullOutSpilledVariable(email);
                    authRepositoryImpl$updateProfile$1.L$2 = SpillingKt.nullOutSpilledVariable(currentPassword);
                    authRepositoryImpl$updateProfile$1.L$3 = SpillingKt.nullOutSpilledVariable(password);
                    authRepositoryImpl$updateProfile$1.L$4 = SpillingKt.nullOutSpilledVariable(avatar);
                    authRepositoryImpl$updateProfile$1.L$5 = SpillingKt.nullOutSpilledVariable($this$updateProfile_hUnOzRk_u24lambda_u240);
                    authRepositoryImpl$updateProfile$1.L$6 = SpillingKt.nullOutSpilledVariable(session);
                    authRepositoryImpl$updateProfile$1.L$7 = SpillingKt.nullOutSpilledVariable(userDto);
                    authRepositoryImpl$updateProfile$1.L$8$5f790d9c = user;
                    authRepositoryImpl$updateProfile$1.label = 5;
                    if (authRepositoryImpl.saveUser(user2, sessionSnapshot, premiumEntitlement, z, authRepositoryImpl$updateProfile$2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = Result.constructor-impl(user);
                    return obj;
                case 1:
                    $this$updateProfile_hUnOzRk_u24lambda_u240 = (AuthRepositoryImpl) authRepositoryImpl$updateProfile$1.L$5;
                    avatar = (String) authRepositoryImpl$updateProfile$1.L$4;
                    password = (String) authRepositoryImpl$updateProfile$1.L$3;
                    currentPassword = (String) authRepositoryImpl$updateProfile$1.L$2;
                    email = (String) authRepositoryImpl$updateProfile$1.L$1;
                    name = (String) authRepositoryImpl$updateProfile$1.L$0;
                    ResultKt.throwOnFailure($result);
                    objCaptureSession = $result;
                    session = (SessionSnapshot) objCaptureSession;
                    AuthRepositoryImpl$updateProfile$1 authRepositoryImpl$updateProfile$8 = authRepositoryImpl$updateProfile$1;
                    authRepositoryImpl$updateProfile$8.L$0 = SpillingKt.nullOutSpilledVariable(name);
                    authRepositoryImpl$updateProfile$1.L$1 = SpillingKt.nullOutSpilledVariable(email);
                    authRepositoryImpl$updateProfile$1.L$2 = SpillingKt.nullOutSpilledVariable(currentPassword);
                    authRepositoryImpl$updateProfile$1.L$3 = SpillingKt.nullOutSpilledVariable(password);
                    authRepositoryImpl$updateProfile$1.L$4 = SpillingKt.nullOutSpilledVariable(avatar);
                    authRepositoryImpl$updateProfile$1.L$5 = $this$updateProfile_hUnOzRk_u24lambda_u240;
                    authRepositoryImpl$updateProfile$1.L$6 = session;
                    authRepositoryImpl$updateProfile$1.label = 2;
                    objUpdateProfile = $this$updateProfile_hUnOzRk_u24lambda_u240.apiService.updateProfile(session.getToken(), name, email, currentPassword, password, avatar, authRepositoryImpl$updateProfile$8);
                    if (objUpdateProfile == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    userDto = (UserDto) objUpdateProfile;
                    User domain2 = DtoMappersKt.toDomain(userDto);
                    AuthRepositoryImpl$updateProfile$1 authRepositoryImpl$updateProfile$9 = authRepositoryImpl$updateProfile$1;
                    authRepositoryImpl$updateProfile$9.L$0 = SpillingKt.nullOutSpilledVariable(name);
                    authRepositoryImpl$updateProfile$1.L$1 = SpillingKt.nullOutSpilledVariable(email);
                    authRepositoryImpl$updateProfile$1.L$2 = SpillingKt.nullOutSpilledVariable(currentPassword);
                    authRepositoryImpl$updateProfile$1.L$3 = SpillingKt.nullOutSpilledVariable(password);
                    authRepositoryImpl$updateProfile$1.L$4 = SpillingKt.nullOutSpilledVariable(avatar);
                    authRepositoryImpl$updateProfile$1.L$5 = $this$updateProfile_hUnOzRk_u24lambda_u240;
                    authRepositoryImpl$updateProfile$1.L$6 = session;
                    authRepositoryImpl$updateProfile$1.L$7 = userDto;
                    authRepositoryImpl$updateProfile$1.label = 3;
                    objRestoreLocalFrame = $this$updateProfile_hUnOzRk_u24lambda_u240.restoreLocalFrame(domain2, authRepositoryImpl$updateProfile$9);
                    if (objRestoreLocalFrame == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    user3 = (User) objRestoreLocalFrame;
                    user = user3;
                    if (user3.isPremium() == 0) {
                        Flow data2 = $this$updateProfile_hUnOzRk_u24lambda_u240.dataStore.getData();
                        AuthRepositoryImpl$updateProfile$1 authRepositoryImpl$updateProfile$10 = authRepositoryImpl$updateProfile$1;
                        authRepositoryImpl$updateProfile$10.L$0 = SpillingKt.nullOutSpilledVariable(name);
                        authRepositoryImpl$updateProfile$1.L$1 = SpillingKt.nullOutSpilledVariable(email);
                        authRepositoryImpl$updateProfile$1.L$2 = SpillingKt.nullOutSpilledVariable(currentPassword);
                        authRepositoryImpl$updateProfile$1.L$3 = SpillingKt.nullOutSpilledVariable(password);
                        authRepositoryImpl$updateProfile$1.L$4 = SpillingKt.nullOutSpilledVariable(avatar);
                        authRepositoryImpl$updateProfile$1.L$5 = $this$updateProfile_hUnOzRk_u24lambda_u240;
                        authRepositoryImpl$updateProfile$1.L$6 = session;
                        authRepositoryImpl$updateProfile$1.L$7 = userDto;
                        authRepositoryImpl$updateProfile$1.L$8$5f790d9c = user;
                        authRepositoryImpl$updateProfile$1.label = 4;
                        objFirst = FlowKt.first(data2, authRepositoryImpl$updateProfile$10);
                        if (objFirst == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        avatarPath = (String) ((Preferences) objFirst).get(KEY_USER_AVATAR);
                        if (avatarPath == null) {
                            avatarPath = AvatarStorage.INSTANCE.getAvatarPath(user.getId());
                        }
                        localAvatar = avatarPath;
                        str = avatarPath;
                        if (str != null) {
                            z2 = true;
                        } else {
                            z2 = true;
                        }
                        if (!z2) {
                            user = User.copy$default$5a04726d(user, 0, null, null, localAvatar, 0, 0, null, null, 247);
                        }
                    }
                    authRepositoryImpl = $this$updateProfile_hUnOzRk_u24lambda_u240;
                    user2 = user;
                    sessionSnapshot = session;
                    premiumEntitlement = userDto.getPremiumEntitlement();
                    if (userDto.getPremiumEntitlement() == null) {
                        z = true;
                    } else {
                        z = true;
                    }
                    authRepositoryImpl$updateProfile$2 = authRepositoryImpl$updateProfile$1;
                    authRepositoryImpl$updateProfile$2.L$0 = SpillingKt.nullOutSpilledVariable(name);
                    authRepositoryImpl$updateProfile$1.L$1 = SpillingKt.nullOutSpilledVariable(email);
                    authRepositoryImpl$updateProfile$1.L$2 = SpillingKt.nullOutSpilledVariable(currentPassword);
                    authRepositoryImpl$updateProfile$1.L$3 = SpillingKt.nullOutSpilledVariable(password);
                    authRepositoryImpl$updateProfile$1.L$4 = SpillingKt.nullOutSpilledVariable(avatar);
                    authRepositoryImpl$updateProfile$1.L$5 = SpillingKt.nullOutSpilledVariable($this$updateProfile_hUnOzRk_u24lambda_u240);
                    authRepositoryImpl$updateProfile$1.L$6 = SpillingKt.nullOutSpilledVariable(session);
                    authRepositoryImpl$updateProfile$1.L$7 = SpillingKt.nullOutSpilledVariable(userDto);
                    authRepositoryImpl$updateProfile$1.L$8$5f790d9c = user;
                    authRepositoryImpl$updateProfile$1.label = 5;
                    if (authRepositoryImpl.saveUser(user2, sessionSnapshot, premiumEntitlement, z, authRepositoryImpl$updateProfile$2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = Result.constructor-impl(user);
                    return obj;
                case 2:
                    session = (SessionSnapshot) authRepositoryImpl$updateProfile$1.L$6;
                    $this$updateProfile_hUnOzRk_u24lambda_u240 = (AuthRepositoryImpl) authRepositoryImpl$updateProfile$1.L$5;
                    avatar = (String) authRepositoryImpl$updateProfile$1.L$4;
                    password = (String) authRepositoryImpl$updateProfile$1.L$3;
                    currentPassword = (String) authRepositoryImpl$updateProfile$1.L$2;
                    email = (String) authRepositoryImpl$updateProfile$1.L$1;
                    name = (String) authRepositoryImpl$updateProfile$1.L$0;
                    ResultKt.throwOnFailure($result);
                    objUpdateProfile = $result;
                    userDto = (UserDto) objUpdateProfile;
                    User domain3 = DtoMappersKt.toDomain(userDto);
                    AuthRepositoryImpl$updateProfile$1 authRepositoryImpl$updateProfile$11 = authRepositoryImpl$updateProfile$1;
                    authRepositoryImpl$updateProfile$11.L$0 = SpillingKt.nullOutSpilledVariable(name);
                    authRepositoryImpl$updateProfile$1.L$1 = SpillingKt.nullOutSpilledVariable(email);
                    authRepositoryImpl$updateProfile$1.L$2 = SpillingKt.nullOutSpilledVariable(currentPassword);
                    authRepositoryImpl$updateProfile$1.L$3 = SpillingKt.nullOutSpilledVariable(password);
                    authRepositoryImpl$updateProfile$1.L$4 = SpillingKt.nullOutSpilledVariable(avatar);
                    authRepositoryImpl$updateProfile$1.L$5 = $this$updateProfile_hUnOzRk_u24lambda_u240;
                    authRepositoryImpl$updateProfile$1.L$6 = session;
                    authRepositoryImpl$updateProfile$1.L$7 = userDto;
                    authRepositoryImpl$updateProfile$1.label = 3;
                    objRestoreLocalFrame = $this$updateProfile_hUnOzRk_u24lambda_u240.restoreLocalFrame(domain3, authRepositoryImpl$updateProfile$11);
                    if (objRestoreLocalFrame == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    user3 = (User) objRestoreLocalFrame;
                    user = user3;
                    if (user3.isPremium() == 0) {
                        Flow data3 = $this$updateProfile_hUnOzRk_u24lambda_u240.dataStore.getData();
                        AuthRepositoryImpl$updateProfile$1 authRepositoryImpl$updateProfile$12 = authRepositoryImpl$updateProfile$1;
                        authRepositoryImpl$updateProfile$12.L$0 = SpillingKt.nullOutSpilledVariable(name);
                        authRepositoryImpl$updateProfile$1.L$1 = SpillingKt.nullOutSpilledVariable(email);
                        authRepositoryImpl$updateProfile$1.L$2 = SpillingKt.nullOutSpilledVariable(currentPassword);
                        authRepositoryImpl$updateProfile$1.L$3 = SpillingKt.nullOutSpilledVariable(password);
                        authRepositoryImpl$updateProfile$1.L$4 = SpillingKt.nullOutSpilledVariable(avatar);
                        authRepositoryImpl$updateProfile$1.L$5 = $this$updateProfile_hUnOzRk_u24lambda_u240;
                        authRepositoryImpl$updateProfile$1.L$6 = session;
                        authRepositoryImpl$updateProfile$1.L$7 = userDto;
                        authRepositoryImpl$updateProfile$1.L$8$5f790d9c = user;
                        authRepositoryImpl$updateProfile$1.label = 4;
                        objFirst = FlowKt.first(data3, authRepositoryImpl$updateProfile$12);
                        if (objFirst == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        avatarPath = (String) ((Preferences) objFirst).get(KEY_USER_AVATAR);
                        if (avatarPath == null) {
                            avatarPath = AvatarStorage.INSTANCE.getAvatarPath(user.getId());
                        }
                        localAvatar = avatarPath;
                        str = avatarPath;
                        if (str != null) {
                            z2 = true;
                        } else {
                            z2 = true;
                        }
                        if (!z2) {
                            user = User.copy$default$5a04726d(user, 0, null, null, localAvatar, 0, 0, null, null, 247);
                        }
                    }
                    authRepositoryImpl = $this$updateProfile_hUnOzRk_u24lambda_u240;
                    user2 = user;
                    sessionSnapshot = session;
                    premiumEntitlement = userDto.getPremiumEntitlement();
                    if (userDto.getPremiumEntitlement() == null) {
                        z = true;
                    } else {
                        z = true;
                    }
                    authRepositoryImpl$updateProfile$2 = authRepositoryImpl$updateProfile$1;
                    authRepositoryImpl$updateProfile$2.L$0 = SpillingKt.nullOutSpilledVariable(name);
                    authRepositoryImpl$updateProfile$1.L$1 = SpillingKt.nullOutSpilledVariable(email);
                    authRepositoryImpl$updateProfile$1.L$2 = SpillingKt.nullOutSpilledVariable(currentPassword);
                    authRepositoryImpl$updateProfile$1.L$3 = SpillingKt.nullOutSpilledVariable(password);
                    authRepositoryImpl$updateProfile$1.L$4 = SpillingKt.nullOutSpilledVariable(avatar);
                    authRepositoryImpl$updateProfile$1.L$5 = SpillingKt.nullOutSpilledVariable($this$updateProfile_hUnOzRk_u24lambda_u240);
                    authRepositoryImpl$updateProfile$1.L$6 = SpillingKt.nullOutSpilledVariable(session);
                    authRepositoryImpl$updateProfile$1.L$7 = SpillingKt.nullOutSpilledVariable(userDto);
                    authRepositoryImpl$updateProfile$1.L$8$5f790d9c = user;
                    authRepositoryImpl$updateProfile$1.label = 5;
                    if (authRepositoryImpl.saveUser(user2, sessionSnapshot, premiumEntitlement, z, authRepositoryImpl$updateProfile$2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = Result.constructor-impl(user);
                    return obj;
                case 3:
                    userDto = (UserDto) authRepositoryImpl$updateProfile$1.L$7;
                    session = (SessionSnapshot) authRepositoryImpl$updateProfile$1.L$6;
                    $this$updateProfile_hUnOzRk_u24lambda_u240 = (AuthRepositoryImpl) authRepositoryImpl$updateProfile$1.L$5;
                    avatar = (String) authRepositoryImpl$updateProfile$1.L$4;
                    password = (String) authRepositoryImpl$updateProfile$1.L$3;
                    currentPassword = (String) authRepositoryImpl$updateProfile$1.L$2;
                    email = (String) authRepositoryImpl$updateProfile$1.L$1;
                    name = (String) authRepositoryImpl$updateProfile$1.L$0;
                    ResultKt.throwOnFailure($result);
                    objRestoreLocalFrame = $result;
                    user3 = (User) objRestoreLocalFrame;
                    user = user3;
                    if (user3.isPremium() == 0) {
                        Flow data4 = $this$updateProfile_hUnOzRk_u24lambda_u240.dataStore.getData();
                        AuthRepositoryImpl$updateProfile$1 authRepositoryImpl$updateProfile$13 = authRepositoryImpl$updateProfile$1;
                        authRepositoryImpl$updateProfile$13.L$0 = SpillingKt.nullOutSpilledVariable(name);
                        authRepositoryImpl$updateProfile$1.L$1 = SpillingKt.nullOutSpilledVariable(email);
                        authRepositoryImpl$updateProfile$1.L$2 = SpillingKt.nullOutSpilledVariable(currentPassword);
                        authRepositoryImpl$updateProfile$1.L$3 = SpillingKt.nullOutSpilledVariable(password);
                        authRepositoryImpl$updateProfile$1.L$4 = SpillingKt.nullOutSpilledVariable(avatar);
                        authRepositoryImpl$updateProfile$1.L$5 = $this$updateProfile_hUnOzRk_u24lambda_u240;
                        authRepositoryImpl$updateProfile$1.L$6 = session;
                        authRepositoryImpl$updateProfile$1.L$7 = userDto;
                        authRepositoryImpl$updateProfile$1.L$8$5f790d9c = user;
                        authRepositoryImpl$updateProfile$1.label = 4;
                        objFirst = FlowKt.first(data4, authRepositoryImpl$updateProfile$13);
                        if (objFirst == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        avatarPath = (String) ((Preferences) objFirst).get(KEY_USER_AVATAR);
                        if (avatarPath == null) {
                            avatarPath = AvatarStorage.INSTANCE.getAvatarPath(user.getId());
                        }
                        localAvatar = avatarPath;
                        str = avatarPath;
                        if (str != null) {
                            z2 = true;
                        } else {
                            z2 = true;
                        }
                        if (!z2) {
                            user = User.copy$default$5a04726d(user, 0, null, null, localAvatar, 0, 0, null, null, 247);
                        }
                    }
                    authRepositoryImpl = $this$updateProfile_hUnOzRk_u24lambda_u240;
                    user2 = user;
                    sessionSnapshot = session;
                    premiumEntitlement = userDto.getPremiumEntitlement();
                    if (userDto.getPremiumEntitlement() == null) {
                        z = true;
                    } else {
                        z = true;
                    }
                    authRepositoryImpl$updateProfile$2 = authRepositoryImpl$updateProfile$1;
                    authRepositoryImpl$updateProfile$2.L$0 = SpillingKt.nullOutSpilledVariable(name);
                    authRepositoryImpl$updateProfile$1.L$1 = SpillingKt.nullOutSpilledVariable(email);
                    authRepositoryImpl$updateProfile$1.L$2 = SpillingKt.nullOutSpilledVariable(currentPassword);
                    authRepositoryImpl$updateProfile$1.L$3 = SpillingKt.nullOutSpilledVariable(password);
                    authRepositoryImpl$updateProfile$1.L$4 = SpillingKt.nullOutSpilledVariable(avatar);
                    authRepositoryImpl$updateProfile$1.L$5 = SpillingKt.nullOutSpilledVariable($this$updateProfile_hUnOzRk_u24lambda_u240);
                    authRepositoryImpl$updateProfile$1.L$6 = SpillingKt.nullOutSpilledVariable(session);
                    authRepositoryImpl$updateProfile$1.L$7 = SpillingKt.nullOutSpilledVariable(userDto);
                    authRepositoryImpl$updateProfile$1.L$8$5f790d9c = user;
                    authRepositoryImpl$updateProfile$1.label = 5;
                    if (authRepositoryImpl.saveUser(user2, sessionSnapshot, premiumEntitlement, z, authRepositoryImpl$updateProfile$2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = Result.constructor-impl(user);
                    return obj;
                case 4:
                    user = authRepositoryImpl$updateProfile$1.L$8$5f790d9c;
                    userDto = (UserDto) authRepositoryImpl$updateProfile$1.L$7;
                    session = (SessionSnapshot) authRepositoryImpl$updateProfile$1.L$6;
                    $this$updateProfile_hUnOzRk_u24lambda_u240 = (AuthRepositoryImpl) authRepositoryImpl$updateProfile$1.L$5;
                    avatar = (String) authRepositoryImpl$updateProfile$1.L$4;
                    password = (String) authRepositoryImpl$updateProfile$1.L$3;
                    currentPassword = (String) authRepositoryImpl$updateProfile$1.L$2;
                    email = (String) authRepositoryImpl$updateProfile$1.L$1;
                    name = (String) authRepositoryImpl$updateProfile$1.L$0;
                    ResultKt.throwOnFailure($result);
                    objFirst = $result;
                    avatarPath = (String) ((Preferences) objFirst).get(KEY_USER_AVATAR);
                    if (avatarPath == null) {
                        avatarPath = AvatarStorage.INSTANCE.getAvatarPath(user.getId());
                    }
                    localAvatar = avatarPath;
                    str = avatarPath;
                    if (str != null) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (!z2) {
                        user = User.copy$default$5a04726d(user, 0, null, null, localAvatar, 0, 0, null, null, 247);
                    }
                    authRepositoryImpl = $this$updateProfile_hUnOzRk_u24lambda_u240;
                    user2 = user;
                    sessionSnapshot = session;
                    premiumEntitlement = userDto.getPremiumEntitlement();
                    if (userDto.getPremiumEntitlement() == null) {
                        z = true;
                    } else {
                        z = true;
                    }
                    authRepositoryImpl$updateProfile$2 = authRepositoryImpl$updateProfile$1;
                    authRepositoryImpl$updateProfile$2.L$0 = SpillingKt.nullOutSpilledVariable(name);
                    authRepositoryImpl$updateProfile$1.L$1 = SpillingKt.nullOutSpilledVariable(email);
                    authRepositoryImpl$updateProfile$1.L$2 = SpillingKt.nullOutSpilledVariable(currentPassword);
                    authRepositoryImpl$updateProfile$1.L$3 = SpillingKt.nullOutSpilledVariable(password);
                    authRepositoryImpl$updateProfile$1.L$4 = SpillingKt.nullOutSpilledVariable(avatar);
                    authRepositoryImpl$updateProfile$1.L$5 = SpillingKt.nullOutSpilledVariable($this$updateProfile_hUnOzRk_u24lambda_u240);
                    authRepositoryImpl$updateProfile$1.L$6 = SpillingKt.nullOutSpilledVariable(session);
                    authRepositoryImpl$updateProfile$1.L$7 = SpillingKt.nullOutSpilledVariable(userDto);
                    authRepositoryImpl$updateProfile$1.L$8$5f790d9c = user;
                    authRepositoryImpl$updateProfile$1.label = 5;
                    if (authRepositoryImpl.saveUser(user2, sessionSnapshot, premiumEntitlement, z, authRepositoryImpl$updateProfile$2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = Result.constructor-impl(user);
                    return obj;
                case 5:
                    user = authRepositoryImpl$updateProfile$1.L$8$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    obj = Result.constructor-impl(user);
                    return obj;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository
    /* JADX INFO: renamed from: requestPasswordCode-gIAlu-s, reason: not valid java name */
    public final Object mo240requestPasswordCodegIAlus(String email, Continuation<? super Result<Unit>> continuation) {
        AuthRepositoryImpl$requestPasswordCode$1 authRepositoryImpl$requestPasswordCode$1;
        Object obj;
        if (continuation instanceof AuthRepositoryImpl$requestPasswordCode$1) {
            AuthRepositoryImpl$requestPasswordCode$1 authRepositoryImpl$requestPasswordCode$2 = (AuthRepositoryImpl$requestPasswordCode$1) continuation;
            authRepositoryImpl$requestPasswordCode$1 = authRepositoryImpl$requestPasswordCode$2;
            if ((authRepositoryImpl$requestPasswordCode$2.label & Integer.MIN_VALUE) != 0) {
                authRepositoryImpl$requestPasswordCode$1.label -= Integer.MIN_VALUE;
            } else {
                authRepositoryImpl$requestPasswordCode$1 = new AuthRepositoryImpl$requestPasswordCode$1(this, continuation);
            }
        } else {
            authRepositoryImpl$requestPasswordCode$1 = new AuthRepositoryImpl$requestPasswordCode$1(this, continuation);
        }
        Object $result = authRepositoryImpl$requestPasswordCode$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (authRepositoryImpl$requestPasswordCode$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Result.Companion companion = Result.Companion;
                    AuthRepositoryImpl $this$requestPasswordCode_gIAlu_s_u24lambda_u240 = this;
                    KawaiiApiService kawaiiApiService = $this$requestPasswordCode_gIAlu_s_u24lambda_u240.apiService;
                    AuthRepositoryImpl$requestPasswordCode$1 authRepositoryImpl$requestPasswordCode$3 = authRepositoryImpl$requestPasswordCode$1;
                    authRepositoryImpl$requestPasswordCode$3.L$0 = SpillingKt.nullOutSpilledVariable(email);
                    authRepositoryImpl$requestPasswordCode$1.L$1 = SpillingKt.nullOutSpilledVariable($this$requestPasswordCode_gIAlu_s_u24lambda_u240);
                    authRepositoryImpl$requestPasswordCode$1.label = 1;
                    if (kawaiiApiService.requestPasswordCode(email, authRepositoryImpl$requestPasswordCode$3) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository
    /* JADX INFO: renamed from: restorePassword-BWLJW6A, reason: not valid java name */
    public final Object mo241restorePasswordBWLJW6A(String email, String code, String newPassword, Continuation<? super Result<Unit>> continuation) {
        AuthRepositoryImpl$restorePassword$1 authRepositoryImpl$restorePassword$1;
        Object obj;
        if (continuation instanceof AuthRepositoryImpl$restorePassword$1) {
            AuthRepositoryImpl$restorePassword$1 authRepositoryImpl$restorePassword$2 = (AuthRepositoryImpl$restorePassword$1) continuation;
            authRepositoryImpl$restorePassword$1 = authRepositoryImpl$restorePassword$2;
            if ((authRepositoryImpl$restorePassword$2.label & Integer.MIN_VALUE) != 0) {
                authRepositoryImpl$restorePassword$1.label -= Integer.MIN_VALUE;
            } else {
                authRepositoryImpl$restorePassword$1 = new AuthRepositoryImpl$restorePassword$1(this, continuation);
            }
        } else {
            authRepositoryImpl$restorePassword$1 = new AuthRepositoryImpl$restorePassword$1(this, continuation);
        }
        Object $result = authRepositoryImpl$restorePassword$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (authRepositoryImpl$restorePassword$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Result.Companion companion = Result.Companion;
                    AuthRepositoryImpl $this$restorePassword_BWLJW6A_u24lambda_u240 = this;
                    KawaiiApiService kawaiiApiService = $this$restorePassword_BWLJW6A_u24lambda_u240.apiService;
                    AuthRepositoryImpl$restorePassword$1 authRepositoryImpl$restorePassword$3 = authRepositoryImpl$restorePassword$1;
                    authRepositoryImpl$restorePassword$3.L$0 = SpillingKt.nullOutSpilledVariable(email);
                    authRepositoryImpl$restorePassword$1.L$1 = SpillingKt.nullOutSpilledVariable(code);
                    authRepositoryImpl$restorePassword$1.L$2 = SpillingKt.nullOutSpilledVariable(newPassword);
                    authRepositoryImpl$restorePassword$1.L$3 = SpillingKt.nullOutSpilledVariable($this$restorePassword_BWLJW6A_u24lambda_u240);
                    authRepositoryImpl$restorePassword$1.label = 1;
                    if (kawaiiApiService.restorePassword(email, code, newPassword, authRepositoryImpl$restorePassword$3) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:28:0x0120  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository
    /* JADX INFO: renamed from: getPointsStatus-IoAF18A, reason: not valid java name */
    public final Object mo242getPointsStatusIoAF18A(Continuation<? super Result<PointsStatus>> continuation) {
        AuthRepositoryImpl$getPointsStatus$1 authRepositoryImpl$getPointsStatus$1;
        Object obj;
        Object objMapAndSavePointsStatus;
        AuthRepositoryImpl authRepositoryImpl;
        SessionSnapshot session;
        AuthRepositoryImpl $this$getPointsStatus_IoAF18A_u24lambda_u240;
        Object pointsStatus;
        Object objCaptureSession;
        if (continuation instanceof AuthRepositoryImpl$getPointsStatus$1) {
            AuthRepositoryImpl$getPointsStatus$1 authRepositoryImpl$getPointsStatus$2 = (AuthRepositoryImpl$getPointsStatus$1) continuation;
            authRepositoryImpl$getPointsStatus$1 = authRepositoryImpl$getPointsStatus$2;
            if ((authRepositoryImpl$getPointsStatus$2.label & Integer.MIN_VALUE) != 0) {
                authRepositoryImpl$getPointsStatus$1.label -= Integer.MIN_VALUE;
            } else {
                authRepositoryImpl$getPointsStatus$1 = new AuthRepositoryImpl$getPointsStatus$1(this, continuation);
            }
        } else {
            authRepositoryImpl$getPointsStatus$1 = new AuthRepositoryImpl$getPointsStatus$1(this, continuation);
        }
        Object $result = authRepositoryImpl$getPointsStatus$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (authRepositoryImpl$getPointsStatus$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Result.Companion companion = Result.Companion;
                    AuthRepositoryImpl authRepositoryImpl2 = this;
                    $this$getPointsStatus_IoAF18A_u24lambda_u240 = authRepositoryImpl2;
                    AuthRepositoryImpl$getPointsStatus$1 authRepositoryImpl$getPointsStatus$3 = authRepositoryImpl$getPointsStatus$1;
                    authRepositoryImpl$getPointsStatus$3.L$0 = $this$getPointsStatus_IoAF18A_u24lambda_u240;
                    authRepositoryImpl$getPointsStatus$1.label = 1;
                    objCaptureSession = authRepositoryImpl2.captureSession(authRepositoryImpl$getPointsStatus$3);
                    if (objCaptureSession == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    session = (SessionSnapshot) objCaptureSession;
                    authRepositoryImpl = $this$getPointsStatus_IoAF18A_u24lambda_u240;
                    KawaiiApiService kawaiiApiService = $this$getPointsStatus_IoAF18A_u24lambda_u240.apiService;
                    String token = session.getToken();
                    AuthRepositoryImpl$getPointsStatus$1 authRepositoryImpl$getPointsStatus$4 = authRepositoryImpl$getPointsStatus$1;
                    authRepositoryImpl$getPointsStatus$4.L$0 = SpillingKt.nullOutSpilledVariable($this$getPointsStatus_IoAF18A_u24lambda_u240);
                    authRepositoryImpl$getPointsStatus$1.L$1 = session;
                    authRepositoryImpl$getPointsStatus$1.L$2$5f790d9c = authRepositoryImpl;
                    authRepositoryImpl$getPointsStatus$1.label = 2;
                    pointsStatus = kawaiiApiService.getPointsStatus(token, authRepositoryImpl$getPointsStatus$4);
                    if (pointsStatus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    AuthRepositoryImpl$getPointsStatus$1 authRepositoryImpl$getPointsStatus$5 = authRepositoryImpl$getPointsStatus$1;
                    authRepositoryImpl$getPointsStatus$5.L$0 = SpillingKt.nullOutSpilledVariable($this$getPointsStatus_IoAF18A_u24lambda_u240);
                    authRepositoryImpl$getPointsStatus$1.L$1 = SpillingKt.nullOutSpilledVariable(session);
                    authRepositoryImpl$getPointsStatus$1.L$2$5f790d9c = null;
                    authRepositoryImpl$getPointsStatus$1.label = 3;
                    objMapAndSavePointsStatus = authRepositoryImpl.mapAndSavePointsStatus((PointsResponseDto) pointsStatus, session, authRepositoryImpl$getPointsStatus$5);
                    if (objMapAndSavePointsStatus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = Result.constructor-impl((PointsStatus) objMapAndSavePointsStatus);
                    return obj;
                case 1:
                    $this$getPointsStatus_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl) authRepositoryImpl$getPointsStatus$1.L$0;
                    ResultKt.throwOnFailure($result);
                    objCaptureSession = $result;
                    session = (SessionSnapshot) objCaptureSession;
                    authRepositoryImpl = $this$getPointsStatus_IoAF18A_u24lambda_u240;
                    KawaiiApiService kawaiiApiService2 = $this$getPointsStatus_IoAF18A_u24lambda_u240.apiService;
                    String token2 = session.getToken();
                    AuthRepositoryImpl$getPointsStatus$1 authRepositoryImpl$getPointsStatus$6 = authRepositoryImpl$getPointsStatus$1;
                    authRepositoryImpl$getPointsStatus$6.L$0 = SpillingKt.nullOutSpilledVariable($this$getPointsStatus_IoAF18A_u24lambda_u240);
                    authRepositoryImpl$getPointsStatus$1.L$1 = session;
                    authRepositoryImpl$getPointsStatus$1.L$2$5f790d9c = authRepositoryImpl;
                    authRepositoryImpl$getPointsStatus$1.label = 2;
                    pointsStatus = kawaiiApiService2.getPointsStatus(token2, authRepositoryImpl$getPointsStatus$6);
                    if (pointsStatus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    AuthRepositoryImpl$getPointsStatus$1 authRepositoryImpl$getPointsStatus$7 = authRepositoryImpl$getPointsStatus$1;
                    authRepositoryImpl$getPointsStatus$7.L$0 = SpillingKt.nullOutSpilledVariable($this$getPointsStatus_IoAF18A_u24lambda_u240);
                    authRepositoryImpl$getPointsStatus$1.L$1 = SpillingKt.nullOutSpilledVariable(session);
                    authRepositoryImpl$getPointsStatus$1.L$2$5f790d9c = null;
                    authRepositoryImpl$getPointsStatus$1.label = 3;
                    objMapAndSavePointsStatus = authRepositoryImpl.mapAndSavePointsStatus((PointsResponseDto) pointsStatus, session, authRepositoryImpl$getPointsStatus$7);
                    if (objMapAndSavePointsStatus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = Result.constructor-impl((PointsStatus) objMapAndSavePointsStatus);
                    return obj;
                case 2:
                    authRepositoryImpl = authRepositoryImpl$getPointsStatus$1.L$2$5f790d9c;
                    session = (SessionSnapshot) authRepositoryImpl$getPointsStatus$1.L$1;
                    $this$getPointsStatus_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl) authRepositoryImpl$getPointsStatus$1.L$0;
                    ResultKt.throwOnFailure($result);
                    pointsStatus = $result;
                    AuthRepositoryImpl$getPointsStatus$1 authRepositoryImpl$getPointsStatus$8 = authRepositoryImpl$getPointsStatus$1;
                    authRepositoryImpl$getPointsStatus$8.L$0 = SpillingKt.nullOutSpilledVariable($this$getPointsStatus_IoAF18A_u24lambda_u240);
                    authRepositoryImpl$getPointsStatus$1.L$1 = SpillingKt.nullOutSpilledVariable(session);
                    authRepositoryImpl$getPointsStatus$1.L$2$5f790d9c = null;
                    authRepositoryImpl$getPointsStatus$1.label = 3;
                    objMapAndSavePointsStatus = authRepositoryImpl.mapAndSavePointsStatus((PointsResponseDto) pointsStatus, session, authRepositoryImpl$getPointsStatus$8);
                    if (objMapAndSavePointsStatus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = Result.constructor-impl((PointsStatus) objMapAndSavePointsStatus);
                    return obj;
                case 3:
                    ResultKt.throwOnFailure($result);
                    objMapAndSavePointsStatus = $result;
                    obj = Result.constructor-impl((PointsStatus) objMapAndSavePointsStatus);
                    return obj;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:28:0x0120  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository
    /* JADX INFO: renamed from: earnPoint-IoAF18A, reason: not valid java name */
    public final Object mo243earnPointIoAF18A(Continuation<? super Result<PointsStatus>> continuation) {
        AuthRepositoryImpl$earnPoint$1 authRepositoryImpl$earnPoint$1;
        Object obj;
        Object objMapAndSavePointsStatus;
        AuthRepositoryImpl authRepositoryImpl;
        SessionSnapshot session;
        AuthRepositoryImpl $this$earnPoint_IoAF18A_u24lambda_u240;
        Object objEarnPoint;
        Object objCaptureSession;
        if (continuation instanceof AuthRepositoryImpl$earnPoint$1) {
            AuthRepositoryImpl$earnPoint$1 authRepositoryImpl$earnPoint$2 = (AuthRepositoryImpl$earnPoint$1) continuation;
            authRepositoryImpl$earnPoint$1 = authRepositoryImpl$earnPoint$2;
            if ((authRepositoryImpl$earnPoint$2.label & Integer.MIN_VALUE) != 0) {
                authRepositoryImpl$earnPoint$1.label -= Integer.MIN_VALUE;
            } else {
                authRepositoryImpl$earnPoint$1 = new AuthRepositoryImpl$earnPoint$1(this, continuation);
            }
        } else {
            authRepositoryImpl$earnPoint$1 = new AuthRepositoryImpl$earnPoint$1(this, continuation);
        }
        Object $result = authRepositoryImpl$earnPoint$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (authRepositoryImpl$earnPoint$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Result.Companion companion = Result.Companion;
                    AuthRepositoryImpl authRepositoryImpl2 = this;
                    $this$earnPoint_IoAF18A_u24lambda_u240 = authRepositoryImpl2;
                    AuthRepositoryImpl$earnPoint$1 authRepositoryImpl$earnPoint$3 = authRepositoryImpl$earnPoint$1;
                    authRepositoryImpl$earnPoint$3.L$0 = $this$earnPoint_IoAF18A_u24lambda_u240;
                    authRepositoryImpl$earnPoint$1.label = 1;
                    objCaptureSession = authRepositoryImpl2.captureSession(authRepositoryImpl$earnPoint$3);
                    if (objCaptureSession == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    session = (SessionSnapshot) objCaptureSession;
                    authRepositoryImpl = $this$earnPoint_IoAF18A_u24lambda_u240;
                    KawaiiApiService kawaiiApiService = $this$earnPoint_IoAF18A_u24lambda_u240.apiService;
                    String token = session.getToken();
                    AuthRepositoryImpl$earnPoint$1 authRepositoryImpl$earnPoint$4 = authRepositoryImpl$earnPoint$1;
                    authRepositoryImpl$earnPoint$4.L$0 = SpillingKt.nullOutSpilledVariable($this$earnPoint_IoAF18A_u24lambda_u240);
                    authRepositoryImpl$earnPoint$1.L$1 = session;
                    authRepositoryImpl$earnPoint$1.L$2$5f790d9c = authRepositoryImpl;
                    authRepositoryImpl$earnPoint$1.label = 2;
                    objEarnPoint = kawaiiApiService.earnPoint(token, authRepositoryImpl$earnPoint$4);
                    if (objEarnPoint == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    AuthRepositoryImpl$earnPoint$1 authRepositoryImpl$earnPoint$5 = authRepositoryImpl$earnPoint$1;
                    authRepositoryImpl$earnPoint$5.L$0 = SpillingKt.nullOutSpilledVariable($this$earnPoint_IoAF18A_u24lambda_u240);
                    authRepositoryImpl$earnPoint$1.L$1 = SpillingKt.nullOutSpilledVariable(session);
                    authRepositoryImpl$earnPoint$1.L$2$5f790d9c = null;
                    authRepositoryImpl$earnPoint$1.label = 3;
                    objMapAndSavePointsStatus = authRepositoryImpl.mapAndSavePointsStatus((PointsResponseDto) objEarnPoint, session, authRepositoryImpl$earnPoint$5);
                    if (objMapAndSavePointsStatus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = Result.constructor-impl((PointsStatus) objMapAndSavePointsStatus);
                    return obj;
                case 1:
                    $this$earnPoint_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl) authRepositoryImpl$earnPoint$1.L$0;
                    ResultKt.throwOnFailure($result);
                    objCaptureSession = $result;
                    session = (SessionSnapshot) objCaptureSession;
                    authRepositoryImpl = $this$earnPoint_IoAF18A_u24lambda_u240;
                    KawaiiApiService kawaiiApiService2 = $this$earnPoint_IoAF18A_u24lambda_u240.apiService;
                    String token2 = session.getToken();
                    AuthRepositoryImpl$earnPoint$1 authRepositoryImpl$earnPoint$6 = authRepositoryImpl$earnPoint$1;
                    authRepositoryImpl$earnPoint$6.L$0 = SpillingKt.nullOutSpilledVariable($this$earnPoint_IoAF18A_u24lambda_u240);
                    authRepositoryImpl$earnPoint$1.L$1 = session;
                    authRepositoryImpl$earnPoint$1.L$2$5f790d9c = authRepositoryImpl;
                    authRepositoryImpl$earnPoint$1.label = 2;
                    objEarnPoint = kawaiiApiService2.earnPoint(token2, authRepositoryImpl$earnPoint$6);
                    if (objEarnPoint == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    AuthRepositoryImpl$earnPoint$1 authRepositoryImpl$earnPoint$7 = authRepositoryImpl$earnPoint$1;
                    authRepositoryImpl$earnPoint$7.L$0 = SpillingKt.nullOutSpilledVariable($this$earnPoint_IoAF18A_u24lambda_u240);
                    authRepositoryImpl$earnPoint$1.L$1 = SpillingKt.nullOutSpilledVariable(session);
                    authRepositoryImpl$earnPoint$1.L$2$5f790d9c = null;
                    authRepositoryImpl$earnPoint$1.label = 3;
                    objMapAndSavePointsStatus = authRepositoryImpl.mapAndSavePointsStatus((PointsResponseDto) objEarnPoint, session, authRepositoryImpl$earnPoint$7);
                    if (objMapAndSavePointsStatus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = Result.constructor-impl((PointsStatus) objMapAndSavePointsStatus);
                    return obj;
                case 2:
                    authRepositoryImpl = authRepositoryImpl$earnPoint$1.L$2$5f790d9c;
                    session = (SessionSnapshot) authRepositoryImpl$earnPoint$1.L$1;
                    $this$earnPoint_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl) authRepositoryImpl$earnPoint$1.L$0;
                    ResultKt.throwOnFailure($result);
                    objEarnPoint = $result;
                    AuthRepositoryImpl$earnPoint$1 authRepositoryImpl$earnPoint$8 = authRepositoryImpl$earnPoint$1;
                    authRepositoryImpl$earnPoint$8.L$0 = SpillingKt.nullOutSpilledVariable($this$earnPoint_IoAF18A_u24lambda_u240);
                    authRepositoryImpl$earnPoint$1.L$1 = SpillingKt.nullOutSpilledVariable(session);
                    authRepositoryImpl$earnPoint$1.L$2$5f790d9c = null;
                    authRepositoryImpl$earnPoint$1.label = 3;
                    objMapAndSavePointsStatus = authRepositoryImpl.mapAndSavePointsStatus((PointsResponseDto) objEarnPoint, session, authRepositoryImpl$earnPoint$8);
                    if (objMapAndSavePointsStatus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = Result.constructor-impl((PointsStatus) objMapAndSavePointsStatus);
                    return obj;
                case 3:
                    ResultKt.throwOnFailure($result);
                    objMapAndSavePointsStatus = $result;
                    obj = Result.constructor-impl((PointsStatus) objMapAndSavePointsStatus);
                    return obj;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:27:0x00f7 A[Catch: Throwable -> 0x02e2, TryCatch #0 {Throwable -> 0x02e2, blocks: (B:11:0x0073, B:18:0x00a6, B:25:0x00ea, B:27:0x00f7, B:36:0x0166, B:43:0x01b6, B:45:0x01c2, B:52:0x0226, B:54:0x0237, B:55:0x0242, B:57:0x024e, B:62:0x025e, B:63:0x0271, B:69:0x02d9, B:28:0x00fd, B:35:0x0160, B:17:0x009f, B:24:0x00e3, B:34:0x0159, B:42:0x01af, B:51:0x021f, B:68:0x02d4), top: B:76:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00fd A[Catch: Throwable -> 0x02e2, TRY_LEAVE, TryCatch #0 {Throwable -> 0x02e2, blocks: (B:11:0x0073, B:18:0x00a6, B:25:0x00ea, B:27:0x00f7, B:36:0x0166, B:43:0x01b6, B:45:0x01c2, B:52:0x0226, B:54:0x0237, B:55:0x0242, B:57:0x024e, B:62:0x025e, B:63:0x0271, B:69:0x02d9, B:28:0x00fd, B:35:0x0160, B:17:0x009f, B:24:0x00e3, B:34:0x0159, B:42:0x01af, B:51:0x021f, B:68:0x02d4), top: B:76:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0131  */
    /* JADX WARN: Code duplicated, block: B:39:0x0191  */
    /* JADX WARN: Code duplicated, block: B:45:0x01c2 A[Catch: Throwable -> 0x02e2, TRY_LEAVE, TryCatch #0 {Throwable -> 0x02e2, blocks: (B:11:0x0073, B:18:0x00a6, B:25:0x00ea, B:27:0x00f7, B:36:0x0166, B:43:0x01b6, B:45:0x01c2, B:52:0x0226, B:54:0x0237, B:55:0x0242, B:57:0x024e, B:62:0x025e, B:63:0x0271, B:69:0x02d9, B:28:0x00fd, B:35:0x0160, B:17:0x009f, B:24:0x00e3, B:34:0x0159, B:42:0x01af, B:51:0x021f, B:68:0x02d4), top: B:76:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:54:0x0237 A[Catch: Throwable -> 0x02e2, TryCatch #0 {Throwable -> 0x02e2, blocks: (B:11:0x0073, B:18:0x00a6, B:25:0x00ea, B:27:0x00f7, B:36:0x0166, B:43:0x01b6, B:45:0x01c2, B:52:0x0226, B:54:0x0237, B:55:0x0242, B:57:0x024e, B:62:0x025e, B:63:0x0271, B:69:0x02d9, B:28:0x00fd, B:35:0x0160, B:17:0x009f, B:24:0x00e3, B:34:0x0159, B:42:0x01af, B:51:0x021f, B:68:0x02d4), top: B:76:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x024e A[Catch: Throwable -> 0x02e2, TryCatch #0 {Throwable -> 0x02e2, blocks: (B:11:0x0073, B:18:0x00a6, B:25:0x00ea, B:27:0x00f7, B:36:0x0166, B:43:0x01b6, B:45:0x01c2, B:52:0x0226, B:54:0x0237, B:55:0x0242, B:57:0x024e, B:62:0x025e, B:63:0x0271, B:69:0x02d9, B:28:0x00fd, B:35:0x0160, B:17:0x009f, B:24:0x00e3, B:34:0x0159, B:42:0x01af, B:51:0x021f, B:68:0x02d4), top: B:76:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0256  */
    /* JADX WARN: Code duplicated, block: B:62:0x025e A[Catch: Throwable -> 0x02e2, TryCatch #0 {Throwable -> 0x02e2, blocks: (B:11:0x0073, B:18:0x00a6, B:25:0x00ea, B:27:0x00f7, B:36:0x0166, B:43:0x01b6, B:45:0x01c2, B:52:0x0226, B:54:0x0237, B:55:0x0242, B:57:0x024e, B:62:0x025e, B:63:0x0271, B:69:0x02d9, B:28:0x00fd, B:35:0x0160, B:17:0x009f, B:24:0x00e3, B:34:0x0159, B:42:0x01af, B:51:0x021f, B:68:0x02d4), top: B:76:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository
    /* JADX INFO: renamed from: spendPoint-IoAF18A, reason: not valid java name */
    public final Object mo244spendPointIoAF18A(Continuation<? super Result<User>> continuation) {
        AuthRepositoryImpl$spendPoint$1 authRepositoryImpl$spendPoint$1;
        Object obj;
        User user;
        PointsResponseDto response;
        SessionSnapshot session;
        AuthRepositoryImpl $this$spendPoint_IoAF18A_u24lambda_u240;
        Object objFirst;
        Object objRestoreLocalFrame;
        AuthRepositoryImpl authRepositoryImpl;
        Object objCurrentUserWithBalance;
        Object objSpendPoint;
        Object objCaptureSession;
        AuthRepositoryImpl authRepositoryImpl2;
        User domain;
        String avatarPath;
        String localAvatar;
        String str;
        boolean z;
        User user2;
        UserDto user3;
        if (continuation instanceof AuthRepositoryImpl$spendPoint$1) {
            AuthRepositoryImpl$spendPoint$1 authRepositoryImpl$spendPoint$2 = (AuthRepositoryImpl$spendPoint$1) continuation;
            authRepositoryImpl$spendPoint$1 = authRepositoryImpl$spendPoint$2;
            if ((authRepositoryImpl$spendPoint$2.label & Integer.MIN_VALUE) != 0) {
                authRepositoryImpl$spendPoint$1.label -= Integer.MIN_VALUE;
            } else {
                authRepositoryImpl$spendPoint$1 = new AuthRepositoryImpl$spendPoint$1(this, continuation);
            }
        } else {
            authRepositoryImpl$spendPoint$1 = new AuthRepositoryImpl$spendPoint$1(this, continuation);
        }
        Object $result = authRepositoryImpl$spendPoint$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (authRepositoryImpl$spendPoint$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Result.Companion companion = Result.Companion;
                    AuthRepositoryImpl authRepositoryImpl3 = this;
                    $this$spendPoint_IoAF18A_u24lambda_u240 = authRepositoryImpl3;
                    AuthRepositoryImpl$spendPoint$1 authRepositoryImpl$spendPoint$3 = authRepositoryImpl$spendPoint$1;
                    authRepositoryImpl$spendPoint$3.L$0 = $this$spendPoint_IoAF18A_u24lambda_u240;
                    authRepositoryImpl$spendPoint$1.label = 1;
                    objCaptureSession = authRepositoryImpl3.captureSession(authRepositoryImpl$spendPoint$3);
                    if (objCaptureSession == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    session = (SessionSnapshot) objCaptureSession;
                    KawaiiApiService kawaiiApiService = $this$spendPoint_IoAF18A_u24lambda_u240.apiService;
                    String token = session.getToken();
                    AuthRepositoryImpl$spendPoint$1 authRepositoryImpl$spendPoint$4 = authRepositoryImpl$spendPoint$1;
                    authRepositoryImpl$spendPoint$4.L$0 = $this$spendPoint_IoAF18A_u24lambda_u240;
                    authRepositoryImpl$spendPoint$1.L$1 = session;
                    authRepositoryImpl$spendPoint$1.label = 2;
                    objSpendPoint = kawaiiApiService.spendPoint(token, authRepositoryImpl$spendPoint$4);
                    if (objSpendPoint == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    response = (PointsResponseDto) objSpendPoint;
                    authRepositoryImpl2 = $this$spendPoint_IoAF18A_u24lambda_u240;
                    user3 = response.getUser();
                    if (user3 != null) {
                        domain = DtoMappersKt.toDomain(user3);
                    } else {
                        authRepositoryImpl = authRepositoryImpl2;
                        int balance = response.getBalance();
                        AuthRepositoryImpl$spendPoint$1 authRepositoryImpl$spendPoint$5 = authRepositoryImpl$spendPoint$1;
                        authRepositoryImpl$spendPoint$5.L$0 = $this$spendPoint_IoAF18A_u24lambda_u240;
                        authRepositoryImpl$spendPoint$1.L$1 = session;
                        authRepositoryImpl$spendPoint$1.L$2 = SpillingKt.nullOutSpilledVariable(response);
                        authRepositoryImpl$spendPoint$1.L$3 = authRepositoryImpl;
                        authRepositoryImpl$spendPoint$1.label = 3;
                        objCurrentUserWithBalance = $this$spendPoint_IoAF18A_u24lambda_u240.currentUserWithBalance(balance, authRepositoryImpl$spendPoint$5);
                        if (objCurrentUserWithBalance == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Object obj2 = objCurrentUserWithBalance;
                        authRepositoryImpl2 = authRepositoryImpl;
                        domain = (User) obj2;
                    }
                    AuthRepositoryImpl$spendPoint$1 authRepositoryImpl$spendPoint$6 = authRepositoryImpl$spendPoint$1;
                    authRepositoryImpl$spendPoint$6.L$0 = $this$spendPoint_IoAF18A_u24lambda_u240;
                    authRepositoryImpl$spendPoint$1.L$1 = session;
                    authRepositoryImpl$spendPoint$1.L$2 = SpillingKt.nullOutSpilledVariable(response);
                    authRepositoryImpl$spendPoint$1.L$3 = null;
                    authRepositoryImpl$spendPoint$1.label = 4;
                    objRestoreLocalFrame = authRepositoryImpl2.restoreLocalFrame(domain, authRepositoryImpl$spendPoint$6);
                    if (objRestoreLocalFrame == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    user2 = (User) objRestoreLocalFrame;
                    user = user2;
                    if (user2.isPremium() == 0) {
                        Flow data = $this$spendPoint_IoAF18A_u24lambda_u240.dataStore.getData();
                        AuthRepositoryImpl$spendPoint$1 authRepositoryImpl$spendPoint$7 = authRepositoryImpl$spendPoint$1;
                        authRepositoryImpl$spendPoint$7.L$0 = $this$spendPoint_IoAF18A_u24lambda_u240;
                        authRepositoryImpl$spendPoint$1.L$1 = session;
                        authRepositoryImpl$spendPoint$1.L$2 = SpillingKt.nullOutSpilledVariable(response);
                        authRepositoryImpl$spendPoint$1.L$3 = user;
                        authRepositoryImpl$spendPoint$1.label = 5;
                        objFirst = FlowKt.first(data, authRepositoryImpl$spendPoint$7);
                        if (objFirst == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        avatarPath = (String) ((Preferences) objFirst).get(KEY_USER_AVATAR);
                        if (avatarPath == null) {
                            avatarPath = AvatarStorage.INSTANCE.getAvatarPath(user.getId());
                        }
                        localAvatar = avatarPath;
                        str = avatarPath;
                        if (str != null || StringsKt.isBlank(str)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            user = User.copy$default$5a04726d(user, 0, null, null, localAvatar, 0, 0, null, null, 247);
                        }
                    }
                    authRepositoryImpl$spendPoint$1.L$0 = SpillingKt.nullOutSpilledVariable($this$spendPoint_IoAF18A_u24lambda_u240);
                    authRepositoryImpl$spendPoint$1.L$1 = SpillingKt.nullOutSpilledVariable(session);
                    authRepositoryImpl$spendPoint$1.L$2 = SpillingKt.nullOutSpilledVariable(response);
                    authRepositoryImpl$spendPoint$1.L$3 = user;
                    authRepositoryImpl$spendPoint$1.label = 6;
                    if (saveUser$default$2171806a$16479506($this$spendPoint_IoAF18A_u24lambda_u240, user, session, null, false, authRepositoryImpl$spendPoint$1, 12) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = Result.constructor-impl(user);
                    return obj;
                case 1:
                    $this$spendPoint_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl) authRepositoryImpl$spendPoint$1.L$0;
                    ResultKt.throwOnFailure($result);
                    objCaptureSession = $result;
                    session = (SessionSnapshot) objCaptureSession;
                    KawaiiApiService kawaiiApiService2 = $this$spendPoint_IoAF18A_u24lambda_u240.apiService;
                    String token2 = session.getToken();
                    AuthRepositoryImpl$spendPoint$1 authRepositoryImpl$spendPoint$8 = authRepositoryImpl$spendPoint$1;
                    authRepositoryImpl$spendPoint$8.L$0 = $this$spendPoint_IoAF18A_u24lambda_u240;
                    authRepositoryImpl$spendPoint$1.L$1 = session;
                    authRepositoryImpl$spendPoint$1.label = 2;
                    objSpendPoint = kawaiiApiService2.spendPoint(token2, authRepositoryImpl$spendPoint$8);
                    if (objSpendPoint == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    response = (PointsResponseDto) objSpendPoint;
                    authRepositoryImpl2 = $this$spendPoint_IoAF18A_u24lambda_u240;
                    user3 = response.getUser();
                    if (user3 != null) {
                        domain = DtoMappersKt.toDomain(user3);
                    } else {
                        authRepositoryImpl = authRepositoryImpl2;
                        int balance2 = response.getBalance();
                        AuthRepositoryImpl$spendPoint$1 authRepositoryImpl$spendPoint$9 = authRepositoryImpl$spendPoint$1;
                        authRepositoryImpl$spendPoint$9.L$0 = $this$spendPoint_IoAF18A_u24lambda_u240;
                        authRepositoryImpl$spendPoint$1.L$1 = session;
                        authRepositoryImpl$spendPoint$1.L$2 = SpillingKt.nullOutSpilledVariable(response);
                        authRepositoryImpl$spendPoint$1.L$3 = authRepositoryImpl;
                        authRepositoryImpl$spendPoint$1.label = 3;
                        objCurrentUserWithBalance = $this$spendPoint_IoAF18A_u24lambda_u240.currentUserWithBalance(balance2, authRepositoryImpl$spendPoint$9);
                        if (objCurrentUserWithBalance == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Object obj3 = objCurrentUserWithBalance;
                        authRepositoryImpl2 = authRepositoryImpl;
                        domain = (User) obj3;
                    }
                    AuthRepositoryImpl$spendPoint$1 authRepositoryImpl$spendPoint$10 = authRepositoryImpl$spendPoint$1;
                    authRepositoryImpl$spendPoint$10.L$0 = $this$spendPoint_IoAF18A_u24lambda_u240;
                    authRepositoryImpl$spendPoint$1.L$1 = session;
                    authRepositoryImpl$spendPoint$1.L$2 = SpillingKt.nullOutSpilledVariable(response);
                    authRepositoryImpl$spendPoint$1.L$3 = null;
                    authRepositoryImpl$spendPoint$1.label = 4;
                    objRestoreLocalFrame = authRepositoryImpl2.restoreLocalFrame(domain, authRepositoryImpl$spendPoint$10);
                    if (objRestoreLocalFrame == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    user2 = (User) objRestoreLocalFrame;
                    user = user2;
                    if (user2.isPremium() == 0) {
                        Flow data2 = $this$spendPoint_IoAF18A_u24lambda_u240.dataStore.getData();
                        AuthRepositoryImpl$spendPoint$1 authRepositoryImpl$spendPoint$11 = authRepositoryImpl$spendPoint$1;
                        authRepositoryImpl$spendPoint$11.L$0 = $this$spendPoint_IoAF18A_u24lambda_u240;
                        authRepositoryImpl$spendPoint$1.L$1 = session;
                        authRepositoryImpl$spendPoint$1.L$2 = SpillingKt.nullOutSpilledVariable(response);
                        authRepositoryImpl$spendPoint$1.L$3 = user;
                        authRepositoryImpl$spendPoint$1.label = 5;
                        objFirst = FlowKt.first(data2, authRepositoryImpl$spendPoint$11);
                        if (objFirst == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        avatarPath = (String) ((Preferences) objFirst).get(KEY_USER_AVATAR);
                        if (avatarPath == null) {
                            avatarPath = AvatarStorage.INSTANCE.getAvatarPath(user.getId());
                        }
                        localAvatar = avatarPath;
                        str = avatarPath;
                        if (str != null) {
                            z = true;
                        } else {
                            z = true;
                        }
                        if (!z) {
                            user = User.copy$default$5a04726d(user, 0, null, null, localAvatar, 0, 0, null, null, 247);
                        }
                    }
                    authRepositoryImpl$spendPoint$1.L$0 = SpillingKt.nullOutSpilledVariable($this$spendPoint_IoAF18A_u24lambda_u240);
                    authRepositoryImpl$spendPoint$1.L$1 = SpillingKt.nullOutSpilledVariable(session);
                    authRepositoryImpl$spendPoint$1.L$2 = SpillingKt.nullOutSpilledVariable(response);
                    authRepositoryImpl$spendPoint$1.L$3 = user;
                    authRepositoryImpl$spendPoint$1.label = 6;
                    if (saveUser$default$2171806a$16479506($this$spendPoint_IoAF18A_u24lambda_u240, user, session, null, false, authRepositoryImpl$spendPoint$1, 12) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = Result.constructor-impl(user);
                    return obj;
                case 2:
                    session = (SessionSnapshot) authRepositoryImpl$spendPoint$1.L$1;
                    $this$spendPoint_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl) authRepositoryImpl$spendPoint$1.L$0;
                    ResultKt.throwOnFailure($result);
                    objSpendPoint = $result;
                    response = (PointsResponseDto) objSpendPoint;
                    authRepositoryImpl2 = $this$spendPoint_IoAF18A_u24lambda_u240;
                    user3 = response.getUser();
                    if (user3 != null) {
                        domain = DtoMappersKt.toDomain(user3);
                    } else {
                        authRepositoryImpl = authRepositoryImpl2;
                        int balance3 = response.getBalance();
                        AuthRepositoryImpl$spendPoint$1 authRepositoryImpl$spendPoint$12 = authRepositoryImpl$spendPoint$1;
                        authRepositoryImpl$spendPoint$12.L$0 = $this$spendPoint_IoAF18A_u24lambda_u240;
                        authRepositoryImpl$spendPoint$1.L$1 = session;
                        authRepositoryImpl$spendPoint$1.L$2 = SpillingKt.nullOutSpilledVariable(response);
                        authRepositoryImpl$spendPoint$1.L$3 = authRepositoryImpl;
                        authRepositoryImpl$spendPoint$1.label = 3;
                        objCurrentUserWithBalance = $this$spendPoint_IoAF18A_u24lambda_u240.currentUserWithBalance(balance3, authRepositoryImpl$spendPoint$12);
                        if (objCurrentUserWithBalance == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Object obj4 = objCurrentUserWithBalance;
                        authRepositoryImpl2 = authRepositoryImpl;
                        domain = (User) obj4;
                    }
                    AuthRepositoryImpl$spendPoint$1 authRepositoryImpl$spendPoint$13 = authRepositoryImpl$spendPoint$1;
                    authRepositoryImpl$spendPoint$13.L$0 = $this$spendPoint_IoAF18A_u24lambda_u240;
                    authRepositoryImpl$spendPoint$1.L$1 = session;
                    authRepositoryImpl$spendPoint$1.L$2 = SpillingKt.nullOutSpilledVariable(response);
                    authRepositoryImpl$spendPoint$1.L$3 = null;
                    authRepositoryImpl$spendPoint$1.label = 4;
                    objRestoreLocalFrame = authRepositoryImpl2.restoreLocalFrame(domain, authRepositoryImpl$spendPoint$13);
                    if (objRestoreLocalFrame == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    user2 = (User) objRestoreLocalFrame;
                    user = user2;
                    if (user2.isPremium() == 0) {
                        Flow data3 = $this$spendPoint_IoAF18A_u24lambda_u240.dataStore.getData();
                        AuthRepositoryImpl$spendPoint$1 authRepositoryImpl$spendPoint$14 = authRepositoryImpl$spendPoint$1;
                        authRepositoryImpl$spendPoint$14.L$0 = $this$spendPoint_IoAF18A_u24lambda_u240;
                        authRepositoryImpl$spendPoint$1.L$1 = session;
                        authRepositoryImpl$spendPoint$1.L$2 = SpillingKt.nullOutSpilledVariable(response);
                        authRepositoryImpl$spendPoint$1.L$3 = user;
                        authRepositoryImpl$spendPoint$1.label = 5;
                        objFirst = FlowKt.first(data3, authRepositoryImpl$spendPoint$14);
                        if (objFirst == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        avatarPath = (String) ((Preferences) objFirst).get(KEY_USER_AVATAR);
                        if (avatarPath == null) {
                            avatarPath = AvatarStorage.INSTANCE.getAvatarPath(user.getId());
                        }
                        localAvatar = avatarPath;
                        str = avatarPath;
                        if (str != null) {
                            z = true;
                        } else {
                            z = true;
                        }
                        if (!z) {
                            user = User.copy$default$5a04726d(user, 0, null, null, localAvatar, 0, 0, null, null, 247);
                        }
                    }
                    authRepositoryImpl$spendPoint$1.L$0 = SpillingKt.nullOutSpilledVariable($this$spendPoint_IoAF18A_u24lambda_u240);
                    authRepositoryImpl$spendPoint$1.L$1 = SpillingKt.nullOutSpilledVariable(session);
                    authRepositoryImpl$spendPoint$1.L$2 = SpillingKt.nullOutSpilledVariable(response);
                    authRepositoryImpl$spendPoint$1.L$3 = user;
                    authRepositoryImpl$spendPoint$1.label = 6;
                    if (saveUser$default$2171806a$16479506($this$spendPoint_IoAF18A_u24lambda_u240, user, session, null, false, authRepositoryImpl$spendPoint$1, 12) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = Result.constructor-impl(user);
                    return obj;
                case 3:
                    authRepositoryImpl = (AuthRepositoryImpl) authRepositoryImpl$spendPoint$1.L$3;
                    response = (PointsResponseDto) authRepositoryImpl$spendPoint$1.L$2;
                    session = (SessionSnapshot) authRepositoryImpl$spendPoint$1.L$1;
                    $this$spendPoint_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl) authRepositoryImpl$spendPoint$1.L$0;
                    ResultKt.throwOnFailure($result);
                    objCurrentUserWithBalance = $result;
                    Object obj5 = objCurrentUserWithBalance;
                    authRepositoryImpl2 = authRepositoryImpl;
                    domain = (User) obj5;
                    AuthRepositoryImpl$spendPoint$1 authRepositoryImpl$spendPoint$15 = authRepositoryImpl$spendPoint$1;
                    authRepositoryImpl$spendPoint$15.L$0 = $this$spendPoint_IoAF18A_u24lambda_u240;
                    authRepositoryImpl$spendPoint$1.L$1 = session;
                    authRepositoryImpl$spendPoint$1.L$2 = SpillingKt.nullOutSpilledVariable(response);
                    authRepositoryImpl$spendPoint$1.L$3 = null;
                    authRepositoryImpl$spendPoint$1.label = 4;
                    objRestoreLocalFrame = authRepositoryImpl2.restoreLocalFrame(domain, authRepositoryImpl$spendPoint$15);
                    if (objRestoreLocalFrame == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    user2 = (User) objRestoreLocalFrame;
                    user = user2;
                    if (user2.isPremium() == 0) {
                        Flow data4 = $this$spendPoint_IoAF18A_u24lambda_u240.dataStore.getData();
                        AuthRepositoryImpl$spendPoint$1 authRepositoryImpl$spendPoint$16 = authRepositoryImpl$spendPoint$1;
                        authRepositoryImpl$spendPoint$16.L$0 = $this$spendPoint_IoAF18A_u24lambda_u240;
                        authRepositoryImpl$spendPoint$1.L$1 = session;
                        authRepositoryImpl$spendPoint$1.L$2 = SpillingKt.nullOutSpilledVariable(response);
                        authRepositoryImpl$spendPoint$1.L$3 = user;
                        authRepositoryImpl$spendPoint$1.label = 5;
                        objFirst = FlowKt.first(data4, authRepositoryImpl$spendPoint$16);
                        if (objFirst == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        avatarPath = (String) ((Preferences) objFirst).get(KEY_USER_AVATAR);
                        if (avatarPath == null) {
                            avatarPath = AvatarStorage.INSTANCE.getAvatarPath(user.getId());
                        }
                        localAvatar = avatarPath;
                        str = avatarPath;
                        if (str != null) {
                            z = true;
                        } else {
                            z = true;
                        }
                        if (!z) {
                            user = User.copy$default$5a04726d(user, 0, null, null, localAvatar, 0, 0, null, null, 247);
                        }
                    }
                    authRepositoryImpl$spendPoint$1.L$0 = SpillingKt.nullOutSpilledVariable($this$spendPoint_IoAF18A_u24lambda_u240);
                    authRepositoryImpl$spendPoint$1.L$1 = SpillingKt.nullOutSpilledVariable(session);
                    authRepositoryImpl$spendPoint$1.L$2 = SpillingKt.nullOutSpilledVariable(response);
                    authRepositoryImpl$spendPoint$1.L$3 = user;
                    authRepositoryImpl$spendPoint$1.label = 6;
                    if (saveUser$default$2171806a$16479506($this$spendPoint_IoAF18A_u24lambda_u240, user, session, null, false, authRepositoryImpl$spendPoint$1, 12) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = Result.constructor-impl(user);
                    return obj;
                case 4:
                    response = (PointsResponseDto) authRepositoryImpl$spendPoint$1.L$2;
                    session = (SessionSnapshot) authRepositoryImpl$spendPoint$1.L$1;
                    $this$spendPoint_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl) authRepositoryImpl$spendPoint$1.L$0;
                    ResultKt.throwOnFailure($result);
                    objRestoreLocalFrame = $result;
                    user2 = (User) objRestoreLocalFrame;
                    user = user2;
                    if (user2.isPremium() == 0) {
                        Flow data5 = $this$spendPoint_IoAF18A_u24lambda_u240.dataStore.getData();
                        AuthRepositoryImpl$spendPoint$1 authRepositoryImpl$spendPoint$17 = authRepositoryImpl$spendPoint$1;
                        authRepositoryImpl$spendPoint$17.L$0 = $this$spendPoint_IoAF18A_u24lambda_u240;
                        authRepositoryImpl$spendPoint$1.L$1 = session;
                        authRepositoryImpl$spendPoint$1.L$2 = SpillingKt.nullOutSpilledVariable(response);
                        authRepositoryImpl$spendPoint$1.L$3 = user;
                        authRepositoryImpl$spendPoint$1.label = 5;
                        objFirst = FlowKt.first(data5, authRepositoryImpl$spendPoint$17);
                        if (objFirst == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        avatarPath = (String) ((Preferences) objFirst).get(KEY_USER_AVATAR);
                        if (avatarPath == null) {
                            avatarPath = AvatarStorage.INSTANCE.getAvatarPath(user.getId());
                        }
                        localAvatar = avatarPath;
                        str = avatarPath;
                        if (str != null) {
                            z = true;
                        } else {
                            z = true;
                        }
                        if (!z) {
                            user = User.copy$default$5a04726d(user, 0, null, null, localAvatar, 0, 0, null, null, 247);
                        }
                    }
                    authRepositoryImpl$spendPoint$1.L$0 = SpillingKt.nullOutSpilledVariable($this$spendPoint_IoAF18A_u24lambda_u240);
                    authRepositoryImpl$spendPoint$1.L$1 = SpillingKt.nullOutSpilledVariable(session);
                    authRepositoryImpl$spendPoint$1.L$2 = SpillingKt.nullOutSpilledVariable(response);
                    authRepositoryImpl$spendPoint$1.L$3 = user;
                    authRepositoryImpl$spendPoint$1.label = 6;
                    if (saveUser$default$2171806a$16479506($this$spendPoint_IoAF18A_u24lambda_u240, user, session, null, false, authRepositoryImpl$spendPoint$1, 12) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = Result.constructor-impl(user);
                    return obj;
                case 5:
                    user = (User) authRepositoryImpl$spendPoint$1.L$3;
                    response = (PointsResponseDto) authRepositoryImpl$spendPoint$1.L$2;
                    session = (SessionSnapshot) authRepositoryImpl$spendPoint$1.L$1;
                    $this$spendPoint_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl) authRepositoryImpl$spendPoint$1.L$0;
                    ResultKt.throwOnFailure($result);
                    objFirst = $result;
                    avatarPath = (String) ((Preferences) objFirst).get(KEY_USER_AVATAR);
                    if (avatarPath == null) {
                        avatarPath = AvatarStorage.INSTANCE.getAvatarPath(user.getId());
                    }
                    localAvatar = avatarPath;
                    str = avatarPath;
                    if (str != null) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        user = User.copy$default$5a04726d(user, 0, null, null, localAvatar, 0, 0, null, null, 247);
                    }
                    authRepositoryImpl$spendPoint$1.L$0 = SpillingKt.nullOutSpilledVariable($this$spendPoint_IoAF18A_u24lambda_u240);
                    authRepositoryImpl$spendPoint$1.L$1 = SpillingKt.nullOutSpilledVariable(session);
                    authRepositoryImpl$spendPoint$1.L$2 = SpillingKt.nullOutSpilledVariable(response);
                    authRepositoryImpl$spendPoint$1.L$3 = user;
                    authRepositoryImpl$spendPoint$1.label = 6;
                    if (saveUser$default$2171806a$16479506($this$spendPoint_IoAF18A_u24lambda_u240, user, session, null, false, authRepositoryImpl$spendPoint$1, 12) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = Result.constructor-impl(user);
                    return obj;
                case 6:
                    user = (User) authRepositoryImpl$spendPoint$1.L$3;
                    ResultKt.throwOnFailure($result);
                    obj = Result.constructor-impl(user);
                    return obj;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository
    public final Object getToken$72b156b5(Continuation<? super String> continuation) {
        return ensureTokenLoaded(continuation);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$observeToken$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$observeToken$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""})
    @DebugMetadata(f = "AuthRepositoryImpl.kt", l = {303, 304}, nl = {304, 305}, i = {0, 1}, s = {"L$0", "L$0"}, n = {"$this$flow", "$this$flow"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$observeToken$1", v = 2)
    static final class C02151 extends SuspendLambda implements Function2<FlowCollector<? super String>, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;

        C02151(Continuation<? super C02151> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c02151 = AuthRepositoryImpl.this.new C02151(continuation);
            c02151.L$0 = value;
            return c02151;
        }

        private Object invoke(FlowCollector<? super String> flowCollector, Continuation<? super Unit> continuation) {
            return create(flowCollector, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0072  */
        public final Object invokeSuspend(Object $result) {
            FlowCollector $this$flow = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.L$0 = $this$flow;
                    this.label = 1;
                    if (AuthRepositoryImpl.this.ensureTokenLoaded((Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable($this$flow);
                    this.label = 2;
                    if (FlowKt.emitAll($this$flow, AuthRepositoryImpl.this.tokenState, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    this.L$0 = SpillingKt.nullOutSpilledVariable($this$flow);
                    this.label = 2;
                    if (FlowKt.emitAll($this$flow, AuthRepositoryImpl.this.tokenState, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((FlowCollector) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository
    public final Flow<String> observeToken() {
        return FlowKt.flow(new C02151(null));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$observePremiumEntitlement$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$observePremiumEntitlement$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""})
    @DebugMetadata(f = "AuthRepositoryImpl.kt", l = {308, 309}, nl = {309, 310}, i = {0, 1}, s = {"L$0", "L$0"}, n = {"$this$flow", "$this$flow"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$observePremiumEntitlement$1", v = 2)
    static final class C02141 extends SuspendLambda implements Function2<FlowCollector<? super String>, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;

        C02141(Continuation<? super C02141> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c02141 = AuthRepositoryImpl.this.new C02141(continuation);
            c02141.L$0 = value;
            return c02141;
        }

        private Object invoke(FlowCollector<? super String> flowCollector, Continuation<? super Unit> continuation) {
            return create(flowCollector, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0072  */
        public final Object invokeSuspend(Object $result) {
            FlowCollector $this$flow = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.L$0 = $this$flow;
                    this.label = 1;
                    if (AuthRepositoryImpl.this.ensurePremiumEntitlementLoaded((Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable($this$flow);
                    this.label = 2;
                    if (FlowKt.emitAll($this$flow, AuthRepositoryImpl.this.premiumEntitlementState, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    this.L$0 = SpillingKt.nullOutSpilledVariable($this$flow);
                    this.label = 2;
                    if (FlowKt.emitAll($this$flow, AuthRepositoryImpl.this.premiumEntitlementState, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((FlowCollector) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository
    public final Flow<String> observePremiumEntitlement() {
        return FlowKt.flow(new C02141(null));
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository
    public final boolean isCurrentPremiumLicense(String token, String license) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(license, "license");
        return Intrinsics.areEqual(this.tokenState.getValue(), token) && Intrinsics.areEqual(this.premiumEntitlementState.getValue(), license);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository
    /* JADX INFO: renamed from: renewPremiumEntitlement-IoAF18A, reason: not valid java name */
    public final Object mo245renewPremiumEntitlementIoAF18A(Continuation<? super Result<String>> continuation) {
        AuthRepositoryImpl$renewPremiumEntitlement$1 authRepositoryImpl$renewPremiumEntitlement$1;
        Object obj;
        Object objCaptureSession;
        if (continuation instanceof AuthRepositoryImpl$renewPremiumEntitlement$1) {
            AuthRepositoryImpl$renewPremiumEntitlement$1 authRepositoryImpl$renewPremiumEntitlement$2 = (AuthRepositoryImpl$renewPremiumEntitlement$1) continuation;
            authRepositoryImpl$renewPremiumEntitlement$1 = authRepositoryImpl$renewPremiumEntitlement$2;
            if ((authRepositoryImpl$renewPremiumEntitlement$2.label & Integer.MIN_VALUE) != 0) {
                authRepositoryImpl$renewPremiumEntitlement$1.label -= Integer.MIN_VALUE;
            } else {
                authRepositoryImpl$renewPremiumEntitlement$1 = new AuthRepositoryImpl$renewPremiumEntitlement$1(this, continuation);
            }
        } else {
            authRepositoryImpl$renewPremiumEntitlement$1 = new AuthRepositoryImpl$renewPremiumEntitlement$1(this, continuation);
        }
        Object $result = authRepositoryImpl$renewPremiumEntitlement$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (authRepositoryImpl$renewPremiumEntitlement$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Result.Companion companion = Result.Companion;
                    AuthRepositoryImpl $this$renewPremiumEntitlement_IoAF18A_u24lambda_u240 = this;
                    AuthRepositoryImpl$renewPremiumEntitlement$1 authRepositoryImpl$renewPremiumEntitlement$3 = authRepositoryImpl$renewPremiumEntitlement$1;
                    authRepositoryImpl$renewPremiumEntitlement$3.L$0 = SpillingKt.nullOutSpilledVariable($this$renewPremiumEntitlement_IoAF18A_u24lambda_u240);
                    authRepositoryImpl$renewPremiumEntitlement$1.label = 1;
                    objCaptureSession = $this$renewPremiumEntitlement_IoAF18A_u24lambda_u240.captureSession(authRepositoryImpl$renewPremiumEntitlement$3);
                    if (objCaptureSession == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objCaptureSession = $result;
                    break;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return ((Result) $result).unbox-impl();
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = Result.constructor-impl((SessionSnapshot) objCaptureSession);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Object obj2 = obj;
        Throwable it = Result.exceptionOrNull-impl(obj2);
        if (it != null) {
            Result.Companion companion3 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(it));
        }
        SessionSnapshot session = (SessionSnapshot) obj2;
        AuthRepositoryImpl$renewPremiumEntitlement$1 authRepositoryImpl$renewPremiumEntitlement$4 = authRepositoryImpl$renewPremiumEntitlement$1;
        authRepositoryImpl$renewPremiumEntitlement$4.L$0 = SpillingKt.nullOutSpilledVariable(session);
        authRepositoryImpl$renewPremiumEntitlement$1.label = 2;
        Object objM246renewPremiumForSessiongIAlus = m246renewPremiumForSessiongIAlus(session, authRepositoryImpl$renewPremiumEntitlement$4);
        return objM246renewPremiumForSessiongIAlus == coroutine_suspended ? coroutine_suspended : objM246renewPremiumForSessiongIAlus;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x00a5 A[Catch: all -> 0x0115, TryCatch #0 {all -> 0x0115, blocks: (B:15:0x009d, B:17:0x00a5, B:19:0x00b4, B:28:0x00d2, B:29:0x00db), top: B:44:0x009d }] */
    /* JADX WARN: Code duplicated, block: B:22:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:24:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:25:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d2 A[Catch: all -> 0x0115, TryCatch #0 {all -> 0x0115, blocks: (B:15:0x009d, B:17:0x00a5, B:19:0x00b4, B:28:0x00d2, B:29:0x00db), top: B:44:0x009d }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00db A[Catch: all -> 0x0115, TryCatch #0 {all -> 0x0115, blocks: (B:15:0x009d, B:17:0x00a5, B:19:0x00b4, B:28:0x00d2, B:29:0x00db), top: B:44:0x009d }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0146  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /* JADX INFO: renamed from: renewPremiumForSession-gIAlu-s, reason: not valid java name */
    public final Object m246renewPremiumForSessiongIAlus(SessionSnapshot session, Continuation<? super Result<String>> continuation) {
        AuthRepositoryImpl$renewPremiumForSession$1 authRepositoryImpl$renewPremiumForSession$1;
        Object objAwait;
        Mutex $this$withLock_u24default$iv;
        PremiumRenewal it;
        Deferred<Result<String>> request;
        boolean z;
        PremiumRenewal premiumRenewal;
        if (continuation instanceof AuthRepositoryImpl$renewPremiumForSession$1) {
            AuthRepositoryImpl$renewPremiumForSession$1 authRepositoryImpl$renewPremiumForSession$2 = (AuthRepositoryImpl$renewPremiumForSession$1) continuation;
            authRepositoryImpl$renewPremiumForSession$1 = authRepositoryImpl$renewPremiumForSession$2;
            if ((authRepositoryImpl$renewPremiumForSession$2.label & Integer.MIN_VALUE) != 0) {
                authRepositoryImpl$renewPremiumForSession$1.label -= Integer.MIN_VALUE;
            } else {
                authRepositoryImpl$renewPremiumForSession$1 = new AuthRepositoryImpl$renewPremiumForSession$1(this, continuation);
            }
        } else {
            authRepositoryImpl$renewPremiumForSession$1 = new AuthRepositoryImpl$renewPremiumForSession$1(this, continuation);
        }
        Object $result = authRepositoryImpl$renewPremiumForSession$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (authRepositoryImpl$renewPremiumForSession$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Mutex mutex = this.premiumRenewalMutex;
                $this$withLock_u24default$iv = mutex;
                AuthRepositoryImpl$renewPremiumForSession$1 authRepositoryImpl$renewPremiumForSession$3 = authRepositoryImpl$renewPremiumForSession$1;
                authRepositoryImpl$renewPremiumForSession$3.L$0 = session;
                authRepositoryImpl$renewPremiumForSession$1.L$1 = $this$withLock_u24default$iv;
                authRepositoryImpl$renewPremiumForSession$1.label = 1;
                if (mutex.lock((Object) null, authRepositoryImpl$renewPremiumForSession$3) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                try {
                    it = this.premiumRenewal;
                    if (it == null) {
                        Deferred<Result<String>> deferredAsync$default = BuildersKt.async$default(this.applicationScope, (CoroutineContext) null, (CoroutineStart) null, new AuthRepositoryImpl$renewPremiumForSession$request$1$3(this, session, null), 3, (Object) null);
                        this.premiumRenewal = new PremiumRenewal(session, deferredAsync$default);
                        request = deferredAsync$default;
                    } else {
                        if (Intrinsics.areEqual(it.getSession(), session) || !it.getRequest().isActive()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z) {
                            premiumRenewal = it;
                        } else {
                            premiumRenewal = null;
                        }
                        if (premiumRenewal != null) {
                            request = premiumRenewal.getRequest();
                        } else {
                            Deferred<Result<String>> deferredAsync$default2 = BuildersKt.async$default(this.applicationScope, (CoroutineContext) null, (CoroutineStart) null, new AuthRepositoryImpl$renewPremiumForSession$request$1$3(this, session, null), 3, (Object) null);
                            this.premiumRenewal = new PremiumRenewal(session, deferredAsync$default2);
                            request = deferredAsync$default2;
                        }
                    }
                    Deferred<Result<String>> deferred = request;
                    $this$withLock_u24default$iv.unlock((Object) null);
                    AuthRepositoryImpl$renewPremiumForSession$1 authRepositoryImpl$renewPremiumForSession$4 = authRepositoryImpl$renewPremiumForSession$1;
                    authRepositoryImpl$renewPremiumForSession$4.L$0 = SpillingKt.nullOutSpilledVariable(session);
                    authRepositoryImpl$renewPremiumForSession$1.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                    authRepositoryImpl$renewPremiumForSession$1.label = 2;
                    objAwait = deferred.await(authRepositoryImpl$renewPremiumForSession$4);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return ((Result) objAwait).unbox-impl();
                } catch (Throwable th) {
                    $this$withLock_u24default$iv.unlock((Object) null);
                    throw th;
                }
            case 1:
                $this$withLock_u24default$iv = (Mutex) authRepositoryImpl$renewPremiumForSession$1.L$1;
                session = (SessionSnapshot) authRepositoryImpl$renewPremiumForSession$1.L$0;
                ResultKt.throwOnFailure($result);
                it = this.premiumRenewal;
                if (it == null) {
                    Deferred<Result<String>> deferredAsync$default3 = BuildersKt.async$default(this.applicationScope, (CoroutineContext) null, (CoroutineStart) null, new AuthRepositoryImpl$renewPremiumForSession$request$1$3(this, session, null), 3, (Object) null);
                    this.premiumRenewal = new PremiumRenewal(session, deferredAsync$default3);
                    request = deferredAsync$default3;
                } else {
                    if (Intrinsics.areEqual(it.getSession(), session)) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (z) {
                        premiumRenewal = it;
                    } else {
                        premiumRenewal = null;
                    }
                    if (premiumRenewal != null) {
                        request = premiumRenewal.getRequest();
                    } else {
                        Deferred<Result<String>> deferredAsync$default4 = BuildersKt.async$default(this.applicationScope, (CoroutineContext) null, (CoroutineStart) null, new AuthRepositoryImpl$renewPremiumForSession$request$1$3(this, session, null), 3, (Object) null);
                        this.premiumRenewal = new PremiumRenewal(session, deferredAsync$default4);
                        request = deferredAsync$default4;
                    }
                }
                Deferred<Result<String>> deferred2 = request;
                $this$withLock_u24default$iv.unlock((Object) null);
                AuthRepositoryImpl$renewPremiumForSession$1 authRepositoryImpl$renewPremiumForSession$5 = authRepositoryImpl$renewPremiumForSession$1;
                authRepositoryImpl$renewPremiumForSession$5.L$0 = SpillingKt.nullOutSpilledVariable(session);
                authRepositoryImpl$renewPremiumForSession$1.L$1 = SpillingKt.nullOutSpilledVariable(deferred2);
                authRepositoryImpl$renewPremiumForSession$1.label = 2;
                objAwait = deferred2.await(authRepositoryImpl$renewPremiumForSession$5);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return ((Result) objAwait).unbox-impl();
            case 2:
                ResultKt.throwOnFailure($result);
                objAwait = $result;
                return ((Result) objAwait).unbox-impl();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00c6  */
    private static PremiumSessionStatus toPremiumDeviceConflict(ApiException $this$toPremiumDeviceConflict) {
        List listEmptyList;
        int iIntValue;
        boolean z;
        Integer intOrNull;
        JsonElement element;
        Object obj;
        JsonObject meta = $this$toPremiumDeviceConflict.getMeta();
        if (meta == null || (element = (JsonElement) meta.get("devices")) == null) {
            listEmptyList = null;
        } else {
            try {
                Result.Companion companion = Result.Companion;
                Json $this$decodeFromJsonElement$iv = AUTH_JSON;
                $this$decodeFromJsonElement$iv.getSerializersModule();
                obj = Result.constructor-impl((List) $this$decodeFromJsonElement$iv.decodeFromJsonElement(new ArrayListSerializer(PremiumDevice.INSTANCE.serializer()), element));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Object obj2 = obj;
            listEmptyList = (List) (Result.isFailure-impl(obj2) ? null : obj2);
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List devices = listEmptyList;
        JsonObject meta2 = $this$toPremiumDeviceConflict.getMeta();
        JsonElement jsonElement = meta2 != null ? (JsonElement) meta2.get("limit") : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive)) == null) {
            iIntValue = 2;
        } else {
            Integer num = intOrNull.intValue() > 0 ? intOrNull : null;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 2;
            }
        }
        int limit = iIntValue;
        List $this$any$iv = devices;
        if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (it.hasNext()) {
                if (!((PremiumDevice) it.next()).getCurrent()) {
                    z = true;
                }
            }
            z = false;
        } else {
            z = false;
        }
        return new PremiumSessionStatus(true, false, z, devices, limit);
    }

    /* JADX WARN: Code duplicated, block: B:287:0x03d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:288:0x03d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:289:? A[LOOP:5: B:88:0x03b2->B:289:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /* JADX WARN: Code duplicated, block: B:90:0x03bc A[Catch: Throwable -> 0x0c21, TryCatch #2 {Throwable -> 0x0c21, blocks: (B:11:0x0093, B:18:0x00e4, B:24:0x0173, B:30:0x01ef, B:35:0x0204, B:36:0x0214, B:37:0x0215, B:39:0x0222, B:64:0x02bc, B:65:0x02c5, B:66:0x02c6, B:67:0x02cc, B:71:0x02e0, B:78:0x035d, B:79:0x036d, B:81:0x0377, B:83:0x038b, B:85:0x039c, B:95:0x03da, B:97:0x03eb, B:112:0x043e, B:119:0x04d4, B:120:0x04da, B:128:0x0573, B:130:0x057e, B:132:0x0587, B:134:0x0590, B:140:0x063c, B:147:0x06fe, B:149:0x070d, B:151:0x071e, B:161:0x075c, B:163:0x076d, B:178:0x07c0, B:185:0x0873, B:165:0x077a, B:166:0x0783, B:168:0x078d, B:170:0x07a8, B:153:0x072b, B:154:0x0734, B:156:0x073e, B:217:0x09b9, B:186:0x087b, B:188:0x0888, B:195:0x0947, B:197:0x095f, B:213:0x09b4, B:199:0x096c, B:200:0x0975, B:202:0x097f, B:204:0x099a, B:215:0x09b7, B:225:0x0a5f, B:232:0x0b0a, B:99:0x03f8, B:100:0x0401, B:102:0x040b, B:104:0x0426, B:87:0x03a9, B:88:0x03b2, B:90:0x03bc, B:233:0x0b0b, B:239:0x0b89, B:241:0x0b91, B:248:0x0c11, B:249:0x0c17, B:41:0x022f, B:42:0x0238, B:44:0x0242, B:46:0x0261, B:48:0x026e, B:49:0x0277, B:51:0x0281, B:53:0x029c, B:69:0x02d6, B:70:0x02df, B:17:0x00dd, B:23:0x016e, B:29:0x01ea, B:77:0x0356, B:118:0x04cd, B:125:0x056a, B:139:0x0637, B:146:0x06f7, B:184:0x086c, B:194:0x0940, B:222:0x0a55, B:230:0x0b03, B:238:0x0b84, B:247:0x0c04), top: B:256:0x0042, inners: #0, #3 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0a60: MOVE (r1 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = 
  (r11 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('session' com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$SessionSnapshot)])
, block:B:225:0x0a5f */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x02d6: MOVE (r0 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = 
  (r12 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex)])
, block:B:69:0x02d6 */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x0a62: MOVE (r2 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = 
  (r12 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('status' com.darkdeveloper.kawaiianimes.domain.model.PremiumSessionStatus)])
, block:B:225:0x0a5f */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0a96: MOVE (r5 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r13 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('id' java.lang.String)]), block:B:225:0x0a5f */
    /* JADX WARN: Type inference failed for: r0v250, types: [com.darkdeveloper.kawaiianimes.domain.model.PremiumSessionStatus] */
    /* JADX WARN: Type inference failed for: r0v252 */
    /* JADX WARN: Type inference failed for: r0v410, types: [com.darkdeveloper.kawaiianimes.data.remote.api.ApiException] */
    /* JADX WARN: Type inference failed for: r0v430 */
    /* JADX WARN: Type inference failed for: r0v480, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v570 */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v41 */
    /* JADX WARN: Type inference failed for: r8v42 */
    /* JADX WARN: Type inference failed for: r8v43 */
    /* JADX WARN: Type inference failed for: r8v44 */
    /* JADX WARN: Type inference failed for: r8v45 */
    /* JADX WARN: Type inference failed for: r8v46 */
    /* JADX WARN: Type inference failed for: r8v47 */
    /* JADX WARN: Type inference failed for: r8v48 */
    /* JADX WARN: Type inference failed for: r8v49 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v50 */
    /* JADX WARN: Type inference failed for: r8v51 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository
    /* JADX INFO: renamed from: resolvePremiumDeviceConflict-0E7RQCE, reason: not valid java name */
    public final java.lang.Object mo248resolvePremiumDeviceConflict0E7RQCE(com.darkdeveloper.kawaiianimes.domain.model.PremiumSessionStatus r8, java.util.Set<java.lang.String> r9, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r10) {
        /*
            Method dump skipped, instruction units count: 3130
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl.mo248resolvePremiumDeviceConflict0E7RQCE(com.darkdeveloper.kawaiianimes.domain.model.PremiumSessionStatus, java.util.Set, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:28:0x0143  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    private final Object revokeOtherDevice(SessionSnapshot session, String deviceId, Continuation<? super PremiumSessionStatus> continuation) {
        C02181 c02181;
        Object objRevokePremiumDevice;
        C02181 c02182;
        if (continuation instanceof C02181) {
            C02181 c02183 = (C02181) continuation;
            c02181 = c02183;
            if ((c02183.label & Integer.MIN_VALUE) != 0) {
                c02181.label -= Integer.MIN_VALUE;
            } else {
                c02181 = new C02181(continuation);
            }
        } else {
            c02181 = new C02181(continuation);
        }
        Object $result = c02181.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c02181.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Continuation<? super PremiumSessionStatus> continuation2 = this.tokenLoadMutex;
                    continuation = continuation2;
                    C02181 c02184 = c02181;
                    c02184.L$0 = session;
                    c02181.L$1 = deviceId;
                    c02181.L$2 = continuation;
                    c02181.label = 1;
                    if (continuation2.lock((Object) null, c02184) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    c02182 = c02181;
                    c02182.L$0 = session;
                    c02181.L$1 = deviceId;
                    c02181.L$2 = continuation;
                    c02181.label = 2;
                    if (checkSession(session, c02182) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Unit unit = Unit.INSTANCE;
                    continuation.unlock((Object) null);
                    C02181 c02185 = c02181;
                    c02185.L$0 = SpillingKt.nullOutSpilledVariable(session);
                    c02181.L$1 = SpillingKt.nullOutSpilledVariable(deviceId);
                    c02181.L$2 = this;
                    c02181.label = 3;
                    objRevokePremiumDevice = this.apiService.revokePremiumDevice(session.getToken(), deviceId, c02185);
                    if (objRevokePremiumDevice == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return toDomainStatus((ApiPremiumSessionDto) objRevokePremiumDevice);
                case 1:
                    continuation = (Mutex) c02181.L$2;
                    deviceId = (String) c02181.L$1;
                    session = (SessionSnapshot) c02181.L$0;
                    ResultKt.throwOnFailure($result);
                    c02182 = c02181;
                    c02182.L$0 = session;
                    c02181.L$1 = deviceId;
                    c02181.L$2 = continuation;
                    c02181.label = 2;
                    if (checkSession(session, c02182) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Unit unit2 = Unit.INSTANCE;
                    continuation.unlock((Object) null);
                    C02181 c02186 = c02181;
                    c02186.L$0 = SpillingKt.nullOutSpilledVariable(session);
                    c02181.L$1 = SpillingKt.nullOutSpilledVariable(deviceId);
                    c02181.L$2 = this;
                    c02181.label = 3;
                    objRevokePremiumDevice = this.apiService.revokePremiumDevice(session.getToken(), deviceId, c02186);
                    if (objRevokePremiumDevice == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return toDomainStatus((ApiPremiumSessionDto) objRevokePremiumDevice);
                case 2:
                    continuation = (Mutex) c02181.L$2;
                    deviceId = (String) c02181.L$1;
                    session = (SessionSnapshot) c02181.L$0;
                    ResultKt.throwOnFailure($result);
                    Unit unit3 = Unit.INSTANCE;
                    continuation.unlock((Object) null);
                    C02181 c02187 = c02181;
                    c02187.L$0 = SpillingKt.nullOutSpilledVariable(session);
                    c02181.L$1 = SpillingKt.nullOutSpilledVariable(deviceId);
                    c02181.L$2 = this;
                    c02181.label = 3;
                    objRevokePremiumDevice = this.apiService.revokePremiumDevice(session.getToken(), deviceId, c02187);
                    if (objRevokePremiumDevice == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return toDomainStatus((ApiPremiumSessionDto) objRevokePremiumDevice);
                case 3:
                    ResultKt.throwOnFailure($result);
                    objRevokePremiumDevice = $result;
                    return toDomainStatus((ApiPremiumSessionDto) objRevokePremiumDevice);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            continuation.unlock((Object) null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:23:0x0103 A[Catch: all -> 0x0130, TryCatch #0 {all -> 0x0130, blocks: (B:15:0x00ae, B:21:0x00f7, B:23:0x0103, B:27:0x011d, B:28:0x0122, B:20:0x00f2), top: B:37:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0118  */
    /* JADX WARN: Code duplicated, block: B:26:0x011c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    private final Object updatePremiumDeviceConflict(SessionSnapshot session, PremiumSessionStatus status, Continuation<? super Unit> continuation) {
        C02271 c02271;
        PremiumSessionStatus it;
        PremiumSessionStatus premiumSessionStatus;
        C02271 c02272;
        if (continuation instanceof C02271) {
            C02271 c02273 = (C02271) continuation;
            c02271 = c02273;
            if ((c02273.label & Integer.MIN_VALUE) != 0) {
                c02271.label -= Integer.MIN_VALUE;
            } else {
                c02271 = new C02271(continuation);
            }
        } else {
            c02271 = new C02271(continuation);
        }
        Object $result = c02271.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c02271.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Continuation<? super Unit> continuation2 = this.tokenLoadMutex;
                    continuation = continuation2;
                    C02271 c02274 = c02271;
                    c02274.L$0 = session;
                    c02271.L$1$5f790d9c = status;
                    c02271.L$2$5f790d9c = continuation;
                    c02271.label = 1;
                    if (continuation2.lock((Object) null, c02274) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    c02272 = c02271;
                    c02272.L$0 = SpillingKt.nullOutSpilledVariable(session);
                    c02271.L$1$5f790d9c = status;
                    c02271.L$2$5f790d9c = continuation;
                    c02271.label = 2;
                    if (checkSession(session, c02272) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (this.premiumDeviceConflict.getValue() != null) {
                        MutableStateFlow<PremiumSessionStatus> mutableStateFlow = this.premiumDeviceConflict;
                        it = status;
                        if (it.getEligible()) {
                            premiumSessionStatus = it;
                        } else {
                            premiumSessionStatus = null;
                        }
                        mutableStateFlow.setValue(premiumSessionStatus);
                    }
                    Unit unit = Unit.INSTANCE;
                    continuation.unlock((Object) null);
                    return Unit.INSTANCE;
                case 1:
                    continuation = c02271.L$2$5f790d9c;
                    status = c02271.L$1$5f790d9c;
                    session = (SessionSnapshot) c02271.L$0;
                    ResultKt.throwOnFailure($result);
                    c02272 = c02271;
                    c02272.L$0 = SpillingKt.nullOutSpilledVariable(session);
                    c02271.L$1$5f790d9c = status;
                    c02271.L$2$5f790d9c = continuation;
                    c02271.label = 2;
                    if (checkSession(session, c02272) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (this.premiumDeviceConflict.getValue() != null) {
                        MutableStateFlow<PremiumSessionStatus> mutableStateFlow2 = this.premiumDeviceConflict;
                        it = status;
                        if (it.getEligible()) {
                            premiumSessionStatus = it;
                        } else {
                            premiumSessionStatus = null;
                        }
                        mutableStateFlow2.setValue(premiumSessionStatus);
                    }
                    Unit unit2 = Unit.INSTANCE;
                    continuation.unlock((Object) null);
                    return Unit.INSTANCE;
                case 2:
                    continuation = c02271.L$2$5f790d9c;
                    status = c02271.L$1$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    if (this.premiumDeviceConflict.getValue() != null) {
                        MutableStateFlow<PremiumSessionStatus> mutableStateFlow3 = this.premiumDeviceConflict;
                        it = status;
                        if (it.getEligible()) {
                            premiumSessionStatus = it;
                        } else {
                            premiumSessionStatus = null;
                        }
                        mutableStateFlow3.setValue(premiumSessionStatus);
                    }
                    Unit unit3 = Unit.INSTANCE;
                    continuation.unlock((Object) null);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            continuation.unlock((Object) null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0105  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository
    /* JADX INFO: renamed from: revokePremiumDevice-gIAlu-s, reason: not valid java name */
    public final Object mo249revokePremiumDevicegIAlus(String deviceId, Continuation<? super Result<PremiumSessionStatus>> continuation) {
        AuthRepositoryImpl$revokePremiumDevice$1 authRepositoryImpl$revokePremiumDevice$1;
        Object obj;
        Object objRevokePremiumDevice;
        KawaiiApiService kawaiiApiService;
        AuthRepositoryImpl authRepositoryImpl;
        AuthRepositoryImpl $this$revokePremiumDevice_gIAlu_s_u24lambda_u240;
        Object objRequireToken;
        if (continuation instanceof AuthRepositoryImpl$revokePremiumDevice$1) {
            AuthRepositoryImpl$revokePremiumDevice$1 authRepositoryImpl$revokePremiumDevice$2 = (AuthRepositoryImpl$revokePremiumDevice$1) continuation;
            authRepositoryImpl$revokePremiumDevice$1 = authRepositoryImpl$revokePremiumDevice$2;
            if ((authRepositoryImpl$revokePremiumDevice$2.label & Integer.MIN_VALUE) != 0) {
                authRepositoryImpl$revokePremiumDevice$1.label -= Integer.MIN_VALUE;
            } else {
                authRepositoryImpl$revokePremiumDevice$1 = new AuthRepositoryImpl$revokePremiumDevice$1(this, continuation);
            }
        } else {
            authRepositoryImpl$revokePremiumDevice$1 = new AuthRepositoryImpl$revokePremiumDevice$1(this, continuation);
        }
        Object $result = authRepositoryImpl$revokePremiumDevice$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (authRepositoryImpl$revokePremiumDevice$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Result.Companion companion = Result.Companion;
                    AuthRepositoryImpl authRepositoryImpl2 = this;
                    $this$revokePremiumDevice_gIAlu_s_u24lambda_u240 = authRepositoryImpl2;
                    authRepositoryImpl = authRepositoryImpl2;
                    kawaiiApiService = $this$revokePremiumDevice_gIAlu_s_u24lambda_u240.apiService;
                    AuthRepositoryImpl$revokePremiumDevice$1 authRepositoryImpl$revokePremiumDevice$3 = authRepositoryImpl$revokePremiumDevice$1;
                    authRepositoryImpl$revokePremiumDevice$3.L$0 = deviceId;
                    authRepositoryImpl$revokePremiumDevice$1.L$1 = SpillingKt.nullOutSpilledVariable($this$revokePremiumDevice_gIAlu_s_u24lambda_u240);
                    authRepositoryImpl$revokePremiumDevice$1.L$2$5f790d9c = authRepositoryImpl;
                    authRepositoryImpl$revokePremiumDevice$1.L$3$5f790d9c = kawaiiApiService;
                    authRepositoryImpl$revokePremiumDevice$1.label = 1;
                    objRequireToken = $this$revokePremiumDevice_gIAlu_s_u24lambda_u240.requireToken(authRepositoryImpl$revokePremiumDevice$3);
                    if (objRequireToken == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    AuthRepositoryImpl$revokePremiumDevice$1 authRepositoryImpl$revokePremiumDevice$4 = authRepositoryImpl$revokePremiumDevice$1;
                    authRepositoryImpl$revokePremiumDevice$4.L$0 = SpillingKt.nullOutSpilledVariable(deviceId);
                    authRepositoryImpl$revokePremiumDevice$1.L$1 = SpillingKt.nullOutSpilledVariable($this$revokePremiumDevice_gIAlu_s_u24lambda_u240);
                    authRepositoryImpl$revokePremiumDevice$1.L$2$5f790d9c = authRepositoryImpl;
                    authRepositoryImpl$revokePremiumDevice$1.L$3$5f790d9c = null;
                    authRepositoryImpl$revokePremiumDevice$1.label = 2;
                    objRevokePremiumDevice = kawaiiApiService.revokePremiumDevice((String) objRequireToken, deviceId, authRepositoryImpl$revokePremiumDevice$4);
                    if (objRevokePremiumDevice == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = Result.constructor-impl(toDomainStatus((ApiPremiumSessionDto) objRevokePremiumDevice));
                    return obj;
                case 1:
                    kawaiiApiService = authRepositoryImpl$revokePremiumDevice$1.L$3$5f790d9c;
                    authRepositoryImpl = authRepositoryImpl$revokePremiumDevice$1.L$2$5f790d9c;
                    $this$revokePremiumDevice_gIAlu_s_u24lambda_u240 = (AuthRepositoryImpl) authRepositoryImpl$revokePremiumDevice$1.L$1;
                    deviceId = (String) authRepositoryImpl$revokePremiumDevice$1.L$0;
                    ResultKt.throwOnFailure($result);
                    objRequireToken = $result;
                    AuthRepositoryImpl$revokePremiumDevice$1 authRepositoryImpl$revokePremiumDevice$5 = authRepositoryImpl$revokePremiumDevice$1;
                    authRepositoryImpl$revokePremiumDevice$5.L$0 = SpillingKt.nullOutSpilledVariable(deviceId);
                    authRepositoryImpl$revokePremiumDevice$1.L$1 = SpillingKt.nullOutSpilledVariable($this$revokePremiumDevice_gIAlu_s_u24lambda_u240);
                    authRepositoryImpl$revokePremiumDevice$1.L$2$5f790d9c = authRepositoryImpl;
                    authRepositoryImpl$revokePremiumDevice$1.L$3$5f790d9c = null;
                    authRepositoryImpl$revokePremiumDevice$1.label = 2;
                    objRevokePremiumDevice = kawaiiApiService.revokePremiumDevice((String) objRequireToken, deviceId, authRepositoryImpl$revokePremiumDevice$5);
                    if (objRevokePremiumDevice == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = Result.constructor-impl(toDomainStatus((ApiPremiumSessionDto) objRevokePremiumDevice));
                    return obj;
                case 2:
                    AuthRepositoryImpl authRepositoryImpl3 = authRepositoryImpl$revokePremiumDevice$1.L$2$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    objRevokePremiumDevice = $result;
                    obj = Result.constructor-impl(toDomainStatus((ApiPremiumSessionDto) objRevokePremiumDevice));
                    return obj;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository
    /* JADX INFO: renamed from: getPremiumSession-IoAF18A, reason: not valid java name */
    public final Object mo250getPremiumSessionIoAF18A(Continuation<? super Result<PremiumSessionStatus>> continuation) {
        AuthRepositoryImpl$getPremiumSession$1 authRepositoryImpl$getPremiumSession$1;
        Object obj;
        Object premiumSession;
        KawaiiApiService kawaiiApiService;
        AuthRepositoryImpl authRepositoryImpl;
        AuthRepositoryImpl $this$getPremiumSession_IoAF18A_u24lambda_u240;
        Object objRequireToken;
        if (continuation instanceof AuthRepositoryImpl$getPremiumSession$1) {
            AuthRepositoryImpl$getPremiumSession$1 authRepositoryImpl$getPremiumSession$2 = (AuthRepositoryImpl$getPremiumSession$1) continuation;
            authRepositoryImpl$getPremiumSession$1 = authRepositoryImpl$getPremiumSession$2;
            if ((authRepositoryImpl$getPremiumSession$2.label & Integer.MIN_VALUE) != 0) {
                authRepositoryImpl$getPremiumSession$1.label -= Integer.MIN_VALUE;
            } else {
                authRepositoryImpl$getPremiumSession$1 = new AuthRepositoryImpl$getPremiumSession$1(this, continuation);
            }
        } else {
            authRepositoryImpl$getPremiumSession$1 = new AuthRepositoryImpl$getPremiumSession$1(this, continuation);
        }
        Object $result = authRepositoryImpl$getPremiumSession$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (authRepositoryImpl$getPremiumSession$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Result.Companion companion = Result.Companion;
                    AuthRepositoryImpl authRepositoryImpl2 = this;
                    $this$getPremiumSession_IoAF18A_u24lambda_u240 = authRepositoryImpl2;
                    authRepositoryImpl = authRepositoryImpl2;
                    kawaiiApiService = $this$getPremiumSession_IoAF18A_u24lambda_u240.apiService;
                    AuthRepositoryImpl$getPremiumSession$1 authRepositoryImpl$getPremiumSession$3 = authRepositoryImpl$getPremiumSession$1;
                    authRepositoryImpl$getPremiumSession$3.L$0 = SpillingKt.nullOutSpilledVariable($this$getPremiumSession_IoAF18A_u24lambda_u240);
                    authRepositoryImpl$getPremiumSession$1.L$1$5f790d9c = authRepositoryImpl;
                    authRepositoryImpl$getPremiumSession$1.L$2$5f790d9c = kawaiiApiService;
                    authRepositoryImpl$getPremiumSession$1.label = 1;
                    objRequireToken = $this$getPremiumSession_IoAF18A_u24lambda_u240.requireToken(authRepositoryImpl$getPremiumSession$3);
                    if (objRequireToken == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    AuthRepositoryImpl$getPremiumSession$1 authRepositoryImpl$getPremiumSession$4 = authRepositoryImpl$getPremiumSession$1;
                    authRepositoryImpl$getPremiumSession$4.L$0 = SpillingKt.nullOutSpilledVariable($this$getPremiumSession_IoAF18A_u24lambda_u240);
                    authRepositoryImpl$getPremiumSession$1.L$1$5f790d9c = authRepositoryImpl;
                    authRepositoryImpl$getPremiumSession$1.L$2$5f790d9c = null;
                    authRepositoryImpl$getPremiumSession$1.label = 2;
                    premiumSession = kawaiiApiService.getPremiumSession((String) objRequireToken, authRepositoryImpl$getPremiumSession$4);
                    if (premiumSession == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = Result.constructor-impl(toDomainStatus((ApiPremiumSessionDto) premiumSession));
                    return obj;
                case 1:
                    kawaiiApiService = authRepositoryImpl$getPremiumSession$1.L$2$5f790d9c;
                    authRepositoryImpl = authRepositoryImpl$getPremiumSession$1.L$1$5f790d9c;
                    $this$getPremiumSession_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl) authRepositoryImpl$getPremiumSession$1.L$0;
                    ResultKt.throwOnFailure($result);
                    objRequireToken = $result;
                    AuthRepositoryImpl$getPremiumSession$1 authRepositoryImpl$getPremiumSession$5 = authRepositoryImpl$getPremiumSession$1;
                    authRepositoryImpl$getPremiumSession$5.L$0 = SpillingKt.nullOutSpilledVariable($this$getPremiumSession_IoAF18A_u24lambda_u240);
                    authRepositoryImpl$getPremiumSession$1.L$1$5f790d9c = authRepositoryImpl;
                    authRepositoryImpl$getPremiumSession$1.L$2$5f790d9c = null;
                    authRepositoryImpl$getPremiumSession$1.label = 2;
                    premiumSession = kawaiiApiService.getPremiumSession((String) objRequireToken, authRepositoryImpl$getPremiumSession$5);
                    if (premiumSession == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = Result.constructor-impl(toDomainStatus((ApiPremiumSessionDto) premiumSession));
                    return obj;
                case 2:
                    AuthRepositoryImpl authRepositoryImpl3 = authRepositoryImpl$getPremiumSession$1.L$1$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    premiumSession = $result;
                    obj = Result.constructor-impl(toDomainStatus((ApiPremiumSessionDto) premiumSession));
                    return obj;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:28:0x0134  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository
    /* JADX INFO: renamed from: activatePremiumSession-IoAF18A, reason: not valid java name */
    public final Object mo251activatePremiumSessionIoAF18A(Continuation<? super Result<PremiumSessionStatus>> continuation) {
        AuthRepositoryImpl$activatePremiumSession$1 authRepositoryImpl$activatePremiumSession$1;
        Object obj;
        PremiumSessionStatus premiumSessionStatus;
        Object objMo245renewPremiumEntitlementIoAF18A;
        AuthRepositoryImpl $this$activatePremiumSession_IoAF18A_u24lambda_u240;
        Object objActivatePremiumSession;
        KawaiiApiService kawaiiApiService;
        AuthRepositoryImpl authRepositoryImpl;
        Object objRequireToken;
        if (continuation instanceof AuthRepositoryImpl$activatePremiumSession$1) {
            AuthRepositoryImpl$activatePremiumSession$1 authRepositoryImpl$activatePremiumSession$2 = (AuthRepositoryImpl$activatePremiumSession$1) continuation;
            authRepositoryImpl$activatePremiumSession$1 = authRepositoryImpl$activatePremiumSession$2;
            if ((authRepositoryImpl$activatePremiumSession$2.label & Integer.MIN_VALUE) != 0) {
                authRepositoryImpl$activatePremiumSession$1.label -= Integer.MIN_VALUE;
            } else {
                authRepositoryImpl$activatePremiumSession$1 = new AuthRepositoryImpl$activatePremiumSession$1(this, continuation);
            }
        } else {
            authRepositoryImpl$activatePremiumSession$1 = new AuthRepositoryImpl$activatePremiumSession$1(this, continuation);
        }
        Object $result = authRepositoryImpl$activatePremiumSession$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (authRepositoryImpl$activatePremiumSession$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Result.Companion companion = Result.Companion;
                    AuthRepositoryImpl authRepositoryImpl2 = this;
                    $this$activatePremiumSession_IoAF18A_u24lambda_u240 = authRepositoryImpl2;
                    authRepositoryImpl = authRepositoryImpl2;
                    kawaiiApiService = $this$activatePremiumSession_IoAF18A_u24lambda_u240.apiService;
                    AuthRepositoryImpl$activatePremiumSession$1 authRepositoryImpl$activatePremiumSession$3 = authRepositoryImpl$activatePremiumSession$1;
                    authRepositoryImpl$activatePremiumSession$3.L$0 = $this$activatePremiumSession_IoAF18A_u24lambda_u240;
                    authRepositoryImpl$activatePremiumSession$1.L$1 = authRepositoryImpl;
                    authRepositoryImpl$activatePremiumSession$1.L$2 = kawaiiApiService;
                    authRepositoryImpl$activatePremiumSession$1.label = 1;
                    objRequireToken = $this$activatePremiumSession_IoAF18A_u24lambda_u240.requireToken(authRepositoryImpl$activatePremiumSession$3);
                    if (objRequireToken == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    AuthRepositoryImpl$activatePremiumSession$1 authRepositoryImpl$activatePremiumSession$4 = authRepositoryImpl$activatePremiumSession$1;
                    authRepositoryImpl$activatePremiumSession$4.L$0 = $this$activatePremiumSession_IoAF18A_u24lambda_u240;
                    authRepositoryImpl$activatePremiumSession$1.L$1 = authRepositoryImpl;
                    authRepositoryImpl$activatePremiumSession$1.L$2 = null;
                    authRepositoryImpl$activatePremiumSession$1.label = 2;
                    objActivatePremiumSession = kawaiiApiService.activatePremiumSession((String) objRequireToken, authRepositoryImpl$activatePremiumSession$4);
                    if (objActivatePremiumSession == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    PremiumSessionStatus it = toDomainStatus((ApiPremiumSessionDto) objActivatePremiumSession);
                    premiumSessionStatus = it;
                    AuthRepositoryImpl$activatePremiumSession$1 authRepositoryImpl$activatePremiumSession$5 = authRepositoryImpl$activatePremiumSession$1;
                    authRepositoryImpl$activatePremiumSession$5.L$0 = SpillingKt.nullOutSpilledVariable($this$activatePremiumSession_IoAF18A_u24lambda_u240);
                    authRepositoryImpl$activatePremiumSession$1.L$1 = premiumSessionStatus;
                    authRepositoryImpl$activatePremiumSession$1.L$2 = SpillingKt.nullOutSpilledVariable(it);
                    authRepositoryImpl$activatePremiumSession$1.label = 3;
                    objMo245renewPremiumEntitlementIoAF18A = $this$activatePremiumSession_IoAF18A_u24lambda_u240.mo245renewPremiumEntitlementIoAF18A(authRepositoryImpl$activatePremiumSession$5);
                    if (objMo245renewPremiumEntitlementIoAF18A == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ResultKt.throwOnFailure(objMo245renewPremiumEntitlementIoAF18A);
                    obj = Result.constructor-impl(premiumSessionStatus);
                    return obj;
                case 1:
                    kawaiiApiService = (KawaiiApiService) authRepositoryImpl$activatePremiumSession$1.L$2;
                    authRepositoryImpl = (AuthRepositoryImpl) authRepositoryImpl$activatePremiumSession$1.L$1;
                    $this$activatePremiumSession_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl) authRepositoryImpl$activatePremiumSession$1.L$0;
                    ResultKt.throwOnFailure($result);
                    objRequireToken = $result;
                    AuthRepositoryImpl$activatePremiumSession$1 authRepositoryImpl$activatePremiumSession$6 = authRepositoryImpl$activatePremiumSession$1;
                    authRepositoryImpl$activatePremiumSession$6.L$0 = $this$activatePremiumSession_IoAF18A_u24lambda_u240;
                    authRepositoryImpl$activatePremiumSession$1.L$1 = authRepositoryImpl;
                    authRepositoryImpl$activatePremiumSession$1.L$2 = null;
                    authRepositoryImpl$activatePremiumSession$1.label = 2;
                    objActivatePremiumSession = kawaiiApiService.activatePremiumSession((String) objRequireToken, authRepositoryImpl$activatePremiumSession$6);
                    if (objActivatePremiumSession == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    PremiumSessionStatus it2 = toDomainStatus((ApiPremiumSessionDto) objActivatePremiumSession);
                    premiumSessionStatus = it2;
                    AuthRepositoryImpl$activatePremiumSession$1 authRepositoryImpl$activatePremiumSession$7 = authRepositoryImpl$activatePremiumSession$1;
                    authRepositoryImpl$activatePremiumSession$7.L$0 = SpillingKt.nullOutSpilledVariable($this$activatePremiumSession_IoAF18A_u24lambda_u240);
                    authRepositoryImpl$activatePremiumSession$1.L$1 = premiumSessionStatus;
                    authRepositoryImpl$activatePremiumSession$1.L$2 = SpillingKt.nullOutSpilledVariable(it2);
                    authRepositoryImpl$activatePremiumSession$1.label = 3;
                    objMo245renewPremiumEntitlementIoAF18A = $this$activatePremiumSession_IoAF18A_u24lambda_u240.mo245renewPremiumEntitlementIoAF18A(authRepositoryImpl$activatePremiumSession$7);
                    if (objMo245renewPremiumEntitlementIoAF18A == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ResultKt.throwOnFailure(objMo245renewPremiumEntitlementIoAF18A);
                    obj = Result.constructor-impl(premiumSessionStatus);
                    return obj;
                case 2:
                    $this$activatePremiumSession_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl) authRepositoryImpl$activatePremiumSession$1.L$0;
                    ResultKt.throwOnFailure($result);
                    objActivatePremiumSession = $result;
                    PremiumSessionStatus it3 = toDomainStatus((ApiPremiumSessionDto) objActivatePremiumSession);
                    premiumSessionStatus = it3;
                    AuthRepositoryImpl$activatePremiumSession$1 authRepositoryImpl$activatePremiumSession$8 = authRepositoryImpl$activatePremiumSession$1;
                    authRepositoryImpl$activatePremiumSession$8.L$0 = SpillingKt.nullOutSpilledVariable($this$activatePremiumSession_IoAF18A_u24lambda_u240);
                    authRepositoryImpl$activatePremiumSession$1.L$1 = premiumSessionStatus;
                    authRepositoryImpl$activatePremiumSession$1.L$2 = SpillingKt.nullOutSpilledVariable(it3);
                    authRepositoryImpl$activatePremiumSession$1.label = 3;
                    objMo245renewPremiumEntitlementIoAF18A = $this$activatePremiumSession_IoAF18A_u24lambda_u240.mo245renewPremiumEntitlementIoAF18A(authRepositoryImpl$activatePremiumSession$8);
                    if (objMo245renewPremiumEntitlementIoAF18A == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ResultKt.throwOnFailure(objMo245renewPremiumEntitlementIoAF18A);
                    obj = Result.constructor-impl(premiumSessionStatus);
                    return obj;
                case 3:
                    premiumSessionStatus = (PremiumSessionStatus) authRepositoryImpl$activatePremiumSession$1.L$1;
                    ResultKt.throwOnFailure($result);
                    objMo245renewPremiumEntitlementIoAF18A = ((Result) $result).unbox-impl();
                    ResultKt.throwOnFailure(objMo245renewPremiumEntitlementIoAF18A);
                    obj = Result.constructor-impl(premiumSessionStatus);
                    return obj;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private static PremiumSessionStatus toDomainStatus(ApiPremiumSessionDto $this$toDomainStatus) {
        return new PremiumSessionStatus($this$toDomainStatus.getEligible(), $this$toDomainStatus.getActiveHere(), $this$toDomainStatus.getActiveElsewhere(), $this$toDomainStatus.getDevices(), $this$toDomainStatus.getLimit());
    }

    /* JADX WARN: Code duplicated, block: B:16:0x008f  */
    /* JADX WARN: Code duplicated, block: B:18:0x0093  */
    /* JADX WARN: Code duplicated, block: B:20:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:25:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:30:0x0108  */
    /* JADX WARN: Code duplicated, block: B:32:0x010f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0115  */
    /* JADX WARN: Code duplicated, block: B:36:0x011c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0120  */
    /* JADX WARN: Code duplicated, block: B:42:0x015c  */
    /* JADX WARN: Code duplicated, block: B:49:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:55:0x0206 A[Catch: Throwable -> 0x02c0, TryCatch #0 {Throwable -> 0x02c0, blocks: (B:39:0x0123, B:46:0x0188, B:53:0x01fa, B:55:0x0206, B:57:0x0217, B:58:0x022a, B:64:0x02b6, B:45:0x0181, B:52:0x01f3, B:63:0x02b1), top: B:71:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x027b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository
    public final Object attemptLegacyMigration(Continuation<? super Unit> continuation) {
        C02031 c02031;
        int existingUserId;
        UserDto userDto;
        AuthRepositoryImpl $this$attemptLegacyMigration_u24lambda_u240;
        String legacyToken;
        SessionSnapshot session;
        Object objRestoreLocalFrame;
        Object userData;
        Object objFirst;
        Object objCaptureSession;
        Object objEnsureTokenLoaded;
        User user;
        User user2;
        C02031 c02032;
        String localAvatar;
        String str;
        int iIntValue;
        Integer intOrNull;
        if (continuation instanceof C02031) {
            C02031 c02033 = (C02031) continuation;
            c02031 = c02033;
            if ((c02033.label & Integer.MIN_VALUE) != 0) {
                c02031.label -= Integer.MIN_VALUE;
            } else {
                c02031 = new C02031(continuation);
            }
        } else {
            c02031 = new C02031(continuation);
        }
        Object $result = c02031.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c02031.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    C02031 c02034 = c02031;
                    c02034.label = 1;
                    objEnsureTokenLoaded = ensureTokenLoaded(c02034);
                    if (objEnsureTokenLoaded == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (objEnsureTokenLoaded == null) {
                        return Unit.INSTANCE;
                    }
                    C02031 c02035 = c02031;
                    c02035.label = 2;
                    objCaptureSession = captureSession(c02035);
                    if (objCaptureSession == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    SessionSnapshot sessionSnapshot = (SessionSnapshot) objCaptureSession;
                    session = sessionSnapshot;
                    legacyToken = sessionSnapshot.getToken();
                    Flow data = this.dataStore.getData();
                    C02031 c02036 = c02031;
                    c02036.L$0 = session;
                    c02031.L$1 = legacyToken;
                    c02031.label = 3;
                    objFirst = FlowKt.first(data, c02036);
                    if (objFirst == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = (String) ((Preferences) objFirst).get(KEY_USER_ID);
                    if (str != null) {
                        intOrNull = StringsKt.toIntOrNull(str);
                        if (intOrNull != null) {
                            iIntValue = intOrNull.intValue();
                        } else {
                            iIntValue = 0;
                        }
                    } else {
                        iIntValue = 0;
                    }
                    existingUserId = iIntValue;
                    if (iIntValue > 0) {
                        return Unit.INSTANCE;
                    }
                    Result.Companion companion = Result.Companion;
                    AuthRepositoryImpl authRepositoryImpl = this;
                    $this$attemptLegacyMigration_u24lambda_u240 = authRepositoryImpl;
                    C02031 c02037 = c02031;
                    c02037.L$0 = session;
                    c02031.L$1 = legacyToken;
                    c02031.L$2 = $this$attemptLegacyMigration_u24lambda_u240;
                    c02031.I$0 = existingUserId;
                    c02031.label = 4;
                    userData = authRepositoryImpl.apiService.getUserData(legacyToken, c02037);
                    if (userData == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    userDto = (UserDto) userData;
                    User domain = DtoMappersKt.toDomain(userDto);
                    C02031 c02038 = c02031;
                    c02038.L$0 = session;
                    c02031.L$1 = legacyToken;
                    c02031.L$2 = $this$attemptLegacyMigration_u24lambda_u240;
                    c02031.L$3 = userDto;
                    c02031.I$0 = existingUserId;
                    c02031.label = 5;
                    objRestoreLocalFrame = $this$attemptLegacyMigration_u24lambda_u240.restoreLocalFrame(domain, c02038);
                    if (objRestoreLocalFrame == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    user = (User) objRestoreLocalFrame;
                    user2 = user;
                    if (user.isPremium() == 0 && (localAvatar = AvatarStorage.INSTANCE.getAvatarPath(user2.getId())) != null) {
                        user2 = User.copy$default$5a04726d(user2, 0, null, null, localAvatar, 0, 0, null, null, 247);
                    }
                    c02032 = c02031;
                    c02032.L$0 = SpillingKt.nullOutSpilledVariable(session);
                    c02031.L$1 = SpillingKt.nullOutSpilledVariable(legacyToken);
                    c02031.L$2 = SpillingKt.nullOutSpilledVariable($this$attemptLegacyMigration_u24lambda_u240);
                    c02031.L$3 = SpillingKt.nullOutSpilledVariable(userDto);
                    c02031.L$4 = SpillingKt.nullOutSpilledVariable(user2);
                    c02031.I$0 = existingUserId;
                    c02031.label = 6;
                    if ($this$attemptLegacyMigration_u24lambda_u240.saveAuth(legacyToken, user2, userDto.getPremiumEntitlement(), session, c02032) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Result.constructor-impl(Unit.INSTANCE);
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objEnsureTokenLoaded = $result;
                    if (objEnsureTokenLoaded == null) {
                        return Unit.INSTANCE;
                    }
                    C02031 c02039 = c02031;
                    c02039.label = 2;
                    objCaptureSession = captureSession(c02039);
                    if (objCaptureSession == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    SessionSnapshot sessionSnapshot2 = (SessionSnapshot) objCaptureSession;
                    session = sessionSnapshot2;
                    legacyToken = sessionSnapshot2.getToken();
                    Flow data2 = this.dataStore.getData();
                    C02031 c020310 = c02031;
                    c020310.L$0 = session;
                    c02031.L$1 = legacyToken;
                    c02031.label = 3;
                    objFirst = FlowKt.first(data2, c020310);
                    if (objFirst == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = (String) ((Preferences) objFirst).get(KEY_USER_ID);
                    if (str != null) {
                        intOrNull = StringsKt.toIntOrNull(str);
                        if (intOrNull != null) {
                            iIntValue = intOrNull.intValue();
                        } else {
                            iIntValue = 0;
                        }
                    } else {
                        iIntValue = 0;
                    }
                    existingUserId = iIntValue;
                    if (iIntValue > 0) {
                        return Unit.INSTANCE;
                    }
                    Result.Companion companion2 = Result.Companion;
                    AuthRepositoryImpl authRepositoryImpl2 = this;
                    $this$attemptLegacyMigration_u24lambda_u240 = authRepositoryImpl2;
                    C02031 c020311 = c02031;
                    c020311.L$0 = session;
                    c02031.L$1 = legacyToken;
                    c02031.L$2 = $this$attemptLegacyMigration_u24lambda_u240;
                    c02031.I$0 = existingUserId;
                    c02031.label = 4;
                    userData = authRepositoryImpl2.apiService.getUserData(legacyToken, c020311);
                    if (userData == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    userDto = (UserDto) userData;
                    User domain2 = DtoMappersKt.toDomain(userDto);
                    C02031 c020312 = c02031;
                    c020312.L$0 = session;
                    c02031.L$1 = legacyToken;
                    c02031.L$2 = $this$attemptLegacyMigration_u24lambda_u240;
                    c02031.L$3 = userDto;
                    c02031.I$0 = existingUserId;
                    c02031.label = 5;
                    objRestoreLocalFrame = $this$attemptLegacyMigration_u24lambda_u240.restoreLocalFrame(domain2, c020312);
                    if (objRestoreLocalFrame == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    user = (User) objRestoreLocalFrame;
                    user2 = user;
                    if (user.isPremium() == 0) {
                        user2 = User.copy$default$5a04726d(user2, 0, null, null, localAvatar, 0, 0, null, null, 247);
                    }
                    c02032 = c02031;
                    c02032.L$0 = SpillingKt.nullOutSpilledVariable(session);
                    c02031.L$1 = SpillingKt.nullOutSpilledVariable(legacyToken);
                    c02031.L$2 = SpillingKt.nullOutSpilledVariable($this$attemptLegacyMigration_u24lambda_u240);
                    c02031.L$3 = SpillingKt.nullOutSpilledVariable(userDto);
                    c02031.L$4 = SpillingKt.nullOutSpilledVariable(user2);
                    c02031.I$0 = existingUserId;
                    c02031.label = 6;
                    if ($this$attemptLegacyMigration_u24lambda_u240.saveAuth(legacyToken, user2, userDto.getPremiumEntitlement(), session, c02032) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Result.constructor-impl(Unit.INSTANCE);
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    objCaptureSession = $result;
                    SessionSnapshot sessionSnapshot3 = (SessionSnapshot) objCaptureSession;
                    session = sessionSnapshot3;
                    legacyToken = sessionSnapshot3.getToken();
                    Flow data3 = this.dataStore.getData();
                    C02031 c020313 = c02031;
                    c020313.L$0 = session;
                    c02031.L$1 = legacyToken;
                    c02031.label = 3;
                    objFirst = FlowKt.first(data3, c020313);
                    if (objFirst == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = (String) ((Preferences) objFirst).get(KEY_USER_ID);
                    if (str != null) {
                        intOrNull = StringsKt.toIntOrNull(str);
                        if (intOrNull != null) {
                            iIntValue = intOrNull.intValue();
                        } else {
                            iIntValue = 0;
                        }
                    } else {
                        iIntValue = 0;
                    }
                    existingUserId = iIntValue;
                    if (iIntValue > 0) {
                        return Unit.INSTANCE;
                    }
                    Result.Companion companion3 = Result.Companion;
                    AuthRepositoryImpl authRepositoryImpl3 = this;
                    $this$attemptLegacyMigration_u24lambda_u240 = authRepositoryImpl3;
                    C02031 c020314 = c02031;
                    c020314.L$0 = session;
                    c02031.L$1 = legacyToken;
                    c02031.L$2 = $this$attemptLegacyMigration_u24lambda_u240;
                    c02031.I$0 = existingUserId;
                    c02031.label = 4;
                    userData = authRepositoryImpl3.apiService.getUserData(legacyToken, c020314);
                    if (userData == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    userDto = (UserDto) userData;
                    User domain3 = DtoMappersKt.toDomain(userDto);
                    C02031 c020315 = c02031;
                    c020315.L$0 = session;
                    c02031.L$1 = legacyToken;
                    c02031.L$2 = $this$attemptLegacyMigration_u24lambda_u240;
                    c02031.L$3 = userDto;
                    c02031.I$0 = existingUserId;
                    c02031.label = 5;
                    objRestoreLocalFrame = $this$attemptLegacyMigration_u24lambda_u240.restoreLocalFrame(domain3, c020315);
                    if (objRestoreLocalFrame == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    user = (User) objRestoreLocalFrame;
                    user2 = user;
                    if (user.isPremium() == 0) {
                        user2 = User.copy$default$5a04726d(user2, 0, null, null, localAvatar, 0, 0, null, null, 247);
                    }
                    c02032 = c02031;
                    c02032.L$0 = SpillingKt.nullOutSpilledVariable(session);
                    c02031.L$1 = SpillingKt.nullOutSpilledVariable(legacyToken);
                    c02031.L$2 = SpillingKt.nullOutSpilledVariable($this$attemptLegacyMigration_u24lambda_u240);
                    c02031.L$3 = SpillingKt.nullOutSpilledVariable(userDto);
                    c02031.L$4 = SpillingKt.nullOutSpilledVariable(user2);
                    c02031.I$0 = existingUserId;
                    c02031.label = 6;
                    if ($this$attemptLegacyMigration_u24lambda_u240.saveAuth(legacyToken, user2, userDto.getPremiumEntitlement(), session, c02032) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Result.constructor-impl(Unit.INSTANCE);
                    return Unit.INSTANCE;
                case 3:
                    legacyToken = (String) c02031.L$1;
                    session = (SessionSnapshot) c02031.L$0;
                    ResultKt.throwOnFailure($result);
                    objFirst = $result;
                    str = (String) ((Preferences) objFirst).get(KEY_USER_ID);
                    if (str != null) {
                        intOrNull = StringsKt.toIntOrNull(str);
                        if (intOrNull != null) {
                            iIntValue = intOrNull.intValue();
                        } else {
                            iIntValue = 0;
                        }
                    } else {
                        iIntValue = 0;
                    }
                    existingUserId = iIntValue;
                    if (iIntValue > 0) {
                        return Unit.INSTANCE;
                    }
                    Result.Companion companion4 = Result.Companion;
                    AuthRepositoryImpl authRepositoryImpl4 = this;
                    $this$attemptLegacyMigration_u24lambda_u240 = authRepositoryImpl4;
                    C02031 c020316 = c02031;
                    c020316.L$0 = session;
                    c02031.L$1 = legacyToken;
                    c02031.L$2 = $this$attemptLegacyMigration_u24lambda_u240;
                    c02031.I$0 = existingUserId;
                    c02031.label = 4;
                    userData = authRepositoryImpl4.apiService.getUserData(legacyToken, c020316);
                    if (userData == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    userDto = (UserDto) userData;
                    User domain4 = DtoMappersKt.toDomain(userDto);
                    C02031 c020317 = c02031;
                    c020317.L$0 = session;
                    c02031.L$1 = legacyToken;
                    c02031.L$2 = $this$attemptLegacyMigration_u24lambda_u240;
                    c02031.L$3 = userDto;
                    c02031.I$0 = existingUserId;
                    c02031.label = 5;
                    objRestoreLocalFrame = $this$attemptLegacyMigration_u24lambda_u240.restoreLocalFrame(domain4, c020317);
                    if (objRestoreLocalFrame == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    user = (User) objRestoreLocalFrame;
                    user2 = user;
                    if (user.isPremium() == 0) {
                        user2 = User.copy$default$5a04726d(user2, 0, null, null, localAvatar, 0, 0, null, null, 247);
                    }
                    c02032 = c02031;
                    c02032.L$0 = SpillingKt.nullOutSpilledVariable(session);
                    c02031.L$1 = SpillingKt.nullOutSpilledVariable(legacyToken);
                    c02031.L$2 = SpillingKt.nullOutSpilledVariable($this$attemptLegacyMigration_u24lambda_u240);
                    c02031.L$3 = SpillingKt.nullOutSpilledVariable(userDto);
                    c02031.L$4 = SpillingKt.nullOutSpilledVariable(user2);
                    c02031.I$0 = existingUserId;
                    c02031.label = 6;
                    if ($this$attemptLegacyMigration_u24lambda_u240.saveAuth(legacyToken, user2, userDto.getPremiumEntitlement(), session, c02032) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Result.constructor-impl(Unit.INSTANCE);
                    return Unit.INSTANCE;
                case 4:
                    existingUserId = c02031.I$0;
                    $this$attemptLegacyMigration_u24lambda_u240 = (AuthRepositoryImpl) c02031.L$2;
                    legacyToken = (String) c02031.L$1;
                    session = (SessionSnapshot) c02031.L$0;
                    ResultKt.throwOnFailure($result);
                    userData = $result;
                    userDto = (UserDto) userData;
                    User domain5 = DtoMappersKt.toDomain(userDto);
                    C02031 c020318 = c02031;
                    c020318.L$0 = session;
                    c02031.L$1 = legacyToken;
                    c02031.L$2 = $this$attemptLegacyMigration_u24lambda_u240;
                    c02031.L$3 = userDto;
                    c02031.I$0 = existingUserId;
                    c02031.label = 5;
                    objRestoreLocalFrame = $this$attemptLegacyMigration_u24lambda_u240.restoreLocalFrame(domain5, c020318);
                    if (objRestoreLocalFrame == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    user = (User) objRestoreLocalFrame;
                    user2 = user;
                    if (user.isPremium() == 0) {
                        user2 = User.copy$default$5a04726d(user2, 0, null, null, localAvatar, 0, 0, null, null, 247);
                    }
                    c02032 = c02031;
                    c02032.L$0 = SpillingKt.nullOutSpilledVariable(session);
                    c02031.L$1 = SpillingKt.nullOutSpilledVariable(legacyToken);
                    c02031.L$2 = SpillingKt.nullOutSpilledVariable($this$attemptLegacyMigration_u24lambda_u240);
                    c02031.L$3 = SpillingKt.nullOutSpilledVariable(userDto);
                    c02031.L$4 = SpillingKt.nullOutSpilledVariable(user2);
                    c02031.I$0 = existingUserId;
                    c02031.label = 6;
                    if ($this$attemptLegacyMigration_u24lambda_u240.saveAuth(legacyToken, user2, userDto.getPremiumEntitlement(), session, c02032) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Result.constructor-impl(Unit.INSTANCE);
                    return Unit.INSTANCE;
                case 5:
                    existingUserId = c02031.I$0;
                    userDto = (UserDto) c02031.L$3;
                    $this$attemptLegacyMigration_u24lambda_u240 = (AuthRepositoryImpl) c02031.L$2;
                    legacyToken = (String) c02031.L$1;
                    session = (SessionSnapshot) c02031.L$0;
                    ResultKt.throwOnFailure($result);
                    objRestoreLocalFrame = $result;
                    user = (User) objRestoreLocalFrame;
                    user2 = user;
                    if (user.isPremium() == 0) {
                        user2 = User.copy$default$5a04726d(user2, 0, null, null, localAvatar, 0, 0, null, null, 247);
                    }
                    c02032 = c02031;
                    c02032.L$0 = SpillingKt.nullOutSpilledVariable(session);
                    c02031.L$1 = SpillingKt.nullOutSpilledVariable(legacyToken);
                    c02031.L$2 = SpillingKt.nullOutSpilledVariable($this$attemptLegacyMigration_u24lambda_u240);
                    c02031.L$3 = SpillingKt.nullOutSpilledVariable(userDto);
                    c02031.L$4 = SpillingKt.nullOutSpilledVariable(user2);
                    c02031.I$0 = existingUserId;
                    c02031.label = 6;
                    if ($this$attemptLegacyMigration_u24lambda_u240.saveAuth(legacyToken, user2, userDto.getPremiumEntitlement(), session, c02032) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Result.constructor-impl(Unit.INSTANCE);
                    return Unit.INSTANCE;
                case 6:
                    int i = c02031.I$0;
                    ResultKt.throwOnFailure($result);
                    Result.constructor-impl(Unit.INSTANCE);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            Result.Companion companion5 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0099  */
    /* JADX WARN: Code duplicated, block: B:22:0x00ba A[Catch: all -> 0x0133, TryCatch #0 {all -> 0x0133, blocks: (B:20:0x00a9, B:22:0x00ba, B:23:0x00c6, B:24:0x00c7, B:31:0x0107, B:30:0x0102), top: B:40:0x0041 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x00c7 A[Catch: all -> 0x0133, TRY_LEAVE, TryCatch #0 {all -> 0x0133, blocks: (B:20:0x00a9, B:22:0x00ba, B:23:0x00c6, B:24:0x00c7, B:31:0x0107, B:30:0x0102), top: B:40:0x0041 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object captureSession(Continuation<? super SessionSnapshot> continuation) {
        C02041 c02041;
        String str;
        Mutex $this$withLock_u24default$iv;
        Object objFirst;
        String str2;
        Mutex mutex;
        C02041 c02042;
        if (continuation instanceof C02041) {
            C02041 c02043 = (C02041) continuation;
            c02041 = c02043;
            if ((c02043.label & Integer.MIN_VALUE) != 0) {
                c02041.label -= Integer.MIN_VALUE;
            } else {
                c02041 = new C02041(continuation);
            }
        } else {
            c02041 = new C02041(continuation);
        }
        Object $result = c02041.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c02041.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    C02041 c02044 = c02041;
                    c02044.label = 1;
                    if (ensureTokenLoaded(c02044) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutex = this.tokenLoadMutex;
                    $this$withLock_u24default$iv = mutex;
                    c02042 = c02041;
                    c02042.L$0$5f790d9c = $this$withLock_u24default$iv;
                    c02041.label = 2;
                    if (mutex.lock((Object) null, c02042) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str2 = (String) this.tokenState.getValue();
                    if (str2 == null) {
                        throw new IllegalStateException("No auth token".toString());
                    }
                    str = str2;
                    Flow data = this.dataStore.getData();
                    C02041 c02045 = c02041;
                    c02045.L$0$5f790d9c = $this$withLock_u24default$iv;
                    c02041.L$1 = str;
                    c02041.label = 3;
                    objFirst = FlowKt.first(data, c02045);
                    if (objFirst == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    SessionSnapshot sessionSnapshot = new SessionSnapshot(str, (String) ((Preferences) objFirst).get(KEY_USER_ID), this.sessionGeneration);
                    $this$withLock_u24default$iv.unlock((Object) null);
                    return sessionSnapshot;
                case 1:
                    ResultKt.throwOnFailure($result);
                    mutex = this.tokenLoadMutex;
                    $this$withLock_u24default$iv = mutex;
                    c02042 = c02041;
                    c02042.L$0$5f790d9c = $this$withLock_u24default$iv;
                    c02041.label = 2;
                    if (mutex.lock((Object) null, c02042) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str2 = (String) this.tokenState.getValue();
                    if (str2 == null) {
                        throw new IllegalStateException("No auth token".toString());
                    }
                    str = str2;
                    Flow data2 = this.dataStore.getData();
                    C02041 c02046 = c02041;
                    c02046.L$0$5f790d9c = $this$withLock_u24default$iv;
                    c02041.L$1 = str;
                    c02041.label = 3;
                    objFirst = FlowKt.first(data2, c02046);
                    if (objFirst == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    SessionSnapshot sessionSnapshot2 = new SessionSnapshot(str, (String) ((Preferences) objFirst).get(KEY_USER_ID), this.sessionGeneration);
                    $this$withLock_u24default$iv.unlock((Object) null);
                    return sessionSnapshot2;
                case 2:
                    $this$withLock_u24default$iv = c02041.L$0$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    str2 = (String) this.tokenState.getValue();
                    if (str2 == null) {
                        throw new IllegalStateException("No auth token".toString());
                    }
                    str = str2;
                    Flow data3 = this.dataStore.getData();
                    C02041 c02047 = c02041;
                    c02047.L$0$5f790d9c = $this$withLock_u24default$iv;
                    c02041.L$1 = str;
                    c02041.label = 3;
                    objFirst = FlowKt.first(data3, c02047);
                    if (objFirst == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    SessionSnapshot sessionSnapshot3 = new SessionSnapshot(str, (String) ((Preferences) objFirst).get(KEY_USER_ID), this.sessionGeneration);
                    $this$withLock_u24default$iv.unlock((Object) null);
                    return sessionSnapshot3;
                case 3:
                    str = (String) c02041.L$1;
                    $this$withLock_u24default$iv = c02041.L$0$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    objFirst = $result;
                    SessionSnapshot sessionSnapshot4 = new SessionSnapshot(str, (String) ((Preferences) objFirst).get(KEY_USER_ID), this.sessionGeneration);
                    $this$withLock_u24default$iv.unlock((Object) null);
                    return sessionSnapshot4;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            continuation.unlock((Object) null);
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$closeRejectedSession$2, reason: invalid class name */
    /* JADX INFO: compiled from: AuthRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$closeRejectedSession$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "AuthRepositoryImpl.kt", l = {496, 497}, nl = {497, 498}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$closeRejectedSession$2", v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ SessionSnapshot $session;
        private /* synthetic */ Throwable $error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(SessionSnapshot $session, Throwable $error, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$session = $session;
            this.$error = $error;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return AuthRepositoryImpl.this.new AnonymousClass2(this.$session, this.$error, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0063  */
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (AuthRepositoryImpl.this.clearAuth(this.$session, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.label = 2;
                    if (AuthRepositoryImpl.this.sessionExpirations.emit(this.$error, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    this.label = 2;
                    if (AuthRepositoryImpl.this.sessionExpirations.emit(this.$error, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object closeRejectedSession(SessionSnapshot session, Throwable error, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass2(session, error, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    private final Object checkSession(SessionSnapshot session, Continuation<? super Unit> continuation) {
        C02051 c02051;
        Object objFirst;
        if (continuation instanceof C02051) {
            C02051 c02052 = (C02051) continuation;
            c02051 = c02052;
            if ((c02052.label & Integer.MIN_VALUE) != 0) {
                c02051.label -= Integer.MIN_VALUE;
            } else {
                c02051 = new C02051(continuation);
            }
        } else {
            c02051 = new C02051(continuation);
        }
        Object $result = c02051.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c02051.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (Intrinsics.areEqual(this.tokenState.getValue(), session.getToken()) && this.sessionGeneration == session.getGeneration()) {
                    Flow data = this.dataStore.getData();
                    C02051 c02053 = c02051;
                    c02053.L$0$5f790d9c = session;
                    c02051.label = 1;
                    objFirst = FlowKt.first(data, c02053);
                    if (objFirst == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (Intrinsics.areEqual(((Preferences) objFirst).get(KEY_USER_ID), session.getUserId())) {
                        return Unit.INSTANCE;
                    }
                }
                throw new CancellationException("The account changed while the request was pending");
            case 1:
                session = c02051.L$0$5f790d9c;
                ResultKt.throwOnFailure($result);
                objFirst = $result;
                if (Intrinsics.areEqual(((Preferences) objFirst).get(KEY_USER_ID), session.getUserId())) {
                    return Unit.INSTANCE;
                }
                throw new CancellationException("The account changed while the request was pending");
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:26:0x0114  */
    /* JADX WARN: Code duplicated, block: B:28:0x013f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0175  */
    /* JADX WARN: Code duplicated, block: B:36:0x018b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0193  */
    /* JADX WARN: Code duplicated, block: B:41:0x019b  */
    /* JADX WARN: Code duplicated, block: B:44:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    private final Object mapAndSavePointsStatus(PointsResponseDto response, SessionSnapshot session, Continuation<? super PointsStatus> continuation) {
        C02121 c02121;
        User user;
        Object objFirst;
        Object objRestoreLocalFrame;
        AuthRepositoryImpl authRepositoryImpl;
        Object objCurrentUserWithBalance;
        AuthRepositoryImpl authRepositoryImpl2;
        User domain;
        String avatarPath;
        String localAvatar;
        String str;
        boolean z;
        User user2;
        if (continuation instanceof C02121) {
            C02121 c02122 = (C02121) continuation;
            c02121 = c02122;
            if ((c02122.label & Integer.MIN_VALUE) != 0) {
                c02121.label -= Integer.MIN_VALUE;
            } else {
                c02121 = new C02121(continuation);
            }
        } else {
            c02121 = new C02121(continuation);
        }
        Object $result = c02121.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c02121.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                authRepositoryImpl2 = this;
                UserDto user3 = response.getUser();
                if (user3 != null) {
                    domain = DtoMappersKt.toDomain(user3);
                } else {
                    authRepositoryImpl = authRepositoryImpl2;
                    int balance = response.getBalance();
                    C02121 c02123 = c02121;
                    c02123.L$0$5f790d9c = response;
                    c02121.L$1 = session;
                    c02121.L$2 = authRepositoryImpl;
                    c02121.label = 1;
                    objCurrentUserWithBalance = currentUserWithBalance(balance, c02123);
                    if (objCurrentUserWithBalance == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Object obj = objCurrentUserWithBalance;
                    authRepositoryImpl2 = authRepositoryImpl;
                    domain = (User) obj;
                }
                C02121 c02124 = c02121;
                c02124.L$0$5f790d9c = response;
                c02121.L$1 = session;
                c02121.L$2 = null;
                c02121.label = 2;
                objRestoreLocalFrame = authRepositoryImpl2.restoreLocalFrame(domain, c02124);
                if (objRestoreLocalFrame == coroutine_suspended) {
                    return coroutine_suspended;
                }
                user2 = (User) objRestoreLocalFrame;
                user = user2;
                if (user2.isPremium() == 0) {
                    Flow data = this.dataStore.getData();
                    C02121 c02125 = c02121;
                    c02125.L$0$5f790d9c = response;
                    c02121.L$1 = session;
                    c02121.L$2 = user;
                    c02121.label = 3;
                    objFirst = FlowKt.first(data, c02125);
                    if (objFirst == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    avatarPath = (String) ((Preferences) objFirst).get(KEY_USER_AVATAR);
                    if (avatarPath == null) {
                        avatarPath = AvatarStorage.INSTANCE.getAvatarPath(user.getId());
                    }
                    localAvatar = avatarPath;
                    str = avatarPath;
                    if (str != null || StringsKt.isBlank(str)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        user = User.copy$default$5a04726d(user, 0, null, null, localAvatar, 0, 0, null, null, 247);
                    }
                }
                c02121.L$0$5f790d9c = response;
                c02121.L$1 = SpillingKt.nullOutSpilledVariable(session);
                c02121.L$2 = user;
                c02121.label = 4;
                if (saveUser$default$2171806a$16479506(this, user, session, null, false, c02121, 12) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return new PointsStatus(user, RangesKt.coerceAtLeast(response.getCooldownSeconds(), 0), RangesKt.coerceAtLeast(response.getDailyLimit(), 0), RangesKt.coerceAtLeast(response.getEarnedToday(), 0), RangesKt.coerceAtLeast(response.getLeftToday(), 0), RangesKt.coerceAtLeast(response.getConsecutiveAds(), 0), RangesKt.coerceAtLeast(response.getMaxConsecutiveAds(), 1));
            case 1:
                authRepositoryImpl = (AuthRepositoryImpl) c02121.L$2;
                session = (SessionSnapshot) c02121.L$1;
                response = c02121.L$0$5f790d9c;
                ResultKt.throwOnFailure($result);
                objCurrentUserWithBalance = $result;
                Object obj2 = objCurrentUserWithBalance;
                authRepositoryImpl2 = authRepositoryImpl;
                domain = (User) obj2;
                C02121 c02126 = c02121;
                c02126.L$0$5f790d9c = response;
                c02121.L$1 = session;
                c02121.L$2 = null;
                c02121.label = 2;
                objRestoreLocalFrame = authRepositoryImpl2.restoreLocalFrame(domain, c02126);
                if (objRestoreLocalFrame == coroutine_suspended) {
                    return coroutine_suspended;
                }
                user2 = (User) objRestoreLocalFrame;
                user = user2;
                if (user2.isPremium() == 0) {
                    Flow data2 = this.dataStore.getData();
                    C02121 c02127 = c02121;
                    c02127.L$0$5f790d9c = response;
                    c02121.L$1 = session;
                    c02121.L$2 = user;
                    c02121.label = 3;
                    objFirst = FlowKt.first(data2, c02127);
                    if (objFirst == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    avatarPath = (String) ((Preferences) objFirst).get(KEY_USER_AVATAR);
                    if (avatarPath == null) {
                        avatarPath = AvatarStorage.INSTANCE.getAvatarPath(user.getId());
                    }
                    localAvatar = avatarPath;
                    str = avatarPath;
                    if (str != null) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        user = User.copy$default$5a04726d(user, 0, null, null, localAvatar, 0, 0, null, null, 247);
                    }
                }
                c02121.L$0$5f790d9c = response;
                c02121.L$1 = SpillingKt.nullOutSpilledVariable(session);
                c02121.L$2 = user;
                c02121.label = 4;
                if (saveUser$default$2171806a$16479506(this, user, session, null, false, c02121, 12) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return new PointsStatus(user, RangesKt.coerceAtLeast(response.getCooldownSeconds(), 0), RangesKt.coerceAtLeast(response.getDailyLimit(), 0), RangesKt.coerceAtLeast(response.getEarnedToday(), 0), RangesKt.coerceAtLeast(response.getLeftToday(), 0), RangesKt.coerceAtLeast(response.getConsecutiveAds(), 0), RangesKt.coerceAtLeast(response.getMaxConsecutiveAds(), 1));
            case 2:
                session = (SessionSnapshot) c02121.L$1;
                response = c02121.L$0$5f790d9c;
                ResultKt.throwOnFailure($result);
                objRestoreLocalFrame = $result;
                user2 = (User) objRestoreLocalFrame;
                user = user2;
                if (user2.isPremium() == 0) {
                    Flow data3 = this.dataStore.getData();
                    C02121 c02128 = c02121;
                    c02128.L$0$5f790d9c = response;
                    c02121.L$1 = session;
                    c02121.L$2 = user;
                    c02121.label = 3;
                    objFirst = FlowKt.first(data3, c02128);
                    if (objFirst == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    avatarPath = (String) ((Preferences) objFirst).get(KEY_USER_AVATAR);
                    if (avatarPath == null) {
                        avatarPath = AvatarStorage.INSTANCE.getAvatarPath(user.getId());
                    }
                    localAvatar = avatarPath;
                    str = avatarPath;
                    if (str != null) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        user = User.copy$default$5a04726d(user, 0, null, null, localAvatar, 0, 0, null, null, 247);
                    }
                }
                c02121.L$0$5f790d9c = response;
                c02121.L$1 = SpillingKt.nullOutSpilledVariable(session);
                c02121.L$2 = user;
                c02121.label = 4;
                if (saveUser$default$2171806a$16479506(this, user, session, null, false, c02121, 12) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return new PointsStatus(user, RangesKt.coerceAtLeast(response.getCooldownSeconds(), 0), RangesKt.coerceAtLeast(response.getDailyLimit(), 0), RangesKt.coerceAtLeast(response.getEarnedToday(), 0), RangesKt.coerceAtLeast(response.getLeftToday(), 0), RangesKt.coerceAtLeast(response.getConsecutiveAds(), 0), RangesKt.coerceAtLeast(response.getMaxConsecutiveAds(), 1));
            case 3:
                user = (User) c02121.L$2;
                session = (SessionSnapshot) c02121.L$1;
                response = c02121.L$0$5f790d9c;
                ResultKt.throwOnFailure($result);
                objFirst = $result;
                avatarPath = (String) ((Preferences) objFirst).get(KEY_USER_AVATAR);
                if (avatarPath == null) {
                    avatarPath = AvatarStorage.INSTANCE.getAvatarPath(user.getId());
                }
                localAvatar = avatarPath;
                str = avatarPath;
                if (str != null) {
                    z = true;
                } else {
                    z = true;
                }
                if (!z) {
                    user = User.copy$default$5a04726d(user, 0, null, null, localAvatar, 0, 0, null, null, 247);
                }
                c02121.L$0$5f790d9c = response;
                c02121.L$1 = SpillingKt.nullOutSpilledVariable(session);
                c02121.L$2 = user;
                c02121.label = 4;
                if (saveUser$default$2171806a$16479506(this, user, session, null, false, c02121, 12) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return new PointsStatus(user, RangesKt.coerceAtLeast(response.getCooldownSeconds(), 0), RangesKt.coerceAtLeast(response.getDailyLimit(), 0), RangesKt.coerceAtLeast(response.getEarnedToday(), 0), RangesKt.coerceAtLeast(response.getLeftToday(), 0), RangesKt.coerceAtLeast(response.getConsecutiveAds(), 0), RangesKt.coerceAtLeast(response.getMaxConsecutiveAds(), 1));
            case 4:
                user = (User) c02121.L$2;
                response = c02121.L$0$5f790d9c;
                ResultKt.throwOnFailure($result);
                return new PointsStatus(user, RangesKt.coerceAtLeast(response.getCooldownSeconds(), 0), RangesKt.coerceAtLeast(response.getDailyLimit(), 0), RangesKt.coerceAtLeast(response.getEarnedToday(), 0), RangesKt.coerceAtLeast(response.getLeftToday(), 0), RangesKt.coerceAtLeast(response.getConsecutiveAds(), 0), RangesKt.coerceAtLeast(response.getMaxConsecutiveAds(), 1));
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    private final Object currentUserWithBalance(int balance, Continuation<? super User> continuation) {
        C02071 c02071;
        Object objFirst;
        int iIntValue;
        if (continuation instanceof C02071) {
            C02071 c02072 = (C02071) continuation;
            c02071 = c02072;
            if ((c02072.label & Integer.MIN_VALUE) != 0) {
                c02071.label -= Integer.MIN_VALUE;
            } else {
                c02071 = new C02071(continuation);
            }
        } else {
            c02071 = new C02071(continuation);
        }
        Object $result = c02071.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c02071.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Flow data = this.dataStore.getData();
                C02071 c02073 = c02071;
                c02073.I$0 = balance;
                c02071.label = 1;
                objFirst = FlowKt.first(data, c02073);
                if (objFirst == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                balance = c02071.I$0;
                ResultKt.throwOnFailure($result);
                objFirst = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Preferences prefs = (Preferences) objFirst;
        String str = (String) prefs.get(KEY_USER_ID);
        if (str != null) {
            Integer intOrNull = StringsKt.toIntOrNull(str);
            if (intOrNull != null) {
                int id = intOrNull.intValue();
                String str2 = (String) prefs.get(KEY_USER_NAME);
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = (String) prefs.get(KEY_USER_EMAIL);
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = (String) prefs.get(KEY_USER_AVATAR);
                String str5 = (String) prefs.get(KEY_USER_PREMIUM);
                if (str5 != null) {
                    Integer intOrNull2 = StringsKt.toIntOrNull(str5);
                    if (intOrNull2 != null) {
                        iIntValue = intOrNull2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                } else {
                    iIntValue = 0;
                }
                return new User(id, str2, str3, str4, iIntValue, RangesKt.coerceAtLeast(balance, 0), (String) prefs.get(KEY_USER_LAST_AD_AT), readAppearance(prefs));
            }
        }
        throw new IllegalStateException("No authenticated user");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0104  */
    /* JADX WARN: Code duplicated, block: B:22:0x0140 A[Catch: all -> 0x033b, TRY_LEAVE, TryCatch #0 {all -> 0x033b, blocks: (B:22:0x0140, B:28:0x01ac, B:34:0x021c, B:40:0x028a, B:46:0x0309, B:27:0x01a7, B:33:0x0217, B:39:0x0285, B:45:0x0304), top: B:55:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0175  */
    /* JADX WARN: Code duplicated, block: B:30:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:36:0x0253  */
    /* JADX WARN: Code duplicated, block: B:42:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    private final Object saveAuth(String token, User user, String premiumEntitlement, SessionSnapshot expected, Continuation<? super Unit> continuation) {
        C02211 c02211;
        DataStore<Preferences> dataStore;
        AuthRepositoryImpl$saveAuth$2$1 authRepositoryImpl$saveAuth$2$1;
        C02211 c02212;
        C02211 c02213;
        C02211 c02214;
        C02211 c02215;
        Continuation<? super Unit> continuation2;
        C02211 c02216;
        if (continuation instanceof C02211) {
            C02211 c02217 = (C02211) continuation;
            c02211 = c02217;
            if ((c02217.label & Integer.MIN_VALUE) != 0) {
                c02211.label -= Integer.MIN_VALUE;
            } else {
                c02211 = new C02211(continuation);
            }
        } else {
            c02211 = new C02211(continuation);
        }
        Object $result = c02211.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c02211.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    C02211 c02218 = c02211;
                    c02218.L$0 = token;
                    c02211.L$1 = user;
                    c02211.L$2 = premiumEntitlement;
                    c02211.L$3 = expected;
                    c02211.label = 1;
                    if (ensureTokenLoaded(c02218) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    continuation2 = this.tokenLoadMutex;
                    continuation = continuation2;
                    c02216 = c02211;
                    c02216.L$0 = token;
                    c02211.L$1 = user;
                    c02211.L$2 = premiumEntitlement;
                    c02211.L$3 = expected;
                    c02211.L$4$5f790d9c = continuation;
                    c02211.label = 2;
                    if (continuation2.lock((Object) null, c02216) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (expected != null) {
                        c02215 = c02211;
                        c02215.L$0 = token;
                        c02211.L$1 = user;
                        c02211.L$2 = premiumEntitlement;
                        c02211.L$3 = SpillingKt.nullOutSpilledVariable(expected);
                        c02211.L$4$5f790d9c = continuation;
                        c02211.label = 3;
                        if (checkSession(expected, c02215) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    c02214 = c02211;
                    c02214.L$0 = token;
                    c02211.L$1 = user;
                    c02211.L$2 = premiumEntitlement;
                    c02211.L$3 = SpillingKt.nullOutSpilledVariable(expected);
                    c02211.L$4$5f790d9c = continuation;
                    c02211.label = 4;
                    if (this.secureTokenStore.saveToken$176a1fff(token, c02214) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    c02213 = c02211;
                    c02213.L$0 = token;
                    c02211.L$1 = user;
                    c02211.L$2 = SpillingKt.nullOutSpilledVariable(premiumEntitlement);
                    c02211.L$3 = SpillingKt.nullOutSpilledVariable(expected);
                    c02211.L$4$5f790d9c = continuation;
                    c02211.label = 5;
                    if (savePremiumEntitlement(premiumEntitlement, c02213) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    dataStore = this.dataStore;
                    authRepositoryImpl$saveAuth$2$1 = new AuthRepositoryImpl$saveAuth$2$1(user, null);
                    c02212 = c02211;
                    c02212.L$0 = token;
                    c02211.L$1 = SpillingKt.nullOutSpilledVariable(user);
                    c02211.L$2 = SpillingKt.nullOutSpilledVariable(premiumEntitlement);
                    c02211.L$3 = SpillingKt.nullOutSpilledVariable(expected);
                    c02211.L$4$5f790d9c = continuation;
                    c02211.label = 6;
                    if (PreferencesKt.edit(dataStore, authRepositoryImpl$saveAuth$2$1, c02212) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.tokenState.setValue(token);
                    this.premiumDeviceConflict.setValue((Object) null);
                    this.tokenLoaded = true;
                    this.sessionGeneration++;
                    continuation.unlock((Object) null);
                    return Unit.INSTANCE;
                case 1:
                    expected = (SessionSnapshot) c02211.L$3;
                    premiumEntitlement = (String) c02211.L$2;
                    user = (User) c02211.L$1;
                    token = (String) c02211.L$0;
                    ResultKt.throwOnFailure($result);
                    continuation2 = this.tokenLoadMutex;
                    continuation = continuation2;
                    c02216 = c02211;
                    c02216.L$0 = token;
                    c02211.L$1 = user;
                    c02211.L$2 = premiumEntitlement;
                    c02211.L$3 = expected;
                    c02211.L$4$5f790d9c = continuation;
                    c02211.label = 2;
                    if (continuation2.lock((Object) null, c02216) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (expected != null) {
                        c02215 = c02211;
                        c02215.L$0 = token;
                        c02211.L$1 = user;
                        c02211.L$2 = premiumEntitlement;
                        c02211.L$3 = SpillingKt.nullOutSpilledVariable(expected);
                        c02211.L$4$5f790d9c = continuation;
                        c02211.label = 3;
                        if (checkSession(expected, c02215) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    c02214 = c02211;
                    c02214.L$0 = token;
                    c02211.L$1 = user;
                    c02211.L$2 = premiumEntitlement;
                    c02211.L$3 = SpillingKt.nullOutSpilledVariable(expected);
                    c02211.L$4$5f790d9c = continuation;
                    c02211.label = 4;
                    if (this.secureTokenStore.saveToken$176a1fff(token, c02214) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    c02213 = c02211;
                    c02213.L$0 = token;
                    c02211.L$1 = user;
                    c02211.L$2 = SpillingKt.nullOutSpilledVariable(premiumEntitlement);
                    c02211.L$3 = SpillingKt.nullOutSpilledVariable(expected);
                    c02211.L$4$5f790d9c = continuation;
                    c02211.label = 5;
                    if (savePremiumEntitlement(premiumEntitlement, c02213) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    dataStore = this.dataStore;
                    authRepositoryImpl$saveAuth$2$1 = new AuthRepositoryImpl$saveAuth$2$1(user, null);
                    c02212 = c02211;
                    c02212.L$0 = token;
                    c02211.L$1 = SpillingKt.nullOutSpilledVariable(user);
                    c02211.L$2 = SpillingKt.nullOutSpilledVariable(premiumEntitlement);
                    c02211.L$3 = SpillingKt.nullOutSpilledVariable(expected);
                    c02211.L$4$5f790d9c = continuation;
                    c02211.label = 6;
                    if (PreferencesKt.edit(dataStore, authRepositoryImpl$saveAuth$2$1, c02212) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.tokenState.setValue(token);
                    this.premiumDeviceConflict.setValue((Object) null);
                    this.tokenLoaded = true;
                    this.sessionGeneration++;
                    continuation.unlock((Object) null);
                    return Unit.INSTANCE;
                case 2:
                    continuation = c02211.L$4$5f790d9c;
                    expected = (SessionSnapshot) c02211.L$3;
                    premiumEntitlement = (String) c02211.L$2;
                    user = (User) c02211.L$1;
                    token = (String) c02211.L$0;
                    ResultKt.throwOnFailure($result);
                    if (expected != null) {
                        c02215 = c02211;
                        c02215.L$0 = token;
                        c02211.L$1 = user;
                        c02211.L$2 = premiumEntitlement;
                        c02211.L$3 = SpillingKt.nullOutSpilledVariable(expected);
                        c02211.L$4$5f790d9c = continuation;
                        c02211.label = 3;
                        if (checkSession(expected, c02215) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    c02214 = c02211;
                    c02214.L$0 = token;
                    c02211.L$1 = user;
                    c02211.L$2 = premiumEntitlement;
                    c02211.L$3 = SpillingKt.nullOutSpilledVariable(expected);
                    c02211.L$4$5f790d9c = continuation;
                    c02211.label = 4;
                    if (this.secureTokenStore.saveToken$176a1fff(token, c02214) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    c02213 = c02211;
                    c02213.L$0 = token;
                    c02211.L$1 = user;
                    c02211.L$2 = SpillingKt.nullOutSpilledVariable(premiumEntitlement);
                    c02211.L$3 = SpillingKt.nullOutSpilledVariable(expected);
                    c02211.L$4$5f790d9c = continuation;
                    c02211.label = 5;
                    if (savePremiumEntitlement(premiumEntitlement, c02213) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    dataStore = this.dataStore;
                    authRepositoryImpl$saveAuth$2$1 = new AuthRepositoryImpl$saveAuth$2$1(user, null);
                    c02212 = c02211;
                    c02212.L$0 = token;
                    c02211.L$1 = SpillingKt.nullOutSpilledVariable(user);
                    c02211.L$2 = SpillingKt.nullOutSpilledVariable(premiumEntitlement);
                    c02211.L$3 = SpillingKt.nullOutSpilledVariable(expected);
                    c02211.L$4$5f790d9c = continuation;
                    c02211.label = 6;
                    if (PreferencesKt.edit(dataStore, authRepositoryImpl$saveAuth$2$1, c02212) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.tokenState.setValue(token);
                    this.premiumDeviceConflict.setValue((Object) null);
                    this.tokenLoaded = true;
                    this.sessionGeneration++;
                    continuation.unlock((Object) null);
                    return Unit.INSTANCE;
                case 3:
                    continuation = c02211.L$4$5f790d9c;
                    expected = (SessionSnapshot) c02211.L$3;
                    premiumEntitlement = (String) c02211.L$2;
                    user = (User) c02211.L$1;
                    token = (String) c02211.L$0;
                    ResultKt.throwOnFailure($result);
                    c02214 = c02211;
                    c02214.L$0 = token;
                    c02211.L$1 = user;
                    c02211.L$2 = premiumEntitlement;
                    c02211.L$3 = SpillingKt.nullOutSpilledVariable(expected);
                    c02211.L$4$5f790d9c = continuation;
                    c02211.label = 4;
                    if (this.secureTokenStore.saveToken$176a1fff(token, c02214) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    c02213 = c02211;
                    c02213.L$0 = token;
                    c02211.L$1 = user;
                    c02211.L$2 = SpillingKt.nullOutSpilledVariable(premiumEntitlement);
                    c02211.L$3 = SpillingKt.nullOutSpilledVariable(expected);
                    c02211.L$4$5f790d9c = continuation;
                    c02211.label = 5;
                    if (savePremiumEntitlement(premiumEntitlement, c02213) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    dataStore = this.dataStore;
                    authRepositoryImpl$saveAuth$2$1 = new AuthRepositoryImpl$saveAuth$2$1(user, null);
                    c02212 = c02211;
                    c02212.L$0 = token;
                    c02211.L$1 = SpillingKt.nullOutSpilledVariable(user);
                    c02211.L$2 = SpillingKt.nullOutSpilledVariable(premiumEntitlement);
                    c02211.L$3 = SpillingKt.nullOutSpilledVariable(expected);
                    c02211.L$4$5f790d9c = continuation;
                    c02211.label = 6;
                    if (PreferencesKt.edit(dataStore, authRepositoryImpl$saveAuth$2$1, c02212) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.tokenState.setValue(token);
                    this.premiumDeviceConflict.setValue((Object) null);
                    this.tokenLoaded = true;
                    this.sessionGeneration++;
                    continuation.unlock((Object) null);
                    return Unit.INSTANCE;
                case 4:
                    continuation = c02211.L$4$5f790d9c;
                    expected = (SessionSnapshot) c02211.L$3;
                    premiumEntitlement = (String) c02211.L$2;
                    user = (User) c02211.L$1;
                    token = (String) c02211.L$0;
                    ResultKt.throwOnFailure($result);
                    c02213 = c02211;
                    c02213.L$0 = token;
                    c02211.L$1 = user;
                    c02211.L$2 = SpillingKt.nullOutSpilledVariable(premiumEntitlement);
                    c02211.L$3 = SpillingKt.nullOutSpilledVariable(expected);
                    c02211.L$4$5f790d9c = continuation;
                    c02211.label = 5;
                    if (savePremiumEntitlement(premiumEntitlement, c02213) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    dataStore = this.dataStore;
                    authRepositoryImpl$saveAuth$2$1 = new AuthRepositoryImpl$saveAuth$2$1(user, null);
                    c02212 = c02211;
                    c02212.L$0 = token;
                    c02211.L$1 = SpillingKt.nullOutSpilledVariable(user);
                    c02211.L$2 = SpillingKt.nullOutSpilledVariable(premiumEntitlement);
                    c02211.L$3 = SpillingKt.nullOutSpilledVariable(expected);
                    c02211.L$4$5f790d9c = continuation;
                    c02211.label = 6;
                    if (PreferencesKt.edit(dataStore, authRepositoryImpl$saveAuth$2$1, c02212) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.tokenState.setValue(token);
                    this.premiumDeviceConflict.setValue((Object) null);
                    this.tokenLoaded = true;
                    this.sessionGeneration++;
                    continuation.unlock((Object) null);
                    return Unit.INSTANCE;
                case 5:
                    continuation = c02211.L$4$5f790d9c;
                    expected = (SessionSnapshot) c02211.L$3;
                    premiumEntitlement = (String) c02211.L$2;
                    user = (User) c02211.L$1;
                    token = (String) c02211.L$0;
                    ResultKt.throwOnFailure($result);
                    dataStore = this.dataStore;
                    authRepositoryImpl$saveAuth$2$1 = new AuthRepositoryImpl$saveAuth$2$1(user, null);
                    c02212 = c02211;
                    c02212.L$0 = token;
                    c02211.L$1 = SpillingKt.nullOutSpilledVariable(user);
                    c02211.L$2 = SpillingKt.nullOutSpilledVariable(premiumEntitlement);
                    c02211.L$3 = SpillingKt.nullOutSpilledVariable(expected);
                    c02211.L$4$5f790d9c = continuation;
                    c02211.label = 6;
                    if (PreferencesKt.edit(dataStore, authRepositoryImpl$saveAuth$2$1, c02212) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.tokenState.setValue(token);
                    this.premiumDeviceConflict.setValue((Object) null);
                    this.tokenLoaded = true;
                    this.sessionGeneration++;
                    continuation.unlock((Object) null);
                    return Unit.INSTANCE;
                case 6:
                    continuation = c02211.L$4$5f790d9c;
                    token = (String) c02211.L$0;
                    ResultKt.throwOnFailure($result);
                    this.tokenState.setValue(token);
                    this.premiumDeviceConflict.setValue((Object) null);
                    this.tokenLoaded = true;
                    this.sessionGeneration++;
                    continuation.unlock((Object) null);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            continuation.unlock((Object) null);
            throw th;
        }
    }

    private static /* synthetic */ Object saveAuth$default$11b25ca$637d9d52(AuthRepositoryImpl authRepositoryImpl, String str, User user, String str2, SessionSnapshot sessionSnapshot, ContinuationImpl continuationImpl, int i) {
        return authRepositoryImpl.saveAuth(str, user, str2, null, continuationImpl);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00e2 A[Catch: all -> 0x030b, TRY_LEAVE, TryCatch #0 {all -> 0x030b, blocks: (B:17:0x00e2, B:23:0x0147, B:25:0x014e, B:27:0x015f, B:28:0x0168, B:43:0x0205, B:49:0x0270, B:51:0x0277, B:52:0x0281, B:58:0x02fc, B:29:0x0169, B:31:0x0175, B:38:0x01e7, B:22:0x0142, B:37:0x01e0, B:48:0x026b, B:57:0x02f7), top: B:67:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0113  */
    /* JADX WARN: Code duplicated, block: B:25:0x014e A[Catch: all -> 0x030b, TryCatch #0 {all -> 0x030b, blocks: (B:17:0x00e2, B:23:0x0147, B:25:0x014e, B:27:0x015f, B:28:0x0168, B:43:0x0205, B:49:0x0270, B:51:0x0277, B:52:0x0281, B:58:0x02fc, B:29:0x0169, B:31:0x0175, B:38:0x01e7, B:22:0x0142, B:37:0x01e0, B:48:0x026b, B:57:0x02f7), top: B:67:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0169 A[Catch: all -> 0x030b, TryCatch #0 {all -> 0x030b, blocks: (B:17:0x00e2, B:23:0x0147, B:25:0x014e, B:27:0x015f, B:28:0x0168, B:43:0x0205, B:49:0x0270, B:51:0x0277, B:52:0x0281, B:58:0x02fc, B:29:0x0169, B:31:0x0175, B:38:0x01e7, B:22:0x0142, B:37:0x01e0, B:48:0x026b, B:57:0x02f7), top: B:67:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0175 A[Catch: all -> 0x030b, TRY_LEAVE, TryCatch #0 {all -> 0x030b, blocks: (B:17:0x00e2, B:23:0x0147, B:25:0x014e, B:27:0x015f, B:28:0x0168, B:43:0x0205, B:49:0x0270, B:51:0x0277, B:52:0x0281, B:58:0x02fc, B:29:0x0169, B:31:0x0175, B:38:0x01e7, B:22:0x0142, B:37:0x01e0, B:48:0x026b, B:57:0x02f7), top: B:67:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:40:0x01fd A[PHI: r11
  0x01fd: PHI (r11v6 '$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex) = 
  (r11v7 '$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex)
  (r11v12 '$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex)
 binds: [B:39:0x01fa, B:30:0x0172] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:41:0x0200 A[PHI: r7 r8 r9 r10 r11
  0x0200: PHI (r7v9 'user' com.darkdeveloper.kawaiianimes.domain.model.User) = 
  (r7v6 'user' com.darkdeveloper.kawaiianimes.domain.model.User)
  (r7v10 'user' com.darkdeveloper.kawaiianimes.domain.model.User)
  (r7v10 'user' com.darkdeveloper.kawaiianimes.domain.model.User)
 binds: [B:39:0x01fa, B:24:0x014b, B:26:0x015c] A[DONT_GENERATE, DONT_INLINE]
  0x0200: PHI (r8v7 'session' com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$SessionSnapshot) = 
  (r8v5 'session' com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$SessionSnapshot)
  (r8v8 'session' com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$SessionSnapshot)
  (r8v8 'session' com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$SessionSnapshot)
 binds: [B:39:0x01fa, B:24:0x014b, B:26:0x015c] A[DONT_GENERATE, DONT_INLINE]
  0x0200: PHI (r9v7 'entitlement' java.lang.String) = (r9v5 'entitlement' java.lang.String), (r9v8 'entitlement' java.lang.String), (r9v8 'entitlement' java.lang.String) binds: [B:39:0x01fa, B:24:0x014b, B:26:0x015c] A[DONT_GENERATE, DONT_INLINE]
  0x0200: PHI (r10v7 'updateEntitlement' boolean) = (r10v5 'updateEntitlement' boolean), (r10v8 'updateEntitlement' boolean), (r10v8 'updateEntitlement' boolean) binds: [B:39:0x01fa, B:24:0x014b, B:26:0x015c] A[DONT_GENERATE, DONT_INLINE]
  0x0200: PHI (r11v10 '$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex) = 
  (r11v7 '$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex)
  (r11v11 '$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex)
  (r11v11 '$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex)
 binds: [B:39:0x01fa, B:24:0x014b, B:26:0x015c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x0205 A[Catch: all -> 0x030b, TRY_LEAVE, TryCatch #0 {all -> 0x030b, blocks: (B:17:0x00e2, B:23:0x0147, B:25:0x014e, B:27:0x015f, B:28:0x0168, B:43:0x0205, B:49:0x0270, B:51:0x0277, B:52:0x0281, B:58:0x02fc, B:29:0x0169, B:31:0x0175, B:38:0x01e7, B:22:0x0142, B:37:0x01e0, B:48:0x026b, B:57:0x02f7), top: B:67:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x023c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0277 A[Catch: all -> 0x030b, TryCatch #0 {all -> 0x030b, blocks: (B:17:0x00e2, B:23:0x0147, B:25:0x014e, B:27:0x015f, B:28:0x0168, B:43:0x0205, B:49:0x0270, B:51:0x0277, B:52:0x0281, B:58:0x02fc, B:29:0x0169, B:31:0x0175, B:38:0x01e7, B:22:0x0142, B:37:0x01e0, B:48:0x026b, B:57:0x02f7), top: B:67:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    private final Object saveUser(User user, SessionSnapshot session, String entitlement, boolean updateEntitlement, Continuation<? super Unit> continuation) {
        C02251 c02251;
        Mutex $this$withLock_u24default$iv;
        Object objFirst;
        DataStore<Preferences> dataStore;
        AuthRepositoryImpl$saveUser$2$1 authRepositoryImpl$saveUser$2$1;
        C02251 c02252;
        C02251 c02253;
        C02251 c02254;
        if (continuation instanceof C02251) {
            C02251 c02255 = (C02251) continuation;
            c02251 = c02255;
            if ((c02255.label & Integer.MIN_VALUE) != 0) {
                c02251.label -= Integer.MIN_VALUE;
            } else {
                c02251 = new C02251(continuation);
            }
        } else {
            c02251 = new C02251(continuation);
        }
        Object $result = c02251.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c02251.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Mutex mutex = this.tokenLoadMutex;
                    $this$withLock_u24default$iv = mutex;
                    C02251 c02256 = c02251;
                    c02256.L$0 = user;
                    c02251.L$1 = session;
                    c02251.L$2 = entitlement;
                    c02251.L$3$5f790d9c = $this$withLock_u24default$iv;
                    c02251.Z$0 = updateEntitlement;
                    c02251.label = 1;
                    if (mutex.lock((Object) null, c02256) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (session != null) {
                        c02254 = c02251;
                        c02254.L$0 = user;
                        c02251.L$1 = session;
                        c02251.L$2 = entitlement;
                        c02251.L$3$5f790d9c = $this$withLock_u24default$iv;
                        c02251.Z$0 = updateEntitlement;
                        c02251.label = 2;
                        if (checkSession(session, c02254) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (session.getUserId() != null && !Intrinsics.areEqual(session.getUserId(), String.valueOf(user.getId()))) {
                            throw new CancellationException("The response belongs to another account");
                        }
                        if (updateEntitlement) {
                            c02253 = c02251;
                            c02253.L$0 = user;
                            c02251.L$1 = SpillingKt.nullOutSpilledVariable(session);
                            c02251.L$2 = SpillingKt.nullOutSpilledVariable(entitlement);
                            c02251.L$3$5f790d9c = $this$withLock_u24default$iv;
                            c02251.Z$0 = updateEntitlement;
                            c02251.label = 4;
                            if (savePremiumEntitlement(entitlement, c02253) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        if (user.isPremium() <= 0) {
                            this.premiumDeviceConflict.setValue((Object) null);
                        }
                        dataStore = this.dataStore;
                        authRepositoryImpl$saveUser$2$1 = new AuthRepositoryImpl$saveUser$2$1(user, null);
                        c02252 = c02251;
                        c02252.L$0 = SpillingKt.nullOutSpilledVariable(user);
                        c02251.L$1 = SpillingKt.nullOutSpilledVariable(session);
                        c02251.L$2 = SpillingKt.nullOutSpilledVariable(entitlement);
                        c02251.L$3$5f790d9c = $this$withLock_u24default$iv;
                        c02251.Z$0 = updateEntitlement;
                        c02251.label = 5;
                        if (PreferencesKt.edit(dataStore, authRepositoryImpl$saveUser$2$1, c02252) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Unit unit = Unit.INSTANCE;
                        $this$withLock_u24default$iv.unlock((Object) null);
                        return unit;
                    }
                    if (this.tokenState.getValue() != null) {
                        Flow data = this.dataStore.getData();
                        C02251 c02257 = c02251;
                        c02257.L$0 = user;
                        c02251.L$1 = SpillingKt.nullOutSpilledVariable(session);
                        c02251.L$2 = entitlement;
                        c02251.L$3$5f790d9c = $this$withLock_u24default$iv;
                        c02251.Z$0 = updateEntitlement;
                        c02251.label = 3;
                        objFirst = FlowKt.first(data, c02257);
                        if (objFirst == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (Intrinsics.areEqual(((Preferences) objFirst).get(KEY_USER_ID), String.valueOf(user.getId()))) {
                            if (updateEntitlement) {
                                c02253 = c02251;
                                c02253.L$0 = user;
                                c02251.L$1 = SpillingKt.nullOutSpilledVariable(session);
                                c02251.L$2 = SpillingKt.nullOutSpilledVariable(entitlement);
                                c02251.L$3$5f790d9c = $this$withLock_u24default$iv;
                                c02251.Z$0 = updateEntitlement;
                                c02251.label = 4;
                                if (savePremiumEntitlement(entitlement, c02253) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            if (user.isPremium() <= 0) {
                                this.premiumDeviceConflict.setValue((Object) null);
                            }
                            dataStore = this.dataStore;
                            authRepositoryImpl$saveUser$2$1 = new AuthRepositoryImpl$saveUser$2$1(user, null);
                            c02252 = c02251;
                            c02252.L$0 = SpillingKt.nullOutSpilledVariable(user);
                            c02251.L$1 = SpillingKt.nullOutSpilledVariable(session);
                            c02251.L$2 = SpillingKt.nullOutSpilledVariable(entitlement);
                            c02251.L$3$5f790d9c = $this$withLock_u24default$iv;
                            c02251.Z$0 = updateEntitlement;
                            c02251.label = 5;
                            if (PreferencesKt.edit(dataStore, authRepositoryImpl$saveUser$2$1, c02252) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                    Unit unit2 = Unit.INSTANCE;
                    $this$withLock_u24default$iv.unlock((Object) null);
                    return unit2;
                case 1:
                    updateEntitlement = c02251.Z$0;
                    $this$withLock_u24default$iv = c02251.L$3$5f790d9c;
                    entitlement = (String) c02251.L$2;
                    session = (SessionSnapshot) c02251.L$1;
                    user = (User) c02251.L$0;
                    ResultKt.throwOnFailure($result);
                    if (session != null) {
                        c02254 = c02251;
                        c02254.L$0 = user;
                        c02251.L$1 = session;
                        c02251.L$2 = entitlement;
                        c02251.L$3$5f790d9c = $this$withLock_u24default$iv;
                        c02251.Z$0 = updateEntitlement;
                        c02251.label = 2;
                        if (checkSession(session, c02254) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (session.getUserId() != null) {
                            throw new CancellationException("The response belongs to another account");
                        }
                        if (updateEntitlement) {
                            c02253 = c02251;
                            c02253.L$0 = user;
                            c02251.L$1 = SpillingKt.nullOutSpilledVariable(session);
                            c02251.L$2 = SpillingKt.nullOutSpilledVariable(entitlement);
                            c02251.L$3$5f790d9c = $this$withLock_u24default$iv;
                            c02251.Z$0 = updateEntitlement;
                            c02251.label = 4;
                            if (savePremiumEntitlement(entitlement, c02253) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        if (user.isPremium() <= 0) {
                            this.premiumDeviceConflict.setValue((Object) null);
                        }
                        dataStore = this.dataStore;
                        authRepositoryImpl$saveUser$2$1 = new AuthRepositoryImpl$saveUser$2$1(user, null);
                        c02252 = c02251;
                        c02252.L$0 = SpillingKt.nullOutSpilledVariable(user);
                        c02251.L$1 = SpillingKt.nullOutSpilledVariable(session);
                        c02251.L$2 = SpillingKt.nullOutSpilledVariable(entitlement);
                        c02251.L$3$5f790d9c = $this$withLock_u24default$iv;
                        c02251.Z$0 = updateEntitlement;
                        c02251.label = 5;
                        if (PreferencesKt.edit(dataStore, authRepositoryImpl$saveUser$2$1, c02252) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Unit unit3 = Unit.INSTANCE;
                        $this$withLock_u24default$iv.unlock((Object) null);
                        return unit3;
                    }
                    if (this.tokenState.getValue() != null) {
                        Flow data2 = this.dataStore.getData();
                        C02251 c02258 = c02251;
                        c02258.L$0 = user;
                        c02251.L$1 = SpillingKt.nullOutSpilledVariable(session);
                        c02251.L$2 = entitlement;
                        c02251.L$3$5f790d9c = $this$withLock_u24default$iv;
                        c02251.Z$0 = updateEntitlement;
                        c02251.label = 3;
                        objFirst = FlowKt.first(data2, c02258);
                        if (objFirst == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (Intrinsics.areEqual(((Preferences) objFirst).get(KEY_USER_ID), String.valueOf(user.getId()))) {
                            if (updateEntitlement) {
                                c02253 = c02251;
                                c02253.L$0 = user;
                                c02251.L$1 = SpillingKt.nullOutSpilledVariable(session);
                                c02251.L$2 = SpillingKt.nullOutSpilledVariable(entitlement);
                                c02251.L$3$5f790d9c = $this$withLock_u24default$iv;
                                c02251.Z$0 = updateEntitlement;
                                c02251.label = 4;
                                if (savePremiumEntitlement(entitlement, c02253) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            if (user.isPremium() <= 0) {
                                this.premiumDeviceConflict.setValue((Object) null);
                            }
                            dataStore = this.dataStore;
                            authRepositoryImpl$saveUser$2$1 = new AuthRepositoryImpl$saveUser$2$1(user, null);
                            c02252 = c02251;
                            c02252.L$0 = SpillingKt.nullOutSpilledVariable(user);
                            c02251.L$1 = SpillingKt.nullOutSpilledVariable(session);
                            c02251.L$2 = SpillingKt.nullOutSpilledVariable(entitlement);
                            c02251.L$3$5f790d9c = $this$withLock_u24default$iv;
                            c02251.Z$0 = updateEntitlement;
                            c02251.label = 5;
                            if (PreferencesKt.edit(dataStore, authRepositoryImpl$saveUser$2$1, c02252) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                    Unit unit4 = Unit.INSTANCE;
                    $this$withLock_u24default$iv.unlock((Object) null);
                    return unit4;
                case 2:
                    updateEntitlement = c02251.Z$0;
                    $this$withLock_u24default$iv = c02251.L$3$5f790d9c;
                    entitlement = (String) c02251.L$2;
                    session = (SessionSnapshot) c02251.L$1;
                    user = (User) c02251.L$0;
                    ResultKt.throwOnFailure($result);
                    if (session.getUserId() != null) {
                        throw new CancellationException("The response belongs to another account");
                    }
                    if (updateEntitlement) {
                        c02253 = c02251;
                        c02253.L$0 = user;
                        c02251.L$1 = SpillingKt.nullOutSpilledVariable(session);
                        c02251.L$2 = SpillingKt.nullOutSpilledVariable(entitlement);
                        c02251.L$3$5f790d9c = $this$withLock_u24default$iv;
                        c02251.Z$0 = updateEntitlement;
                        c02251.label = 4;
                        if (savePremiumEntitlement(entitlement, c02253) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    if (user.isPremium() <= 0) {
                        this.premiumDeviceConflict.setValue((Object) null);
                    }
                    dataStore = this.dataStore;
                    authRepositoryImpl$saveUser$2$1 = new AuthRepositoryImpl$saveUser$2$1(user, null);
                    c02252 = c02251;
                    c02252.L$0 = SpillingKt.nullOutSpilledVariable(user);
                    c02251.L$1 = SpillingKt.nullOutSpilledVariable(session);
                    c02251.L$2 = SpillingKt.nullOutSpilledVariable(entitlement);
                    c02251.L$3$5f790d9c = $this$withLock_u24default$iv;
                    c02251.Z$0 = updateEntitlement;
                    c02251.label = 5;
                    if (PreferencesKt.edit(dataStore, authRepositoryImpl$saveUser$2$1, c02252) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Unit unit5 = Unit.INSTANCE;
                    $this$withLock_u24default$iv.unlock((Object) null);
                    return unit5;
                case 3:
                    updateEntitlement = c02251.Z$0;
                    $this$withLock_u24default$iv = c02251.L$3$5f790d9c;
                    entitlement = (String) c02251.L$2;
                    session = (SessionSnapshot) c02251.L$1;
                    user = (User) c02251.L$0;
                    ResultKt.throwOnFailure($result);
                    objFirst = $result;
                    if (Intrinsics.areEqual(((Preferences) objFirst).get(KEY_USER_ID), String.valueOf(user.getId()))) {
                        if (updateEntitlement) {
                            c02253 = c02251;
                            c02253.L$0 = user;
                            c02251.L$1 = SpillingKt.nullOutSpilledVariable(session);
                            c02251.L$2 = SpillingKt.nullOutSpilledVariable(entitlement);
                            c02251.L$3$5f790d9c = $this$withLock_u24default$iv;
                            c02251.Z$0 = updateEntitlement;
                            c02251.label = 4;
                            if (savePremiumEntitlement(entitlement, c02253) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        if (user.isPremium() <= 0) {
                            this.premiumDeviceConflict.setValue((Object) null);
                        }
                        dataStore = this.dataStore;
                        authRepositoryImpl$saveUser$2$1 = new AuthRepositoryImpl$saveUser$2$1(user, null);
                        c02252 = c02251;
                        c02252.L$0 = SpillingKt.nullOutSpilledVariable(user);
                        c02251.L$1 = SpillingKt.nullOutSpilledVariable(session);
                        c02251.L$2 = SpillingKt.nullOutSpilledVariable(entitlement);
                        c02251.L$3$5f790d9c = $this$withLock_u24default$iv;
                        c02251.Z$0 = updateEntitlement;
                        c02251.label = 5;
                        if (PreferencesKt.edit(dataStore, authRepositoryImpl$saveUser$2$1, c02252) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    Unit unit6 = Unit.INSTANCE;
                    $this$withLock_u24default$iv.unlock((Object) null);
                    return unit6;
                case 4:
                    updateEntitlement = c02251.Z$0;
                    $this$withLock_u24default$iv = c02251.L$3$5f790d9c;
                    entitlement = (String) c02251.L$2;
                    session = (SessionSnapshot) c02251.L$1;
                    user = (User) c02251.L$0;
                    ResultKt.throwOnFailure($result);
                    if (user.isPremium() <= 0) {
                        this.premiumDeviceConflict.setValue((Object) null);
                    }
                    dataStore = this.dataStore;
                    authRepositoryImpl$saveUser$2$1 = new AuthRepositoryImpl$saveUser$2$1(user, null);
                    c02252 = c02251;
                    c02252.L$0 = SpillingKt.nullOutSpilledVariable(user);
                    c02251.L$1 = SpillingKt.nullOutSpilledVariable(session);
                    c02251.L$2 = SpillingKt.nullOutSpilledVariable(entitlement);
                    c02251.L$3$5f790d9c = $this$withLock_u24default$iv;
                    c02251.Z$0 = updateEntitlement;
                    c02251.label = 5;
                    if (PreferencesKt.edit(dataStore, authRepositoryImpl$saveUser$2$1, c02252) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Unit unit7 = Unit.INSTANCE;
                    $this$withLock_u24default$iv.unlock((Object) null);
                    return unit7;
                case 5:
                    boolean z = c02251.Z$0;
                    $this$withLock_u24default$iv = c02251.L$3$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    Unit unit8 = Unit.INSTANCE;
                    $this$withLock_u24default$iv.unlock((Object) null);
                    return unit8;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            continuation.unlock((Object) null);
            throw th;
        }
    }

    private static /* synthetic */ Object saveUser$default$2171806a$16479506(AuthRepositoryImpl authRepositoryImpl, User user, SessionSnapshot sessionSnapshot, String str, boolean z, ContinuationImpl continuationImpl, int i) {
        if ((i & 2) != 0) {
            sessionSnapshot = null;
        }
        return authRepositoryImpl.saveUser(user, sessionSnapshot, null, false, continuationImpl);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository
    public final Object getAdTimestamps(Continuation<? super List<Long>> continuation) {
        C02101 c02101;
        Object objFirst;
        if (continuation instanceof C02101) {
            C02101 c02102 = (C02101) continuation;
            c02101 = c02102;
            if ((c02102.label & Integer.MIN_VALUE) != 0) {
                c02101.label -= Integer.MIN_VALUE;
            } else {
                c02101 = new C02101(continuation);
            }
        } else {
            c02101 = new C02101(continuation);
        }
        Object $result = c02101.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c02101.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Flow data = this.dataStore.getData();
                C02101 c02103 = c02101;
                c02103.label = 1;
                objFirst = FlowKt.first(data, c02103);
                if (objFirst == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objFirst = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String str = (String) ((Preferences) objFirst).get(KEY_AD_TIMESTAMPS);
        if (str == null) {
            str = "";
        }
        String str2 = str;
        if (StringsKt.isBlank(str)) {
            return CollectionsKt.emptyList();
        }
        Iterable $this$mapNotNullTo$iv$iv = StringsKt.split$default(str2, new String[]{","}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$mapNotNullTo$iv$iv.iterator();
        while (it.hasNext()) {
            Long longOrNull = StringsKt.toLongOrNull((String) it.next());
            if (longOrNull != null) {
                destination$iv$iv.add(longOrNull);
            }
        }
        return (List) destination$iv$iv;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$saveAdTimestamps$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$saveAdTimestamps$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "prefs", "Landroidx/datastore/preferences/core/MutablePreferences;"})
    @DebugMetadata(f = "AuthRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$saveAdTimestamps$2", v = 2)
    static final class C02202 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ List<Long> $timestamps;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02202(List<Long> list, Continuation<? super C02202> continuation) {
            super(2, continuation);
            this.$timestamps = list;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c02202 = new C02202(this.$timestamps, continuation);
            c02202.L$0 = value;
            return c02202;
        }

        private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            MutablePreferences prefs = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            prefs.set(AuthRepositoryImpl.KEY_AD_TIMESTAMPS, CollectionsKt.joinToString$default(this.$timestamps, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository
    public final Object saveAdTimestamps(List<Long> list, Continuation<? super Unit> continuation) {
        C02191 c02191;
        if (continuation instanceof C02191) {
            C02191 c02192 = (C02191) continuation;
            c02191 = c02192;
            if ((c02192.label & Integer.MIN_VALUE) != 0) {
                c02191.label -= Integer.MIN_VALUE;
            } else {
                c02191 = new C02191(continuation);
            }
        } else {
            c02191 = new C02191(continuation);
        }
        Object $result = c02191.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c02191.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                DataStore<Preferences> dataStore = this.dataStore;
                C02202 c02202 = new C02202(null, null);
                C02191 c02193 = c02191;
                c02193.L$0 = SpillingKt.nullOutSpilledVariable((Object) null);
                c02191.label = 1;
                if (PreferencesKt.edit(dataStore, c02202, c02193) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x008f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository
    public final Object getServerCooldownUntil(Continuation<? super Long> continuation) {
        C02111 c02111;
        Object objFirst;
        long jLongValue;
        if (continuation instanceof C02111) {
            C02111 c02112 = (C02111) continuation;
            c02111 = c02112;
            if ((c02112.label & Integer.MIN_VALUE) != 0) {
                c02111.label -= Integer.MIN_VALUE;
            } else {
                c02111 = new C02111(continuation);
            }
        } else {
            c02111 = new C02111(continuation);
        }
        Object $result = c02111.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c02111.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Flow data = this.dataStore.getData();
                C02111 c02113 = c02111;
                c02113.label = 1;
                objFirst = FlowKt.first(data, c02113);
                if (objFirst == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objFirst = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String str = (String) ((Preferences) objFirst).get(KEY_SERVER_COOLDOWN_UNTIL);
        if (str != null) {
            Long longOrNull = StringsKt.toLongOrNull(str);
            if (longOrNull != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
        } else {
            jLongValue = 0;
        }
        return Boxing.boxLong(jLongValue);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$saveServerCooldownUntil$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$saveServerCooldownUntil$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "prefs", "Landroidx/datastore/preferences/core/MutablePreferences;"})
    @DebugMetadata(f = "AuthRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$saveServerCooldownUntil$2", v = 2)
    static final class C02242 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ long $timestamp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02242(long $timestamp, Continuation<? super C02242> continuation) {
            super(2, continuation);
            this.$timestamp = $timestamp;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c02242 = new C02242(this.$timestamp, continuation);
            c02242.L$0 = value;
            return c02242;
        }

        private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            MutablePreferences prefs = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            prefs.set(AuthRepositoryImpl.KEY_SERVER_COOLDOWN_UNTIL, String.valueOf(this.$timestamp));
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository
    public final Object saveServerCooldownUntil(long timestamp, Continuation<? super Unit> continuation) {
        C02231 c02231;
        if (continuation instanceof C02231) {
            C02231 c02232 = (C02231) continuation;
            c02231 = c02232;
            if ((c02232.label & Integer.MIN_VALUE) != 0) {
                c02231.label -= Integer.MIN_VALUE;
            } else {
                c02231 = new C02231(continuation);
            }
        } else {
            c02231 = new C02231(continuation);
        }
        Object $result = c02231.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c02231.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                DataStore<Preferences> dataStore = this.dataStore;
                C02242 c02242 = new C02242(0L, null);
                C02231 c02233 = c02231;
                c02233.J$0 = 0L;
                c02231.label = 1;
                if (PreferencesKt.edit(dataStore, c02242, c02233) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                long j = c02231.J$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:23:0x0106  */
    /* JADX WARN: Code duplicated, block: B:29:0x0145  */
    /* JADX WARN: Code duplicated, block: B:35:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object clearAuth(SessionSnapshot session, Continuation<? super Unit> continuation) {
        C02061 c02061;
        DataStore<Preferences> dataStore;
        AuthRepositoryImpl$clearAuth$2$1 authRepositoryImpl$clearAuth$2$1;
        C02061 c02062;
        SecureTokenStore secureTokenStore;
        C02061 c02063;
        SecureTokenStore secureTokenStore2;
        C02061 c02064;
        C02061 c02065;
        if (continuation instanceof C02061) {
            C02061 c02066 = (C02061) continuation;
            c02061 = c02066;
            if ((c02066.label & Integer.MIN_VALUE) != 0) {
                c02061.label -= Integer.MIN_VALUE;
            } else {
                c02061 = new C02061(continuation);
            }
        } else {
            c02061 = new C02061(continuation);
        }
        Object $result = c02061.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c02061.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Continuation<? super Unit> continuation2 = this.tokenLoadMutex;
                    continuation = continuation2;
                    C02061 c02067 = c02061;
                    c02067.L$0 = session;
                    c02061.L$1$5f790d9c = continuation;
                    c02061.label = 1;
                    if (continuation2.lock((Object) null, c02067) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    c02065 = c02061;
                    c02065.L$0 = SpillingKt.nullOutSpilledVariable(session);
                    c02061.L$1$5f790d9c = continuation;
                    c02061.label = 2;
                    if (checkSession(session, c02065) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    secureTokenStore2 = this.secureTokenStore;
                    c02064 = c02061;
                    c02064.L$0 = SpillingKt.nullOutSpilledVariable(session);
                    c02061.L$1$5f790d9c = continuation;
                    c02061.label = 3;
                    if (secureTokenStore2.clearToken(c02064) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    secureTokenStore = this.secureTokenStore;
                    c02063 = c02061;
                    c02063.L$0 = SpillingKt.nullOutSpilledVariable(session);
                    c02061.L$1$5f790d9c = continuation;
                    c02061.label = 4;
                    if (secureTokenStore.clearSecret$176a1fff(PREMIUM_ENTITLEMENT_SECRET, c02063) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.tokenState.setValue((Object) null);
                    this.premiumEntitlementState.setValue((Object) null);
                    this.premiumDeviceConflict.setValue((Object) null);
                    this.tokenLoaded = true;
                    this.premiumEntitlementLoaded = true;
                    this.sessionGeneration++;
                    dataStore = this.dataStore;
                    authRepositoryImpl$clearAuth$2$1 = new AuthRepositoryImpl$clearAuth$2$1(null);
                    c02062 = c02061;
                    c02062.L$0 = SpillingKt.nullOutSpilledVariable(session);
                    c02061.L$1$5f790d9c = continuation;
                    c02061.label = 5;
                    if (PreferencesKt.edit(dataStore, authRepositoryImpl$clearAuth$2$1, c02062) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Unit unit = Unit.INSTANCE;
                    continuation.unlock((Object) null);
                    return unit;
                case 1:
                    continuation = c02061.L$1$5f790d9c;
                    session = (SessionSnapshot) c02061.L$0;
                    ResultKt.throwOnFailure($result);
                    c02065 = c02061;
                    c02065.L$0 = SpillingKt.nullOutSpilledVariable(session);
                    c02061.L$1$5f790d9c = continuation;
                    c02061.label = 2;
                    if (checkSession(session, c02065) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    secureTokenStore2 = this.secureTokenStore;
                    c02064 = c02061;
                    c02064.L$0 = SpillingKt.nullOutSpilledVariable(session);
                    c02061.L$1$5f790d9c = continuation;
                    c02061.label = 3;
                    if (secureTokenStore2.clearToken(c02064) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    secureTokenStore = this.secureTokenStore;
                    c02063 = c02061;
                    c02063.L$0 = SpillingKt.nullOutSpilledVariable(session);
                    c02061.L$1$5f790d9c = continuation;
                    c02061.label = 4;
                    if (secureTokenStore.clearSecret$176a1fff(PREMIUM_ENTITLEMENT_SECRET, c02063) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.tokenState.setValue((Object) null);
                    this.premiumEntitlementState.setValue((Object) null);
                    this.premiumDeviceConflict.setValue((Object) null);
                    this.tokenLoaded = true;
                    this.premiumEntitlementLoaded = true;
                    this.sessionGeneration++;
                    dataStore = this.dataStore;
                    authRepositoryImpl$clearAuth$2$1 = new AuthRepositoryImpl$clearAuth$2$1(null);
                    c02062 = c02061;
                    c02062.L$0 = SpillingKt.nullOutSpilledVariable(session);
                    c02061.L$1$5f790d9c = continuation;
                    c02061.label = 5;
                    if (PreferencesKt.edit(dataStore, authRepositoryImpl$clearAuth$2$1, c02062) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Unit unit2 = Unit.INSTANCE;
                    continuation.unlock((Object) null);
                    return unit2;
                case 2:
                    continuation = c02061.L$1$5f790d9c;
                    session = (SessionSnapshot) c02061.L$0;
                    ResultKt.throwOnFailure($result);
                    secureTokenStore2 = this.secureTokenStore;
                    c02064 = c02061;
                    c02064.L$0 = SpillingKt.nullOutSpilledVariable(session);
                    c02061.L$1$5f790d9c = continuation;
                    c02061.label = 3;
                    if (secureTokenStore2.clearToken(c02064) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    secureTokenStore = this.secureTokenStore;
                    c02063 = c02061;
                    c02063.L$0 = SpillingKt.nullOutSpilledVariable(session);
                    c02061.L$1$5f790d9c = continuation;
                    c02061.label = 4;
                    if (secureTokenStore.clearSecret$176a1fff(PREMIUM_ENTITLEMENT_SECRET, c02063) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.tokenState.setValue((Object) null);
                    this.premiumEntitlementState.setValue((Object) null);
                    this.premiumDeviceConflict.setValue((Object) null);
                    this.tokenLoaded = true;
                    this.premiumEntitlementLoaded = true;
                    this.sessionGeneration++;
                    dataStore = this.dataStore;
                    authRepositoryImpl$clearAuth$2$1 = new AuthRepositoryImpl$clearAuth$2$1(null);
                    c02062 = c02061;
                    c02062.L$0 = SpillingKt.nullOutSpilledVariable(session);
                    c02061.L$1$5f790d9c = continuation;
                    c02061.label = 5;
                    if (PreferencesKt.edit(dataStore, authRepositoryImpl$clearAuth$2$1, c02062) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Unit unit3 = Unit.INSTANCE;
                    continuation.unlock((Object) null);
                    return unit3;
                case 3:
                    continuation = c02061.L$1$5f790d9c;
                    session = (SessionSnapshot) c02061.L$0;
                    ResultKt.throwOnFailure($result);
                    secureTokenStore = this.secureTokenStore;
                    c02063 = c02061;
                    c02063.L$0 = SpillingKt.nullOutSpilledVariable(session);
                    c02061.L$1$5f790d9c = continuation;
                    c02061.label = 4;
                    if (secureTokenStore.clearSecret$176a1fff(PREMIUM_ENTITLEMENT_SECRET, c02063) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.tokenState.setValue((Object) null);
                    this.premiumEntitlementState.setValue((Object) null);
                    this.premiumDeviceConflict.setValue((Object) null);
                    this.tokenLoaded = true;
                    this.premiumEntitlementLoaded = true;
                    this.sessionGeneration++;
                    dataStore = this.dataStore;
                    authRepositoryImpl$clearAuth$2$1 = new AuthRepositoryImpl$clearAuth$2$1(null);
                    c02062 = c02061;
                    c02062.L$0 = SpillingKt.nullOutSpilledVariable(session);
                    c02061.L$1$5f790d9c = continuation;
                    c02061.label = 5;
                    if (PreferencesKt.edit(dataStore, authRepositoryImpl$clearAuth$2$1, c02062) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Unit unit4 = Unit.INSTANCE;
                    continuation.unlock((Object) null);
                    return unit4;
                case 4:
                    continuation = c02061.L$1$5f790d9c;
                    session = (SessionSnapshot) c02061.L$0;
                    ResultKt.throwOnFailure($result);
                    this.tokenState.setValue((Object) null);
                    this.premiumEntitlementState.setValue((Object) null);
                    this.premiumDeviceConflict.setValue((Object) null);
                    this.tokenLoaded = true;
                    this.premiumEntitlementLoaded = true;
                    this.sessionGeneration++;
                    dataStore = this.dataStore;
                    authRepositoryImpl$clearAuth$2$1 = new AuthRepositoryImpl$clearAuth$2$1(null);
                    c02062 = c02061;
                    c02062.L$0 = SpillingKt.nullOutSpilledVariable(session);
                    c02061.L$1$5f790d9c = continuation;
                    c02061.label = 5;
                    if (PreferencesKt.edit(dataStore, authRepositoryImpl$clearAuth$2$1, c02062) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Unit unit5 = Unit.INSTANCE;
                    continuation.unlock((Object) null);
                    return unit5;
                case 5:
                    continuation = c02061.L$1$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    Unit unit6 = Unit.INSTANCE;
                    continuation.unlock((Object) null);
                    return unit6;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            continuation.unlock((Object) null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x00a3 A[Catch: all -> 0x02b3, TryCatch #0 {all -> 0x02b3, blocks: (B:15:0x009c, B:17:0x00a3, B:19:0x00b4, B:26:0x00fe, B:29:0x0117, B:33:0x0125, B:40:0x016d, B:48:0x018f, B:54:0x020c, B:56:0x0218, B:59:0x0229, B:65:0x0298, B:28:0x010a, B:25:0x00f7, B:39:0x0166, B:53:0x0207, B:64:0x0293), top: B:75:0x0042, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:22:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:31:0x0120  */
    /* JADX WARN: Code duplicated, block: B:32:0x0124  */
    /* JADX WARN: Code duplicated, block: B:36:0x0150  */
    /* JADX WARN: Code duplicated, block: B:42:0x0181  */
    /* JADX WARN: Code duplicated, block: B:45:0x0188  */
    /* JADX WARN: Code duplicated, block: B:59:0x0229 A[Catch: all -> 0x02b3, TRY_LEAVE, TryCatch #0 {all -> 0x02b3, blocks: (B:15:0x009c, B:17:0x00a3, B:19:0x00b4, B:26:0x00fe, B:29:0x0117, B:33:0x0125, B:40:0x016d, B:48:0x018f, B:54:0x020c, B:56:0x0218, B:59:0x0229, B:65:0x0298, B:28:0x010a, B:25:0x00f7, B:39:0x0166, B:53:0x0207, B:64:0x0293), top: B:75:0x0042, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x026c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object ensureTokenLoaded(Continuation<? super String> continuation) {
        C02091 c02091;
        Object obj;
        String resolvedToken;
        String str;
        String secureToken;
        String legacyToken;
        DataStore<Preferences> dataStore;
        AuthRepositoryImpl$ensureTokenLoaded$2$2 authRepositoryImpl$ensureTokenLoaded$2$2;
        C02091 c02092;
        Object objFirst;
        String str2;
        Object obj2;
        Object obj3;
        Object token;
        if (continuation instanceof C02091) {
            C02091 c02093 = (C02091) continuation;
            c02091 = c02093;
            if ((c02093.label & Integer.MIN_VALUE) != 0) {
                c02091.label -= Integer.MIN_VALUE;
            } else {
                c02091 = new C02091(continuation);
            }
        } else {
            c02091 = new C02091(continuation);
        }
        Object $result = c02091.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                try {
                    switch (c02091.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            Continuation<? super String> continuation2 = this.tokenLoadMutex;
                            continuation = continuation2;
                            C02091 c02094 = c02091;
                            c02094.L$0$5f790d9c = continuation;
                            c02091.label = 1;
                            if (continuation2.lock((Object) null, c02094) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            if (!this.tokenLoaded) {
                                str = (String) this.tokenState.getValue();
                            } else {
                                Result.Companion companion = Result.Companion;
                                AuthRepositoryImpl $this$ensureTokenLoaded_u24lambda_u240_u240 = this;
                                SecureTokenStore secureTokenStore = $this$ensureTokenLoaded_u24lambda_u240_u240.secureTokenStore;
                                C02091 c02095 = c02091;
                                c02095.L$0$5f790d9c = continuation;
                                c02091.L$1 = SpillingKt.nullOutSpilledVariable($this$ensureTokenLoaded_u24lambda_u240_u240);
                                c02091.label = 2;
                                token = secureTokenStore.getToken(c02095);
                                if (token == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                obj = Result.constructor-impl((String) token);
                                obj2 = obj;
                                if (Result.isFailure-impl(obj2)) {
                                    obj3 = null;
                                } else {
                                    obj3 = obj2;
                                }
                                secureToken = (String) obj3;
                                Flow data = this.dataStore.getData();
                                C02091 c02096 = c02091;
                                c02096.L$0$5f790d9c = continuation;
                                c02091.L$1 = secureToken;
                                c02091.label = 3;
                                objFirst = FlowKt.first(data, c02096);
                                if (objFirst == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                legacyToken = (String) ((Preferences) objFirst).get(KEY_TOKEN);
                                str2 = secureToken;
                                if (str2 == null) {
                                    str2 = legacyToken;
                                }
                                resolvedToken = str2;
                                if (secureToken != null && legacyToken != null) {
                                    Result.Companion companion2 = Result.Companion;
                                    AuthRepositoryImpl $this$ensureTokenLoaded_u24lambda_u240_u241 = this;
                                    SecureTokenStore secureTokenStore2 = $this$ensureTokenLoaded_u24lambda_u240_u241.secureTokenStore;
                                    C02091 c02097 = c02091;
                                    c02097.L$0$5f790d9c = continuation;
                                    c02091.L$1 = legacyToken;
                                    c02091.L$2 = resolvedToken;
                                    c02091.L$3 = SpillingKt.nullOutSpilledVariable(secureToken);
                                    c02091.L$4 = SpillingKt.nullOutSpilledVariable($this$ensureTokenLoaded_u24lambda_u240_u241);
                                    c02091.label = 4;
                                    if (secureTokenStore2.saveToken$176a1fff(legacyToken, c02097) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    Result.constructor-impl(Unit.INSTANCE);
                                    if (legacyToken != null) {
                                        dataStore = this.dataStore;
                                        authRepositoryImpl$ensureTokenLoaded$2$2 = new AuthRepositoryImpl$ensureTokenLoaded$2$2(null);
                                        c02092 = c02091;
                                        c02092.L$0$5f790d9c = continuation;
                                        c02091.L$1 = SpillingKt.nullOutSpilledVariable(legacyToken);
                                        c02091.L$2 = resolvedToken;
                                        c02091.L$3 = SpillingKt.nullOutSpilledVariable(secureToken);
                                        c02091.L$4 = null;
                                        c02091.label = 5;
                                        if (PreferencesKt.edit(dataStore, authRepositoryImpl$ensureTokenLoaded$2$2, c02092) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                    }
                                } else if (legacyToken != null) {
                                    dataStore = this.dataStore;
                                    authRepositoryImpl$ensureTokenLoaded$2$2 = new AuthRepositoryImpl$ensureTokenLoaded$2$2(null);
                                    c02092 = c02091;
                                    c02092.L$0$5f790d9c = continuation;
                                    c02091.L$1 = SpillingKt.nullOutSpilledVariable(legacyToken);
                                    c02091.L$2 = resolvedToken;
                                    c02091.L$3 = SpillingKt.nullOutSpilledVariable(secureToken);
                                    c02091.L$4 = null;
                                    c02091.label = 5;
                                    if (PreferencesKt.edit(dataStore, authRepositoryImpl$ensureTokenLoaded$2$2, c02092) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                                this.tokenState.setValue(resolvedToken);
                                this.tokenLoaded = true;
                                str = resolvedToken;
                            }
                            String str3 = str;
                            continuation.unlock((Object) null);
                            return str3;
                        case 1:
                            continuation = c02091.L$0$5f790d9c;
                            ResultKt.throwOnFailure($result);
                            if (!this.tokenLoaded) {
                                Result.Companion companion3 = Result.Companion;
                                AuthRepositoryImpl $this$ensureTokenLoaded_u24lambda_u240_u242 = this;
                                SecureTokenStore secureTokenStore3 = $this$ensureTokenLoaded_u24lambda_u240_u242.secureTokenStore;
                                C02091 c02098 = c02091;
                                c02098.L$0$5f790d9c = continuation;
                                c02091.L$1 = SpillingKt.nullOutSpilledVariable($this$ensureTokenLoaded_u24lambda_u240_u242);
                                c02091.label = 2;
                                token = secureTokenStore3.getToken(c02098);
                                if (token == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                obj = Result.constructor-impl((String) token);
                                obj2 = obj;
                                if (Result.isFailure-impl(obj2)) {
                                    obj3 = null;
                                } else {
                                    obj3 = obj2;
                                }
                                secureToken = (String) obj3;
                                Flow data2 = this.dataStore.getData();
                                C02091 c02099 = c02091;
                                c02099.L$0$5f790d9c = continuation;
                                c02091.L$1 = secureToken;
                                c02091.label = 3;
                                objFirst = FlowKt.first(data2, c02099);
                                if (objFirst == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                legacyToken = (String) ((Preferences) objFirst).get(KEY_TOKEN);
                                str2 = secureToken;
                                if (str2 == null) {
                                    str2 = legacyToken;
                                }
                                resolvedToken = str2;
                                if (secureToken != null) {
                                }
                                if (legacyToken != null) {
                                    dataStore = this.dataStore;
                                    authRepositoryImpl$ensureTokenLoaded$2$2 = new AuthRepositoryImpl$ensureTokenLoaded$2$2(null);
                                    c02092 = c02091;
                                    c02092.L$0$5f790d9c = continuation;
                                    c02091.L$1 = SpillingKt.nullOutSpilledVariable(legacyToken);
                                    c02091.L$2 = resolvedToken;
                                    c02091.L$3 = SpillingKt.nullOutSpilledVariable(secureToken);
                                    c02091.L$4 = null;
                                    c02091.label = 5;
                                    if (PreferencesKt.edit(dataStore, authRepositoryImpl$ensureTokenLoaded$2$2, c02092) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                                this.tokenState.setValue(resolvedToken);
                                this.tokenLoaded = true;
                                str = resolvedToken;
                                break;
                            } else {
                                str = (String) this.tokenState.getValue();
                            }
                            String str4 = str;
                            continuation.unlock((Object) null);
                            return str4;
                        case 2:
                            continuation = c02091.L$0$5f790d9c;
                            ResultKt.throwOnFailure($result);
                            token = $result;
                            obj = Result.constructor-impl((String) token);
                            obj2 = obj;
                            if (Result.isFailure-impl(obj2)) {
                                obj3 = null;
                            } else {
                                obj3 = obj2;
                            }
                            secureToken = (String) obj3;
                            Flow data3 = this.dataStore.getData();
                            C02091 c020910 = c02091;
                            c020910.L$0$5f790d9c = continuation;
                            c02091.L$1 = secureToken;
                            c02091.label = 3;
                            objFirst = FlowKt.first(data3, c020910);
                            if (objFirst == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            legacyToken = (String) ((Preferences) objFirst).get(KEY_TOKEN);
                            str2 = secureToken;
                            if (str2 == null) {
                                str2 = legacyToken;
                            }
                            resolvedToken = str2;
                            if (secureToken != null) {
                                break;
                            }
                            if (legacyToken != null) {
                                dataStore = this.dataStore;
                                authRepositoryImpl$ensureTokenLoaded$2$2 = new AuthRepositoryImpl$ensureTokenLoaded$2$2(null);
                                c02092 = c02091;
                                c02092.L$0$5f790d9c = continuation;
                                c02091.L$1 = SpillingKt.nullOutSpilledVariable(legacyToken);
                                c02091.L$2 = resolvedToken;
                                c02091.L$3 = SpillingKt.nullOutSpilledVariable(secureToken);
                                c02091.L$4 = null;
                                c02091.label = 5;
                                if (PreferencesKt.edit(dataStore, authRepositoryImpl$ensureTokenLoaded$2$2, c02092) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            this.tokenState.setValue(resolvedToken);
                            this.tokenLoaded = true;
                            str = resolvedToken;
                            String str5 = str;
                            continuation.unlock((Object) null);
                            return str5;
                        case 3:
                            secureToken = (String) c02091.L$1;
                            continuation = c02091.L$0$5f790d9c;
                            ResultKt.throwOnFailure($result);
                            objFirst = $result;
                            legacyToken = (String) ((Preferences) objFirst).get(KEY_TOKEN);
                            str2 = secureToken;
                            if (str2 == null) {
                                str2 = legacyToken;
                            }
                            resolvedToken = str2;
                            if (secureToken != null) {
                                break;
                            }
                            if (legacyToken != null) {
                                dataStore = this.dataStore;
                                authRepositoryImpl$ensureTokenLoaded$2$2 = new AuthRepositoryImpl$ensureTokenLoaded$2$2(null);
                                c02092 = c02091;
                                c02092.L$0$5f790d9c = continuation;
                                c02091.L$1 = SpillingKt.nullOutSpilledVariable(legacyToken);
                                c02091.L$2 = resolvedToken;
                                c02091.L$3 = SpillingKt.nullOutSpilledVariable(secureToken);
                                c02091.L$4 = null;
                                c02091.label = 5;
                                if (PreferencesKt.edit(dataStore, authRepositoryImpl$ensureTokenLoaded$2$2, c02092) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            this.tokenState.setValue(resolvedToken);
                            this.tokenLoaded = true;
                            str = resolvedToken;
                            String str6 = str;
                            continuation.unlock((Object) null);
                            return str6;
                        case 4:
                            secureToken = (String) c02091.L$3;
                            resolvedToken = (String) c02091.L$2;
                            legacyToken = (String) c02091.L$1;
                            continuation = c02091.L$0$5f790d9c;
                            ResultKt.throwOnFailure($result);
                            Result.constructor-impl(Unit.INSTANCE);
                            if (legacyToken != null) {
                                dataStore = this.dataStore;
                                authRepositoryImpl$ensureTokenLoaded$2$2 = new AuthRepositoryImpl$ensureTokenLoaded$2$2(null);
                                c02092 = c02091;
                                c02092.L$0$5f790d9c = continuation;
                                c02091.L$1 = SpillingKt.nullOutSpilledVariable(legacyToken);
                                c02091.L$2 = resolvedToken;
                                c02091.L$3 = SpillingKt.nullOutSpilledVariable(secureToken);
                                c02091.L$4 = null;
                                c02091.label = 5;
                                if (PreferencesKt.edit(dataStore, authRepositoryImpl$ensureTokenLoaded$2$2, c02092) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            this.tokenState.setValue(resolvedToken);
                            this.tokenLoaded = true;
                            str = resolvedToken;
                            String str7 = str;
                            continuation.unlock((Object) null);
                            return str7;
                        case 5:
                            resolvedToken = (String) c02091.L$2;
                            continuation = c02091.L$0$5f790d9c;
                            ResultKt.throwOnFailure($result);
                            this.tokenState.setValue(resolvedToken);
                            this.tokenLoaded = true;
                            str = resolvedToken;
                            String str8 = str;
                            continuation.unlock((Object) null);
                            return str8;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (Throwable th) {
                    Result.Companion companion4 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                Result.Companion companion5 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th2));
            }
        } catch (Throwable th3) {
            continuation.unlock((Object) null);
            throw th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Preferences.Key<String> localFrameKey(int userId) {
        return PreferencesKeys.stringKey("local_avatar_frame_" + userId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Preferences.Key<String> localNameColorKey(int userId) {
        return PreferencesKeys.stringKey("local_profile_name_color_" + userId);
    }

    private final ProfileAppearance readLocalFreeAppearance(Preferences prefs, int userId) {
        String str = (String) prefs.get(localFrameKey(userId));
        if (str == null) {
            str = "none";
        }
        String str2 = (String) prefs.get(localNameColorKey(userId));
        if (str2 == null) {
            str2 = "#FFFFFF";
        }
        return new ProfileAppearance(str, (String) null, CollectionsKt.listOf(str2), (String) null, false, 10).forMembership(false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    private final Object restoreLocalFrame(User user, Continuation<? super User> continuation) {
        C02171 c02171;
        AuthRepositoryImpl authRepositoryImpl;
        User user2;
        Object objFirst;
        if (continuation instanceof C02171) {
            C02171 c02172 = (C02171) continuation;
            c02171 = c02172;
            if ((c02172.label & Integer.MIN_VALUE) != 0) {
                c02171.label -= Integer.MIN_VALUE;
            } else {
                c02171 = new C02171(continuation);
            }
        } else {
            c02171 = new C02171(continuation);
        }
        Object $result = c02171.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c02171.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (user.isPremium() > 0) {
                    return user;
                }
                authRepositoryImpl = this;
                user2 = user;
                Flow data = this.dataStore.getData();
                C02171 c02173 = c02171;
                c02173.L$0$5f790d9c = user;
                c02171.L$1$5f790d9c = user2;
                c02171.L$2$5f790d9c = authRepositoryImpl;
                c02171.I$0 = 0;
                c02171.I$1 = 0;
                c02171.I$2 = 0;
                c02171.label = 1;
                objFirst = FlowKt.first(data, c02173);
                if (objFirst == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                int i = c02171.I$2;
                int i2 = c02171.I$1;
                int i3 = c02171.I$0;
                authRepositoryImpl = c02171.L$2$5f790d9c;
                user2 = c02171.L$1$5f790d9c;
                user = c02171.L$0$5f790d9c;
                ResultKt.throwOnFailure($result);
                objFirst = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return User.copy$default$5a04726d(user2, 0, null, null, null, 0, 0, null, authRepositoryImpl.readLocalFreeAppearance((Preferences) objFirst, user.getId()), 127);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:14:0x003b  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final ProfileAppearance readAppearance(Preferences prefs) {
        int iIntValue;
        Object obj;
        int iIntValue2;
        String str = (String) prefs.get(KEY_USER_PREMIUM);
        if (str != null) {
            Integer intOrNull = StringsKt.toIntOrNull(str);
            if (intOrNull != null) {
                iIntValue = intOrNull.intValue();
            } else {
                iIntValue = 0;
            }
        } else {
            iIntValue = 0;
        }
        if (iIntValue <= 0) {
            String str2 = (String) prefs.get(KEY_USER_ID);
            if (str2 != null) {
                Integer intOrNull2 = StringsKt.toIntOrNull(str2);
                if (intOrNull2 != null) {
                    iIntValue2 = intOrNull2.intValue();
                } else {
                    iIntValue2 = 0;
                }
            } else {
                iIntValue2 = 0;
            }
            int userId = iIntValue2;
            return readLocalFreeAppearance(prefs, userId);
        }
        try {
            Result.Companion companion = Result.Companion;
            AuthRepositoryImpl authRepositoryImpl = this;
            Json json = AUTH_JSON;
            DeserializationStrategy deserializationStrategySerializer = ProfileAppearance.INSTANCE.serializer();
            String str3 = (String) prefs.get(KEY_USER_APPEARANCE);
            if (str3 == null) {
                str3 = "{}";
            }
            obj = Result.constructor-impl(((ProfileAppearance) json.decodeFromString(deserializationStrategySerializer, str3)).normalized());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Object obj2 = obj;
        return (ProfileAppearance) (Result.isFailure-impl(obj2) ? new ProfileAppearance((String) null, (String) null, (List) null, (String) null, false, 31) : obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0095 A[Catch: all -> 0x014c, TryCatch #1 {all -> 0x014c, Throwable -> 0x010e, blocks: (B:15:0x008e, B:17:0x0095, B:18:0x00a4, B:19:0x00ab, B:26:0x0104, B:29:0x011b, B:33:0x012b, B:28:0x010f, B:25:0x00ff), top: B:43:0x0041 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x00a4 A[Catch: all -> 0x014c, TryCatch #1 {all -> 0x014c, Throwable -> 0x010e, blocks: (B:15:0x008e, B:17:0x0095, B:18:0x00a4, B:19:0x00ab, B:26:0x0104, B:29:0x011b, B:33:0x012b, B:28:0x010f, B:25:0x00ff), top: B:43:0x0041 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:31:0x0126  */
    /* JADX WARN: Code duplicated, block: B:32:0x012a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object ensurePremiumEntitlementLoaded(Continuation<? super String> continuation) {
        C02081 c02081;
        Object obj;
        Object obj2;
        Object obj3;
        String str;
        MutableStateFlow<String> mutableStateFlow;
        Object secret$176a1fff;
        if (continuation instanceof C02081) {
            C02081 c02082 = (C02081) continuation;
            c02081 = c02082;
            if ((c02082.label & Integer.MIN_VALUE) != 0) {
                c02081.label -= Integer.MIN_VALUE;
            } else {
                c02081 = new C02081(continuation);
            }
        } else {
            c02081 = new C02081(continuation);
        }
        Object $result = c02081.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c02081.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Continuation<? super String> continuation2 = this.tokenLoadMutex;
                    continuation = continuation2;
                    C02081 c02083 = c02081;
                    c02083.L$0$5f790d9c = continuation;
                    c02081.label = 1;
                    if (continuation2.lock((Object) null, c02083) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (this.premiumEntitlementLoaded) {
                        str = (String) this.premiumEntitlementState.getValue();
                    } else {
                        mutableStateFlow = this.premiumEntitlementState;
                        Result.Companion companion = Result.Companion;
                        AuthRepositoryImpl $this$ensurePremiumEntitlementLoaded_u24lambda_u240_u240 = this;
                        SecureTokenStore secureTokenStore = $this$ensurePremiumEntitlementLoaded_u24lambda_u240_u240.secureTokenStore;
                        C02081 c02084 = c02081;
                        c02084.L$0$5f790d9c = continuation;
                        c02081.L$1$5f790d9c = mutableStateFlow;
                        c02081.L$2 = SpillingKt.nullOutSpilledVariable($this$ensurePremiumEntitlementLoaded_u24lambda_u240_u240);
                        c02081.label = 2;
                        secret$176a1fff = secureTokenStore.getSecret$176a1fff(PREMIUM_ENTITLEMENT_SECRET, c02084);
                        if (secret$176a1fff == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj = Result.constructor-impl((String) secret$176a1fff);
                        obj2 = obj;
                        MutableStateFlow<String> mutableStateFlow2 = mutableStateFlow;
                        if (Result.isFailure-impl(obj2)) {
                            obj3 = null;
                        } else {
                            obj3 = obj2;
                        }
                        mutableStateFlow2.setValue(obj3);
                        this.premiumEntitlementLoaded = true;
                        str = (String) this.premiumEntitlementState.getValue();
                    }
                    String str2 = str;
                    Continuation<? super String> continuation3 = continuation;
                    return str2;
                case 1:
                    continuation = c02081.L$0$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    if (this.premiumEntitlementLoaded) {
                        str = (String) this.premiumEntitlementState.getValue();
                    } else {
                        mutableStateFlow = this.premiumEntitlementState;
                        Result.Companion companion2 = Result.Companion;
                        AuthRepositoryImpl $this$ensurePremiumEntitlementLoaded_u24lambda_u240_u241 = this;
                        SecureTokenStore secureTokenStore2 = $this$ensurePremiumEntitlementLoaded_u24lambda_u240_u241.secureTokenStore;
                        C02081 c02085 = c02081;
                        c02085.L$0$5f790d9c = continuation;
                        c02081.L$1$5f790d9c = mutableStateFlow;
                        c02081.L$2 = SpillingKt.nullOutSpilledVariable($this$ensurePremiumEntitlementLoaded_u24lambda_u240_u241);
                        c02081.label = 2;
                        secret$176a1fff = secureTokenStore2.getSecret$176a1fff(PREMIUM_ENTITLEMENT_SECRET, c02085);
                        if (secret$176a1fff == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj = Result.constructor-impl((String) secret$176a1fff);
                        obj2 = obj;
                        MutableStateFlow<String> mutableStateFlow3 = mutableStateFlow;
                        if (Result.isFailure-impl(obj2)) {
                            obj3 = null;
                        } else {
                            obj3 = obj2;
                        }
                        mutableStateFlow3.setValue(obj3);
                        this.premiumEntitlementLoaded = true;
                        str = (String) this.premiumEntitlementState.getValue();
                    }
                    String str3 = str;
                    Continuation<? super String> continuation4 = continuation;
                    return str3;
                case 2:
                    mutableStateFlow = c02081.L$1$5f790d9c;
                    continuation = c02081.L$0$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    secret$176a1fff = $result;
                    obj = Result.constructor-impl((String) secret$176a1fff);
                    obj2 = obj;
                    MutableStateFlow<String> mutableStateFlow4 = mutableStateFlow;
                    if (Result.isFailure-impl(obj2)) {
                        obj3 = null;
                    } else {
                        obj3 = obj2;
                    }
                    mutableStateFlow4.setValue(obj3);
                    this.premiumEntitlementLoaded = true;
                    str = (String) this.premiumEntitlementState.getValue();
                    String str4 = str;
                    Continuation<? super String> continuation5 = continuation;
                    return str4;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            Result.Companion companion3 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        } finally {
            continuation.unlock((Object) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    private final Object savePremiumEntitlement(String value, Continuation<? super Unit> continuation) {
        C02221 c02221;
        if (continuation instanceof C02221) {
            C02221 c02222 = (C02221) continuation;
            c02221 = c02222;
            if ((c02222.label & Integer.MIN_VALUE) != 0) {
                c02221.label -= Integer.MIN_VALUE;
            } else {
                c02221 = new C02221(continuation);
            }
        } else {
            c02221 = new C02221(continuation);
        }
        Object $result = c02221.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c02221.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String str = value;
                if (str == null || StringsKt.isBlank(str)) {
                    SecureTokenStore secureTokenStore = this.secureTokenStore;
                    C02221 c02223 = c02221;
                    c02223.L$0 = SpillingKt.nullOutSpilledVariable(value);
                    c02221.label = 1;
                    if (secureTokenStore.clearSecret$176a1fff(PREMIUM_ENTITLEMENT_SECRET, c02223) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.premiumEntitlementState.setValue((Object) null);
                    BaseLogger baseLogger = this.log;
                    baseLogger.getTag();
                    BaseLogger this_$iv$iv = baseLogger;
                    this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info);
                    this.premiumEntitlementLoaded = true;
                    return Unit.INSTANCE;
                }
                SecureTokenStore secureTokenStore2 = this.secureTokenStore;
                C02221 c02224 = c02221;
                c02224.L$0 = value;
                c02221.label = 2;
                if (secureTokenStore2.saveSecret(PREMIUM_ENTITLEMENT_SECRET, value, c02224) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.premiumEntitlementState.setValue(value);
                BaseLogger baseLogger2 = this.log;
                baseLogger2.getTag();
                BaseLogger this_$iv$iv2 = baseLogger2;
                this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Info);
                this.premiumEntitlementLoaded = true;
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure($result);
                this.premiumEntitlementState.setValue((Object) null);
                BaseLogger baseLogger3 = this.log;
                baseLogger3.getTag();
                BaseLogger this_$iv$iv3 = baseLogger3;
                this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Info);
                this.premiumEntitlementLoaded = true;
                return Unit.INSTANCE;
            case 2:
                value = (String) c02221.L$0;
                ResultKt.throwOnFailure($result);
                this.premiumEntitlementState.setValue(value);
                BaseLogger baseLogger4 = this.log;
                baseLogger4.getTag();
                BaseLogger this_$iv$iv4 = baseLogger4;
                this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Info);
                this.premiumEntitlementLoaded = true;
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:111:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:117:0x062c A[Catch: all -> 0x0777, Throwable -> 0x0a54, TRY_LEAVE, TryCatch #3 {all -> 0x0777, blocks: (B:103:0x04b6, B:109:0x056c, B:115:0x0622, B:117:0x062c, B:124:0x072a, B:126:0x073a, B:128:0x0741, B:138:0x0763, B:108:0x0567, B:114:0x061d, B:123:0x0723), top: B:192:0x0042, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:126:0x073a A[Catch: all -> 0x0777, Throwable -> 0x0a54, TryCatch #3 {all -> 0x0777, blocks: (B:103:0x04b6, B:109:0x056c, B:115:0x0622, B:117:0x062c, B:124:0x072a, B:126:0x073a, B:128:0x0741, B:138:0x0763, B:108:0x0567, B:114:0x061d, B:123:0x0723), top: B:192:0x0042, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x0741 A[Catch: all -> 0x0777, Throwable -> 0x0a54, TryCatch #3 {all -> 0x0777, blocks: (B:103:0x04b6, B:109:0x056c, B:115:0x0622, B:117:0x062c, B:124:0x072a, B:126:0x073a, B:128:0x0741, B:138:0x0763, B:108:0x0567, B:114:0x061d, B:123:0x0723), top: B:192:0x0042, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x0747  */
    /* JADX WARN: Code duplicated, block: B:131:0x074c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0750  */
    /* JADX WARN: Code duplicated, block: B:135:0x0758  */
    /* JADX WARN: Code duplicated, block: B:136:0x075d  */
    /* JADX WARN: Code duplicated, block: B:137:0x0761  */
    /* JADX WARN: Code duplicated, block: B:147:0x07e0  */
    /* JADX WARN: Code duplicated, block: B:153:0x0877  */
    /* JADX WARN: Code duplicated, block: B:160:0x0916  */
    /* JADX WARN: Code duplicated, block: B:166:0x0973 A[Catch: all -> 0x0a40, Throwable -> 0x0a54, TryCatch #0 {all -> 0x0a40, blocks: (B:151:0x082b, B:157:0x08c2, B:164:0x0963, B:166:0x0973, B:168:0x097a, B:173:0x0991, B:179:0x0a27, B:156:0x08bd, B:163:0x095c, B:178:0x0a22), top: B:192:0x0042, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x097a A[Catch: all -> 0x0a40, Throwable -> 0x0a54, TryCatch #0 {all -> 0x0a40, blocks: (B:151:0x082b, B:157:0x08c2, B:164:0x0963, B:166:0x0973, B:168:0x097a, B:173:0x0991, B:179:0x0a27, B:156:0x08bd, B:163:0x095c, B:178:0x0a22), top: B:192:0x0042, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x0980  */
    /* JADX WARN: Code duplicated, block: B:171:0x0985  */
    /* JADX WARN: Code duplicated, block: B:173:0x0991 A[Catch: all -> 0x0a40, Throwable -> 0x0a54, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0a40, blocks: (B:151:0x082b, B:157:0x08c2, B:164:0x0963, B:166:0x0973, B:168:0x097a, B:173:0x0991, B:179:0x0a27, B:156:0x08bd, B:163:0x095c, B:178:0x0a22), top: B:192:0x0042, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x09de  */
    /* JADX WARN: Code duplicated, block: B:19:0x012f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0191  */
    /* JADX WARN: Code duplicated, block: B:32:0x01cf A[Catch: all -> 0x01fa, Throwable -> 0x0a54, TryCatch #4 {all -> 0x01fa, blocks: (B:17:0x0102, B:23:0x015c, B:30:0x01bf, B:32:0x01cf, B:34:0x01d6, B:39:0x01ec, B:22:0x0157, B:29:0x01b8), top: B:192:0x0042, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x01d6 A[Catch: all -> 0x01fa, Throwable -> 0x0a54, TryCatch #4 {all -> 0x01fa, blocks: (B:17:0x0102, B:23:0x015c, B:30:0x01bf, B:32:0x01cf, B:34:0x01d6, B:39:0x01ec, B:22:0x0157, B:29:0x01b8), top: B:192:0x0042, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:37:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:39:0x01ec A[Catch: all -> 0x01fa, Throwable -> 0x0a54, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x01fa, blocks: (B:17:0x0102, B:23:0x015c, B:30:0x01bf, B:32:0x01cf, B:34:0x01d6, B:39:0x01ec, B:22:0x0157, B:29:0x01b8), top: B:192:0x0042, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x022c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0260 A[Catch: Throwable -> 0x0a54, TryCatch #5 {Throwable -> 0x0a54, blocks: (B:11:0x0093, B:17:0x0102, B:23:0x015c, B:30:0x01bf, B:32:0x01cf, B:34:0x01d6, B:38:0x01e2, B:185:0x0a4d, B:39:0x01ec, B:40:0x01f1, B:44:0x0204, B:50:0x0246, B:52:0x0260, B:68:0x02c9, B:55:0x0285, B:57:0x029b, B:59:0x02aa, B:71:0x02df, B:78:0x0345, B:145:0x0785, B:151:0x082b, B:157:0x08c2, B:164:0x0963, B:166:0x0973, B:168:0x097a, B:172:0x0987, B:173:0x0991, B:179:0x0a27, B:180:0x0a37, B:182:0x0a41, B:183:0x0a4a, B:80:0x0352, B:87:0x03cd, B:89:0x03cf, B:91:0x03da, B:144:0x0784, B:95:0x03ea, B:97:0x03f3, B:103:0x04b6, B:109:0x056c, B:115:0x0622, B:117:0x062c, B:124:0x072a, B:126:0x073a, B:128:0x0741, B:138:0x0763, B:139:0x076e, B:141:0x0778, B:142:0x0781, B:42:0x01fb, B:43:0x0203, B:16:0x00fd, B:22:0x0157, B:29:0x01b8, B:49:0x0241, B:77:0x033e, B:85:0x03c6, B:102:0x04b1, B:108:0x0567, B:114:0x061d, B:123:0x0723, B:150:0x0826, B:156:0x08bd, B:163:0x095c, B:178:0x0a22), top: B:192:0x0042, inners: #0, #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0282  */
    /* JADX WARN: Code duplicated, block: B:55:0x0285 A[Catch: Throwable -> 0x0a54, TryCatch #5 {Throwable -> 0x0a54, blocks: (B:11:0x0093, B:17:0x0102, B:23:0x015c, B:30:0x01bf, B:32:0x01cf, B:34:0x01d6, B:38:0x01e2, B:185:0x0a4d, B:39:0x01ec, B:40:0x01f1, B:44:0x0204, B:50:0x0246, B:52:0x0260, B:68:0x02c9, B:55:0x0285, B:57:0x029b, B:59:0x02aa, B:71:0x02df, B:78:0x0345, B:145:0x0785, B:151:0x082b, B:157:0x08c2, B:164:0x0963, B:166:0x0973, B:168:0x097a, B:172:0x0987, B:173:0x0991, B:179:0x0a27, B:180:0x0a37, B:182:0x0a41, B:183:0x0a4a, B:80:0x0352, B:87:0x03cd, B:89:0x03cf, B:91:0x03da, B:144:0x0784, B:95:0x03ea, B:97:0x03f3, B:103:0x04b6, B:109:0x056c, B:115:0x0622, B:117:0x062c, B:124:0x072a, B:126:0x073a, B:128:0x0741, B:138:0x0763, B:139:0x076e, B:141:0x0778, B:142:0x0781, B:42:0x01fb, B:43:0x0203, B:16:0x00fd, B:22:0x0157, B:29:0x01b8, B:49:0x0241, B:77:0x033e, B:85:0x03c6, B:102:0x04b1, B:108:0x0567, B:114:0x061d, B:123:0x0723, B:150:0x0826, B:156:0x08bd, B:163:0x095c, B:178:0x0a22), top: B:192:0x0042, inners: #0, #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x029b A[Catch: Throwable -> 0x0a54, TryCatch #5 {Throwable -> 0x0a54, blocks: (B:11:0x0093, B:17:0x0102, B:23:0x015c, B:30:0x01bf, B:32:0x01cf, B:34:0x01d6, B:38:0x01e2, B:185:0x0a4d, B:39:0x01ec, B:40:0x01f1, B:44:0x0204, B:50:0x0246, B:52:0x0260, B:68:0x02c9, B:55:0x0285, B:57:0x029b, B:59:0x02aa, B:71:0x02df, B:78:0x0345, B:145:0x0785, B:151:0x082b, B:157:0x08c2, B:164:0x0963, B:166:0x0973, B:168:0x097a, B:172:0x0987, B:173:0x0991, B:179:0x0a27, B:180:0x0a37, B:182:0x0a41, B:183:0x0a4a, B:80:0x0352, B:87:0x03cd, B:89:0x03cf, B:91:0x03da, B:144:0x0784, B:95:0x03ea, B:97:0x03f3, B:103:0x04b6, B:109:0x056c, B:115:0x0622, B:117:0x062c, B:124:0x072a, B:126:0x073a, B:128:0x0741, B:138:0x0763, B:139:0x076e, B:141:0x0778, B:142:0x0781, B:42:0x01fb, B:43:0x0203, B:16:0x00fd, B:22:0x0157, B:29:0x01b8, B:49:0x0241, B:77:0x033e, B:85:0x03c6, B:102:0x04b1, B:108:0x0567, B:114:0x061d, B:123:0x0723, B:150:0x0826, B:156:0x08bd, B:163:0x095c, B:178:0x0a22), top: B:192:0x0042, inners: #0, #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:64:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:68:0x02c9 A[Catch: Throwable -> 0x0a54, TryCatch #5 {Throwable -> 0x0a54, blocks: (B:11:0x0093, B:17:0x0102, B:23:0x015c, B:30:0x01bf, B:32:0x01cf, B:34:0x01d6, B:38:0x01e2, B:185:0x0a4d, B:39:0x01ec, B:40:0x01f1, B:44:0x0204, B:50:0x0246, B:52:0x0260, B:68:0x02c9, B:55:0x0285, B:57:0x029b, B:59:0x02aa, B:71:0x02df, B:78:0x0345, B:145:0x0785, B:151:0x082b, B:157:0x08c2, B:164:0x0963, B:166:0x0973, B:168:0x097a, B:172:0x0987, B:173:0x0991, B:179:0x0a27, B:180:0x0a37, B:182:0x0a41, B:183:0x0a4a, B:80:0x0352, B:87:0x03cd, B:89:0x03cf, B:91:0x03da, B:144:0x0784, B:95:0x03ea, B:97:0x03f3, B:103:0x04b6, B:109:0x056c, B:115:0x0622, B:117:0x062c, B:124:0x072a, B:126:0x073a, B:128:0x0741, B:138:0x0763, B:139:0x076e, B:141:0x0778, B:142:0x0781, B:42:0x01fb, B:43:0x0203, B:16:0x00fd, B:22:0x0157, B:29:0x01b8, B:49:0x0241, B:77:0x033e, B:85:0x03c6, B:102:0x04b1, B:108:0x0567, B:114:0x061d, B:123:0x0723, B:150:0x0826, B:156:0x08bd, B:163:0x095c, B:178:0x0a22), top: B:192:0x0042, inners: #0, #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0316  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [com.darkdeveloper.kawaiianimes.data.remote.api.ApiException] */
    /* JADX WARN: Type inference failed for: r0v355 */
    /* JADX WARN: Type inference failed for: r0v366 */
    /* JADX WARN: Type inference failed for: r0v378, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v415 */
    /* JADX WARN: Type inference failed for: r0v417, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v431 */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v36 */
    /* JADX WARN: Type inference failed for: r11v37 */
    /* JADX WARN: Type inference failed for: r11v38 */
    /* JADX WARN: Type inference failed for: r11v39 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX INFO: renamed from: renewPremiumIfNeeded-gIAlu-s, reason: not valid java name */
    public final Object m247renewPremiumIfNeededgIAlus(SessionSnapshot sessionSnapshot, Continuation<? super Result<String>> continuation) {
        AuthRepositoryImpl$renewPremiumIfNeeded$1 authRepositoryImpl$renewPremiumIfNeeded$1;
        ApiException apiException;
        boolean z;
        PremiumSessionStatus premiumDeviceConflict;
        Mutex mutex;
        AuthRepositoryImpl$renewPremiumIfNeeded$1 authRepositoryImpl$renewPremiumIfNeeded$2;
        Object obj;
        PremiumSessionStatus premiumSessionStatus;
        MutableStateFlow<PremiumSessionStatus> mutableStateFlow;
        MutableStateFlow<PremiumSessionStatus> mutableStateFlow2;
        PremiumSessionStatus premiumSessionStatus2;
        Object objFirst;
        String str;
        int iIntValue;
        boolean z2;
        boolean z3;
        Integer intOrNull;
        Long l;
        String str2;
        PremiumSessionStatus premiumSessionStatus3;
        AuthRepositoryImpl$renewPremiumIfNeeded$1 authRepositoryImpl$renewPremiumIfNeeded$3;
        Mutex mutex2;
        ?? r11;
        AuthRepositoryImpl$renewPremiumIfNeeded$1 authRepositoryImpl$renewPremiumIfNeeded$4;
        ?? r12;
        Object objFirst2;
        ?? r13;
        ?? r14;
        Object objRenewPremiumEntitlement;
        Mutex mutex3;
        Object objFirst3;
        AuthRepositoryImpl$renewPremiumIfNeeded$1 authRepositoryImpl$renewPremiumIfNeeded$5;
        ?? r0;
        String str3;
        int iIntValue2;
        String str4;
        AuthRepositoryImpl$renewPremiumIfNeeded$1 authRepositoryImpl$renewPremiumIfNeeded$6;
        Integer intOrNull2;
        AuthRepositoryImpl$renewPremiumIfNeeded$1 authRepositoryImpl$renewPremiumIfNeeded$7;
        Long lNowEpochSeconds;
        long jLongValue;
        PremiumEntitlementClaims premiumEntitlementClaimsAuthenticate$KawaiiAnimesKMP_composeApp;
        boolean z4;
        PremiumEntitlementClaims premiumEntitlementClaims;
        String str5;
        int iIntValue3;
        AuthRepositoryImpl$renewPremiumIfNeeded$1 authRepositoryImpl$renewPremiumIfNeeded$8;
        Integer intOrNull3;
        AuthRepositoryImpl$renewPremiumIfNeeded$1 authRepositoryImpl$renewPremiumIfNeeded$9;
        if (continuation instanceof AuthRepositoryImpl$renewPremiumIfNeeded$1) {
            AuthRepositoryImpl$renewPremiumIfNeeded$1 authRepositoryImpl$renewPremiumIfNeeded$10 = (AuthRepositoryImpl$renewPremiumIfNeeded$1) continuation;
            authRepositoryImpl$renewPremiumIfNeeded$1 = authRepositoryImpl$renewPremiumIfNeeded$10;
            if ((authRepositoryImpl$renewPremiumIfNeeded$10.label & Integer.MIN_VALUE) != 0) {
                authRepositoryImpl$renewPremiumIfNeeded$1.label -= Integer.MIN_VALUE;
            } else {
                authRepositoryImpl$renewPremiumIfNeeded$1 = new AuthRepositoryImpl$renewPremiumIfNeeded$1(this, continuation);
            }
        } else {
            authRepositoryImpl$renewPremiumIfNeeded$1 = new AuthRepositoryImpl$renewPremiumIfNeeded$1(this, continuation);
        }
        Object obj2 = authRepositoryImpl$renewPremiumIfNeeded$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? premiumEntitlement = authRepositoryImpl$renewPremiumIfNeeded$1.label;
        try {
            try {
                try {
                    try {
                        try {
                            switch (premiumEntitlement) {
                                case 0:
                                    ResultKt.throwOnFailure(obj2);
                                    Result.Companion companion = Result.Companion;
                                    AuthRepositoryImpl authRepositoryImpl = this;
                                    continuation = authRepositoryImpl;
                                    mutex3 = authRepositoryImpl.tokenLoadMutex;
                                    authRepositoryImpl$renewPremiumIfNeeded$5 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$0 = sessionSnapshot;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = mutex3;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$5);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.label = 1;
                                    if (mutex3.lock((Object) null, authRepositoryImpl$renewPremiumIfNeeded$5) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    authRepositoryImpl$renewPremiumIfNeeded$9 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                    authRepositoryImpl$renewPremiumIfNeeded$9.L$0 = sessionSnapshot;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = mutex3;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$5);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.label = 2;
                                    if (continuation.checkSession(sessionSnapshot, authRepositoryImpl$renewPremiumIfNeeded$9) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    Flow data = continuation.dataStore.getData();
                                    AuthRepositoryImpl$renewPremiumIfNeeded$1 authRepositoryImpl$renewPremiumIfNeeded$11 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                    authRepositoryImpl$renewPremiumIfNeeded$11.L$0 = sessionSnapshot;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = mutex3;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$5);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.label = 3;
                                    objFirst3 = FlowKt.first(data, authRepositoryImpl$renewPremiumIfNeeded$11);
                                    if (objFirst3 == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    str5 = (String) ((Preferences) objFirst3).get(KEY_USER_PREMIUM);
                                    if (str5 != null) {
                                        intOrNull3 = StringsKt.toIntOrNull(str5);
                                        if (intOrNull3 != null) {
                                            iIntValue3 = intOrNull3.intValue();
                                        } else {
                                            iIntValue3 = 0;
                                        }
                                    } else {
                                        iIntValue3 = 0;
                                    }
                                    if (iIntValue3 > 0) {
                                        mutex3.unlock((Object) null);
                                        r0 = 0;
                                    } else {
                                        Unit unit = Unit.INSTANCE;
                                        mutex3.unlock((Object) null);
                                        authRepositoryImpl$renewPremiumIfNeeded$8 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                        authRepositoryImpl$renewPremiumIfNeeded$8.L$0 = sessionSnapshot;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = null;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = null;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.label = 4;
                                        if (continuation.ensurePremiumEntitlementLoaded(authRepositoryImpl$renewPremiumIfNeeded$8) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        str2 = (String) continuation.premiumEntitlementState.getValue();
                                        lNowEpochSeconds = continuation.premiumTime.nowEpochSeconds();
                                        l = lNowEpochSeconds;
                                        if (lNowEpochSeconds != null) {
                                            PremiumEntitlementVerifier premiumEntitlementVerifier = PremiumEntitlementVerifier.INSTANCE;
                                            String token = sessionSnapshot.getToken();
                                            jLongValue = l.longValue();
                                            premiumEntitlementClaimsAuthenticate$KawaiiAnimesKMP_composeApp = premiumEntitlementVerifier.authenticate$KawaiiAnimesKMP_composeApp(str2, token);
                                            if (premiumEntitlementClaimsAuthenticate$KawaiiAnimesKMP_composeApp != null) {
                                                if (premiumEntitlementClaimsAuthenticate$KawaiiAnimesKMP_composeApp.getIat() <= jLongValue + 120 || premiumEntitlementClaimsAuthenticate$KawaiiAnimesKMP_composeApp.getNbf() > jLongValue + 120 || premiumEntitlementClaimsAuthenticate$KawaiiAnimesKMP_composeApp.getExp() <= jLongValue) {
                                                    z4 = false;
                                                } else {
                                                    z4 = true;
                                                }
                                                premiumEntitlementClaims = z4 ? premiumEntitlementClaimsAuthenticate$KawaiiAnimesKMP_composeApp : null;
                                                PremiumEntitlementClaims premiumEntitlementClaims2 = premiumEntitlementClaims;
                                                if (premiumEntitlementClaims == null && premiumEntitlementClaims2.getExp() - l.longValue() > PREMIUM_RENEWAL_WINDOW_SECONDS) {
                                                    r0 = str2;
                                                }
                                            }
                                            PremiumEntitlementClaims premiumEntitlementClaims3 = premiumEntitlementClaims;
                                            if (premiumEntitlementClaims == null) {
                                            }
                                        }
                                        KawaiiApiService kawaiiApiService = continuation.apiService;
                                        String token2 = sessionSnapshot.getToken();
                                        AuthRepositoryImpl$renewPremiumIfNeeded$1 authRepositoryImpl$renewPremiumIfNeeded$12 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                        authRepositoryImpl$renewPremiumIfNeeded$12.L$0 = sessionSnapshot;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = SpillingKt.nullOutSpilledVariable(l);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.label = 5;
                                        objRenewPremiumEntitlement = kawaiiApiService.renewPremiumEntitlement(token2, authRepositoryImpl$renewPremiumIfNeeded$12);
                                        if (objRenewPremiumEntitlement == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        premiumEntitlement = ((PremiumEntitlementResponseDto) objRenewPremiumEntitlement).getPremiumEntitlement();
                                        ?? r15 = premiumEntitlement;
                                        mutex2 = continuation.tokenLoadMutex;
                                        authRepositoryImpl$renewPremiumIfNeeded$4 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$0 = sessionSnapshot;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = r15;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = SpillingKt.nullOutSpilledVariable(l);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = mutex2;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$4);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.label = 11;
                                        r14 = r15;
                                        if (mutex2.lock((Object) null, authRepositoryImpl$renewPremiumIfNeeded$4) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        authRepositoryImpl$renewPremiumIfNeeded$7 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                        authRepositoryImpl$renewPremiumIfNeeded$7.L$0 = SpillingKt.nullOutSpilledVariable(sessionSnapshot);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = r14 == true ? 1 : 0;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = SpillingKt.nullOutSpilledVariable(l);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = mutex2;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$4);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.label = 12;
                                        r13 = r14;
                                        if (continuation.checkSession(sessionSnapshot, authRepositoryImpl$renewPremiumIfNeeded$7) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        Flow data2 = continuation.dataStore.getData();
                                        AuthRepositoryImpl$renewPremiumIfNeeded$1 authRepositoryImpl$renewPremiumIfNeeded$13 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                        authRepositoryImpl$renewPremiumIfNeeded$13.L$0 = SpillingKt.nullOutSpilledVariable(sessionSnapshot);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = r13 == true ? 1 : 0;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = SpillingKt.nullOutSpilledVariable(l);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = mutex2;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$4);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.label = 13;
                                        objFirst2 = FlowKt.first(data2, authRepositoryImpl$renewPremiumIfNeeded$13);
                                        r12 = r13;
                                        if (objFirst2 == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        str3 = (String) ((Preferences) objFirst2).get(KEY_USER_PREMIUM);
                                        if (str3 != null) {
                                            intOrNull2 = StringsKt.toIntOrNull(str3);
                                            if (intOrNull2 != null) {
                                                iIntValue2 = intOrNull2.intValue();
                                            } else {
                                                iIntValue2 = 0;
                                            }
                                        } else {
                                            iIntValue2 = 0;
                                        }
                                        if (iIntValue2 <= 0) {
                                            mutex2.unlock((Object) null);
                                            r0 = 0;
                                        } else {
                                            str4 = r12 == true ? 1 : 0;
                                            authRepositoryImpl$renewPremiumIfNeeded$6 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                            authRepositoryImpl$renewPremiumIfNeeded$6.L$0 = SpillingKt.nullOutSpilledVariable(sessionSnapshot);
                                            authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                            authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                            authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = r12 == true ? 1 : 0;
                                            authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = SpillingKt.nullOutSpilledVariable(l);
                                            authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = mutex2;
                                            authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$4);
                                            authRepositoryImpl$renewPremiumIfNeeded$1.label = 14;
                                            r11 = r12;
                                            if (continuation.savePremiumEntitlement(str4, authRepositoryImpl$renewPremiumIfNeeded$6) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            continuation.premiumDeviceConflict.setValue((Object) null);
                                            Unit unit2 = Unit.INSTANCE;
                                            mutex2.unlock((Object) null);
                                            r0 = r11;
                                        }
                                    }
                                    obj = Result.constructor-impl((Object) r0);
                                    return obj;
                                case 1:
                                    authRepositoryImpl$renewPremiumIfNeeded$5 = (AuthRepositoryImpl$renewPremiumIfNeeded$1) authRepositoryImpl$renewPremiumIfNeeded$1.L$3;
                                    mutex3 = (Mutex) authRepositoryImpl$renewPremiumIfNeeded$1.L$2;
                                    continuation = (AuthRepositoryImpl) authRepositoryImpl$renewPremiumIfNeeded$1.L$1;
                                    sessionSnapshot = (SessionSnapshot) authRepositoryImpl$renewPremiumIfNeeded$1.L$0;
                                    ResultKt.throwOnFailure(obj2);
                                    authRepositoryImpl$renewPremiumIfNeeded$9 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                    authRepositoryImpl$renewPremiumIfNeeded$9.L$0 = sessionSnapshot;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = mutex3;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$5);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.label = 2;
                                    if (continuation.checkSession(sessionSnapshot, authRepositoryImpl$renewPremiumIfNeeded$9) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    Flow data3 = continuation.dataStore.getData();
                                    AuthRepositoryImpl$renewPremiumIfNeeded$1 authRepositoryImpl$renewPremiumIfNeeded$14 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                    authRepositoryImpl$renewPremiumIfNeeded$14.L$0 = sessionSnapshot;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = mutex3;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$5);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.label = 3;
                                    objFirst3 = FlowKt.first(data3, authRepositoryImpl$renewPremiumIfNeeded$14);
                                    if (objFirst3 == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    str5 = (String) ((Preferences) objFirst3).get(KEY_USER_PREMIUM);
                                    if (str5 != null) {
                                        intOrNull3 = StringsKt.toIntOrNull(str5);
                                        if (intOrNull3 != null) {
                                            iIntValue3 = intOrNull3.intValue();
                                        } else {
                                            iIntValue3 = 0;
                                        }
                                    } else {
                                        iIntValue3 = 0;
                                    }
                                    if (iIntValue3 > 0) {
                                        Unit unit3 = Unit.INSTANCE;
                                        mutex3.unlock((Object) null);
                                        authRepositoryImpl$renewPremiumIfNeeded$8 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                        authRepositoryImpl$renewPremiumIfNeeded$8.L$0 = sessionSnapshot;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = null;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = null;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.label = 4;
                                        if (continuation.ensurePremiumEntitlementLoaded(authRepositoryImpl$renewPremiumIfNeeded$8) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        str2 = (String) continuation.premiumEntitlementState.getValue();
                                        lNowEpochSeconds = continuation.premiumTime.nowEpochSeconds();
                                        l = lNowEpochSeconds;
                                        if (lNowEpochSeconds != null) {
                                            PremiumEntitlementVerifier premiumEntitlementVerifier2 = PremiumEntitlementVerifier.INSTANCE;
                                            String token3 = sessionSnapshot.getToken();
                                            jLongValue = l.longValue();
                                            premiumEntitlementClaimsAuthenticate$KawaiiAnimesKMP_composeApp = premiumEntitlementVerifier2.authenticate$KawaiiAnimesKMP_composeApp(str2, token3);
                                            if (premiumEntitlementClaimsAuthenticate$KawaiiAnimesKMP_composeApp != null) {
                                                if (premiumEntitlementClaimsAuthenticate$KawaiiAnimesKMP_composeApp.getIat() <= jLongValue + 120) {
                                                    z4 = false;
                                                } else {
                                                    z4 = false;
                                                }
                                                if (z4) {
                                                }
                                                PremiumEntitlementClaims premiumEntitlementClaims4 = premiumEntitlementClaims;
                                                if (premiumEntitlementClaims == null) {
                                                }
                                                break;
                                            }
                                            PremiumEntitlementClaims premiumEntitlementClaims5 = premiumEntitlementClaims;
                                            if (premiumEntitlementClaims == null) {
                                            }
                                        }
                                        KawaiiApiService kawaiiApiService2 = continuation.apiService;
                                        String token4 = sessionSnapshot.getToken();
                                        AuthRepositoryImpl$renewPremiumIfNeeded$1 authRepositoryImpl$renewPremiumIfNeeded$15 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                        authRepositoryImpl$renewPremiumIfNeeded$15.L$0 = sessionSnapshot;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = SpillingKt.nullOutSpilledVariable(l);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.label = 5;
                                        objRenewPremiumEntitlement = kawaiiApiService2.renewPremiumEntitlement(token4, authRepositoryImpl$renewPremiumIfNeeded$15);
                                        if (objRenewPremiumEntitlement == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        premiumEntitlement = ((PremiumEntitlementResponseDto) objRenewPremiumEntitlement).getPremiumEntitlement();
                                        ?? r16 = premiumEntitlement;
                                        mutex2 = continuation.tokenLoadMutex;
                                        authRepositoryImpl$renewPremiumIfNeeded$4 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$0 = sessionSnapshot;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = r16;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = SpillingKt.nullOutSpilledVariable(l);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = mutex2;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$4);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.label = 11;
                                        r14 = r16;
                                        if (mutex2.lock((Object) null, authRepositoryImpl$renewPremiumIfNeeded$4) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        authRepositoryImpl$renewPremiumIfNeeded$7 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                        authRepositoryImpl$renewPremiumIfNeeded$7.L$0 = SpillingKt.nullOutSpilledVariable(sessionSnapshot);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = r14 == true ? 1 : 0;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = SpillingKt.nullOutSpilledVariable(l);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = mutex2;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$4);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.label = 12;
                                        r13 = r14;
                                        if (continuation.checkSession(sessionSnapshot, authRepositoryImpl$renewPremiumIfNeeded$7) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        Flow data4 = continuation.dataStore.getData();
                                        AuthRepositoryImpl$renewPremiumIfNeeded$1 authRepositoryImpl$renewPremiumIfNeeded$16 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                        authRepositoryImpl$renewPremiumIfNeeded$16.L$0 = SpillingKt.nullOutSpilledVariable(sessionSnapshot);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = r13 == true ? 1 : 0;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = SpillingKt.nullOutSpilledVariable(l);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = mutex2;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$4);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.label = 13;
                                        objFirst2 = FlowKt.first(data4, authRepositoryImpl$renewPremiumIfNeeded$16);
                                        r12 = r13;
                                        if (objFirst2 == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        str3 = (String) ((Preferences) objFirst2).get(KEY_USER_PREMIUM);
                                        if (str3 != null) {
                                            intOrNull2 = StringsKt.toIntOrNull(str3);
                                            if (intOrNull2 != null) {
                                                iIntValue2 = intOrNull2.intValue();
                                            } else {
                                                iIntValue2 = 0;
                                            }
                                        } else {
                                            iIntValue2 = 0;
                                        }
                                        if (iIntValue2 <= 0) {
                                            mutex2.unlock((Object) null);
                                            r0 = 0;
                                        } else {
                                            str4 = r12 == true ? 1 : 0;
                                            authRepositoryImpl$renewPremiumIfNeeded$6 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                            authRepositoryImpl$renewPremiumIfNeeded$6.L$0 = SpillingKt.nullOutSpilledVariable(sessionSnapshot);
                                            authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                            authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                            authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = r12 == true ? 1 : 0;
                                            authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = SpillingKt.nullOutSpilledVariable(l);
                                            authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = mutex2;
                                            authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$4);
                                            authRepositoryImpl$renewPremiumIfNeeded$1.label = 14;
                                            r11 = r12;
                                            if (continuation.savePremiumEntitlement(str4, authRepositoryImpl$renewPremiumIfNeeded$6) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            continuation.premiumDeviceConflict.setValue((Object) null);
                                            Unit unit4 = Unit.INSTANCE;
                                            mutex2.unlock((Object) null);
                                            r0 = r11;
                                        }
                                        break;
                                    } else {
                                        mutex3.unlock((Object) null);
                                        r0 = 0;
                                    }
                                    obj = Result.constructor-impl((Object) r0);
                                    return obj;
                                case 2:
                                    authRepositoryImpl$renewPremiumIfNeeded$5 = (AuthRepositoryImpl$renewPremiumIfNeeded$1) authRepositoryImpl$renewPremiumIfNeeded$1.L$3;
                                    mutex3 = (Mutex) authRepositoryImpl$renewPremiumIfNeeded$1.L$2;
                                    continuation = (AuthRepositoryImpl) authRepositoryImpl$renewPremiumIfNeeded$1.L$1;
                                    sessionSnapshot = (SessionSnapshot) authRepositoryImpl$renewPremiumIfNeeded$1.L$0;
                                    ResultKt.throwOnFailure(obj2);
                                    Flow data5 = continuation.dataStore.getData();
                                    AuthRepositoryImpl$renewPremiumIfNeeded$1 authRepositoryImpl$renewPremiumIfNeeded$17 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                    authRepositoryImpl$renewPremiumIfNeeded$17.L$0 = sessionSnapshot;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = mutex3;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$5);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.label = 3;
                                    objFirst3 = FlowKt.first(data5, authRepositoryImpl$renewPremiumIfNeeded$17);
                                    if (objFirst3 == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    str5 = (String) ((Preferences) objFirst3).get(KEY_USER_PREMIUM);
                                    if (str5 != null) {
                                        intOrNull3 = StringsKt.toIntOrNull(str5);
                                        if (intOrNull3 != null) {
                                            iIntValue3 = intOrNull3.intValue();
                                        } else {
                                            iIntValue3 = 0;
                                        }
                                    } else {
                                        iIntValue3 = 0;
                                    }
                                    if (iIntValue3 > 0) {
                                        Unit unit5 = Unit.INSTANCE;
                                        mutex3.unlock((Object) null);
                                        authRepositoryImpl$renewPremiumIfNeeded$8 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                        authRepositoryImpl$renewPremiumIfNeeded$8.L$0 = sessionSnapshot;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = null;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = null;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.label = 4;
                                        if (continuation.ensurePremiumEntitlementLoaded(authRepositoryImpl$renewPremiumIfNeeded$8) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        str2 = (String) continuation.premiumEntitlementState.getValue();
                                        lNowEpochSeconds = continuation.premiumTime.nowEpochSeconds();
                                        l = lNowEpochSeconds;
                                        if (lNowEpochSeconds != null) {
                                            PremiumEntitlementVerifier premiumEntitlementVerifier3 = PremiumEntitlementVerifier.INSTANCE;
                                            String token5 = sessionSnapshot.getToken();
                                            jLongValue = l.longValue();
                                            premiumEntitlementClaimsAuthenticate$KawaiiAnimesKMP_composeApp = premiumEntitlementVerifier3.authenticate$KawaiiAnimesKMP_composeApp(str2, token5);
                                            if (premiumEntitlementClaimsAuthenticate$KawaiiAnimesKMP_composeApp != null) {
                                                if (premiumEntitlementClaimsAuthenticate$KawaiiAnimesKMP_composeApp.getIat() <= jLongValue + 120) {
                                                    z4 = false;
                                                } else {
                                                    z4 = false;
                                                }
                                                if (z4) {
                                                }
                                                PremiumEntitlementClaims premiumEntitlementClaims6 = premiumEntitlementClaims;
                                                if (premiumEntitlementClaims == null) {
                                                }
                                                break;
                                            }
                                            PremiumEntitlementClaims premiumEntitlementClaims7 = premiumEntitlementClaims;
                                            if (premiumEntitlementClaims == null) {
                                            }
                                        }
                                        KawaiiApiService kawaiiApiService3 = continuation.apiService;
                                        String token6 = sessionSnapshot.getToken();
                                        AuthRepositoryImpl$renewPremiumIfNeeded$1 authRepositoryImpl$renewPremiumIfNeeded$18 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                        authRepositoryImpl$renewPremiumIfNeeded$18.L$0 = sessionSnapshot;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = SpillingKt.nullOutSpilledVariable(l);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.label = 5;
                                        objRenewPremiumEntitlement = kawaiiApiService3.renewPremiumEntitlement(token6, authRepositoryImpl$renewPremiumIfNeeded$18);
                                        if (objRenewPremiumEntitlement == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        premiumEntitlement = ((PremiumEntitlementResponseDto) objRenewPremiumEntitlement).getPremiumEntitlement();
                                        ?? r17 = premiumEntitlement;
                                        mutex2 = continuation.tokenLoadMutex;
                                        authRepositoryImpl$renewPremiumIfNeeded$4 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$0 = sessionSnapshot;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = r17;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = SpillingKt.nullOutSpilledVariable(l);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = mutex2;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$4);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.label = 11;
                                        r14 = r17;
                                        if (mutex2.lock((Object) null, authRepositoryImpl$renewPremiumIfNeeded$4) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        authRepositoryImpl$renewPremiumIfNeeded$7 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                        authRepositoryImpl$renewPremiumIfNeeded$7.L$0 = SpillingKt.nullOutSpilledVariable(sessionSnapshot);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = r14 == true ? 1 : 0;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = SpillingKt.nullOutSpilledVariable(l);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = mutex2;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$4);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.label = 12;
                                        r13 = r14;
                                        if (continuation.checkSession(sessionSnapshot, authRepositoryImpl$renewPremiumIfNeeded$7) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        Flow data6 = continuation.dataStore.getData();
                                        AuthRepositoryImpl$renewPremiumIfNeeded$1 authRepositoryImpl$renewPremiumIfNeeded$19 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                        authRepositoryImpl$renewPremiumIfNeeded$19.L$0 = SpillingKt.nullOutSpilledVariable(sessionSnapshot);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = r13 == true ? 1 : 0;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = SpillingKt.nullOutSpilledVariable(l);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = mutex2;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$4);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.label = 13;
                                        objFirst2 = FlowKt.first(data6, authRepositoryImpl$renewPremiumIfNeeded$19);
                                        r12 = r13;
                                        if (objFirst2 == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        str3 = (String) ((Preferences) objFirst2).get(KEY_USER_PREMIUM);
                                        if (str3 != null) {
                                            intOrNull2 = StringsKt.toIntOrNull(str3);
                                            if (intOrNull2 != null) {
                                                iIntValue2 = intOrNull2.intValue();
                                            } else {
                                                iIntValue2 = 0;
                                            }
                                        } else {
                                            iIntValue2 = 0;
                                        }
                                        if (iIntValue2 <= 0) {
                                            mutex2.unlock((Object) null);
                                            r0 = 0;
                                        } else {
                                            str4 = r12 == true ? 1 : 0;
                                            authRepositoryImpl$renewPremiumIfNeeded$6 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                            authRepositoryImpl$renewPremiumIfNeeded$6.L$0 = SpillingKt.nullOutSpilledVariable(sessionSnapshot);
                                            authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                            authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                            authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = r12 == true ? 1 : 0;
                                            authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = SpillingKt.nullOutSpilledVariable(l);
                                            authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = mutex2;
                                            authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$4);
                                            authRepositoryImpl$renewPremiumIfNeeded$1.label = 14;
                                            r11 = r12;
                                            if (continuation.savePremiumEntitlement(str4, authRepositoryImpl$renewPremiumIfNeeded$6) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            continuation.premiumDeviceConflict.setValue((Object) null);
                                            Unit unit6 = Unit.INSTANCE;
                                            mutex2.unlock((Object) null);
                                            r0 = r11;
                                        }
                                        break;
                                    } else {
                                        mutex3.unlock((Object) null);
                                        r0 = 0;
                                    }
                                    obj = Result.constructor-impl((Object) r0);
                                    return obj;
                                case 3:
                                    mutex3 = (Mutex) authRepositoryImpl$renewPremiumIfNeeded$1.L$2;
                                    continuation = (AuthRepositoryImpl) authRepositoryImpl$renewPremiumIfNeeded$1.L$1;
                                    sessionSnapshot = (SessionSnapshot) authRepositoryImpl$renewPremiumIfNeeded$1.L$0;
                                    ResultKt.throwOnFailure(obj2);
                                    objFirst3 = obj2;
                                    str5 = (String) ((Preferences) objFirst3).get(KEY_USER_PREMIUM);
                                    if (str5 != null) {
                                        intOrNull3 = StringsKt.toIntOrNull(str5);
                                        if (intOrNull3 != null) {
                                            iIntValue3 = intOrNull3.intValue();
                                        } else {
                                            iIntValue3 = 0;
                                        }
                                    } else {
                                        iIntValue3 = 0;
                                    }
                                    if (iIntValue3 > 0) {
                                        Unit unit7 = Unit.INSTANCE;
                                        mutex3.unlock((Object) null);
                                        authRepositoryImpl$renewPremiumIfNeeded$8 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                        authRepositoryImpl$renewPremiumIfNeeded$8.L$0 = sessionSnapshot;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = null;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = null;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.label = 4;
                                        if (continuation.ensurePremiumEntitlementLoaded(authRepositoryImpl$renewPremiumIfNeeded$8) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        str2 = (String) continuation.premiumEntitlementState.getValue();
                                        lNowEpochSeconds = continuation.premiumTime.nowEpochSeconds();
                                        l = lNowEpochSeconds;
                                        if (lNowEpochSeconds != null) {
                                            PremiumEntitlementVerifier premiumEntitlementVerifier4 = PremiumEntitlementVerifier.INSTANCE;
                                            String token7 = sessionSnapshot.getToken();
                                            jLongValue = l.longValue();
                                            premiumEntitlementClaimsAuthenticate$KawaiiAnimesKMP_composeApp = premiumEntitlementVerifier4.authenticate$KawaiiAnimesKMP_composeApp(str2, token7);
                                            if (premiumEntitlementClaimsAuthenticate$KawaiiAnimesKMP_composeApp != null) {
                                                if (premiumEntitlementClaimsAuthenticate$KawaiiAnimesKMP_composeApp.getIat() <= jLongValue + 120) {
                                                    z4 = false;
                                                } else {
                                                    z4 = false;
                                                }
                                                if (z4) {
                                                }
                                                PremiumEntitlementClaims premiumEntitlementClaims8 = premiumEntitlementClaims;
                                                if (premiumEntitlementClaims == null) {
                                                }
                                                break;
                                            }
                                            PremiumEntitlementClaims premiumEntitlementClaims9 = premiumEntitlementClaims;
                                            if (premiumEntitlementClaims == null) {
                                            }
                                        }
                                        KawaiiApiService kawaiiApiService4 = continuation.apiService;
                                        String token8 = sessionSnapshot.getToken();
                                        AuthRepositoryImpl$renewPremiumIfNeeded$1 authRepositoryImpl$renewPremiumIfNeeded$110 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                        authRepositoryImpl$renewPremiumIfNeeded$110.L$0 = sessionSnapshot;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = SpillingKt.nullOutSpilledVariable(l);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.label = 5;
                                        objRenewPremiumEntitlement = kawaiiApiService4.renewPremiumEntitlement(token8, authRepositoryImpl$renewPremiumIfNeeded$110);
                                        if (objRenewPremiumEntitlement == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        premiumEntitlement = ((PremiumEntitlementResponseDto) objRenewPremiumEntitlement).getPremiumEntitlement();
                                        ?? r18 = premiumEntitlement;
                                        mutex2 = continuation.tokenLoadMutex;
                                        authRepositoryImpl$renewPremiumIfNeeded$4 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$0 = sessionSnapshot;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = r18;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = SpillingKt.nullOutSpilledVariable(l);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = mutex2;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$4);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.label = 11;
                                        r14 = r18;
                                        if (mutex2.lock((Object) null, authRepositoryImpl$renewPremiumIfNeeded$4) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        authRepositoryImpl$renewPremiumIfNeeded$7 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                        authRepositoryImpl$renewPremiumIfNeeded$7.L$0 = SpillingKt.nullOutSpilledVariable(sessionSnapshot);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = r14 == true ? 1 : 0;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = SpillingKt.nullOutSpilledVariable(l);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = mutex2;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$4);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.label = 12;
                                        r13 = r14;
                                        if (continuation.checkSession(sessionSnapshot, authRepositoryImpl$renewPremiumIfNeeded$7) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        Flow data7 = continuation.dataStore.getData();
                                        AuthRepositoryImpl$renewPremiumIfNeeded$1 authRepositoryImpl$renewPremiumIfNeeded$111 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                        authRepositoryImpl$renewPremiumIfNeeded$111.L$0 = SpillingKt.nullOutSpilledVariable(sessionSnapshot);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = r13 == true ? 1 : 0;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = SpillingKt.nullOutSpilledVariable(l);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = mutex2;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$4);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.label = 13;
                                        objFirst2 = FlowKt.first(data7, authRepositoryImpl$renewPremiumIfNeeded$111);
                                        r12 = r13;
                                        if (objFirst2 == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        str3 = (String) ((Preferences) objFirst2).get(KEY_USER_PREMIUM);
                                        if (str3 != null) {
                                            intOrNull2 = StringsKt.toIntOrNull(str3);
                                            if (intOrNull2 != null) {
                                                iIntValue2 = intOrNull2.intValue();
                                            } else {
                                                iIntValue2 = 0;
                                            }
                                        } else {
                                            iIntValue2 = 0;
                                        }
                                        if (iIntValue2 <= 0) {
                                            mutex2.unlock((Object) null);
                                            r0 = 0;
                                        } else {
                                            str4 = r12 == true ? 1 : 0;
                                            authRepositoryImpl$renewPremiumIfNeeded$6 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                            authRepositoryImpl$renewPremiumIfNeeded$6.L$0 = SpillingKt.nullOutSpilledVariable(sessionSnapshot);
                                            authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                            authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                            authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = r12 == true ? 1 : 0;
                                            authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = SpillingKt.nullOutSpilledVariable(l);
                                            authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = mutex2;
                                            authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$4);
                                            authRepositoryImpl$renewPremiumIfNeeded$1.label = 14;
                                            r11 = r12;
                                            if (continuation.savePremiumEntitlement(str4, authRepositoryImpl$renewPremiumIfNeeded$6) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            continuation.premiumDeviceConflict.setValue((Object) null);
                                            Unit unit8 = Unit.INSTANCE;
                                            mutex2.unlock((Object) null);
                                            r0 = r11;
                                        }
                                        break;
                                    } else {
                                        mutex3.unlock((Object) null);
                                        r0 = 0;
                                    }
                                    obj = Result.constructor-impl((Object) r0);
                                    return obj;
                                case 4:
                                    continuation = (AuthRepositoryImpl) authRepositoryImpl$renewPremiumIfNeeded$1.L$1;
                                    sessionSnapshot = (SessionSnapshot) authRepositoryImpl$renewPremiumIfNeeded$1.L$0;
                                    ResultKt.throwOnFailure(obj2);
                                    str2 = (String) continuation.premiumEntitlementState.getValue();
                                    lNowEpochSeconds = continuation.premiumTime.nowEpochSeconds();
                                    l = lNowEpochSeconds;
                                    if (lNowEpochSeconds != null) {
                                        PremiumEntitlementVerifier premiumEntitlementVerifier5 = PremiumEntitlementVerifier.INSTANCE;
                                        String token9 = sessionSnapshot.getToken();
                                        jLongValue = l.longValue();
                                        premiumEntitlementClaimsAuthenticate$KawaiiAnimesKMP_composeApp = premiumEntitlementVerifier5.authenticate$KawaiiAnimesKMP_composeApp(str2, token9);
                                        if (premiumEntitlementClaimsAuthenticate$KawaiiAnimesKMP_composeApp != null) {
                                            if (premiumEntitlementClaimsAuthenticate$KawaiiAnimesKMP_composeApp.getIat() <= jLongValue + 120) {
                                                z4 = false;
                                            } else {
                                                z4 = false;
                                            }
                                            if (z4) {
                                            }
                                            PremiumEntitlementClaims premiumEntitlementClaims10 = premiumEntitlementClaims;
                                            if (premiumEntitlementClaims == null) {
                                            }
                                            break;
                                        }
                                        PremiumEntitlementClaims premiumEntitlementClaims11 = premiumEntitlementClaims;
                                        if (premiumEntitlementClaims == null) {
                                        }
                                        break;
                                    }
                                    KawaiiApiService kawaiiApiService5 = continuation.apiService;
                                    String token10 = sessionSnapshot.getToken();
                                    AuthRepositoryImpl$renewPremiumIfNeeded$1 authRepositoryImpl$renewPremiumIfNeeded$112 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                    authRepositoryImpl$renewPremiumIfNeeded$112.L$0 = sessionSnapshot;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = SpillingKt.nullOutSpilledVariable(l);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.label = 5;
                                    objRenewPremiumEntitlement = kawaiiApiService5.renewPremiumEntitlement(token10, authRepositoryImpl$renewPremiumIfNeeded$112);
                                    if (objRenewPremiumEntitlement == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    premiumEntitlement = ((PremiumEntitlementResponseDto) objRenewPremiumEntitlement).getPremiumEntitlement();
                                    ?? r19 = premiumEntitlement;
                                    mutex2 = continuation.tokenLoadMutex;
                                    authRepositoryImpl$renewPremiumIfNeeded$4 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$0 = sessionSnapshot;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = r19;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = SpillingKt.nullOutSpilledVariable(l);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = mutex2;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$4);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.label = 11;
                                    r14 = r19;
                                    if (mutex2.lock((Object) null, authRepositoryImpl$renewPremiumIfNeeded$4) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    authRepositoryImpl$renewPremiumIfNeeded$7 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                    authRepositoryImpl$renewPremiumIfNeeded$7.L$0 = SpillingKt.nullOutSpilledVariable(sessionSnapshot);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = r14 == true ? 1 : 0;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = SpillingKt.nullOutSpilledVariable(l);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = mutex2;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$4);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.label = 12;
                                    r13 = r14;
                                    if (continuation.checkSession(sessionSnapshot, authRepositoryImpl$renewPremiumIfNeeded$7) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    Flow data8 = continuation.dataStore.getData();
                                    AuthRepositoryImpl$renewPremiumIfNeeded$1 authRepositoryImpl$renewPremiumIfNeeded$113 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                    authRepositoryImpl$renewPremiumIfNeeded$113.L$0 = SpillingKt.nullOutSpilledVariable(sessionSnapshot);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = r13 == true ? 1 : 0;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = SpillingKt.nullOutSpilledVariable(l);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = mutex2;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$4);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.label = 13;
                                    objFirst2 = FlowKt.first(data8, authRepositoryImpl$renewPremiumIfNeeded$113);
                                    r12 = r13;
                                    if (objFirst2 == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    str3 = (String) ((Preferences) objFirst2).get(KEY_USER_PREMIUM);
                                    if (str3 != null) {
                                        intOrNull2 = StringsKt.toIntOrNull(str3);
                                        if (intOrNull2 != null) {
                                            iIntValue2 = intOrNull2.intValue();
                                        } else {
                                            iIntValue2 = 0;
                                        }
                                    } else {
                                        iIntValue2 = 0;
                                    }
                                    if (iIntValue2 <= 0) {
                                        mutex2.unlock((Object) null);
                                        r0 = 0;
                                    } else {
                                        str4 = r12 == true ? 1 : 0;
                                        authRepositoryImpl$renewPremiumIfNeeded$6 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                        authRepositoryImpl$renewPremiumIfNeeded$6.L$0 = SpillingKt.nullOutSpilledVariable(sessionSnapshot);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = r12 == true ? 1 : 0;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = SpillingKt.nullOutSpilledVariable(l);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = mutex2;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$4);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.label = 14;
                                        r11 = r12;
                                        if (continuation.savePremiumEntitlement(str4, authRepositoryImpl$renewPremiumIfNeeded$6) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        continuation.premiumDeviceConflict.setValue((Object) null);
                                        Unit unit9 = Unit.INSTANCE;
                                        mutex2.unlock((Object) null);
                                        r0 = r11;
                                    }
                                    obj = Result.constructor-impl((Object) r0);
                                    return obj;
                                case 5:
                                    l = (Long) authRepositoryImpl$renewPremiumIfNeeded$1.L$3;
                                    str2 = (String) authRepositoryImpl$renewPremiumIfNeeded$1.L$2;
                                    continuation = (AuthRepositoryImpl) authRepositoryImpl$renewPremiumIfNeeded$1.L$1;
                                    sessionSnapshot = (SessionSnapshot) authRepositoryImpl$renewPremiumIfNeeded$1.L$0;
                                    ResultKt.throwOnFailure(obj2);
                                    objRenewPremiumEntitlement = obj2;
                                    premiumEntitlement = ((PremiumEntitlementResponseDto) objRenewPremiumEntitlement).getPremiumEntitlement();
                                    ?? r110 = premiumEntitlement;
                                    mutex2 = continuation.tokenLoadMutex;
                                    authRepositoryImpl$renewPremiumIfNeeded$4 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$0 = sessionSnapshot;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = r110;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = SpillingKt.nullOutSpilledVariable(l);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = mutex2;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$4);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.label = 11;
                                    r14 = r110;
                                    if (mutex2.lock((Object) null, authRepositoryImpl$renewPremiumIfNeeded$4) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    authRepositoryImpl$renewPremiumIfNeeded$7 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                    authRepositoryImpl$renewPremiumIfNeeded$7.L$0 = SpillingKt.nullOutSpilledVariable(sessionSnapshot);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = r14 == true ? 1 : 0;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = SpillingKt.nullOutSpilledVariable(l);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = mutex2;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$4);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.label = 12;
                                    r13 = r14;
                                    if (continuation.checkSession(sessionSnapshot, authRepositoryImpl$renewPremiumIfNeeded$7) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    Flow data9 = continuation.dataStore.getData();
                                    AuthRepositoryImpl$renewPremiumIfNeeded$1 authRepositoryImpl$renewPremiumIfNeeded$114 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                    authRepositoryImpl$renewPremiumIfNeeded$114.L$0 = SpillingKt.nullOutSpilledVariable(sessionSnapshot);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = r13 == true ? 1 : 0;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = SpillingKt.nullOutSpilledVariable(l);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = mutex2;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$4);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.label = 13;
                                    objFirst2 = FlowKt.first(data9, authRepositoryImpl$renewPremiumIfNeeded$114);
                                    r12 = r13;
                                    if (objFirst2 == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    str3 = (String) ((Preferences) objFirst2).get(KEY_USER_PREMIUM);
                                    if (str3 != null) {
                                        intOrNull2 = StringsKt.toIntOrNull(str3);
                                        if (intOrNull2 != null) {
                                            iIntValue2 = intOrNull2.intValue();
                                        } else {
                                            iIntValue2 = 0;
                                        }
                                    } else {
                                        iIntValue2 = 0;
                                    }
                                    if (iIntValue2 <= 0) {
                                        mutex2.unlock((Object) null);
                                        r0 = 0;
                                    } else {
                                        str4 = r12 == true ? 1 : 0;
                                        authRepositoryImpl$renewPremiumIfNeeded$6 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                        authRepositoryImpl$renewPremiumIfNeeded$6.L$0 = SpillingKt.nullOutSpilledVariable(sessionSnapshot);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = r12 == true ? 1 : 0;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = SpillingKt.nullOutSpilledVariable(l);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = mutex2;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$4);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.label = 14;
                                        r11 = r12;
                                        if (continuation.savePremiumEntitlement(str4, authRepositoryImpl$renewPremiumIfNeeded$6) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        continuation.premiumDeviceConflict.setValue((Object) null);
                                        Unit unit10 = Unit.INSTANCE;
                                        mutex2.unlock((Object) null);
                                        r0 = r11;
                                    }
                                    obj = Result.constructor-impl((Object) r0);
                                    return obj;
                                case 6:
                                    e = (InvalidTokenException) authRepositoryImpl$renewPremiumIfNeeded$1.L$4;
                                    ResultKt.throwOnFailure(obj2);
                                    throw e;
                                case 7:
                                    z = authRepositoryImpl$renewPremiumIfNeeded$1.Z$0;
                                    mutex = authRepositoryImpl$renewPremiumIfNeeded$1.L$7$5f790d9c;
                                    authRepositoryImpl$renewPremiumIfNeeded$2 = (AuthRepositoryImpl$renewPremiumIfNeeded$1) authRepositoryImpl$renewPremiumIfNeeded$1.L$6;
                                    premiumDeviceConflict = (PremiumSessionStatus) authRepositoryImpl$renewPremiumIfNeeded$1.L$5;
                                    apiException = (ApiException) authRepositoryImpl$renewPremiumIfNeeded$1.L$4;
                                    l = (Long) authRepositoryImpl$renewPremiumIfNeeded$1.L$3;
                                    str2 = (String) authRepositoryImpl$renewPremiumIfNeeded$1.L$2;
                                    continuation = (AuthRepositoryImpl) authRepositoryImpl$renewPremiumIfNeeded$1.L$1;
                                    sessionSnapshot = (SessionSnapshot) authRepositoryImpl$renewPremiumIfNeeded$1.L$0;
                                    ResultKt.throwOnFailure(obj2);
                                    AuthRepositoryImpl$renewPremiumIfNeeded$1 authRepositoryImpl$renewPremiumIfNeeded$20 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                    authRepositoryImpl$renewPremiumIfNeeded$20.L$0 = SpillingKt.nullOutSpilledVariable(sessionSnapshot);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = SpillingKt.nullOutSpilledVariable(l);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = apiException;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = premiumDeviceConflict;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$2);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$7$5f790d9c = mutex;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.Z$0 = z;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.label = 8;
                                    if (continuation.checkSession(sessionSnapshot, authRepositoryImpl$renewPremiumIfNeeded$20) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    authRepositoryImpl$renewPremiumIfNeeded$3 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                    authRepositoryImpl$renewPremiumIfNeeded$3.L$0 = SpillingKt.nullOutSpilledVariable(sessionSnapshot);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = SpillingKt.nullOutSpilledVariable(l);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = apiException;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = premiumDeviceConflict;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$2);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$7$5f790d9c = mutex;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.Z$0 = z;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.label = 9;
                                    if (continuation.savePremiumEntitlement(null, authRepositoryImpl$renewPremiumIfNeeded$3) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    mutableStateFlow = continuation.premiumDeviceConflict;
                                    premiumSessionStatus3 = premiumDeviceConflict;
                                    if (premiumSessionStatus3 != null) {
                                        premiumSessionStatus2 = premiumSessionStatus3;
                                        mutableStateFlow2 = mutableStateFlow;
                                        Flow data10 = continuation.dataStore.getData();
                                        AuthRepositoryImpl$renewPremiumIfNeeded$1 authRepositoryImpl$renewPremiumIfNeeded$21 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                        authRepositoryImpl$renewPremiumIfNeeded$21.L$0 = SpillingKt.nullOutSpilledVariable(sessionSnapshot);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = SpillingKt.nullOutSpilledVariable(continuation);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = SpillingKt.nullOutSpilledVariable(l);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = apiException;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = SpillingKt.nullOutSpilledVariable(premiumDeviceConflict);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$2);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$7$5f790d9c = mutex;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$8$5f790d9c = premiumSessionStatus2;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$9 = SpillingKt.nullOutSpilledVariable(premiumSessionStatus3);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$10$5f790d9c = mutableStateFlow2;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.Z$0 = z;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.label = 10;
                                        objFirst = FlowKt.first(data10, authRepositoryImpl$renewPremiumIfNeeded$21);
                                        if (objFirst == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        str = (String) ((Preferences) objFirst).get(KEY_USER_PREMIUM);
                                        if (str != null) {
                                            intOrNull = StringsKt.toIntOrNull(str);
                                            if (intOrNull != null) {
                                                iIntValue = intOrNull.intValue();
                                            } else {
                                                iIntValue = 0;
                                            }
                                        } else {
                                            iIntValue = 0;
                                        }
                                        if (iIntValue > 0) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        z3 = z2;
                                        mutableStateFlow = mutableStateFlow2;
                                        if (z3) {
                                            premiumSessionStatus = premiumSessionStatus2;
                                        } else {
                                            premiumSessionStatus = null;
                                        }
                                    } else {
                                        premiumSessionStatus = null;
                                    }
                                    mutableStateFlow.setValue(premiumSessionStatus);
                                    Unit unit11 = Unit.INSTANCE;
                                    mutex.unlock((Object) null);
                                    throw apiException;
                                case 8:
                                    z = authRepositoryImpl$renewPremiumIfNeeded$1.Z$0;
                                    mutex = authRepositoryImpl$renewPremiumIfNeeded$1.L$7$5f790d9c;
                                    authRepositoryImpl$renewPremiumIfNeeded$2 = (AuthRepositoryImpl$renewPremiumIfNeeded$1) authRepositoryImpl$renewPremiumIfNeeded$1.L$6;
                                    premiumDeviceConflict = (PremiumSessionStatus) authRepositoryImpl$renewPremiumIfNeeded$1.L$5;
                                    apiException = (ApiException) authRepositoryImpl$renewPremiumIfNeeded$1.L$4;
                                    l = (Long) authRepositoryImpl$renewPremiumIfNeeded$1.L$3;
                                    str2 = (String) authRepositoryImpl$renewPremiumIfNeeded$1.L$2;
                                    continuation = (AuthRepositoryImpl) authRepositoryImpl$renewPremiumIfNeeded$1.L$1;
                                    sessionSnapshot = (SessionSnapshot) authRepositoryImpl$renewPremiumIfNeeded$1.L$0;
                                    ResultKt.throwOnFailure(obj2);
                                    authRepositoryImpl$renewPremiumIfNeeded$3 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                    authRepositoryImpl$renewPremiumIfNeeded$3.L$0 = SpillingKt.nullOutSpilledVariable(sessionSnapshot);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = SpillingKt.nullOutSpilledVariable(l);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = apiException;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = premiumDeviceConflict;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$2);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$7$5f790d9c = mutex;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.Z$0 = z;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.label = 9;
                                    if (continuation.savePremiumEntitlement(null, authRepositoryImpl$renewPremiumIfNeeded$3) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    mutableStateFlow = continuation.premiumDeviceConflict;
                                    premiumSessionStatus3 = premiumDeviceConflict;
                                    if (premiumSessionStatus3 != null) {
                                        premiumSessionStatus2 = premiumSessionStatus3;
                                        mutableStateFlow2 = mutableStateFlow;
                                        Flow data11 = continuation.dataStore.getData();
                                        AuthRepositoryImpl$renewPremiumIfNeeded$1 authRepositoryImpl$renewPremiumIfNeeded$22 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                        authRepositoryImpl$renewPremiumIfNeeded$22.L$0 = SpillingKt.nullOutSpilledVariable(sessionSnapshot);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = SpillingKt.nullOutSpilledVariable(continuation);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = SpillingKt.nullOutSpilledVariable(l);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = apiException;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = SpillingKt.nullOutSpilledVariable(premiumDeviceConflict);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$2);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$7$5f790d9c = mutex;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$8$5f790d9c = premiumSessionStatus2;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$9 = SpillingKt.nullOutSpilledVariable(premiumSessionStatus3);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$10$5f790d9c = mutableStateFlow2;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.Z$0 = z;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.label = 10;
                                        objFirst = FlowKt.first(data11, authRepositoryImpl$renewPremiumIfNeeded$22);
                                        if (objFirst == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        str = (String) ((Preferences) objFirst).get(KEY_USER_PREMIUM);
                                        if (str != null) {
                                            intOrNull = StringsKt.toIntOrNull(str);
                                            if (intOrNull != null) {
                                                iIntValue = intOrNull.intValue();
                                            } else {
                                                iIntValue = 0;
                                            }
                                        } else {
                                            iIntValue = 0;
                                        }
                                        if (iIntValue > 0) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        z3 = z2;
                                        mutableStateFlow = mutableStateFlow2;
                                        if (z3) {
                                            premiumSessionStatus = premiumSessionStatus2;
                                        } else {
                                            premiumSessionStatus = null;
                                        }
                                    } else {
                                        premiumSessionStatus = null;
                                    }
                                    mutableStateFlow.setValue(premiumSessionStatus);
                                    Unit unit12 = Unit.INSTANCE;
                                    mutex.unlock((Object) null);
                                    throw apiException;
                                case 9:
                                    z = authRepositoryImpl$renewPremiumIfNeeded$1.Z$0;
                                    mutex = authRepositoryImpl$renewPremiumIfNeeded$1.L$7$5f790d9c;
                                    authRepositoryImpl$renewPremiumIfNeeded$2 = (AuthRepositoryImpl$renewPremiumIfNeeded$1) authRepositoryImpl$renewPremiumIfNeeded$1.L$6;
                                    premiumDeviceConflict = (PremiumSessionStatus) authRepositoryImpl$renewPremiumIfNeeded$1.L$5;
                                    apiException = (ApiException) authRepositoryImpl$renewPremiumIfNeeded$1.L$4;
                                    l = (Long) authRepositoryImpl$renewPremiumIfNeeded$1.L$3;
                                    str2 = (String) authRepositoryImpl$renewPremiumIfNeeded$1.L$2;
                                    continuation = (AuthRepositoryImpl) authRepositoryImpl$renewPremiumIfNeeded$1.L$1;
                                    sessionSnapshot = (SessionSnapshot) authRepositoryImpl$renewPremiumIfNeeded$1.L$0;
                                    ResultKt.throwOnFailure(obj2);
                                    mutableStateFlow = continuation.premiumDeviceConflict;
                                    premiumSessionStatus3 = premiumDeviceConflict;
                                    if (premiumSessionStatus3 != null) {
                                        premiumSessionStatus2 = premiumSessionStatus3;
                                        mutableStateFlow2 = mutableStateFlow;
                                        Flow data12 = continuation.dataStore.getData();
                                        AuthRepositoryImpl$renewPremiumIfNeeded$1 authRepositoryImpl$renewPremiumIfNeeded$23 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                        authRepositoryImpl$renewPremiumIfNeeded$23.L$0 = SpillingKt.nullOutSpilledVariable(sessionSnapshot);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = SpillingKt.nullOutSpilledVariable(continuation);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = SpillingKt.nullOutSpilledVariable(l);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = apiException;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = SpillingKt.nullOutSpilledVariable(premiumDeviceConflict);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$2);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$7$5f790d9c = mutex;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$8$5f790d9c = premiumSessionStatus2;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$9 = SpillingKt.nullOutSpilledVariable(premiumSessionStatus3);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$10$5f790d9c = mutableStateFlow2;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.Z$0 = z;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.label = 10;
                                        objFirst = FlowKt.first(data12, authRepositoryImpl$renewPremiumIfNeeded$23);
                                        if (objFirst == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        str = (String) ((Preferences) objFirst).get(KEY_USER_PREMIUM);
                                        if (str != null) {
                                            intOrNull = StringsKt.toIntOrNull(str);
                                            if (intOrNull != null) {
                                                iIntValue = intOrNull.intValue();
                                            } else {
                                                iIntValue = 0;
                                            }
                                        } else {
                                            iIntValue = 0;
                                        }
                                        if (iIntValue > 0) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        z3 = z2;
                                        mutableStateFlow = mutableStateFlow2;
                                        if (z3) {
                                            premiumSessionStatus = premiumSessionStatus2;
                                        } else {
                                            premiumSessionStatus = null;
                                        }
                                    } else {
                                        premiumSessionStatus = null;
                                    }
                                    mutableStateFlow.setValue(premiumSessionStatus);
                                    Unit unit13 = Unit.INSTANCE;
                                    mutex.unlock((Object) null);
                                    throw apiException;
                                case 10:
                                    boolean z5 = authRepositoryImpl$renewPremiumIfNeeded$1.Z$0;
                                    mutableStateFlow2 = authRepositoryImpl$renewPremiumIfNeeded$1.L$10$5f790d9c;
                                    premiumSessionStatus2 = authRepositoryImpl$renewPremiumIfNeeded$1.L$8$5f790d9c;
                                    mutex = authRepositoryImpl$renewPremiumIfNeeded$1.L$7$5f790d9c;
                                    apiException = (ApiException) authRepositoryImpl$renewPremiumIfNeeded$1.L$4;
                                    ResultKt.throwOnFailure(obj2);
                                    objFirst = obj2;
                                    str = (String) ((Preferences) objFirst).get(KEY_USER_PREMIUM);
                                    if (str != null) {
                                        intOrNull = StringsKt.toIntOrNull(str);
                                        if (intOrNull != null) {
                                            iIntValue = intOrNull.intValue();
                                        } else {
                                            iIntValue = 0;
                                        }
                                    } else {
                                        iIntValue = 0;
                                    }
                                    if (iIntValue > 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    z3 = z2;
                                    mutableStateFlow = mutableStateFlow2;
                                    if (z3) {
                                        premiumSessionStatus = premiumSessionStatus2;
                                    } else {
                                        premiumSessionStatus = null;
                                    }
                                    mutableStateFlow.setValue(premiumSessionStatus);
                                    Unit unit14 = Unit.INSTANCE;
                                    mutex.unlock((Object) null);
                                    throw apiException;
                                case 11:
                                    authRepositoryImpl$renewPremiumIfNeeded$4 = (AuthRepositoryImpl$renewPremiumIfNeeded$1) authRepositoryImpl$renewPremiumIfNeeded$1.L$6;
                                    mutex2 = (Mutex) authRepositoryImpl$renewPremiumIfNeeded$1.L$5;
                                    l = (Long) authRepositoryImpl$renewPremiumIfNeeded$1.L$4;
                                    r14 = (String) authRepositoryImpl$renewPremiumIfNeeded$1.L$3;
                                    str2 = (String) authRepositoryImpl$renewPremiumIfNeeded$1.L$2;
                                    continuation = (AuthRepositoryImpl) authRepositoryImpl$renewPremiumIfNeeded$1.L$1;
                                    sessionSnapshot = (SessionSnapshot) authRepositoryImpl$renewPremiumIfNeeded$1.L$0;
                                    ResultKt.throwOnFailure(obj2);
                                    authRepositoryImpl$renewPremiumIfNeeded$7 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                    authRepositoryImpl$renewPremiumIfNeeded$7.L$0 = SpillingKt.nullOutSpilledVariable(sessionSnapshot);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = r14 == true ? 1 : 0;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = SpillingKt.nullOutSpilledVariable(l);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = mutex2;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$4);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.label = 12;
                                    r13 = r14;
                                    if (continuation.checkSession(sessionSnapshot, authRepositoryImpl$renewPremiumIfNeeded$7) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    Flow data13 = continuation.dataStore.getData();
                                    AuthRepositoryImpl$renewPremiumIfNeeded$1 authRepositoryImpl$renewPremiumIfNeeded$115 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                    authRepositoryImpl$renewPremiumIfNeeded$115.L$0 = SpillingKt.nullOutSpilledVariable(sessionSnapshot);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = r13 == true ? 1 : 0;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = SpillingKt.nullOutSpilledVariable(l);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = mutex2;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$4);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.label = 13;
                                    objFirst2 = FlowKt.first(data13, authRepositoryImpl$renewPremiumIfNeeded$115);
                                    r12 = r13;
                                    if (objFirst2 == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    str3 = (String) ((Preferences) objFirst2).get(KEY_USER_PREMIUM);
                                    if (str3 != null) {
                                        intOrNull2 = StringsKt.toIntOrNull(str3);
                                        if (intOrNull2 != null) {
                                            iIntValue2 = intOrNull2.intValue();
                                        } else {
                                            iIntValue2 = 0;
                                        }
                                    } else {
                                        iIntValue2 = 0;
                                    }
                                    if (iIntValue2 <= 0) {
                                        mutex2.unlock((Object) null);
                                        r0 = 0;
                                    } else {
                                        str4 = r12 == true ? 1 : 0;
                                        authRepositoryImpl$renewPremiumIfNeeded$6 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                        authRepositoryImpl$renewPremiumIfNeeded$6.L$0 = SpillingKt.nullOutSpilledVariable(sessionSnapshot);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = r12 == true ? 1 : 0;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = SpillingKt.nullOutSpilledVariable(l);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = mutex2;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$4);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.label = 14;
                                        r11 = r12;
                                        if (continuation.savePremiumEntitlement(str4, authRepositoryImpl$renewPremiumIfNeeded$6) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        continuation.premiumDeviceConflict.setValue((Object) null);
                                        Unit unit15 = Unit.INSTANCE;
                                        mutex2.unlock((Object) null);
                                        r0 = r11;
                                    }
                                    obj = Result.constructor-impl((Object) r0);
                                    return obj;
                                case 12:
                                    authRepositoryImpl$renewPremiumIfNeeded$4 = (AuthRepositoryImpl$renewPremiumIfNeeded$1) authRepositoryImpl$renewPremiumIfNeeded$1.L$6;
                                    mutex2 = (Mutex) authRepositoryImpl$renewPremiumIfNeeded$1.L$5;
                                    l = (Long) authRepositoryImpl$renewPremiumIfNeeded$1.L$4;
                                    r13 = (String) authRepositoryImpl$renewPremiumIfNeeded$1.L$3;
                                    str2 = (String) authRepositoryImpl$renewPremiumIfNeeded$1.L$2;
                                    continuation = (AuthRepositoryImpl) authRepositoryImpl$renewPremiumIfNeeded$1.L$1;
                                    sessionSnapshot = (SessionSnapshot) authRepositoryImpl$renewPremiumIfNeeded$1.L$0;
                                    ResultKt.throwOnFailure(obj2);
                                    Flow data14 = continuation.dataStore.getData();
                                    AuthRepositoryImpl$renewPremiumIfNeeded$1 authRepositoryImpl$renewPremiumIfNeeded$116 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                    authRepositoryImpl$renewPremiumIfNeeded$116.L$0 = SpillingKt.nullOutSpilledVariable(sessionSnapshot);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = r13 == true ? 1 : 0;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = SpillingKt.nullOutSpilledVariable(l);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = mutex2;
                                    authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$4);
                                    authRepositoryImpl$renewPremiumIfNeeded$1.label = 13;
                                    objFirst2 = FlowKt.first(data14, authRepositoryImpl$renewPremiumIfNeeded$116);
                                    r12 = r13;
                                    if (objFirst2 == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    str3 = (String) ((Preferences) objFirst2).get(KEY_USER_PREMIUM);
                                    if (str3 != null) {
                                        intOrNull2 = StringsKt.toIntOrNull(str3);
                                        if (intOrNull2 != null) {
                                            iIntValue2 = intOrNull2.intValue();
                                        } else {
                                            iIntValue2 = 0;
                                        }
                                    } else {
                                        iIntValue2 = 0;
                                    }
                                    if (iIntValue2 <= 0) {
                                        mutex2.unlock((Object) null);
                                        r0 = 0;
                                    } else {
                                        str4 = r12 == true ? 1 : 0;
                                        authRepositoryImpl$renewPremiumIfNeeded$6 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                        authRepositoryImpl$renewPremiumIfNeeded$6.L$0 = SpillingKt.nullOutSpilledVariable(sessionSnapshot);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = r12 == true ? 1 : 0;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = SpillingKt.nullOutSpilledVariable(l);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = mutex2;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$4);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.label = 14;
                                        r11 = r12;
                                        if (continuation.savePremiumEntitlement(str4, authRepositoryImpl$renewPremiumIfNeeded$6) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        continuation.premiumDeviceConflict.setValue((Object) null);
                                        Unit unit16 = Unit.INSTANCE;
                                        mutex2.unlock((Object) null);
                                        r0 = r11;
                                    }
                                    obj = Result.constructor-impl((Object) r0);
                                    return obj;
                                case 13:
                                    authRepositoryImpl$renewPremiumIfNeeded$4 = (AuthRepositoryImpl$renewPremiumIfNeeded$1) authRepositoryImpl$renewPremiumIfNeeded$1.L$6;
                                    mutex2 = (Mutex) authRepositoryImpl$renewPremiumIfNeeded$1.L$5;
                                    l = (Long) authRepositoryImpl$renewPremiumIfNeeded$1.L$4;
                                    r12 = (String) authRepositoryImpl$renewPremiumIfNeeded$1.L$3;
                                    str2 = (String) authRepositoryImpl$renewPremiumIfNeeded$1.L$2;
                                    continuation = (AuthRepositoryImpl) authRepositoryImpl$renewPremiumIfNeeded$1.L$1;
                                    sessionSnapshot = (SessionSnapshot) authRepositoryImpl$renewPremiumIfNeeded$1.L$0;
                                    ResultKt.throwOnFailure(obj2);
                                    objFirst2 = obj2;
                                    str3 = (String) ((Preferences) objFirst2).get(KEY_USER_PREMIUM);
                                    if (str3 != null) {
                                        intOrNull2 = StringsKt.toIntOrNull(str3);
                                        if (intOrNull2 != null) {
                                            iIntValue2 = intOrNull2.intValue();
                                        } else {
                                            iIntValue2 = 0;
                                        }
                                    } else {
                                        iIntValue2 = 0;
                                    }
                                    if (iIntValue2 <= 0) {
                                        mutex2.unlock((Object) null);
                                        r0 = 0;
                                    } else {
                                        str4 = r12 == true ? 1 : 0;
                                        authRepositoryImpl$renewPremiumIfNeeded$6 = authRepositoryImpl$renewPremiumIfNeeded$1;
                                        authRepositoryImpl$renewPremiumIfNeeded$6.L$0 = SpillingKt.nullOutSpilledVariable(sessionSnapshot);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = r12 == true ? 1 : 0;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = SpillingKt.nullOutSpilledVariable(l);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = mutex2;
                                        authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$4);
                                        authRepositoryImpl$renewPremiumIfNeeded$1.label = 14;
                                        r11 = r12;
                                        if (continuation.savePremiumEntitlement(str4, authRepositoryImpl$renewPremiumIfNeeded$6) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        continuation.premiumDeviceConflict.setValue((Object) null);
                                        Unit unit17 = Unit.INSTANCE;
                                        mutex2.unlock((Object) null);
                                        r0 = r11;
                                    }
                                    obj = Result.constructor-impl((Object) r0);
                                    return obj;
                                case 14:
                                    mutex2 = (Mutex) authRepositoryImpl$renewPremiumIfNeeded$1.L$5;
                                    r11 = (String) authRepositoryImpl$renewPremiumIfNeeded$1.L$3;
                                    continuation = (AuthRepositoryImpl) authRepositoryImpl$renewPremiumIfNeeded$1.L$1;
                                    ResultKt.throwOnFailure(obj2);
                                    continuation.premiumDeviceConflict.setValue((Object) null);
                                    Unit unit18 = Unit.INSTANCE;
                                    mutex2.unlock((Object) null);
                                    r0 = r11;
                                    obj = Result.constructor-impl((Object) r0);
                                    return obj;
                                default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } catch (Throwable th) {
                            mutex2.unlock((Object) null);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        mutex.unlock((Object) null);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    mutex3.unlock((Object) null);
                    throw th3;
                }
            } catch (ApiException e) {
                apiException = e;
                boolean zIsPremiumDeviceLimit = ApiErrorPolicyKt.isPremiumDeviceLimit(premiumEntitlement);
                z = zIsPremiumDeviceLimit;
                if (zIsPremiumDeviceLimit || apiException.getStatusCode() == 403) {
                    premiumDeviceConflict = z ? toPremiumDeviceConflict(apiException) : null;
                    mutex = continuation.tokenLoadMutex;
                    authRepositoryImpl$renewPremiumIfNeeded$2 = authRepositoryImpl$renewPremiumIfNeeded$1;
                    authRepositoryImpl$renewPremiumIfNeeded$1.L$0 = sessionSnapshot;
                    authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = continuation;
                    authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                    authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = SpillingKt.nullOutSpilledVariable(l);
                    authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = apiException;
                    authRepositoryImpl$renewPremiumIfNeeded$1.L$5 = premiumDeviceConflict;
                    authRepositoryImpl$renewPremiumIfNeeded$1.L$6 = SpillingKt.nullOutSpilledVariable(authRepositoryImpl$renewPremiumIfNeeded$2);
                    authRepositoryImpl$renewPremiumIfNeeded$1.L$7$5f790d9c = mutex;
                    authRepositoryImpl$renewPremiumIfNeeded$1.Z$0 = z;
                    authRepositoryImpl$renewPremiumIfNeeded$1.label = 7;
                    if (mutex.lock((Object) null, authRepositoryImpl$renewPremiumIfNeeded$2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                throw apiException;
            } catch (InvalidTokenException e2) {
                e = e2;
                AuthRepositoryImpl$renewPremiumIfNeeded$1 authRepositoryImpl$renewPremiumIfNeeded$24 = authRepositoryImpl$renewPremiumIfNeeded$1;
                authRepositoryImpl$renewPremiumIfNeeded$24.L$0 = SpillingKt.nullOutSpilledVariable(sessionSnapshot);
                authRepositoryImpl$renewPremiumIfNeeded$1.L$1 = SpillingKt.nullOutSpilledVariable(continuation);
                authRepositoryImpl$renewPremiumIfNeeded$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                authRepositoryImpl$renewPremiumIfNeeded$1.L$3 = SpillingKt.nullOutSpilledVariable(l);
                authRepositoryImpl$renewPremiumIfNeeded$1.L$4 = e;
                authRepositoryImpl$renewPremiumIfNeeded$1.label = 6;
                if (continuation.closeRejectedSession(sessionSnapshot, e, authRepositoryImpl$renewPremiumIfNeeded$24) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } catch (Throwable th4) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th4));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository
    /* JADX INFO: renamed from: login-0E7RQCE, reason: not valid java name */
    public final Object mo231login0E7RQCE(String email, String password, Continuation<? super Result<User>> continuation) {
        AuthRepositoryImpl$login$1 authRepositoryImpl$login$1;
        if (continuation instanceof AuthRepositoryImpl$login$1) {
            AuthRepositoryImpl$login$1 authRepositoryImpl$login$2 = (AuthRepositoryImpl$login$1) continuation;
            authRepositoryImpl$login$1 = authRepositoryImpl$login$2;
            if ((authRepositoryImpl$login$2.label & Integer.MIN_VALUE) != 0) {
                authRepositoryImpl$login$1.label -= Integer.MIN_VALUE;
            } else {
                authRepositoryImpl$login$1 = new AuthRepositoryImpl$login$1(this, continuation);
            }
        } else {
            authRepositoryImpl$login$1 = new AuthRepositoryImpl$login$1(this, continuation);
        }
        Object $result = authRepositoryImpl$login$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (authRepositoryImpl$login$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                authRepositoryImpl$login$1.L$0 = SpillingKt.nullOutSpilledVariable(email);
                authRepositoryImpl$login$1.L$1 = SpillingKt.nullOutSpilledVariable(password);
                authRepositoryImpl$login$1.label = 1;
                Object objM233loginInternalBWLJW6A = m233loginInternalBWLJW6A(email, password, CollectionsKt.emptyList(), authRepositoryImpl$login$1);
                return objM233loginInternalBWLJW6A == coroutine_suspended ? coroutine_suspended : objM233loginInternalBWLJW6A;
            case 1:
                ResultKt.throwOnFailure($result);
                return ((Result) $result).unbox-impl();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    public final Object requireToken(Continuation<? super String> continuation) {
        C02161 c02161;
        Object objEnsureTokenLoaded;
        if (continuation instanceof C02161) {
            C02161 c02162 = (C02161) continuation;
            c02161 = c02162;
            if ((c02162.label & Integer.MIN_VALUE) != 0) {
                c02161.label -= Integer.MIN_VALUE;
            } else {
                c02161 = new C02161(continuation);
            }
        } else {
            c02161 = new C02161(continuation);
        }
        Object $result = c02161.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c02161.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                C02161 c02163 = c02161;
                c02163.label = 1;
                objEnsureTokenLoaded = ensureTokenLoaded(c02163);
                if (objEnsureTokenLoaded == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objEnsureTokenLoaded = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String str = (String) objEnsureTokenLoaded;
        if (str == null) {
            throw new IllegalStateException("No auth token");
        }
        return str;
    }
}
