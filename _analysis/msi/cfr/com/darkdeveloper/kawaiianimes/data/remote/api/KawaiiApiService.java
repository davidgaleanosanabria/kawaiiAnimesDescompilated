/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  io.ktor.client.HttpClient
 *  io.ktor.client.request.HttpRequestBuilder
 *  io.ktor.client.request.HttpRequestKt
 *  io.ktor.client.request.UtilsKt
 *  io.ktor.client.request.forms.FormBuilder
 *  io.ktor.client.request.forms.FormDslKt
 *  io.ktor.client.request.forms.FormPart
 *  io.ktor.client.request.forms.MultiPartFormDataContent
 *  io.ktor.client.statement.HttpResponse
 *  io.ktor.client.statement.HttpResponseKt
 *  io.ktor.client.statement.HttpStatement
 *  io.ktor.http.ContentType
 *  io.ktor.http.ContentType$Application
 *  io.ktor.http.DateUtilsKt
 *  io.ktor.http.HeadersBuilder
 *  io.ktor.http.HttpMessageBuilder
 *  io.ktor.http.HttpMessagePropertiesKt
 *  io.ktor.http.HttpMethod
 *  io.ktor.http.content.NullBody
 *  io.ktor.http.content.OutgoingContent
 *  io.ktor.util.reflect.TypeInfo
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.io.encoding.Base64
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.jvm.internal.TypeIntrinsics
 *  kotlin.reflect.KClass
 *  kotlin.reflect.KType
 *  kotlin.reflect.KTypeProjection
 *  kotlin.text.StringsKt
 *  kotlinx.serialization.DeserializationStrategy
 *  kotlinx.serialization.KSerializer
 *  kotlinx.serialization.json.Json
 *  kotlinx.serialization.json.JsonArray
 *  kotlinx.serialization.json.JsonBuilder
 *  kotlinx.serialization.json.JsonElement
 *  kotlinx.serialization.json.JsonElementBuildersKt
 *  kotlinx.serialization.json.JsonElementKt
 *  kotlinx.serialization.json.JsonKt
 *  kotlinx.serialization.json.JsonObject
 *  kotlinx.serialization.json.JsonObjectBuilder
 *  kotlinx.serialization.json.JsonPrimitive
 */
package com.darkdeveloper.kawaiianimes.data.remote.api;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftResponse;
import com.darkdeveloper.kawaiianimes.data.remote.api.ApiLibraryMutationDto;
import com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiAccountChangeAttributesDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiAccountChangeDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiAccountChangeResourceDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiAccountChangesDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiDocument;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiLibraryListItemDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiLibraryProgressDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiLibrarySnapshotDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiPointWalletDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiPremiumLicenseDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiPremiumSessionDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiProgressDeletionDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiRestoreLibraryRequestDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiRestoreListItemDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiRestoreProgressDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiSessionAttributes;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiSessionResource;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiUserDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.AuthResponseDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ListDeltaDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ListItemDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.PointsResponseDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.PremiumEntitlementResponseDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ProgressDeletionDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ReverseSyncListItem;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ReverseSyncPayload;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ReverseSyncProgress;
import com.darkdeveloper.kawaiianimes.data.remote.dto.SyncListsDeltaDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.SyncResponseDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.UserDataDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.UserDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.WatchProgressDto;
import com.darkdeveloper.kawaiianimes.data.security.CatalogRequestSecurity;
import com.darkdeveloper.kawaiianimes.data.security.ClientDeviceIdentity;
import com.darkdeveloper.kawaiianimes.data.security.PremiumTimeReference;
import com.darkdeveloper.kawaiianimes.data.security.PremiumTimeReferenceKt;
import com.darkdeveloper.kawaiianimes.data.time.ElapsedTime_desktopKt;
import com.darkdeveloper.kawaiianimes.data.util.TimeProviderKt;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance;
import com.darkdeveloper.kawaiianimes.domain.model.WatchProgress;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.request.UtilsKt;
import io.ktor.client.request.forms.FormBuilder;
import io.ktor.client.request.forms.FormDslKt;
import io.ktor.client.request.forms.FormPart;
import io.ktor.client.request.forms.MultiPartFormDataContent;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.ContentType;
import io.ktor.http.DateUtilsKt;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpMessageBuilder;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpMethod;
import io.ktor.http.content.NullBody;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.reflect.TypeInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.io.encoding.Base64;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlin.text.StringsKt;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u00e4\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 \u007f2\u00020\u0001:\u0001\u007fB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\u000e\u0010\n\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\fJF\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00102\b\b\u0002\u0010\u0015\u001a\u00020\u00102\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0012H\u0086@\u00a2\u0006\u0002\u0010\u0017J(\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00102\b\b\u0002\u0010\u001b\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010\u001cJ,\u0010\u001d\u001a\u00020\u000e2\u001c\u0010\u001e\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 \u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001fH\u0082@\u00a2\u0006\u0002\u0010\"J\u001e\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010'J.\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\u00122\u000e\b\u0002\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00120-H\u0086@\u00a2\u0006\u0002\u0010.J&\u0010/\u001a\u00020)2\u0006\u00100\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u00101J\u0016\u00102\u001a\u00020$2\u0006\u0010*\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u00103J&\u00104\u001a\u00020$2\u0006\u0010*\u001a\u00020\u00122\u0006\u00105\u001a\u00020\u00122\u0006\u00106\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u00101J\u0016\u00107\u001a\u00020$2\u0006\u00108\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u00103J\u0016\u00109\u001a\u00020:2\u0006\u00108\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u00103J\u0016\u0010;\u001a\u00020<2\u0006\u00108\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u00103J\u001e\u0010=\u001a\u00020>2\u0006\u00108\u001a\u00020\u00122\u0006\u0010?\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010@J\u0016\u0010A\u001a\u00020>2\u0006\u00108\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u00103J\u001e\u0010B\u001a\u00020:2\u0006\u00108\u001a\u00020\u00122\u0006\u0010C\u001a\u00020DH\u0086@\u00a2\u0006\u0002\u0010EJ\u0016\u0010F\u001a\u00020>2\u0006\u00108\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u00103JR\u0010G\u001a\u00020:2\u0006\u00108\u001a\u00020\u00122\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010H\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010I\u001a\u0004\u0018\u00010\u0012H\u0086@\u00a2\u0006\u0002\u0010JJ\u0016\u0010K\u001a\u00020L2\u0006\u00108\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u00103J\u001e\u0010M\u001a\u00020N2\u0006\u00108\u001a\u00020\u00122\u0006\u0010O\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010@J\u001e\u0010P\u001a\u00020$2\u0006\u00108\u001a\u00020\u00122\u0006\u0010Q\u001a\u00020RH\u0086@\u00a2\u0006\u0002\u0010SJ&\u0010T\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00102\u0006\u0010U\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010VJ&\u0010W\u001a\u00020$2\u0006\u00108\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00102\u0006\u0010U\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010VJ&\u0010X\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00102\u0006\u0010U\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010VJ&\u0010Y\u001a\u00020$2\u0006\u00108\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00102\u0006\u0010U\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010VJ&\u0010Z\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00102\u0006\u0010U\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010VJ&\u0010[\u001a\u00020$2\u0006\u00108\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00102\u0006\u0010U\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010VJ&\u0010\\\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00102\u0006\u0010U\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010VJ&\u0010]\u001a\u00020$2\u0006\u00108\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00102\u0006\u0010U\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010VJ&\u0010^\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00122\u0006\u0010_\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u0010H\u0082@\u00a2\u0006\u0002\u0010`J&\u0010a\u001a\u00020$2\u0006\u00108\u001a\u00020\u00122\u0006\u0010_\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u0010H\u0082@\u00a2\u0006\u0002\u0010`JN\u0010b\u001a\u00020c2\u0006\u00108\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u00102\u0006\u0010d\u001a\u00020\u00102\u0006\u0010e\u001a\u00020f2\u0006\u0010g\u001a\u00020f2\u0006\u0010h\u001a\u00020i2\u0006\u0010j\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010kJ\u001e\u0010l\u001a\u00020$2\u0006\u00108\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010mJ\u0016\u0010n\u001a\u00020o2\u0006\u00108\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u00103J\u0016\u0010p\u001a\u00020o2\u0006\u00108\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u00103J\u0016\u0010q\u001a\u00020o2\u0006\u00108\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u00103J\f\u0010r\u001a\u00020)*\u00020sH\u0002J,\u0010t\u001a\b\u0012\u0004\u0012\u0002Hv0u\"\u0004\b\u0000\u0010v*\u00020!2\f\u0010w\u001a\b\u0012\u0004\u0012\u0002Hv0xH\u0082@\u00a2\u0006\u0002\u0010yJ\f\u0010r\u001a\u00020)*\u00020zH\u0002J\f\u0010r\u001a\u00020:*\u00020{H\u0002J\f\u0010r\u001a\u00020o*\u00020|H\u0002J\f\u0010}\u001a\u00020N*\u00020~H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\u000e\b\u0081\u0001\u0012\t\b\u0082\u0001\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0080\u0001"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService;", "", "client", "Lio/ktor/client/HttpClient;", "catalogSecurity", "Lcom/darkdeveloper/kawaiianimes/data/security/CatalogRequestSecurity;", "premiumTime", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumTimeReference;", "<init>", "(Lio/ktor/client/HttpClient;Lcom/darkdeveloper/kawaiianimes/data/security/CatalogRequestSecurity;Lcom/darkdeveloper/kawaiianimes/data/security/PremiumTimeReference;)V", "christmasGift", "Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sync", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/SyncResponseDto;", "lastEpisodeId", "", "lastAnimeUpdatedAt", "", "lastPlayerUpdatedAt", "lastAnimeId", "lastPlayerId", "lastEpisodeUpdatedAt", "(ILjava/lang/String;Ljava/lang/String;IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bulkSync", "target", "lastId", "limit", "(Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifiedCatalogBody", "request", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lio/ktor/client/statement/HttpResponse;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setViewsAnime", "", "animeId", "episodeId", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "login", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/AuthResponseDto;", "email", "password", "replaceDevices", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "register", "name", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestPasswordCode", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restorePassword", "code", "newPassword", "logout", "token", "getUserData", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDto;", "renewPremiumEntitlement", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/PremiumEntitlementResponseDto;", "revokePremiumDevice", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiPremiumSessionDto;", "deviceId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPremiumSession", "updateAppearance", "appearance", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "activatePremiumSession", "updateProfile", "currentPassword", "avatar", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllLists", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDataDto;", "syncLists", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/SyncListsDeltaDto;", "cursor", "restoreFromApp", "payload", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ReverseSyncPayload;", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ReverseSyncPayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addFavorite", "ua", "(Ljava/lang/String;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeFavorite", "addView", "removeView", "addWatching", "removeWatching", "addWatchlater", "removeWatchlater", "addToList", "list", "(Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeFromList", "updateProgress", "Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "episodeNumber", "positionMs", "", "durationMs", "completed", "", "updatedAt", "(Ljava/lang/String;IIIJJZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAnimeProgress", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPointsStatus", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/PointsResponseDto;", "earnPoint", "spendPoint", "toLegacy", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiSessionResource;", "decodeDocument", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiDocument;", "T", "serializer", "Lkotlinx/serialization/KSerializer;", "(Lio/ktor/client/statement/HttpResponse;Lkotlinx/serialization/KSerializer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiSessionAttributes;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiUserDto;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiPointWalletDto;", "toLegacyDelta", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangesDto;", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nKawaiiApiService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KawaiiApiService.kt\ncom/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService\n+ 2 builders.kt\nio/ktor/client/request/BuildersKt\n+ 3 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Json.kt\nkotlinx/serialization/json/Json\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 builders.kt\nio/ktor/client/request/BuildersKt$post$4\n+ 8 RequestBody.kt\nio/ktor/client/request/RequestBodyKt\n+ 9 Type.kt\nio/ktor/util/reflect/TypeKt\n+ 10 HttpClientCall.kt\nio/ktor/client/call/HttpClientCallKt\n+ 11 formDsl.kt\nio/ktor/client/request/forms/FormDslKt\n+ 12 Headers.kt\nio/ktor/http/Headers$Companion\n+ 13 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 14 formBuilders.kt\nio/ktor/client/request/forms/FormBuildersKt\n+ 15 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,708:1\n595#2:709\n377#2:710\n596#2,3:711\n201#2,2:714\n42#2:716\n608#2,4:732\n387#2,3:736\n612#2,2:739\n614#2:742\n390#2,3:743\n42#2:746\n611#2:747\n387#2,3:748\n612#2,2:751\n614#2:795\n390#2,3:796\n42#2:799\n611#2:800\n387#2,3:801\n612#2,2:804\n614#2:841\n390#2,3:842\n42#2:845\n611#2:846\n387#2,3:847\n612#2,2:850\n614#2:887\n390#2,3:888\n42#2:891\n627#2:892\n403#2,3:893\n628#2,2:896\n630#2:933\n406#2,3:934\n42#2:937\n643#2:938\n419#2,3:939\n644#2,3:942\n422#2,3:945\n42#2:948\n595#2:949\n377#2:950\n596#2,3:951\n201#2,2:954\n42#2:956\n611#2:971\n387#2,3:972\n612#2,3:975\n390#2,3:978\n42#2:981\n643#2:982\n419#2,3:983\n644#2,2:986\n646#2:1023\n422#2,3:1024\n42#2:1027\n595#2:1028\n377#2:1029\n596#2,3:1030\n201#2,2:1033\n42#2:1035\n675#2:1036\n451#2,3:1037\n676#2,2:1040\n678#2:1084\n454#2,3:1085\n42#2:1088\n611#2:1103\n387#2,3:1104\n612#2,2:1107\n614#2:1147\n390#2,3:1148\n42#2:1151\n675#2:1152\n451#2,3:1153\n676#2,2:1156\n678#2:1193\n454#2,3:1194\n42#2:1197\n83#2:1218\n42#2:1261\n595#2:1276\n377#2:1277\n596#2,3:1278\n201#2,2:1281\n42#2:1283\n595#2:1340\n377#2:1341\n596#2,3:1342\n201#2,2:1345\n42#2:1347\n627#2:1370\n403#2,3:1371\n628#2,2:1374\n630#2:1415\n406#2,3:1416\n42#2:1419\n627#2:1420\n403#2,3:1421\n628#2,3:1424\n406#2,3:1427\n42#2:1430\n643#2:1431\n419#2,3:1432\n644#2,3:1435\n422#2,3:1438\n42#2:1441\n627#2:1442\n403#2,3:1443\n628#2,2:1446\n630#2:1483\n406#2,3:1484\n42#2:1487\n643#2:1488\n419#2,3:1489\n644#2,3:1492\n422#2,3:1495\n42#2:1498\n595#2:1499\n377#2:1500\n596#2,3:1501\n201#2,2:1504\n42#2:1506\n611#2:1507\n387#2,3:1508\n612#2,3:1511\n390#2,3:1514\n42#2:1517\n611#2:1518\n387#2,3:1519\n612#2,3:1522\n390#2,3:1525\n42#2:1528\n29#3,2:717\n31#3:720\n29#3,2:753\n31#3:759\n29#3,2:1042\n31#3:1048\n29#3,3:1109\n1#4:719\n1#4:1309\n1#4:1323\n1#4:1337\n1#4:1549\n222#5:721\n222#5:722\n222#5:723\n1745#6:724\n1820#6,3:725\n1745#6:728\n1820#6,3:729\n1745#6:755\n1820#6,3:756\n1745#6:1044\n1820#6,3:1045\n1671#6:1284\n1697#6,3:1285\n1700#6,3:1295\n1801#6,10:1298\n2199#6:1308\n2200#6:1310\n1811#6:1311\n1801#6,10:1312\n2199#6:1322\n2200#6:1324\n1811#6:1325\n1801#6,10:1326\n2199#6:1336\n2200#6:1338\n1811#6:1339\n2199#6,2:1362\n2199#6,2:1364\n2199#6,2:1366\n2199#6,2:1368\n1745#6:1376\n1820#6,3:1377\n2199#6:1529\n2200#6:1537\n1801#6,10:1538\n2199#6:1548\n2200#6:1550\n1811#6:1551\n610#7:741\n16#8,4:760\n22#8,8:777\n32#8:794\n16#8,4:806\n22#8,8:823\n32#8:840\n16#8,4:852\n22#8,8:869\n32#8:886\n16#8,4:898\n22#8,8:915\n32#8:932\n16#8,4:988\n22#8,8:1005\n32#8:1022\n16#8,4:1049\n22#8,8:1066\n32#8:1083\n16#8,4:1112\n22#8,8:1129\n32#8:1146\n16#8,4:1158\n22#8,8:1175\n32#8:1192\n16#8,4:1221\n22#8,8:1238\n32#8:1255\n16#8,4:1380\n22#8,8:1397\n32#8:1414\n16#8,4:1448\n22#8,8:1465\n32#8:1482\n97#9,4:764\n119#9,8:768\n101#9:776\n119#9,8:785\n101#9:793\n97#9,4:810\n119#9,8:814\n101#9:822\n119#9,8:831\n101#9:839\n97#9,4:856\n119#9,8:860\n101#9:868\n119#9,8:877\n101#9:885\n97#9,4:902\n119#9,8:906\n101#9:914\n119#9,8:923\n101#9:931\n97#9,4:958\n119#9,8:962\n101#9:970\n97#9,4:992\n119#9,8:996\n101#9:1004\n119#9,8:1013\n101#9:1021\n97#9,4:1053\n119#9,8:1057\n101#9:1065\n119#9,8:1074\n101#9:1082\n97#9,4:1090\n119#9,8:1094\n101#9:1102\n97#9,4:1116\n119#9,8:1120\n101#9:1128\n119#9,8:1137\n101#9:1145\n97#9,4:1162\n119#9,8:1166\n101#9:1174\n119#9,8:1183\n101#9:1191\n97#9,4:1199\n119#9,8:1203\n101#9:1211\n97#9,4:1225\n119#9,8:1229\n101#9:1237\n119#9,8:1246\n101#9:1254\n97#9,4:1263\n119#9,8:1267\n101#9:1275\n97#9,4:1349\n119#9,8:1353\n101#9:1361\n97#9,4:1384\n119#9,8:1388\n101#9:1396\n119#9,8:1405\n101#9:1413\n97#9,4:1452\n119#9,8:1456\n101#9:1464\n119#9,8:1473\n101#9:1481\n159#10:957\n159#10:1089\n159#10:1198\n159#10:1262\n159#10:1348\n96#11:1212\n31#12:1213\n37#13,2:1214\n86#14:1216\n69#14:1217\n70#14,2:1219\n72#14:1256\n87#14,3:1257\n73#14:1260\n460#15,7:1288\n460#15,7:1530\n*S KotlinDebug\n*F\n+ 1 KawaiiApiService.kt\ncom/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService\n*L\n116#1:709\n116#1:710\n116#1:711,3\n116#1:714,2\n116#1:716\n208#1:732,4\n208#1:736,3\n208#1:739,2\n208#1:742\n208#1:743,3\n208#1:746\n216#1:747\n216#1:748,3\n216#1:751,2\n216#1:795\n216#1:796,3\n216#1:799\n233#1:800\n233#1:801,3\n233#1:804,2\n233#1:841\n233#1:842,3\n233#1:845\n250#1:846\n250#1:847,3\n250#1:850,2\n250#1:887\n250#1:888,3\n250#1:891\n262#1:892\n262#1:893,3\n262#1:896,2\n262#1:933\n262#1:934,3\n262#1:937\n277#1:938\n277#1:939,3\n277#1:942,3\n277#1:945,3\n277#1:948\n289#1:949\n289#1:950\n289#1:951,3\n289#1:954,2\n289#1:956\n304#1:971\n304#1:972,3\n304#1:975,3\n304#1:978,3\n304#1:981\n317#1:982\n317#1:983,3\n317#1:986,2\n317#1:1023\n317#1:1024,3\n317#1:1027\n324#1:1028\n324#1:1029\n324#1:1030,3\n324#1:1033,2\n324#1:1035\n333#1:1036\n333#1:1037,3\n333#1:1040,2\n333#1:1084\n333#1:1085,3\n333#1:1088\n351#1:1103\n351#1:1104,3\n351#1:1107,2\n351#1:1147\n351#1:1148,3\n351#1:1151\n372#1:1152\n372#1:1153,3\n372#1:1156,2\n372#1:1193\n372#1:1194,3\n372#1:1197\n390#1:1218\n390#1:1261\n409#1:1276\n409#1:1277\n409#1:1278,3\n409#1:1281,2\n409#1:1283\n453#1:1340\n453#1:1341\n453#1:1342,3\n453#1:1345,2\n453#1:1347\n472#1:1370\n472#1:1371,3\n472#1:1374,2\n472#1:1415\n472#1:1416,3\n472#1:1419\n524#1:1420\n524#1:1421,3\n524#1:1424,3\n524#1:1427,3\n524#1:1430\n533#1:1431\n533#1:1432,3\n533#1:1435,3\n533#1:1438,3\n533#1:1441\n551#1:1442\n551#1:1443,3\n551#1:1446,2\n551#1:1483\n551#1:1484,3\n551#1:1487\n573#1:1488\n573#1:1489,3\n573#1:1492,3\n573#1:1495,3\n573#1:1498\n582#1:1499\n582#1:1500\n582#1:1501,3\n582#1:1504,2\n582#1:1506\n591#1:1507\n591#1:1508,3\n591#1:1511,3\n591#1:1514,3\n591#1:1517\n600#1:1518\n600#1:1519,3\n600#1:1522,3\n600#1:1525,3\n600#1:1528\n134#1:717,2\n134#1:720\n218#1:753,2\n218#1:759\n339#1:1042,2\n339#1:1048\n354#1:1109,3\n423#1:1309\n438#1:1323\n439#1:1337\n414#1:1549\n179#1:721\n184#1:722\n189#1:723\n192#1:724\n192#1:725,3\n193#1:728\n193#1:729,3\n224#1:755\n224#1:756,3\n342#1:1044\n342#1:1045,3\n413#1:1284\n413#1:1285,3\n413#1:1295,3\n423#1:1298,10\n423#1:1308\n423#1:1310\n423#1:1311\n438#1:1312,10\n438#1:1322\n438#1:1324\n438#1:1325\n439#1:1326,10\n439#1:1336\n439#1:1338\n439#1:1339\n467#1:1362,2\n468#1:1364,2\n469#1:1366,2\n470#1:1368,2\n477#1:1376\n477#1:1377,3\n645#1:1529\n645#1:1537\n414#1:1538,10\n414#1:1548\n414#1:1550\n414#1:1551\n208#1:741\n218#1:760,4\n218#1:777,8\n218#1:794\n235#1:806,4\n235#1:823,8\n235#1:840\n252#1:852,4\n252#1:869,8\n252#1:886\n264#1:898,4\n264#1:915,8\n264#1:932\n320#1:988,4\n320#1:1005,8\n320#1:1022\n339#1:1049,4\n339#1:1066,8\n339#1:1083\n354#1:1112,4\n354#1:1129,8\n354#1:1146\n384#1:1158,4\n384#1:1175,8\n384#1:1192\n390#1:1221,4\n390#1:1238,8\n390#1:1255\n475#1:1380,4\n475#1:1397,8\n475#1:1414\n554#1:1448,4\n554#1:1465,8\n554#1:1482\n218#1:764,4\n218#1:768,8\n218#1:776\n218#1:785,8\n218#1:793\n235#1:810,4\n235#1:814,8\n235#1:822\n235#1:831,8\n235#1:839\n252#1:856,4\n252#1:860,8\n252#1:868\n252#1:877,8\n252#1:885\n264#1:902,4\n264#1:906,8\n264#1:914\n264#1:923,8\n264#1:931\n292#1:958,4\n292#1:962,8\n292#1:970\n320#1:992,4\n320#1:996,8\n320#1:1004\n320#1:1013,8\n320#1:1021\n339#1:1053,4\n339#1:1057,8\n339#1:1065\n339#1:1074,8\n339#1:1082\n346#1:1090,4\n346#1:1094,8\n346#1:1102\n354#1:1116,4\n354#1:1120,8\n354#1:1128\n354#1:1137,8\n354#1:1145\n384#1:1162,4\n384#1:1166,8\n384#1:1174\n384#1:1183,8\n384#1:1191\n385#1:1199,4\n385#1:1203,8\n385#1:1211\n390#1:1225,4\n390#1:1229,8\n390#1:1237\n390#1:1246,8\n390#1:1254\n400#1:1263,4\n400#1:1267,8\n400#1:1275\n457#1:1349,4\n457#1:1353,8\n457#1:1361\n475#1:1384,4\n475#1:1388,8\n475#1:1396\n475#1:1405,8\n475#1:1413\n554#1:1452,4\n554#1:1456,8\n554#1:1464\n554#1:1473,8\n554#1:1481\n292#1:957\n346#1:1089\n385#1:1198\n400#1:1262\n457#1:1348\n392#1:1212\n393#1:1213\n392#1:1214,2\n390#1:1216\n390#1:1217\n390#1:1219,2\n390#1:1256\n390#1:1257,3\n390#1:1260\n413#1:1288,7\n657#1:1530,7\n*E\n"})
public final class KawaiiApiService {
    private static Companion Companion;
    private final HttpClient client;
    private final CatalogRequestSecurity catalogSecurity;
    private final PremiumTimeReference premiumTime;
    @JvmField
    public static final int $stable;
    private static String BASE_URL = "https://apiv2.kawaiianimes.app/api";
    private static final Json lenientJson;

    /*
     * WARNING - void declaration
     */
    private KawaiiApiService(HttpClient client, CatalogRequestSecurity catalogSecurity, PremiumTimeReference premiumTime) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)client, (String)"client");
        Intrinsics.checkNotNullParameter((Object)catalogSecurity, (String)"catalogSecurity");
        Intrinsics.checkNotNullParameter((Object)premiumTime, (String)"premiumTime");
        this.client = var1_1;
        this.catalogSecurity = var2_2;
        this.premiumTime = var3_3;
    }

    public /* synthetic */ KawaiiApiService(HttpClient httpClient, CatalogRequestSecurity catalogRequestSecurity, PremiumTimeReference premiumTimeReference, int n) {
        premiumTimeReference = PremiumTimeReferenceKt.getAppPremiumTime();
        this(httpClient, catalogRequestSecurity, premiumTimeReference);
    }

    /*
     * Unable to fully structure code
     */
    public final Object christmasGift(Continuation<? super ChristmasGiftResponse> $completion) {
        if (!($completion instanceof christmasGift.1)) ** GOTO lbl-1000
        var9_2 = $completion;
        if ((var9_2.label & -2147483648) != 0) {
            var9_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                KawaiiApiService L$7$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ KawaiiApiService this$0;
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
                    return this.this$0.christmasGift((Continuation<? super ChristmasGiftResponse>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = this;
                $result = v0.client;
                var2_4 = "https://apiv2.kawaiianimes.app/api/events/christmas-gift";
                var8_5 = v0;
                var4_7 = $this$get$iv$iv = $this$get$iv;
                $this$get_u24lambda_u240$iv = var5_8 = new HttpRequestBuilder();
                HttpRequestKt.url((HttpRequestBuilder)var5_8, (String)urlString$iv);
                UtilsKt.header((HttpMessageBuilder)((HttpMessageBuilder)$this$get_u24lambda_u240$iv), (String)"Cache-Control", (Object)"no-cache");
                builder$iv$iv$iv.setMethod(HttpMethod.Get);
                $this$get_u24lambda_u240$iv = $this$get$iv$iv$iv;
                builder$iv$iv$iv$iv = builder$iv$iv$iv;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_4);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_6);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$get$iv$iv$iv);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv);
                $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)$this$request$iv$iv$iv$iv);
                $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv$iv);
                $continuation.L$7$5f790d9c = var8_5;
                $continuation.label = 1;
                v1 = new HttpStatement((HttpRequestBuilder)builder$iv$iv$iv$iv, (HttpClient)$this$request$iv$iv$iv$iv).execute((Continuation)$continuation);
                if (v1 == var10_3) {
                    return var10_3;
                }
                ** GOTO lbl54
            }
            case 1: {
                var8_5 = $continuation.L$7$5f790d9c;
                (HttpRequestBuilder)$continuation.L$6;
                (HttpClient)$continuation.L$5;
                (HttpRequestBuilder)$continuation.L$4;
                (HttpClient)$continuation.L$3;
                (HttpClient)$continuation.L$2;
                (String)$continuation.L$1;
                (HttpClient)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var1_1);
                v1 = var1_1;
