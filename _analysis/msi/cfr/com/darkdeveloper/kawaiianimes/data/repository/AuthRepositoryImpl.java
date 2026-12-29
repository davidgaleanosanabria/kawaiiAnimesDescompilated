/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.datastore.core.DataStore
 *  androidx.datastore.preferences.core.MutablePreferences
 *  androidx.datastore.preferences.core.Preferences
 *  androidx.datastore.preferences.core.Preferences$Key
 *  androidx.datastore.preferences.core.PreferencesKeys
 *  androidx.datastore.preferences.core.PreferencesKt
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.Deferred
 *  kotlinx.coroutines.NonCancellable
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableSharedFlow
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.SharedFlowKt
 *  kotlinx.coroutines.flow.StateFlowKt
 *  kotlinx.coroutines.sync.Mutex
 *  kotlinx.coroutines.sync.MutexKt
 *  kotlinx.serialization.DeserializationStrategy
 *  kotlinx.serialization.SerializationStrategy
 *  kotlinx.serialization.internal.ArrayListSerializer
 *  kotlinx.serialization.json.Json
 *  kotlinx.serialization.json.JsonBuilder
 *  kotlinx.serialization.json.JsonElement
 *  kotlinx.serialization.json.JsonElementKt
 *  kotlinx.serialization.json.JsonKt
 *  kotlinx.serialization.json.JsonPrimitive
 */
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
import com.darkdeveloper.kawaiianimes.data.remote.api.ApiException;
import com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService;
import com.darkdeveloper.kawaiianimes.data.remote.api.SessionRejections;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiPremiumSessionDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.AuthResponseDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.PointsResponseDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.UserDto;
import com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl;
import com.darkdeveloper.kawaiianimes.data.repository.RemoteProfileFrames;
import com.darkdeveloper.kawaiianimes.data.security.PremiumTimeReference;
import com.darkdeveloper.kawaiianimes.data.security.PremiumTimeReferenceKt;
import com.darkdeveloper.kawaiianimes.data.security.SecureTokenStore;
import com.darkdeveloper.kawaiianimes.di.ApplicationScope;
import com.darkdeveloper.kawaiianimes.domain.model.AuthState;
import com.darkdeveloper.kawaiianimes.domain.model.PointsStatus;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumDevice;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumSessionStatus;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository;
import com.darkdeveloper.kawaiianimes.utils.AvatarStorage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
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
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.NonCancellable;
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
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonPrimitive;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u00f0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 \u00b4\u00012\u00020\u0001:\u0006\u00b2\u0001\u00b3\u0001\u00b4\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\b\u0011\u0010\u0012J\u000e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001fH\u0016J\u0010\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u001fH\u0016J\u000e\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u001fH\u0016J&\u0010.\u001a\b\u0012\u0004\u0012\u0002000/2\u0006\u00101\u001a\u00020\u00172\u0006\u00102\u001a\u00020\u0017H\u0096@\u00a2\u0006\u0004\b3\u00104J4\u00105\u001a\b\u0012\u0004\u0012\u0002000/2\u0006\u00101\u001a\u00020\u00172\u0006\u00102\u001a\u00020\u00172\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u001707H\u0096@\u00a2\u0006\u0004\b8\u00109J\b\u0010:\u001a\u00020)H\u0016J6\u0010;\u001a\b\u0012\u0004\u0012\u0002000/2\u0006\u00101\u001a\u00020\u00172\u0006\u00102\u001a\u00020\u00172\u000e\b\u0002\u00106\u001a\b\u0012\u0004\u0012\u00020\u001707H\u0082@\u00a2\u0006\u0004\b<\u00109J.\u0010=\u001a\b\u0012\u0004\u0012\u0002000/2\u0006\u0010>\u001a\u00020\u00172\u0006\u00101\u001a\u00020\u00172\u0006\u00102\u001a\u00020\u0017H\u0096@\u00a2\u0006\u0004\b?\u0010@J\u0016\u0010A\u001a\b\u0012\u0004\u0012\u00020B0/H\u0096@\u00a2\u0006\u0004\bC\u0010DJ\u0016\u0010E\u001a\b\u0012\u0004\u0012\u0002000/H\u0096@\u00a2\u0006\u0004\bF\u0010DJ\u0016\u0010G\u001a\u00020B2\u0006\u0010H\u001a\u000200H\u0096@\u00a2\u0006\u0002\u0010IJ\u001e\u0010J\u001a\b\u0012\u0004\u0012\u0002000/2\u0006\u0010K\u001a\u00020LH\u0096@\u00a2\u0006\u0004\bM\u0010NJH\u0010O\u001a\b\u0012\u0004\u0012\u0002000/2\b\u0010>\u001a\u0004\u0018\u00010\u00172\b\u00101\u001a\u0004\u0018\u00010\u00172\b\u0010P\u001a\u0004\u0018\u00010\u00172\b\u00102\u001a\u0004\u0018\u00010\u00172\b\u0010Q\u001a\u0004\u0018\u00010\u0017H\u0096@\u00a2\u0006\u0004\bR\u0010SJ\u001e\u0010T\u001a\b\u0012\u0004\u0012\u00020B0/2\u0006\u00101\u001a\u00020\u0017H\u0096@\u00a2\u0006\u0004\bU\u0010VJ.\u0010W\u001a\b\u0012\u0004\u0012\u00020B0/2\u0006\u00101\u001a\u00020\u00172\u0006\u0010X\u001a\u00020\u00172\u0006\u0010Y\u001a\u00020\u0017H\u0096@\u00a2\u0006\u0004\bZ\u0010@J\u0016\u0010[\u001a\b\u0012\u0004\u0012\u00020\\0/H\u0096@\u00a2\u0006\u0004\b]\u0010DJ\u0016\u0010^\u001a\b\u0012\u0004\u0012\u00020\\0/H\u0096@\u00a2\u0006\u0004\b_\u0010DJ\u0016\u0010`\u001a\b\u0012\u0004\u0012\u0002000/H\u0096@\u00a2\u0006\u0004\ba\u0010DJ\u0010\u0010b\u001a\u0004\u0018\u00010\u0017H\u0096@\u00a2\u0006\u0002\u0010DJ\u0010\u0010c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u001fH\u0016J\u0010\u0010d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u001fH\u0016J\u0018\u0010e\u001a\u00020)2\u0006\u0010f\u001a\u00020\u00172\u0006\u0010g\u001a\u00020\u0017H\u0016J\u0018\u0010h\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170/H\u0096@\u00a2\u0006\u0004\bi\u0010DJ \u0010j\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170/2\u0006\u0010k\u001a\u00020lH\u0082@\u00a2\u0006\u0004\bm\u0010nJ \u0010o\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170/2\u0006\u0010k\u001a\u00020lH\u0082@\u00a2\u0006\u0004\bp\u0010nJ\f\u0010q\u001a\u00020\u001a*\u00020rH\u0002J,\u0010s\u001a\b\u0012\u0004\u0012\u00020B0/2\u0006\u0010t\u001a\u00020\u001a2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00170uH\u0096@\u00a2\u0006\u0004\bv\u0010wJ\u001e\u0010x\u001a\u00020\u001a2\u0006\u0010k\u001a\u00020l2\u0006\u0010y\u001a\u00020\u0017H\u0082@\u00a2\u0006\u0002\u0010zJ\u001e\u0010{\u001a\u00020B2\u0006\u0010k\u001a\u00020l2\u0006\u0010|\u001a\u00020\u001aH\u0082@\u00a2\u0006\u0002\u0010}J\u001e\u0010~\u001a\b\u0012\u0004\u0012\u00020\u001a0/2\u0006\u0010y\u001a\u00020\u0017H\u0096@\u00a2\u0006\u0004\b\u007f\u0010VJ\u0018\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u001a0/H\u0096@\u00a2\u0006\u0005\b\u0081\u0001\u0010DJ\u0018\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\u001a0/H\u0096@\u00a2\u0006\u0005\b\u0083\u0001\u0010DJ\u000e\u0010\u0084\u0001\u001a\u00020\u001a*\u00030\u0085\u0001H\u0002J\u000f\u0010\u0086\u0001\u001a\u00020BH\u0096@\u00a2\u0006\u0002\u0010DJ\u000f\u0010\u0087\u0001\u001a\u00020\u0017H\u0082@\u00a2\u0006\u0002\u0010DJ\u000f\u0010\u0088\u0001\u001a\u00020lH\u0082@\u00a2\u0006\u0002\u0010DJ!\u0010\u0089\u0001\u001a\u00020B2\u0006\u0010k\u001a\u00020l2\u0007\u0010\u008a\u0001\u001a\u00020\u001dH\u0082@\u00a2\u0006\u0003\u0010\u008b\u0001J\u0017\u0010\u008c\u0001\u001a\u00020B2\u0006\u0010k\u001a\u00020lH\u0082@\u00a2\u0006\u0002\u0010nJ\"\u0010\u008d\u0001\u001a\u00020\\2\b\u0010\u008e\u0001\u001a\u00030\u008f\u00012\u0006\u0010k\u001a\u00020lH\u0082@\u00a2\u0006\u0003\u0010\u0090\u0001J\u001a\u0010\u0091\u0001\u001a\u0002002\b\u0010\u0092\u0001\u001a\u00030\u0093\u0001H\u0082@\u00a2\u0006\u0003\u0010\u0094\u0001J8\u0010\u0095\u0001\u001a\u00020B2\u0006\u0010f\u001a\u00020\u00172\u0006\u0010H\u001a\u0002002\t\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00172\u000b\b\u0002\u0010\u0097\u0001\u001a\u0004\u0018\u00010lH\u0082@\u00a2\u0006\u0003\u0010\u0098\u0001J<\u0010\u0099\u0001\u001a\u00020B2\u0006\u0010H\u001a\u0002002\n\b\u0002\u0010k\u001a\u0004\u0018\u00010l2\u000b\b\u0002\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u00172\t\b\u0002\u0010\u009b\u0001\u001a\u00020)H\u0082@\u00a2\u0006\u0003\u0010\u009c\u0001J\u0015\u0010\u009d\u0001\u001a\b\u0012\u0004\u0012\u00020'07H\u0096@\u00a2\u0006\u0002\u0010DJ\u001f\u0010\u009e\u0001\u001a\u00020B2\r\u0010\u009f\u0001\u001a\b\u0012\u0004\u0012\u00020'07H\u0096@\u00a2\u0006\u0003\u0010\u00a0\u0001J\u000f\u0010\u00a1\u0001\u001a\u00020'H\u0096@\u00a2\u0006\u0002\u0010DJ\u0019\u0010\u00a2\u0001\u001a\u00020B2\u0007\u0010\u00a3\u0001\u001a\u00020'H\u0096@\u00a2\u0006\u0003\u0010\u00a4\u0001J\u0017\u0010\u00a5\u0001\u001a\u00020B2\u0006\u0010k\u001a\u00020lH\u0082@\u00a2\u0006\u0002\u0010nJ\u0011\u0010\u00a6\u0001\u001a\u0004\u0018\u00010\u0017H\u0082@\u00a2\u0006\u0002\u0010DJ\u001a\u0010\u00a7\u0001\u001a\t\u0012\u0004\u0012\u00020\u00170\u00a8\u00012\b\u0010\u00a9\u0001\u001a\u00030\u0093\u0001H\u0002J\u001a\u0010\u00aa\u0001\u001a\t\u0012\u0004\u0012\u00020\u00170\u00a8\u00012\b\u0010\u00a9\u0001\u001a\u00030\u0093\u0001H\u0002J\u001c\u0010\u00ab\u0001\u001a\u00020L2\u0007\u0010\u00ac\u0001\u001a\u00020\u00062\b\u0010\u00a9\u0001\u001a\u00030\u0093\u0001H\u0002J\u0017\u0010\u00ad\u0001\u001a\u0002002\u0006\u0010H\u001a\u000200H\u0082@\u00a2\u0006\u0002\u0010IJ\u0012\u0010\u00ae\u0001\u001a\u00020L2\u0007\u0010\u00ac\u0001\u001a\u00020\u0006H\u0002J\u0011\u0010\u00af\u0001\u001a\u0004\u0018\u00010\u0017H\u0082@\u00a2\u0006\u0002\u0010DJ\u001a\u0010\u00b0\u0001\u001a\u00020B2\t\u0010\u00b1\u0001\u001a\u0004\u0018\u00010\u0017H\u0082@\u00a2\u0006\u0002\u0010VR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020)X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020)X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00ca\u0001\u000e\b\u00b6\u0001\u0012\t\b\u00b7\u0001\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u00b5\u0001"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;", "apiService", "Lcom/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService;", "dataStore", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "secureTokenStore", "Lcom/darkdeveloper/kawaiianimes/data/security/SecureTokenStore;", "applicationScope", "Lcom/darkdeveloper/kawaiianimes/di/ApplicationScope;", "premiumTime", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumTimeReference;", "sessionRejections", "Lcom/darkdeveloper/kawaiianimes/data/remote/api/SessionRejections;", "remoteProfileFrames", "Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteProfileFrames;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService;Landroidx/datastore/core/DataStore;Lcom/darkdeveloper/kawaiianimes/data/security/SecureTokenStore;Lcom/darkdeveloper/kawaiianimes/di/ApplicationScope;Lcom/darkdeveloper/kawaiianimes/data/security/PremiumTimeReference;Lcom/darkdeveloper/kawaiianimes/data/remote/api/SessionRejections;Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteProfileFrames;)V", "log", "Lco/touchlab/kermit/Logger;", "tokenState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "premiumEntitlementState", "premiumDeviceConflict", "Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumSessionStatus;", "sessionExpirations", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "", "observeSessionExpirations", "Lkotlinx/coroutines/flow/Flow;", "observePremiumDeviceConflict", "tokenLoadMutex", "Lkotlinx/coroutines/sync/Mutex;", "premiumRenewalMutex", "premiumRenewal", "Lcom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$PremiumRenewal;", "sessionGeneration", "", "pendingNetworkLoginNotice", "", "tokenLoaded", "premiumEntitlementLoaded", "observeAuthState", "Lcom/darkdeveloper/kawaiianimes/domain/model/AuthState;", "login", "Lkotlin/Result;", "Lcom/darkdeveloper/kawaiianimes/domain/model/User;", "email", "password", "login-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "replacePremiumDevices", "deviceIds", "", "replacePremiumDevices-BWLJW6A", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "consumeNetworkLoginNotice", "loginInternal", "loginInternal-BWLJW6A", "register", "name", "register-BWLJW6A", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logout", "", "logout-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserData", "getUserData-IoAF18A", "updateLocalUser", "user", "(Lcom/darkdeveloper/kawaiianimes/domain/model/User;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAppearance", "appearance", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "updateAppearance-gIAlu-s", "(Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateProfile", "currentPassword", "avatar", "updateProfile-hUnOzRk", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestPasswordCode", "requestPasswordCode-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restorePassword", "code", "newPassword", "restorePassword-BWLJW6A", "getPointsStatus", "Lcom/darkdeveloper/kawaiianimes/domain/model/PointsStatus;", "getPointsStatus-IoAF18A", "earnPoint", "earnPoint-IoAF18A", "spendPoint", "spendPoint-IoAF18A", "getToken", "observeToken", "observePremiumEntitlement", "isCurrentPremiumLicense", "token", "license", "renewPremiumEntitlement", "renewPremiumEntitlement-IoAF18A", "renewPremiumForSession", "session", "Lcom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$SessionSnapshot;", "renewPremiumForSession-gIAlu-s", "(Lcom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$SessionSnapshot;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "renewPremiumIfNeeded", "renewPremiumIfNeeded-gIAlu-s", "toPremiumDeviceConflict", "Lcom/darkdeveloper/kawaiianimes/data/remote/api/ApiException;", "resolvePremiumDeviceConflict", "conflict", "", "resolvePremiumDeviceConflict-0E7RQCE", "(Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumSessionStatus;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "revokeOtherDevice", "deviceId", "(Lcom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$SessionSnapshot;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePremiumDeviceConflict", "status", "(Lcom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$SessionSnapshot;Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumSessionStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "revokePremiumDevice", "revokePremiumDevice-gIAlu-s", "getPremiumSession", "getPremiumSession-IoAF18A", "activatePremiumSession", "activatePremiumSession-IoAF18A", "toDomainStatus", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiPremiumSessionDto;", "attemptLegacyMigration", "requireToken", "captureSession", "closeRejectedSession", "error", "(Lcom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$SessionSnapshot;Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkSession", "mapAndSavePointsStatus", "response", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/PointsResponseDto;", "(Lcom/darkdeveloper/kawaiianimes/data/remote/dto/PointsResponseDto;Lcom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$SessionSnapshot;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "currentUserWithBalance", "balance", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveAuth", "premiumEntitlement", "expected", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/domain/model/User;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$SessionSnapshot;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveUser", "entitlement", "updateEntitlement", "(Lcom/darkdeveloper/kawaiianimes/domain/model/User;Lcom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$SessionSnapshot;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAdTimestamps", "saveAdTimestamps", "timestamps", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getServerCooldownUntil", "saveServerCooldownUntil", "timestamp", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAuth", "ensureTokenLoaded", "localFrameKey", "Landroidx/datastore/preferences/core/Preferences$Key;", "userId", "localNameColorKey", "readLocalFreeAppearance", "prefs", "restoreLocalFrame", "readAppearance", "ensurePremiumEntitlementLoaded", "savePremiumEntitlement", "value", "PremiumRenewal", "SessionSnapshot", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nAuthRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 4 Json.kt\nkotlinx/serialization/json/JsonKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 Logger.kt\nco/touchlab/kermit/Logger\n+ 7 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,721:1\n1#2:722\n1#2:878\n117#3,10:723\n117#3,10:733\n117#3,10:743\n117#3,10:753\n117#3,10:763\n117#3,10:773\n117#3,7:787\n125#3,2:800\n117#3,10:817\n117#3,10:827\n117#3,10:837\n117#3,10:847\n117#3,10:857\n117#3,10:881\n117#3,10:891\n117#3,10:901\n335#4:783\n2091#5,3:784\n1945#5,2:794\n2091#5,3:796\n1947#5:799\n3076#5,3:802\n3076#5,3:805\n2091#5,3:808\n2091#5,3:811\n2091#5,3:814\n1801#5,10:867\n2199#5:877\n2200#5:879\n1811#5:880\n102#6,2:911\n104#6:922\n102#6,2:923\n104#6:934\n31#7,9:913\n31#7,9:925\n*S KotlinDebug\n*F\n+ 1 AuthRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl\n*L\n603#1:878\n216#1:723,10\n227#1:733,10\n321#1:743,10\n333#1:753,10\n357#1:763,10\n367#1:773,10\n392#1:787,7\n392#1:800,2\n429#1:817,10\n434#1:827,10\n488#1:837,10\n552#1:847,10\n576#1:857,10\n622#1:881,10\n654#1:891,10\n697#1:901,10\n379#1:783\n383#1:784,3\n395#1:794,2\n395#1:796,3\n395#1:799\n400#1:802,3\n401#1:805,3\n409#1:808,3\n410#1:811,3\n416#1:814,3\n603#1:867,10\n603#1:877\n603#1:879\n603#1:880\n710#1:911,2\n710#1:922\n716#1:923,2\n716#1:934\n710#1:913,9\n716#1:925,9\n*E\n"})
public final class AuthRepositoryImpl
implements AuthRepository {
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
    private static final long PREMIUM_RENEWAL_WINDOW_SECONDS = 60L;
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

    /*
     * WARNING - void declaration
     */
    private AuthRepositoryImpl(KawaiiApiService apiService, DataStore<Preferences> dataStore, SecureTokenStore secureTokenStore, ApplicationScope applicationScope, PremiumTimeReference premiumTime, SessionRejections sessionRejections, RemoteProfileFrames remoteProfileFrames) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)apiService, (String)"apiService");
        Intrinsics.checkNotNullParameter(dataStore, (String)"dataStore");
        Intrinsics.checkNotNullParameter((Object)secureTokenStore, (String)"secureTokenStore");
        Intrinsics.checkNotNullParameter((Object)applicationScope, (String)"applicationScope");
        Intrinsics.checkNotNullParameter((Object)premiumTime, (String)"premiumTime");
        Intrinsics.checkNotNullParameter((Object)sessionRejections, (String)"sessionRejections");
        this.apiService = var1_1;
        this.dataStore = var2_2;
        this.secureTokenStore = var3_3;
        this.applicationScope = applicationScope;
        this.premiumTime = premiumTime;
        this.sessionRejections = sessionRejections;
        this.remoteProfileFrames = remoteProfileFrames;
        this.log = Logger.Companion.withTag("AuthRepository");
        this.tokenState = StateFlowKt.MutableStateFlow(null);
        this.premiumEntitlementState = StateFlowKt.MutableStateFlow(null);
        this.premiumDeviceConflict = StateFlowKt.MutableStateFlow(null);
        this.sessionExpirations = SharedFlowKt.MutableSharedFlow$default((int)0, (int)1, null, (int)5, null);
        this.tokenLoadMutex = MutexKt.Mutex$default((boolean)false, (int)1, null);
        this.premiumRenewalMutex = MutexKt.Mutex$default((boolean)false, (int)1, null);
        BuildersKt.launch$default((CoroutineScope)this.applicationScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ AuthRepositoryImpl this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                CoroutineScope coroutineScope = (CoroutineScope)this.L$0;
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void $this$launch;
                        ResultKt.throwOnFailure((Object)$result);
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)coroutineScope);
                        this.label = 1;
                        if (this.this$0.sessionRejections.getEvents().collect(new FlowCollector((CoroutineScope)$this$launch, this.this$0){
                            private /* synthetic */ CoroutineScope $$this$launch;
                            private /* synthetic */ AuthRepositoryImpl this$0;
                            {
                                void var2_2;
                                void var1_1;
                                this.$$this$launch = var1_1;
                                this.this$0 = var2_2;
                            }

                            /*
                             * Unable to fully structure code
                             */
                            public final Object emit(SessionRejections.Rejection rejection, Continuation<? super Unit> $completion) {
                                if (!($completion instanceof emit.1)) ** GOTO lbl-1000
                                var5_5 = $completion;
                                if ((var5_5.label & -2147483648) != 0) {
                                    var5_5.label -= -2147483648;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    $continuation = new ContinuationImpl(this, $completion){
                                        Object L$0;
                                        Object L$1;
                                        Object L$2;
                                        /* synthetic */ Object result;
                                        private /* synthetic */ 1<T> this$0;
                                        int label;
                                        {
                                            void var2_2;
                                            void var1_1;
                                            this.this$0 = var1_1;
                                            super((Continuation)var2_2);
                                        }

                                        /*
                                         * WARNING - void declaration
                                         */
                                        public final Object invokeSuspend(Object $result) {
                                            void var1_1;
                                            this.result = var1_1;
                                            this.label |= Integer.MIN_VALUE;
                                            return this.this$0.emit(null, (Continuation<Unit>)((Continuation)this));
                                        }
                                    };
                                }
                                $result = $continuation.result;
                                var6_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch ($continuation.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)$result);
                                        var3_7 = this.$$this$launch;
                                        var4_8 = this.this$0;
                                        $continuation.L$0 = rejection;
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)$this$emit_u24lambda_u240);
                                        $continuation.label = 1;
                                        v0 = AuthRepositoryImpl.access$captureSession(var4_8, (Continuation)$continuation);
                                        ** if (v0 != var6_6) goto lbl22
lbl21:
                                        // 1 sources

                                        return var6_6;
lbl22:
                                        // 1 sources

                                        ** GOTO lbl30
                                    }
                                    case 1: {
                                        (CoroutineScope)$continuation.L$1;
                                        rejection = (SessionRejections.Rejection)$continuation.L$0;
                                        try {
                                            ResultKt.throwOnFailure((Object)$result);
                                            v0 = $result;
lbl30:
                                            // 2 sources

                                            $this$emit_u24lambda_u240 = Result.constructor-impl((Object)((SessionSnapshot)v0));
                                        }
                                        catch (Throwable $result) {
                                            $this$emit_u24lambda_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$result));
                                        }
                                        session = (SessionSnapshot)(Result.isFailure-impl((Object)$this$emit_u24lambda_u240) != false ? null : $this$emit_u24lambda_u240);
                                        if (!Intrinsics.areEqual((Object)(session != null ? session.getToken() : null), (Object)rejection.getToken())) ** GOTO lbl64
                                        $this$emit_u24lambda_u240 = this.$$this$launch;
                                        var4_8 = this.this$0;
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_7);
                                        $continuation.label = 2;
                                        if (AuthRepositoryImpl.access$closeRejectedSession$831d4ca(var4_8, session, rejection.getError(), $continuation) == var6_6) {
                                            return var6_6;
                                        }
                                        ** GOTO lbl57
                                    }
                                    case 2: {
                                        (CoroutineScope)$continuation.L$2;
                                        (SessionSnapshot)$continuation.L$1;
                                        (SessionRejections.Rejection)$continuation.L$0;
                                        try {
                                            ResultKt.throwOnFailure((Object)var2_2);
lbl57:
                                            // 2 sources

                                            Result.constructor-impl((Object)Unit.INSTANCE);
                                        }
                                        catch (Throwable var2_4) {
                                            Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var2_4));
                                        }
lbl64:
                                        // 3 sources

                                        return Unit.INSTANCE;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        }, (Continuation)this) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var1_1;
                1 var2_2;
                var2_2 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                return (Continuation)var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    public /* synthetic */ AuthRepositoryImpl(KawaiiApiService kawaiiApiService, DataStore dataStore, SecureTokenStore secureTokenStore, ApplicationScope applicationScope, PremiumTimeReference premiumTimeReference, SessionRejections sessionRejections, RemoteProfileFrames remoteProfileFrames, int n) {
        premiumTimeReference = PremiumTimeReferenceKt.getAppPremiumTime();
        this(kawaiiApiService, (DataStore<Preferences>)dataStore, secureTokenStore, applicationScope, premiumTimeReference, sessionRejections, remoteProfileFrames);
    }

    @Override
    public final Flow<Throwable> observeSessionExpirations() {
        return (Flow)FlowKt.asSharedFlow(this.sessionExpirations);
    }

    @Override
    public final Flow<PremiumSessionStatus> observePremiumDeviceConflict() {
        return (Flow)this.premiumDeviceConflict;
    }

    @Override
    public final Flow<AuthState> observeAuthState() {
        return FlowKt.flow((Function2)((Function2)new Function2<FlowCollector<? super AuthState>, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ AuthRepositoryImpl this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var2_2 = (FlowCollector)this.L$0;
                var3_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.L$0 = $this$flow;
                        this.label = 1;
                        if (AuthRepositoryImpl.access$ensureTokenLoaded(this.this$0, (Continuation)this) == var3_3) {
                            return var3_3;
                        }
                        ** GOTO lbl13
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
lbl13:
                        // 2 sources

                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                        this.label = 2;
                        if (FlowKt.emitAll((FlowCollector)$this$flow, (Flow)FlowKt.combine((Flow)AuthRepositoryImpl.access$getDataStore$p(this.this$0).getData(), (Flow)((Flow)AuthRepositoryImpl.access$getTokenState$p(this.this$0)), (Function3)((Function3)new Function3<Preferences, String, Continuation<? super AuthState>, Object>(this.this$0, null){
                            private int label;
                            private /* synthetic */ Preferences L$0$5f790d9c;
                            private /* synthetic */ Object L$1;
                            private /* synthetic */ AuthRepositoryImpl this$0;
                            {
                                void var2_2;
                                void var1_1;
                                this.this$0 = var1_1;
                                super(3, (Continuation)var2_2);
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Object invokeSuspend(Object $result) {
                                void token;
                                int userId;
                                void prefs;
                                Preferences preferences = this.L$0$5f790d9c;
                                String string2 = (String)this.L$1;
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                ResultKt.throwOnFailure((Object)$result);
                                Object object = (String)prefs.get(AuthRepositoryImpl.access$getKEY_USER_ID$cp());
                                int n = object != null && (object = StringsKt.toIntOrNull((String)object)) != null ? (Integer)object : (userId = 0);
                                if (token != null && userId > 0) {
                                    Object object2;
                                    Object object3;
                                    void var1_2;
                                    String string3;
                                    String string4 = (String)prefs.get(AuthRepositoryImpl.access$getKEY_USER_NAME$cp());
                                    if (string4 == null) {
                                        string4 = "";
                                    }
                                    if ((string3 = (String)prefs.get(AuthRepositoryImpl.access$getKEY_USER_EMAIL$cp())) == null) {
                                        string3 = "";
                                    }
                                    return new AuthState.LoggedIn(new User((int)var1_2, string4, string3, (String)prefs.get(AuthRepositoryImpl.access$getKEY_USER_AVATAR$cp()), (object3 = (String)prefs.get(AuthRepositoryImpl.access$getKEY_USER_PREMIUM$cp())) != null && (object3 = StringsKt.toIntOrNull((String)object3)) != null ? (Integer)object3 : 0, (object2 = (String)prefs.get(AuthRepositoryImpl.access$getKEY_USER_POINTS$cp())) != null && (object2 = StringsKt.toIntOrNull((String)object2)) != null ? (Integer)object2 : 0, (String)prefs.get(AuthRepositoryImpl.access$getKEY_USER_LAST_AD_AT$cp()), AuthRepositoryImpl.access$readAppearance(this.this$0, preferences)), string2);
                                }
                                return AuthState.LoggedOut.INSTANCE;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke(Preferences p1, String p2, Continuation<? super AuthState> p3) {
                                void var2_2;
                                void var1_1;
                                var var3_3;
                                var3_3 = new /* invalid duplicate definition of identical inner class */;
                                v0.L$0$5f790d9c = var1_1;
                                var3_3.L$1 = var2_2;
                                return var3_3.invokeSuspend(Unit.INSTANCE);
                            }
                        })), (Continuation)((Continuation)this)) == var3_3) {
                            return var3_3;
                        }
                        ** GOTO lbl20
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)var1_1);
lbl20:
                        // 2 sources

                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var1_1;
                observeAuthState.1 var2_2;
                var2_2 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                return (Continuation)var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(FlowCollector<? super AuthState> p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public final Object login-0E7RQCE(String email, String password, Continuation<? super Result<User>> $completion) {
        if (!($completion instanceof login.1)) ** GOTO lbl-1000
        var4_6 = $completion;
        if ((var4_6.label & -2147483648) != 0) {
            var4_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation /* !! */  = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    Object object = this.this$0.login-0E7RQCE(null, null, (Continuation<? super Result<User>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation /* !! */ .result;
        var5_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation /* !! */ .label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation /* !! */ .L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation /* !! */ .L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_4);
                $continuation /* !! */ .label = 1;
                var1_2 = 4;
                var6_8 = $continuation /* !! */ ;
                $continuation /* !! */  = null;
                $result = password;
                var2_4 = email;
                var1_3 = this;
                $continuation /* !! */  = CollectionsKt.emptyList();
                v0 = var1_3.loginInternal-BWLJW6A(var2_4, (String)$result, (List<String>)$continuation /* !! */ , (Continuation<? super Result<User>>)var6_8);
                if (v0 == var5_7) {
                    return var5_7;
                }
                ** GOTO lbl33
            }
            case 1: {
                (String)$continuation /* !! */ .L$1;
                (String)$continuation /* !! */ .L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = ((Result)var3_5).unbox-impl();
lbl33:
                // 2 sources

                return v0;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object replacePremiumDevices-BWLJW6A(String email, String password, List<String> deviceIds, Continuation<? super Result<User>> $completion) {
        if (!($completion instanceof replacePremiumDevices.1)) ** GOTO lbl-1000
        var5_5 = $completion;
        if ((var5_5.label & -2147483648) != 0) {
            var5_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    Object object = this.this$0.replacePremiumDevices-BWLJW6A(null, null, null, (Continuation<? super Result<User>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var6_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_3);
                $continuation.label = 1;
                v0 = this.loginInternal-BWLJW6A(email, password, deviceIds, (Continuation<? super Result<User>>)$continuation);
                if (v0 == var6_6) {
                    return var6_6;
                }
                ** GOTO lbl29
            }
            case 1: {
                (List)$continuation.L$2;
                (String)$continuation.L$1;
                (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = ((Result)$result).unbox-impl();
lbl29:
                // 2 sources

                return v0;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    public final boolean consumeNetworkLoginNotice() {
        boolean bl = this.pendingNetworkLoginNotice;
        this.pendingNetworkLoginNotice = false;
        return bl;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object loginInternal-BWLJW6A(String email, String password, List<String> deviceIds, Continuation<? super Result<User>> $completion) {
        if (!($completion /* !! */  instanceof loginInternal.1)) ** GOTO lbl-1000
        var8_6 = $completion /* !! */ ;
        if ((var8_6.label & -2147483648) != 0) {
            var8_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion /* !! */ ){
                Object L$0;
                Object L$1;
                Object L$2;
                AuthRepositoryImpl L$3$5f790d9c;
                AuthResponseDto L$4$5f790d9c;
                User L$5$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    Object object = AuthRepositoryImpl.access$loginInternal-BWLJW6A(this.this$0, null, null, null, (Continuation)this);
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var9_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $completion /* !! */  = this;
                $this$loginInternal_BWLJW6A_u24lambda_u240 = (AuthRepositoryImpl)$completion /* !! */ ;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)email);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)password);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)deviceIds);
                $continuation.L$3$5f790d9c = $this$loginInternal_BWLJW6A_u24lambda_u240;
                $continuation.label = 1;
                v0 = $this$loginInternal_BWLJW6A_u24lambda_u240.apiService.login(email, password, deviceIds, (Continuation<? super AuthResponseDto>)$continuation);
                ** if (v0 != var9_8) goto lbl24
lbl23:
                // 1 sources

                return var9_8;
lbl24:
                // 1 sources

                ** GOTO lbl33
            }
            case 1: {
                $this$loginInternal_BWLJW6A_u24lambda_u240 = $continuation.L$3$5f790d9c;
                deviceIds = (List)$continuation.L$2;
                password = (String)$continuation.L$1;
                email = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl33:
                // 2 sources

                response = (AuthResponseDto)v0;
                $this$loginInternal_BWLJW6A_u24lambda_u240.pendingNetworkLoginNotice = response.getPreviousSessionsClosed();
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)email);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)password);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)deviceIds);
                $continuation.L$3$5f790d9c = $this$loginInternal_BWLJW6A_u24lambda_u240;
                $continuation.L$4$5f790d9c = response;
                $continuation.label = 2;
                v1 = $this$loginInternal_BWLJW6A_u24lambda_u240.restoreLocalFrame(DtoMappersKt.toDomain(response.getUser()), (Continuation<? super User>)$continuation);
                ** if (v1 != var9_8) goto lbl44
lbl43:
                // 1 sources

                return var9_8;
lbl44:
                // 1 sources

                ** GOTO lbl54
            }
            case 2: {
                response = $continuation.L$4$5f790d9c;
                $this$loginInternal_BWLJW6A_u24lambda_u240 = $continuation.L$3$5f790d9c;
                deviceIds = (List)$continuation.L$2;
                password = (String)$continuation.L$1;
                email = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl54:
                // 2 sources

                if ((user = (User)v1).isPremium() == 0 && (localAvatar = AvatarStorage.INSTANCE.getAvatarPath(user.getId())) != null) {
                    user = User.copy$default$5a04726d(user, 0, null, null, localAvatar, 0, 0, null, null, 247);
                }
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_3);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_4);
                $continuation.L$3$5f790d9c = $this$loginInternal_BWLJW6A_u24lambda_u240;
                $continuation.L$4$5f790d9c = response;
                $continuation.L$5$5f790d9c = user;
                $continuation.label = 3;
                if (AuthRepositoryImpl.saveAuth$default$11b25ca$637d9d52($this$loginInternal_BWLJW6A_u24lambda_u240, response.getToken(), user, response.getUser().getPremiumEntitlement(), null, $continuation, 8) == var9_8) {
                    return var9_8;
                }
                ** GOTO lbl78
            }
            case 3: {
                user = $continuation.L$5$5f790d9c;
                response = $continuation.L$4$5f790d9c;
                $this$loginInternal_BWLJW6A_u24lambda_u240 = $continuation.L$3$5f790d9c;
                (List)$continuation.L$2;
                (String)$continuation.L$1;
                (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)var7_7);
lbl78:
                    // 2 sources

                    if (user.isPremium() > 0) {
                        BuildersKt.launch$default((CoroutineScope)$this$loginInternal_BWLJW6A_u24lambda_u240.applicationScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(response, $this$loginInternal_BWLJW6A_u24lambda_u240, null){
                            private Object L$1;
                            private int label;
                            private /* synthetic */ Object L$0;
                            private /* synthetic */ AuthResponseDto $response;
                            private /* synthetic */ AuthRepositoryImpl $this_runCatching;
                            {
                                void var3_3;
                                void var2_2;
                                void var1_1;
                                this.$response = var1_1;
                                this.$this_runCatching = var2_2;
                                super(2, (Continuation)var3_3);
                            }

                            /*
                             * Unable to fully structure code
                             */
                            public final Object invokeSuspend(Object $result) {
                                var2_3 = (CoroutineScope)this.L$0;
                                var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)$result);
                                        $result = $this$launch;
                                        var3_5 = this.$this_runCatching;
                                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)$this$launch);
                                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)$this$invokeSuspend_u24lambda_u240);
                                        this.label = 1;
                                        v0 = AuthRepositoryImpl.access$captureSession(var3_5, (Continuation)this);
                                        ** if (v0 != var4_4) goto lbl16
lbl15:
                                        // 1 sources

                                        return var4_4;
lbl16:
                                        // 1 sources

                                        ** GOTO lbl23
                                    }
                                    case 1: {
                                        (CoroutineScope)this.L$1;
                                        try {
                                            ResultKt.throwOnFailure((Object)$this$invokeSuspend_u24lambda_u240);
                                            v0 = $this$invokeSuspend_u24lambda_u240;
lbl23:
                                            // 2 sources

                                            $this$invokeSuspend_u24lambda_u240 = Result.constructor-impl((Object)((SessionSnapshot)v0));
                                        }
                                        catch (Throwable $this$invokeSuspend_u24lambda_u240) {
                                            $this$invokeSuspend_u24lambda_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$this$invokeSuspend_u24lambda_u240));
                                        }
                                        session = (SessionSnapshot)(Result.isFailure-impl((Object)$this$invokeSuspend_u24lambda_u240) != false ? null : $this$invokeSuspend_u24lambda_u240);
                                        if (Intrinsics.areEqual((Object)(session != null ? session.getToken() : null), (Object)this.$response.getToken())) {
                                            this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_3);
                                            this.L$1 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                            this.label = 2;
                                            if (AuthRepositoryImpl.access$renewPremiumForSession-gIAlu-s(this.$this_runCatching, session, (Continuation)this) == var4_4) {
                                                return var4_4;
                                            }
                                        }
                                        ** GOTO lbl42
                                    }
                                    case 2: {
                                        (SessionSnapshot)this.L$1;
                                        ResultKt.throwOnFailure((Object)var1_1);
                                        ((Result)var1_1).unbox-impl();
lbl42:
                                        // 2 sources

                                        return Unit.INSTANCE;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                void var1_1;
                                loginInternal.2.1 var2_2;
                                var2_2 = new /* invalid duplicate definition of identical inner class */;
                                v0.L$0 = var1_1;
                                return (Continuation)var2_2;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                void var2_2;
                                void var1_1;
                                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                    }
                    var4_5 = Result.constructor-impl((Object)user);
                }
                catch (Throwable var1_2) {
                    var4_5 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var1_2));
                }
                return var4_5;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private static /* synthetic */ Object loginInternal-BWLJW6A$default$343bbb63$1c1efe4f(AuthRepositoryImpl authRepositoryImpl, String string2, String string3, List list, login.1 var4_4, int n) {
        list = CollectionsKt.emptyList();
        return authRepositoryImpl.loginInternal-BWLJW6A(string2, string3, list, (Continuation<? super Result<User>>)var4_4);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public final Object register-BWLJW6A(String name, String email, String password, Continuation<? super Result<User>> $completion) {
        if (!($completion /* !! */  instanceof register.1)) ** GOTO lbl-1000
        var8_6 = $completion /* !! */ ;
        if ((var8_6.label & -2147483648) != 0) {
            var8_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion /* !! */ ){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                User L$5$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    Object object = this.this$0.register-BWLJW6A(null, null, null, (Continuation<? super Result<User>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var9_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $completion /* !! */  = this;
                $this$register_BWLJW6A_u24lambda_u240 = (AuthRepositoryImpl)$completion /* !! */ ;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)name);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)email);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)password);
                $continuation.L$3 = $this$register_BWLJW6A_u24lambda_u240;
                $continuation.label = 1;
                v0 = $this$register_BWLJW6A_u24lambda_u240.apiService.register(name, email, password, (Continuation<? super AuthResponseDto>)$continuation);
                ** if (v0 != var9_8) goto lbl24
lbl23:
                // 1 sources

                return var9_8;
lbl24:
                // 1 sources

                ** GOTO lbl33
            }
            case 1: {
                $this$register_BWLJW6A_u24lambda_u240 = (AuthRepositoryImpl)$continuation.L$3;
                password = (String)$continuation.L$2;
                email = (String)$continuation.L$1;
                name = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl33:
                // 2 sources

                response = (AuthResponseDto)v0;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)name);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)email);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)password);
                $continuation.L$3 = $this$register_BWLJW6A_u24lambda_u240;
                $continuation.L$4 = response;
                $continuation.label = 2;
                v1 = $this$register_BWLJW6A_u24lambda_u240.restoreLocalFrame(DtoMappersKt.toDomain(response.getUser()), (Continuation<? super User>)$continuation);
                ** if (v1 != var9_8) goto lbl43
lbl42:
                // 1 sources

                return var9_8;
lbl43:
                // 1 sources

                ** GOTO lbl53
            }
            case 2: {
                response = (AuthResponseDto)$continuation.L$4;
                $this$register_BWLJW6A_u24lambda_u240 = (AuthRepositoryImpl)$continuation.L$3;
                password = (String)$continuation.L$2;
                email = (String)$continuation.L$1;
                name = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl53:
                // 2 sources

                user = (User)v1;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_3);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_4);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$register_BWLJW6A_u24lambda_u240);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)response);
                $continuation.L$5$5f790d9c = user;
                $continuation.label = 3;
                if (AuthRepositoryImpl.saveAuth$default$11b25ca$637d9d52($this$register_BWLJW6A_u24lambda_u240, response.getToken(), user, response.getUser().getPremiumEntitlement(), null, $continuation, 8) == var9_8) {
                    return var9_8;
                }
                ** GOTO lbl78
            }
            case 3: {
                user = $continuation.L$5$5f790d9c;
                (AuthResponseDto)$continuation.L$4;
                (AuthRepositoryImpl)$continuation.L$3;
                (String)$continuation.L$2;
                (String)$continuation.L$1;
                (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
lbl78:
                    // 2 sources

                    var4_5 = Result.constructor-impl((Object)user);
                }
                catch (Throwable var1_2) {
                    var4_5 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var1_2));
                }
                return var4_5;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public final Object logout-IoAF18A(Continuation<? super Result<Unit>> $completion) {
        if (!($completion /* !! */  instanceof logout.1)) ** GOTO lbl-1000
        var4_3 = $completion /* !! */ ;
        if ((var4_3.label & -2147483648) != 0) {
            var4_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion /* !! */ ){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    Object object = this.this$0.logout-IoAF18A((Continuation<? super Result<Unit>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var5_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $completion /* !! */  = this;
                $this$logout_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl)$completion /* !! */ ;
                $continuation.L$0 = $this$logout_IoAF18A_u24lambda_u240;
                $continuation.label = 1;
                v0 = $this$logout_IoAF18A_u24lambda_u240.captureSession((Continuation<? super SessionSnapshot>)$continuation);
                ** if (v0 != var5_6) goto lbl21
lbl20:
                // 1 sources

                return var5_6;
lbl21:
                // 1 sources

                ** GOTO lbl27
            }
            case 1: {
                $this$logout_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                session = (SessionSnapshot)v0;
                $result = $this$logout_IoAF18A_u24lambda_u240;
                $this$logout_IoAF18A_u24lambda_u240_u240 = $result;
                $continuation.L$0 = $this$logout_IoAF18A_u24lambda_u240;
                $continuation.L$1 = session;
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_4);
                $continuation.label = 2;
                if ($this$logout_IoAF18A_u24lambda_u240_u240.apiService.logout(session.getToken(), (Continuation<? super Unit>)$continuation) == var5_6) {
                    return var5_6;
                }
                ** GOTO lbl47
            }
            case 2: {
                (AuthRepositoryImpl)$continuation.L$2;
                session = (SessionSnapshot)$continuation.L$1;
                $this$logout_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var3_4);
lbl47:
                // 2 sources

                Result.constructor-impl((Object)Unit.INSTANCE);
                {
                    catch (Throwable var3_5) {
                        Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var3_5));
                    }
                }
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_7);
                $continuation.L$2 = null;
                $continuation.label = 3;
                if ($this$logout_IoAF18A_u24lambda_u240.clearAuth(session, (Continuation<? super Unit>)$continuation) == var5_6) {
                    return var5_6;
                }
                ** GOTO lbl68
            }
            case 3: {
                (SessionSnapshot)$continuation.L$1;
                (AuthRepositoryImpl)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)var3_4);
lbl68:
                    // 2 sources

                    var1_1 = Result.constructor-impl((Object)Unit.INSTANCE);
                }
                catch (Throwable var1_2) {
                    var1_1 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var1_2));
                }
                return var1_1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public final Object getUserData-IoAF18A(Continuation<? super Result<User>> $completion) {
        if (!($completion /* !! */  instanceof getUserData.1)) ** GOTO lbl-1000
        var7_3 = $completion /* !! */ ;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion /* !! */ ){
                Object L$0;
                Object L$1;
                Object L$2;
                User L$3$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    Object object = this.this$0.getUserData-IoAF18A((Continuation<? super Result<User>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $completion /* !! */  = this;
                $this$getUserData_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl)$completion /* !! */ ;
                $continuation.L$0 = $this$getUserData_IoAF18A_u24lambda_u240;
                $continuation.label = 1;
                v0 = $this$getUserData_IoAF18A_u24lambda_u240.captureSession((Continuation<? super SessionSnapshot>)$continuation);
                ** if (v0 != var8_5) goto lbl21
lbl20:
                // 1 sources

                return var8_5;
lbl21:
                // 1 sources

                ** GOTO lbl27
            }
            case 1: {
                $this$getUserData_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                session = (SessionSnapshot)v0;
                $continuation.L$0 = $this$getUserData_IoAF18A_u24lambda_u240;
                $continuation.L$1 = session;
                $continuation.label = 2;
                v1 = $this$getUserData_IoAF18A_u24lambda_u240.apiService.getUserData(session.getToken(), (Continuation<? super UserDto>)$continuation);
                ** if (v1 != var8_5) goto lbl34
lbl33:
                // 1 sources

                return var8_5;
lbl34:
                // 1 sources

                ** GOTO lbl41
            }
            case 2: {
                session = (SessionSnapshot)$continuation.L$1;
                $this$getUserData_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl41:
                // 2 sources

                userDto = (UserDto)v1;
                $continuation.L$0 = $this$getUserData_IoAF18A_u24lambda_u240;
                $continuation.L$1 = session;
                $continuation.L$2 = userDto;
                $continuation.label = 3;
                v2 = $this$getUserData_IoAF18A_u24lambda_u240.restoreLocalFrame(DtoMappersKt.toDomain(userDto), (Continuation<? super User>)$continuation);
                ** if (v2 != var8_5) goto lbl49
lbl48:
                // 1 sources

                return var8_5;
lbl49:
                // 1 sources

                ** GOTO lbl57
            }
            case 3: {
                userDto = (UserDto)$continuation.L$2;
                session = (SessionSnapshot)$continuation.L$1;
                $this$getUserData_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl57:
                // 2 sources

                if ((user = (User)v2).isPremium() != 0) ** GOTO lbl79
                $continuation.L$0 = $this$getUserData_IoAF18A_u24lambda_u240;
                $continuation.L$1 = session;
                $continuation.L$2 = userDto;
                $continuation.L$3$5f790d9c = user;
                $continuation.label = 4;
                v3 = FlowKt.first((Flow)$this$getUserData_IoAF18A_u24lambda_u240.dataStore.getData(), (Continuation)$continuation);
                ** if (v3 != var8_5) goto lbl66
lbl65:
                // 1 sources

                return var8_5;
lbl66:
                // 1 sources

                ** GOTO lbl75
            }
            case 4: {
                user = $continuation.L$3$5f790d9c;
                userDto = (UserDto)$continuation.L$2;
                session = (SessionSnapshot)$continuation.L$1;
                $this$getUserData_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl75:
                // 2 sources

                if ((v4 = (String)((Preferences)v3).get(AuthRepositoryImpl.KEY_USER_AVATAR)) == null) {
                    v4 = localAvatar = AvatarStorage.INSTANCE.getAvatarPath(user.getId());
                }
                if (!(($result = (CharSequence)v4) == null || StringsKt.isBlank((CharSequence)$result) != false)) {
                    user = User.copy$default$5a04726d(user, 0, null, null, localAvatar, 0, 0, null, null, 247);
                }
lbl79:
                // 4 sources

                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_6);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_7);
                $continuation.L$3$5f790d9c = user;
                $continuation.label = 5;
                if ($this$getUserData_IoAF18A_u24lambda_u240.saveUser(user, session, userDto.getPremiumEntitlement(), userDto.getPremiumEntitlement() != null || userDto.isPremium() == 0, (Continuation<? super Unit>)$continuation) == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl97
            }
            case 5: {
                user = $continuation.L$3$5f790d9c;
                (UserDto)$continuation.L$2;
                (SessionSnapshot)$continuation.L$1;
                (AuthRepositoryImpl)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
lbl97:
                    // 2 sources

                    var1_1 = Result.constructor-impl((Object)user);
                }
                catch (Throwable var1_2) {
                    var1_1 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var1_2));
                }
                return var1_1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object updateLocalUser(User user, Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateLocalUser.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateLocalUser(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = user;
                $continuation.label = 1;
                if (this.ensureTokenLoaded((Continuation<? super String>)$continuation) == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                user = (User)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
lbl20:
                // 2 sources

                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.label = 2;
                if (AuthRepositoryImpl.saveUser$default$2171806a$16479506(this, user, null, null, false, $continuation, 14) == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl29
            }
            case 2: {
                (User)var3_3.L$0;
                ResultKt.throwOnFailure((Object)var2_2);
lbl29:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Exception decompiling
     */
    @Override
    public final Object updateAppearance-gIAlu-s(ProfileAppearance appearance, Continuation<? super Result<User>> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [23[CASE], 16[SWITCH]], but top level block is 7[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public final Object updateProfile-hUnOzRk(String name, String email, String currentPassword, String password, String avatar, Continuation<? super Result<User>> $completion) {
        if (!($completion /* !! */  instanceof updateProfile.1)) ** GOTO lbl-1000
        var12_8 = $completion /* !! */ ;
        if ((var12_8.label & -2147483648) != 0) {
            var12_8.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion /* !! */ ){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                Object L$7;
                User L$8$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    Object object = this.this$0.updateProfile-hUnOzRk(null, null, null, null, null, (Continuation<? super Result<User>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var13_10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $completion /* !! */  = this;
                $this$updateProfile_hUnOzRk_u24lambda_u240 = (AuthRepositoryImpl)$completion /* !! */ ;
                $continuation.L$0 = name;
                $continuation.L$1 = email;
                $continuation.L$2 = currentPassword;
                $continuation.L$3 = password;
                $continuation.L$4 = avatar;
                $continuation.L$5 = $this$updateProfile_hUnOzRk_u24lambda_u240;
                $continuation.label = 1;
                v0 = $this$updateProfile_hUnOzRk_u24lambda_u240.captureSession((Continuation<? super SessionSnapshot>)$continuation);
                ** if (v0 != var13_10) goto lbl26
lbl25:
                // 1 sources

                return var13_10;
lbl26:
                // 1 sources

                ** GOTO lbl37
            }
            case 1: {
                $this$updateProfile_hUnOzRk_u24lambda_u240 = (AuthRepositoryImpl)$continuation.L$5;
                avatar = (String)$continuation.L$4;
                password = (String)$continuation.L$3;
                currentPassword = (String)$continuation.L$2;
                email = (String)$continuation.L$1;
                name = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl37:
                // 2 sources

                session = (SessionSnapshot)v0;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)name);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)email);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)currentPassword);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)password);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)avatar);
                $continuation.L$5 = $this$updateProfile_hUnOzRk_u24lambda_u240;
                $continuation.L$6 = session;
                $continuation.label = 2;
                v1 = $this$updateProfile_hUnOzRk_u24lambda_u240.apiService.updateProfile(session.getToken(), name, email, currentPassword, password, avatar, (Continuation<? super UserDto>)$continuation);
                ** if (v1 != var13_10) goto lbl49
lbl48:
                // 1 sources

                return var13_10;
lbl49:
                // 1 sources

                ** GOTO lbl61
            }
            case 2: {
                session = (SessionSnapshot)$continuation.L$6;
                $this$updateProfile_hUnOzRk_u24lambda_u240 = (AuthRepositoryImpl)$continuation.L$5;
                avatar = (String)$continuation.L$4;
                password = (String)$continuation.L$3;
                currentPassword = (String)$continuation.L$2;
                email = (String)$continuation.L$1;
                name = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl61:
                // 2 sources

                userDto = (UserDto)v1;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)name);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)email);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)currentPassword);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)password);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)avatar);
                $continuation.L$5 = $this$updateProfile_hUnOzRk_u24lambda_u240;
                $continuation.L$6 = session;
                $continuation.L$7 = userDto;
                $continuation.label = 3;
                v2 = $this$updateProfile_hUnOzRk_u24lambda_u240.restoreLocalFrame(DtoMappersKt.toDomain(userDto), (Continuation<? super User>)$continuation);
                ** if (v2 != var13_10) goto lbl74
lbl73:
                // 1 sources

                return var13_10;
lbl74:
                // 1 sources

                ** GOTO lbl87
            }
            case 3: {
                userDto = (UserDto)$continuation.L$7;
                session = (SessionSnapshot)$continuation.L$6;
                $this$updateProfile_hUnOzRk_u24lambda_u240 = (AuthRepositoryImpl)$continuation.L$5;
                avatar = (String)$continuation.L$4;
                password = (String)$continuation.L$3;
                currentPassword = (String)$continuation.L$2;
                email = (String)$continuation.L$1;
                name = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl87:
                // 2 sources

                if ((user = (User)v2).isPremium() != 0) ** GOTO lbl119
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)name);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)email);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)currentPassword);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)password);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)avatar);
                $continuation.L$5 = $this$updateProfile_hUnOzRk_u24lambda_u240;
                $continuation.L$6 = session;
                $continuation.L$7 = userDto;
                $continuation.L$8$5f790d9c = user;
                $continuation.label = 4;
                v3 = FlowKt.first((Flow)$this$updateProfile_hUnOzRk_u24lambda_u240.dataStore.getData(), (Continuation)$continuation);
                ** if (v3 != var13_10) goto lbl101
lbl100:
                // 1 sources

                return var13_10;
lbl101:
                // 1 sources

                ** GOTO lbl115
            }
            case 4: {
                user = $continuation.L$8$5f790d9c;
                userDto = (UserDto)$continuation.L$7;
                session = (SessionSnapshot)$continuation.L$6;
                $this$updateProfile_hUnOzRk_u24lambda_u240 = (AuthRepositoryImpl)$continuation.L$5;
                avatar = (String)$continuation.L$4;
                password = (String)$continuation.L$3;
                currentPassword = (String)$continuation.L$2;
                email = (String)$continuation.L$1;
                name = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl115:
                // 2 sources

                if ((v4 = (String)((Preferences)v3).get(AuthRepositoryImpl.KEY_USER_AVATAR)) == null) {
                    v4 = localAvatar = AvatarStorage.INSTANCE.getAvatarPath(user.getId());
                }
                if (!(($result = (CharSequence)v4) == null || StringsKt.isBlank((CharSequence)$result) != false)) {
                    user = User.copy$default$5a04726d(user, 0, null, null, localAvatar, 0, 0, null, null, 247);
                }
lbl119:
                // 4 sources

                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_3);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_4);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)password);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)avatar);
                $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)$this$updateProfile_hUnOzRk_u24lambda_u240);
                $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)session);
                $continuation.L$7 = SpillingKt.nullOutSpilledVariable((Object)userDto);
                $continuation.L$8$5f790d9c = user;
                $continuation.label = 5;
                if ($this$updateProfile_hUnOzRk_u24lambda_u240.saveUser(user, session, userDto.getPremiumEntitlement(), userDto.getPremiumEntitlement() != null || userDto.isPremium() == 0, (Continuation<? super Unit>)$continuation) == var13_10) {
                    return var13_10;
                }
                ** GOTO lbl152
            }
            case 5: {
                user = $continuation.L$8$5f790d9c;
                (UserDto)$continuation.L$7;
                (SessionSnapshot)$continuation.L$6;
                (AuthRepositoryImpl)$continuation.L$5;
                (String)$continuation.L$4;
                (String)$continuation.L$3;
                (String)$continuation.L$2;
                (String)$continuation.L$1;
                (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
lbl152:
                    // 2 sources

                    var6_7 = Result.constructor-impl((Object)user);
                }
                catch (Throwable var1_2) {
                    var6_7 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var1_2));
                }
                return var6_7;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object requestPasswordCode-gIAlu-s(String email, Continuation<? super Result<Unit>> $completion) {
        if (!($completion instanceof requestPasswordCode.1)) ** GOTO lbl-1000
        var3_4 = $completion;
        if ((var3_4.label & -2147483648) != 0) {
            var3_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    Object object = this.this$0.requestPasswordCode-gIAlu-s(null, (Continuation<? super Result<Unit>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var4_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $result = this;
                $this$requestPasswordCode_gIAlu_s_u24lambda_u240 = (AuthRepositoryImpl)$result;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_3);
                $continuation.label = 1;
                if ($this$requestPasswordCode_gIAlu_s_u24lambda_u240.apiService.requestPasswordCode(email, (Continuation<? super Unit>)$continuation) == var4_5) {
                    return var4_5;
                }
                ** GOTO lbl29
            }
            case 1: {
                (AuthRepositoryImpl)$continuation.L$1;
                (String)var3_4.L$0;
                try {
                    ResultKt.throwOnFailure((Object)var2_3);
lbl29:
                    // 2 sources

                    var2_3 = Result.constructor-impl((Object)Unit.INSTANCE);
                }
                catch (Throwable var1_2) {
                    var2_3 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var1_2));
                }
                return var2_3;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object restorePassword-BWLJW6A(String email, String code, String newPassword, Continuation<? super Result<Unit>> $completion) {
        if (!($completion instanceof restorePassword.1)) ** GOTO lbl-1000
        var5_6 = $completion;
        if ((var5_6.label & -2147483648) != 0) {
            var5_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    Object object = this.this$0.restorePassword-BWLJW6A(null, null, null, (Continuation<? super Result<Unit>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var6_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $result = this;
                $this$restorePassword_BWLJW6A_u24lambda_u240 = (AuthRepositoryImpl)$result;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_3);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_4);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$restorePassword_BWLJW6A_u24lambda_u240);
                $continuation.label = 1;
                if ($this$restorePassword_BWLJW6A_u24lambda_u240.apiService.restorePassword(email, code, newPassword, (Continuation<? super Unit>)$continuation) == var6_7) {
                    return var6_7;
                }
                ** GOTO lbl35
            }
            case 1: {
                (AuthRepositoryImpl)$continuation.L$3;
                (String)$continuation.L$2;
                (String)$continuation.L$1;
                (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)var4_5);
lbl35:
                    // 2 sources

                    var4_5 = Result.constructor-impl((Object)Unit.INSTANCE);
                }
                catch (Throwable var1_2) {
                    var4_5 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var1_2));
                }
                return var4_5;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public final Object getPointsStatus-IoAF18A(Continuation<? super Result<PointsStatus>> $completion) {
        if (!($completion /* !! */  instanceof getPointsStatus.1)) ** GOTO lbl-1000
        var5_3 = $completion /* !! */ ;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion /* !! */ ){
                Object L$0;
                Object L$1;
                AuthRepositoryImpl L$2$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    Object object = this.this$0.getPointsStatus-IoAF18A((Continuation<? super Result<PointsStatus>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $completion /* !! */  = this;
                $this$getPointsStatus_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl)$completion /* !! */ ;
                $continuation.L$0 = $this$getPointsStatus_IoAF18A_u24lambda_u240;
                $continuation.label = 1;
                v0 = $this$getPointsStatus_IoAF18A_u24lambda_u240.captureSession((Continuation<? super SessionSnapshot>)$continuation);
                ** if (v0 != var6_5) goto lbl21
lbl20:
                // 1 sources

                return var6_5;
lbl21:
                // 1 sources

                ** GOTO lbl27
            }
            case 1: {
                $this$getPointsStatus_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                session = (SessionSnapshot)v0;
                var3_7 = $this$getPointsStatus_IoAF18A_u24lambda_u240;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)$this$getPointsStatus_IoAF18A_u24lambda_u240);
                $continuation.L$1 = session;
                $continuation.L$2$5f790d9c = var3_7;
                $continuation.label = 2;
                v1 = $this$getPointsStatus_IoAF18A_u24lambda_u240.apiService.getPointsStatus(session.getToken(), (Continuation<? super PointsResponseDto>)$continuation);
                ** if (v1 != var6_5) goto lbl36
lbl35:
                // 1 sources

                return var6_5;
lbl36:
                // 1 sources

                ** GOTO lbl44
            }
            case 2: {
                var3_7 = $continuation.L$2$5f790d9c;
                session = (SessionSnapshot)$continuation.L$1;
                $this$getPointsStatus_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl44:
                // 2 sources

                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_6);
                $continuation.L$2$5f790d9c = null;
                $continuation.label = 3;
                v2 = var3_7.mapAndSavePointsStatus((PointsResponseDto)v1, session, (Continuation<? super PointsStatus>)$continuation);
                ** if (v2 != var6_5) goto lbl51
lbl50:
                // 1 sources

                return var6_5;
lbl51:
                // 1 sources

                ** GOTO lbl60
            }
            case 3: {
                (SessionSnapshot)$continuation.L$1;
                (AuthRepositoryImpl)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl60:
                    // 2 sources

                    var1_1 = Result.constructor-impl((Object)((PointsStatus)v2));
                }
                catch (Throwable var1_2) {
                    var1_1 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var1_2));
                }
                return var1_1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public final Object earnPoint-IoAF18A(Continuation<? super Result<PointsStatus>> $completion) {
        if (!($completion /* !! */  instanceof earnPoint.1)) ** GOTO lbl-1000
        var5_3 = $completion /* !! */ ;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion /* !! */ ){
                Object L$0;
                Object L$1;
                AuthRepositoryImpl L$2$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    Object object = this.this$0.earnPoint-IoAF18A((Continuation<? super Result<PointsStatus>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $completion /* !! */  = this;
                $this$earnPoint_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl)$completion /* !! */ ;
                $continuation.L$0 = $this$earnPoint_IoAF18A_u24lambda_u240;
                $continuation.label = 1;
                v0 = $this$earnPoint_IoAF18A_u24lambda_u240.captureSession((Continuation<? super SessionSnapshot>)$continuation);
                ** if (v0 != var6_5) goto lbl21
lbl20:
                // 1 sources

                return var6_5;
lbl21:
                // 1 sources

                ** GOTO lbl27
            }
            case 1: {
                $this$earnPoint_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                session = (SessionSnapshot)v0;
                var3_7 = $this$earnPoint_IoAF18A_u24lambda_u240;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)$this$earnPoint_IoAF18A_u24lambda_u240);
                $continuation.L$1 = session;
                $continuation.L$2$5f790d9c = var3_7;
                $continuation.label = 2;
                v1 = $this$earnPoint_IoAF18A_u24lambda_u240.apiService.earnPoint(session.getToken(), (Continuation<? super PointsResponseDto>)$continuation);
                ** if (v1 != var6_5) goto lbl36
lbl35:
                // 1 sources

                return var6_5;
lbl36:
                // 1 sources

                ** GOTO lbl44
            }
            case 2: {
                var3_7 = $continuation.L$2$5f790d9c;
                session = (SessionSnapshot)$continuation.L$1;
                $this$earnPoint_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl44:
                // 2 sources

                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_6);
                $continuation.L$2$5f790d9c = null;
                $continuation.label = 3;
                v2 = var3_7.mapAndSavePointsStatus((PointsResponseDto)v1, session, (Continuation<? super PointsStatus>)$continuation);
                ** if (v2 != var6_5) goto lbl51
lbl50:
                // 1 sources

                return var6_5;
lbl51:
                // 1 sources

                ** GOTO lbl60
            }
            case 3: {
                (SessionSnapshot)$continuation.L$1;
                (AuthRepositoryImpl)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl60:
                    // 2 sources

                    var1_1 = Result.constructor-impl((Object)((PointsStatus)v2));
                }
                catch (Throwable var1_2) {
                    var1_1 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var1_2));
                }
                return var1_1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public final Object spendPoint-IoAF18A(Continuation<? super Result<User>> $completion) {
        if (!($completion /* !! */  instanceof spendPoint.1)) ** GOTO lbl-1000
        var7_3 = $completion /* !! */ ;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion /* !! */ ){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    Object object = this.this$0.spendPoint-IoAF18A((Continuation<? super Result<User>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $completion /* !! */  = this;
                $this$spendPoint_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl)$completion /* !! */ ;
                $continuation.L$0 = $this$spendPoint_IoAF18A_u24lambda_u240;
                $continuation.label = 1;
                v0 = $this$spendPoint_IoAF18A_u24lambda_u240.captureSession((Continuation<? super SessionSnapshot>)$continuation);
                ** if (v0 != var8_5) goto lbl21
lbl20:
                // 1 sources

                return var8_5;
lbl21:
                // 1 sources

                ** GOTO lbl27
            }
            case 1: {
                $this$spendPoint_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                session = (SessionSnapshot)v0;
                $continuation.L$0 = $this$spendPoint_IoAF18A_u24lambda_u240;
                $continuation.L$1 = session;
                $continuation.label = 2;
                v1 = $this$spendPoint_IoAF18A_u24lambda_u240.apiService.spendPoint(session.getToken(), (Continuation<? super PointsResponseDto>)$continuation);
                ** if (v1 != var8_5) goto lbl34
lbl33:
                // 1 sources

                return var8_5;
lbl34:
                // 1 sources

                ** GOTO lbl41
            }
            case 2: {
                session = (SessionSnapshot)$continuation.L$1;
                $this$spendPoint_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl41:
                // 2 sources

                response = (PointsResponseDto)v1;
                v2 = $this$spendPoint_IoAF18A_u24lambda_u240;
                v3 = response.getUser();
                if (v3 == null) ** GOTO lbl47
                v4 = DtoMappersKt.toDomain(v3);
                ** GOTO lbl67
lbl47:
                // 1 sources

                var4_8 = v2;
                $continuation.L$0 = $this$spendPoint_IoAF18A_u24lambda_u240;
                $continuation.L$1 = session;
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)response);
                $continuation.L$3 = var4_8;
                $continuation.label = 3;
                v5 = $this$spendPoint_IoAF18A_u24lambda_u240.currentUserWithBalance(response.getBalance(), (Continuation<? super User>)$continuation);
                ** if (v5 != var8_5) goto lbl56
lbl55:
                // 1 sources

                return var8_5;
lbl56:
                // 1 sources

                ** GOTO lbl65
            }
            case 3: {
                var4_8 = (AuthRepositoryImpl)$continuation.L$3;
                response = (PointsResponseDto)$continuation.L$2;
                session = (SessionSnapshot)$continuation.L$1;
                $this$spendPoint_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl65:
                // 2 sources

                v2 = var4_8;
                v4 = (User)v5;
lbl67:
                // 2 sources

                $continuation.L$0 = $this$spendPoint_IoAF18A_u24lambda_u240;
                $continuation.L$1 = session;
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)response);
                $continuation.L$3 = null;
                $continuation.label = 4;
                v6 = v2.restoreLocalFrame(v4, (Continuation<? super User>)$continuation);
                ** if (v6 != var8_5) goto lbl75
lbl74:
                // 1 sources

                return var8_5;
lbl75:
                // 1 sources

                ** GOTO lbl83
            }
            case 4: {
                response = (PointsResponseDto)$continuation.L$2;
                session = (SessionSnapshot)$continuation.L$1;
                $this$spendPoint_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl83:
                // 2 sources

                if ((user = (User)v6).isPremium() != 0) ** GOTO lbl105
                $continuation.L$0 = $this$spendPoint_IoAF18A_u24lambda_u240;
                $continuation.L$1 = session;
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)response);
                $continuation.L$3 = user;
                $continuation.label = 5;
                v7 = FlowKt.first((Flow)$this$spendPoint_IoAF18A_u24lambda_u240.dataStore.getData(), (Continuation)$continuation);
                ** if (v7 != var8_5) goto lbl92
lbl91:
                // 1 sources

                return var8_5;
lbl92:
                // 1 sources

                ** GOTO lbl101
            }
            case 5: {
                user = (User)$continuation.L$3;
                response = (PointsResponseDto)$continuation.L$2;
                session = (SessionSnapshot)$continuation.L$1;
                $this$spendPoint_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl101:
                // 2 sources

                if ((v8 = (String)((Preferences)v7).get(AuthRepositoryImpl.KEY_USER_AVATAR)) == null) {
                    v8 = localAvatar = AvatarStorage.INSTANCE.getAvatarPath(user.getId());
                }
                if (!(($result = (CharSequence)v8) == null || StringsKt.isBlank((CharSequence)$result) != false)) {
                    user = User.copy$default$5a04726d(user, 0, null, null, localAvatar, 0, 0, null, null, 247);
                }
lbl105:
                // 4 sources

                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_6);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_7);
                $continuation.L$3 = user;
                $continuation.label = 6;
                if (AuthRepositoryImpl.saveUser$default$2171806a$16479506($this$spendPoint_IoAF18A_u24lambda_u240, user, session, null, false, $continuation, 12) == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl123
            }
            case 6: {
                user = (User)$continuation.L$3;
                (PointsResponseDto)$continuation.L$2;
                (SessionSnapshot)$continuation.L$1;
                (AuthRepositoryImpl)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
lbl123:
                    // 2 sources

                    var1_1 = Result.constructor-impl((Object)user);
                }
                catch (Throwable var1_2) {
                    var1_1 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var1_2));
                }
                return var1_1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Ignored method signature, as it can't be verified against descriptor
     * WARNING - void declaration
     */
    @Override
    public final Object getToken$72b156b5(ContinuationImpl $completion) {
        void var1_1;
        return this.ensureTokenLoaded((Continuation<? super String>)var1_1);
    }

    @Override
    public final Flow<String> observeToken() {
        return FlowKt.flow((Function2)((Function2)new Function2<FlowCollector<? super String>, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ AuthRepositoryImpl this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var2_2 = (FlowCollector)this.L$0;
                var3_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.L$0 = $this$flow;
                        this.label = 1;
                        if (AuthRepositoryImpl.access$ensureTokenLoaded(this.this$0, (Continuation)this) == var3_3) {
                            return var3_3;
                        }
                        ** GOTO lbl13
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
lbl13:
                        // 2 sources

                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                        this.label = 2;
                        if (FlowKt.emitAll((FlowCollector)$this$flow, (Flow)((Flow)AuthRepositoryImpl.access$getTokenState$p(this.this$0)), (Continuation)((Continuation)this)) == var3_3) {
                            return var3_3;
                        }
                        ** GOTO lbl20
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)var1_1);
lbl20:
                        // 2 sources

                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var1_1;
                observeToken.1 var2_2;
                var2_2 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                return (Continuation)var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(FlowCollector<? super String> p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @Override
    public final Flow<String> observePremiumEntitlement() {
        return FlowKt.flow((Function2)((Function2)new Function2<FlowCollector<? super String>, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ AuthRepositoryImpl this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var2_2 = (FlowCollector)this.L$0;
                var3_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.L$0 = $this$flow;
                        this.label = 1;
                        if (AuthRepositoryImpl.access$ensurePremiumEntitlementLoaded(this.this$0, (Continuation)this) == var3_3) {
                            return var3_3;
                        }
                        ** GOTO lbl13
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
lbl13:
                        // 2 sources

                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                        this.label = 2;
                        if (FlowKt.emitAll((FlowCollector)$this$flow, (Flow)((Flow)AuthRepositoryImpl.access$getPremiumEntitlementState$p(this.this$0)), (Continuation)((Continuation)this)) == var3_3) {
                            return var3_3;
                        }
                        ** GOTO lbl20
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)var1_1);
lbl20:
                        // 2 sources

                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var1_1;
                observePremiumEntitlement.1 var2_2;
                var2_2 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                return (Continuation)var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(FlowCollector<? super String> p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final boolean isCurrentPremiumLicense(String token, String license) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)token, (String)"token");
        Intrinsics.checkNotNullParameter((Object)license, (String)"license");
        return Intrinsics.areEqual((Object)this.tokenState.getValue(), (Object)var1_1) && Intrinsics.areEqual((Object)this.premiumEntitlementState.getValue(), (Object)var2_2);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object renewPremiumEntitlement-IoAF18A(Continuation<? super Result<String>> $completion) {
        if (!($completion instanceof renewPremiumEntitlement.1)) ** GOTO lbl-1000
        var2_3 = $completion;
        if ((var2_3.label & -2147483648) != 0) {
            var2_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    Object object = this.this$0.renewPremiumEntitlement-IoAF18A((Continuation<? super Result<String>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var3_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $result = this;
                $this$renewPremiumEntitlement_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl)$result;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)$this$renewPremiumEntitlement_IoAF18A_u24lambda_u240);
                $continuation.label = 1;
                v0 = $this$renewPremiumEntitlement_IoAF18A_u24lambda_u240.captureSession((Continuation<? super SessionSnapshot>)$continuation);
                ** if (v0 != var3_4) goto lbl21
lbl20:
                // 1 sources

                return var3_4;
lbl21:
                // 1 sources

                ** GOTO lbl28
            }
            case 1: {
                (AuthRepositoryImpl)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$this$renewPremiumEntitlement_IoAF18A_u24lambda_u240);
                    v0 = $this$renewPremiumEntitlement_IoAF18A_u24lambda_u240;
lbl28:
                    // 2 sources

                    $this$renewPremiumEntitlement_IoAF18A_u24lambda_u240 = Result.constructor-impl((Object)((SessionSnapshot)v0));
                }
                catch (Throwable $this$renewPremiumEntitlement_IoAF18A_u24lambda_u240) {
                    $this$renewPremiumEntitlement_IoAF18A_u24lambda_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$this$renewPremiumEntitlement_IoAF18A_u24lambda_u240));
                }
                v1 = Result.exceptionOrNull-impl((Object)$this$renewPremiumEntitlement_IoAF18A_u24lambda_u240);
                if (v1 != null) {
                    it = v1;
                    return Result.constructor-impl((Object)ResultKt.createFailure((Throwable)it));
                }
                session = (SessionSnapshot)$this$renewPremiumEntitlement_IoAF18A_u24lambda_u240;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.label = 2;
                v2 = this.renewPremiumForSession-gIAlu-s(session, (Continuation<? super Result<String>>)$continuation);
                if (v2 == var3_4) {
                    return var3_4;
                }
                ** GOTO lbl50
            }
            case 2: {
                (SessionSnapshot)var2_3.L$0;
                ResultKt.throwOnFailure((Object)var1_1);
                v2 = ((Result)var1_1).unbox-impl();
lbl50:
                // 2 sources

                return v2;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object renewPremiumForSession-gIAlu-s(SessionSnapshot session, Continuation<? super Result<String>> $completion) {
        if (!($completion instanceof renewPremiumForSession.1)) ** GOTO lbl-1000
        var5_4 = $completion;
        if ((var5_4.label & -2147483648) != 0) {
            var5_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    Object object = AuthRepositoryImpl.access$renewPremiumForSession-gIAlu-s(this.this$0, null, (Continuation)this);
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var6_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$withLock_u24default$iv = this.premiumRenewalMutex;
                $continuation.L$0 = session;
                $continuation.L$1 = $this$withLock_u24default$iv;
                $continuation.label = 1;
                if ($this$withLock_u24default$iv.lock(null, (Continuation)$continuation) == var6_6) {
                    return var6_6;
                }
                ** GOTO lbl23
            }
            case 1: {
                $this$withLock_u24default$iv = (Mutex)$continuation.L$1;
                session = (SessionSnapshot)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
lbl23:
                // 2 sources

                try {
                    v0 = this.premiumRenewal;
                    if (v0 == null) ** GOTO lbl-1000
                    $result = v0;
                    it = v0;
                    if ((v0 = (Intrinsics.areEqual((Object)v0.getSession(), (Object)session) != false && it.getRequest().isActive() != false) != false ? $result : null) != null) {
                        it = v0;
                        v1 = v0.getRequest();
                    } else lbl-1000:
                    // 2 sources

                    {
                        $result = BuildersKt.async$default((CoroutineScope)this.applicationScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Result<? extends String>>, Object>(this, session, null){
                            private int label;
                            private /* synthetic */ AuthRepositoryImpl this$0;
                            private /* synthetic */ SessionSnapshot $session;
                            {
                                void var3_3;
                                void var2_2;
                                void var1_1;
                                this.this$0 = var1_1;
                                this.$session = var2_2;
                                super(2, (Continuation)var3_3);
                            }

                            /*
                             * WARNING - void declaration
                             * Enabled force condition propagation
                             * Lifted jumps to return sites
                             */
                            public final Object invokeSuspend(Object $result) {
                                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)$result);
                                        this.label = 1;
                                        Object object2 = AuthRepositoryImpl.access$renewPremiumIfNeeded-gIAlu-s(this.this$0, this.$session, (Continuation)this);
                                        if (object2 != object) return Result.box-impl((Object)object2);
                                        return object;
                                    }
                                    case 1: {
                                        void var1_1;
                                        ResultKt.throwOnFailure((Object)$result);
                                        Object object2 = ((Result)var1_1).unbox-impl();
                                        return Result.box-impl((Object)object2);
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                void var2_2;
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke(CoroutineScope p1, Continuation<? super Result<String>> p2) {
                                void var2_2;
                                void var1_1;
                                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        it = $result;
                        this.premiumRenewal = new PremiumRenewal(session, (Deferred<Result<String>>)it);
                        v1 = $result;
                    }
                    $result = v1;
                }
                finally {
                    $this$withLock_u24default$iv.unlock(null);
                }
                request = $result;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_3);
                $continuation.label = 2;
                v2 = request.await((Continuation)$continuation);
                if (v2 == var6_6) {
                    return var6_6;
                }
                ** GOTO lbl56
            }
            case 2: {
                (Deferred)$continuation.L$1;
                (SessionSnapshot)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = var3_5;
lbl56:
                // 2 sources

                return ((Result)v2).unbox-impl();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Exception decompiling
     */
    private final Object renewPremiumIfNeeded-gIAlu-s(SessionSnapshot session, Continuation<? super Result<String>> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private static PremiumSessionStatus toPremiumDeviceConflict(ApiException $this$toPremiumDeviceConflict) {
        v0 = $this$toPremiumDeviceConflict.getMeta();
        if (v0 != null && (v0 = (JsonElement)v0.get((Object)"devices")) != null) {
            element = v0;
            try {
                var1_4 = AuthRepositoryImpl.AUTH_JSON;
                v1 = $this$decodeFromJsonElement$iv;
                v1.getSerializersModule();
                $this$decodeFromJsonElement$iv = Result.constructor-impl((Object)((List)v1.decodeFromJsonElement((DeserializationStrategy)new ArrayListSerializer(PremiumDevice.Companion.serializer()), (JsonElement)json$iv)));
            }
            catch (Throwable $this$decodeFromJsonElement$iv) {
                $this$decodeFromJsonElement$iv = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$this$decodeFromJsonElement$iv));
            }
            var4_6 = $this$decodeFromJsonElement$iv;
            v2 = (List)(Result.isFailure-impl((Object)var4_6) != false ? null : var4_6);
        } else {
            v2 = v3 = null;
        }
        if (v2 == null) {
            v3 = CollectionsKt.emptyList();
        }
        devices = v3;
        v4 = $this$toPremiumDeviceConflict.getMeta();
        $this$toPremiumDeviceConflict = v4 != null ? (JsonElement)v4.get((Object)"limit") : null;
        v5 = $this$toPremiumDeviceConflict instanceof JsonPrimitive != false ? (JsonPrimitive)$this$toPremiumDeviceConflict : null;
        if (v5 == null || (v5 = JsonElementKt.getIntOrNull((JsonPrimitive)v5)) == null) ** GOTO lbl-1000
        var3_9 /* !! */  = v5;
        var4_7 = ((Number)v5).intValue();
        if ((v5 = var4_7 > 0 != false ? var3_9 /* !! */  : null) != null) {
            v6 = v5.intValue();
        } else lbl-1000:
        // 2 sources

        {
            v6 = 2;
        }
        limit = v6;
        $this$any$iv = devices;
        if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) {
            var2_2 = var2_2.iterator();
            while (var2_2.hasNext()) {
                var3_9 /* !! */  = var2_2.next();
                var4_8 = (PremiumDevice)var3_9 /* !! */ ;
                if (!(var4_8.getCurrent() == false)) continue;
                v7 = true;
                break;
            }
        } else {
            v7 = false;
        }
        var2_3 = v7;
        var2_3 = v7;
        return new PremiumSessionStatus(true, false, var2_3, (List<PremiumDevice>)var1_4, (int)var0_1);
    }

    /*
     * Exception decompiling
     */
    @Override
    public final Object resolvePremiumDeviceConflict-0E7RQCE(PremiumSessionStatus conflict, Set<String> deviceIds, Continuation<? super Result<Unit>> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Unable to fully structure code
     */
    private final Object revokeOtherDevice(SessionSnapshot session, String deviceId, Continuation<? super PremiumSessionStatus> $completion) {
        if (!($completion instanceof revokeOtherDevice.1)) ** GOTO lbl-1000
        var5_5 = $completion;
        if ((var5_5.label & -2147483648) != 0) {
            var5_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return AuthRepositoryImpl.access$revokeOtherDevice(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var6_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$withLock_u24default$iv = this.tokenLoadMutex;
                $continuation.L$0 = session;
                $continuation.L$1 = deviceId;
                $continuation.L$2 = $this$withLock_u24default$iv;
                $continuation.label = 1;
                if ($this$withLock_u24default$iv.lock(null, (Continuation)$continuation) == var6_7) {
                    return var6_7;
                }
                ** GOTO lbl26
            }
            case 1: {
                $this$withLock_u24default$iv = (Mutex)$continuation.L$2;
                deviceId = (String)$continuation.L$1;
                session = (SessionSnapshot)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
lbl26:
                // 3 sources

                $continuation.L$0 = session;
                $continuation.L$1 = deviceId;
                $continuation.L$2 = $this$withLock_u24default$iv;
                $continuation.label = 2;
                if (this.checkSession(session, (Continuation<? super Unit>)$continuation) == var6_7) {
                    return var6_7;
                }
            }
            case 2: {
                $this$withLock_u24default$iv = (Mutex)$continuation.L$2;
                deviceId = (String)$continuation.L$1;
                session = (SessionSnapshot)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                }
                catch (Throwable session) {
                    var3_4.unlock(null);
                    throw session;
                }
                $this$withLock_u24default$iv.unlock(null);
                var3_4 = this;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_3);
                $continuation.L$2 = var3_4;
                $continuation.label = 3;
                v0 = this.apiService.revokePremiumDevice(session.getToken(), deviceId, (Continuation<? super ApiPremiumSessionDto>)$continuation);
                if (v0 == var6_7) {
                    return var6_7;
                }
                ** GOTO lbl63
            }
            case 3: {
                (AuthRepositoryImpl)$continuation.L$2;
                (String)$continuation.L$1;
                (SessionSnapshot)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl63:
                // 2 sources

                return AuthRepositoryImpl.toDomainStatus((ApiPremiumSessionDto)v0);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object updatePremiumDeviceConflict(SessionSnapshot session, PremiumSessionStatus status, Continuation<? super Unit> $completion) {
        if (!($completion instanceof updatePremiumDeviceConflict.1)) ** GOTO lbl-1000
        var5_6 = $completion;
        if ((var5_6.label & -2147483648) != 0) {
            var5_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                PremiumSessionStatus L$1$5f790d9c;
                Mutex L$2$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return AuthRepositoryImpl.access$updatePremiumDeviceConflict(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var6_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$withLock_u24default$iv = this.tokenLoadMutex;
                $continuation.L$0 = session;
                $continuation.L$1$5f790d9c = status;
                $continuation.L$2$5f790d9c = $this$withLock_u24default$iv;
                $continuation.label = 1;
                if ($this$withLock_u24default$iv.lock(null, (Continuation)$continuation) == var6_8) {
                    return var6_8;
                }
                ** GOTO lbl26
            }
            case 1: {
                $this$withLock_u24default$iv = $continuation.L$2$5f790d9c;
                status = $continuation.L$1$5f790d9c;
                session = (SessionSnapshot)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
lbl26:
                // 3 sources

                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1$5f790d9c = status;
                $continuation.L$2$5f790d9c = $this$withLock_u24default$iv;
                $continuation.label = 2;
                if (this.checkSession(session, (Continuation<? super Unit>)$continuation) == var6_8) {
                    return var6_8;
                }
                ** GOTO lbl40
            }
            case 2: {
                $this$withLock_u24default$iv = $continuation.L$2$5f790d9c;
                status = $continuation.L$1$5f790d9c;
                (SessionSnapshot)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
lbl40:
                    // 2 sources

                    if (this.premiumDeviceConflict.getValue() != null) {
                        status = var1_1 = status;
                        var4_7 = this.premiumDeviceConflict;
                        var2_4 = var2_3.getEligible();
                        var4_7.setValue((Object)(var2_4 != false ? var1_1 : null));
                    }
                }
                catch (Throwable var1_2) {
                    var3_5.unlock(null);
                    throw var1_2;
                }
                $this$withLock_u24default$iv.unlock(null);
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public final Object revokePremiumDevice-gIAlu-s(String deviceId, Continuation<? super Result<PremiumSessionStatus>> $completion) {
        if (!($completion /* !! */  instanceof revokePremiumDevice.1)) ** GOTO lbl-1000
        var6_4 = $completion /* !! */ ;
        if ((var6_4.label & -2147483648) != 0) {
            var6_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion /* !! */ ){
                Object L$0;
                Object L$1;
                AuthRepositoryImpl L$2$5f790d9c;
                KawaiiApiService L$3$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    Object object = this.this$0.revokePremiumDevice-gIAlu-s(null, (Continuation<? super Result<PremiumSessionStatus>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var7_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $completion /* !! */  = this;
                var3_7 = $this$revokePremiumDevice_gIAlu_s_u24lambda_u240 = (AuthRepositoryImpl)$completion /* !! */ ;
                var4_8 = $this$revokePremiumDevice_gIAlu_s_u24lambda_u240.apiService;
                $continuation.L$0 = deviceId;
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)$this$revokePremiumDevice_gIAlu_s_u24lambda_u240);
                $continuation.L$2$5f790d9c = var3_7;
                $continuation.L$3$5f790d9c = var4_8;
                $continuation.label = 1;
                v0 = $this$revokePremiumDevice_gIAlu_s_u24lambda_u240.requireToken((Continuation<? super String>)$continuation);
                ** if (v0 != var7_6) goto lbl25
lbl24:
                // 1 sources

                return var7_6;
lbl25:
                // 1 sources

                ** GOTO lbl34
            }
            case 1: {
                var4_8 = $continuation.L$3$5f790d9c;
                var3_7 = $continuation.L$2$5f790d9c;
                $this$revokePremiumDevice_gIAlu_s_u24lambda_u240 = (AuthRepositoryImpl)$continuation.L$1;
                deviceId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl34:
                // 2 sources

                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_3);
                $continuation.L$2$5f790d9c = var3_7;
                $continuation.L$3$5f790d9c = null;
                $continuation.label = 2;
                v1 = var4_8.revokePremiumDevice((String)v0, deviceId, (Continuation<? super ApiPremiumSessionDto>)$continuation);
                ** if (v1 != var7_6) goto lbl42
lbl41:
                // 1 sources

                return var7_6;
lbl42:
                // 1 sources

                ** GOTO lbl53
            }
            case 2: {
                $continuation.L$2$5f790d9c;
                (AuthRepositoryImpl)$continuation.L$1;
                (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl53:
                    // 2 sources

                    var2_3 = Result.constructor-impl((Object)AuthRepositoryImpl.toDomainStatus((ApiPremiumSessionDto)v1));
                }
                catch (Throwable var1_2) {
                    var2_3 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var1_2));
                }
                return var2_3;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public final Object getPremiumSession-IoAF18A(Continuation<? super Result<PremiumSessionStatus>> $completion) {
        if (!($completion /* !! */  instanceof getPremiumSession.1)) ** GOTO lbl-1000
        var5_3 = $completion /* !! */ ;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion /* !! */ ){
                Object L$0;
                AuthRepositoryImpl L$1$5f790d9c;
                KawaiiApiService L$2$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    Object object = this.this$0.getPremiumSession-IoAF18A((Continuation<? super Result<PremiumSessionStatus>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $completion /* !! */  = this;
                var2_6 = $this$getPremiumSession_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl)$completion /* !! */ ;
                var3_7 = $this$getPremiumSession_IoAF18A_u24lambda_u240.apiService;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)$this$getPremiumSession_IoAF18A_u24lambda_u240);
                $continuation.L$1$5f790d9c = var2_6;
                $continuation.L$2$5f790d9c = var3_7;
                $continuation.label = 1;
                v0 = $this$getPremiumSession_IoAF18A_u24lambda_u240.requireToken((Continuation<? super String>)$continuation);
                ** if (v0 != var6_5) goto lbl24
lbl23:
                // 1 sources

                return var6_5;
lbl24:
                // 1 sources

                ** GOTO lbl32
            }
            case 1: {
                var3_7 = $continuation.L$2$5f790d9c;
                var2_6 = $continuation.L$1$5f790d9c;
                $this$getPremiumSession_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl32:
                // 2 sources

                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1$5f790d9c = var2_6;
                $continuation.L$2$5f790d9c = null;
                $continuation.label = 2;
                v1 = var3_7.getPremiumSession((String)v0, (Continuation<? super ApiPremiumSessionDto>)$continuation);
                ** if (v1 != var6_5) goto lbl39
lbl38:
                // 1 sources

                return var6_5;
lbl39:
                // 1 sources

                ** GOTO lbl48
            }
            case 2: {
                $continuation.L$1$5f790d9c;
                (AuthRepositoryImpl)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl48:
                    // 2 sources

                    var1_1 = Result.constructor-impl((Object)AuthRepositoryImpl.toDomainStatus((ApiPremiumSessionDto)v1));
                }
                catch (Throwable var1_2) {
                    var1_1 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var1_2));
                }
                return var1_1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public final Object activatePremiumSession-IoAF18A(Continuation<? super Result<PremiumSessionStatus>> $completion) {
        if (!($completion /* !! */  instanceof activatePremiumSession.1)) ** GOTO lbl-1000
        var5_3 = $completion /* !! */ ;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion /* !! */ ){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    Object object = this.this$0.activatePremiumSession-IoAF18A((Continuation<? super Result<PremiumSessionStatus>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $completion /* !! */  = this;
                $this$activatePremiumSession_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl)$completion /* !! */ ;
                var2_6 = $this$activatePremiumSession_IoAF18A_u24lambda_u240;
                var3_7 = $this$activatePremiumSession_IoAF18A_u24lambda_u240.apiService;
                $continuation.L$0 = $this$activatePremiumSession_IoAF18A_u24lambda_u240;
                $continuation.L$1 = var2_6;
                $continuation.L$2 = var3_7;
                $continuation.label = 1;
                v0 = $this$activatePremiumSession_IoAF18A_u24lambda_u240.requireToken((Continuation<? super String>)$continuation);
                ** if (v0 != var6_5) goto lbl25
lbl24:
                // 1 sources

                return var6_5;
lbl25:
                // 1 sources

                ** GOTO lbl33
            }
            case 1: {
                var3_7 = (KawaiiApiService)$continuation.L$2;
                var2_6 = (AuthRepositoryImpl)$continuation.L$1;
                $this$activatePremiumSession_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl33:
                // 2 sources

                $continuation.L$0 = $this$activatePremiumSession_IoAF18A_u24lambda_u240;
                $continuation.L$1 = var2_6;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v1 = var3_7.activatePremiumSession((String)v0, (Continuation<? super ApiPremiumSessionDto>)$continuation);
                ** if (v1 != var6_5) goto lbl40
lbl39:
                // 1 sources

                return var6_5;
lbl40:
                // 1 sources

                ** GOTO lbl48
            }
            case 2: {
                (AuthRepositoryImpl)$continuation.L$1;
                $this$activatePremiumSession_IoAF18A_u24lambda_u240 = (AuthRepositoryImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl48:
                // 2 sources

                var2_6 = AuthRepositoryImpl.toDomainStatus((ApiPremiumSessionDto)v1);
                it = var2_6;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = var2_6;
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_7);
                $continuation.label = 3;
                v2 = $this$activatePremiumSession_IoAF18A_u24lambda_u240.renewPremiumEntitlement-IoAF18A((Continuation<? super Result<String>>)$continuation);
                ** if (v2 != var6_5) goto lbl57
lbl56:
                // 1 sources

                return var6_5;
lbl57:
                // 1 sources

                ** GOTO lbl67
            }
            case 3: {
                (PremiumSessionStatus)$continuation.L$2;
                var2_6 = (PremiumSessionStatus)$continuation.L$1;
                (AuthRepositoryImpl)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = ((Result)$result).unbox-impl();
lbl67:
                    // 2 sources

                    var1_1 = v2;
                    ResultKt.throwOnFailure((Object)v2);
                    var1_1 = Result.constructor-impl((Object)var2_6);
                }
                catch (Throwable var1_2) {
                    var1_1 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var1_2));
                }
                return var1_1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private static PremiumSessionStatus toDomainStatus(ApiPremiumSessionDto $this$toDomainStatus) {
        ApiPremiumSessionDto apiPremiumSessionDto;
        return new PremiumSessionStatus($this$toDomainStatus.getEligible(), $this$toDomainStatus.getActiveHere(), $this$toDomainStatus.getActiveElsewhere(), $this$toDomainStatus.getDevices(), apiPremiumSessionDto.getLimit());
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object attemptLegacyMigration(Continuation<? super Unit> $completion) {
        if (!($completion instanceof attemptLegacyMigration.1)) ** GOTO lbl-1000
        var8_3 = $completion;
        if ((var8_3.label & -2147483648) != 0) {
            var8_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.attemptLegacyMigration((Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.ensureTokenLoaded((Continuation<? super String>)$continuation);
                if (v0 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                if (v0 == null) {
                    return Unit.INSTANCE;
                }
                $continuation.label = 2;
                v1 = this.captureSession((Continuation<? super SessionSnapshot>)$continuation);
                if (v1 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl30
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl30:
                // 2 sources

                session = (SessionSnapshot)v1;
                legacyToken = session.getToken();
                $continuation.L$0 = session;
                $continuation.L$1 = legacyToken;
                $continuation.label = 3;
                v2 = FlowKt.first((Flow)this.dataStore.getData(), (Continuation)$continuation);
                if (v2 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl44
            }
            case 3: {
                legacyToken = (String)$continuation.L$1;
                session = (SessionSnapshot)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl44:
                // 2 sources

                if (((v3 = (String)((Preferences)v2).get(AuthRepositoryImpl.KEY_USER_ID)) != null && (v3 = StringsKt.toIntOrNull((String)v3)) != null ? v3.intValue() : (existingUserId = 0)) > 0) {
                    return Unit.INSTANCE;
                }
                var4_8 = this;
                $this$attemptLegacyMigration_u24lambda_u240 = var4_8;
                $continuation.L$0 = session;
                $continuation.L$1 = legacyToken;
                $continuation.L$2 = $this$attemptLegacyMigration_u24lambda_u240;
                $continuation.I$0 = existingUserId;
                $continuation.label = 4;
                v4 = $this$attemptLegacyMigration_u24lambda_u240.apiService.getUserData(legacyToken, (Continuation<? super UserDto>)$continuation);
                ** if (v4 != var9_5) goto lbl58
lbl57:
                // 1 sources

                return var9_5;
lbl58:
                // 1 sources

                ** GOTO lbl67
            }
            case 4: {
                existingUserId = $continuation.I$0;
                $this$attemptLegacyMigration_u24lambda_u240 = (AuthRepositoryImpl)$continuation.L$2;
                legacyToken = (String)$continuation.L$1;
                session = (SessionSnapshot)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl67:
                // 2 sources

                userDto = (UserDto)v4;
                $continuation.L$0 = session;
                $continuation.L$1 = legacyToken;
                $continuation.L$2 = $this$attemptLegacyMigration_u24lambda_u240;
                $continuation.L$3 = userDto;
                $continuation.I$0 = existingUserId;
                $continuation.label = 5;
                v5 = $this$attemptLegacyMigration_u24lambda_u240.restoreLocalFrame(DtoMappersKt.toDomain(userDto), (Continuation<? super User>)$continuation);
                ** if (v5 != var9_5) goto lbl77
lbl76:
                // 1 sources

                return var9_5;
lbl77:
                // 1 sources

                ** GOTO lbl87
            }
            case 5: {
                existingUserId = $continuation.I$0;
                userDto = (UserDto)$continuation.L$3;
                $this$attemptLegacyMigration_u24lambda_u240 = (AuthRepositoryImpl)$continuation.L$2;
                legacyToken = (String)$continuation.L$1;
                session = (SessionSnapshot)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl87:
                // 2 sources

                if ((user = (User)v5).isPremium() == 0 && (localAvatar = AvatarStorage.INSTANCE.getAvatarPath(user.getId())) != null) {
                    user = User.copy$default$5a04726d(user, 0, null, null, localAvatar, 0, 0, null, null, 247);
                }
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_6);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)$this$attemptLegacyMigration_u24lambda_u240);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)userDto);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)user);
                $continuation.I$0 = var3_7;
                $continuation.label = 6;
                if ($this$attemptLegacyMigration_u24lambda_u240.saveAuth(legacyToken, user, userDto.getPremiumEntitlement(), session, (Continuation<? super Unit>)$continuation) == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl114
            }
            case 6: {
                $continuation.I$0;
                (User)$continuation.L$4;
                (UserDto)$continuation.L$3;
                (AuthRepositoryImpl)$continuation.L$2;
                (String)$continuation.L$1;
                (SessionSnapshot)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)var6_4);
lbl114:
                    // 2 sources

                    Result.constructor-impl((Object)Unit.INSTANCE);
                }
                catch (Throwable var1_2) {
                    Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var1_2));
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object requireToken(Continuation<? super String> $completion) {
        if (!($completion instanceof requireToken.1)) ** GOTO lbl-1000
        var2_2 = $completion;
        if ((var2_2.label & -2147483648) != 0) {
            var2_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return AuthRepositoryImpl.access$requireToken(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var3_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var2_2.label = 1;
                $result = this;
                v0 = $result.ensureTokenLoaded((Continuation<? super String>)var2_2);
                if (v0 == var3_3) {
                    return var3_3;
                }
                ** GOTO lbl21
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = var1_1;
lbl21:
                // 2 sources

                v1 = (String)v0;
                if (v1 == null) {
                    throw new IllegalStateException("No auth token");
                }
                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object captureSession(Continuation<? super SessionSnapshot> $completion) {
        if (!($completion instanceof captureSession.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Mutex L$0$5f790d9c;
                Object L$1;
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return AuthRepositoryImpl.access$captureSession(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                if (this.ensureTokenLoaded((Continuation<? super String>)$continuation) == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl18
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
lbl18:
                // 2 sources

                $continuation.L$0$5f790d9c = $this$withLock_u24default$iv = this.tokenLoadMutex;
                $continuation.label = 2;
                if ($this$withLock_u24default$iv.lock(null, (Continuation)$continuation) == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl27
            }
            case 2: {
                $this$withLock_u24default$iv = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$result);
lbl27:
                // 3 sources

                v0 = (String)this.tokenState.getValue();
                if (v0 == null) {
                    throw new IllegalStateException("No auth token".toString());
                }
                var2_5 = v0;
                $continuation.L$0$5f790d9c = $this$withLock_u24default$iv;
                $continuation.L$1 = var2_5;
                $continuation.label = 3;
                v1 = FlowKt.first((Flow)this.dataStore.getData(), (Continuation)$continuation);
                ** if (v1 != var5_4) goto lbl37
lbl36:
                // 1 sources

                return var5_4;
lbl37:
                // 1 sources

                ** GOTO lbl44
            }
            case 3: {
                var2_5 = (String)$continuation.L$1;
                $this$withLock_u24default$iv = $continuation.L$0$5f790d9c;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = var3_3;
lbl44:
                    // 2 sources

                    var8_7 = this.sessionGeneration;
                    var2_5 = (String)((Preferences)v1).get(AuthRepositoryImpl.KEY_USER_ID);
                    var3_3 = var2_5;
                    var2_5 = new SessionSnapshot(var3_3, (String)var2_5, var8_7);
                }
                catch (Throwable var2_6) {
                    var1_1.unlock(null);
                    throw var2_6;
                }
                $this$withLock_u24default$iv.unlock(null);
                return var2_5;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final Object closeRejectedSession(SessionSnapshot session, Throwable error, Continuation<? super Unit> $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        Object object = BuildersKt.withContext((CoroutineContext)((CoroutineContext)NonCancellable.INSTANCE), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (SessionSnapshot)var1_1, (Throwable)var2_2, null){
            private int label;
            private /* synthetic */ AuthRepositoryImpl this$0;
            private /* synthetic */ SessionSnapshot $session;
            private /* synthetic */ Throwable $error;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$session = var2_2;
                this.$error = var3_3;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (AuthRepositoryImpl.access$clearAuth(this.this$0, this.$session, (Continuation)this) == var2_2) {
                            return var2_2;
                        }
                        ** GOTO lbl11
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
lbl11:
                        // 2 sources

                        this.label = 2;
                        if (AuthRepositoryImpl.access$getSessionExpirations$p(this.this$0).emit((Object)this.$error, (Continuation)this) == var2_2) {
                            return var2_2;
                        }
                        ** GOTO lbl17
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)var1_1);
lbl17:
                        // 2 sources

                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (Continuation)var3_3);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    private final Object checkSession(SessionSnapshot session, Continuation<? super Unit> $completion) {
        if (!($completion instanceof checkSession.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                SessionSnapshot L$0$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return AuthRepositoryImpl.access$checkSession(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (!Intrinsics.areEqual((Object)this.tokenState.getValue(), (Object)session.getToken()) || this.sessionGeneration != session.getGeneration()) ** GOTO lbl24
                $continuation.L$0$5f790d9c = session;
                $continuation.label = 1;
                v0 = FlowKt.first((Flow)this.dataStore.getData(), (Continuation)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl23
            }
            case 1: {
                session = var3_3.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$result);
                v0 = var2_2;
lbl23:
                // 2 sources

                if (Intrinsics.areEqual((Object)((Preferences)v0).get(AuthRepositoryImpl.KEY_USER_ID), (Object)var1_1.getUserId())) ** GOTO lbl25
lbl24:
                // 2 sources

                throw new CancellationException("The account changed while the request was pending");
lbl25:
                // 1 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object mapAndSavePointsStatus(PointsResponseDto response, SessionSnapshot session, Continuation<? super PointsStatus> $completion) {
        if (!($completion instanceof mapAndSavePointsStatus.1)) ** GOTO lbl-1000
        var6_4 = $completion;
        if ((var6_4.label & -2147483648) != 0) {
            var6_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, (Continuation<? super mapAndSavePointsStatus.1>)$completion){
                PointsResponseDto L$0$5f790d9c;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return AuthRepositoryImpl.access$mapAndSavePointsStatus(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var7_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = this;
                v1 = response.getUser();
                if (v1 == null) ** GOTO lbl17
                v2 = DtoMappersKt.toDomain(v1);
                ** GOTO lbl34
lbl17:
                // 1 sources

                $completion = v0;
                $continuation.L$0$5f790d9c = response;
                $continuation.L$1 = session;
                $continuation.L$2 = $completion;
                $continuation.label = 1;
                v3 = this.currentUserWithBalance(response.getBalance(), (Continuation<? super User>)$continuation);
                if (v3 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl32
            }
            case 1: {
                $completion = (AuthRepositoryImpl)$continuation.L$2;
                session = (SessionSnapshot)$continuation.L$1;
                response = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl32:
                // 2 sources

                v0 = $completion;
                v2 = (User)v3;
lbl34:
                // 2 sources

                $continuation.L$0$5f790d9c = response;
                $continuation.L$1 = session;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v4 = super.restoreLocalFrame(v2, (Continuation<? super User>)$continuation);
                if (v4 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl47
            }
            case 2: {
                session = (SessionSnapshot)$continuation.L$1;
                response = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl47:
                // 2 sources

                if ((user = (User)v4).isPremium() != 0) ** GOTO lbl66
                $continuation.L$0$5f790d9c = response;
                $continuation.L$1 = session;
                $continuation.L$2 = user;
                $continuation.label = 3;
                v5 = FlowKt.first((Flow)this.dataStore.getData(), (Continuation)$continuation);
                if (v5 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl62
            }
            case 3: {
                user = (User)$continuation.L$2;
                session = (SessionSnapshot)$continuation.L$1;
                response = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl62:
                // 2 sources

                if ((v6 = (String)((Preferences)v5).get(AuthRepositoryImpl.KEY_USER_AVATAR)) == null) {
                    v6 = localAvatar = AvatarStorage.INSTANCE.getAvatarPath(user.getId());
                }
                if (!((var5_7 = (CharSequence)v6) == null || StringsKt.isBlank((CharSequence)var5_7) != false)) {
                    user = User.copy$default$5a04726d(user, 0, null, null, localAvatar, 0, 0, null, null, 247);
                }
lbl66:
                // 4 sources

                $continuation.L$0$5f790d9c = response;
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.L$2 = user;
                $continuation.label = 4;
                if (AuthRepositoryImpl.saveUser$default$2171806a$16479506(this, user, session, null, false, $continuation, 12) == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl79
            }
            case 4: {
                user = (User)$continuation.L$2;
                (SessionSnapshot)$continuation.L$1;
                response = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)var4_5);
lbl79:
                // 2 sources

                return new PointsStatus((User)var3_3, RangesKt.coerceAtLeast((int)response.getCooldownSeconds(), (int)0), RangesKt.coerceAtLeast((int)response.getDailyLimit(), (int)0), RangesKt.coerceAtLeast((int)response.getEarnedToday(), (int)0), RangesKt.coerceAtLeast((int)response.getLeftToday(), (int)0), RangesKt.coerceAtLeast((int)response.getConsecutiveAds(), (int)0), RangesKt.coerceAtLeast((int)var1_1.getMaxConsecutiveAds(), (int)1));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object currentUserWithBalance(int balance, Continuation<? super User> $completion) {
        if (!($completion instanceof currentUserWithBalance.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return AuthRepositoryImpl.access$currentUserWithBalance(this.this$0, 0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var4_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.I$0 = balance;
                $continuation.label = 1;
                v0 = FlowKt.first((Flow)this.dataStore.getData(), (Continuation)$continuation);
                if (v0 == var4_5) {
                    return var4_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                balance = $continuation.I$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if ((v1 = (String)(prefs = (Preferences)v0).get(AuthRepositoryImpl.KEY_USER_ID)) == null || (v1 = StringsKt.toIntOrNull((String)v1)) == null) {
                    throw new IllegalStateException("No authenticated user");
                }
                id = v1.intValue();
                v2 = (String)prefs.get(AuthRepositoryImpl.KEY_USER_NAME);
                if (v2 == null) {
                    v2 = "";
                }
                if ((v3 = (String)prefs.get(AuthRepositoryImpl.KEY_USER_EMAIL)) == null) {
                    v3 = "";
                }
                return new User((int)var3_4, v2, v3, (String)prefs.get(AuthRepositoryImpl.KEY_USER_AVATAR), (v4 = (String)prefs.get(AuthRepositoryImpl.KEY_USER_PREMIUM)) != null && (v4 = StringsKt.toIntOrNull((String)v4)) != null ? v4.intValue() : 0, RangesKt.coerceAtLeast((int)var1_1, (int)0), (String)prefs.get(AuthRepositoryImpl.KEY_USER_LAST_AD_AT), this.readAppearance((Preferences)var2_2));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object saveAuth(String token, User user, String premiumEntitlement, SessionSnapshot expected, Continuation<? super Unit> $completion) {
        if (!($completion instanceof saveAuth.1)) ** GOTO lbl-1000
        var7_7 = $completion;
        if ((var7_7.label & -2147483648) != 0) {
            var7_7.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Mutex L$4$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return AuthRepositoryImpl.access$saveAuth(this.this$0, null, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var8_10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = token;
                $continuation.L$1 = user;
                $continuation.L$2 = premiumEntitlement;
                $continuation.L$3 = expected;
                $continuation.label = 1;
                if (this.ensureTokenLoaded((Continuation<? super String>)$continuation) == var8_10) {
                    return var8_10;
                }
                ** GOTO lbl26
            }
            case 1: {
                expected = (SessionSnapshot)$continuation.L$3;
                premiumEntitlement = (String)$continuation.L$2;
                user = (User)$continuation.L$1;
                token = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
lbl26:
                // 2 sources

                $this$withLock_u24default$iv = this.tokenLoadMutex;
                $continuation.L$0 = token;
                $continuation.L$1 = user;
                $continuation.L$2 = premiumEntitlement;
                $continuation.L$3 = expected;
                $continuation.L$4$5f790d9c = $this$withLock_u24default$iv;
                $continuation.label = 2;
                if ($this$withLock_u24default$iv.lock(null, (Continuation)$continuation) == var8_10) {
                    return var8_10;
                }
                ** GOTO lbl44
            }
            case 2: {
                $this$withLock_u24default$iv = $continuation.L$4$5f790d9c;
                expected = (SessionSnapshot)$continuation.L$3;
                premiumEntitlement = (String)$continuation.L$2;
                user = (User)$continuation.L$1;
                token = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
lbl44:
                // 3 sources

                if (expected != null) {
                    $continuation.L$0 = token;
                    $continuation.L$1 = user;
                    $continuation.L$2 = premiumEntitlement;
                    $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)expected);
                    $continuation.L$4$5f790d9c = $this$withLock_u24default$iv;
                    $continuation.label = 3;
                    if (this.checkSession(expected, (Continuation<? super Unit>)$continuation) == var8_10) {
                        return var8_10;
                    }
                }
                ** GOTO lbl61
            }
            case 3: {
                $this$withLock_u24default$iv = $continuation.L$4$5f790d9c;
                expected = (SessionSnapshot)$continuation.L$3;
                premiumEntitlement = (String)$continuation.L$2;
                user = (User)$continuation.L$1;
                token = (String)$continuation.L$0;
                {
                    ResultKt.throwOnFailure((Object)$result);
lbl61:
                    // 2 sources

                    $continuation.L$0 = token;
                    $continuation.L$1 = user;
                    $continuation.L$2 = premiumEntitlement;
                    $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)expected);
                    $continuation.L$4$5f790d9c = $this$withLock_u24default$iv;
                    $continuation.label = 4;
                    if (this.secureTokenStore.saveToken$176a1fff(token, $continuation) == var8_10) {
                        return var8_10;
                    }
                    ** GOTO lbl77
                }
            }
            case 4: {
                $this$withLock_u24default$iv = $continuation.L$4$5f790d9c;
                expected = (SessionSnapshot)$continuation.L$3;
                premiumEntitlement = (String)$continuation.L$2;
                user = (User)$continuation.L$1;
                token = (String)$continuation.L$0;
                {
                    ResultKt.throwOnFailure((Object)$result);
lbl77:
                    // 2 sources

                    $continuation.L$0 = token;
                    $continuation.L$1 = user;
                    $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)premiumEntitlement);
                    $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)expected);
                    $continuation.L$4$5f790d9c = $this$withLock_u24default$iv;
                    $continuation.label = 5;
                    if (this.savePremiumEntitlement(premiumEntitlement, (Continuation<? super Unit>)$continuation) == var8_10) {
                        return var8_10;
                    }
                    ** GOTO lbl93
                }
            }
            case 5: {
                $this$withLock_u24default$iv = $continuation.L$4$5f790d9c;
                expected = (SessionSnapshot)$continuation.L$3;
                premiumEntitlement = (String)$continuation.L$2;
                user = (User)$continuation.L$1;
                token = (String)$continuation.L$0;
                {
                    ResultKt.throwOnFailure((Object)$result);
lbl93:
                    // 2 sources

                    $continuation.L$0 = token;
                    $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_3);
                    $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_4);
                    $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)expected);
                    $continuation.L$4$5f790d9c = $this$withLock_u24default$iv;
                    $continuation.label = 6;
                    if (PreferencesKt.edit(this.dataStore, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>(user, null){
                        private int label;
                        private /* synthetic */ Object L$0;
                        private /* synthetic */ User $user;
                        {
                            void var2_2;
                            void var1_1;
                            this.$user = var1_1;
                            super(2, (Continuation)var2_2);
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Object invokeSuspend(Object $result) {
                            void prefs;
                            void var1_1;
                            MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            ResultKt.throwOnFailure((Object)var1_1);
                            prefs.remove(AuthRepositoryImpl.access$getKEY_TOKEN$cp());
                            prefs.set(AuthRepositoryImpl.access$getKEY_USER_ID$cp(), (Object)String.valueOf(this.$user.getId()));
                            prefs.set(AuthRepositoryImpl.access$getKEY_USER_NAME$cp(), (Object)this.$user.getName());
                            prefs.set(AuthRepositoryImpl.access$getKEY_USER_EMAIL$cp(), (Object)this.$user.getEmail());
                            if (this.$user.getAvatar() != null) {
                                prefs.set(AuthRepositoryImpl.access$getKEY_USER_AVATAR$cp(), (Object)this.$user.getAvatar());
                            } else {
                                prefs.remove(AuthRepositoryImpl.access$getKEY_USER_AVATAR$cp());
                            }
                            prefs.set(AuthRepositoryImpl.access$getKEY_USER_PREMIUM$cp(), (Object)String.valueOf(this.$user.isPremium()));
                            prefs.set(AuthRepositoryImpl.access$getKEY_USER_POINTS$cp(), (Object)String.valueOf(this.$user.getPointKawaii()));
                            if (this.$user.getLastAdAt() != null) {
                                prefs.set(AuthRepositoryImpl.access$getKEY_USER_LAST_AD_AT$cp(), (Object)this.$user.getLastAdAt());
                            } else {
                                prefs.remove(AuthRepositoryImpl.access$getKEY_USER_LAST_AD_AT$cp());
                            }
                            if (this.$user.isPremium() > 0) {
                                prefs.set(AuthRepositoryImpl.access$getKEY_USER_APPEARANCE$cp(), (Object)Json.Default.encodeToString((SerializationStrategy)ProfileAppearance.Companion.serializer(), (Object)this.$user.getAppearance().normalized()));
                            } else {
                                mutablePreferences.remove(AuthRepositoryImpl.access$getKEY_USER_APPEARANCE$cp());
                            }
                            return Unit.INSTANCE;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                            void var1_1;
                            saveAuth.2.1 var2_2;
                            var2_2 = new /* invalid duplicate definition of identical inner class */;
                            v0.L$0 = var1_1;
                            return (Continuation)var2_2;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
                            void var2_2;
                            void var1_1;
                            return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                        }
                    }), (Continuation)$continuation) == var8_10) {
                        return var8_10;
                    }
                    ** GOTO lbl112
                }
            }
            case 6: {
                $this$withLock_u24default$iv = $continuation.L$4$5f790d9c;
                (SessionSnapshot)$continuation.L$3;
                (String)$continuation.L$2;
                (User)$continuation.L$1;
                token = (String)$continuation.L$0;
                {
                    ResultKt.throwOnFailure((Object)$result);
lbl112:
                    // 2 sources

                    this.tokenState.setValue((Object)var1_1);
                    this.premiumDeviceConflict.setValue(null);
                    this.tokenLoaded = true;
                    var7_8 = this.sessionGeneration;
                    this.sessionGeneration = var7_8 + 1L;
                    ** GOTO lbl121
                }
            }
            {
                finally {
                    $this$withLock_u24default$iv.unlock(null);
                }
            }
lbl121:
            // 1 sources

            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private static /* synthetic */ Object saveAuth$default$11b25ca$637d9d52(AuthRepositoryImpl authRepositoryImpl, String string2, User user, String string3, SessionSnapshot sessionSnapshot, ContinuationImpl continuationImpl, int n) {
        return authRepositoryImpl.saveAuth(string2, user, string3, null, (Continuation<? super Unit>)continuationImpl);
    }

    /*
     * Exception decompiling
     */
    private final Object saveUser(User user, SessionSnapshot session, String entitlement, boolean updateEntitlement, Continuation<? super Unit> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [8[CASE], 5[SWITCH]], but top level block is 1[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private static /* synthetic */ Object saveUser$default$2171806a$16479506(AuthRepositoryImpl authRepositoryImpl, User user, SessionSnapshot sessionSnapshot, String string2, boolean bl, ContinuationImpl continuationImpl, int n) {
        if ((n & 2) != 0) {
            sessionSnapshot = null;
        }
        return authRepositoryImpl.saveUser(user, sessionSnapshot, null, false, (Continuation<? super Unit>)continuationImpl);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public final Object getAdTimestamps(Continuation<? super List<Long>> $completion) {
        if (!($completion instanceof getAdTimestamps.1)) ** GOTO lbl-1000
        var2_2 = $completion;
        if ((var2_2.label & -2147483648) != 0) {
            var2_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getAdTimestamps((Continuation<? super List<Long>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var3_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = FlowKt.first((Flow)this.dataStore.getData(), (Continuation)$continuation);
                if (v0 == var3_3) {
                    return var3_3;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                if ((v1 = (String[])((Preferences)v0).get(AuthRepositoryImpl.KEY_AD_TIMESTAMPS)) == null) {
                    v1 = str /* !! */  = "";
                }
                if (StringsKt.isBlank((CharSequence)((CharSequence)v1))) {
                    return CollectionsKt.emptyList();
                }
                v2 = (CharSequence)str /* !! */ ;
                v3 = new String[1];
                str /* !! */  = v3;
                v3[0] = ",";
                str /* !! */  = StringsKt.split$default((CharSequence)v2, (String[])str /* !! */ , (boolean)false, (int)0, (int)6, null);
                destination$iv$iv = new ArrayList<E>();
                var1_1 = var1_1.iterator();
                while (var1_1.hasNext()) {
                    v4 = var1_1.next();
                    var3_3 = v4;
                    var3_3 = v4;
                    var3_3 = (String)v4;
                    if (StringsKt.toLongOrNull((String)var3_3) == null) continue;
                    destination$iv$iv.add(var3_3);
                }
                return (List)var2_2;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object saveAdTimestamps(List<Long> timestamps, Continuation<? super Unit> $completion) {
        if (!($completion instanceof saveAdTimestamps.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, (Continuation<? super saveAdTimestamps.1>)var2_2){
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.saveAdTimestamps(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable(null);
                $continuation.label = 1;
                if (PreferencesKt.edit(this.dataStore, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>(null, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ List<Long> $timestamps;
                    {
                        void var2_2;
                        void var1_1;
                        this.$timestamps = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        mutablePreferences.set(AuthRepositoryImpl.access$getKEY_AD_TIMESTAMPS$cp(), (Object)CollectionsKt.joinToString$default((Iterable)this.$timestamps, (CharSequence)",", null, null, (int)0, null, null, (int)62, null));
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        saveAdTimestamps.2 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation) == var2_2) {
                    return var2_2;
                }
                ** GOTO lbl21
            }
            case 1: {
                (List)var3_3.L$0;
                ResultKt.throwOnFailure((Object)var1_1);
lbl21:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object getServerCooldownUntil(Continuation<? super Long> $completion) {
        if (!($completion instanceof getServerCooldownUntil.1)) ** GOTO lbl-1000
        var2_2 = $completion;
        if ((var2_2.label & -2147483648) != 0) {
            var2_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getServerCooldownUntil((Continuation<? super Long>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var3_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var2_2.label = 1;
                v0 = FlowKt.first((Flow)this.dataStore.getData(), (Continuation)var2_2);
                if (v0 == var3_3) {
                    return var3_3;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = var1_1;
lbl20:
                // 2 sources

                return Boxing.boxLong((long)((v1 = (String)((Preferences)v0).get(AuthRepositoryImpl.KEY_SERVER_COOLDOWN_UNTIL)) != null && (v1 = StringsKt.toLongOrNull((String)v1)) != null ? v1.longValue() : 0L));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object saveServerCooldownUntil(long timestamp, Continuation<? super Unit> $completion) {
        if (!($completion instanceof saveServerCooldownUntil.1)) ** GOTO lbl-1000
        var2_4 = $completion;
        if ((var2_4.label & -2147483648) != 0) {
            var2_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, (Continuation<? super saveServerCooldownUntil.1>)var3_3){
                long J$0;
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.saveServerCooldownUntil(0L, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var3_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.J$0 = 0L;
                $continuation.label = 1;
                if (PreferencesKt.edit(this.dataStore, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>(0L, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ long $timestamp;
                    {
                        void var3_2;
                        void var1_1;
                        this.$timestamp = var1_1;
                        super(2, (Continuation)var3_2);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        mutablePreferences.set(AuthRepositoryImpl.access$getKEY_SERVER_COOLDOWN_UNTIL$cp(), (Object)String.valueOf(this.$timestamp));
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        saveServerCooldownUntil.2 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation) == var3_3) {
                    return var3_3;
                }
                ** GOTO lbl21
            }
            case 1: {
                var2_4.J$0;
                ResultKt.throwOnFailure((Object)var1_2);
lbl21:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object clearAuth(SessionSnapshot session, Continuation<? super Unit> $completion) {
        if (!($completion instanceof clearAuth.1)) ** GOTO lbl-1000
        var6_4 = $completion;
        if ((var6_4.label & -2147483648) != 0) {
            var6_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Mutex L$1$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return AuthRepositoryImpl.access$clearAuth(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var7_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$withLock_u24default$iv = this.tokenLoadMutex;
                $continuation.L$0 = session;
                $continuation.L$1$5f790d9c = $this$withLock_u24default$iv;
                $continuation.label = 1;
                if ($this$withLock_u24default$iv.lock(null, (Continuation)$continuation) == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl24
            }
            case 1: {
                $this$withLock_u24default$iv = $continuation.L$1$5f790d9c;
                session = (SessionSnapshot)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
lbl24:
                // 3 sources

                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)session);
                $continuation.L$1$5f790d9c = $this$withLock_u24default$iv;
                $continuation.label = 2;
                if (this.checkSession(session, (Continuation<? super Unit>)$continuation) == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl35
            }
            case 2: {
                $this$withLock_u24default$iv = $continuation.L$1$5f790d9c;
                session = (SessionSnapshot)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
lbl35:
                // 2 sources

                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)session);
                $continuation.L$1$5f790d9c = $this$withLock_u24default$iv;
                $continuation.label = 3;
                if (this.secureTokenStore.clearToken((Continuation<? super Unit>)$continuation) == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl46
            }
            case 3: {
                $this$withLock_u24default$iv = $continuation.L$1$5f790d9c;
                session = (SessionSnapshot)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
lbl46:
                // 2 sources

                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)session);
                $continuation.L$1$5f790d9c = $this$withLock_u24default$iv;
                $continuation.label = 4;
                if (this.secureTokenStore.clearSecret$176a1fff("premium_entitlement_v3", $continuation) == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl57
            }
            case 4: {
                $this$withLock_u24default$iv = $continuation.L$1$5f790d9c;
                session = (SessionSnapshot)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
lbl57:
                // 2 sources

                this.tokenState.setValue(null);
                this.premiumEntitlementState.setValue(null);
                this.premiumDeviceConflict.setValue(null);
                this.tokenLoaded = true;
                this.premiumEntitlementLoaded = true;
                var4_7 = this.sessionGeneration;
                this.sessionGeneration = var4_7 + 1L;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1$5f790d9c = $this$withLock_u24default$iv;
                $continuation.label = 5;
                if (PreferencesKt.edit(this.dataStore, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>(null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void prefs;
                        void var1_1;
                        MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        prefs.remove(AuthRepositoryImpl.access$getKEY_TOKEN$cp());
                        prefs.remove(AuthRepositoryImpl.access$getKEY_USER_ID$cp());
                        prefs.remove(AuthRepositoryImpl.access$getKEY_USER_NAME$cp());
                        prefs.remove(AuthRepositoryImpl.access$getKEY_USER_EMAIL$cp());
                        prefs.remove(AuthRepositoryImpl.access$getKEY_USER_AVATAR$cp());
                        prefs.remove(AuthRepositoryImpl.access$getKEY_USER_PREMIUM$cp());
                        prefs.remove(AuthRepositoryImpl.access$getKEY_USER_POINTS$cp());
                        prefs.remove(AuthRepositoryImpl.access$getKEY_USER_LAST_AD_AT$cp());
                        prefs.remove(AuthRepositoryImpl.access$getKEY_USER_APPEARANCE$cp());
                        prefs.remove(AuthRepositoryImpl.access$getKEY_AD_TIMESTAMPS$cp());
                        mutablePreferences.remove(AuthRepositoryImpl.access$getKEY_SERVER_COOLDOWN_UNTIL$cp());
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        clearAuth.2.1 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation) == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl76
            }
            case 5: {
                $this$withLock_u24default$iv = $continuation.L$1$5f790d9c;
                (SessionSnapshot)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)var3_5);
lbl76:
                    // 2 sources

                    var1_1 = Unit.INSTANCE;
                }
                catch (Throwable var1_2) {
                    var2_3.unlock(null);
                    throw var1_2;
                }
                $this$withLock_u24default$iv.unlock(null);
                return var1_1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object ensureTokenLoaded(Continuation<? super String> $completion) {
        if (!($completion instanceof ensureTokenLoaded.1)) ** GOTO lbl-1000
        var6_2 = $completion;
        if ((var6_2.label & -2147483648) != 0) {
            var6_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Mutex L$0$5f790d9c;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return AuthRepositoryImpl.access$ensureTokenLoaded(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var7_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0$5f790d9c = $this$withLock_u24default$iv = this.tokenLoadMutex;
                $continuation.label = 1;
                if ($this$withLock_u24default$iv.lock(null, (Continuation)$continuation) == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl21
            }
            case 1: {
                $this$withLock_u24default$iv = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$result);
lbl21:
                // 3 sources

                if (!this.tokenLoaded) ** GOTO lbl24
                v0 = (String)this.tokenState.getValue();
                ** GOTO lbl120
lbl24:
                // 1 sources

                var2_7 = this;
                $this$ensureTokenLoaded_u24lambda_u240_u240 = (AuthRepositoryImpl)var2_7;
                $continuation.L$0$5f790d9c = $this$withLock_u24default$iv;
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)$this$ensureTokenLoaded_u24lambda_u240_u240);
                $continuation.label = 2;
                v1 = $this$ensureTokenLoaded_u24lambda_u240_u240.secureTokenStore.getToken((Continuation<? super String>)$continuation);
                ** if (v1 != var7_6) goto lbl34
lbl33:
                // 1 sources

                return var7_6;
lbl34:
                // 1 sources

                ** GOTO lbl43
            }
            case 2: {
                (AuthRepositoryImpl)$continuation.L$1;
                $this$withLock_u24default$iv = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl43:
                // 2 sources

                $this$ensureTokenLoaded_u24lambda_u240_u240 = Result.constructor-impl((Object)((String)v1));
                {
                    catch (Throwable $result) {
                        $this$ensureTokenLoaded_u24lambda_u240_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$result));
                    }
                }
                var2_7 = $this$ensureTokenLoaded_u24lambda_u240_u240;
                secureToken = (String)(Result.isFailure-impl((Object)var2_7) != false ? null : var2_7);
                $continuation.L$0$5f790d9c = $this$withLock_u24default$iv;
                $continuation.L$1 = secureToken;
                $continuation.label = 3;
                v2 = FlowKt.first((Flow)this.dataStore.getData(), (Continuation)$continuation);
                ** if (v2 != var7_6) goto lbl56
lbl55:
                // 1 sources

                return var7_6;
lbl56:
                // 1 sources

                ** GOTO lbl63
            }
            case 3: {
                secureToken = (String)$continuation.L$1;
                $this$withLock_u24default$iv = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl63:
                // 2 sources

                legacyToken = (String)((Preferences)v2).get(AuthRepositoryImpl.KEY_TOKEN);
                v3 = secureToken;
                if (v3 == null) {
                    v3 = resolvedToken = legacyToken;
                }
                if (secureToken != null || legacyToken == null) ** GOTO lbl98
                $result = this;
                $this$ensureTokenLoaded_u24lambda_u240_u241 = (AuthRepositoryImpl)$result;
                $continuation.L$0$5f790d9c = $this$withLock_u24default$iv;
                $continuation.L$1 = legacyToken;
                $continuation.L$2 = resolvedToken;
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)secureToken);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)$this$ensureTokenLoaded_u24lambda_u240_u241);
                $continuation.label = 4;
                if ($this$ensureTokenLoaded_u24lambda_u240_u241.secureTokenStore.saveToken$176a1fff(legacyToken, $continuation) == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl91
            }
            case 4: {
                (AuthRepositoryImpl)$continuation.L$4;
                secureToken = (String)$continuation.L$3;
                resolvedToken = (String)$continuation.L$2;
                legacyToken = (String)$continuation.L$1;
                $this$withLock_u24default$iv = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)var4_3);
lbl91:
                // 2 sources

                Result.constructor-impl((Object)Unit.INSTANCE);
                {
                    catch (Throwable var4_5) {
                        Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var4_5));
                    }
                }
lbl98:
                // 3 sources

                if (legacyToken != null) {
                    $continuation.L$0$5f790d9c = $this$withLock_u24default$iv;
                    $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_7);
                    $continuation.L$2 = resolvedToken;
                    $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)secureToken);
                    $continuation.L$4 = null;
                    $continuation.label = 5;
                    if (PreferencesKt.edit(this.dataStore, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>(null){
                        private int label;
                        private /* synthetic */ Object L$0;
                        {
                            void var1_1;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Object invokeSuspend(Object $result) {
                            void var1_1;
                            MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            ResultKt.throwOnFailure((Object)var1_1);
                            mutablePreferences.remove(AuthRepositoryImpl.access$getKEY_TOKEN$cp());
                            return Unit.INSTANCE;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                            void var1_1;
                            ensureTokenLoaded.2.2 var2_2;
                            var2_2 = new /* invalid duplicate definition of identical inner class */;
                            v0.L$0 = var1_1;
                            return (Continuation)var2_2;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
                            void var2_2;
                            void var1_1;
                            return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                        }
                    }), (Continuation)$continuation) == var7_6) {
                        return var7_6;
                    }
                }
                ** GOTO lbl117
            }
            case 5: {
                (String)$continuation.L$3;
                resolvedToken = (String)$continuation.L$2;
                (String)$continuation.L$1;
                $this$withLock_u24default$iv = $continuation.L$0$5f790d9c;
                try {
                    ResultKt.throwOnFailure((Object)var4_3);
lbl117:
                    // 2 sources

                    this.tokenState.setValue((Object)resolvedToken);
                    this.tokenLoaded = true;
                    v0 = var3_9;
lbl120:
                    // 2 sources

                    var2_7 = v0;
                }
                catch (Throwable var2_8) {
                    var1_1.unlock(null);
                    throw var2_8;
                }
                $this$withLock_u24default$iv.unlock(null);
                return var2_7;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private static Preferences.Key<String> localFrameKey(int userId) {
        return PreferencesKeys.stringKey((String)("local_avatar_frame_" + userId));
    }

    private static Preferences.Key<String> localNameColorKey(int userId) {
        return PreferencesKeys.stringKey((String)("local_profile_name_color_" + userId));
    }

    /*
     * WARNING - void declaration
     */
    private final ProfileAppearance readLocalFreeAppearance(Preferences prefs, int userId) {
        void var2_2;
        void var1_1;
        String string2;
        String string3 = (String)prefs.get(AuthRepositoryImpl.localFrameKey(userId));
        if (string3 == null) {
            string3 = "none";
        }
        if ((string2 = (String)var1_1.get(AuthRepositoryImpl.localNameColorKey((int)var2_2))) == null) {
            string2 = "#FFFFFF";
        }
        return new ProfileAppearance(string3, null, CollectionsKt.listOf((Object)string2), null, false, 10).forMembership(false);
    }

    /*
     * Unable to fully structure code
     */
    private final Object restoreLocalFrame(User user, Continuation<? super User> $completion) {
        if (!($completion instanceof restoreLocalFrame.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, (Continuation<? super restoreLocalFrame.1>)var2_2){
                User L$0$5f790d9c;
                User L$1$5f790d9c;
                AuthRepositoryImpl L$2$5f790d9c;
                int I$0;
                int I$1;
                int I$2;
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return AuthRepositoryImpl.access$restoreLocalFrame(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (user.isPremium() > 0) {
                    return user;
                }
                var3_6 = this;
                var2_2 = user;
                $continuation.L$0$5f790d9c = user;
                $continuation.L$1$5f790d9c = var2_2;
                $continuation.L$2$5f790d9c = var3_6;
                $continuation.I$0 = 0;
                $continuation.I$1 = 0;
                $continuation.I$2 = 0;
                $continuation.label = 1;
                v0 = FlowKt.first((Flow)this.dataStore.getData(), (Continuation)$continuation);
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl39
            }
            case 1: {
                $continuation.I$2;
                $continuation.I$1;
                $continuation.I$0;
                var3_6 = $continuation.L$2$5f790d9c;
                var2_2 = $continuation.L$1$5f790d9c;
                user = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl39:
                // 2 sources

                var4_4 = v0;
                return User.copy$default$5a04726d(var2_2, 0, null, null, null, 0, 0, null, var3_6.readLocalFreeAppearance((Preferences)var4_4, var1_1.getId()), 127);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final ProfileAppearance readAppearance(Preferences prefs) {
        Object object;
        Object object2 = (String)prefs.get(KEY_USER_PREMIUM);
        if ((object2 != null && (object2 = StringsKt.toIntOrNull((String)object2)) != null ? (Integer)object2 : 0) <= 0) {
            void var2_3;
            Object object3 = (String)prefs.get(KEY_USER_ID);
            int userId = object3 != null && (object3 = StringsKt.toIntOrNull((String)object3)) != null ? (Integer)object3 : 0;
            return this.readLocalFreeAppearance(prefs, (int)var2_3);
        }
        Object object4 = this;
        try {
            DeserializationStrategy deserializationStrategy = (DeserializationStrategy)ProfileAppearance.Companion.serializer();
            String string2 = (String)object.get(KEY_USER_APPEARANCE);
            if (string2 == null) {
                string2 = "{}";
            }
            object = Result.constructor-impl((Object)((ProfileAppearance)AUTH_JSON.decodeFromString(deserializationStrategy, string2)).normalized());
        }
        catch (Throwable throwable) {
            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        object4 = object;
        object = new ProfileAppearance(null, null, null, null, false, 31);
        return (ProfileAppearance)(Result.isFailure-impl((Object)object4) ? object : object4);
    }

    /*
     * Unable to fully structure code
     */
    private final Object ensurePremiumEntitlementLoaded(Continuation<? super String> $completion) {
        if (!($completion instanceof ensurePremiumEntitlementLoaded.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Mutex L$0$5f790d9c;
                MutableStateFlow L$1$5f790d9c;
                Object L$2;
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return AuthRepositoryImpl.access$ensurePremiumEntitlementLoaded(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var5_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0$5f790d9c = $this$withLock_u24default$iv = this.tokenLoadMutex;
                $continuation.label = 1;
                if ($this$withLock_u24default$iv.lock(null, (Continuation)$continuation) == var5_6) {
                    return var5_6;
                }
                ** GOTO lbl21
            }
            case 1: {
                $this$withLock_u24default$iv = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$result);
lbl21:
                // 3 sources

                if (!this.premiumEntitlementLoaded) ** GOTO lbl24
                v0 = (String)this.premiumEntitlementState.getValue();
                ** GOTO lbl54
lbl24:
                // 1 sources

                $result = this;
                var3_7 = this.premiumEntitlementState;
                $this$ensurePremiumEntitlementLoaded_u24lambda_u240_u240 = (AuthRepositoryImpl)$result;
                $continuation.L$0$5f790d9c = $this$withLock_u24default$iv;
                $continuation.L$1$5f790d9c = var3_7;
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var2_3);
                $continuation.label = 2;
                v1 = $this$ensurePremiumEntitlementLoaded_u24lambda_u240_u240.secureTokenStore.getSecret$176a1fff("premium_entitlement_v3", $continuation);
                ** if (v1 != var5_6) goto lbl36
lbl35:
                // 1 sources

                return var5_6;
lbl36:
                // 1 sources

                ** GOTO lbl46
            }
            case 2: {
                (AuthRepositoryImpl)$continuation.L$2;
                var3_7 = $continuation.L$1$5f790d9c;
                $this$withLock_u24default$iv = $continuation.L$0$5f790d9c;
                try {
                    ResultKt.throwOnFailure((Object)var2_3);
                    v1 = var2_3;
lbl46:
                    // 2 sources

                    var2_3 = Result.constructor-impl((Object)v1);
                    {
                        catch (Throwable var2_4) {
                            var2_3 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var2_4));
                        }
                    }
                    var3_7.setValue(Result.isFailure-impl((Object)var2_3) != false ? null : var2_3);
                    this.premiumEntitlementLoaded = true;
                    v0 = (String)this.premiumEntitlementState.getValue();
lbl54:
                    // 2 sources

                    var2_3 = v0;
                }
                catch (Throwable var2_5) {
                    var1_1.unlock(null);
                    throw var2_5;
                }
                $this$withLock_u24default$iv.unlock(null);
                return var2_3;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object savePremiumEntitlement(String value, Continuation<? super Unit> $completion) {
        if (!($completion instanceof savePremiumEntitlement.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ AuthRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return AuthRepositoryImpl.access$savePremiumEntitlement(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $result = value;
                if (!($result == null || StringsKt.isBlank((CharSequence)$result) != false)) break;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)value);
                $continuation.label = 1;
                if (this.secureTokenStore.clearSecret$176a1fff("premium_entitlement_v3", $continuation) == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl23
            }
            case 1: {
                (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
lbl23:
                // 2 sources

                this.premiumEntitlementState.setValue(null);
                $this$iv = this.log;
                $this$iv.getTag();
                value = (BaseLogger)$this$iv;
                severity$iv$iv = Severity.Info;
                this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                ** GOTO lbl48
            }
        }
        $continuation.L$0 = this_$iv$iv;
        $continuation.label = 2;
        if (this.secureTokenStore.saveSecret("premium_entitlement_v3", this_$iv$iv, (Continuation<? super Unit>)$continuation) == var4_4) {
            return var4_4;
        }
        ** GOTO lbl40
        {
            case 2: {
                this_$iv$iv = (String)var3_3.L$0;
                ResultKt.throwOnFailure((Object)severity$iv$iv);
lbl40:
                // 2 sources

                this.premiumEntitlementState.setValue((Object)this_$iv$iv);
                $this$iv = this.log;
                $this$iv.getTag();
                this_$iv$iv = (BaseLogger)$this$iv;
                severity$iv$iv = Severity.Info;
                var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_2);
lbl48:
                // 2 sources

                this.premiumEntitlementLoaded = true;
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private static final Unit AUTH_JSON$lambda$0(JsonBuilder $this$Json) {
        JsonBuilder jsonBuilder;
        Intrinsics.checkNotNullParameter((Object)$this$Json, (String)"$this$Json");
        jsonBuilder.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$ensureTokenLoaded(AuthRepositoryImpl $this, Continuation $completion) {
        void var1_1;
        return $this.ensureTokenLoaded((Continuation<? super String>)var1_1);
    }

    public static final /* synthetic */ DataStore access$getDataStore$p(AuthRepositoryImpl $this) {
        return $this.dataStore;
    }

    public static final /* synthetic */ MutableStateFlow access$getTokenState$p(AuthRepositoryImpl $this) {
        return $this.tokenState;
    }

    public static final /* synthetic */ Preferences.Key access$getKEY_USER_ID$cp() {
        return KEY_USER_ID;
    }

    public static final /* synthetic */ Preferences.Key access$getKEY_USER_NAME$cp() {
        return KEY_USER_NAME;
    }

    public static final /* synthetic */ Preferences.Key access$getKEY_USER_EMAIL$cp() {
        return KEY_USER_EMAIL;
    }

    public static final /* synthetic */ Preferences.Key access$getKEY_USER_AVATAR$cp() {
        return KEY_USER_AVATAR;
    }

    public static final /* synthetic */ Preferences.Key access$getKEY_USER_PREMIUM$cp() {
        return KEY_USER_PREMIUM;
    }

    public static final /* synthetic */ Preferences.Key access$getKEY_USER_POINTS$cp() {
        return KEY_USER_POINTS;
    }

    public static final /* synthetic */ Preferences.Key access$getKEY_USER_LAST_AD_AT$cp() {
        return KEY_USER_LAST_AD_AT;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ ProfileAppearance access$readAppearance(AuthRepositoryImpl $this, Preferences prefs) {
        void var1_1;
        return $this.readAppearance((Preferences)var1_1);
    }

    public static final /* synthetic */ Object access$loginInternal-BWLJW6A(AuthRepositoryImpl $this, String email, String password, List deviceIds, Continuation $completion) {
        return $this.loginInternal-BWLJW6A(null, null, null, (Continuation<? super Result<User>>)$completion);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$captureSession(AuthRepositoryImpl $this, Continuation $completion) {
        void var1_1;
        return $this.captureSession((Continuation<? super SessionSnapshot>)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$renewPremiumForSession-gIAlu-s(AuthRepositoryImpl $this, SessionSnapshot session, Continuation $completion) {
        void var2_2;
        void var1_1;
        return $this.renewPremiumForSession-gIAlu-s((SessionSnapshot)var1_1, (Continuation<? super Result<String>>)var2_2);
    }

    public static final /* synthetic */ Preferences.Key access$localFrameKey(AuthRepositoryImpl $this, int userId) {
        return AuthRepositoryImpl.localFrameKey(userId);
    }

    public static final /* synthetic */ Preferences.Key access$localNameColorKey(AuthRepositoryImpl $this, int userId) {
        return AuthRepositoryImpl.localNameColorKey(userId);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$ensurePremiumEntitlementLoaded(AuthRepositoryImpl $this, Continuation $completion) {
        void var1_1;
        return $this.ensurePremiumEntitlementLoaded((Continuation<? super String>)var1_1);
    }

    public static final /* synthetic */ MutableStateFlow access$getPremiumEntitlementState$p(AuthRepositoryImpl $this) {
        return $this.premiumEntitlementState;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$renewPremiumIfNeeded-gIAlu-s(AuthRepositoryImpl $this, SessionSnapshot session, Continuation $completion) {
        void var2_2;
        void var1_1;
        return $this.renewPremiumIfNeeded-gIAlu-s((SessionSnapshot)var1_1, (Continuation<? super Result<String>>)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$revokeOtherDevice(AuthRepositoryImpl $this, SessionSnapshot session, String deviceId, Continuation $completion) {
        void var3_3;
        return $this.revokeOtherDevice(null, null, (Continuation<? super PremiumSessionStatus>)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$updatePremiumDeviceConflict(AuthRepositoryImpl $this, SessionSnapshot session, PremiumSessionStatus status, Continuation $completion) {
        void var3_3;
        return $this.updatePremiumDeviceConflict(null, null, (Continuation<? super Unit>)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$requireToken(AuthRepositoryImpl $this, Continuation $completion) {
        void var1_1;
        return $this.requireToken((Continuation<? super String>)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$closeRejectedSession$831d4ca(AuthRepositoryImpl $this, SessionSnapshot session, Throwable error, emit.1 $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return $this.closeRejectedSession((SessionSnapshot)var1_1, (Throwable)var2_2, (Continuation<? super Unit>)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$clearAuth(AuthRepositoryImpl $this, SessionSnapshot session, Continuation $completion) {
        void var2_2;
        void var1_1;
        return $this.clearAuth((SessionSnapshot)var1_1, (Continuation<? super Unit>)var2_2);
    }

    public static final /* synthetic */ MutableSharedFlow access$getSessionExpirations$p(AuthRepositoryImpl $this) {
        return $this.sessionExpirations;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$checkSession(AuthRepositoryImpl $this, SessionSnapshot session, Continuation $completion) {
        void var2_2;
        return $this.checkSession(null, (Continuation<? super Unit>)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$mapAndSavePointsStatus(AuthRepositoryImpl $this, PointsResponseDto response2, SessionSnapshot session, Continuation $completion) {
        void var3_3;
        return $this.mapAndSavePointsStatus(null, null, (Continuation<? super PointsStatus>)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$currentUserWithBalance(AuthRepositoryImpl $this, int balance, Continuation $completion) {
        void var2_2;
        return $this.currentUserWithBalance(0, (Continuation<? super User>)var2_2);
    }

    public static final /* synthetic */ Object access$saveAuth(AuthRepositoryImpl $this, String token, User user, String premiumEntitlement, SessionSnapshot expected, Continuation $completion) {
        return $this.saveAuth(null, null, null, null, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Preferences.Key access$getKEY_TOKEN$cp() {
        return KEY_TOKEN;
    }

    public static final /* synthetic */ Preferences.Key access$getKEY_USER_APPEARANCE$cp() {
        return KEY_USER_APPEARANCE;
    }

    public static final /* synthetic */ Object access$saveUser(AuthRepositoryImpl $this, User user, SessionSnapshot session, String entitlement, boolean updateEntitlement, Continuation $completion) {
        return $this.saveUser(null, null, null, false, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Preferences.Key access$getKEY_AD_TIMESTAMPS$cp() {
        return KEY_AD_TIMESTAMPS;
    }

    public static final /* synthetic */ Preferences.Key access$getKEY_SERVER_COOLDOWN_UNTIL$cp() {
        return KEY_SERVER_COOLDOWN_UNTIL;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$restoreLocalFrame(AuthRepositoryImpl $this, User user, Continuation $completion) {
        void var2_2;
        return $this.restoreLocalFrame(null, (Continuation<? super User>)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$savePremiumEntitlement(AuthRepositoryImpl $this, String value, Continuation $completion) {
        void var2_2;
        return $this.savePremiumEntitlement(null, (Continuation<? super Unit>)var2_2);
    }

    static {
        new Companion(0);
        KEY_TOKEN = PreferencesKeys.stringKey((String)"auth_token");
        KEY_USER_ID = PreferencesKeys.stringKey((String)"user_id");
        KEY_USER_NAME = PreferencesKeys.stringKey((String)"user_name");
        KEY_USER_EMAIL = PreferencesKeys.stringKey((String)"user_email");
        KEY_USER_AVATAR = PreferencesKeys.stringKey((String)"user_avatar");
        KEY_USER_PREMIUM = PreferencesKeys.stringKey((String)"user_premium");
        KEY_USER_POINTS = PreferencesKeys.stringKey((String)"user_points");
        KEY_USER_LAST_AD_AT = PreferencesKeys.stringKey((String)"user_last_ad_at");
        KEY_USER_APPEARANCE = PreferencesKeys.stringKey((String)"user_appearance_v1");
        AUTH_JSON = JsonKt.Json$default(null, AuthRepositoryImpl::AUTH_JSON$lambda$0, (int)1, null);
        KEY_AD_TIMESTAMPS = PreferencesKeys.stringKey((String)"ad_timestamps");
        KEY_SERVER_COOLDOWN_UNTIL = PreferencesKeys.stringKey((String)"server_cooldown_until");
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\bX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$Companion;", "", "<init>", "()V", "PREMIUM_RENEWAL_WINDOW_SECONDS", "", "KEY_TOKEN", "Landroidx/datastore/preferences/core/Preferences$Key;", "", "KEY_USER_ID", "KEY_USER_NAME", "KEY_USER_EMAIL", "KEY_USER_AVATAR", "KEY_USER_PREMIUM", "KEY_USER_POINTS", "KEY_USER_LAST_AD_AT", "KEY_USER_APPEARANCE", "AUTH_JSON", "Lkotlinx/serialization/json/Json;", "KEY_AD_TIMESTAMPS", "KEY_SERVER_COOLDOWN_UNTIL", "PREMIUM_ENTITLEMENT_SECRET", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060\u0005\u00a2\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\u0017\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060\u0005H\u00c6\u0003J+\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060\u0005H\u00c6\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015H\u00d6\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0007H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001f\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$PremiumRenewal;", "", "session", "Lcom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$SessionSnapshot;", "request", "Lkotlinx/coroutines/Deferred;", "Lkotlin/Result;", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$SessionSnapshot;Lkotlinx/coroutines/Deferred;)V", "getSession", "()Lcom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$SessionSnapshot;", "getRequest", "()Lkotlinx/coroutines/Deferred;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp"})
    private static final class PremiumRenewal {
        private final SessionSnapshot session;
        private final Deferred<Result<String>> request;

        /*
         * WARNING - void declaration
         */
        public PremiumRenewal(SessionSnapshot session, Deferred<Result<String>> request2) {
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)session, (String)"session");
            Intrinsics.checkNotNullParameter(request2, (String)"request");
            this.session = var1_1;
            this.request = var2_2;
        }

        public final SessionSnapshot getSession() {
            return this.session;
        }

        public final Deferred<Result<String>> getRequest() {
            return this.request;
        }

        private SessionSnapshot component1() {
            return this.session;
        }

        private Deferred<Result<String>> component2() {
            return this.request;
        }

        /*
         * WARNING - void declaration
         */
        private static PremiumRenewal copy(SessionSnapshot session, Deferred<Result<String>> request2) {
            void var1_1;
            SessionSnapshot sessionSnapshot;
            Intrinsics.checkNotNullParameter((Object)session, (String)"session");
            Intrinsics.checkNotNullParameter(request2, (String)"request");
            return new PremiumRenewal(sessionSnapshot, (Deferred<Result<String>>)var1_1);
        }

        private static /* synthetic */ PremiumRenewal copy$default$ef9e17a(PremiumRenewal deferred, SessionSnapshot deferred2, Deferred deferred3, int n) {
            if ((n & 1) != 0) {
                deferred2 = deferred.session;
            }
            if ((n & 2) != 0) {
                deferred3 = deferred.request;
            }
            Deferred<Result<String>> deferred4 = deferred2;
            deferred2 = deferred3;
            deferred = deferred4;
            Intrinsics.checkNotNullParameter(deferred4, (String)"session");
            Intrinsics.checkNotNullParameter(deferred2, (String)"request");
            return new PremiumRenewal((SessionSnapshot)deferred, deferred2);
        }

        public final String toString() {
            return "PremiumRenewal(session=" + this.session + ", request=" + this.request + ")";
        }

        public final int hashCode() {
            int n = this.session.hashCode();
            n = n * 31 + this.request.hashCode();
            return n;
        }

        public final boolean equals(Object other) {
            PremiumRenewal premiumRenewal;
            if (this == other) {
                return true;
            }
            if (!(other instanceof PremiumRenewal)) {
                return false;
            }
            premiumRenewal = premiumRenewal;
            if (!Intrinsics.areEqual((Object)this.session, (Object)premiumRenewal.session)) {
                return false;
            }
            return Intrinsics.areEqual(this.request, premiumRenewal.request);
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0006H\u00c6\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016H\u00d6\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0018"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$SessionSnapshot;", "", "token", "", "userId", "generation", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "getToken", "()Ljava/lang/String;", "getUserId", "getGeneration", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp"})
    private static final class SessionSnapshot {
        private final String token;
        private final String userId;
        private final long generation;

        /*
         * WARNING - void declaration
         */
        public SessionSnapshot(String token, String userId, long generation) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)token, (String)"token");
            this.token = var1_1;
            this.userId = var2_2;
            this.generation = var3_3;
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

        private String component1() {
            return this.token;
        }

        private String component2() {
            return this.userId;
        }

        private long component3() {
            return this.generation;
        }

        /*
         * WARNING - void declaration
         */
        private static SessionSnapshot copy(String token, String userId, long generation) {
            void var2_2;
            void var1_1;
            String string2;
            Intrinsics.checkNotNullParameter((Object)token, (String)"token");
            return new SessionSnapshot(string2, (String)var1_1, (long)var2_2);
        }

        private static /* synthetic */ SessionSnapshot copy$default$25a01bae(SessionSnapshot object, String string2, String string3, long l, int n) {
            if ((n & 1) != 0) {
                string2 = ((SessionSnapshot)object).token;
            }
            if ((n & 2) != 0) {
                string3 = ((SessionSnapshot)object).userId;
            }
            if ((n & 4) != 0) {
                l = ((SessionSnapshot)object).generation;
            }
            String string4 = string2;
            long l2 = l;
            string2 = string3;
            object = string4;
            Intrinsics.checkNotNullParameter((Object)string4, (String)"token");
            return new SessionSnapshot((String)object, string2, l2);
        }

        public final String toString() {
            return "SessionSnapshot(token=" + this.token + ", userId=" + this.userId + ", generation=" + this.generation + ")";
        }

        public final int hashCode() {
            int n = this.token.hashCode();
            n = n * 31 + (this.userId == null ? 0 : this.userId.hashCode());
            n = n * 31 + Long.hashCode(this.generation);
            return n;
        }

        public final boolean equals(Object other) {
            SessionSnapshot sessionSnapshot;
            if (this == other) {
                return true;
            }
            if (!(other instanceof SessionSnapshot)) {
                return false;
            }
            sessionSnapshot = sessionSnapshot;
            if (!Intrinsics.areEqual((Object)this.token, (Object)sessionSnapshot.token)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.userId, (Object)sessionSnapshot.userId)) {
                return false;
            }
            return this.generation == sessionSnapshot.generation;
        }
    }
}