lbl54:
                // 2 sources

                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7$5f790d9c = null;
                $continuation.label = 2;
                v2 = var8_5.decodeDocument((HttpResponse)v1, (KSerializer<T>)ChristmasGiftResponse.Companion.serializer(), (Continuation<? super ApiDocument<T>>)$continuation);
                if (v2 == var10_3) {
                    return var10_3;
                }
                ** GOTO lbl70
            }
            case 2: {
                ResultKt.throwOnFailure((Object)var1_1);
                v2 = var1_1;
lbl70:
                // 2 sources

                return ((ApiDocument)v2).getData();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    public final Object sync(int lastEpisodeId, String lastAnimeUpdatedAt, String lastPlayerUpdatedAt, int lastAnimeId, int lastPlayerId, String lastEpisodeUpdatedAt, Continuation<? super SyncResponseDto> $completion) {
        if (!($completion instanceof sync.1)) ** GOTO lbl-1000
        var12_8 = $completion;
        if ((var12_8.label & -2147483648) != 0) {
            var12_8.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                int I$1;
                int I$2;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                /* synthetic */ Object result;
                private /* synthetic */ KawaiiApiService this$0;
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
                    return this.this$0.sync(0, null, null, 0, 0, null, (Continuation<? super SyncResponseDto>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var13_10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                catalogBaseUrl = this.catalogSecurity.catalogBaseUrl("https://apiv2.kawaiianimes.app/api", "https://apiv2.kawaiianimes.app/api");
                $continuation.L$0 = lastAnimeUpdatedAt;
                $continuation.L$1 = lastPlayerUpdatedAt;
                $continuation.L$2 = lastEpisodeUpdatedAt;
                $continuation.L$3 = catalogBaseUrl;
                $continuation.I$0 = lastEpisodeId;
                $continuation.I$1 = lastAnimeId;
                $continuation.I$2 = lastPlayerId;
                $continuation.label = 1;
                if (this.catalogSecurity.prepareCatalog(catalogBaseUrl, (Continuation<? super Unit>)$continuation) == var13_10) {
                    return var13_10;
                }
                ** GOTO lbl33
            }
            case 1: {
                lastPlayerId = $continuation.I$2;
                lastAnimeId = $continuation.I$1;
                lastEpisodeId = $continuation.I$0;
                catalogBaseUrl = (String)$continuation.L$3;
                lastEpisodeUpdatedAt = (String)$continuation.L$2;
                lastPlayerUpdatedAt = (String)$continuation.L$1;
                lastAnimeUpdatedAt = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
lbl33:
                // 2 sources

                path = "/api/sync";
                $this$sync_u24lambda_u240 = builder$iv = new JsonObjectBuilder();
                JsonElementBuildersKt.put((JsonObjectBuilder)builder$iv, (String)"lei", (Number)Boxing.boxInt((int)lastEpisodeId));
                v0 = lastEpisodeUpdatedAt;
                if (v0 != null) {
                    it = v0;
                    JsonElementBuildersKt.put((JsonObjectBuilder)$this$sync_u24lambda_u240, (String)"leua", (String)it);
                }
                JsonElementBuildersKt.put((JsonObjectBuilder)$this$sync_u24lambda_u240, (String)"laua", (String)lastAnimeUpdatedAt);
                JsonElementBuildersKt.put((JsonObjectBuilder)$this$sync_u24lambda_u240, (String)"lai", (Number)Boxing.boxInt((int)lastAnimeId));
                JsonElementBuildersKt.put((JsonObjectBuilder)$this$sync_u24lambda_u240, (String)"lpua", (String)lastPlayerUpdatedAt);
                JsonElementBuildersKt.put((JsonObjectBuilder)$this$sync_u24lambda_u240, (String)"lpi", (Number)Boxing.boxInt((int)lastPlayerId));
                body = builder$iv.build().toString();
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var3_3);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)lastEpisodeUpdatedAt);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)catalogBaseUrl);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)path);
                $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)body);
                $continuation.I$0 = var1_1;
                $continuation.I$1 = lastAnimeId;
                $continuation.I$2 = lastPlayerId;
                $continuation.label = 2;
                v1 = this.verifiedCatalogBody((Function1<? super Continuation<? super HttpResponse>, ? extends Object>)((Function1)new Function1<Continuation<? super HttpResponse>, Object>(this, catalogBaseUrl, path, body, null){
                    private Object L$0;
                    private Object L$1;
                    private Object L$2;
                    private Object L$3;
                    private Object L$4;
                    private Object L$5;
                    private Object L$6;
                    private int label;
                    private /* synthetic */ KawaiiApiService this$0;
                    private /* synthetic */ String $catalogBaseUrl;
                    private /* synthetic */ String $path;
                    private /* synthetic */ String $body;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.this$0 = var1_1;
                        this.$catalogBaseUrl = var2_2;
                        this.$path = var3_3;
                        this.$body = $body;
                        super(1, $completion);
                    }

                    /*
                     * Could not resolve type clashes
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object $result) {
                        var12_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                (Continuation)this;
                                this.label = 1;
                                v0 = KawaiiApiService.access$getCatalogSecurity$p(this.this$0).headers$9006bd9();
                                if (v0 == var12_2) {
                                    return var12_2;
                                }
                                ** GOTO lbl18
                            }
                            case 1: {
                                ResultKt.throwOnFailure((Object)$result);
                                v0 = $result;
lbl18:
                                // 2 sources

                                if (!((signedHeaders = (Map)v0).isEmpty() == false)) {
                                    KawaiiApiService.access$getCatalogSecurity$p(this.this$0);
                                }
                                var2_3 = KawaiiApiService.access$getClient$p(this.this$0);
                                var3_4 = this.$catalogBaseUrl + "/sync";
                                var4_5 = this.$body;
                                $this$post$iv$iv = $this$post$iv;
                                builder$iv$iv = new HttpRequestBuilder();
                                builder$iv$iv.setMethod(HttpMethod.Post);
                                $this$post_u24lambda_u240$iv = builder$iv$iv;
                                HttpRequestKt.url((HttpRequestBuilder)$this$post_u24lambda_u240$iv, (String)urlString$iv);
                                $this$invokeSuspend_u24lambda_u241 = $this$post_u24lambda_u240$iv;
                                HttpMessagePropertiesKt.contentType((HttpMessageBuilder)((HttpMessageBuilder)$this$invokeSuspend_u24lambda_u241), (ContentType)ContentType.Application.INSTANCE.getJson());
                                var8_9 = signedHeaders;
                                for (Map.Entry v1 : var8_9.entrySet()) {
                                    var9_10 = v1;
                                    var9_10 = v1;
                                    name = (String)v1.getKey();
                                    value = (String)var9_10.getValue();
                                    UtilsKt.header((HttpMessageBuilder)((HttpMessageBuilder)$this$invokeSuspend_u24lambda_u241), (String)name, (Object)value);
                                }
                                var8_9 = $this$invokeSuspend_u24lambda_u241;
                                body$iv = var4_5;
                                var9_10 = body$iv;
                                if (body$iv == null) {
                                    $this$setBody$iv.setBody((Object)NullBody.INSTANCE);
                                    var9_10 = $this$setBody$iv;
                                    var11_12 = Reflection.getOrCreateKotlinClass(String.class);
                                    try {
                                        body$iv = Reflection.typeOf(String.class);
                                    }
                                    catch (Throwable v2) {
                                        body$iv = null;
                                    }
                                    $this$invokeSuspend_u24lambda_u241 = var11_12;
                                    var9_10.setBodyType(new TypeInfo((KClass)$this$invokeSuspend_u24lambda_u241, false, (KType)body$iv));
                                } else {
                                    $this$setBody$iv.setBody((Object)body$iv);
                                    var8_9 = $this$setBody$iv;
                                    var11_12 = Reflection.getOrCreateKotlinClass(String.class);
                                    try {
                                        body$iv = Reflection.typeOf(String.class);
                                    }
                                    catch (Throwable v3) {
                                        body$iv = null;
                                    }
                                    $this$invokeSuspend_u24lambda_u241 = var11_12;
                                    var8_9.setBodyType(new TypeInfo((KClass)$this$invokeSuspend_u24lambda_u241, false, (KType)body$iv));
                                }
                                builder$iv$iv.setMethod(HttpMethod.Post);
                                body$iv = $this$post$iv$iv;
                                builder$iv$iv$iv = builder$iv$iv;
                                this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                this.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_3);
                                this.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_4);
                                this.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$post$iv$iv);
                                this.L$4 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv);
                                this.L$5 = SpillingKt.nullOutSpilledVariable((Object)$this$request$iv$iv$iv);
                                this.L$6 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv);
                                this.label = 2;
                                v4 = new HttpStatement(builder$iv$iv$iv, (HttpClient)$this$request$iv$iv$iv).execute((Continuation)this);
                                if (v4 == var12_2) {
                                    return var12_2;
                                }
                                ** GOTO lbl96
                            }
                            case 2: {
                                (HttpRequestBuilder)this.L$6;
                                (HttpClient)this.L$5;
                                (HttpRequestBuilder)this.L$4;
                                (HttpClient)this.L$3;
                                (String)this.L$2;
                                (HttpClient)this.L$1;
                                (Map)this.L$0;
                                ResultKt.throwOnFailure((Object)var1_1);
                                v4 = var1_1;
lbl96:
                                // 2 sources

                                return v4;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Continuation<?> $completion) {
                        void var1_1;
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(Continuation<? super HttpResponse> p1) {
                        void var1_1;
                        return (this.create((Continuation)var1_1)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation<? super SyncResponseDto>)$continuation);
                if (v1 == var13_10) {
                    return var13_10;
                }
                ** GOTO lbl86
            }
            case 2: {
                $continuation.I$2;
                $continuation.I$1;
                $continuation.I$0;
                (String)$continuation.L$5;
                (String)$continuation.L$4;
                (String)$continuation.L$3;
                (String)$continuation.L$2;
                (String)$continuation.L$1;
                (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var8_9);
                v1 = var8_9;
lbl86:
                // 2 sources

                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private static /* synthetic */ Object sync$default$2c027f0b(KawaiiApiService kawaiiApiService, int n, String string2, String string3, int n2, int n3, String string4, Continuation continuation, int n4) {
        if ((n4 & 8) != 0) {
            n2 = 0;
        }
        if ((n4 & 0x10) != 0) {
            n3 = 0;
        }
        if ((n4 & 0x20) != 0) {
            string4 = null;
        }
        return kawaiiApiService.sync(n, string2, string3, n2, n3, string4, (Continuation<? super SyncResponseDto>)continuation);
    }

    public static Object bulkSync$76975761() {
        throw new IllegalStateException("La exportaci\u00f3n completa solo existe en el publicador Debug".toString());
    }

    private static /* synthetic */ Object bulkSync$default$2709be60(KawaiiApiService kawaiiApiService, String string2, int n, int n2, Continuation continuation, int n3) {
        return KawaiiApiService.bulkSync$76975761();
    }

    /*
     * Unable to fully structure code
     */
    private final Object verifiedCatalogBody(Function1<? super Continuation<? super HttpResponse>, ? extends Object> request, Continuation<? super SyncResponseDto> $completion) {
        if (!($completion instanceof verifiedCatalogBody.1)) ** GOTO lbl-1000
        var6_5 = $completion;
        if ((var6_5.label & -2147483648) != 0) {
            var6_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Function1 L$0$5f790d9c;
                HttpResponse L$1$5f790d9c;
                int I$0;
                int I$1;
                int I$2;
                /* synthetic */ Object result;
                private /* synthetic */ KawaiiApiService this$0;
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
                    return KawaiiApiService.access$verifiedCatalogBody(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var7_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $completion = 2;
                var3_8 = 0;
                attempt = 0;
                $continuation.L$0$5f790d9c = request;
                $continuation.L$1$5f790d9c = null;
                $continuation.I$0 = 2;
                $continuation.I$1 = 0;
                $continuation.I$2 = 0;
                $continuation.label = 1;
                v0 = request.invoke((Object)$continuation);
                if (v0 == var7_7) {
                    return var7_7;
                }
                ** GOTO lbl32
            }
            case 1: {
                attempt = $continuation.I$2;
                var3_8 = $continuation.I$1;
                $completion = $continuation.I$0;
                request = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl32:
                // 2 sources

                response = (HttpResponse)v0;
                $continuation.L$0$5f790d9c = request;
                $continuation.L$1$5f790d9c = response;
                $continuation.I$0 = $completion;
                $continuation.I$1 = var3_8;
                $continuation.I$2 = attempt;
                $continuation.label = 2;
                v1 = HttpResponseKt.bodyAsText$default((HttpResponse)response, null, (Continuation)$continuation, (int)1, null);
                if (v1 == var7_7) {
                    return var7_7;
                }
                ** GOTO lbl59
            }
            case 2: {
                $continuation.I$2;
                $continuation.I$1;
                var3_9 = false;
                $continuation.I$0;
                $completion = 0;
                $continuation.L$1$5f790d9c;
                $continuation.L$0$5f790d9c;
                request = null;
                ResultKt.throwOnFailure((Object)var5_6);
                v1 = var5_6;
lbl59:
                // 2 sources

                raw = (String)v1;
                $completion = KawaiiApiService.lenientJson;
                v2 = var2_4;
                v2.getSerializersModule();
                return v2.decodeFromString((DeserializationStrategy)SyncResponseDto.Companion.serializer(), (String)var1_1);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    public final Object setViewsAnime(int animeId, int episodeId, Continuation<? super Unit> $completion) {
        if (!($completion instanceof setViewsAnime.1)) ** GOTO lbl-1000
        var9_4 = $completion;
        if ((var9_4.label & -2147483648) != 0) {
            var9_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                int I$1;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                /* synthetic */ Object result;
                private /* synthetic */ KawaiiApiService this$0;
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
                    return this.this$0.setViewsAnime(0, 0, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $result = this.client;
                urlString$iv = "https://apiv2.kawaiianimes.app/api/episodes/" + episodeId + "/views";
                $this$post$iv$iv = $this$post_u24default$iv;
                builder$iv$iv = new HttpRequestBuilder();
                builder$iv$iv.setMethod(HttpMethod.Post);
                var7_9 = builder$iv$iv;
                HttpRequestKt.url((HttpRequestBuilder)var7_9, (String)urlString$iv);
                builder$iv$iv.setMethod(HttpMethod.Post);
                var7_9 = $this$post$iv$iv;
                builder$iv$iv$iv = builder$iv$iv;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var3_3);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)urlString$iv);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)$this$post$iv$iv);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)$this$request$iv$iv$iv);
                $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv);
                $continuation.I$0 = var1_1;
                $continuation.I$1 = var2_2;
                $continuation.label = 1;
                if (new HttpStatement(builder$iv$iv$iv, (HttpClient)$this$request$iv$iv$iv).execute((Continuation)$continuation) == var10_5) {
                    return var10_5;
                }
                ** GOTO lbl52
            }
            case 1: {
                $continuation.I$1;
                $continuation.I$0;
                (HttpRequestBuilder)$continuation.L$5;
                (HttpClient)$continuation.L$4;
                (HttpRequestBuilder)$continuation.L$3;
                (HttpClient)$continuation.L$2;
                (String)$continuation.L$1;
                (HttpClient)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var3_3);
lbl52:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object login(String email, String password, List<String> replaceDevices, Continuation<? super AuthResponseDto> $completion) {
        if (!($completion instanceof login.1)) ** GOTO lbl-1000
        var18_5 = $completion;
        if ((var18_5.label & -2147483648) != 0) {
            var18_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                Object L$7;
                Object L$8;
                Object L$9;
                KawaiiApiService L$10$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ KawaiiApiService this$0;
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
                    return this.this$0.login(null, null, null, (Continuation<? super AuthResponseDto>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var19_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = email;
                $continuation.L$1 = password;
                $continuation.L$2 = replaceDevices;
                $continuation.label = 1;
                v0 = this.catalogSecurity.clientDevice("https://apiv2.kawaiianimes.app/api", (Continuation<? super ClientDeviceIdentity>)$continuation);
                if (v0 == var19_7) {
                    return var19_7;
                }
                ** GOTO lbl26
            }
            case 1: {
                replaceDevices = (List)$continuation.L$2;
                password = (String)$continuation.L$1;
                email = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                device = (ClientDeviceIdentity)v0;
                v1 = this;
                $result = v1.client;
                var6_8 = "https://apiv2.kawaiianimes.app/api/auth/login";
                var17_9 = v1;
                $this$post$iv$iv = $this$post$iv;
                builder$iv$iv = new HttpRequestBuilder();
                builder$iv$iv.setMethod(HttpMethod.Post);
                $this$post_u24lambda_u240$iv = builder$iv$iv;
                HttpRequestKt.url((HttpRequestBuilder)$this$post_u24lambda_u240$iv, (String)urlString$iv);
                $this$login_u24lambda_u240 = $this$post_u24lambda_u240$iv;
                HttpMessagePropertiesKt.contentType((HttpMessageBuilder)((HttpMessageBuilder)$this$login_u24lambda_u240), (ContentType)ContentType.Application.INSTANCE.getJson());
                $this$login_u24lambda_u240_u240 /* !! */  = builder$iv = new JsonObjectBuilder();
                JsonElementBuildersKt.put((JsonObjectBuilder)builder$iv, (String)"email", (String)email);
                JsonElementBuildersKt.put((JsonObjectBuilder)$this$login_u24lambda_u240_u240 /* !! */ , (String)"password", (String)password);
                JsonElementBuildersKt.put((JsonObjectBuilder)$this$login_u24lambda_u240_u240 /* !! */ , (String)"device_id", (String)device.getId());
                JsonElementBuildersKt.put((JsonObjectBuilder)$this$login_u24lambda_u240_u240 /* !! */ , (String)"device_name", (String)device.getName());
                JsonElementBuildersKt.put((JsonObjectBuilder)$this$login_u24lambda_u240_u240 /* !! */ , (String)"platform", (String)device.getPlatform());
                if (((Collection)replaceDevices).isEmpty() == false) {
                    v2 = $this$login_u24lambda_u240_u240 /* !! */ ;
                    $this$login_u24lambda_u240_u240 /* !! */  = replaceDevices;
                    var12_15 = "replace_devices";
                    var13_16 = v2;
                    var14_17 = $this$map$iv;
                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    for (E item$iv$iv : $this$mapTo$iv$iv) {
                        item$iv$iv /* !! */  = (String)item$iv$iv /* !! */ ;
                        var16_19 = destination$iv$iv;
                        var16_19.add(JsonElementKt.JsonPrimitive((String)p0));
                    }
                    var16_19 = (List)destination$iv$iv;
                    var11_14 /* !! */  = var16_19;
                    var13_16.put(var12_15, (JsonElement)new JsonArray((List)var11_14 /* !! */ ));
                }
                var11_14 /* !! */  = body$iv = builder$iv.build();
                if (body$iv == null) {
                    $this$setBody$iv.setBody((Object)NullBody.INSTANCE);
                    body$iv = Reflection.getOrCreateKotlinClass(JsonObject.class);
                    try {
                        var13_16 = Reflection.typeOf(JsonObject.class);
                    }
                    catch (Throwable v3) {
                        var13_16 = null;
                    }
                    var14_17 = var13_16;
                    var11_14 /* !! */  = var14_17;
                    var14_17 = body$iv;
                    $this$setBody$iv.setBodyType(new TypeInfo((KClass)var14_17, false, (KType)var11_14 /* !! */ ));
                } else {
                    $this$setBody$iv.setBody((Object)body$iv);
                    var15_18 = $this$setBody$iv;
                    body$iv = Reflection.getOrCreateKotlinClass(JsonObject.class);
                    try {
                        var13_16 = Reflection.typeOf(JsonObject.class);
                    }
                    catch (Throwable v4) {
                        var13_16 = null;
                    }
                    var14_17 = var13_16;
                    var11_14 /* !! */  = var14_17;
                    var14_17 = body$iv;
                    var15_18.setBodyType(new TypeInfo((KClass)var14_17, false, (KType)var11_14 /* !! */ ));
                }
                builder$iv$iv.setMethod(HttpMethod.Post);
                $this$setBody$iv = $this$post$iv$iv;
                builder$iv$iv$iv = builder$iv$iv;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)email);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)password);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)replaceDevices);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)device);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)$this$post$iv);
                $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)urlString$iv);
                $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)$this$post$iv$iv);
                $continuation.L$7 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv);
                $continuation.L$8 = SpillingKt.nullOutSpilledVariable((Object)$this$request$iv$iv$iv);
                $continuation.L$9 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv);
                $continuation.L$10$5f790d9c = var17_9;
                $continuation.label = 2;
                v5 = new HttpStatement(builder$iv$iv$iv, (HttpClient)$this$request$iv$iv$iv).execute((Continuation)$continuation);
                if (v5 == var19_7) {
                    return var19_7;
                }
                ** GOTO lbl131
            }
            case 2: {
                var17_9 = $continuation.L$10$5f790d9c;
                (HttpRequestBuilder)$continuation.L$9;
                (HttpClient)$continuation.L$8;
                (HttpRequestBuilder)$continuation.L$7;
                (HttpClient)$continuation.L$6;
                (String)$continuation.L$5;
                (HttpClient)$continuation.L$4;
                device = (ClientDeviceIdentity)$continuation.L$3;
                replaceDevices = (List)$continuation.L$2;
                password = (String)$continuation.L$1;
                email = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var5_6);
                v5 = var5_6;
lbl131:
                // 2 sources

                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)email);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_3);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)device);
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.L$8 = null;
                $continuation.L$9 = null;
                $continuation.L$10$5f790d9c = null;
                $continuation.label = 3;
                v6 = var17_9.decodeDocument((HttpResponse)v5, (KSerializer<T>)ApiSessionResource.Companion.serializer(), (Continuation<? super ApiDocument<T>>)$continuation);
                if (v6 == var19_7) {
                    return var19_7;
                }
                ** GOTO lbl158
            }
            case 3: {
                (ClientDeviceIdentity)$continuation.L$3;
                (List)$continuation.L$2;
                (String)$continuation.L$1;
                (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var5_6);
                v6 = var5_6;
lbl158:
                // 2 sources

                response = (ApiDocument)v6;
                return this.toLegacy(((ApiSessionResource)var1_1.getData()).getAttributes());
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private static /* synthetic */ Object login$default$19f6e585(KawaiiApiService kawaiiApiService, String string2, String string3, List list, Continuation continuation, int n) {
        if ((n & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        return kawaiiApiService.login(string2, string3, list, (Continuation<? super AuthResponseDto>)continuation);
    }

    /*
     * Unable to fully structure code
     */
    public final Object register(String name, String email, String password, Continuation<? super AuthResponseDto> $completion) {
        if (!($completion instanceof register.1)) ** GOTO lbl-1000
        var13_5 = $completion;
        if ((var13_5.label & -2147483648) != 0) {
            var13_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                Object L$7;
                Object L$8;
                Object L$9;
                KawaiiApiService L$10$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ KawaiiApiService this$0;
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
                    return this.this$0.register(null, null, null, (Continuation<? super AuthResponseDto>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var14_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = name;
                $continuation.L$1 = email;
                $continuation.L$2 = password;
                $continuation.label = 1;
                v0 = this.catalogSecurity.clientDevice("https://apiv2.kawaiianimes.app/api", (Continuation<? super ClientDeviceIdentity>)$continuation);
                if (v0 == var14_7) {
                    return var14_7;
                }
                ** GOTO lbl26
            }
            case 1: {
                password = (String)$continuation.L$2;
                email = (String)$continuation.L$1;
                name = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                device = (ClientDeviceIdentity)v0;
                v1 = this;
                $result = v1.client;
                var6_8 = "https://apiv2.kawaiianimes.app/api/auth/register";
                var12_9 = v1;
                $this$post$iv$iv = $this$post$iv;
                builder$iv$iv = new HttpRequestBuilder();
                builder$iv$iv.setMethod(HttpMethod.Post);
                $this$post_u24lambda_u240$iv = builder$iv$iv;
                HttpRequestKt.url((HttpRequestBuilder)$this$post_u24lambda_u240$iv, (String)urlString$iv);
                $this$register_u24lambda_u240 = $this$post_u24lambda_u240$iv;
                HttpMessagePropertiesKt.contentType((HttpMessageBuilder)((HttpMessageBuilder)$this$register_u24lambda_u240), (ContentType)ContentType.Application.INSTANCE.getJson());
                v2 = new Pair[7];
                var10_13 = v2;
                v2[0] = TuplesKt.to((Object)"name", (Object)name);
                var10_13[1] = TuplesKt.to((Object)"email", (Object)email);
                var10_13[2] = TuplesKt.to((Object)"password", (Object)password);
                var10_13[3] = TuplesKt.to((Object)"password_confirmation", (Object)password);
                var10_13[4] = TuplesKt.to((Object)"device_id", (Object)device.getId());
                var10_13[5] = TuplesKt.to((Object)"device_name", (Object)device.getName());
                var10_13[6] = TuplesKt.to((Object)"platform", (Object)device.getPlatform());
                var11_14 = body$iv = MapsKt.mapOf((Pair[])var10_13);
                if (body$iv == null) {
                    $this$setBody$iv.setBody((Object)NullBody.INSTANCE);
                    body$iv = Reflection.getOrCreateKotlinClass(Map.class);
                    try {
                        var11_14 = Reflection.typeOf(Map.class, (KTypeProjection)KTypeProjection.invariant((KType)Reflection.typeOf(String.class)), (KTypeProjection)KTypeProjection.invariant((KType)Reflection.typeOf(String.class)));
                    }
                    catch (Throwable v3) {
                        var11_14 = null;
                    }
                    v4 = body$iv;
                    body$iv = var11_14;
                    var11_14 = v4;
                    $this$setBody$iv.setBodyType(new TypeInfo((KClass)var11_14, false, (KType)body$iv));
                } else if (var11_14 instanceof OutgoingContent) {
                    $this$setBody$iv.setBody((Object)body$iv);
                    $this$setBody$iv.setBodyType(null);
                } else {
                    $this$setBody$iv.setBody((Object)body$iv);
                    body$iv = Reflection.getOrCreateKotlinClass(Map.class);
                    try {
                        var11_14 = Reflection.typeOf(Map.class, (KTypeProjection)KTypeProjection.invariant((KType)Reflection.typeOf(String.class)), (KTypeProjection)KTypeProjection.invariant((KType)Reflection.typeOf(String.class)));
                    }
                    catch (Throwable v5) {
                        var11_14 = null;
                    }
                    v6 = body$iv;
                    body$iv = var11_14;
                    var11_14 = v6;
                    $this$setBody$iv.setBodyType(new TypeInfo((KClass)var11_14, false, (KType)body$iv));
                }
                builder$iv$iv.setMethod(HttpMethod.Post);
                $this$setBody$iv = $this$post$iv$iv;
                builder$iv$iv$iv = builder$iv$iv;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)name);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)email);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)password);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)device);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)$this$post$iv);
                $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)urlString$iv);
                $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)$this$post$iv$iv);
                $continuation.L$7 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv);
                $continuation.L$8 = SpillingKt.nullOutSpilledVariable((Object)$this$request$iv$iv$iv);
                $continuation.L$9 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv);
                $continuation.L$10$5f790d9c = var12_9;
                $continuation.label = 2;
                v7 = new HttpStatement(builder$iv$iv$iv, (HttpClient)$this$request$iv$iv$iv).execute((Continuation)$continuation);
                if (v7 == var14_7) {
                    return var14_7;
                }
                ** GOTO lbl115
            }
            case 2: {
                var12_9 = $continuation.L$10$5f790d9c;
                (HttpRequestBuilder)$continuation.L$9;
                (HttpClient)$continuation.L$8;
                (HttpRequestBuilder)$continuation.L$7;
                (HttpClient)$continuation.L$6;
                (String)$continuation.L$5;
                (HttpClient)$continuation.L$4;
                device = (ClientDeviceIdentity)$continuation.L$3;
                password = (String)$continuation.L$2;
                email = (String)$continuation.L$1;
                name = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var5_6);
                v7 = var5_6;
lbl115:
                // 2 sources

                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)name);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_3);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)device);
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.L$8 = null;
                $continuation.L$9 = null;
                $continuation.L$10$5f790d9c = null;
                $continuation.label = 3;
                v8 = var12_9.decodeDocument((HttpResponse)v7, (KSerializer<T>)ApiSessionResource.Companion.serializer(), (Continuation<? super ApiDocument<T>>)$continuation);
                if (v8 == var14_7) {
                    return var14_7;
                }
                ** GOTO lbl142
            }
            case 3: {
                (ClientDeviceIdentity)$continuation.L$3;
                (String)$continuation.L$2;
                (String)$continuation.L$1;
                (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var5_6);
                v8 = var5_6;
lbl142:
                // 2 sources

                response = (ApiDocument)v8;
                return this.toLegacy(((ApiSessionResource)var1_1.getData()).getAttributes());
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    public final Object requestPasswordCode(String email, Continuation<? super Unit> $completion) {
        if (!($completion instanceof requestPasswordCode.1)) ** GOTO lbl-1000
        var9_3 = $completion;
        if ((var9_3.label & -2147483648) != 0) {
            var9_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                /* synthetic */ Object result;
                private /* synthetic */ KawaiiApiService this$0;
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
                    return this.this$0.requestPasswordCode(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $result = this.client;
                urlString$iv = "https://apiv2.kawaiianimes.app/api/auth/password-resets";
                $this$post$iv$iv = $this$post$iv;
                builder$iv$iv = new HttpRequestBuilder();
                builder$iv$iv.setMethod(HttpMethod.Post);
                $this$post_u24lambda_u240$iv = builder$iv$iv;
                HttpRequestKt.url((HttpRequestBuilder)$this$post_u24lambda_u240$iv, (String)urlString$iv);
                $this$requestPasswordCode_u24lambda_u240 = $this$post_u24lambda_u240$iv;
                HttpMessagePropertiesKt.contentType((HttpMessageBuilder)((HttpMessageBuilder)$this$requestPasswordCode_u24lambda_u240), (ContentType)ContentType.Application.INSTANCE.getJson());
                var8_10 = body$iv = MapsKt.mapOf((Pair)TuplesKt.to((Object)"email", (Object)email));
                if (body$iv == null) {
                    $this$setBody$iv.setBody((Object)NullBody.INSTANCE);
                    body$iv = Reflection.getOrCreateKotlinClass(Map.class);
                    try {
                        var8_10 = Reflection.typeOf(Map.class, (KTypeProjection)KTypeProjection.invariant((KType)Reflection.typeOf(String.class)), (KTypeProjection)KTypeProjection.invariant((KType)Reflection.typeOf(String.class)));
                    }
                    catch (Throwable v0) {
                        var8_10 = null;
                    }
                    v1 = body$iv;
                    body$iv = var8_10;
                    var8_10 = v1;
                    $this$setBody$iv.setBodyType(new TypeInfo((KClass)var8_10, false, (KType)body$iv));
                } else if (var8_10 instanceof OutgoingContent) {
                    $this$setBody$iv.setBody((Object)body$iv);
                    $this$setBody$iv.setBodyType(null);
                } else {
                    $this$setBody$iv.setBody((Object)body$iv);
                    body$iv = Reflection.getOrCreateKotlinClass(Map.class);
                    try {
                        var8_10 = Reflection.typeOf(Map.class, (KTypeProjection)KTypeProjection.invariant((KType)Reflection.typeOf(String.class)), (KTypeProjection)KTypeProjection.invariant((KType)Reflection.typeOf(String.class)));
                    }
                    catch (Throwable v2) {
                        var8_10 = null;
                    }
                    v3 = body$iv;
                    body$iv = var8_10;
                    var8_10 = v3;
                    $this$setBody$iv.setBodyType(new TypeInfo((KClass)var8_10, false, (KType)body$iv));
                }
                builder$iv$iv.setMethod(HttpMethod.Post);
                $this$setBody$iv = $this$post$iv$iv;
                builder$iv$iv$iv = builder$iv$iv;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_5);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$post$iv$iv);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv);
                $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)$this$request$iv$iv$iv);
                $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv);
                $continuation.label = 1;
                if (new HttpStatement(builder$iv$iv$iv, (HttpClient)$this$request$iv$iv$iv).execute((Continuation)$continuation) == var10_4) {
                    return var10_4;
                }
                ** GOTO lbl80
            }
            case 1: {
                (HttpRequestBuilder)$continuation.L$6;
                (HttpClient)$continuation.L$5;
                (HttpRequestBuilder)$continuation.L$4;
                (HttpClient)$continuation.L$3;
                (String)$continuation.L$2;
                (HttpClient)$continuation.L$1;
                (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var2_2);
lbl80:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    public final Object restorePassword(String email, String code, String newPassword, Continuation<? super Unit> $completion) {
        if (!($completion instanceof restorePassword.1)) ** GOTO lbl-1000
        var11_5 = $completion;
        if ((var11_5.label & -2147483648) != 0) {
            var11_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                Object L$7;
                Object L$8;
                /* synthetic */ Object result;
                private /* synthetic */ KawaiiApiService this$0;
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
                    return this.this$0.restorePassword(null, null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var12_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $result = this.client;
                urlString$iv = "https://apiv2.kawaiianimes.app/api/auth/password-resets";
                $this$put$iv$iv = $this$put$iv;
                builder$iv$iv = new HttpRequestBuilder();
                builder$iv$iv.setMethod(HttpMethod.Put);
                $this$put_u24lambda_u240$iv = builder$iv$iv;
                HttpRequestKt.url((HttpRequestBuilder)$this$put_u24lambda_u240$iv, (String)urlString$iv);
                $this$restorePassword_u24lambda_u240 = $this$put_u24lambda_u240$iv;
                HttpMessagePropertiesKt.contentType((HttpMessageBuilder)((HttpMessageBuilder)$this$restorePassword_u24lambda_u240), (ContentType)ContentType.Application.INSTANCE.getJson());
                v0 = new Pair[4];
                var9_11 = v0;
                v0[0] = TuplesKt.to((Object)"email", (Object)email);
                var9_11[1] = TuplesKt.to((Object)"code", (Object)code);
                var9_11[2] = TuplesKt.to((Object)"password", (Object)newPassword);
                var9_11[3] = TuplesKt.to((Object)"password_confirmation", (Object)newPassword);
                var10_12 = body$iv = MapsKt.mapOf((Pair[])var9_11);
                if (body$iv == null) {
                    $this$setBody$iv.setBody((Object)NullBody.INSTANCE);
                    body$iv = Reflection.getOrCreateKotlinClass(Map.class);
                    try {
                        var10_12 = Reflection.typeOf(Map.class, (KTypeProjection)KTypeProjection.invariant((KType)Reflection.typeOf(String.class)), (KTypeProjection)KTypeProjection.invariant((KType)Reflection.typeOf(String.class)));
                    }
                    catch (Throwable v1) {
                        var10_12 = null;
                    }
                    v2 = body$iv;
                    body$iv = var10_12;
                    var10_12 = v2;
                    $this$setBody$iv.setBodyType(new TypeInfo((KClass)var10_12, false, (KType)body$iv));
                } else if (var10_12 instanceof OutgoingContent) {
                    $this$setBody$iv.setBody((Object)body$iv);
                    $this$setBody$iv.setBodyType(null);
                } else {
                    $this$setBody$iv.setBody((Object)body$iv);
                    body$iv = Reflection.getOrCreateKotlinClass(Map.class);
                    try {
                        var10_12 = Reflection.typeOf(Map.class, (KTypeProjection)KTypeProjection.invariant((KType)Reflection.typeOf(String.class)), (KTypeProjection)KTypeProjection.invariant((KType)Reflection.typeOf(String.class)));
                    }
                    catch (Throwable v3) {
                        var10_12 = null;
                    }
                    v4 = body$iv;
                    body$iv = var10_12;
                    var10_12 = v4;
                    $this$setBody$iv.setBodyType(new TypeInfo((KClass)var10_12, false, (KType)body$iv));
                }
                builder$iv$iv.setMethod(HttpMethod.Put);
                $this$setBody$iv = $this$put$iv$iv;
                builder$iv$iv$iv = builder$iv$iv;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_3);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$put$iv);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)urlString$iv);
                $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)$this$put$iv$iv);
                $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv);
                $continuation.L$7 = SpillingKt.nullOutSpilledVariable((Object)$this$request$iv$iv$iv);
                $continuation.L$8 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv);
                $continuation.label = 1;
                if (new HttpStatement(builder$iv$iv$iv, (HttpClient)$this$request$iv$iv$iv).execute((Continuation)$continuation) == var12_6) {
                    return var12_6;
                }
                ** GOTO lbl92
            }
            case 1: {
                (HttpRequestBuilder)$continuation.L$8;
                (HttpClient)$continuation.L$7;
                (HttpRequestBuilder)$continuation.L$6;
                (HttpClient)$continuation.L$5;
                (String)$continuation.L$4;
                (HttpClient)$continuation.L$3;
                (String)$continuation.L$2;
                (String)$continuation.L$1;
                (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var4_4);
lbl92:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    public final Object logout(String token, Continuation<? super Unit> $completion) {
        if (!($completion instanceof logout.1)) ** GOTO lbl-1000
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
                Object L$5;
                Object L$6;
                /* synthetic */ Object result;
                private /* synthetic */ KawaiiApiService this$0;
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
                    return this.this$0.logout(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $result = this.client;
                urlString$iv = "https://apiv2.kawaiianimes.app/api/me/session";
                $this$delete$iv$iv = $this$delete$iv;
                builder$iv$iv = new HttpRequestBuilder();
                builder$iv$iv.setMethod(HttpMethod.Delete);
                $this$delete_u24lambda_u240$iv = builder$iv$iv;
                HttpRequestKt.url((HttpRequestBuilder)$this$delete_u24lambda_u240$iv, (String)urlString$iv);
                UtilsKt.header((HttpMessageBuilder)((HttpMessageBuilder)$this$delete_u24lambda_u240$iv), (String)"Authorization", (Object)("Bearer " + token));
                builder$iv$iv.setMethod(HttpMethod.Delete);
                $this$delete_u24lambda_u240$iv = $this$delete$iv$iv;
                builder$iv$iv$iv = builder$iv$iv;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_5);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$delete$iv$iv);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv);
                $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)$this$request$iv$iv$iv);
                $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv);
                $continuation.label = 1;
                if (new HttpStatement(builder$iv$iv$iv, (HttpClient)$this$request$iv$iv$iv).execute((Continuation)$continuation) == var9_4) {
                    return var9_4;
                }
                ** GOTO lbl50
            }
            case 1: {
                (HttpRequestBuilder)$continuation.L$6;
                (HttpClient)$continuation.L$5;
                (HttpRequestBuilder)$continuation.L$4;
                (HttpClient)$continuation.L$3;
                (String)$continuation.L$2;
                (HttpClient)$continuation.L$1;
                (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var2_2);
lbl50:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object getUserData(String token, Continuation<? super UserDto> $completion) {
        if (!($completion instanceof getUserData.1)) ** GOTO lbl-1000
        var9_3 = $completion;
        if ((var9_3.label & -2147483648) != 0) {
            var9_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                Object L$7;
                /* synthetic */ Object result;
                private /* synthetic */ KawaiiApiService this$0;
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
                    return this.this$0.getUserData(null, (Continuation<? super UserDto>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var12_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $result = this.client;
                urlString$iv = "https://apiv2.kawaiianimes.app/api/me";
                $this$get$iv$iv = $this$get$iv;
                $completion = $this$get$iv$iv;
                $this$get_u24lambda_u240$iv = var6_8 /* !! */  = new HttpRequestBuilder();
                HttpRequestKt.url((HttpRequestBuilder)var6_8 /* !! */ , (String)urlString$iv);
                var11_11 = $this$get_u24lambda_u240$iv;
                UtilsKt.header((HttpMessageBuilder)((HttpMessageBuilder)var11_11), (String)"Authorization", (Object)("Bearer " + token));
                builder$iv$iv$iv.setMethod(HttpMethod.Get);
                $this$get_u24lambda_u240$iv = $this$get$iv$iv$iv;
                builder$iv$iv$iv$iv = builder$iv$iv$iv;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)token);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)$this$get$iv);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)urlString$iv);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$get$iv$iv);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)$this$get$iv$iv$iv);
                $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv);
                $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)$this$request$iv$iv$iv$iv);
                $continuation.L$7 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv$iv);
                $continuation.label = 1;
                v0 = new HttpStatement((HttpRequestBuilder)builder$iv$iv$iv$iv, (HttpClient)$this$request$iv$iv$iv$iv).execute((Continuation)$continuation);
                if (v0 == var12_5) {
                    return var12_5;
                }
                ** GOTO lbl54
            }
            case 1: {
                (HttpRequestBuilder)$continuation.L$7;
                (HttpClient)$continuation.L$6;
                (HttpRequestBuilder)$continuation.L$5;
                (HttpClient)$continuation.L$4;
                (HttpClient)$continuation.L$3;
                (String)$continuation.L$2;
                (HttpClient)$continuation.L$1;
                token = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$this$get$iv);
                v0 = $this$get$iv;
lbl54:
                // 2 sources

                response = (HttpResponse)v0;
                urlString$iv = response;
                var7_9 = this;
                $this$get$iv$iv = $this$body$iv.getCall();
                var6_8 /* !! */  = Reflection.getOrCreateKotlinClass(ApiUserDto.class);
                try {
                    var10_13 = Reflection.typeOf(ApiUserDto.class);
                }
                catch (Throwable v1) {
                    var10_13 = null;
                }
                $this$get$iv = var10_13;
                var8_12 /* !! */  = var6_8 /* !! */ ;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = response;
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)$this$body$iv);
                $continuation.L$3 = var7_9;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.label = 2;
                v2 = $this$get$iv$iv.bodyNullable(new TypeInfo((KClass)var8_12 /* !! */ , false, $this$get$iv), (Continuation)$continuation);
                if (v2 == var12_5) {
                    return var12_5;
                }
                ** GOTO lbl89
            }
            case 2: {
                (KawaiiApiService)$continuation.L$3;
                (HttpResponse)$continuation.L$2;
                response = (HttpResponse)$continuation.L$1;
                (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$this$get$iv);
                v2 = $this$get$iv;
lbl89:
                // 2 sources

                if (v2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.darkdeveloper.kawaiianimes.data.remote.dto.ApiUserDto");
                }
                user = KawaiiApiService.toLegacy((ApiUserDto)v2);
                v3 = var2_2.getHeaders().get("Date");
                if (v3 != null) {
                    date = v3;
                    var2_2 = this;
                    try {
                        var6_8 /* !! */  = Result.constructor-impl((Object)Boxing.boxLong((long)(DateUtilsKt.fromHttpToGmtDate((String)date).getTimestamp() / 1000L)));
                    }
                    catch (Throwable var7_10) {
                        var6_8 /* !! */  = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var7_10));
                    }
                    var2_2 = var6_8 /* !! */ ;
                    v4 = (Long)(Result.isFailure-impl((Object)var2_2) != false ? null : var2_2);
                    if (v4 != null) {
                        it = ((Number)v4).longValue();
                        this.premiumTime.acceptServerTime$KawaiiAnimesKMP_composeApp(it);
                    }
                }
                return var3_4;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    public final Object renewPremiumEntitlement(String token, Continuation<? super PremiumEntitlementResponseDto> $completion) {
        if (!($completion instanceof renewPremiumEntitlement.1)) ** GOTO lbl-1000
        var11_3 = $completion;
        if ((var11_3.label & -2147483648) != 0) {
            var11_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                KawaiiApiService L$7$5f790d9c;
                long J$0;
                /* synthetic */ Object result;
                private /* synthetic */ KawaiiApiService this$0;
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
                    return this.this$0.renewPremiumEntitlement(null, (Continuation<? super PremiumEntitlementResponseDto>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var12_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                started = ElapsedTime_desktopKt.elapsedRealtimeMillis();
                v0 = this;
                $result = v0.client;
                var5_6 = "https://apiv2.kawaiianimes.app/api/me/premium/license";
                var10_7 = v0;
                $this$post$iv$iv = $this$post$iv;
                builder$iv$iv = new HttpRequestBuilder();
                builder$iv$iv.setMethod(HttpMethod.Post);
                $this$post_u24lambda_u240$iv = builder$iv$iv;
                HttpRequestKt.url((HttpRequestBuilder)$this$post_u24lambda_u240$iv, (String)urlString$iv);
                UtilsKt.header((HttpMessageBuilder)((HttpMessageBuilder)$this$post_u24lambda_u240$iv), (String)"Authorization", (Object)("Bearer " + token));
                builder$iv$iv.setMethod(HttpMethod.Post);
                $this$post_u24lambda_u240$iv = $this$post$iv$iv;
                builder$iv$iv$iv = builder$iv$iv;
                $continuation.L$0 = token;
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)$this$post$iv);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)urlString$iv);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$post$iv$iv);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv);
                $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)$this$request$iv$iv$iv);
                $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv);
                $continuation.L$7$5f790d9c = var10_7;
                $continuation.J$0 = started;
                $continuation.label = 1;
                v1 = new HttpStatement(builder$iv$iv$iv, (HttpClient)$this$request$iv$iv$iv).execute((Continuation)$continuation);
                if (v1 == var12_4) {
                    return var12_4;
                }
                ** GOTO lbl58
            }
            case 1: {
                started = $continuation.J$0;
                var10_7 = $continuation.L$7$5f790d9c;
                (HttpRequestBuilder)$continuation.L$6;
                (HttpClient)$continuation.L$5;
                (HttpRequestBuilder)$continuation.L$4;
                (HttpClient)$continuation.L$3;
                (String)$continuation.L$2;
                (HttpClient)$continuation.L$1;
                token = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$this$post$iv);
                v1 = $this$post$iv;
lbl58:
                // 2 sources

                $continuation.L$0 = token;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7$5f790d9c = null;
                $continuation.J$0 = started;
                $continuation.label = 2;
                v2 = var10_7.decodeDocument((HttpResponse)v1, (KSerializer<T>)ApiPremiumLicenseDto.Companion.serializer(), (Continuation<? super ApiDocument<T>>)$continuation);
                if (v2 == var12_4) {
                    return var12_4;
                }
                ** GOTO lbl77
            }
            case 2: {
                started = $continuation.J$0;
                token = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$this$post$iv);
                v2 = $this$post$iv;
lbl77:
                // 2 sources

                if (!this.premiumTime.acceptFreshResponse$KawaiiAnimesKMP_composeApp(((ApiPremiumLicenseDto)(response = (ApiDocument)v2).getData()).getLicense(), (String)var1_1, ElapsedTime_desktopKt.elapsedRealtimeMillis() - var3_5)) {
                    var5_6 = "La licencia Premium recibida no es v\u00e1lida para esta sesi\u00f3n";
                    throw new IllegalStateException(var5_6.toString());
                }
                return new PremiumEntitlementResponseDto(((ApiPremiumLicenseDto)var2_2.getData()).getLicense());
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    public final Object revokePremiumDevice(String token, String deviceId, Continuation<? super ApiPremiumSessionDto> $completion) {
        if (!($completion instanceof revokePremiumDevice.1)) ** GOTO lbl-1000
        var11_4 = $completion;
        if ((var11_4.label & -2147483648) != 0) {
            var11_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                Object L$7;
                KawaiiApiService L$8$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ KawaiiApiService this$0;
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
                    return this.this$0.revokePremiumDevice(null, null, (Continuation<? super ApiPremiumSessionDto>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var12_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = this;
                $result = v0.client;
                var4_6 = "https://apiv2.kawaiianimes.app/api/me/premium/devices/" + deviceId;
                var10_7 = v0;
                $this$delete$iv$iv = $this$delete$iv;
                builder$iv$iv = new HttpRequestBuilder();
                builder$iv$iv.setMethod(HttpMethod.Delete);
                $this$delete_u24lambda_u240$iv = builder$iv$iv;
                HttpRequestKt.url((HttpRequestBuilder)$this$delete_u24lambda_u240$iv, (String)urlString$iv);
                $this$revokePremiumDevice_u24lambda_u240 = $this$delete_u24lambda_u240$iv;
                UtilsKt.header((HttpMessageBuilder)((HttpMessageBuilder)$this$revokePremiumDevice_u24lambda_u240), (String)"Authorization", (Object)("Bearer " + token));
                HttpMessagePropertiesKt.contentType((HttpMessageBuilder)((HttpMessageBuilder)$this$revokePremiumDevice_u24lambda_u240), (ContentType)ContentType.Application.INSTANCE.getJson());
                var9_12 = body$iv = MapsKt.mapOf((Pair)TuplesKt.to((Object)"confirm", (Object)Boxing.boxBoolean((boolean)true)));
                if (body$iv == null) {
                    $this$setBody$iv.setBody((Object)NullBody.INSTANCE);
                    body$iv = Reflection.getOrCreateKotlinClass(Map.class);
                    try {
                        var9_12 = Reflection.typeOf(Map.class, (KTypeProjection)KTypeProjection.invariant((KType)Reflection.typeOf(String.class)), (KTypeProjection)KTypeProjection.invariant((KType)Reflection.typeOf(Boolean.TYPE)));
                    }
                    catch (Throwable v1) {
                        var9_12 = null;
                    }
                    v2 = body$iv;
                    body$iv = var9_12;
                    var9_12 = v2;
                    $this$setBody$iv.setBodyType(new TypeInfo((KClass)var9_12, false, (KType)body$iv));
                } else if (var9_12 instanceof OutgoingContent) {
                    $this$setBody$iv.setBody((Object)body$iv);
                    $this$setBody$iv.setBodyType(null);
                } else {
                    $this$setBody$iv.setBody((Object)body$iv);
                    body$iv = Reflection.getOrCreateKotlinClass(Map.class);
                    try {
                        var9_12 = Reflection.typeOf(Map.class, (KTypeProjection)KTypeProjection.invariant((KType)Reflection.typeOf(String.class)), (KTypeProjection)KTypeProjection.invariant((KType)Reflection.typeOf(Boolean.TYPE)));
                    }
                    catch (Throwable v3) {
                        var9_12 = null;
                    }
                    v4 = body$iv;
                    body$iv = var9_12;
                    var9_12 = v4;
                    $this$setBody$iv.setBodyType(new TypeInfo((KClass)var9_12, false, (KType)body$iv));
                }
                builder$iv$iv.setMethod(HttpMethod.Delete);
                $this$setBody$iv = $this$delete$iv$iv;
                builder$iv$iv$iv = builder$iv$iv;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)token);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)deviceId);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_3);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)urlString$iv);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)$this$delete$iv$iv);
                $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv);
                $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)$this$request$iv$iv$iv);
                $continuation.L$7 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv);
                $continuation.L$8$5f790d9c = var10_7;
                $continuation.label = 1;
                v5 = new HttpStatement(builder$iv$iv$iv, (HttpClient)$this$request$iv$iv$iv).execute((Continuation)$continuation);
                if (v5 == var12_5) {
                    return var12_5;
                }
                ** GOTO lbl88
            }
            case 1: {
                var10_7 = $continuation.L$8$5f790d9c;
                (HttpRequestBuilder)$continuation.L$7;
                (HttpClient)$continuation.L$6;
                (HttpRequestBuilder)$continuation.L$5;
                (HttpClient)$continuation.L$4;
                (String)$continuation.L$3;
                (HttpClient)$continuation.L$2;
                deviceId = (String)$continuation.L$1;
                token = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var3_3);
                v5 = var3_3;
lbl88:
                // 2 sources

                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.L$8$5f790d9c = null;
                $continuation.label = 2;
                v6 = var10_7.decodeDocument((HttpResponse)v5, (KSerializer<T>)ApiPremiumSessionDto.Companion.serializer(), (Continuation<? super ApiDocument<T>>)$continuation);
                if (v6 == var12_5) {
                    return var12_5;
                }
                ** GOTO lbl109
            }
            case 2: {
                (String)$continuation.L$1;
                (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var3_3);
                v6 = var3_3;
lbl109:
                // 2 sources

                return ((ApiDocument)v6).getData();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    public final Object getPremiumSession(String token, Continuation<? super ApiPremiumSessionDto> $completion) {
        if (!($completion instanceof getPremiumSession.1)) ** GOTO lbl-1000
        var10_3 = $completion;
        if ((var10_3.label & -2147483648) != 0) {
            var10_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                Object L$7;
                KawaiiApiService L$8$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ KawaiiApiService this$0;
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
                    return this.this$0.getPremiumSession(null, (Continuation<? super ApiPremiumSessionDto>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = this;
                $result = v0.client;
                var3_5 = "https://apiv2.kawaiianimes.app/api/me/premium/session";
                var9_6 = v0;
                var5_8 = $this$get$iv$iv = $this$get$iv;
                $this$get_u24lambda_u240$iv = var6_9 = new HttpRequestBuilder();
                HttpRequestKt.url((HttpRequestBuilder)var6_9, (String)urlString$iv);
                UtilsKt.header((HttpMessageBuilder)((HttpMessageBuilder)$this$get_u24lambda_u240$iv), (String)"Authorization", (Object)("Bearer " + token));
                builder$iv$iv$iv.setMethod(HttpMethod.Get);
                $this$get_u24lambda_u240$iv = $this$get$iv$iv$iv;
                builder$iv$iv$iv$iv = builder$iv$iv$iv;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)token);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_5);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$get$iv$iv);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)$this$get$iv$iv$iv);
                $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv);
                $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)$this$request$iv$iv$iv$iv);
                $continuation.L$7 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv$iv);
                $continuation.L$8$5f790d9c = var9_6;
                $continuation.label = 1;
                v1 = new HttpStatement((HttpRequestBuilder)builder$iv$iv$iv$iv, (HttpClient)$this$request$iv$iv$iv$iv).execute((Continuation)$continuation);
                if (v1 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl56
            }
            case 1: {
                var9_6 = $continuation.L$8$5f790d9c;
                (HttpRequestBuilder)$continuation.L$7;
                (HttpClient)$continuation.L$6;
                (HttpRequestBuilder)$continuation.L$5;
                (HttpClient)$continuation.L$4;
                (HttpClient)$continuation.L$3;
                (String)$continuation.L$2;
                (HttpClient)$continuation.L$1;
                token = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var2_2);
                v1 = var2_2;
lbl56:
                // 2 sources

                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.L$8$5f790d9c = null;
                $continuation.label = 2;
                v2 = var9_6.decodeDocument((HttpResponse)v1, (KSerializer<T>)ApiPremiumSessionDto.Companion.serializer(), (Continuation<? super ApiDocument<T>>)$continuation);
                if (v2 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl75
            }
            case 2: {
                (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var2_2);
                v2 = var2_2;
lbl75:
                // 2 sources

                return ((ApiDocument)v2).getData();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object updateAppearance(String token, ProfileAppearance appearance, Continuation<? super UserDto> $completion) {
        if (!($completion instanceof updateAppearance.1)) ** GOTO lbl-1000
        var18_4 = $completion;
        if ((var18_4.label & -2147483648) != 0) {
            var18_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                Object L$7;
                Object L$8;
                KawaiiApiService L$9$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ KawaiiApiService this$0;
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
                    return this.this$0.updateAppearance(null, null, (Continuation<? super UserDto>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var19_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                selected = appearance.normalized();
                v0 = this;
                $result = v0.client;
                var5_7 = "https://apiv2.kawaiianimes.app/api/me/appearance";
                var17_8 = v0;
                $this$patch$iv$iv = $this$patch$iv;
                builder$iv$iv = new HttpRequestBuilder();
                builder$iv$iv.setMethod(HttpMethod.Patch);
                $this$patch_u24lambda_u240$iv = builder$iv$iv;
                HttpRequestKt.url((HttpRequestBuilder)$this$patch_u24lambda_u240$iv, (String)urlString$iv);
                $this$updateAppearance_u24lambda_u240 = $this$patch_u24lambda_u240$iv;
                UtilsKt.header((HttpMessageBuilder)((HttpMessageBuilder)$this$updateAppearance_u24lambda_u240), (String)"Authorization", (Object)("Bearer " + token));
                UtilsKt.header((HttpMessageBuilder)((HttpMessageBuilder)$this$updateAppearance_u24lambda_u240), (String)"X-Kawaii-Remote-Frames", (Object)"1");
                HttpMessagePropertiesKt.contentType((HttpMessageBuilder)((HttpMessageBuilder)$this$updateAppearance_u24lambda_u240), (ContentType)ContentType.Application.INSTANCE.getJson());
                $this$updateAppearance_u24lambda_u240_u240 = builder$iv = new JsonObjectBuilder();
                JsonElementBuildersKt.put((JsonObjectBuilder)builder$iv, (String)"avatar_frame_id", (String)selected.getAvatarFrameId());
                JsonElementBuildersKt.put((JsonObjectBuilder)$this$updateAppearance_u24lambda_u240_u240, (String)"name_style_id", (String)selected.getNameStyleId());
                var11_14 = selected.getNameColors();
                var12_15 = "name_colors";
                var13_16 = $this$updateAppearance_u24lambda_u240_u240;
                var14_17 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    item$iv$iv /* !! */  = (String)item$iv$iv /* !! */ ;
                    var16_19 = destination$iv$iv;
                    var16_19.add(JsonElementKt.JsonPrimitive((String)it));
                }
                var16_19 = (List)destination$iv$iv;
                var11_14 = var16_19;
                var13_16.put(var12_15, (JsonElement)new JsonArray((List)var11_14));
                JsonElementBuildersKt.put((JsonObjectBuilder)$this$updateAppearance_u24lambda_u240_u240, (String)"name_effect_id", (String)selected.getNameEffectId());
                JsonElementBuildersKt.put((JsonObjectBuilder)$this$updateAppearance_u24lambda_u240_u240, (String)"animations_enabled", (Boolean)Boxing.boxBoolean((boolean)selected.getAnimationsEnabled()));
                body$iv = builder$iv.build();
                var10_13 = body$iv;
                if (body$iv == null) {
                    $this$setBody$iv.setBody((Object)NullBody.INSTANCE);
                    body$iv = Reflection.getOrCreateKotlinClass(JsonObject.class);
                    try {
                        var13_16 = Reflection.typeOf(JsonObject.class);
                    }
                    catch (Throwable v1) {
                        var13_16 = null;
                    }
                    var14_17 = var13_16;
                    var11_14 = var14_17;
                    var14_17 = body$iv;
                    $this$setBody$iv.setBodyType(new TypeInfo((KClass)var14_17, false, (KType)var11_14));
                } else {
                    $this$setBody$iv.setBody((Object)body$iv);
                    var15_18 = $this$setBody$iv;
                    body$iv = Reflection.getOrCreateKotlinClass(JsonObject.class);
                    try {
                        var13_16 = Reflection.typeOf(JsonObject.class);
                    }
                    catch (Throwable v2) {
                        var13_16 = null;
                    }
                    var14_17 = var13_16;
                    var11_14 = var14_17;
                    var14_17 = body$iv;
                    var15_18.setBodyType(new TypeInfo((KClass)var14_17, false, (KType)var11_14));
                }
                builder$iv$iv.setMethod(HttpMethod.Patch);
                $this$setBody$iv = $this$patch$iv$iv;
                builder$iv$iv$iv = builder$iv$iv;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)token);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)appearance);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)selected);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$patch$iv);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)urlString$iv);
                $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)$this$patch$iv$iv);
                $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv);
                $continuation.L$7 = SpillingKt.nullOutSpilledVariable((Object)$this$request$iv$iv$iv);
                $continuation.L$8 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv);
                $continuation.L$9$5f790d9c = var17_8;
                $continuation.label = 1;
                v3 = new HttpStatement(builder$iv$iv$iv, (HttpClient)$this$request$iv$iv$iv).execute((Continuation)$continuation);
                if (v3 == var19_6) {
                    return var19_6;
                }
                ** GOTO lbl114
            }
            case 1: {
                var17_8 = $continuation.L$9$5f790d9c;
                (HttpRequestBuilder)$continuation.L$8;
                (HttpClient)$continuation.L$7;
                (HttpRequestBuilder)$continuation.L$6;
                (HttpClient)$continuation.L$5;
                (String)$continuation.L$4;
                (HttpClient)$continuation.L$3;
                selected = (ProfileAppearance)$continuation.L$2;
                appearance = (ProfileAppearance)$continuation.L$1;
                token = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$this$patch$iv);
                v3 = $this$patch$iv;
lbl114:
                // 2 sources

                $this$patch$iv = (HttpResponse)v3;
                var10_13 = var17_8;
                var5_7 = $this$body$iv.getCall();
                var7_10 = Reflection.getOrCreateKotlinClass(ApiUserDto.class);
                try {
                    var6_9 = Reflection.typeOf(ApiUserDto.class);
                }
                catch (Throwable v4) {
                    var6_9 = null;
                }
                var8_11 = var6_9;
                var9_12 = var7_10;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_3);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$body$iv);
                $continuation.L$4 = var10_13;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.L$8 = null;
                $continuation.L$9$5f790d9c = null;
                $continuation.label = 2;
                v5 = var5_7.bodyNullable(new TypeInfo(var9_12, false, var8_11), (Continuation)$continuation);
                if (v5 == var19_6) {
                    return var19_6;
                }
                ** GOTO lbl153
            }
            case 2: {
                (KawaiiApiService)$continuation.L$4;
                (HttpResponse)$continuation.L$3;
                (ProfileAppearance)$continuation.L$2;
                (ProfileAppearance)$continuation.L$1;
                (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var4_5);
                v5 = var4_5;
lbl153:
                // 2 sources

                if (v5 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.darkdeveloper.kawaiianimes.data.remote.dto.ApiUserDto");
                }
                return KawaiiApiService.toLegacy((ApiUserDto)v5);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    public final Object activatePremiumSession(String token, Continuation<? super ApiPremiumSessionDto> $completion) {
        if (!($completion instanceof activatePremiumSession.1)) ** GOTO lbl-1000
        var10_3 = $completion;
        if ((var10_3.label & -2147483648) != 0) {
            var10_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                KawaiiApiService L$7$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ KawaiiApiService this$0;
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
                    return this.this$0.activatePremiumSession(null, (Continuation<? super ApiPremiumSessionDto>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = this;
                $result = v0.client;
                var3_5 = "https://apiv2.kawaiianimes.app/api/me/premium/session";
                var9_6 = v0;
                $this$post$iv$iv = $this$post$iv;
                builder$iv$iv = new HttpRequestBuilder();
                builder$iv$iv.setMethod(HttpMethod.Post);
                $this$post_u24lambda_u240$iv = builder$iv$iv;
                HttpRequestKt.url((HttpRequestBuilder)$this$post_u24lambda_u240$iv, (String)urlString$iv);
                $this$activatePremiumSession_u24lambda_u240 = $this$post_u24lambda_u240$iv;
                UtilsKt.header((HttpMessageBuilder)((HttpMessageBuilder)$this$activatePremiumSession_u24lambda_u240), (String)"Authorization", (Object)("Bearer " + token));
                HttpMessagePropertiesKt.contentType((HttpMessageBuilder)((HttpMessageBuilder)$this$activatePremiumSession_u24lambda_u240), (ContentType)ContentType.Application.INSTANCE.getJson());
                var8_11 = builder$iv = new JsonObjectBuilder();
                JsonElementBuildersKt.put((JsonObjectBuilder)builder$iv, (String)"confirm", (Boolean)Boxing.boxBoolean((boolean)true));
                body$iv = builder$iv.build();
                var8_11 = body$iv;
                if (body$iv == null) {
                    $this$setBody$iv.setBody((Object)NullBody.INSTANCE);
                    body$iv = Reflection.getOrCreateKotlinClass(JsonObject.class);
                    try {
                        var8_11 = Reflection.typeOf(JsonObject.class);
                    }
                    catch (Throwable v1) {
                        var8_11 = null;
                    }
                    v2 = body$iv;
                    body$iv = var8_11;
                    var8_11 = v2;
                    $this$setBody$iv.setBodyType(new TypeInfo((KClass)var8_11, false, (KType)body$iv));
                } else {
                    $this$setBody$iv.setBody((Object)body$iv);
                    body$iv = Reflection.getOrCreateKotlinClass(JsonObject.class);
                    try {
                        var8_11 = Reflection.typeOf(JsonObject.class);
                    }
                    catch (Throwable v3) {
                        var8_11 = null;
                    }
                    v4 = body$iv;
                    body$iv = var8_11;
                    var8_11 = v4;
                    $this$setBody$iv.setBodyType(new TypeInfo((KClass)var8_11, false, (KType)body$iv));
                }
                builder$iv$iv.setMethod(HttpMethod.Post);
                $this$setBody$iv = $this$post$iv$iv;
                builder$iv$iv$iv = builder$iv$iv;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)token);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_5);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$post$iv$iv);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv);
                $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)$this$request$iv$iv$iv);
                $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv);
                $continuation.L$7$5f790d9c = var9_6;
                $continuation.label = 1;
                v5 = new HttpStatement(builder$iv$iv$iv, (HttpClient)$this$request$iv$iv$iv).execute((Continuation)$continuation);
                if (v5 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl86
            }
            case 1: {
                var9_6 = $continuation.L$7$5f790d9c;
                (HttpRequestBuilder)$continuation.L$6;
                (HttpClient)$continuation.L$5;
                (HttpRequestBuilder)$continuation.L$4;
                (HttpClient)$continuation.L$3;
                (String)$continuation.L$2;
                (HttpClient)$continuation.L$1;
                token = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var2_2);
                v5 = var2_2;
lbl86:
                // 2 sources

                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7$5f790d9c = null;
                $continuation.label = 2;
                v6 = var9_6.decodeDocument((HttpResponse)v5, (KSerializer<T>)ApiPremiumSessionDto.Companion.serializer(), (Continuation<? super ApiDocument<T>>)$continuation);
                if (v6 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl104
            }
            case 2: {
                (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var2_2);
                v6 = var2_2;
lbl104:
                // 2 sources

                return ((ApiDocument)v6).getData();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object updateProfile(String token, String name, String email, String currentPassword, String password, String avatar, Continuation<? super UserDto> $completion) {
        block27: {
            if (!($completion instanceof updateProfile.1)) ** GOTO lbl-1000
            var21_8 = $completion;
            if ((var21_8.label & -2147483648) != 0) {
                var21_8.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, (Continuation<? super updateProfile.1>)$completion){
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    Object L$5;
                    Object L$6;
                    Object L$7;
                    Object L$8;
                    Object L$9;
                    Object L$10;
                    Object L$11;
                    Object L$12;
                    Object L$13;
                    Object L$14;
                    Object L$15;
                    KawaiiApiService L$16$5f790d9c;
                    /* synthetic */ Object result;
                    private /* synthetic */ KawaiiApiService this$0;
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
                        return this.this$0.updateProfile(null, null, null, null, null, null, (Continuation<? super UserDto>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var22_10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    if (name == null && email == null && password == null) break;
                    v0 = this;
                    var8_11 = v0.client;
                    $result = "https://apiv2.kawaiianimes.app/api/me/profile";
                    var17_12 = v0;
                    $this$patch$iv$iv /* !! */  = $this$patch$iv;
                    builder$iv$iv = new HttpRequestBuilder();
                    builder$iv$iv.setMethod(HttpMethod.Patch);
                    $this$patch_u24lambda_u240$iv = builder$iv$iv;
                    HttpRequestKt.url((HttpRequestBuilder)builder$iv$iv, (String)urlString$iv /* !! */ );
                    $this$updateProfile_u24lambda_u240 = $this$patch_u24lambda_u240$iv;
                    UtilsKt.header((HttpMessageBuilder)((HttpMessageBuilder)$this$patch_u24lambda_u240$iv), (String)"Authorization", (Object)("Bearer " + token));
                    HttpMessagePropertiesKt.contentType((HttpMessageBuilder)((HttpMessageBuilder)$this$updateProfile_u24lambda_u240), (ContentType)ContentType.Application.INSTANCE.getJson());
                    body = new LinkedHashMap<K, V>();
                    v1 = name;
                    if (v1 != null) {
                        it = v1;
                        body.put("name", it);
                    }
                    v2 = email;
                    if (v2 != null) {
                        it = v2;
                        body.put("email", it);
                    }
                    v3 = password;
                    if (v3 != null) {
                        it = v3;
                        var18_21 = currentPassword;
                        if (!((var18_21 == null || StringsKt.isBlank((CharSequence)var18_21) != false) == false)) {
                            var18_21 = "Current password is required";
                            throw new IllegalArgumentException(var18_21.toString());
                        }
                        body.put("password", it);
                        body.put("password_confirmation", it);
                        body.put("current_password", currentPassword);
                    }
                    var19_22 = $this$updateProfile_u24lambda_u240;
                    body$iv /* !! */  = (byte[])body;
                    $this$setBody$iv.setBody((Object)body$iv /* !! */ );
                    body = $this$setBody$iv;
                    $this$patch_u24lambda_u240$iv = TypeIntrinsics.isMutableMap(null);
                    $this$updateProfile_u24lambda_u240 = Reflection.getOrCreateKotlinClass(Map.class);
                    try {
                        $completion = Reflection.mutableCollectionType((KType)Reflection.typeOf(Map.class, (KTypeProjection)KTypeProjection.invariant((KType)Reflection.typeOf(String.class)), (KTypeProjection)KTypeProjection.invariant((KType)Reflection.typeOf(String.class))));
                    }
                    catch (Throwable v4) {
                        $completion = null;
                    }
                    var10_23 = $this$patch_u24lambda_u240$iv;
                    $this$patch_u24lambda_u240$iv /* !! */  = $this$updateProfile_u24lambda_u240;
                    body.setBodyType(new TypeInfo((KClass)$this$patch_u24lambda_u240$iv /* !! */ , var10_23 != false, $completion));
                    builder$iv$iv.setMethod(HttpMethod.Patch);
                    $completion = $this$patch$iv$iv /* !! */ ;
                    builder$iv$iv$iv = builder$iv$iv;
                    $continuation.L$0 = token;
                    $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)name);
                    $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)email);
                    $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)currentPassword);
                    $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)password);
                    $continuation.L$5 = avatar;
                    $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)$this$patch$iv);
                    $continuation.L$7 = SpillingKt.nullOutSpilledVariable((Object)urlString$iv /* !! */ );
                    $continuation.L$8 = SpillingKt.nullOutSpilledVariable((Object)$this$patch$iv$iv /* !! */ );
                    $continuation.L$9 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv);
                    $continuation.L$10 = SpillingKt.nullOutSpilledVariable((Object)$this$request$iv$iv$iv);
                    $continuation.L$11 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv);
                    $continuation.L$12 = var17_12;
                    $continuation.label = 1;
                    v5 /* !! */  = new HttpStatement((HttpRequestBuilder)builder$iv$iv$iv, (HttpClient)$this$request$iv$iv$iv).execute((Continuation)$continuation);
                    if (v5 /* !! */  == var22_10) {
                        return var22_10;
                    }
                    ** GOTO lbl109
                }
                case 1: {
                    var17_12 = (KawaiiApiService)$continuation.L$12;
                    (HttpRequestBuilder)$continuation.L$11;
                    (HttpClient)$continuation.L$10;
                    (HttpRequestBuilder)$continuation.L$9;
                    (HttpClient)$continuation.L$8;
                    (String)$continuation.L$7;
                    (HttpClient)$continuation.L$6;
                    avatar = (String)$continuation.L$5;
                    password = (String)$continuation.L$4;
                    currentPassword = (String)$continuation.L$3;
                    email = (String)$continuation.L$2;
                    name = (String)$continuation.L$1;
                    token = (String)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)urlString$iv /* !! */ );
                    v5 /* !! */  = urlString$iv /* !! */ ;
lbl109:
                    // 2 sources

                    $this$patch$iv = (HttpResponse)v5 /* !! */ ;
                    urlString$iv /* !! */  = var17_12;
                    builder$iv$iv$iv = $this$body$iv.getCall();
                    builder$iv$iv = Reflection.getOrCreateKotlinClass(ApiUserDto.class);
                    try {
                        $this$request$iv$iv$iv = Reflection.typeOf(ApiUserDto.class);
                    }
                    catch (Throwable v6) {
                        $this$request$iv$iv$iv = null;
                    }
                    $this$patch_u24lambda_u240$iv /* !! */  = $this$request$iv$iv$iv;
                    body = $this$patch_u24lambda_u240$iv /* !! */ ;
                    var17_12 = builder$iv$iv;
                    $continuation.L$0 = token;
                    $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)name);
                    $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)email);
                    $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)currentPassword);
                    $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)password);
                    $continuation.L$5 = avatar;
                    $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)$this$body$iv);
                    $continuation.L$7 = urlString$iv /* !! */ ;
                    $continuation.L$8 = null;
                    $continuation.L$9 = null;
                    $continuation.L$10 = null;
                    $continuation.L$11 = null;
                    $continuation.L$12 = null;
                    $continuation.label = 2;
                    v7 /* !! */  = builder$iv$iv$iv.bodyNullable(new TypeInfo((KClass)var17_12, false, (KType)body), (Continuation)$continuation);
                    if (v7 /* !! */  == var22_10) {
                        return var22_10;
                    }
                    ** GOTO lbl152
                }
                case 2: {
                    (KawaiiApiService)$continuation.L$7;
                    (HttpResponse)$continuation.L$6;
                    avatar = (String)$continuation.L$5;
                    password = (String)$continuation.L$4;
                    currentPassword = (String)$continuation.L$3;
                    email = (String)$continuation.L$2;
                    name = (String)$continuation.L$1;
                    token = (String)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)urlString$iv /* !! */ );
                    v7 /* !! */  = urlString$iv /* !! */ ;
lbl152:
                    // 2 sources

                    if (v7 /* !! */  == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.darkdeveloper.kawaiianimes.data.remote.dto.ApiUserDto");
                    }
                    v8 = KawaiiApiService.toLegacy((ApiUserDto)v7 /* !! */ );
                    break block27;
                }
            }
            v8 = user = null;
        }
        if (avatar == null) ** GOTO lbl298
        bytes = Base64.decode$default((Base64)((Base64)Base64.Default), (CharSequence)StringsKt.substringAfter$default((String)avatar, (String)"base64,", null, (int)2, null), (int)0, (int)0, (int)6, null);
        v9 = this;
        urlString$iv /* !! */  = v9.client;
        builder$iv$iv$iv = "https://apiv2.kawaiianimes.app/api/me/avatar";
        $this$patch$iv$iv /* !! */  = new FormBuilder();
        builder$iv$iv = $this$patch$iv$iv /* !! */ ;
        var20_25 = v9;
        $this$patch_u24lambda_u240$iv /* !! */  = new HeadersBuilder(0, 1, null);
        body = $this$patch_u24lambda_u240$iv /* !! */ ;
        body$iv /* !! */  = bytes;
        var17_12 = "avatar";
        var18_21 = $this$updateProfile_u24lambda_u241;
        $this$updateProfile_u24lambda_u241_u240.append("Content-Type", "image/webp");
        $this$updateProfile_u24lambda_u241_u240.append("Content-Disposition", "filename=avatar.webp");
        var18_21.append((String)var17_12, body$iv /* !! */ , $this$patch_u24lambda_u240$iv /* !! */ .build());
        $this$patch$iv$iv /* !! */  = $this$patch$iv$iv /* !! */ .build();
        $this$patch_u24lambda_u240$iv /* !! */  = $this$patch$iv$iv /* !! */ ;
        $this$updateProfile_u24lambda_u240 = $this$patch$iv$iv /* !! */ .toArray(new FormPart[0]);
        $this$patch$iv$iv /* !! */  = FormDslKt.formData((FormPart[])Arrays.copyOf($this$updateProfile_u24lambda_u240, $this$updateProfile_u24lambda_u240.length));
        $this$updateProfile_u24lambda_u241 = $this$submitFormWithBinaryData$iv;
        formData$iv$iv = formData$iv;
        $this$updateProfile_u24lambda_u241_u240 = $this$request$iv$iv$iv = $this$submitFormWithBinaryData$iv$iv;
        v10 = new HttpRequestBuilder();
        body$iv /* !! */  = (byte[])v10;
        $this$submitFormWithBinaryData_u24lambda_u240$iv$iv = v10;
        v10.setMethod(HttpMethod.Post);
        var18_21 = $this$submitFormWithBinaryData_u24lambda_u240$iv$iv;
        body$iv$iv$iv = new MultiPartFormDataContent((List)formData$iv$iv, null, null, 6, null);
        $this$setBody$iv$iv$iv.setBody((Object)body$iv$iv$iv);
        $this$setBody$iv$iv$iv.setBodyType(null);
        $this$submitFormWithBinaryData_u24lambda_u241$iv = $this$submitFormWithBinaryData_u24lambda_u240$iv$iv;
        HttpRequestKt.url((HttpRequestBuilder)$this$submitFormWithBinaryData_u24lambda_u241$iv, (String)url$iv);
        var17_12 = $this$submitFormWithBinaryData_u24lambda_u241$iv;
        UtilsKt.header((HttpMessageBuilder)((HttpMessageBuilder)var17_12), (String)"Authorization", (Object)("Bearer " + token));
        $continuation.L$0 = token;
        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)name);
        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)email);
        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)currentPassword);
        $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)password);
        $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)avatar);
        $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)user);
        $continuation.L$7 = SpillingKt.nullOutSpilledVariable((Object)bytes);
        $continuation.L$8 = SpillingKt.nullOutSpilledVariable((Object)$this$submitFormWithBinaryData$iv);
        $continuation.L$9 = SpillingKt.nullOutSpilledVariable((Object)url$iv);
        $continuation.L$10 = SpillingKt.nullOutSpilledVariable((Object)formData$iv);
        $continuation.L$11 = SpillingKt.nullOutSpilledVariable((Object)$this$submitFormWithBinaryData$iv$iv);
        $continuation.L$12 = SpillingKt.nullOutSpilledVariable((Object)formData$iv$iv);
        $continuation.L$13 = SpillingKt.nullOutSpilledVariable((Object)$this$request$iv$iv$iv);
        $continuation.L$14 = SpillingKt.nullOutSpilledVariable((Object)$this$request$iv$iv$iv$iv);
        $continuation.L$15 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv$iv);
        $continuation.L$16$5f790d9c = var20_25;
        $continuation.label = 3;
        v11 = new HttpStatement((HttpRequestBuilder)builder$iv$iv$iv$iv, (HttpClient)$this$request$iv$iv$iv$iv).execute((Continuation)$continuation);
        if (v11 == var22_10) {
            return var22_10;
        }
        ** GOTO lbl245
        {
            case 3: {
                var20_25 = $continuation.L$16$5f790d9c;
                (HttpRequestBuilder)$continuation.L$15;
                (HttpClient)$continuation.L$14;
                (HttpClient)$continuation.L$13;
                (List)$continuation.L$12;
                (HttpClient)$continuation.L$11;
                (List)$continuation.L$10;
                (String)$continuation.L$9;
                (HttpClient)$continuation.L$8;
                bytes = (byte[])$continuation.L$7;
                user = (UserDto)$continuation.L$6;
                avatar = (String)$continuation.L$5;
                password = (String)$continuation.L$4;
                currentPassword = (String)$continuation.L$3;
                email = (String)$continuation.L$2;
                name = (String)$continuation.L$1;
                token = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$this$submitFormWithBinaryData$iv);
                v11 = $this$submitFormWithBinaryData$iv;
lbl245:
                // 2 sources

                $this$submitFormWithBinaryData$iv = (HttpResponse)v11;
                var10_24 = var20_25;
                var11_13 = $this$body$iv.getCall();
                var13_17 = Reflection.getOrCreateKotlinClass(ApiUserDto.class);
                try {
                    var14_18 = Reflection.typeOf(ApiUserDto.class);
                }
                catch (Throwable v12) {
                    var14_18 = null;
                }
                var16_20 = var15_19 = var14_18;
                var18_21 = var13_17;
                $continuation.L$0 = token;
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)name);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)email);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)currentPassword);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)password);
                $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)avatar);
                $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)user);
                $continuation.L$7 = SpillingKt.nullOutSpilledVariable((Object)bytes);
                $continuation.L$8 = SpillingKt.nullOutSpilledVariable((Object)$this$body$iv);
                $continuation.L$9 = var10_24;
                $continuation.L$10 = null;
                $continuation.L$11 = null;
                $continuation.L$12 = null;
                $continuation.L$13 = null;
                $continuation.L$14 = null;
                $continuation.L$15 = null;
                $continuation.L$16$5f790d9c = null;
                $continuation.label = 4;
                v13 = var11_13.bodyNullable(new TypeInfo((KClass)var18_21, false, var16_20), (Continuation)$continuation);
                if (v13 == var22_10) {
                    return var22_10;
                }
                ** GOTO lbl295
            }
            case 4: {
                (KawaiiApiService)$continuation.L$9;
                (HttpResponse)$continuation.L$8;
                (byte[])$continuation.L$7;
                (UserDto)$continuation.L$6;
                avatar = (String)$continuation.L$5;
                password = (String)$continuation.L$4;
                currentPassword = (String)$continuation.L$3;
                email = (String)$continuation.L$2;
                name = (String)$continuation.L$1;
                token = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var9_9);
                v13 = var9_9;
lbl295:
                // 2 sources

                if (v13 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.darkdeveloper.kawaiianimes.data.remote.dto.ApiUserDto");
                }
                user = KawaiiApiService.toLegacy((ApiUserDto)v13);
lbl298:
                // 2 sources

                v14 = user;
                if (v14 != null) break;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_3);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)currentPassword);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)password);
                $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)avatar);
                $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)user);
                $continuation.L$7 = null;
                $continuation.L$8 = null;
                $continuation.L$9 = null;
                $continuation.label = 5;
                v15 = this.getUserData(token, (Continuation<? super UserDto>)$continuation);
                if (v15 == var22_10) {
                    return var22_10;
                }
                ** GOTO lbl332
            }
            case 5: {
                (UserDto)$continuation.L$6;
                (String)$continuation.L$5;
                (String)$continuation.L$4;
                (String)$continuation.L$3;
                (String)$continuation.L$2;
                (String)$continuation.L$1;
                (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var9_9);
                v15 = var9_9;
lbl332:
                // 2 sources

                return v15;
            }
        }
        return v14;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private static /* synthetic */ Object updateProfile$default$7b8e3f32(KawaiiApiService kawaiiApiService, String string2, String string3, String string4, String string5, String string6, String string7, Continuation continuation, int n) {
        if ((n & 2) != 0) {
            string3 = null;
        }
        if ((n & 4) != 0) {
            string4 = null;
        }
        if ((n & 8) != 0) {
            string5 = null;
        }
        if ((n & 0x10) != 0) {
            string6 = null;
        }
        if ((n & 0x20) != 0) {
            string7 = null;
        }
        return kawaiiApiService.updateProfile(string2, string3, string4, string5, string6, string7, (Continuation<? super UserDto>)continuation);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object getAllLists(String token, Continuation<? super UserDataDto> $completion) {
        if (!($completion instanceof getAllLists.1)) ** GOTO lbl-1000
        var5_3 /* !! */  = $completion;
        if ((var5_3 /* !! */ .label & -2147483648) != 0) {
            var5_3 /* !! */ .label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation /* !! */  = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                Object L$7;
                /* synthetic */ Object result;
                private /* synthetic */ KawaiiApiService this$0;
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
                    return this.this$0.getAllLists(null, (Continuation<? super UserDataDto>)((Continuation)this));
                }
            };
        }
        $result = $continuation /* !! */ .result;
        var11_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation /* !! */ .label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $result = this.client;
                urlString$iv = "https://apiv2.kawaiianimes.app/api/me/library";
                $this$get$iv$iv = $this$get$iv;
                var6_7 = $this$get$iv$iv;
                $this$get_u24lambda_u240$iv = var7_8 /* !! */  = new HttpRequestBuilder();
                HttpRequestKt.url((HttpRequestBuilder)var7_8 /* !! */ , (String)urlString$iv);
                var9_10 = $this$get_u24lambda_u240$iv;
                UtilsKt.header((HttpMessageBuilder)((HttpMessageBuilder)var9_10), (String)"Authorization", (Object)("Bearer " + token));
                builder$iv$iv$iv.setMethod(HttpMethod.Get);
                var9_10 = $this$get$iv$iv$iv;
                builder$iv$iv$iv$iv = builder$iv$iv$iv;
                $continuation /* !! */ .L$0 = SpillingKt.nullOutSpilledVariable((Object)token);
                $continuation /* !! */ .L$1 = SpillingKt.nullOutSpilledVariable((Object)$this$get$iv);
                $continuation /* !! */ .L$2 = SpillingKt.nullOutSpilledVariable((Object)urlString$iv);
                $continuation /* !! */ .L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$get$iv$iv);
                $continuation /* !! */ .L$4 = SpillingKt.nullOutSpilledVariable((Object)$this$get$iv$iv$iv);
                $continuation /* !! */ .L$5 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv);
                $continuation /* !! */ .L$6 = SpillingKt.nullOutSpilledVariable((Object)$this$request$iv$iv$iv$iv);
                $continuation /* !! */ .L$7 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv$iv);
                $continuation /* !! */ .label = 1;
                v0 = new HttpStatement((HttpRequestBuilder)builder$iv$iv$iv$iv, (HttpClient)$this$request$iv$iv$iv$iv).execute((Continuation)$continuation /* !! */ );
                if (v0 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl54
            }
            case 1: {
                (HttpRequestBuilder)$continuation /* !! */ .L$7;
                (HttpClient)$continuation /* !! */ .L$6;
                (HttpRequestBuilder)$continuation /* !! */ .L$5;
                (HttpClient)$continuation /* !! */ .L$4;
                (HttpClient)$continuation /* !! */ .L$3;
                (String)$continuation /* !! */ .L$2;
                (HttpClient)$continuation /* !! */ .L$1;
                token = (String)$continuation /* !! */ .L$0;
                ResultKt.throwOnFailure((Object)$this$get$iv);
                v0 = $this$get$iv;
lbl54:
                // 2 sources

                response = (HttpResponse)v0;
                $continuation /* !! */ .L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation /* !! */ .L$1 = SpillingKt.nullOutSpilledVariable((Object)response);
                $continuation /* !! */ .L$2 = null;
                $continuation /* !! */ .L$3 = null;
                $continuation /* !! */ .L$4 = null;
                $continuation /* !! */ .L$5 = null;
                $continuation /* !! */ .L$6 = null;
                $continuation /* !! */ .L$7 = null;
                $continuation /* !! */ .label = 2;
                v1 = this.decodeDocument(response, (KSerializer<T>)ApiLibrarySnapshotDto.Companion.serializer(), (Continuation<? super ApiDocument<T>>)$continuation /* !! */ );
                if (v1 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl75
            }
            case 2: {
                (HttpResponse)$continuation /* !! */ .L$1;
                (String)$continuation /* !! */ .L$0;
                ResultKt.throwOnFailure((Object)response);
                v1 = response;
lbl75:
                // 2 sources

                snapshot = (ApiLibrarySnapshotDto)((ApiDocument)v1).getData();
                var1_1 = snapshot.getLists();
                $continuation /* !! */  = var1_1;
                destination$iv$iv = new LinkedHashMap<K, V>();
                for (T element$iv$iv : $this$groupByTo$iv$iv) {
                    $this$request$iv$iv$iv$iv = (ApiLibraryListItemDto)element$iv$iv;
                    key$iv$iv = $this$request$iv$iv$iv$iv.getList();
                    $this$request$iv$iv$iv$iv = destination$iv$iv;
                    key$iv$iv$iv = key$iv$iv;
                    value$iv$iv$iv = $this$getOrPut$iv$iv$iv /* !! */ .get(key$iv$iv$iv);
                    if (value$iv$iv$iv == null) {
                        answer$iv$iv$iv /* !! */  = new ArrayList<E>();
                        $this$getOrPut$iv$iv$iv /* !! */ .put(key$iv$iv$iv, answer$iv$iv$iv /* !! */ );
                        v2 /* !! */  = answer$iv$iv$iv /* !! */ ;
                    } else {
                        v2 /* !! */  = value$iv$iv$iv;
                    }
                    $this$getOrPut$iv$iv$iv /* !! */  = (List)v2 /* !! */ ;
                    $this$getOrPut$iv$iv$iv /* !! */ .add(element$iv$iv);
                }
                grouped = destination$iv$iv;
                var1_1 = snapshot.getGeneration();
                var4_6 = KawaiiApiService.getAllLists$items(grouped, "favorites");
                var5_3 /* !! */  = KawaiiApiService.getAllLists$items(grouped, "watching");
                var6_7 = KawaiiApiService.getAllLists$items(grouped, "viewed");
                var7_8 /* !! */  = KawaiiApiService.getAllLists$items((Map<String, ? extends List<ApiLibraryListItemDto>>)var3_5, "watch_later");
                key$iv$iv$iv = var3_5 = (Iterable)snapshot.getProgress();
                destination$iv$iv = new ArrayList<E>();
                var12_13 = $this$mapNotNullTo$iv$iv.iterator();
                while (var12_13.hasNext()) {
                    $this$getOrPut$iv$iv$iv /* !! */  = answer$iv$iv$iv /* !! */  = var12_13.next();
                    item = (ApiLibraryProgressDto)answer$iv$iv$iv /* !! */ ;
                    v3 = StringsKt.toIntOrNull((String)item.getEpisodeId());
                    if (v3 == null) {
                        v4 = null;
                    } else {
                        episodeId = v3;
                        v5 = StringsKt.toIntOrNull((String)item.getAnimeId());
                        if (v5 == null) {
                            v4 = null;
                        } else {
                            animeId = v5;
                            v6 = StringsKt.toIntOrNull((String)item.getEpisodeNumber());
                            if (v6 == null) {
                                v4 = null;
                            } else {
                                episodeNumber = v6;
                                v4 = new WatchProgressDto(episodeId, animeId, episodeNumber, item.getPositionMs(), item.getDurationMs(), item.getCompleted(), item.getUpdatedAt());
                            }
                        }
                    }
                    if (v4 == null) continue;
                    it$iv$iv = v4;
                    destination$iv$iv.add(it$iv$iv);
                }
                var8_9 = (List)destination$iv$iv;
                var3_5 = snapshot.getChangesCursor();
                animeId = snapshot.getProgressDeletedEpisodes();
                $this$getOrPut$iv$iv$iv /* !! */  = animeId;
                destination$iv$iv = new ArrayList<E>();
                var12_13 = $this$mapNotNullTo$iv$iv;
                var9_10 = var12_13.iterator();
                while (var9_10.hasNext()) {
                    var11_4 = var9_10.next();
                    it$iv$iv = (WatchProgressDto)var11_4;
                    var14_18 = (String)var11_4;
                    if (StringsKt.toIntOrNull((String)var14_18) == null) continue;
                    destination$iv$iv.add(it$iv$iv);
                }
                var9_10 = (List)destination$iv$iv;
                var11_4 = snapshot.getProgressDeleted();
                destination$iv$iv = var11_4;
                destination$iv$iv = new ArrayList<E>();
                it$iv$iv = $this$mapNotNullTo$iv$iv;
                var11_4 = it$iv$iv.iterator();
                while (var11_4.hasNext()) {
                    $this$mapNotNullTo$iv$iv = it$iv$iv = var11_4.next();
                    it = (ApiProgressDeletionDto)it$iv$iv;
                    v7 = StringsKt.toIntOrNull((String)it.getAnimeId());
                    if (v7 == null) {
                        v8 = null;
                    } else {
                        animeId = v7;
                        v8 = new ProgressDeletionDto(animeId, it.getDeletedAt());
                    }
                    if (v8 == null) continue;
                    it$iv$iv = v8;
                    destination$iv$iv.add(it$iv$iv);
                }
                var10_11 = (List)var2_2;
                return new UserDataDto(var4_6, (List<ListItemDto>)var5_3 /* !! */ , var6_7, (List<ListItemDto>)var7_8 /* !! */ , var8_9, (String)var3_5, var10_11, (String)var1_1, (List<Integer>)var9_10);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object syncLists(String token, String cursor, Continuation<? super SyncListsDeltaDto> $completion) {
        if (!($completion instanceof syncLists.1)) ** GOTO lbl-1000
        var10_4 /* !! */  = $completion;
        if ((var10_4 /* !! */ .label & -2147483648) != 0) {
            var10_4 /* !! */ .label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                Object L$7;
                Object L$8;
                /* synthetic */ Object result;
                private /* synthetic */ KawaiiApiService this$0;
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
                    return this.this$0.syncLists(null, null, (Continuation<? super SyncListsDeltaDto>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $result = this.client;
                urlString$iv = "https://apiv2.kawaiianimes.app/api/me/changes";
                $this$get$iv$iv = $this$get$iv;
                var6_11 = $this$get$iv$iv;
                var7_12 = new HttpRequestBuilder();
                $this$get_u24lambda_u240$iv = var7_12;
                HttpRequestKt.url((HttpRequestBuilder)var7_12, (String)urlString$iv);
                $this$syncLists_u24lambda_u240 = $this$get_u24lambda_u240$iv;
                UtilsKt.header((HttpMessageBuilder)((HttpMessageBuilder)$this$syncLists_u24lambda_u240), (String)"Authorization", (Object)("Bearer " + token));
                UtilsKt.parameter((HttpRequestBuilder)$this$syncLists_u24lambda_u240, (String)"page[cursor]", (Object)cursor);
                UtilsKt.parameter((HttpRequestBuilder)$this$syncLists_u24lambda_u240, (String)"page[size]", (Object)Boxing.boxInt((int)500));
                builder$iv$iv$iv.setMethod(HttpMethod.Get);
                $this$syncLists_u24lambda_u240 = $this$get$iv$iv$iv;
                builder$iv$iv$iv$iv = builder$iv$iv$iv;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)token);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)cursor);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)$this$get$iv);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)urlString$iv);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)$this$get$iv$iv);
                $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)$this$get$iv$iv$iv);
                $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv);
                $continuation.L$7 = SpillingKt.nullOutSpilledVariable((Object)$this$request$iv$iv$iv$iv);
                $continuation.L$8 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv$iv);
                $continuation.label = 1;
                v0 = new HttpStatement((HttpRequestBuilder)builder$iv$iv$iv$iv, (HttpClient)$this$request$iv$iv$iv$iv).execute((Continuation)$continuation);
                if (v0 == var11_7) {
                    return var11_7;
                }
                ** GOTO lbl59
            }
            case 1: {
                (HttpRequestBuilder)$continuation.L$8;
                (HttpClient)$continuation.L$7;
                (HttpRequestBuilder)$continuation.L$6;
                (HttpClient)$continuation.L$5;
                (HttpClient)$continuation.L$4;
                (String)$continuation.L$3;
                (HttpClient)$continuation.L$2;
                cursor = (String)$continuation.L$1;
                token = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$this$get$iv);
                v0 = $this$get$iv;
lbl59:
                // 2 sources

                $this$body$iv = (HttpResponse)v0;
                var4_9 = $this$body$iv.getCall();
                var6_11 = Reflection.getOrCreateKotlinClass(ApiAccountChangesDto.class);
                try {
                    var8_13 /* !! */  = Reflection.typeOf(ApiAccountChangesDto.class);
                }
                catch (Throwable v1) {
                    var8_13 /* !! */  = null;
                }
                var5_10 = var8_13 /* !! */ ;
                var8_13 /* !! */  = var6_11;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_3);
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.L$8 = null;
                $continuation.label = 2;
                v2 = var4_9.bodyNullable(new TypeInfo((KClass)var8_13 /* !! */ , false, (KType)var5_10), (Continuation)$continuation);
                if (v2 == var11_7) {
                    return var11_7;
                }
                ** GOTO lbl92
            }
            case 2: {
                (HttpResponse)$continuation.L$2;
                (String)$continuation.L$1;
                (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var3_3);
                v2 = var3_3;
lbl92:
                // 2 sources

                if (v2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.darkdeveloper.kawaiianimes.data.remote.dto.ApiAccountChangesDto");
                }
                var1_1 = (ApiAccountChangesDto)v2;
                var2_2 = new LinkedHashMap<K, V>();
                var3_3 = new ArrayList<E>();
                var4_9 = new ArrayList<E>();
                var5_10 = new ArrayList<E>();
                var6_11 = var1_1.getData();
                var6_11 = var6_11.iterator();
                while (var6_11.hasNext()) {
                    var7_12 = var6_11.next();
                    var7_12 = (ApiAccountChangeDto)var7_12;
                    var7_12 = var7_12.getAttributes();
                    var8_14 = var7_12.getResource();
                    var9_18 = var8_14.getType();
                    tmp = -1;
                    switch (var9_18.hashCode()) {
                        case 363100759: {
                            if (var9_18.equals("anime-list")) {
                                tmp = 1;
                            }
                            break;
                        }
                        case -2132772501: {
                            if (var9_18.equals("watch-progress")) {
                                tmp = 2;
                            }
                            break;
                        }
                        case -739702938: {
                            if (var9_18.equals("anime-progress")) {
                                tmp = 2;
                            }
                            break;
                        }
                    }
                    switch (tmp) {
                        case 1: {
                            var9_18 = var8_14.getAttributes();
                            v3 /* !! */  = var9_18;
                            if (var9_18 == null || (v3 /* !! */  = (JsonElement)v3 /* !! */ .get((Object)"list")) == null || (v3 /* !! */  = JsonElementKt.getJsonPrimitive((JsonElement)v3 /* !! */ )) == null || (v3 /* !! */  = v3 /* !! */ .getContent()) == null) {
                                var10_4 /* !! */  = StringsKt.substringBefore((String)var8_14.getId(), (char)':', (String)"");
                                var11_7 = var10_4 /* !! */ ;
                                v3 /* !! */  = StringsKt.isBlank((CharSequence)((CharSequence)var10_4 /* !! */ )) == false != false ? var10_4 /* !! */  : null;
                                if (v3 /* !! */  == null) break;
                            }
                            var10_4 /* !! */  = v3 /* !! */ ;
                            v4 = var9_18;
                            if (v4 != null && (v4 = (JsonElement)v4.get((Object)"anime_id")) != null && (v4 = JsonElementKt.getJsonPrimitive((JsonElement)v4)) != null && (v4 = v4.getContent()) != null && (v4 = StringsKt.toIntOrNull((String)v4)) != null) {
                                v5 = v4.intValue();
                            } else {
                                v6 = StringsKt.toIntOrNull((String)StringsKt.substringAfter((String)var8_14.getId(), (char)':', (String)""));
                                if (v6 == null) break;
                                v5 = v6;
                            }
                            var12_21 = v5;
                            var9_18 = var2_2;
                            var11_7 = var9_18.get((Object)var10_4 /* !! */ );
                            if (var11_7 == null) {
                                var8_14 = new toLegacyDelta.MutableDelta(null, null, 3);
                                var9_18.put(var10_4 /* !! */ , var8_14);
                                v7 = var8_14;
                            } else {
                                v7 = var11_7;
                            }
                            var8_14 = (toLegacyDelta.MutableDelta)v7;
                            if (Intrinsics.areEqual((Object)var7_12.getOperation(), (Object)"delete")) {
                                ((Collection)var8_14.getRemoved()).add(var12_21);
                                break;
                            }
                            ((Collection)var8_14.getAdded()).add(new ListItemDto(var12_21, var7_12.getRecordedAt()));
                            break;
                        }
                        case 2: {
                            var9_18 = var8_14.getAttributes();
                            if (Intrinsics.areEqual((Object)var7_12.getOperation(), (Object)"delete")) {
                                if (Intrinsics.areEqual((Object)var8_14.getType(), (Object)"anime-progress")) {
                                    v8 = StringsKt.toIntOrNull((String)var8_14.getId());
                                    if (v8 == null) {
                                        break;
                                    }
                                    var10_5 = v8;
                                    var12_22 = var5_10;
                                    v9 = var9_18;
                                    if (v9 == null || (v9 = (JsonElement)v9.get((Object)"deleted_at")) == null || (v9 = JsonElementKt.getJsonPrimitive((JsonElement)v9)) == null || (v9 = v9.getContent()) == null) {
                                        v9 = var7_12.getRecordedAt();
                                    }
                                    var12_22.add(new ProgressDeletionDto(var10_5, (String)v9));
                                    break;
                                }
                                v10 = StringsKt.toIntOrNull((String)var8_14.getId());
                                if (v10 != null) {
                                    var8_15 = ((Number)v10).intValue();
                                    ((Collection)var4_9).add(var8_15);
                                }
                                break;
                            }
                            if (var9_18 == null) break;
                            if (Intrinsics.areEqual((Object)var8_14.getType(), (Object)"anime-progress")) {
                                v11 = (JsonElement)var9_18.get((Object)"episode_id");
                                if (v11 == null || (v11 = JsonElementKt.getJsonPrimitive((JsonElement)v11)) == null || (v11 = v11.getContent()) == null || (v11 = StringsKt.toIntOrNull((String)v11)) == null) break;
                                v12 = v11.intValue();
                            } else {
                                v13 = StringsKt.toIntOrNull((String)var8_14.getId());
                                if (v13 == null) break;
                                v12 = v13;
                            }
                            var10_6 = v12;
                            var12_23 = var3_3;
                            v14 = (JsonElement)var9_18.get((Object)"anime_id");
                            if (v14 == null || (v14 = JsonElementKt.getJsonPrimitive((JsonElement)v14)) == null || (v14 = v14.getContent()) == null || (v14 = StringsKt.toIntOrNull((String)v14)) == null) {
                                break;
                            }
                            v15 = (JsonElement)var9_18.get((Object)"episode_number");
                            if (v15 == null || (v15 = JsonElementKt.getJsonPrimitive((JsonElement)v15)) == null || (v15 = v15.getContent()) == null || (v15 = StringsKt.toIntOrNull((String)v15)) == null) {
                                break;
                            }
                            var7_12 = var7_12.getRecordedAt();
                            v16 = (JsonElement)var9_18.get((Object)"completed");
                            var8_16 = v16 != null && (v16 = JsonElementKt.getJsonPrimitive((JsonElement)v16)) != null && (v16 = JsonElementKt.getBooleanOrNull((JsonPrimitive)v16)) != null ? v16.booleanValue() : false;
                            v17 = (JsonElement)var9_18.get((Object)"duration_ms");
                            var42_20 = v17 != null && (v17 = JsonElementKt.getJsonPrimitive((JsonElement)v17)) != null && (v17 = v17.getContent()) != null && (v17 = StringsKt.toLongOrNull((String)v17)) != null ? v17.longValue() : 0L;
                            v18 = (JsonElement)var9_18.get((Object)"position_ms");
                            var44_24 = v18 != null && (v18 = JsonElementKt.getJsonPrimitive((JsonElement)v18)) != null && (v18 = v18.getContent()) != null && (v18 = StringsKt.toLongOrNull((String)v18)) != null ? v18.longValue() : 0L;
                            var9_19 = v15.intValue();
                            var10_6 = v14.intValue();
                            var12_23.add(new WatchProgressDto(var11_8, var10_6, var9_19, var44_24, var42_20, var8_16, (String)var7_12));
                        }
                    }
                }
                return new SyncListsDeltaDto(KawaiiApiService.toLegacyDelta$delta(var2_2, "favorites"), KawaiiApiService.toLegacyDelta$delta(var2_2, "watching"), KawaiiApiService.toLegacyDelta$delta(var2_2, "viewed"), KawaiiApiService.toLegacyDelta$delta(var2_2, "watch_later"), var3_3, var4_9, var5_10, var1_1.getMeta().getNextCursor(), var1_1.getMeta().getHasMore());
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object restoreFromApp(String token, ReverseSyncPayload payload, Continuation<? super Unit> $completion) {
        if (!($completion instanceof restoreFromApp.1)) ** GOTO lbl-1000
        var14_4 = $completion;
        if ((var14_4.label & -2147483648) != 0) {
            var14_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                Object L$7;
                Object L$8;
                /* synthetic */ Object result;
                private /* synthetic */ KawaiiApiService this$0;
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
                    return this.this$0.restoreFromApp(null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var15_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$restoreFromApp_u24lambda_u240 = var4_6 = CollectionsKt.createListBuilder();
                var6_8 = payload.getFavorites();
                for (T var8_10 : var6_8) {
                    it = (ReverseSyncListItem)var8_10;
                    $this$restoreFromApp_u24lambda_u240.add(new ApiRestoreListItemDto("favorites", it.getId()));
                }
                var6_8 = payload.getViews();
                for (T var8_10 : var6_8) {
                    it = (ReverseSyncListItem)var8_10;
                    $this$restoreFromApp_u24lambda_u240.add(new ApiRestoreListItemDto("viewed", it.getId()));
                }
                var6_8 = payload.getWatching();
                for (T var8_10 : var6_8) {
                    it = (ReverseSyncListItem)var8_10;
                    $this$restoreFromApp_u24lambda_u240.add(new ApiRestoreListItemDto("watching", it.getId()));
                }
                var6_8 = payload.getWatchlater();
                for (T var8_10 : var6_8) {
                    it = (ReverseSyncListItem)var8_10;
                    $this$restoreFromApp_u24lambda_u240.add(new ApiRestoreListItemDto("watch_later", it.getId()));
                }
                lists = CollectionsKt.build((List)var4_6);
                var4_6 = this.client;
                urlString$iv = "https://apiv2.kawaiianimes.app/api/me/library";
                $this$put$iv$iv = $this$put$iv;
                builder$iv$iv = new HttpRequestBuilder();
                builder$iv$iv.setMethod(HttpMethod.Put);
                $this$put_u24lambda_u240$iv = builder$iv$iv;
                HttpRequestKt.url((HttpRequestBuilder)$this$put_u24lambda_u240$iv, (String)urlString$iv);
                $this$restoreFromApp_u24lambda_u241 = $this$put_u24lambda_u240$iv;
                UtilsKt.header((HttpMessageBuilder)((HttpMessageBuilder)$this$restoreFromApp_u24lambda_u241), (String)"Authorization", (Object)("Bearer " + token));
                HttpMessagePropertiesKt.contentType((HttpMessageBuilder)((HttpMessageBuilder)$this$restoreFromApp_u24lambda_u241), (ContentType)ContentType.Application.INSTANCE.getJson());
                var9_11 = payload.getProgress();
                var10_12 = lists;
                var11_13 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    item$iv$iv /* !! */  = (ReverseSyncProgress)item$iv$iv /* !! */ ;
                    var13_15 = destination$iv$iv;
                    var13_15.add(new ApiRestoreProgressDto(progress.getEpisodeId(), progress.getAnimeId(), String.valueOf(progress.getEpisodeNumber()), progress.getPositionMs(), progress.getDurationMs(), progress.getCompleted()));
                }
                destination$iv$iv = (List)destination$iv$iv;
                body$iv = new ApiRestoreLibraryRequestDto(var10_12, (List<ApiRestoreProgressDto>)destination$iv$iv);
                $this$setBody$iv.setBody((Object)body$iv);
                var10_12 = $this$setBody$iv;
                var12_14 = Reflection.getOrCreateKotlinClass(ApiRestoreLibraryRequestDto.class);
                try {
                    $this$setBody$iv = Reflection.typeOf(ApiRestoreLibraryRequestDto.class);
                }
                catch (Throwable v0) {
                    $this$setBody$iv = null;
                }
                body$iv = var12_14;
                var10_12.setBodyType(new TypeInfo((KClass)body$iv, false, $this$setBody$iv));
                builder$iv$iv.setMethod(HttpMethod.Put);
                $this$setBody$iv = $this$put$iv$iv;
                builder$iv$iv$iv = builder$iv$iv;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_3);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$put$iv);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)urlString$iv);
                $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)$this$put$iv$iv);
                $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv);
                $continuation.L$7 = SpillingKt.nullOutSpilledVariable((Object)$this$request$iv$iv$iv);
                $continuation.L$8 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv);
                $continuation.label = 1;
                if (new HttpStatement(builder$iv$iv$iv, (HttpClient)$this$request$iv$iv$iv).execute((Continuation)$continuation) == var15_5) {
                    return var15_5;
                }
                ** GOTO lbl106
            }
            case 1: {
                (HttpRequestBuilder)$continuation.L$8;
                (HttpClient)$continuation.L$7;
                (HttpRequestBuilder)$continuation.L$6;
                (HttpClient)$continuation.L$5;
                (String)$continuation.L$4;
                (HttpClient)$continuation.L$3;
                (List)$continuation.L$2;
                (ReverseSyncPayload)$continuation.L$1;
                (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var3_3);
lbl106:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    public final Object addFavorite$3a0a37ce(String token, int animeId, Continuation<? super String> $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return this.addToList((String)var1_1, "favorites", (int)var2_2, (Continuation<? super String>)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    public final Object removeFavorite$3a0a37ce(String token, int animeId, Continuation<? super Unit> $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        Object object = this.removeFromList((String)var1_1, "favorites", (int)var2_2, (Continuation<? super Unit>)var3_3);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public final Object addView$3a0a37ce(String token, int animeId, Continuation<? super String> $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return this.addToList((String)var1_1, "viewed", (int)var2_2, (Continuation<? super String>)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    public final Object removeView$3a0a37ce(String token, int animeId, Continuation<? super Unit> $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        Object object = this.removeFromList((String)var1_1, "viewed", (int)var2_2, (Continuation<? super Unit>)var3_3);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public final Object addWatching$3a0a37ce(String token, int animeId, Continuation<? super String> $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return this.addToList((String)var1_1, "watching", (int)var2_2, (Continuation<? super String>)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    public final Object removeWatching$3a0a37ce(String token, int animeId, Continuation<? super Unit> $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        Object object = this.removeFromList((String)var1_1, "watching", (int)var2_2, (Continuation<? super Unit>)var3_3);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public final Object addWatchlater$3a0a37ce(String token, int animeId, Continuation<? super String> $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return this.addToList((String)var1_1, "watch_later", (int)var2_2, (Continuation<? super String>)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    public final Object removeWatchlater$3a0a37ce(String token, int animeId, Continuation<? super Unit> $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        Object object = this.removeFromList((String)var1_1, "watch_later", (int)var2_2, (Continuation<? super Unit>)var3_3);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    private final Object addToList(String token, String list, int animeId, Continuation<? super String> $completion) {
        if (!($completion instanceof addToList.1)) ** GOTO lbl-1000
        var11_5 = $completion;
        if ((var11_5.label & -2147483648) != 0) {
            var11_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                Object L$7;
                KawaiiApiService L$8$5f790d9c;
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ KawaiiApiService this$0;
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
                    return KawaiiApiService.access$addToList(this.this$0, null, null, 0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var12_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = this;
                var6_7 = v0.client;
                var7_9 = "https://apiv2.kawaiianimes.app/api/me/lists/" + list + "/" + animeId;
                var10_10 = v0;
                $this$put$iv$iv = $this$put$iv;
                builder$iv$iv = new HttpRequestBuilder();
                builder$iv$iv.setMethod(HttpMethod.Put);
                $this$put_u24lambda_u240$iv = builder$iv$iv;
                HttpRequestKt.url((HttpRequestBuilder)$this$put_u24lambda_u240$iv, (String)urlString$iv);
                UtilsKt.header((HttpMessageBuilder)((HttpMessageBuilder)$this$put_u24lambda_u240$iv), (String)"Authorization", (Object)("Bearer " + token));
                builder$iv$iv.setMethod(HttpMethod.Put);
                $this$put_u24lambda_u240$iv = $this$put$iv$iv;
                builder$iv$iv$iv = builder$iv$iv;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)token);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)list);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)$this$put$iv);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)urlString$iv);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)$this$put$iv$iv);
                $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv);
                $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)$this$request$iv$iv$iv);
                $continuation.L$7 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv);
                $continuation.L$8$5f790d9c = var10_10;
                $continuation.I$0 = animeId;
                $continuation.label = 1;
                v1 = new HttpStatement(builder$iv$iv$iv, (HttpClient)$this$request$iv$iv$iv).execute((Continuation)$continuation);
                if (v1 == var12_6) {
                    return var12_6;
                }
                ** GOTO lbl59
            }
            case 1: {
                animeId = $continuation.I$0;
                var10_10 = $continuation.L$8$5f790d9c;
                (HttpRequestBuilder)$continuation.L$7;
                (HttpClient)$continuation.L$6;
                (HttpRequestBuilder)$continuation.L$5;
                (HttpClient)$continuation.L$4;
                (String)$continuation.L$3;
                (HttpClient)$continuation.L$2;
                list = (String)$continuation.L$1;
                token = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var4_4);
                v1 = var4_4;
lbl59:
                // 2 sources

                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.L$8$5f790d9c = null;
                $continuation.I$0 = var3_3;
                $continuation.label = 2;
                v2 = var10_10.decodeDocument((HttpResponse)v1, (KSerializer<T>)ApiLibraryMutationDto.Companion.serializer(), (Continuation<? super ApiDocument<T>>)$continuation);
                if (v2 == var12_6) {
                    return var12_6;
                }
                ** GOTO lbl83
            }
            case 2: {
                $continuation.I$0;
                (String)$continuation.L$1;
                (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var4_4);
                v2 = var4_4;
lbl83:
                // 2 sources

                var1_1 = (ApiLibraryMutationDto)((ApiDocument)v2).getData();
                v3 = StringsKt.toLongOrNull((String)var1_1.getRevision());
                if (v3 == null) {
                    var4_4 = "Missing server revision";
                    throw new IllegalArgumentException(var4_4.toString());
                }
                epoch = ((Number)v3).longValue();
                if (!(epoch >= 0L)) {
                    var4_4 = "Invalid server revision";
                    throw new IllegalArgumentException(var4_4.toString());
                }
                return TimeProviderKt.formatUtcMillis(epoch * 1000L);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object removeFromList(String token, String list, int animeId, Continuation<? super Unit> $completion) {
        if (!($completion instanceof removeFromList.1)) ** GOTO lbl-1000
        var10_5 = $completion;
        if ((var10_5.label & -2147483648) != 0) {
            var10_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                Object L$7;
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ KawaiiApiService this$0;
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
                    return KawaiiApiService.access$removeFromList(this.this$0, null, null, 0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var11_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $result = this.client;
                urlString$iv = "https://apiv2.kawaiianimes.app/api/me/lists/" + list + "/" + animeId;
                $this$delete$iv$iv = $this$delete$iv;
                builder$iv$iv = new HttpRequestBuilder();
                builder$iv$iv.setMethod(HttpMethod.Delete);
                $this$delete_u24lambda_u240$iv = builder$iv$iv;
                HttpRequestKt.url((HttpRequestBuilder)$this$delete_u24lambda_u240$iv, (String)urlString$iv);
                UtilsKt.header((HttpMessageBuilder)((HttpMessageBuilder)$this$delete_u24lambda_u240$iv), (String)"Authorization", (Object)("Bearer " + token));
                builder$iv$iv.setMethod(HttpMethod.Delete);
                $this$delete_u24lambda_u240$iv = $this$delete$iv$iv;
                builder$iv$iv$iv = builder$iv$iv;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)$this$delete$iv);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)urlString$iv);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)$this$delete$iv$iv);
                $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv);
                $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)$this$request$iv$iv$iv);
                $continuation.L$7 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv);
                $continuation.I$0 = var3_3;
                $continuation.label = 1;
                if (new HttpStatement(builder$iv$iv$iv, (HttpClient)$this$request$iv$iv$iv).execute((Continuation)$continuation) == var11_6) {
                    return var11_6;
                }
                ** GOTO lbl56
            }
            case 1: {
                $continuation.I$0;
                (HttpRequestBuilder)$continuation.L$7;
                (HttpClient)$continuation.L$6;
                (HttpRequestBuilder)$continuation.L$5;
                (HttpClient)$continuation.L$4;
                (String)$continuation.L$3;
                (HttpClient)$continuation.L$2;
                (String)$continuation.L$1;
                (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var4_4);
lbl56:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object updateProgress(String token, int episodeId, int animeId, int episodeNumber, long positionMs, long durationMs, boolean completed, String updatedAt, Continuation<? super WatchProgress> $completion) {
        if (!($completion instanceof updateProgress.1)) ** GOTO lbl-1000
        var19_10 = $completion;
        if ((var19_10.label & -2147483648) != 0) {
            var19_10.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                Object L$7;
                KawaiiApiService L$8$5f790d9c;
                int I$0;
                int I$1;
                int I$2;
                long J$0;
                long J$1;
                boolean Z$0;
                /* synthetic */ Object result;
                private /* synthetic */ KawaiiApiService this$0;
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
                    return this.this$0.updateProgress(null, 0, 0, 0, 0L, 0L, false, null, (Continuation<? super WatchProgress>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var20_11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = this;
                $result = v0.client;
                var12_12 = "https://apiv2.kawaiianimes.app/api/me/progress";
                var18_13 = v0;
                $this$put$iv$iv = $this$put$iv;
                builder$iv$iv = new HttpRequestBuilder();
                builder$iv$iv.setMethod(HttpMethod.Put);
                $this$put_u24lambda_u240$iv = builder$iv$iv;
                HttpRequestKt.url((HttpRequestBuilder)$this$put_u24lambda_u240$iv, (String)urlString$iv);
                $this$updateProgress_u24lambda_u240 = $this$put_u24lambda_u240$iv;
                UtilsKt.header((HttpMessageBuilder)((HttpMessageBuilder)$this$updateProgress_u24lambda_u240), (String)"Authorization", (Object)("Bearer " + token));
                HttpMessagePropertiesKt.contentType((HttpMessageBuilder)((HttpMessageBuilder)$this$updateProgress_u24lambda_u240), (ContentType)ContentType.Application.INSTANCE.getJson());
                body$iv = new ApiRestoreProgressDto(episodeId, animeId, String.valueOf(episodeNumber), positionMs, durationMs, completed != false);
                $this$setBody$iv /* !! */ .setBody((Object)body$iv);
                var17_18 = $this$setBody$iv /* !! */ ;
                $this$setBody$iv /* !! */  = Reflection.getOrCreateKotlinClass(ApiRestoreProgressDto.class);
                try {
                    body$iv = Reflection.typeOf(ApiRestoreProgressDto.class);
                }
                catch (Throwable v1) {
                    body$iv = null;
                }
                v2 = $this$setBody$iv /* !! */ ;
                $this$setBody$iv /* !! */  = body$iv;
                body$iv = v2;
                var17_18.setBodyType(new TypeInfo((KClass)body$iv, false, (KType)$this$setBody$iv /* !! */ ));
                builder$iv$iv.setMethod(HttpMethod.Put);
                $this$setBody$iv /* !! */  = $this$put$iv$iv;
                builder$iv$iv$iv = builder$iv$iv;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)token);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)updatedAt);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)$this$put$iv);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)urlString$iv);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)$this$put$iv$iv);
                $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv);
                $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)$this$request$iv$iv$iv);
                $continuation.L$7 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv);
                $continuation.L$8$5f790d9c = var18_13;
                $continuation.I$0 = episodeId;
                $continuation.I$1 = animeId;
                $continuation.I$2 = episodeNumber;
                $continuation.J$0 = positionMs;
                $continuation.J$1 = durationMs;
                $continuation.Z$0 = completed;
                $continuation.label = 1;
                v3 = new HttpStatement(builder$iv$iv$iv, (HttpClient)$this$request$iv$iv$iv).execute((Continuation)$continuation);
                if (v3 == var20_11) {
                    return var20_11;
                }
                ** GOTO lbl84
            }
            case 1: {
                completed = $continuation.Z$0;
                durationMs = $continuation.J$1;
                positionMs = $continuation.J$0;
                episodeNumber = $continuation.I$2;
                animeId = $continuation.I$1;
                episodeId = $continuation.I$0;
                var18_13 = $continuation.L$8$5f790d9c;
                (HttpRequestBuilder)$continuation.L$7;
                (HttpClient)$continuation.L$6;
                (HttpRequestBuilder)$continuation.L$5;
                (HttpClient)$continuation.L$4;
                (String)$continuation.L$3;
                (HttpClient)$continuation.L$2;
                updatedAt = (String)$continuation.L$1;
                token = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$this$put$iv);
                v3 = $this$put$iv;
lbl84:
                // 2 sources

                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)updatedAt);
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.L$8$5f790d9c = null;
                $continuation.I$0 = var2_2;
                $continuation.I$1 = var3_3;
                $continuation.I$2 = episodeNumber;
                $continuation.J$0 = positionMs;
                $continuation.J$1 = durationMs;
                $continuation.Z$0 = completed;
                $continuation.label = 2;
                v4 = var18_13.decodeDocument((HttpResponse)v3, (KSerializer<T>)ApiLibraryMutationDto.Companion.serializer(), (Continuation<? super ApiDocument<T>>)$continuation);
                if (v4 == var20_11) {
                    return var20_11;
                }
                ** GOTO lbl123
            }
            case 2: {
                $continuation.Z$0;
                $continuation.J$1;
                $continuation.J$0;
                $continuation.I$2;
                $continuation.I$1;
                $continuation.I$0;
                (String)$continuation.L$1;
                (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$this$put$iv);
                v4 = $this$put$iv;
lbl123:
                // 2 sources

                var1_1 = (ApiLibraryMutationDto)((ApiDocument)v4).getData();
                v5 = var1_1.getProgress();
                if (v5 == null) {
                    var1_1 = "Missing confirmed server progress";
                    throw new IllegalArgumentException(var1_1.toString());
                }
                p = v5;
                if (!(StringsKt.isBlank((CharSequence)v5.getUpdatedAt()) == false)) {
                    var1_1 = "Missing server timestamp";
                    throw new IllegalArgumentException(var1_1.toString());
                }
                return new WatchProgress(Integer.parseInt(p.getEpisodeId()), Integer.parseInt(p.getAnimeId()), Integer.parseInt(p.getEpisodeNumber()), p.getPositionMs(), p.getDurationMs(), p.getCompleted(), p.getUpdatedAt());
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    public final Object deleteAnimeProgress(String token, int animeId, Continuation<? super Unit> $completion) {
        if (!($completion instanceof deleteAnimeProgress.1)) ** GOTO lbl-1000
        var9_4 = $completion;
        if ((var9_4.label & -2147483648) != 0) {
            var9_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ KawaiiApiService this$0;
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
                    return this.this$0.deleteAnimeProgress(null, 0, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $result = this.client;
                urlString$iv = "https://apiv2.kawaiianimes.app/api/me/progress/animes/" + animeId;
                $this$delete$iv$iv = $this$delete$iv;
                builder$iv$iv = new HttpRequestBuilder();
                builder$iv$iv.setMethod(HttpMethod.Delete);
                $this$delete_u24lambda_u240$iv = builder$iv$iv;
                HttpRequestKt.url((HttpRequestBuilder)$this$delete_u24lambda_u240$iv, (String)urlString$iv);
                UtilsKt.header((HttpMessageBuilder)((HttpMessageBuilder)$this$delete_u24lambda_u240$iv), (String)"Authorization", (Object)("Bearer " + token));
                builder$iv$iv.setMethod(HttpMethod.Delete);
                $this$delete_u24lambda_u240$iv = $this$delete$iv$iv;
                builder$iv$iv$iv = builder$iv$iv;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var3_3);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)urlString$iv);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$delete$iv$iv);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv);
                $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)$this$request$iv$iv$iv);
                $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv);
                $continuation.I$0 = var2_2;
                $continuation.label = 1;
                if (new HttpStatement(builder$iv$iv$iv, (HttpClient)$this$request$iv$iv$iv).execute((Continuation)$continuation) == var10_5) {
                    return var10_5;
                }
                ** GOTO lbl53
            }
            case 1: {
                $continuation.I$0;
                (HttpRequestBuilder)$continuation.L$6;
                (HttpClient)$continuation.L$5;
                (HttpRequestBuilder)$continuation.L$4;
                (HttpClient)$continuation.L$3;
                (String)$continuation.L$2;
                (HttpClient)$continuation.L$1;
                (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var3_3);
lbl53:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    public final Object getPointsStatus(String token, Continuation<? super PointsResponseDto> $completion) {
        if (!($completion instanceof getPointsStatus.1)) ** GOTO lbl-1000
        var10_3 = $completion;
        if ((var10_3.label & -2147483648) != 0) {
            var10_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                Object L$7;
                KawaiiApiService L$8$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ KawaiiApiService this$0;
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
                    return this.this$0.getPointsStatus(null, (Continuation<? super PointsResponseDto>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = this;
                $result = v0.client;
                var3_5 = "https://apiv2.kawaiianimes.app/api/me/points";
                var9_6 = v0;
                var5_8 = $this$get$iv$iv = $this$get$iv;
                $this$get_u24lambda_u240$iv = var6_9 = new HttpRequestBuilder();
                HttpRequestKt.url((HttpRequestBuilder)var6_9, (String)urlString$iv);
                UtilsKt.header((HttpMessageBuilder)((HttpMessageBuilder)$this$get_u24lambda_u240$iv), (String)"Authorization", (Object)("Bearer " + token));
                builder$iv$iv$iv.setMethod(HttpMethod.Get);
                $this$get_u24lambda_u240$iv = $this$get$iv$iv$iv;
                builder$iv$iv$iv$iv = builder$iv$iv$iv;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)token);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_5);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$get$iv$iv);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)$this$get$iv$iv$iv);
                $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv);
                $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)$this$request$iv$iv$iv$iv);
                $continuation.L$7 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv$iv);
                $continuation.L$8$5f790d9c = var9_6;
                $continuation.label = 1;
                v1 = new HttpStatement((HttpRequestBuilder)builder$iv$iv$iv$iv, (HttpClient)$this$request$iv$iv$iv$iv).execute((Continuation)$continuation);
                if (v1 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl56
            }
            case 1: {
                var9_6 = $continuation.L$8$5f790d9c;
                (HttpRequestBuilder)$continuation.L$7;
                (HttpClient)$continuation.L$6;
                (HttpRequestBuilder)$continuation.L$5;
                (HttpClient)$continuation.L$4;
                (HttpClient)$continuation.L$3;
                (String)$continuation.L$2;
                (HttpClient)$continuation.L$1;
                token = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var2_2);
                v1 = var2_2;
lbl56:
                // 2 sources

                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.L$8$5f790d9c = null;
                $continuation.label = 2;
                v2 = var9_6.decodeDocument((HttpResponse)v1, (KSerializer<T>)ApiPointWalletDto.Companion.serializer(), (Continuation<? super ApiDocument<T>>)$continuation);
                if (v2 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl75
            }
            case 2: {
                (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var2_2);
                v2 = var2_2;
lbl75:
                // 2 sources

                var1_1 = (ApiDocument)v2;
                return KawaiiApiService.toLegacy((ApiPointWalletDto)var1_1.getData());
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    public final Object earnPoint(String token, Continuation<? super PointsResponseDto> $completion) {
        if (!($completion instanceof earnPoint.1)) ** GOTO lbl-1000
        var10_3 = $completion;
        if ((var10_3.label & -2147483648) != 0) {
            var10_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                Object L$7;
                KawaiiApiService L$8$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ KawaiiApiService this$0;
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
                    return this.this$0.earnPoint(null, (Continuation<? super PointsResponseDto>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = token;
                $continuation.label = 1;
                throw new IllegalStateException("Los puntos se consiguen viendo anuncios desde Android.".toString());
            }
            case 1: {
                token = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                proof = (String)$result;
                v0 = this;
                $result = v0.client;
                var4_6 = "https://apiv2.kawaiianimes.app/api/me/points/rewards";
                var9_7 = v0;
                $this$post$iv$iv = $this$post$iv;
                builder$iv$iv = new HttpRequestBuilder();
                builder$iv$iv.setMethod(HttpMethod.Post);
                $this$post_u24lambda_u240$iv = builder$iv$iv;
                HttpRequestKt.url((HttpRequestBuilder)$this$post_u24lambda_u240$iv, (String)urlString$iv);
                $this$earnPoint_u24lambda_u240 = $this$post_u24lambda_u240$iv;
                UtilsKt.header((HttpMessageBuilder)((HttpMessageBuilder)$this$earnPoint_u24lambda_u240), (String)"Authorization", (Object)("Bearer " + token));
                UtilsKt.header((HttpMessageBuilder)((HttpMessageBuilder)$this$earnPoint_u24lambda_u240), (String)"X-Kawaii-Point-Reward", (Object)proof);
                builder$iv$iv.setMethod(HttpMethod.Post);
                $this$earnPoint_u24lambda_u240 = $this$post$iv$iv;
                builder$iv$iv$iv = builder$iv$iv;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)token);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)proof);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_4);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)urlString$iv);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)$this$post$iv$iv);
                $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv);
                $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)$this$request$iv$iv$iv);
                $continuation.L$7 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv);
                $continuation.L$8$5f790d9c = var9_7;
                $continuation.label = 2;
                v1 = new HttpStatement(builder$iv$iv$iv, (HttpClient)$this$request$iv$iv$iv).execute((Continuation)$continuation);
                if (v1 == var11_5) {
                    return var11_5;
                }
                ** GOTO lbl66
            }
            case 2: {
                var9_7 = $continuation.L$8$5f790d9c;
                (HttpRequestBuilder)$continuation.L$7;
                (HttpClient)$continuation.L$6;
                (HttpRequestBuilder)$continuation.L$5;
                (HttpClient)$continuation.L$4;
                (String)$continuation.L$3;
                (HttpClient)$continuation.L$2;
                proof = (String)$continuation.L$1;
                token = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var3_4);
                v1 = var3_4;
lbl66:
                // 2 sources

                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.L$8$5f790d9c = null;
                $continuation.label = 3;
                v2 = var9_7.decodeDocument((HttpResponse)v1, (KSerializer<T>)ApiPointWalletDto.Companion.serializer(), (Continuation<? super ApiDocument<T>>)$continuation);
                if (v2 == var11_5) {
                    return var11_5;
                }
                ** GOTO lbl87
            }
            case 3: {
                (String)$continuation.L$1;
                (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var3_4);
                v2 = var3_4;
lbl87:
                // 2 sources

                var1_1 = (ApiDocument)v2;
                return KawaiiApiService.toLegacy((ApiPointWalletDto)var1_1.getData());
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    public final Object spendPoint(String token, Continuation<? super PointsResponseDto> $completion) {
        if (!($completion instanceof spendPoint.1)) ** GOTO lbl-1000
        var9_3 = $completion;
        if ((var9_3.label & -2147483648) != 0) {
            var9_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                KawaiiApiService L$7$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ KawaiiApiService this$0;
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
                    return this.this$0.spendPoint(null, (Continuation<? super PointsResponseDto>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = this;
                $result = v0.client;
                var3_5 = "https://apiv2.kawaiianimes.app/api/me/points/spends";
                var8_6 = v0;
                $this$post$iv$iv = $this$post$iv;
                builder$iv$iv = new HttpRequestBuilder();
                builder$iv$iv.setMethod(HttpMethod.Post);
                $this$post_u24lambda_u240$iv = builder$iv$iv;
                HttpRequestKt.url((HttpRequestBuilder)$this$post_u24lambda_u240$iv, (String)urlString$iv);
                UtilsKt.header((HttpMessageBuilder)((HttpMessageBuilder)$this$post_u24lambda_u240$iv), (String)"Authorization", (Object)("Bearer " + token));
                builder$iv$iv.setMethod(HttpMethod.Post);
                $this$post_u24lambda_u240$iv = $this$post$iv$iv;
                builder$iv$iv$iv = builder$iv$iv;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)token);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_5);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$post$iv$iv);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv);
                $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)$this$request$iv$iv$iv);
                $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv);
                $continuation.L$7$5f790d9c = var8_6;
                $continuation.label = 1;
                v1 = new HttpStatement(builder$iv$iv$iv, (HttpClient)$this$request$iv$iv$iv).execute((Continuation)$continuation);
                if (v1 == var10_4) {
                    return var10_4;
                }
                ** GOTO lbl55
            }
            case 1: {
                var8_6 = $continuation.L$7$5f790d9c;
                (HttpRequestBuilder)$continuation.L$6;
                (HttpClient)$continuation.L$5;
                (HttpRequestBuilder)$continuation.L$4;
                (HttpClient)$continuation.L$3;
                (String)$continuation.L$2;
                (HttpClient)$continuation.L$1;
                token = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var2_2);
                v1 = var2_2;
lbl55:
                // 2 sources

                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7$5f790d9c = null;
                $continuation.label = 2;
                v2 = var8_6.decodeDocument((HttpResponse)v1, (KSerializer<T>)ApiPointWalletDto.Companion.serializer(), (Continuation<? super ApiDocument<T>>)$continuation);
                if (v2 == var10_4) {
                    return var10_4;
                }
                ** GOTO lbl73
            }
            case 2: {
                (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var2_2);
                v2 = var2_2;
lbl73:
                // 2 sources

                var1_1 = (ApiDocument)v2;
                return KawaiiApiService.toLegacy((ApiPointWalletDto)var1_1.getData());
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final AuthResponseDto toLegacy(ApiSessionResource $this$toLegacy) {
        void var1_1;
        return this.toLegacy(var1_1.getAttributes());
    }

    /*
     * Unable to fully structure code
     */
    private final <T> Object decodeDocument(HttpResponse $this$decodeDocument, KSerializer<T> serializer, Continuation<? super ApiDocument<T>> $completion) {
        if (!($completion instanceof decodeDocument.1)) ** GOTO lbl-1000
        var6_4 = $completion;
        if ((var6_4.label & -2147483648) != 0) {
            var6_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, (Continuation<? super decodeDocument.1>)var3_3){
                Object L$0;
                Object L$1;
                Json L$2$5f790d9c;
                DeserializationStrategy L$3$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ KawaiiApiService this$0;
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
                    return KawaiiApiService.access$decodeDocument(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var7_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var4_7 = (DeserializationStrategy)ApiDocument.Companion.serializer(serializer);
                var3_3 = KawaiiApiService.lenientJson;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.L$2$5f790d9c = var3_3;
                $continuation.L$3$5f790d9c = var4_7;
                $continuation.label = 1;
                v0 = HttpResponseKt.bodyAsText$default((HttpResponse)$this$decodeDocument, null, $continuation, (int)1, null);
                if (v0 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl32
            }
            case 1: {
                var4_7 = $continuation.L$3$5f790d9c;
                var3_3 = $continuation.L$2$5f790d9c;
                (KSerializer)$continuation.L$1;
                (HttpResponse)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl32:
                // 2 sources

                var1_1 = v0;
                return var3_3.decodeFromString(var4_7, (String)var1_1);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final AuthResponseDto toLegacy(ApiSessionAttributes $this$toLegacy) {
        void var1_1;
        return new AuthResponseDto($this$toLegacy.getAccessToken(), KawaiiApiService.toLegacy($this$toLegacy.getUser()), var1_1.getPreviousSessionsClosed());
    }

    private static UserDto toLegacy(ApiUserDto $this$toLegacy) {
        ApiUserDto apiUserDto;
        Integer n = $this$toLegacy.getPoints();
        return new UserDto(Integer.parseInt($this$toLegacy.getId()), $this$toLegacy.getName(), $this$toLegacy.getEmail(), $this$toLegacy.getAvatarUrl(), Intrinsics.areEqual((Object)$this$toLegacy.getPremium(), (Object)Boolean.TRUE) ? 1 : 0, n != null ? n : 0, null, null, apiUserDto.getAppearance().normalized(), 192);
    }

    private static PointsResponseDto toLegacy(ApiPointWalletDto $this$toLegacy) {
        ApiPointWalletDto apiPointWalletDto;
        int n = $this$toLegacy.getCooldownSeconds();
        int n2 = $this$toLegacy.getDailyLimit();
        int n3 = $this$toLegacy.getEarnedToday();
        int n4 = $this$toLegacy.getRemainingToday();
        int n5 = $this$toLegacy.getConsecutiveAds();
        int n6 = $this$toLegacy.getMaxConsecutiveAds();
        int n7 = apiPointWalletDto.getBalance();
        return new PointsResponseDto(null, n7, n, n2, n3, n4, n5, n6);
    }

    /*
     * WARNING - void declaration
     */
    private static SyncListsDeltaDto toLegacyDelta(ApiAccountChangesDto $this$toLegacyDelta) {
        ApiAccountChangesDto apiAccountChangesDto;
        void var3_3;
        void var2_2;
        void var1_1;
        Map lists = new LinkedHashMap();
        List progress = new ArrayList();
        List deletedProgress = new ArrayList();
        List progressDeletions = new ArrayList();
        Object object = $this$toLegacyDelta.getData();
        object = object.iterator();
        while (object.hasNext()) {
            Object object2 = object.next();
            object2 = (ApiAccountChangeDto)object2;
            ApiAccountChangeAttributesDto attributes = ((ApiAccountChangeDto)object2).getAttributes();
            ApiAccountChangeResourceDto resource = attributes.getResource();
            switch (resource.getType()) {
                @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000+\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B'\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u00a2\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u00c6\u0003J.\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u000fJ\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0006H\u00d6\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015H\u00d6\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n\u00a8\u0006\u0016"}, d2={"com/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$toLegacyDelta$MutableDelta", "", "added", "", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ListItemDto;", "removed", "", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getAdded", "()Ljava/util/List;", "getRemoved", "component1", "component2", "copy", "(Ljava/util/List;Ljava/util/List;)Lcom/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$toLegacyDelta$MutableDelta;", "equals", "", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp"})
                public final class MutableDelta {
                    private final List<ListItemDto> added;
                    private final List<Integer> removed;

                    /*
                     * WARNING - void declaration
                     */
                    private MutableDelta(List<ListItemDto> added, List<Integer> removed) {
                        void var2_2;
                        void var1_1;
                        Intrinsics.checkNotNullParameter(added, (String)"added");
                        Intrinsics.checkNotNullParameter(removed, (String)"removed");
                        this.added = var1_1;
                        this.removed = var2_2;
                    }

                    public /* synthetic */ MutableDelta(List list, List list2, int n) {
                        list = new ArrayList<E>();
                        list2 = new ArrayList<E>();
                        this(list, list2);
                    }

                    public final List<ListItemDto> getAdded() {
                        return this.added;
                    }

                    public final List<Integer> getRemoved() {
                        return this.removed;
                    }

                    private List<ListItemDto> component1() {
                        return this.added;
                    }

                    private List<Integer> component2() {
                        return this.removed;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private static MutableDelta copy(List<ListItemDto> added, List<Integer> removed) {
                        void var1_1;
                        List<ListItemDto> list;
                        Intrinsics.checkNotNullParameter(added, (String)"added");
                        Intrinsics.checkNotNullParameter(removed, (String)"removed");
                        return new MutableDelta(list, (List<Integer>)var1_1);
                    }

                    private static /* synthetic */ MutableDelta copy$default$e15df76(MutableDelta object, List list, List list2, int n) {
                        if ((n & 1) != 0) {
                            list = ((MutableDelta)object).added;
                        }
                        if ((n & 2) != 0) {
                            list2 = ((MutableDelta)object).removed;
                        }
                        List<ListItemDto> list3 = list;
                        list = list2;
                        object = list3;
                        Intrinsics.checkNotNullParameter(list3, (String)"added");
                        Intrinsics.checkNotNullParameter(list, (String)"removed");
                        return new MutableDelta((List<ListItemDto>)object, list);
                    }

                    public final String toString() {
                        return "MutableDelta(added=" + this.added + ", removed=" + this.removed + ")";
                    }

                    public final int hashCode() {
                        int n = ((Object)this.added).hashCode();
                        n = n * 31 + ((Object)this.removed).hashCode();
                        return n;
                    }

                    public final boolean equals(Object other) {
                        MutableDelta mutableDelta;
                        if (this == other) {
                            return true;
                        }
                        if (!(other instanceof MutableDelta)) {
                            return false;
                        }
                        mutableDelta = mutableDelta;
                        if (!Intrinsics.areEqual(this.added, mutableDelta.added)) {
                            return false;
                        }
                        return Intrinsics.areEqual(this.removed, mutableDelta.removed);
                    }
                }
                case "anime-list": {
                    Object object3;
                    void $this$getOrPut$iv;
                    int n;
                    Object values;
                    Object object4 = values = resource.getAttributes();
                    if (values == null || (object4 = (JsonElement)object4.get((Object)"list")) == null || (object4 = JsonElementKt.getJsonPrimitive((JsonElement)object4)) == null || (object4 = object4.getContent()) == null) {
                        String string2;
                        String string3 = string2 = StringsKt.substringBefore((String)resource.getId(), (char)':', (String)"");
                        object4 = !StringsKt.isBlank((CharSequence)string2) ? string2 : null;
                        if (object4 == null) break;
                    }
                    Object list = object4;
                    Object object5 = values;
                    if (object5 != null && (object5 = (JsonElement)object5.get((Object)"anime_id")) != null && (object5 = JsonElementKt.getJsonPrimitive((JsonElement)object5)) != null && (object5 = object5.getContent()) != null && (object5 = StringsKt.toIntOrNull((String)object5)) != null) {
                        n = (Integer)object5;
                    } else {
                        Integer n2 = StringsKt.toIntOrNull((String)StringsKt.substringAfter((String)resource.getId(), (char)':', (String)""));
                        if (n2 == null) break;
                        n = n2;
                    }
                    int animeId = n;
                    values = lists;
                    Object key$iv = list;
                    Object value$iv = $this$getOrPut$iv.get(key$iv);
                    if (value$iv == null) {
                        MutableDelta answer$iv = new MutableDelta(null, null, 3);
                        $this$getOrPut$iv.put(key$iv, answer$iv);
                        object3 = answer$iv;
                    } else {
                        object3 = value$iv;
                    }
                    MutableDelta delta = (MutableDelta)object3;
                    if (Intrinsics.areEqual((Object)attributes.getOperation(), (Object)"delete")) {
                        ((Collection)delta.getRemoved()).add(animeId);
                        break;
                    }
                    ((Collection)delta.getAdded()).add(new ListItemDto(animeId, attributes.getRecordedAt()));
                    break;
                }
                case "watch-progress": 
                case "anime-progress": {
                    int n;
                    int n3;
                    void var7_7;
                    MutableDelta delta;
                    Object values = ((ApiAccountChangeResourceDto)((Object)delta)).getAttributes();
                    if (Intrinsics.areEqual((Object)attributes.getOperation(), (Object)"delete")) {
                        if (Intrinsics.areEqual((Object)((ApiAccountChangeResourceDto)((Object)delta)).getType(), (Object)"anime-progress")) {
                            Integer n4 = StringsKt.toIntOrNull((String)((ApiAccountChangeResourceDto)((Object)delta)).getId());
                            if (n4 == null) {
                                break;
                            }
                            int animeId = n4;
                            Collection collection = progressDeletions;
                            Object object6 = values;
                            if (object6 == null || (object6 = (JsonElement)object6.get((Object)"deleted_at")) == null || (object6 = JsonElementKt.getJsonPrimitive((JsonElement)object6)) == null || (object6 = object6.getContent()) == null) {
                                object6 = attributes.getRecordedAt();
                            }
                            collection.add(new ProgressDeletionDto(animeId, (String)object6));
                            break;
                        }
                        Integer n5 = StringsKt.toIntOrNull((String)((ApiAccountChangeResourceDto)((Object)delta)).getId());
                        if (n5 != null) {
                            int it = ((Number)n5).intValue();
                            ((Collection)deletedProgress).add(it);
                        }
                        break;
                    }
                    if (values == null) break;
                    if (Intrinsics.areEqual((Object)var7_7.getType(), (Object)"anime-progress")) {
                        Object object7 = (JsonElement)values.get((Object)"episode_id");
                        if (object7 == null || (object7 = JsonElementKt.getJsonPrimitive((JsonElement)object7)) == null || (object7 = object7.getContent()) == null || (object7 = StringsKt.toIntOrNull((String)object7)) == null) break;
                        n3 = (Integer)object7;
                    } else {
                        Integer n6 = StringsKt.toIntOrNull((String)var7_7.getId());
                        if (n6 == null) break;
                        n3 = n6;
                    }
                    int episodeId = n3;
                    Collection collection = progress;
                    Object object8 = (JsonElement)values.get((Object)"anime_id");
                    if (object8 == null || (object8 = JsonElementKt.getJsonPrimitive((JsonElement)object8)) == null || (object8 = object8.getContent()) == null || (object8 = StringsKt.toIntOrNull((String)object8)) == null) {
                        break;
                    }
                    Object object9 = (JsonElement)values.get((Object)"episode_number");
                    if (object9 == null || (object9 = JsonElementKt.getJsonPrimitive((JsonElement)object9)) == null || (object9 = object9.getContent()) == null || (object9 = StringsKt.toIntOrNull((String)object9)) == null) {
                        break;
                    }
                    object2 = attributes.getRecordedAt();
                    Object object10 = (JsonElement)values.get((Object)"completed");
                    boolean bl = object10 != null && (object10 = JsonElementKt.getJsonPrimitive((JsonElement)object10)) != null && (object10 = JsonElementKt.getBooleanOrNull((JsonPrimitive)object10)) != null ? (Boolean)object10 : false;
                    Object object11 = (JsonElement)values.get((Object)"duration_ms");
                    long l = object11 != null && (object11 = JsonElementKt.getJsonPrimitive((JsonElement)object11)) != null && (object11 = object11.getContent()) != null && (object11 = StringsKt.toLongOrNull((String)object11)) != null ? (Long)object11 : 0L;
                    Object object12 = (JsonElement)values.get((Object)"position_ms");
                    long l2 = object12 != null && (object12 = JsonElementKt.getJsonPrimitive((JsonElement)object12)) != null && (object12 = object12.getContent()) != null && (object12 = StringsKt.toLongOrNull((String)object12)) != null ? (Long)object12 : 0L;
                    int n7 = (Integer)object9;
                    int n8 = (Integer)object8;
                    collection.add(new WatchProgressDto(n, n8, n7, l2, l, bl, (String)object2));
                }
            }
        }
        return new SyncListsDeltaDto(KawaiiApiService.toLegacyDelta$delta(lists, "favorites"), KawaiiApiService.toLegacyDelta$delta(lists, "watching"), KawaiiApiService.toLegacyDelta$delta(lists, "viewed"), KawaiiApiService.toLegacyDelta$delta((Map<String, MutableDelta>)var1_1, "watch_later"), (List<WatchProgressDto>)var2_2, (List<Integer>)var3_3, progressDeletions, $this$toLegacyDelta.getMeta().getNextCursor(), apiAccountChangesDto.getMeta().getHasMore());
    }

    /*
     * WARNING - void declaration
     */
    private static final List<ListItemDto> getAllLists$items(Map<String, ? extends List<ApiLibraryListItemDto>> grouped, String name) {
        void var1_1;
        Iterator iterator;
        List list = grouped.get(name);
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        grouped = list;
        Collection destination$iv$iv = new ArrayList();
        iterator = iterator.iterator();
        while (iterator.hasNext()) {
            ListItemDto listItemDto;
            Object e = iterator.next();
            Object e2 = e;
            e2 = e;
            ApiLibraryListItemDto item = (ApiLibraryListItemDto)e;
            Integer n = StringsKt.toIntOrNull((String)item.getAnimeId());
            if (n != null) {
                void var3_3;
                int it = ((Number)n).intValue();
                listItemDto = new ListItemDto((int)var3_3, item.getUpdatedAt());
            } else {
                listItemDto = null;
            }
            if (listItemDto == null) continue;
            ListItemDto it$iv$iv = listItemDto;
            destination$iv$iv.add(e2);
        }
        return (List)var1_1;
    }

    /*
     * WARNING - void declaration
     */
    private static final ListDeltaDto toLegacyDelta$delta(Map<String, toLegacyDelta.MutableDelta> lists, String name) {
        void var1_1;
        MutableDelta mutableDelta = lists.get(var1_1);
        if (mutableDelta != null) {
            MutableDelta mutableDelta2;
            MutableDelta it = mutableDelta;
            return new ListDeltaDto(it.getAdded(), mutableDelta2.getRemoved());
        }
        return null;
    }

    private static final Unit lenientJson$lambda$0(JsonBuilder $this$Json) {
        JsonBuilder jsonBuilder;
        Intrinsics.checkNotNullParameter((Object)$this$Json, (String)"$this$Json");
        jsonBuilder.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ CatalogRequestSecurity access$getCatalogSecurity$p(KawaiiApiService $this) {
        return $this.catalogSecurity;
    }

    public static final /* synthetic */ HttpClient access$getClient$p(KawaiiApiService $this) {
        return $this.client;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$verifiedCatalogBody(KawaiiApiService $this, Function1 request2, Continuation $completion) {
        void var2_2;
        return $this.verifiedCatalogBody(null, (Continuation<? super SyncResponseDto>)var2_2);
    }

    public static final /* synthetic */ Object access$addToList(KawaiiApiService $this, String token, String list, int animeId, Continuation $completion) {
        return $this.addToList(null, null, 0, (Continuation<? super String>)$completion);
    }

    public static final /* synthetic */ Object access$removeFromList(KawaiiApiService $this, String token, String list, int animeId, Continuation $completion) {
        return $this.removeFromList(null, null, 0, (Continuation<? super Unit>)$completion);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$decodeDocument(KawaiiApiService $this, HttpResponse $receiver, KSerializer serializer2, Continuation $completion) {
        void var3_3;
        return $this.decodeDocument(null, null, (Continuation)var3_3);
    }

    static {
        new Companion(0);
        $stable = 8;
        lenientJson = JsonKt.Json$default(null, KawaiiApiService::lenientJson$lambda$0, (int)1, null);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$Companion;", "", "<init>", "()V", "BASE_URL", "", "lenientJson", "Lkotlinx/serialization/json/Json;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

