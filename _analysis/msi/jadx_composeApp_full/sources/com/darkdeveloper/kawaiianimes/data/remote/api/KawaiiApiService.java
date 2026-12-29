package com.darkdeveloper.kawaiianimes.data.remote.api;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftResponse;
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
import io.ktor.client.call.HttpClientCall;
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
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpMessageBuilder;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpMethod;
import io.ktor.http.content.NullBody;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.reflect.TypeInfo;
import java.nio.charset.Charset;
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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.encoding.Base64;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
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

/* JADX INFO: compiled from: KawaiiApiService.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 \u007f2\u00020\u0001:\u0001\u007fB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\fJF\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00102\b\b\u0002\u0010\u0015\u001a\u00020\u00102\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0012H\u0086@¢\u0006\u0002\u0010\u0017J(\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00102\b\b\u0002\u0010\u001b\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u001cJ,\u0010\u001d\u001a\u00020\u000e2\u001c\u0010\u001e\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 \u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001fH\u0082@¢\u0006\u0002\u0010\"J\u001e\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010'J.\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\u00122\u000e\b\u0002\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00120-H\u0086@¢\u0006\u0002\u0010.J&\u0010/\u001a\u00020)2\u0006\u00100\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u00101J\u0016\u00102\u001a\u00020$2\u0006\u0010*\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u00103J&\u00104\u001a\u00020$2\u0006\u0010*\u001a\u00020\u00122\u0006\u00105\u001a\u00020\u00122\u0006\u00106\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u00101J\u0016\u00107\u001a\u00020$2\u0006\u00108\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u00103J\u0016\u00109\u001a\u00020:2\u0006\u00108\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u00103J\u0016\u0010;\u001a\u00020<2\u0006\u00108\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u00103J\u001e\u0010=\u001a\u00020>2\u0006\u00108\u001a\u00020\u00122\u0006\u0010?\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010@J\u0016\u0010A\u001a\u00020>2\u0006\u00108\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u00103J\u001e\u0010B\u001a\u00020:2\u0006\u00108\u001a\u00020\u00122\u0006\u0010C\u001a\u00020DH\u0086@¢\u0006\u0002\u0010EJ\u0016\u0010F\u001a\u00020>2\u0006\u00108\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u00103JR\u0010G\u001a\u00020:2\u0006\u00108\u001a\u00020\u00122\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010H\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010I\u001a\u0004\u0018\u00010\u0012H\u0086@¢\u0006\u0002\u0010JJ\u0016\u0010K\u001a\u00020L2\u0006\u00108\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u00103J\u001e\u0010M\u001a\u00020N2\u0006\u00108\u001a\u00020\u00122\u0006\u0010O\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010@J\u001e\u0010P\u001a\u00020$2\u0006\u00108\u001a\u00020\u00122\u0006\u0010Q\u001a\u00020RH\u0086@¢\u0006\u0002\u0010SJ&\u0010T\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00102\u0006\u0010U\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010VJ&\u0010W\u001a\u00020$2\u0006\u00108\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00102\u0006\u0010U\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010VJ&\u0010X\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00102\u0006\u0010U\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010VJ&\u0010Y\u001a\u00020$2\u0006\u00108\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00102\u0006\u0010U\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010VJ&\u0010Z\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00102\u0006\u0010U\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010VJ&\u0010[\u001a\u00020$2\u0006\u00108\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00102\u0006\u0010U\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010VJ&\u0010\\\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00102\u0006\u0010U\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010VJ&\u0010]\u001a\u00020$2\u0006\u00108\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00102\u0006\u0010U\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010VJ&\u0010^\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00122\u0006\u0010_\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u0010H\u0082@¢\u0006\u0002\u0010`J&\u0010a\u001a\u00020$2\u0006\u00108\u001a\u00020\u00122\u0006\u0010_\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u0010H\u0082@¢\u0006\u0002\u0010`JN\u0010b\u001a\u00020c2\u0006\u00108\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u00102\u0006\u0010d\u001a\u00020\u00102\u0006\u0010e\u001a\u00020f2\u0006\u0010g\u001a\u00020f2\u0006\u0010h\u001a\u00020i2\u0006\u0010j\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010kJ\u001e\u0010l\u001a\u00020$2\u0006\u00108\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010mJ\u0016\u0010n\u001a\u00020o2\u0006\u00108\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u00103J\u0016\u0010p\u001a\u00020o2\u0006\u00108\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u00103J\u0016\u0010q\u001a\u00020o2\u0006\u00108\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u00103J\f\u0010r\u001a\u00020)*\u00020sH\u0002J,\u0010t\u001a\b\u0012\u0004\u0012\u0002Hv0u\"\u0004\b\u0000\u0010v*\u00020!2\f\u0010w\u001a\b\u0012\u0004\u0012\u0002Hv0xH\u0082@¢\u0006\u0002\u0010yJ\f\u0010r\u001a\u00020)*\u00020zH\u0002J\f\u0010r\u001a\u00020:*\u00020{H\u0002J\f\u0010r\u001a\u00020o*\u00020|H\u0002J\f\u0010}\u001a\u00020N*\u00020~H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\u000e\b\u0081\u0001\u0012\t\b\u0082\u0001\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0080\u0001"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService;", "", "client", "Lio/ktor/client/HttpClient;", "catalogSecurity", "Lcom/darkdeveloper/kawaiianimes/data/security/CatalogRequestSecurity;", "premiumTime", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumTimeReference;", "<init>", "(Lio/ktor/client/HttpClient;Lcom/darkdeveloper/kawaiianimes/data/security/CatalogRequestSecurity;Lcom/darkdeveloper/kawaiianimes/data/security/PremiumTimeReference;)V", "christmasGift", "Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sync", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/SyncResponseDto;", "lastEpisodeId", "", "lastAnimeUpdatedAt", "", "lastPlayerUpdatedAt", "lastAnimeId", "lastPlayerId", "lastEpisodeUpdatedAt", "(ILjava/lang/String;Ljava/lang/String;IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bulkSync", "target", "lastId", "limit", "(Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifiedCatalogBody", "request", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lio/ktor/client/statement/HttpResponse;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setViewsAnime", "", "animeId", "episodeId", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "login", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/AuthResponseDto;", "email", "password", "replaceDevices", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "register", "name", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestPasswordCode", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restorePassword", "code", "newPassword", "logout", "token", "getUserData", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDto;", "renewPremiumEntitlement", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/PremiumEntitlementResponseDto;", "revokePremiumDevice", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiPremiumSessionDto;", "deviceId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPremiumSession", "updateAppearance", "appearance", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "activatePremiumSession", "updateProfile", "currentPassword", "avatar", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllLists", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDataDto;", "syncLists", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/SyncListsDeltaDto;", "cursor", "restoreFromApp", "payload", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ReverseSyncPayload;", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ReverseSyncPayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addFavorite", "ua", "(Ljava/lang/String;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeFavorite", "addView", "removeView", "addWatching", "removeWatching", "addWatchlater", "removeWatchlater", "addToList", "list", "(Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeFromList", "updateProgress", "Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "episodeNumber", "positionMs", "", "durationMs", "completed", "", "updatedAt", "(Ljava/lang/String;IIIJJZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAnimeProgress", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPointsStatus", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/PointsResponseDto;", "earnPoint", "spendPoint", "toLegacy", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiSessionResource;", "decodeDocument", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiDocument;", "T", "serializer", "Lkotlinx/serialization/KSerializer;", "(Lio/ktor/client/statement/HttpResponse;Lkotlinx/serialization/KSerializer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiSessionAttributes;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiUserDto;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiPointWalletDto;", "toLegacyDelta", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangesDto;", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nKawaiiApiService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KawaiiApiService.kt\ncom/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService\n+ 2 builders.kt\nio/ktor/client/request/BuildersKt\n+ 3 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Json.kt\nkotlinx/serialization/json/Json\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 builders.kt\nio/ktor/client/request/BuildersKt$post$4\n+ 8 RequestBody.kt\nio/ktor/client/request/RequestBodyKt\n+ 9 Type.kt\nio/ktor/util/reflect/TypeKt\n+ 10 HttpClientCall.kt\nio/ktor/client/call/HttpClientCallKt\n+ 11 formDsl.kt\nio/ktor/client/request/forms/FormDslKt\n+ 12 Headers.kt\nio/ktor/http/Headers$Companion\n+ 13 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 14 formBuilders.kt\nio/ktor/client/request/forms/FormBuildersKt\n+ 15 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,708:1\n595#2:709\n377#2:710\n596#2,3:711\n201#2,2:714\n42#2:716\n608#2,4:732\n387#2,3:736\n612#2,2:739\n614#2:742\n390#2,3:743\n42#2:746\n611#2:747\n387#2,3:748\n612#2,2:751\n614#2:795\n390#2,3:796\n42#2:799\n611#2:800\n387#2,3:801\n612#2,2:804\n614#2:841\n390#2,3:842\n42#2:845\n611#2:846\n387#2,3:847\n612#2,2:850\n614#2:887\n390#2,3:888\n42#2:891\n627#2:892\n403#2,3:893\n628#2,2:896\n630#2:933\n406#2,3:934\n42#2:937\n643#2:938\n419#2,3:939\n644#2,3:942\n422#2,3:945\n42#2:948\n595#2:949\n377#2:950\n596#2,3:951\n201#2,2:954\n42#2:956\n611#2:971\n387#2,3:972\n612#2,3:975\n390#2,3:978\n42#2:981\n643#2:982\n419#2,3:983\n644#2,2:986\n646#2:1023\n422#2,3:1024\n42#2:1027\n595#2:1028\n377#2:1029\n596#2,3:1030\n201#2,2:1033\n42#2:1035\n675#2:1036\n451#2,3:1037\n676#2,2:1040\n678#2:1084\n454#2,3:1085\n42#2:1088\n611#2:1103\n387#2,3:1104\n612#2,2:1107\n614#2:1147\n390#2,3:1148\n42#2:1151\n675#2:1152\n451#2,3:1153\n676#2,2:1156\n678#2:1193\n454#2,3:1194\n42#2:1197\n83#2:1218\n42#2:1261\n595#2:1276\n377#2:1277\n596#2,3:1278\n201#2,2:1281\n42#2:1283\n595#2:1340\n377#2:1341\n596#2,3:1342\n201#2,2:1345\n42#2:1347\n627#2:1370\n403#2,3:1371\n628#2,2:1374\n630#2:1415\n406#2,3:1416\n42#2:1419\n627#2:1420\n403#2,3:1421\n628#2,3:1424\n406#2,3:1427\n42#2:1430\n643#2:1431\n419#2,3:1432\n644#2,3:1435\n422#2,3:1438\n42#2:1441\n627#2:1442\n403#2,3:1443\n628#2,2:1446\n630#2:1483\n406#2,3:1484\n42#2:1487\n643#2:1488\n419#2,3:1489\n644#2,3:1492\n422#2,3:1495\n42#2:1498\n595#2:1499\n377#2:1500\n596#2,3:1501\n201#2,2:1504\n42#2:1506\n611#2:1507\n387#2,3:1508\n612#2,3:1511\n390#2,3:1514\n42#2:1517\n611#2:1518\n387#2,3:1519\n612#2,3:1522\n390#2,3:1525\n42#2:1528\n29#3,2:717\n31#3:720\n29#3,2:753\n31#3:759\n29#3,2:1042\n31#3:1048\n29#3,3:1109\n1#4:719\n1#4:1309\n1#4:1323\n1#4:1337\n1#4:1549\n222#5:721\n222#5:722\n222#5:723\n1745#6:724\n1820#6,3:725\n1745#6:728\n1820#6,3:729\n1745#6:755\n1820#6,3:756\n1745#6:1044\n1820#6,3:1045\n1671#6:1284\n1697#6,3:1285\n1700#6,3:1295\n1801#6,10:1298\n2199#6:1308\n2200#6:1310\n1811#6:1311\n1801#6,10:1312\n2199#6:1322\n2200#6:1324\n1811#6:1325\n1801#6,10:1326\n2199#6:1336\n2200#6:1338\n1811#6:1339\n2199#6,2:1362\n2199#6,2:1364\n2199#6,2:1366\n2199#6,2:1368\n1745#6:1376\n1820#6,3:1377\n2199#6:1529\n2200#6:1537\n1801#6,10:1538\n2199#6:1548\n2200#6:1550\n1811#6:1551\n610#7:741\n16#8,4:760\n22#8,8:777\n32#8:794\n16#8,4:806\n22#8,8:823\n32#8:840\n16#8,4:852\n22#8,8:869\n32#8:886\n16#8,4:898\n22#8,8:915\n32#8:932\n16#8,4:988\n22#8,8:1005\n32#8:1022\n16#8,4:1049\n22#8,8:1066\n32#8:1083\n16#8,4:1112\n22#8,8:1129\n32#8:1146\n16#8,4:1158\n22#8,8:1175\n32#8:1192\n16#8,4:1221\n22#8,8:1238\n32#8:1255\n16#8,4:1380\n22#8,8:1397\n32#8:1414\n16#8,4:1448\n22#8,8:1465\n32#8:1482\n97#9,4:764\n119#9,8:768\n101#9:776\n119#9,8:785\n101#9:793\n97#9,4:810\n119#9,8:814\n101#9:822\n119#9,8:831\n101#9:839\n97#9,4:856\n119#9,8:860\n101#9:868\n119#9,8:877\n101#9:885\n97#9,4:902\n119#9,8:906\n101#9:914\n119#9,8:923\n101#9:931\n97#9,4:958\n119#9,8:962\n101#9:970\n97#9,4:992\n119#9,8:996\n101#9:1004\n119#9,8:1013\n101#9:1021\n97#9,4:1053\n119#9,8:1057\n101#9:1065\n119#9,8:1074\n101#9:1082\n97#9,4:1090\n119#9,8:1094\n101#9:1102\n97#9,4:1116\n119#9,8:1120\n101#9:1128\n119#9,8:1137\n101#9:1145\n97#9,4:1162\n119#9,8:1166\n101#9:1174\n119#9,8:1183\n101#9:1191\n97#9,4:1199\n119#9,8:1203\n101#9:1211\n97#9,4:1225\n119#9,8:1229\n101#9:1237\n119#9,8:1246\n101#9:1254\n97#9,4:1263\n119#9,8:1267\n101#9:1275\n97#9,4:1349\n119#9,8:1353\n101#9:1361\n97#9,4:1384\n119#9,8:1388\n101#9:1396\n119#9,8:1405\n101#9:1413\n97#9,4:1452\n119#9,8:1456\n101#9:1464\n119#9,8:1473\n101#9:1481\n159#10:957\n159#10:1089\n159#10:1198\n159#10:1262\n159#10:1348\n96#11:1212\n31#12:1213\n37#13,2:1214\n86#14:1216\n69#14:1217\n70#14,2:1219\n72#14:1256\n87#14,3:1257\n73#14:1260\n460#15,7:1288\n460#15,7:1530\n*S KotlinDebug\n*F\n+ 1 KawaiiApiService.kt\ncom/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService\n*L\n116#1:709\n116#1:710\n116#1:711,3\n116#1:714,2\n116#1:716\n208#1:732,4\n208#1:736,3\n208#1:739,2\n208#1:742\n208#1:743,3\n208#1:746\n216#1:747\n216#1:748,3\n216#1:751,2\n216#1:795\n216#1:796,3\n216#1:799\n233#1:800\n233#1:801,3\n233#1:804,2\n233#1:841\n233#1:842,3\n233#1:845\n250#1:846\n250#1:847,3\n250#1:850,2\n250#1:887\n250#1:888,3\n250#1:891\n262#1:892\n262#1:893,3\n262#1:896,2\n262#1:933\n262#1:934,3\n262#1:937\n277#1:938\n277#1:939,3\n277#1:942,3\n277#1:945,3\n277#1:948\n289#1:949\n289#1:950\n289#1:951,3\n289#1:954,2\n289#1:956\n304#1:971\n304#1:972,3\n304#1:975,3\n304#1:978,3\n304#1:981\n317#1:982\n317#1:983,3\n317#1:986,2\n317#1:1023\n317#1:1024,3\n317#1:1027\n324#1:1028\n324#1:1029\n324#1:1030,3\n324#1:1033,2\n324#1:1035\n333#1:1036\n333#1:1037,3\n333#1:1040,2\n333#1:1084\n333#1:1085,3\n333#1:1088\n351#1:1103\n351#1:1104,3\n351#1:1107,2\n351#1:1147\n351#1:1148,3\n351#1:1151\n372#1:1152\n372#1:1153,3\n372#1:1156,2\n372#1:1193\n372#1:1194,3\n372#1:1197\n390#1:1218\n390#1:1261\n409#1:1276\n409#1:1277\n409#1:1278,3\n409#1:1281,2\n409#1:1283\n453#1:1340\n453#1:1341\n453#1:1342,3\n453#1:1345,2\n453#1:1347\n472#1:1370\n472#1:1371,3\n472#1:1374,2\n472#1:1415\n472#1:1416,3\n472#1:1419\n524#1:1420\n524#1:1421,3\n524#1:1424,3\n524#1:1427,3\n524#1:1430\n533#1:1431\n533#1:1432,3\n533#1:1435,3\n533#1:1438,3\n533#1:1441\n551#1:1442\n551#1:1443,3\n551#1:1446,2\n551#1:1483\n551#1:1484,3\n551#1:1487\n573#1:1488\n573#1:1489,3\n573#1:1492,3\n573#1:1495,3\n573#1:1498\n582#1:1499\n582#1:1500\n582#1:1501,3\n582#1:1504,2\n582#1:1506\n591#1:1507\n591#1:1508,3\n591#1:1511,3\n591#1:1514,3\n591#1:1517\n600#1:1518\n600#1:1519,3\n600#1:1522,3\n600#1:1525,3\n600#1:1528\n134#1:717,2\n134#1:720\n218#1:753,2\n218#1:759\n339#1:1042,2\n339#1:1048\n354#1:1109,3\n423#1:1309\n438#1:1323\n439#1:1337\n414#1:1549\n179#1:721\n184#1:722\n189#1:723\n192#1:724\n192#1:725,3\n193#1:728\n193#1:729,3\n224#1:755\n224#1:756,3\n342#1:1044\n342#1:1045,3\n413#1:1284\n413#1:1285,3\n413#1:1295,3\n423#1:1298,10\n423#1:1308\n423#1:1310\n423#1:1311\n438#1:1312,10\n438#1:1322\n438#1:1324\n438#1:1325\n439#1:1326,10\n439#1:1336\n439#1:1338\n439#1:1339\n467#1:1362,2\n468#1:1364,2\n469#1:1366,2\n470#1:1368,2\n477#1:1376\n477#1:1377,3\n645#1:1529\n645#1:1537\n414#1:1538,10\n414#1:1548\n414#1:1550\n414#1:1551\n208#1:741\n218#1:760,4\n218#1:777,8\n218#1:794\n235#1:806,4\n235#1:823,8\n235#1:840\n252#1:852,4\n252#1:869,8\n252#1:886\n264#1:898,4\n264#1:915,8\n264#1:932\n320#1:988,4\n320#1:1005,8\n320#1:1022\n339#1:1049,4\n339#1:1066,8\n339#1:1083\n354#1:1112,4\n354#1:1129,8\n354#1:1146\n384#1:1158,4\n384#1:1175,8\n384#1:1192\n390#1:1221,4\n390#1:1238,8\n390#1:1255\n475#1:1380,4\n475#1:1397,8\n475#1:1414\n554#1:1448,4\n554#1:1465,8\n554#1:1482\n218#1:764,4\n218#1:768,8\n218#1:776\n218#1:785,8\n218#1:793\n235#1:810,4\n235#1:814,8\n235#1:822\n235#1:831,8\n235#1:839\n252#1:856,4\n252#1:860,8\n252#1:868\n252#1:877,8\n252#1:885\n264#1:902,4\n264#1:906,8\n264#1:914\n264#1:923,8\n264#1:931\n292#1:958,4\n292#1:962,8\n292#1:970\n320#1:992,4\n320#1:996,8\n320#1:1004\n320#1:1013,8\n320#1:1021\n339#1:1053,4\n339#1:1057,8\n339#1:1065\n339#1:1074,8\n339#1:1082\n346#1:1090,4\n346#1:1094,8\n346#1:1102\n354#1:1116,4\n354#1:1120,8\n354#1:1128\n354#1:1137,8\n354#1:1145\n384#1:1162,4\n384#1:1166,8\n384#1:1174\n384#1:1183,8\n384#1:1191\n385#1:1199,4\n385#1:1203,8\n385#1:1211\n390#1:1225,4\n390#1:1229,8\n390#1:1237\n390#1:1246,8\n390#1:1254\n400#1:1263,4\n400#1:1267,8\n400#1:1275\n457#1:1349,4\n457#1:1353,8\n457#1:1361\n475#1:1384,4\n475#1:1388,8\n475#1:1396\n475#1:1405,8\n475#1:1413\n554#1:1452,4\n554#1:1456,8\n554#1:1464\n554#1:1473,8\n554#1:1481\n292#1:957\n346#1:1089\n385#1:1198\n400#1:1262\n457#1:1348\n392#1:1212\n393#1:1213\n392#1:1214,2\n390#1:1216\n390#1:1217\n390#1:1219,2\n390#1:1256\n390#1:1257,3\n390#1:1260\n413#1:1288,7\n657#1:1530,7\n*E\n"})
public final class KawaiiApiService {
    private static Companion Companion;
    private final HttpClient client;
    private final CatalogRequestSecurity catalogSecurity;
    private final PremiumTimeReference premiumTime;

    @JvmField
    public static final int $stable;
    private static String BASE_URL = "https://apiv2.kawaiianimes.app/api";
    private static final Json lenientJson;

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService$activatePremiumSession$1, reason: invalid class name */
    /* JADX INFO: compiled from: KawaiiApiService.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$activatePremiumSession$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "KawaiiApiService.kt", l = {757, 355}, nl = {756, -1}, i = {0, 0, 0, 0, 0, 0, 0, 1}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0"}, n = {"token", "$this$post$iv", "urlString$iv", "$this$post$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv", "token"}, m = "activatePremiumSession", c = "com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService", v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        KawaiiApiService L$7$5f790d9c;
        /* synthetic */ Object result;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return KawaiiApiService.this.activatePremiumSession(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService$addToList$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KawaiiApiService.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$addToList$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "KawaiiApiService.kt", l = {719, 526}, nl = {718, 524}, i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "L$0", "L$1", "I$0"}, n = {"token", "list", "$this$put$iv", "urlString$iv", "$this$put$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv", "animeId", "token", "list", "animeId"}, m = "addToList", c = "com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService", v = 2)
    static final class C01051 extends ContinuationImpl {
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
        int label;

        C01051(Continuation<? super C01051> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return KawaiiApiService.access$addToList(KawaiiApiService.this, null, null, 0, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService$christmasGift$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KawaiiApiService.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$christmasGift$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "KawaiiApiService.kt", l = {716, 118}, nl = {715, -1}, i = {0, 0, 0, 0, 0, 0, 0}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"}, n = {"$this$get$iv", "urlString$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv"}, m = "christmasGift", c = "com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService", v = 2)
    static final class C01061 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        KawaiiApiService L$7$5f790d9c;
        /* synthetic */ Object result;
        int label;

        C01061(Continuation<? super C01061> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return KawaiiApiService.this.christmasGift((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService$decodeDocument$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KawaiiApiService.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$decodeDocument$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "KawaiiApiService.kt", l = {609}, nl = {-1}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"$this$decodeDocument", "serializer"}, m = "decodeDocument", c = "com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService", v = 2)
    static final class C01071<T> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Json L$2$5f790d9c;
        DeserializationStrategy L$3$5f790d9c;
        /* synthetic */ Object result;
        int label;

        C01071(Continuation<? super C01071> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return KawaiiApiService.access$decodeDocument(KawaiiApiService.this, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService$deleteAnimeProgress$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KawaiiApiService.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$deleteAnimeProgress$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "KawaiiApiService.kt", l = {719}, nl = {718}, i = {0, 0, 0, 0, 0, 0, 0, 0}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0"}, n = {"token", "$this$delete$iv", "urlString$iv", "$this$delete$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv", "animeId"}, m = "deleteAnimeProgress", c = "com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService", v = 2)
    static final class C01081 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int I$0;
        /* synthetic */ Object result;
        int label;

        C01081(Continuation<? super C01081> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return KawaiiApiService.this.deleteAnimeProgress(null, 0, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService$earnPoint$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KawaiiApiService.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$earnPoint$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "KawaiiApiService.kt", l = {590, 719, 594}, nl = {594, 718, 591}, i = {0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1"}, n = {"token", "token", "proof", "$this$post$iv", "urlString$iv", "$this$post$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv", "token", "proof"}, m = "earnPoint", c = "com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService", v = 2)
    static final class C01091 extends ContinuationImpl {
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
        int label;

        C01091(Continuation<? super C01091> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return KawaiiApiService.this.earnPoint(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService$getAllLists$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KawaiiApiService.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$getAllLists$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "KawaiiApiService.kt", l = {716, 412}, nl = {715, 413}, i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1"}, n = {"token", "$this$get$iv", "urlString$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "token", "response"}, m = "getAllLists", c = "com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService", v = 2)
    static final class C01101 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        /* synthetic */ Object result;
        int label;

        C01101(Continuation<? super C01101> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return KawaiiApiService.this.getAllLists(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService$getPointsStatus$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KawaiiApiService.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$getPointsStatus$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "KawaiiApiService.kt", l = {716, 584}, nl = {715, 582}, i = {0, 0, 0, 0, 0, 0, 0, 0, 1}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0"}, n = {"token", "$this$get$iv", "urlString$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "token"}, m = "getPointsStatus", c = "com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService", v = 2)
    static final class C01111 extends ContinuationImpl {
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
        int label;

        C01111(Continuation<? super C01111> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return KawaiiApiService.this.getPointsStatus(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService$getPremiumSession$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KawaiiApiService.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$getPremiumSession$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "KawaiiApiService.kt", l = {716, 326}, nl = {715, -1}, i = {0, 0, 0, 0, 0, 0, 0, 0, 1}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0"}, n = {"token", "$this$get$iv", "urlString$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "token"}, m = "getPremiumSession", c = "com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService", v = 2)
    static final class C01121 extends ContinuationImpl {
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
        int label;

        C01121(Continuation<? super C01121> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return KawaiiApiService.this.getPremiumSession(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService$getUserData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KawaiiApiService.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$getUserData$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "KawaiiApiService.kt", l = {716, 717}, nl = {715, 292}, i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2"}, n = {"token", "$this$get$iv", "urlString$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "token", "response", "$this$body$iv"}, m = "getUserData", c = "com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService", v = 2)
    static final class C01131 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        /* synthetic */ Object result;
        int label;

        C01131(Continuation<? super C01131> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return KawaiiApiService.this.getUserData(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService$login$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KawaiiApiService.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$login$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "KawaiiApiService.kt", l = {215, 761, 226}, nl = {226, 760, 216}, i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$0", "L$1", "L$2", "L$3"}, n = {"email", "password", "replaceDevices", "email", "password", "replaceDevices", "device", "$this$post$iv", "urlString$iv", "$this$post$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv", "email", "password", "replaceDevices", "device"}, m = "login", c = "com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService", v = 2)
    static final class C01141 extends ContinuationImpl {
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
        int label;

        C01141(Continuation<? super C01141> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return KawaiiApiService.this.login(null, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService$logout$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KawaiiApiService.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$logout$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "KawaiiApiService.kt", l = {719}, nl = {718}, i = {0, 0, 0, 0, 0, 0, 0}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"}, n = {"token", "$this$delete$iv", "urlString$iv", "$this$delete$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv"}, m = "logout", c = "com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService", v = 2)
    static final class C01151 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        /* synthetic */ Object result;
        int label;

        C01151(Continuation<? super C01151> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return KawaiiApiService.this.logout(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService$register$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KawaiiApiService.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$register$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "KawaiiApiService.kt", l = {232, 754, 244}, nl = {244, 753, 233}, i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$0", "L$1", "L$2", "L$3"}, n = {"name", "email", "password", "name", "email", "password", "device", "$this$post$iv", "urlString$iv", "$this$post$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv", "name", "email", "password", "device"}, m = "register", c = "com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService", v = 2)
    static final class C01161 extends ContinuationImpl {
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
        int label;

        C01161(Continuation<? super C01161> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return KawaiiApiService.this.register(null, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService$removeFromList$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KawaiiApiService.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$removeFromList$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "KawaiiApiService.kt", l = {719}, nl = {718}, i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0"}, n = {"token", "list", "$this$delete$iv", "urlString$iv", "$this$delete$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv", "animeId"}, m = "removeFromList", c = "com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService", v = 2)
    static final class C01171 extends ContinuationImpl {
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
        int label;

        C01171(Continuation<? super C01171> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return KawaiiApiService.access$removeFromList(KawaiiApiService.this, null, null, 0, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService$renewPremiumEntitlement$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KawaiiApiService.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$renewPremiumEntitlement$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "KawaiiApiService.kt", l = {719, 306}, nl = {718, 304}, i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0", "L$0", "J$0"}, n = {"token", "$this$post$iv", "urlString$iv", "$this$post$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv", "started", "token", "started"}, m = "renewPremiumEntitlement", c = "com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService", v = 2)
    static final class C01181 extends ContinuationImpl {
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
        int label;

        C01181(Continuation<? super C01181> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return KawaiiApiService.this.renewPremiumEntitlement(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService$requestPasswordCode$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KawaiiApiService.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$requestPasswordCode$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "KawaiiApiService.kt", l = {754}, nl = {753}, i = {0, 0, 0, 0, 0, 0, 0}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"}, n = {"email", "$this$post$iv", "urlString$iv", "$this$post$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv"}, m = "requestPasswordCode", c = "com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService", v = 2)
    static final class C01191 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        /* synthetic */ Object result;
        int label;

        C01191(Continuation<? super C01191> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return KawaiiApiService.this.requestPasswordCode(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService$restoreFromApp$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KawaiiApiService.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$restoreFromApp$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "KawaiiApiService.kt", l = {766}, nl = {765}, i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8"}, n = {"token", "payload", "lists", "$this$put$iv", "urlString$iv", "$this$put$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv"}, m = "restoreFromApp", c = "com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService", v = 2)
    static final class C01201 extends ContinuationImpl {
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
        int label;

        C01201(Continuation<? super C01201> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return KawaiiApiService.this.restoreFromApp(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService$restorePassword$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KawaiiApiService.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$restorePassword$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "KawaiiApiService.kt", l = {754}, nl = {753}, i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8"}, n = {"email", "code", "newPassword", "$this$put$iv", "urlString$iv", "$this$put$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv"}, m = "restorePassword", c = "com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService", v = 2)
    static final class C01211 extends ContinuationImpl {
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
        int label;

        C01211(Continuation<? super C01211> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return KawaiiApiService.this.restorePassword(null, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService$revokePremiumDevice$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KawaiiApiService.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$revokePremiumDevice$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "KawaiiApiService.kt", l = {754, 321}, nl = {753, -1}, i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1"}, n = {"token", "deviceId", "$this$delete$iv", "urlString$iv", "$this$delete$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv", "token", "deviceId"}, m = "revokePremiumDevice", c = "com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService", v = 2)
    static final class C01221 extends ContinuationImpl {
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
        int label;

        C01221(Continuation<? super C01221> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return KawaiiApiService.this.revokePremiumDevice(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService$setViewsAnime$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KawaiiApiService.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$setViewsAnime$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "KawaiiApiService.kt", l = {723}, nl = {722}, i = {0, 0, 0, 0, 0, 0, 0, 0}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1"}, n = {"$this$post_u24default$iv", "urlString$iv", "$this$post$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv", "animeId", "episodeId"}, m = "setViewsAnime", c = "com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService", v = 2)
    static final class C01231 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        /* synthetic */ Object result;
        int label;

        C01231(Continuation<? super C01231> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return KawaiiApiService.this.setViewsAnime(0, 0, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService$spendPoint$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KawaiiApiService.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$spendPoint$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "KawaiiApiService.kt", l = {719, 602}, nl = {718, 600}, i = {0, 0, 0, 0, 0, 0, 0, 1}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0"}, n = {"token", "$this$post$iv", "urlString$iv", "$this$post$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv", "token"}, m = "spendPoint", c = "com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService", v = 2)
    static final class C01241 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        KawaiiApiService L$7$5f790d9c;
        /* synthetic */ Object result;
        int label;

        C01241(Continuation<? super C01241> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return KawaiiApiService.this.spendPoint(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService$sync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KawaiiApiService.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$sync$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "KawaiiApiService.kt", l = {132, 142}, nl = {133, -1}, i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2"}, n = {"lastAnimeUpdatedAt", "lastPlayerUpdatedAt", "lastEpisodeUpdatedAt", "catalogBaseUrl", "lastEpisodeId", "lastAnimeId", "lastPlayerId", "lastAnimeUpdatedAt", "lastPlayerUpdatedAt", "lastEpisodeUpdatedAt", "catalogBaseUrl", "path", "body", "lastEpisodeId", "lastAnimeId", "lastPlayerId"}, m = "sync", c = "com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService", v = 2)
    static final class C01251 extends ContinuationImpl {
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
        int label;

        C01251(Continuation<? super C01251> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return KawaiiApiService.this.sync(0, null, null, 0, 0, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService$syncLists$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KawaiiApiService.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$syncLists$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "KawaiiApiService.kt", l = {716, 717}, nl = {715, 457}, i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2"}, n = {"token", "cursor", "$this$get$iv", "urlString$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "token", "cursor", "$this$body$iv"}, m = "syncLists", c = "com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService", v = 2)
    static final class C01261 extends ContinuationImpl {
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
        int label;

        C01261(Continuation<? super C01261> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return KawaiiApiService.this.syncLists(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService$updateAppearance$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KawaiiApiService.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$updateAppearance$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "KawaiiApiService.kt", l = {761, 762}, nl = {760, 346}, i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3"}, n = {"token", "appearance", "selected", "$this$patch$iv", "urlString$iv", "$this$patch$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv", "token", "appearance", "selected", "$this$body$iv"}, m = "updateAppearance", c = "com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService", v = 2)
    static final class C01271 extends ContinuationImpl {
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
        int label;

        C01271(Continuation<? super C01271> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return KawaiiApiService.this.updateAppearance(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService$updateProfile$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KawaiiApiService.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$updateProfile$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "KawaiiApiService.kt", l = {755, 756, 819, 820, 402}, nl = {754, 385, 776, 400, 403}, i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"}, n = {"token", "name", "email", "currentPassword", "password", "avatar", "$this$patch$iv", "urlString$iv", "$this$patch$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv", "token", "name", "email", "currentPassword", "password", "avatar", "$this$body$iv", "token", "name", "email", "currentPassword", "password", "avatar", "user", "bytes", "$this$submitFormWithBinaryData$iv", "url$iv", "formData$iv", "$this$submitFormWithBinaryData$iv$iv", "formData$iv$iv", "$this$request$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "token", "name", "email", "currentPassword", "password", "avatar", "user", "bytes", "$this$body$iv", "token", "name", "email", "currentPassword", "password", "avatar", "user"}, m = "updateProfile", c = "com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService", v = 2)
    static final class C01281 extends ContinuationImpl {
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
        int label;

        C01281(Continuation<? super C01281> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return KawaiiApiService.this.updateProfile(null, null, null, null, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService$updateProgress$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KawaiiApiService.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$updateProgress$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "KawaiiApiService.kt", l = {754, 562}, nl = {753, 551}, i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2", "J$0", "J$1", "Z$0", "L$0", "L$1", "I$0", "I$1", "I$2", "J$0", "J$1", "Z$0"}, n = {"token", "updatedAt", "$this$put$iv", "urlString$iv", "$this$put$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv", "episodeId", "animeId", "episodeNumber", "positionMs", "durationMs", "completed", "token", "updatedAt", "episodeId", "animeId", "episodeNumber", "positionMs", "durationMs", "completed"}, m = "updateProgress", c = "com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService", v = 2)
    static final class C01291 extends ContinuationImpl {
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
        int label;

        C01291(Continuation<? super C01291> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return KawaiiApiService.this.updateProgress(null, 0, 0, 0, 0L, 0L, false, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService$verifiedCatalogBody$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KawaiiApiService.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$verifiedCatalogBody$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "KawaiiApiService.kt", l = {176, 177}, nl = {177, 178}, i = {0, 0, 1, 1, 1}, s = {"L$0", "I$2", "L$0", "L$1", "I$2"}, n = {"request", "attempt", "request", "response", "attempt"}, m = "verifiedCatalogBody", c = "com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService", v = 2)
    static final class C01301 extends ContinuationImpl {
        Function1 L$0$5f790d9c;
        HttpResponse L$1$5f790d9c;
        int I$0;
        int I$1;
        int I$2;
        /* synthetic */ Object result;
        int label;

        C01301(Continuation<? super C01301> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return KawaiiApiService.access$verifiedCatalogBody(KawaiiApiService.this, null, (Continuation) this);
        }
    }

    private KawaiiApiService(HttpClient client, CatalogRequestSecurity catalogSecurity, PremiumTimeReference premiumTime) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(catalogSecurity, "catalogSecurity");
        Intrinsics.checkNotNullParameter(premiumTime, "premiumTime");
        this.client = client;
        this.catalogSecurity = catalogSecurity;
        this.premiumTime = premiumTime;
    }

    public static final /* synthetic */ Object access$verifiedCatalogBody(KawaiiApiService $this, Function1 request, Continuation $completion) {
        return $this.verifiedCatalogBody(null, $completion);
    }

    public static final /* synthetic */ Object access$addToList(KawaiiApiService $this, String token, String list, int animeId, Continuation $completion) {
        return $this.addToList(null, null, 0, $completion);
    }

    public static final /* synthetic */ Object access$removeFromList(KawaiiApiService $this, String token, String list, int animeId, Continuation $completion) {
        return $this.removeFromList(null, null, 0, $completion);
    }

    public static final /* synthetic */ Object access$decodeDocument(KawaiiApiService $this, HttpResponse $receiver, KSerializer serializer, Continuation $completion) {
        return $this.decodeDocument(null, null, $completion);
    }

    public /* synthetic */ KawaiiApiService(HttpClient httpClient, CatalogRequestSecurity catalogRequestSecurity, PremiumTimeReference premiumTimeReference, int i) {
        this(httpClient, catalogRequestSecurity, PremiumTimeReferenceKt.getAppPremiumTime());
    }

    /* JADX INFO: compiled from: KawaiiApiService.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$Companion;", "", "<init>", "()V", "BASE_URL", "", "lenientJson", "Lkotlinx/serialization/json/Json;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }
    }

    private static final Unit lenientJson$lambda$0(JsonBuilder $this$Json) {
        Intrinsics.checkNotNullParameter($this$Json, "$this$Json");
        $this$Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    static {
        new Companion((byte) 0);
        $stable = 8;
        lenientJson = JsonKt.Json$default((Json) null, KawaiiApiService::lenientJson$lambda$0, 1, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object christmasGift(Continuation<? super ChristmasGiftResponse> continuation) {
        C01061 c01061;
        Object objDecodeDocument;
        KawaiiApiService kawaiiApiService;
        Object objExecute;
        if (continuation instanceof C01061) {
            C01061 c01062 = (C01061) continuation;
            c01061 = c01062;
            if ((c01062.label & Integer.MIN_VALUE) != 0) {
                c01061.label -= Integer.MIN_VALUE;
            } else {
                c01061 = new C01061(continuation);
            }
        } else {
            c01061 = new C01061(continuation);
        }
        Object $result = c01061.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01061.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                HttpClient $this$get$iv = this.client;
                kawaiiApiService = this;
                HttpMessageBuilder httpRequestBuilder = new HttpRequestBuilder();
                HttpRequestKt.url(httpRequestBuilder, "https://apiv2.kawaiianimes.app/api/events/christmas-gift");
                UtilsKt.header(httpRequestBuilder, "Cache-Control", "no-cache");
                httpRequestBuilder.setMethod(HttpMethod.Get);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, $this$get$iv);
                C01061 c01063 = c01061;
                c01063.L$0 = SpillingKt.nullOutSpilledVariable($this$get$iv);
                c01061.L$1 = SpillingKt.nullOutSpilledVariable("https://apiv2.kawaiianimes.app/api/events/christmas-gift");
                c01061.L$2 = SpillingKt.nullOutSpilledVariable($this$get$iv);
                c01061.L$3 = SpillingKt.nullOutSpilledVariable($this$get$iv);
                c01061.L$4 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01061.L$5 = SpillingKt.nullOutSpilledVariable($this$get$iv);
                c01061.L$6 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01061.L$7$5f790d9c = kawaiiApiService;
                c01061.label = 1;
                objExecute = httpStatement.execute(c01063);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                KSerializer<ChristmasGiftResponse> kSerializerSerializer = ChristmasGiftResponse.INSTANCE.serializer();
                C01061 c01064 = c01061;
                c01064.L$0 = null;
                c01061.L$1 = null;
                c01061.L$2 = null;
                c01061.L$3 = null;
                c01061.L$4 = null;
                c01061.L$5 = null;
                c01061.L$6 = null;
                c01061.L$7$5f790d9c = null;
                c01061.label = 2;
                objDecodeDocument = kawaiiApiService.decodeDocument((HttpResponse) objExecute, kSerializerSerializer, c01064);
                if (objDecodeDocument == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return ((ApiDocument) objDecodeDocument).getData();
            case 1:
                kawaiiApiService = c01061.L$7$5f790d9c;
                ResultKt.throwOnFailure($result);
                objExecute = $result;
                KSerializer<ChristmasGiftResponse> kSerializerSerializer2 = ChristmasGiftResponse.INSTANCE.serializer();
                C01061 c01065 = c01061;
                c01065.L$0 = null;
                c01061.L$1 = null;
                c01061.L$2 = null;
                c01061.L$3 = null;
                c01061.L$4 = null;
                c01061.L$5 = null;
                c01061.L$6 = null;
                c01061.L$7$5f790d9c = null;
                c01061.label = 2;
                objDecodeDocument = kawaiiApiService.decodeDocument((HttpResponse) objExecute, kSerializerSerializer2, c01065);
                if (objDecodeDocument == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return ((ApiDocument) objDecodeDocument).getData();
            case 2:
                ResultKt.throwOnFailure($result);
                objDecodeDocument = $result;
                return ((ApiDocument) objDecodeDocument).getData();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    public final Object sync(int lastEpisodeId, String lastAnimeUpdatedAt, String lastPlayerUpdatedAt, int lastAnimeId, int lastPlayerId, String lastEpisodeUpdatedAt, Continuation<? super SyncResponseDto> continuation) {
        C01251 c01251;
        String catalogBaseUrl;
        if (continuation instanceof C01251) {
            C01251 c01252 = (C01251) continuation;
            c01251 = c01252;
            if ((c01252.label & Integer.MIN_VALUE) != 0) {
                c01251.label -= Integer.MIN_VALUE;
            } else {
                c01251 = new C01251(continuation);
            }
        } else {
            c01251 = new C01251(continuation);
        }
        Object $result = c01251.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01251.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                catalogBaseUrl = this.catalogSecurity.catalogBaseUrl("https://apiv2.kawaiianimes.app/api", "https://apiv2.kawaiianimes.app/api");
                CatalogRequestSecurity catalogRequestSecurity = this.catalogSecurity;
                C01251 c01253 = c01251;
                c01253.L$0 = lastAnimeUpdatedAt;
                c01251.L$1 = lastPlayerUpdatedAt;
                c01251.L$2 = lastEpisodeUpdatedAt;
                c01251.L$3 = catalogBaseUrl;
                c01251.I$0 = lastEpisodeId;
                c01251.I$1 = lastAnimeId;
                c01251.I$2 = lastPlayerId;
                c01251.label = 1;
                if (catalogRequestSecurity.prepareCatalog(catalogBaseUrl, c01253) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                lastPlayerId = c01251.I$2;
                lastAnimeId = c01251.I$1;
                lastEpisodeId = c01251.I$0;
                catalogBaseUrl = (String) c01251.L$3;
                lastEpisodeUpdatedAt = (String) c01251.L$2;
                lastPlayerUpdatedAt = (String) c01251.L$1;
                lastAnimeUpdatedAt = (String) c01251.L$0;
                ResultKt.throwOnFailure($result);
                break;
            case 2:
                int i = c01251.I$2;
                int i2 = c01251.I$1;
                int i3 = c01251.I$0;
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        JsonObjectBuilder $this$sync_u24lambda_u240 = new JsonObjectBuilder();
        JsonElementBuildersKt.put($this$sync_u24lambda_u240, "lei", Boxing.boxInt(lastEpisodeId));
        String it = lastEpisodeUpdatedAt;
        if (it != null) {
            JsonElementBuildersKt.put($this$sync_u24lambda_u240, "leua", it);
        }
        JsonElementBuildersKt.put($this$sync_u24lambda_u240, "laua", lastAnimeUpdatedAt);
        JsonElementBuildersKt.put($this$sync_u24lambda_u240, "lai", Boxing.boxInt(lastAnimeId));
        JsonElementBuildersKt.put($this$sync_u24lambda_u240, "lpua", lastPlayerUpdatedAt);
        JsonElementBuildersKt.put($this$sync_u24lambda_u240, "lpi", Boxing.boxInt(lastPlayerId));
        String body = $this$sync_u24lambda_u240.build().toString();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(catalogBaseUrl, "/api/sync", body, null);
        C01251 c01254 = c01251;
        c01254.L$0 = SpillingKt.nullOutSpilledVariable(lastAnimeUpdatedAt);
        c01251.L$1 = SpillingKt.nullOutSpilledVariable(lastPlayerUpdatedAt);
        c01251.L$2 = SpillingKt.nullOutSpilledVariable(lastEpisodeUpdatedAt);
        c01251.L$3 = SpillingKt.nullOutSpilledVariable(catalogBaseUrl);
        c01251.L$4 = SpillingKt.nullOutSpilledVariable("/api/sync");
        c01251.L$5 = SpillingKt.nullOutSpilledVariable(body);
        c01251.I$0 = lastEpisodeId;
        c01251.I$1 = lastAnimeId;
        c01251.I$2 = lastPlayerId;
        c01251.label = 2;
        Object objVerifiedCatalogBody = verifiedCatalogBody(anonymousClass2, c01254);
        return objVerifiedCatalogBody == coroutine_suspended ? coroutine_suspended : objVerifiedCatalogBody;
    }

    private static /* synthetic */ Object sync$default$2c027f0b(KawaiiApiService kawaiiApiService, int i, String str, String str2, int i2, int i3, String str3, Continuation continuation, int i4) {
        if ((i4 & 8) != 0) {
            i2 = 0;
        }
        if ((i4 & 16) != 0) {
            i3 = 0;
        }
        if ((i4 & 32) != 0) {
            str3 = null;
        }
        return kawaiiApiService.sync(i, str, str2, i2, i3, str3, continuation);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService$sync$2, reason: invalid class name */
    /* JADX INFO: compiled from: KawaiiApiService.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$sync$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lio/ktor/client/statement/HttpResponse;"})
    @DebugMetadata(f = "KawaiiApiService.kt", l = {143, 757}, nl = {144, 756}, i = {1, 1, 1, 1, 1, 1, 1}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"}, n = {"signedHeaders", "$this$post$iv", "urlString$iv", "$this$post$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService$sync$2", v = 2)
    @SourceDebugExtension({"SMAP\nKawaiiApiService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KawaiiApiService.kt\ncom/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$sync$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 builders.kt\nio/ktor/client/request/BuildersKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 RequestBody.kt\nio/ktor/client/request/RequestBodyKt\n+ 6 Type.kt\nio/ktor/util/reflect/TypeKt\n*L\n1#1,708:1\n1#2:709\n611#3:710\n387#3,3:711\n612#3,2:714\n614#3:753\n390#3,3:754\n42#3:757\n221#4,2:716\n16#5,4:718\n22#5,8:735\n32#5:752\n97#6,4:722\n119#6,8:726\n101#6:734\n119#6,8:743\n101#6:751\n*S KotlinDebug\n*F\n+ 1 KawaiiApiService.kt\ncom/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$sync$2\n*L\n145#1:710\n145#1:711,3\n145#1:714,2\n145#1:753\n145#1:754,3\n145#1:757\n147#1:716,2\n148#1:718,4\n148#1:735,8\n148#1:752\n148#1:722,4\n148#1:726,8\n148#1:734\n148#1:743,8\n148#1:751\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super HttpResponse>, Object> {
        private Object L$0;
        private Object L$1;
        private Object L$2;
        private Object L$3;
        private Object L$4;
        private Object L$5;
        private Object L$6;
        private int label;
        private /* synthetic */ String $catalogBaseUrl;
        private /* synthetic */ String $path;
        private /* synthetic */ String $body;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String $catalogBaseUrl, String $path, String $body, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$catalogBaseUrl = $catalogBaseUrl;
            this.$path = $path;
            this.$body = $body;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return KawaiiApiService.this.new AnonymousClass2(this.$catalogBaseUrl, this.$path, this.$body, continuation);
        }

        private Object invoke(Continuation<? super HttpResponse> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object objHeaders$9006bd9;
            KType kTypeTypeOf;
            KType kTypeTypeOf2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    CatalogRequestSecurity catalogRequestSecurity = KawaiiApiService.this.catalogSecurity;
                    String str = this.$catalogBaseUrl;
                    String str2 = this.$path;
                    String str3 = this.$body;
                    this.label = 1;
                    objHeaders$9006bd9 = catalogRequestSecurity.headers$9006bd9();
                    if (objHeaders$9006bd9 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objHeaders$9006bd9 = $result;
                    break;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Map signedHeaders = (Map) objHeaders$9006bd9;
            if (!(!signedHeaders.isEmpty())) {
                CatalogRequestSecurity unused = KawaiiApiService.this.catalogSecurity;
            }
            HttpClient $this$post$iv = KawaiiApiService.this.client;
            String urlString$iv = this.$catalogBaseUrl + "/sync";
            Object body$iv = this.$body;
            HttpMessageBuilder httpRequestBuilder = new HttpRequestBuilder();
            httpRequestBuilder.setMethod(HttpMethod.Post);
            HttpRequestKt.url(httpRequestBuilder, urlString$iv);
            HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
            for (Map.Entry entry : signedHeaders.entrySet()) {
                String name = (String) entry.getKey();
                String value = (String) entry.getValue();
                UtilsKt.header(httpRequestBuilder, name, value);
            }
            if (body$iv == null) {
                httpRequestBuilder.setBody(NullBody.INSTANCE);
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                try {
                    kTypeTypeOf2 = Reflection.typeOf(String.class);
                } catch (Throwable unused2) {
                    kTypeTypeOf2 = null;
                }
                httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass, false, kTypeTypeOf2));
            } else {
                httpRequestBuilder.setBody(body$iv);
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                try {
                    kTypeTypeOf = Reflection.typeOf(String.class);
                } catch (Throwable unused3) {
                    kTypeTypeOf = null;
                }
                httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass2, false, kTypeTypeOf));
            }
            httpRequestBuilder.setMethod(HttpMethod.Post);
            this.L$0 = SpillingKt.nullOutSpilledVariable(signedHeaders);
            this.L$1 = SpillingKt.nullOutSpilledVariable($this$post$iv);
            this.L$2 = SpillingKt.nullOutSpilledVariable(urlString$iv);
            this.L$3 = SpillingKt.nullOutSpilledVariable($this$post$iv);
            this.L$4 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
            this.L$5 = SpillingKt.nullOutSpilledVariable($this$post$iv);
            this.L$6 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
            this.label = 2;
            Object objExecute = new HttpStatement(httpRequestBuilder, $this$post$iv).execute((Continuation) this);
            return objExecute == coroutine_suspended ? coroutine_suspended : objExecute;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
            return create((Continuation) p1).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static Object bulkSync$76975761() {
        throw new IllegalStateException("La exportación completa solo existe en el publicador Debug".toString());
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    private final Object verifiedCatalogBody(Function1<? super Continuation<? super HttpResponse>, ? extends Object> function1, Continuation<? super SyncResponseDto> continuation) {
        C01301 c01301;
        Object objBodyAsText$default;
        int attempt;
        int i;
        int i2;
        Object objInvoke;
        if (continuation instanceof C01301) {
            C01301 c01302 = (C01301) continuation;
            c01301 = c01302;
            if ((c01302.label & Integer.MIN_VALUE) != 0) {
                c01301.label -= Integer.MIN_VALUE;
            } else {
                c01301 = new C01301(continuation);
            }
        } else {
            c01301 = new C01301(continuation);
        }
        Object $result = c01301.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01301.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                i2 = 2;
                i = 0;
                attempt = 0;
                C01301 c01303 = c01301;
                c01303.L$0$5f790d9c = function1;
                c01301.L$1$5f790d9c = null;
                c01301.I$0 = 2;
                c01301.I$1 = 0;
                c01301.I$2 = 0;
                c01301.label = 1;
                objInvoke = function1.invoke(c01303);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                HttpResponse response = (HttpResponse) objInvoke;
                c01301.L$0$5f790d9c = function1;
                c01301.L$1$5f790d9c = response;
                c01301.I$0 = i2;
                c01301.I$1 = i;
                c01301.I$2 = attempt;
                c01301.label = 2;
                objBodyAsText$default = HttpResponseKt.bodyAsText$default(response, (Charset) null, c01301, 1, (Object) null);
                if (objBodyAsText$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                String raw = (String) objBodyAsText$default;
                CatalogRequestSecurity catalogRequestSecurity = this.catalogSecurity;
                Json this_$iv = lenientJson;
                this_$iv.getSerializersModule();
                return this_$iv.decodeFromString(SyncResponseDto.INSTANCE.serializer(), raw);
            case 1:
                attempt = c01301.I$2;
                i = c01301.I$1;
                i2 = c01301.I$0;
                function1 = c01301.L$0$5f790d9c;
                ResultKt.throwOnFailure($result);
                objInvoke = $result;
                HttpResponse response2 = (HttpResponse) objInvoke;
                c01301.L$0$5f790d9c = function1;
                c01301.L$1$5f790d9c = response2;
                c01301.I$0 = i2;
                c01301.I$1 = i;
                c01301.I$2 = attempt;
                c01301.label = 2;
                objBodyAsText$default = HttpResponseKt.bodyAsText$default(response2, (Charset) null, c01301, 1, (Object) null);
                if (objBodyAsText$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                String raw2 = (String) objBodyAsText$default;
                CatalogRequestSecurity catalogRequestSecurity2 = this.catalogSecurity;
                Json this_$iv2 = lenientJson;
                this_$iv2.getSerializersModule();
                return this_$iv2.decodeFromString(SyncResponseDto.INSTANCE.serializer(), raw2);
            case 2:
                int i3 = c01301.I$2;
                int i4 = c01301.I$1;
                int i5 = c01301.I$0;
                HttpResponse httpResponse = c01301.L$1$5f790d9c;
                Function1 function2 = c01301.L$0$5f790d9c;
                ResultKt.throwOnFailure($result);
                objBodyAsText$default = $result;
                String raw3 = (String) objBodyAsText$default;
                CatalogRequestSecurity catalogRequestSecurity3 = this.catalogSecurity;
                Json this_$iv3 = lenientJson;
                this_$iv3.getSerializersModule();
                return this_$iv3.decodeFromString(SyncResponseDto.INSTANCE.serializer(), raw3);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object setViewsAnime(int animeId, int episodeId, Continuation<? super Unit> continuation) {
        C01231 c01231;
        if (continuation instanceof C01231) {
            C01231 c01232 = (C01231) continuation;
            c01231 = c01232;
            if ((c01232.label & Integer.MIN_VALUE) != 0) {
                c01231.label -= Integer.MIN_VALUE;
            } else {
                c01231 = new C01231(continuation);
            }
        } else {
            c01231 = new C01231(continuation);
        }
        Object $result = c01231.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01231.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                HttpClient $this$post_u24default$iv = this.client;
                String urlString$iv = "https://apiv2.kawaiianimes.app/api/episodes/" + episodeId + "/views";
                HttpRequestBuilder builder$iv$iv = new HttpRequestBuilder();
                builder$iv$iv.setMethod(HttpMethod.Post);
                HttpRequestKt.url(builder$iv$iv, urlString$iv);
                builder$iv$iv.setMethod(HttpMethod.Post);
                HttpStatement httpStatement = new HttpStatement(builder$iv$iv, $this$post_u24default$iv);
                C01231 c01233 = c01231;
                c01233.L$0 = SpillingKt.nullOutSpilledVariable($this$post_u24default$iv);
                c01231.L$1 = SpillingKt.nullOutSpilledVariable(urlString$iv);
                c01231.L$2 = SpillingKt.nullOutSpilledVariable($this$post_u24default$iv);
                c01231.L$3 = SpillingKt.nullOutSpilledVariable(builder$iv$iv);
                c01231.L$4 = SpillingKt.nullOutSpilledVariable($this$post_u24default$iv);
                c01231.L$5 = SpillingKt.nullOutSpilledVariable(builder$iv$iv);
                c01231.I$0 = animeId;
                c01231.I$1 = episodeId;
                c01231.label = 1;
                if (httpStatement.execute(c01233) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                int i = c01231.I$1;
                int i2 = c01231.I$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x014d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0151  */
    /* JADX WARN: Code duplicated, block: B:20:0x0155  */
    /* JADX WARN: Code duplicated, block: B:23:0x018d A[LOOP:0: B:21:0x0183->B:23:0x018d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x01df  */
    /* JADX WARN: Code duplicated, block: B:31:0x0223  */
    /* JADX WARN: Code duplicated, block: B:37:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:42:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    public final Object login(String email, String password, List<String> list, Continuation<? super AuthResponseDto> continuation) {
        C01141 c01141;
        Object objDecodeDocument;
        KawaiiApiService kawaiiApiService;
        ClientDeviceIdentity device;
        Object objExecute;
        Object objClientDevice;
        HttpMessageBuilder httpRequestBuilder;
        JsonObjectBuilder $this$login_u24lambda_u240_u240;
        boolean z;
        Object body$iv;
        KType kTypeTypeOf;
        KType kTypeTypeOf2;
        Collection destination$iv$iv;
        if (continuation instanceof C01141) {
            C01141 c01142 = (C01141) continuation;
            c01141 = c01142;
            if ((c01142.label & Integer.MIN_VALUE) != 0) {
                c01141.label -= Integer.MIN_VALUE;
            } else {
                c01141 = new C01141(continuation);
            }
        } else {
            c01141 = new C01141(continuation);
        }
        Object $result = c01141.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01141.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CatalogRequestSecurity catalogRequestSecurity = this.catalogSecurity;
                C01141 c01143 = c01141;
                c01143.L$0 = email;
                c01141.L$1 = password;
                c01141.L$2 = list;
                c01141.label = 1;
                objClientDevice = catalogRequestSecurity.clientDevice("https://apiv2.kawaiianimes.app/api", c01143);
                if (objClientDevice == coroutine_suspended) {
                    return coroutine_suspended;
                }
                device = (ClientDeviceIdentity) objClientDevice;
                HttpClient $this$post$iv = this.client;
                kawaiiApiService = this;
                httpRequestBuilder = new HttpRequestBuilder();
                httpRequestBuilder.setMethod(HttpMethod.Post);
                HttpRequestKt.url(httpRequestBuilder, "https://apiv2.kawaiianimes.app/api/auth/login");
                HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
                $this$login_u24lambda_u240_u240 = new JsonObjectBuilder();
                JsonElementBuildersKt.put($this$login_u24lambda_u240_u240, "email", email);
                JsonElementBuildersKt.put($this$login_u24lambda_u240_u240, "password", password);
                JsonElementBuildersKt.put($this$login_u24lambda_u240_u240, "device_id", device.getId());
                JsonElementBuildersKt.put($this$login_u24lambda_u240_u240, "device_name", device.getName());
                JsonElementBuildersKt.put($this$login_u24lambda_u240_u240, "platform", device.getPlatform());
                if (list.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    Iterable $this$map$iv = list;
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        String p0 = (String) item$iv$iv;
                        destination$iv$iv.add(JsonElementKt.JsonPrimitive(p0));
                    }
                    $this$login_u24lambda_u240_u240.put("replace_devices", new JsonArray((List) destination$iv$iv));
                }
                body$iv = $this$login_u24lambda_u240_u240.build();
                if (body$iv != null) {
                    httpRequestBuilder.setBody(body$iv);
                    KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(JsonObject.class);
                    try {
                        kTypeTypeOf = Reflection.typeOf(JsonObject.class);
                    } catch (Throwable unused) {
                        kTypeTypeOf = null;
                    }
                    httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass, false, kTypeTypeOf));
                    break;
                } else {
                    httpRequestBuilder.setBody(NullBody.INSTANCE);
                    KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(JsonObject.class);
                    try {
                        kTypeTypeOf2 = Reflection.typeOf(JsonObject.class);
                    } catch (Throwable unused2) {
                        kTypeTypeOf2 = null;
                    }
                    httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass2, false, kTypeTypeOf2));
                    break;
                }
                httpRequestBuilder.setMethod(HttpMethod.Post);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, $this$post$iv);
                C01141 c01144 = c01141;
                c01144.L$0 = SpillingKt.nullOutSpilledVariable(email);
                c01141.L$1 = SpillingKt.nullOutSpilledVariable(password);
                c01141.L$2 = SpillingKt.nullOutSpilledVariable(list);
                c01141.L$3 = SpillingKt.nullOutSpilledVariable(device);
                c01141.L$4 = SpillingKt.nullOutSpilledVariable($this$post$iv);
                c01141.L$5 = SpillingKt.nullOutSpilledVariable("https://apiv2.kawaiianimes.app/api/auth/login");
                c01141.L$6 = SpillingKt.nullOutSpilledVariable($this$post$iv);
                c01141.L$7 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01141.L$8 = SpillingKt.nullOutSpilledVariable($this$post$iv);
                c01141.L$9 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01141.L$10$5f790d9c = kawaiiApiService;
                c01141.label = 2;
                objExecute = httpStatement.execute(c01144);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                KSerializer<ApiSessionResource> kSerializerSerializer = ApiSessionResource.INSTANCE.serializer();
                C01141 c01145 = c01141;
                c01145.L$0 = SpillingKt.nullOutSpilledVariable(email);
                c01141.L$1 = SpillingKt.nullOutSpilledVariable(password);
                c01141.L$2 = SpillingKt.nullOutSpilledVariable(list);
                c01141.L$3 = SpillingKt.nullOutSpilledVariable(device);
                c01141.L$4 = null;
                c01141.L$5 = null;
                c01141.L$6 = null;
                c01141.L$7 = null;
                c01141.L$8 = null;
                c01141.L$9 = null;
                c01141.L$10$5f790d9c = null;
                c01141.label = 3;
                objDecodeDocument = kawaiiApiService.decodeDocument((HttpResponse) objExecute, kSerializerSerializer, c01145);
                if (objDecodeDocument == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ApiDocument response = (ApiDocument) objDecodeDocument;
                return toLegacy(((ApiSessionResource) response.getData()).getAttributes());
            case 1:
                list = (List) c01141.L$2;
                password = (String) c01141.L$1;
                email = (String) c01141.L$0;
                ResultKt.throwOnFailure($result);
                objClientDevice = $result;
                device = (ClientDeviceIdentity) objClientDevice;
                HttpClient $this$post$iv2 = this.client;
                kawaiiApiService = this;
                httpRequestBuilder = new HttpRequestBuilder();
                httpRequestBuilder.setMethod(HttpMethod.Post);
                HttpRequestKt.url(httpRequestBuilder, "https://apiv2.kawaiianimes.app/api/auth/login");
                HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
                $this$login_u24lambda_u240_u240 = new JsonObjectBuilder();
                JsonElementBuildersKt.put($this$login_u24lambda_u240_u240, "email", email);
                JsonElementBuildersKt.put($this$login_u24lambda_u240_u240, "password", password);
                JsonElementBuildersKt.put($this$login_u24lambda_u240_u240, "device_id", device.getId());
                JsonElementBuildersKt.put($this$login_u24lambda_u240_u240, "device_name", device.getName());
                JsonElementBuildersKt.put($this$login_u24lambda_u240_u240, "platform", device.getPlatform());
                if (list.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    Iterable $this$map$iv2 = list;
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                    while (r0.hasNext()) {
                        String p1 = (String) item$iv$iv;
                        destination$iv$iv.add(JsonElementKt.JsonPrimitive(p1));
                    }
                    $this$login_u24lambda_u240_u240.put("replace_devices", new JsonArray((List) destination$iv$iv));
                }
                body$iv = $this$login_u24lambda_u240_u240.build();
                if (body$iv != null) {
                    httpRequestBuilder.setBody(NullBody.INSTANCE);
                    KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(JsonObject.class);
                    kTypeTypeOf2 = Reflection.typeOf(JsonObject.class);
                    httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass3, false, kTypeTypeOf2));
                } else {
                    httpRequestBuilder.setBody(body$iv);
                    KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(JsonObject.class);
                    kTypeTypeOf = Reflection.typeOf(JsonObject.class);
                    httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass4, false, kTypeTypeOf));
                }
                httpRequestBuilder.setMethod(HttpMethod.Post);
                HttpStatement httpStatement2 = new HttpStatement(httpRequestBuilder, $this$post$iv2);
                C01141 c01146 = c01141;
                c01146.L$0 = SpillingKt.nullOutSpilledVariable(email);
                c01141.L$1 = SpillingKt.nullOutSpilledVariable(password);
                c01141.L$2 = SpillingKt.nullOutSpilledVariable(list);
                c01141.L$3 = SpillingKt.nullOutSpilledVariable(device);
                c01141.L$4 = SpillingKt.nullOutSpilledVariable($this$post$iv2);
                c01141.L$5 = SpillingKt.nullOutSpilledVariable("https://apiv2.kawaiianimes.app/api/auth/login");
                c01141.L$6 = SpillingKt.nullOutSpilledVariable($this$post$iv2);
                c01141.L$7 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01141.L$8 = SpillingKt.nullOutSpilledVariable($this$post$iv2);
                c01141.L$9 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01141.L$10$5f790d9c = kawaiiApiService;
                c01141.label = 2;
                objExecute = httpStatement2.execute(c01146);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                KSerializer<ApiSessionResource> kSerializerSerializer2 = ApiSessionResource.INSTANCE.serializer();
                C01141 c01147 = c01141;
                c01147.L$0 = SpillingKt.nullOutSpilledVariable(email);
                c01141.L$1 = SpillingKt.nullOutSpilledVariable(password);
                c01141.L$2 = SpillingKt.nullOutSpilledVariable(list);
                c01141.L$3 = SpillingKt.nullOutSpilledVariable(device);
                c01141.L$4 = null;
                c01141.L$5 = null;
                c01141.L$6 = null;
                c01141.L$7 = null;
                c01141.L$8 = null;
                c01141.L$9 = null;
                c01141.L$10$5f790d9c = null;
                c01141.label = 3;
                objDecodeDocument = kawaiiApiService.decodeDocument((HttpResponse) objExecute, kSerializerSerializer2, c01147);
                if (objDecodeDocument == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ApiDocument response2 = (ApiDocument) objDecodeDocument;
                return toLegacy(((ApiSessionResource) response2.getData()).getAttributes());
            case 2:
                kawaiiApiService = c01141.L$10$5f790d9c;
                device = (ClientDeviceIdentity) c01141.L$3;
                list = (List) c01141.L$2;
                password = (String) c01141.L$1;
                email = (String) c01141.L$0;
                ResultKt.throwOnFailure($result);
                objExecute = $result;
                KSerializer<ApiSessionResource> kSerializerSerializer3 = ApiSessionResource.INSTANCE.serializer();
                C01141 c01148 = c01141;
                c01148.L$0 = SpillingKt.nullOutSpilledVariable(email);
                c01141.L$1 = SpillingKt.nullOutSpilledVariable(password);
                c01141.L$2 = SpillingKt.nullOutSpilledVariable(list);
                c01141.L$3 = SpillingKt.nullOutSpilledVariable(device);
                c01141.L$4 = null;
                c01141.L$5 = null;
                c01141.L$6 = null;
                c01141.L$7 = null;
                c01141.L$8 = null;
                c01141.L$9 = null;
                c01141.L$10$5f790d9c = null;
                c01141.label = 3;
                objDecodeDocument = kawaiiApiService.decodeDocument((HttpResponse) objExecute, kSerializerSerializer3, c01148);
                if (objDecodeDocument == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ApiDocument response3 = (ApiDocument) objDecodeDocument;
                return toLegacy(((ApiSessionResource) response3.getData()).getAttributes());
            case 3:
                ResultKt.throwOnFailure($result);
                objDecodeDocument = $result;
                ApiDocument response4 = (ApiDocument) objDecodeDocument;
                return toLegacy(((ApiSessionResource) response4.getData()).getAttributes());
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static /* synthetic */ Object login$default$19f6e585(KawaiiApiService kawaiiApiService, String str, String str2, List list, Continuation continuation, int i) {
        if ((i & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        return kawaiiApiService.login(str, str2, list, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0164  */
    /* JADX WARN: Code duplicated, block: B:21:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:23:0x01be  */
    /* JADX WARN: Code duplicated, block: B:24:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:30:0x02af  */
    /* JADX WARN: Code duplicated, block: B:35:0x0389  */
    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    public final Object register(String name, String email, String password, Continuation<? super AuthResponseDto> continuation) {
        C01161 c01161;
        Object objDecodeDocument;
        KawaiiApiService kawaiiApiService;
        ClientDeviceIdentity device;
        Object objExecute;
        Object objClientDevice;
        HttpMessageBuilder httpRequestBuilder;
        Object body$iv;
        KType kTypeTypeOf;
        KType kTypeTypeOf2;
        if (continuation instanceof C01161) {
            C01161 c01162 = (C01161) continuation;
            c01161 = c01162;
            if ((c01162.label & Integer.MIN_VALUE) != 0) {
                c01161.label -= Integer.MIN_VALUE;
            } else {
                c01161 = new C01161(continuation);
            }
        } else {
            c01161 = new C01161(continuation);
        }
        Object $result = c01161.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01161.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CatalogRequestSecurity catalogRequestSecurity = this.catalogSecurity;
                C01161 c01163 = c01161;
                c01163.L$0 = name;
                c01161.L$1 = email;
                c01161.L$2 = password;
                c01161.label = 1;
                objClientDevice = catalogRequestSecurity.clientDevice("https://apiv2.kawaiianimes.app/api", c01163);
                if (objClientDevice == coroutine_suspended) {
                    return coroutine_suspended;
                }
                device = (ClientDeviceIdentity) objClientDevice;
                HttpClient $this$post$iv = this.client;
                kawaiiApiService = this;
                httpRequestBuilder = new HttpRequestBuilder();
                httpRequestBuilder.setMethod(HttpMethod.Post);
                HttpRequestKt.url(httpRequestBuilder, "https://apiv2.kawaiianimes.app/api/auth/register");
                HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
                body$iv = MapsKt.mapOf(new Pair[]{TuplesKt.to("name", name), TuplesKt.to("email", email), TuplesKt.to("password", password), TuplesKt.to("password_confirmation", password), TuplesKt.to("device_id", device.getId()), TuplesKt.to("device_name", device.getName()), TuplesKt.to("platform", device.getPlatform())});
                if (body$iv != null) {
                    if (body$iv instanceof OutgoingContent) {
                        httpRequestBuilder.setBody(body$iv);
                        httpRequestBuilder.setBodyType((TypeInfo) null);
                    } else {
                        httpRequestBuilder.setBody(body$iv);
                        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Map.class);
                        try {
                            kTypeTypeOf = Reflection.typeOf(Map.class, KTypeProjection.invariant(Reflection.typeOf(String.class)), KTypeProjection.invariant(Reflection.typeOf(String.class)));
                        } catch (Throwable unused) {
                            kTypeTypeOf = null;
                        }
                        httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass, false, kTypeTypeOf));
                    }
                    break;
                } else {
                    httpRequestBuilder.setBody(NullBody.INSTANCE);
                    KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Map.class);
                    try {
                        kTypeTypeOf2 = Reflection.typeOf(Map.class, KTypeProjection.invariant(Reflection.typeOf(String.class)), KTypeProjection.invariant(Reflection.typeOf(String.class)));
                    } catch (Throwable unused2) {
                        kTypeTypeOf2 = null;
                    }
                    httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass2, false, kTypeTypeOf2));
                    break;
                }
                httpRequestBuilder.setMethod(HttpMethod.Post);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, $this$post$iv);
                C01161 c01164 = c01161;
                c01164.L$0 = SpillingKt.nullOutSpilledVariable(name);
                c01161.L$1 = SpillingKt.nullOutSpilledVariable(email);
                c01161.L$2 = SpillingKt.nullOutSpilledVariable(password);
                c01161.L$3 = SpillingKt.nullOutSpilledVariable(device);
                c01161.L$4 = SpillingKt.nullOutSpilledVariable($this$post$iv);
                c01161.L$5 = SpillingKt.nullOutSpilledVariable("https://apiv2.kawaiianimes.app/api/auth/register");
                c01161.L$6 = SpillingKt.nullOutSpilledVariable($this$post$iv);
                c01161.L$7 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01161.L$8 = SpillingKt.nullOutSpilledVariable($this$post$iv);
                c01161.L$9 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01161.L$10$5f790d9c = kawaiiApiService;
                c01161.label = 2;
                objExecute = httpStatement.execute(c01164);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                KSerializer<ApiSessionResource> kSerializerSerializer = ApiSessionResource.INSTANCE.serializer();
                C01161 c01165 = c01161;
                c01165.L$0 = SpillingKt.nullOutSpilledVariable(name);
                c01161.L$1 = SpillingKt.nullOutSpilledVariable(email);
                c01161.L$2 = SpillingKt.nullOutSpilledVariable(password);
                c01161.L$3 = SpillingKt.nullOutSpilledVariable(device);
                c01161.L$4 = null;
                c01161.L$5 = null;
                c01161.L$6 = null;
                c01161.L$7 = null;
                c01161.L$8 = null;
                c01161.L$9 = null;
                c01161.L$10$5f790d9c = null;
                c01161.label = 3;
                objDecodeDocument = kawaiiApiService.decodeDocument((HttpResponse) objExecute, kSerializerSerializer, c01165);
                if (objDecodeDocument == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ApiDocument response = (ApiDocument) objDecodeDocument;
                return toLegacy(((ApiSessionResource) response.getData()).getAttributes());
            case 1:
                password = (String) c01161.L$2;
                email = (String) c01161.L$1;
                name = (String) c01161.L$0;
                ResultKt.throwOnFailure($result);
                objClientDevice = $result;
                device = (ClientDeviceIdentity) objClientDevice;
                HttpClient $this$post$iv2 = this.client;
                kawaiiApiService = this;
                httpRequestBuilder = new HttpRequestBuilder();
                httpRequestBuilder.setMethod(HttpMethod.Post);
                HttpRequestKt.url(httpRequestBuilder, "https://apiv2.kawaiianimes.app/api/auth/register");
                HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
                body$iv = MapsKt.mapOf(new Pair[]{TuplesKt.to("name", name), TuplesKt.to("email", email), TuplesKt.to("password", password), TuplesKt.to("password_confirmation", password), TuplesKt.to("device_id", device.getId()), TuplesKt.to("device_name", device.getName()), TuplesKt.to("platform", device.getPlatform())});
                if (body$iv != null) {
                    httpRequestBuilder.setBody(NullBody.INSTANCE);
                    KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Map.class);
                    kTypeTypeOf2 = Reflection.typeOf(Map.class, KTypeProjection.invariant(Reflection.typeOf(String.class)), KTypeProjection.invariant(Reflection.typeOf(String.class)));
                    httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass3, false, kTypeTypeOf2));
                } else if (body$iv instanceof OutgoingContent) {
                    httpRequestBuilder.setBody(body$iv);
                    httpRequestBuilder.setBodyType((TypeInfo) null);
                } else {
                    httpRequestBuilder.setBody(body$iv);
                    KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Map.class);
                    kTypeTypeOf = Reflection.typeOf(Map.class, KTypeProjection.invariant(Reflection.typeOf(String.class)), KTypeProjection.invariant(Reflection.typeOf(String.class)));
                    httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass4, false, kTypeTypeOf));
                }
                httpRequestBuilder.setMethod(HttpMethod.Post);
                HttpStatement httpStatement2 = new HttpStatement(httpRequestBuilder, $this$post$iv2);
                C01161 c01166 = c01161;
                c01166.L$0 = SpillingKt.nullOutSpilledVariable(name);
                c01161.L$1 = SpillingKt.nullOutSpilledVariable(email);
                c01161.L$2 = SpillingKt.nullOutSpilledVariable(password);
                c01161.L$3 = SpillingKt.nullOutSpilledVariable(device);
                c01161.L$4 = SpillingKt.nullOutSpilledVariable($this$post$iv2);
                c01161.L$5 = SpillingKt.nullOutSpilledVariable("https://apiv2.kawaiianimes.app/api/auth/register");
                c01161.L$6 = SpillingKt.nullOutSpilledVariable($this$post$iv2);
                c01161.L$7 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01161.L$8 = SpillingKt.nullOutSpilledVariable($this$post$iv2);
                c01161.L$9 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01161.L$10$5f790d9c = kawaiiApiService;
                c01161.label = 2;
                objExecute = httpStatement2.execute(c01166);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                KSerializer<ApiSessionResource> kSerializerSerializer2 = ApiSessionResource.INSTANCE.serializer();
                C01161 c01167 = c01161;
                c01167.L$0 = SpillingKt.nullOutSpilledVariable(name);
                c01161.L$1 = SpillingKt.nullOutSpilledVariable(email);
                c01161.L$2 = SpillingKt.nullOutSpilledVariable(password);
                c01161.L$3 = SpillingKt.nullOutSpilledVariable(device);
                c01161.L$4 = null;
                c01161.L$5 = null;
                c01161.L$6 = null;
                c01161.L$7 = null;
                c01161.L$8 = null;
                c01161.L$9 = null;
                c01161.L$10$5f790d9c = null;
                c01161.label = 3;
                objDecodeDocument = kawaiiApiService.decodeDocument((HttpResponse) objExecute, kSerializerSerializer2, c01167);
                if (objDecodeDocument == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ApiDocument response2 = (ApiDocument) objDecodeDocument;
                return toLegacy(((ApiSessionResource) response2.getData()).getAttributes());
            case 2:
                kawaiiApiService = c01161.L$10$5f790d9c;
                device = (ClientDeviceIdentity) c01161.L$3;
                password = (String) c01161.L$2;
                email = (String) c01161.L$1;
                name = (String) c01161.L$0;
                ResultKt.throwOnFailure($result);
                objExecute = $result;
                KSerializer<ApiSessionResource> kSerializerSerializer3 = ApiSessionResource.INSTANCE.serializer();
                C01161 c01168 = c01161;
                c01168.L$0 = SpillingKt.nullOutSpilledVariable(name);
                c01161.L$1 = SpillingKt.nullOutSpilledVariable(email);
                c01161.L$2 = SpillingKt.nullOutSpilledVariable(password);
                c01161.L$3 = SpillingKt.nullOutSpilledVariable(device);
                c01161.L$4 = null;
                c01161.L$5 = null;
                c01161.L$6 = null;
                c01161.L$7 = null;
                c01161.L$8 = null;
                c01161.L$9 = null;
                c01161.L$10$5f790d9c = null;
                c01161.label = 3;
                objDecodeDocument = kawaiiApiService.decodeDocument((HttpResponse) objExecute, kSerializerSerializer3, c01168);
                if (objDecodeDocument == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ApiDocument response3 = (ApiDocument) objDecodeDocument;
                return toLegacy(((ApiSessionResource) response3.getData()).getAttributes());
            case 3:
                ResultKt.throwOnFailure($result);
                objDecodeDocument = $result;
                ApiDocument response4 = (ApiDocument) objDecodeDocument;
                return toLegacy(((ApiSessionResource) response4.getData()).getAttributes());
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object requestPasswordCode(String email, Continuation<? super Unit> continuation) {
        C01191 c01191;
        KType kTypeTypeOf;
        KType kTypeTypeOf2;
        if (continuation instanceof C01191) {
            C01191 c01192 = (C01191) continuation;
            c01191 = c01192;
            if ((c01192.label & Integer.MIN_VALUE) != 0) {
                c01191.label -= Integer.MIN_VALUE;
            } else {
                c01191 = new C01191(continuation);
            }
        } else {
            c01191 = new C01191(continuation);
        }
        Object $result = c01191.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01191.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                HttpClient $this$post$iv = this.client;
                HttpMessageBuilder httpRequestBuilder = new HttpRequestBuilder();
                httpRequestBuilder.setMethod(HttpMethod.Post);
                HttpRequestKt.url(httpRequestBuilder, "https://apiv2.kawaiianimes.app/api/auth/password-resets");
                HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
                Object body$iv = MapsKt.mapOf(TuplesKt.to("email", email));
                if (body$iv == null) {
                    httpRequestBuilder.setBody(NullBody.INSTANCE);
                    KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Map.class);
                    try {
                        kTypeTypeOf2 = Reflection.typeOf(Map.class, KTypeProjection.invariant(Reflection.typeOf(String.class)), KTypeProjection.invariant(Reflection.typeOf(String.class)));
                    } catch (Throwable unused) {
                        kTypeTypeOf2 = null;
                    }
                    httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass, false, kTypeTypeOf2));
                } else if (body$iv instanceof OutgoingContent) {
                    httpRequestBuilder.setBody(body$iv);
                    httpRequestBuilder.setBodyType((TypeInfo) null);
                } else {
                    httpRequestBuilder.setBody(body$iv);
                    KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Map.class);
                    try {
                        kTypeTypeOf = Reflection.typeOf(Map.class, KTypeProjection.invariant(Reflection.typeOf(String.class)), KTypeProjection.invariant(Reflection.typeOf(String.class)));
                    } catch (Throwable unused2) {
                        kTypeTypeOf = null;
                    }
                    httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass2, false, kTypeTypeOf));
                }
                httpRequestBuilder.setMethod(HttpMethod.Post);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, $this$post$iv);
                C01191 c01193 = c01191;
                c01193.L$0 = SpillingKt.nullOutSpilledVariable(email);
                c01191.L$1 = SpillingKt.nullOutSpilledVariable($this$post$iv);
                c01191.L$2 = SpillingKt.nullOutSpilledVariable("https://apiv2.kawaiianimes.app/api/auth/password-resets");
                c01191.L$3 = SpillingKt.nullOutSpilledVariable($this$post$iv);
                c01191.L$4 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01191.L$5 = SpillingKt.nullOutSpilledVariable($this$post$iv);
                c01191.L$6 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01191.label = 1;
                if (httpStatement.execute(c01193) == coroutine_suspended) {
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

    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    public final Object restorePassword(String email, String code, String newPassword, Continuation<? super Unit> continuation) {
        C01211 c01211;
        KType kTypeTypeOf;
        KType kTypeTypeOf2;
        if (continuation instanceof C01211) {
            C01211 c01212 = (C01211) continuation;
            c01211 = c01212;
            if ((c01212.label & Integer.MIN_VALUE) != 0) {
                c01211.label -= Integer.MIN_VALUE;
            } else {
                c01211 = new C01211(continuation);
            }
        } else {
            c01211 = new C01211(continuation);
        }
        Object $result = c01211.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01211.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                HttpClient $this$put$iv = this.client;
                HttpMessageBuilder httpRequestBuilder = new HttpRequestBuilder();
                httpRequestBuilder.setMethod(HttpMethod.Put);
                HttpRequestKt.url(httpRequestBuilder, "https://apiv2.kawaiianimes.app/api/auth/password-resets");
                HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
                Object body$iv = MapsKt.mapOf(new Pair[]{TuplesKt.to("email", email), TuplesKt.to("code", code), TuplesKt.to("password", newPassword), TuplesKt.to("password_confirmation", newPassword)});
                if (body$iv == null) {
                    httpRequestBuilder.setBody(NullBody.INSTANCE);
                    KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Map.class);
                    try {
                        kTypeTypeOf2 = Reflection.typeOf(Map.class, KTypeProjection.invariant(Reflection.typeOf(String.class)), KTypeProjection.invariant(Reflection.typeOf(String.class)));
                    } catch (Throwable unused) {
                        kTypeTypeOf2 = null;
                    }
                    httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass, false, kTypeTypeOf2));
                } else if (body$iv instanceof OutgoingContent) {
                    httpRequestBuilder.setBody(body$iv);
                    httpRequestBuilder.setBodyType((TypeInfo) null);
                } else {
                    httpRequestBuilder.setBody(body$iv);
                    KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Map.class);
                    try {
                        kTypeTypeOf = Reflection.typeOf(Map.class, KTypeProjection.invariant(Reflection.typeOf(String.class)), KTypeProjection.invariant(Reflection.typeOf(String.class)));
                    } catch (Throwable unused2) {
                        kTypeTypeOf = null;
                    }
                    httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass2, false, kTypeTypeOf));
                }
                httpRequestBuilder.setMethod(HttpMethod.Put);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, $this$put$iv);
                C01211 c01213 = c01211;
                c01213.L$0 = SpillingKt.nullOutSpilledVariable(email);
                c01211.L$1 = SpillingKt.nullOutSpilledVariable(code);
                c01211.L$2 = SpillingKt.nullOutSpilledVariable(newPassword);
                c01211.L$3 = SpillingKt.nullOutSpilledVariable($this$put$iv);
                c01211.L$4 = SpillingKt.nullOutSpilledVariable("https://apiv2.kawaiianimes.app/api/auth/password-resets");
                c01211.L$5 = SpillingKt.nullOutSpilledVariable($this$put$iv);
                c01211.L$6 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01211.L$7 = SpillingKt.nullOutSpilledVariable($this$put$iv);
                c01211.L$8 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01211.label = 1;
                if (httpStatement.execute(c01213) == coroutine_suspended) {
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

    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object logout(String token, Continuation<? super Unit> continuation) {
        C01151 c01151;
        if (continuation instanceof C01151) {
            C01151 c01152 = (C01151) continuation;
            c01151 = c01152;
            if ((c01152.label & Integer.MIN_VALUE) != 0) {
                c01151.label -= Integer.MIN_VALUE;
            } else {
                c01151 = new C01151(continuation);
            }
        } else {
            c01151 = new C01151(continuation);
        }
        Object $result = c01151.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01151.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                HttpClient $this$delete$iv = this.client;
                HttpMessageBuilder httpRequestBuilder = new HttpRequestBuilder();
                httpRequestBuilder.setMethod(HttpMethod.Delete);
                HttpRequestKt.url(httpRequestBuilder, "https://apiv2.kawaiianimes.app/api/me/session");
                UtilsKt.header(httpRequestBuilder, "Authorization", "Bearer " + token);
                httpRequestBuilder.setMethod(HttpMethod.Delete);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, $this$delete$iv);
                C01151 c01153 = c01151;
                c01153.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01151.L$1 = SpillingKt.nullOutSpilledVariable($this$delete$iv);
                c01151.L$2 = SpillingKt.nullOutSpilledVariable("https://apiv2.kawaiianimes.app/api/me/session");
                c01151.L$3 = SpillingKt.nullOutSpilledVariable($this$delete$iv);
                c01151.L$4 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01151.L$5 = SpillingKt.nullOutSpilledVariable($this$delete$iv);
                c01151.L$6 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01151.label = 1;
                if (httpStatement.execute(c01153) == coroutine_suspended) {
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

    /* JADX WARN: Code duplicated, block: B:20:0x01df  */
    /* JADX WARN: Code duplicated, block: B:25:0x020f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0219  */
    /* JADX WARN: Code duplicated, block: B:29:0x022f  */
    /* JADX WARN: Code duplicated, block: B:35:0x026d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0271  */
    /* JADX WARN: Code duplicated, block: B:39:0x0279  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object getUserData(String token, Continuation<? super UserDto> continuation) {
        C01131 c01131;
        HttpResponse response;
        Object objBodyNullable;
        Object objExecute;
        String date;
        Object obj;
        Object obj2;
        Object obj3;
        Long l;
        KType kTypeTypeOf;
        if (continuation instanceof C01131) {
            C01131 c01132 = (C01131) continuation;
            c01131 = c01132;
            if ((c01132.label & Integer.MIN_VALUE) != 0) {
                c01131.label -= Integer.MIN_VALUE;
            } else {
                c01131 = new C01131(continuation);
            }
        } else {
            c01131 = new C01131(continuation);
        }
        Object $result = c01131.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01131.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                HttpClient $this$get$iv = this.client;
                HttpMessageBuilder httpRequestBuilder = new HttpRequestBuilder();
                HttpRequestKt.url(httpRequestBuilder, "https://apiv2.kawaiianimes.app/api/me");
                UtilsKt.header(httpRequestBuilder, "Authorization", "Bearer " + token);
                httpRequestBuilder.setMethod(HttpMethod.Get);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, $this$get$iv);
                C01131 c01133 = c01131;
                c01133.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01131.L$1 = SpillingKt.nullOutSpilledVariable($this$get$iv);
                c01131.L$2 = SpillingKt.nullOutSpilledVariable("https://apiv2.kawaiianimes.app/api/me");
                c01131.L$3 = SpillingKt.nullOutSpilledVariable($this$get$iv);
                c01131.L$4 = SpillingKt.nullOutSpilledVariable($this$get$iv);
                c01131.L$5 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01131.L$6 = SpillingKt.nullOutSpilledVariable($this$get$iv);
                c01131.L$7 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01131.label = 1;
                objExecute = httpStatement.execute(c01133);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                response = (HttpResponse) objExecute;
                HttpClientCall call = response.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ApiUserDto.class);
                try {
                    kTypeTypeOf = Reflection.typeOf(ApiUserDto.class);
                    break;
                } catch (Throwable unused) {
                    kTypeTypeOf = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, false, kTypeTypeOf);
                C01131 c01134 = c01131;
                c01134.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01131.L$1 = response;
                c01131.L$2 = SpillingKt.nullOutSpilledVariable(response);
                c01131.L$3 = this;
                c01131.L$4 = null;
                c01131.L$5 = null;
                c01131.L$6 = null;
                c01131.L$7 = null;
                c01131.label = 2;
                objBodyNullable = call.bodyNullable(typeInfo, c01134);
                if (objBodyNullable == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (objBodyNullable == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.darkdeveloper.kawaiianimes.data.remote.dto.ApiUserDto");
                }
                UserDto user = toLegacy((ApiUserDto) objBodyNullable);
                date = response.getHeaders().get("Date");
                if (date != null) {
                    try {
                        Result.Companion companion = Result.Companion;
                        KawaiiApiService kawaiiApiService = this;
                        obj = Result.constructor-impl(Boxing.boxLong(DateUtilsKt.fromHttpToGmtDate(date).getTimestamp() / 1000));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    obj2 = obj;
                    if (Result.isFailure-impl(obj2)) {
                        obj3 = null;
                    } else {
                        obj3 = obj2;
                    }
                    l = (Long) obj3;
                    if (l != null) {
                        long it = l.longValue();
                        this.premiumTime.acceptServerTime$KawaiiAnimesKMP_composeApp(it);
                    }
                    break;
                }
                return user;
            case 1:
                token = (String) c01131.L$0;
                ResultKt.throwOnFailure($result);
                objExecute = $result;
                response = (HttpResponse) objExecute;
                HttpClientCall call2 = response.getCall();
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(ApiUserDto.class);
                kTypeTypeOf = Reflection.typeOf(ApiUserDto.class);
                TypeInfo typeInfo2 = new TypeInfo(orCreateKotlinClass2, false, kTypeTypeOf);
                C01131 c01135 = c01131;
                c01135.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01131.L$1 = response;
                c01131.L$2 = SpillingKt.nullOutSpilledVariable(response);
                c01131.L$3 = this;
                c01131.L$4 = null;
                c01131.L$5 = null;
                c01131.L$6 = null;
                c01131.L$7 = null;
                c01131.label = 2;
                objBodyNullable = call2.bodyNullable(typeInfo2, c01135);
                if (objBodyNullable == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (objBodyNullable == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.darkdeveloper.kawaiianimes.data.remote.dto.ApiUserDto");
                }
                UserDto user2 = toLegacy((ApiUserDto) objBodyNullable);
                date = response.getHeaders().get("Date");
                if (date != null) {
                    Result.Companion companion3 = Result.Companion;
                    KawaiiApiService kawaiiApiService2 = this;
                    obj = Result.constructor-impl(Boxing.boxLong(DateUtilsKt.fromHttpToGmtDate(date).getTimestamp() / 1000));
                    obj2 = obj;
                    if (Result.isFailure-impl(obj2)) {
                        obj3 = null;
                    } else {
                        obj3 = obj2;
                    }
                    l = (Long) obj3;
                    if (l != null) {
                        long it2 = l.longValue();
                        this.premiumTime.acceptServerTime$KawaiiAnimesKMP_composeApp(it2);
                    }
                }
                return user2;
            case 2:
                response = (HttpResponse) c01131.L$1;
                ResultKt.throwOnFailure($result);
                objBodyNullable = $result;
                if (objBodyNullable == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.darkdeveloper.kawaiianimes.data.remote.dto.ApiUserDto");
                }
                UserDto user3 = toLegacy((ApiUserDto) objBodyNullable);
                date = response.getHeaders().get("Date");
                if (date != null) {
                    Result.Companion companion4 = Result.Companion;
                    KawaiiApiService kawaiiApiService3 = this;
                    obj = Result.constructor-impl(Boxing.boxLong(DateUtilsKt.fromHttpToGmtDate(date).getTimestamp() / 1000));
                    obj2 = obj;
                    if (Result.isFailure-impl(obj2)) {
                        obj3 = null;
                    } else {
                        obj3 = obj2;
                    }
                    l = (Long) obj3;
                    if (l != null) {
                        long it3 = l.longValue();
                        this.premiumTime.acceptServerTime$KawaiiAnimesKMP_composeApp(it3);
                    }
                }
                return user3;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:22:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:24:0x0208  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object renewPremiumEntitlement(String token, Continuation<? super PremiumEntitlementResponseDto> continuation) {
        C01181 c01181;
        long started;
        Object objDecodeDocument;
        KawaiiApiService kawaiiApiService;
        Object objExecute;
        ApiDocument response;
        if (continuation instanceof C01181) {
            C01181 c01182 = (C01181) continuation;
            c01181 = c01182;
            if ((c01182.label & Integer.MIN_VALUE) != 0) {
                c01181.label -= Integer.MIN_VALUE;
            } else {
                c01181 = new C01181(continuation);
            }
        } else {
            c01181 = new C01181(continuation);
        }
        Object $result = c01181.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01181.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                started = ElapsedTime_desktopKt.elapsedRealtimeMillis();
                HttpClient $this$post$iv = this.client;
                kawaiiApiService = this;
                HttpMessageBuilder httpRequestBuilder = new HttpRequestBuilder();
                httpRequestBuilder.setMethod(HttpMethod.Post);
                HttpRequestKt.url(httpRequestBuilder, "https://apiv2.kawaiianimes.app/api/me/premium/license");
                UtilsKt.header(httpRequestBuilder, "Authorization", "Bearer " + token);
                httpRequestBuilder.setMethod(HttpMethod.Post);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, $this$post$iv);
                C01181 c01183 = c01181;
                c01183.L$0 = token;
                c01181.L$1 = SpillingKt.nullOutSpilledVariable($this$post$iv);
                c01181.L$2 = SpillingKt.nullOutSpilledVariable("https://apiv2.kawaiianimes.app/api/me/premium/license");
                c01181.L$3 = SpillingKt.nullOutSpilledVariable($this$post$iv);
                c01181.L$4 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01181.L$5 = SpillingKt.nullOutSpilledVariable($this$post$iv);
                c01181.L$6 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01181.L$7$5f790d9c = kawaiiApiService;
                c01181.J$0 = started;
                c01181.label = 1;
                objExecute = httpStatement.execute(c01183);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                KSerializer<ApiPremiumLicenseDto> kSerializerSerializer = ApiPremiumLicenseDto.INSTANCE.serializer();
                C01181 c01184 = c01181;
                c01184.L$0 = token;
                c01181.L$1 = null;
                c01181.L$2 = null;
                c01181.L$3 = null;
                c01181.L$4 = null;
                c01181.L$5 = null;
                c01181.L$6 = null;
                c01181.L$7$5f790d9c = null;
                c01181.J$0 = started;
                c01181.label = 2;
                objDecodeDocument = kawaiiApiService.decodeDocument((HttpResponse) objExecute, kSerializerSerializer, c01184);
                if (objDecodeDocument == coroutine_suspended) {
                    return coroutine_suspended;
                }
                response = (ApiDocument) objDecodeDocument;
                if (this.premiumTime.acceptFreshResponse$KawaiiAnimesKMP_composeApp(((ApiPremiumLicenseDto) response.getData()).getLicense(), token, ElapsedTime_desktopKt.elapsedRealtimeMillis() - started)) {
                    return new PremiumEntitlementResponseDto(((ApiPremiumLicenseDto) response.getData()).getLicense());
                }
                throw new IllegalStateException("La licencia Premium recibida no es válida para esta sesión".toString());
            case 1:
                started = c01181.J$0;
                kawaiiApiService = c01181.L$7$5f790d9c;
                token = (String) c01181.L$0;
                ResultKt.throwOnFailure($result);
                objExecute = $result;
                KSerializer<ApiPremiumLicenseDto> kSerializerSerializer2 = ApiPremiumLicenseDto.INSTANCE.serializer();
                C01181 c01185 = c01181;
                c01185.L$0 = token;
                c01181.L$1 = null;
                c01181.L$2 = null;
                c01181.L$3 = null;
                c01181.L$4 = null;
                c01181.L$5 = null;
                c01181.L$6 = null;
                c01181.L$7$5f790d9c = null;
                c01181.J$0 = started;
                c01181.label = 2;
                objDecodeDocument = kawaiiApiService.decodeDocument((HttpResponse) objExecute, kSerializerSerializer2, c01185);
                if (objDecodeDocument == coroutine_suspended) {
                    return coroutine_suspended;
                }
                response = (ApiDocument) objDecodeDocument;
                if (this.premiumTime.acceptFreshResponse$KawaiiAnimesKMP_composeApp(((ApiPremiumLicenseDto) response.getData()).getLicense(), token, ElapsedTime_desktopKt.elapsedRealtimeMillis() - started)) {
                    throw new IllegalStateException("La licencia Premium recibida no es válida para esta sesión".toString());
                }
                return new PremiumEntitlementResponseDto(((ApiPremiumLicenseDto) response.getData()).getLicense());
            case 2:
                started = c01181.J$0;
                token = (String) c01181.L$0;
                ResultKt.throwOnFailure($result);
                objDecodeDocument = $result;
                response = (ApiDocument) objDecodeDocument;
                if (this.premiumTime.acceptFreshResponse$KawaiiAnimesKMP_composeApp(((ApiPremiumLicenseDto) response.getData()).getLicense(), token, ElapsedTime_desktopKt.elapsedRealtimeMillis() - started)) {
                    throw new IllegalStateException("La licencia Premium recibida no es válida para esta sesión".toString());
                }
                return new PremiumEntitlementResponseDto(((ApiPremiumLicenseDto) response.getData()).getLicense());
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object revokePremiumDevice(String token, String deviceId, Continuation<? super ApiPremiumSessionDto> continuation) {
        C01221 c01221;
        Object objDecodeDocument;
        KawaiiApiService kawaiiApiService;
        Object objExecute;
        KType kTypeTypeOf;
        KType kTypeTypeOf2;
        if (continuation instanceof C01221) {
            C01221 c01222 = (C01221) continuation;
            c01221 = c01222;
            if ((c01222.label & Integer.MIN_VALUE) != 0) {
                c01221.label -= Integer.MIN_VALUE;
            } else {
                c01221 = new C01221(continuation);
            }
        } else {
            c01221 = new C01221(continuation);
        }
        Object $result = c01221.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01221.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                HttpClient $this$delete$iv = this.client;
                String urlString$iv = "https://apiv2.kawaiianimes.app/api/me/premium/devices/" + deviceId;
                kawaiiApiService = this;
                HttpMessageBuilder httpRequestBuilder = new HttpRequestBuilder();
                httpRequestBuilder.setMethod(HttpMethod.Delete);
                HttpRequestKt.url(httpRequestBuilder, urlString$iv);
                UtilsKt.header(httpRequestBuilder, "Authorization", "Bearer " + token);
                HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
                Object body$iv = MapsKt.mapOf(TuplesKt.to("confirm", Boxing.boxBoolean(true)));
                if (body$iv != null) {
                    if (body$iv instanceof OutgoingContent) {
                        httpRequestBuilder.setBody(body$iv);
                        httpRequestBuilder.setBodyType((TypeInfo) null);
                    } else {
                        httpRequestBuilder.setBody(body$iv);
                        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Map.class);
                        try {
                            kTypeTypeOf = Reflection.typeOf(Map.class, KTypeProjection.invariant(Reflection.typeOf(String.class)), KTypeProjection.invariant(Reflection.typeOf(Boolean.TYPE)));
                        } catch (Throwable unused) {
                            kTypeTypeOf = null;
                        }
                        httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass, false, kTypeTypeOf));
                    }
                    break;
                } else {
                    httpRequestBuilder.setBody(NullBody.INSTANCE);
                    KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Map.class);
                    try {
                        kTypeTypeOf2 = Reflection.typeOf(Map.class, KTypeProjection.invariant(Reflection.typeOf(String.class)), KTypeProjection.invariant(Reflection.typeOf(Boolean.TYPE)));
                    } catch (Throwable unused2) {
                        kTypeTypeOf2 = null;
                    }
                    httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass2, false, kTypeTypeOf2));
                    break;
                }
                httpRequestBuilder.setMethod(HttpMethod.Delete);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, $this$delete$iv);
                C01221 c01223 = c01221;
                c01223.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01221.L$1 = SpillingKt.nullOutSpilledVariable(deviceId);
                c01221.L$2 = SpillingKt.nullOutSpilledVariable($this$delete$iv);
                c01221.L$3 = SpillingKt.nullOutSpilledVariable(urlString$iv);
                c01221.L$4 = SpillingKt.nullOutSpilledVariable($this$delete$iv);
                c01221.L$5 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01221.L$6 = SpillingKt.nullOutSpilledVariable($this$delete$iv);
                c01221.L$7 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01221.L$8$5f790d9c = kawaiiApiService;
                c01221.label = 1;
                objExecute = httpStatement.execute(c01223);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                KSerializer<ApiPremiumSessionDto> kSerializerSerializer = ApiPremiumSessionDto.INSTANCE.serializer();
                C01221 c01224 = c01221;
                c01224.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01221.L$1 = SpillingKt.nullOutSpilledVariable(deviceId);
                c01221.L$2 = null;
                c01221.L$3 = null;
                c01221.L$4 = null;
                c01221.L$5 = null;
                c01221.L$6 = null;
                c01221.L$7 = null;
                c01221.L$8$5f790d9c = null;
                c01221.label = 2;
                objDecodeDocument = kawaiiApiService.decodeDocument((HttpResponse) objExecute, kSerializerSerializer, c01224);
                if (objDecodeDocument == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return ((ApiDocument) objDecodeDocument).getData();
            case 1:
                kawaiiApiService = c01221.L$8$5f790d9c;
                deviceId = (String) c01221.L$1;
                token = (String) c01221.L$0;
                ResultKt.throwOnFailure($result);
                objExecute = $result;
                KSerializer<ApiPremiumSessionDto> kSerializerSerializer2 = ApiPremiumSessionDto.INSTANCE.serializer();
                C01221 c01225 = c01221;
                c01225.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01221.L$1 = SpillingKt.nullOutSpilledVariable(deviceId);
                c01221.L$2 = null;
                c01221.L$3 = null;
                c01221.L$4 = null;
                c01221.L$5 = null;
                c01221.L$6 = null;
                c01221.L$7 = null;
                c01221.L$8$5f790d9c = null;
                c01221.label = 2;
                objDecodeDocument = kawaiiApiService.decodeDocument((HttpResponse) objExecute, kSerializerSerializer2, c01225);
                if (objDecodeDocument == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return ((ApiDocument) objDecodeDocument).getData();
            case 2:
                ResultKt.throwOnFailure($result);
                objDecodeDocument = $result;
                return ((ApiDocument) objDecodeDocument).getData();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object getPremiumSession(String token, Continuation<? super ApiPremiumSessionDto> continuation) {
        C01121 c01121;
        Object objDecodeDocument;
        KawaiiApiService kawaiiApiService;
        Object objExecute;
        if (continuation instanceof C01121) {
            C01121 c01122 = (C01121) continuation;
            c01121 = c01122;
            if ((c01122.label & Integer.MIN_VALUE) != 0) {
                c01121.label -= Integer.MIN_VALUE;
            } else {
                c01121 = new C01121(continuation);
            }
        } else {
            c01121 = new C01121(continuation);
        }
        Object $result = c01121.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01121.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                HttpClient $this$get$iv = this.client;
                kawaiiApiService = this;
                HttpMessageBuilder httpRequestBuilder = new HttpRequestBuilder();
                HttpRequestKt.url(httpRequestBuilder, "https://apiv2.kawaiianimes.app/api/me/premium/session");
                UtilsKt.header(httpRequestBuilder, "Authorization", "Bearer " + token);
                httpRequestBuilder.setMethod(HttpMethod.Get);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, $this$get$iv);
                C01121 c01123 = c01121;
                c01123.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01121.L$1 = SpillingKt.nullOutSpilledVariable($this$get$iv);
                c01121.L$2 = SpillingKt.nullOutSpilledVariable("https://apiv2.kawaiianimes.app/api/me/premium/session");
                c01121.L$3 = SpillingKt.nullOutSpilledVariable($this$get$iv);
                c01121.L$4 = SpillingKt.nullOutSpilledVariable($this$get$iv);
                c01121.L$5 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01121.L$6 = SpillingKt.nullOutSpilledVariable($this$get$iv);
                c01121.L$7 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01121.L$8$5f790d9c = kawaiiApiService;
                c01121.label = 1;
                objExecute = httpStatement.execute(c01123);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                KSerializer<ApiPremiumSessionDto> kSerializerSerializer = ApiPremiumSessionDto.INSTANCE.serializer();
                C01121 c01124 = c01121;
                c01124.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01121.L$1 = null;
                c01121.L$2 = null;
                c01121.L$3 = null;
                c01121.L$4 = null;
                c01121.L$5 = null;
                c01121.L$6 = null;
                c01121.L$7 = null;
                c01121.L$8$5f790d9c = null;
                c01121.label = 2;
                objDecodeDocument = kawaiiApiService.decodeDocument((HttpResponse) objExecute, kSerializerSerializer, c01124);
                if (objDecodeDocument == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return ((ApiDocument) objDecodeDocument).getData();
            case 1:
                kawaiiApiService = c01121.L$8$5f790d9c;
                token = (String) c01121.L$0;
                ResultKt.throwOnFailure($result);
                objExecute = $result;
                KSerializer<ApiPremiumSessionDto> kSerializerSerializer2 = ApiPremiumSessionDto.INSTANCE.serializer();
                C01121 c01125 = c01121;
                c01125.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01121.L$1 = null;
                c01121.L$2 = null;
                c01121.L$3 = null;
                c01121.L$4 = null;
                c01121.L$5 = null;
                c01121.L$6 = null;
                c01121.L$7 = null;
                c01121.L$8$5f790d9c = null;
                c01121.label = 2;
                objDecodeDocument = kawaiiApiService.decodeDocument((HttpResponse) objExecute, kSerializerSerializer2, c01125);
                if (objDecodeDocument == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return ((ApiDocument) objDecodeDocument).getData();
            case 2:
                ResultKt.throwOnFailure($result);
                objDecodeDocument = $result;
                return ((ApiDocument) objDecodeDocument).getData();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x039a  */
    /* JADX WARN: Code duplicated, block: B:39:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:41:0x03df  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object updateAppearance(String token, ProfileAppearance appearance, Continuation<? super UserDto> continuation) {
        C01271 c01271;
        Object objBodyNullable;
        KawaiiApiService kawaiiApiService;
        ProfileAppearance selected;
        Object objExecute;
        KType kTypeTypeOf;
        KType kTypeTypeOf2;
        KType kTypeTypeOf3;
        if (continuation instanceof C01271) {
            C01271 c01272 = (C01271) continuation;
            c01271 = c01272;
            if ((c01272.label & Integer.MIN_VALUE) != 0) {
                c01271.label -= Integer.MIN_VALUE;
            } else {
                c01271 = new C01271(continuation);
            }
        } else {
            c01271 = new C01271(continuation);
        }
        Object $result = c01271.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01271.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                selected = appearance.normalized();
                HttpClient $this$patch$iv = this.client;
                kawaiiApiService = this;
                HttpMessageBuilder httpRequestBuilder = new HttpRequestBuilder();
                httpRequestBuilder.setMethod(HttpMethod.Patch);
                HttpRequestKt.url(httpRequestBuilder, "https://apiv2.kawaiianimes.app/api/me/appearance");
                UtilsKt.header(httpRequestBuilder, "Authorization", "Bearer " + token);
                UtilsKt.header(httpRequestBuilder, "X-Kawaii-Remote-Frames", "1");
                HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
                JsonObjectBuilder $this$updateAppearance_u24lambda_u240_u240 = new JsonObjectBuilder();
                JsonElementBuildersKt.put($this$updateAppearance_u24lambda_u240_u240, "avatar_frame_id", selected.getAvatarFrameId());
                JsonElementBuildersKt.put($this$updateAppearance_u24lambda_u240_u240, "name_style_id", selected.getNameStyleId());
                Iterable $this$map$iv = selected.getNameColors();
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    String it = (String) item$iv$iv;
                    destination$iv$iv.add(JsonElementKt.JsonPrimitive(it));
                }
                $this$updateAppearance_u24lambda_u240_u240.put("name_colors", new JsonArray((List) destination$iv$iv));
                JsonElementBuildersKt.put($this$updateAppearance_u24lambda_u240_u240, "name_effect_id", selected.getNameEffectId());
                JsonElementBuildersKt.put($this$updateAppearance_u24lambda_u240_u240, "animations_enabled", Boxing.boxBoolean(selected.getAnimationsEnabled()));
                Object body$iv = $this$updateAppearance_u24lambda_u240_u240.build();
                if (body$iv != null) {
                    httpRequestBuilder.setBody(body$iv);
                    KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(JsonObject.class);
                    try {
                        kTypeTypeOf2 = Reflection.typeOf(JsonObject.class);
                    } catch (Throwable unused) {
                        kTypeTypeOf2 = null;
                    }
                    httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass, false, kTypeTypeOf2));
                    break;
                } else {
                    httpRequestBuilder.setBody(NullBody.INSTANCE);
                    KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(JsonObject.class);
                    try {
                        kTypeTypeOf3 = Reflection.typeOf(JsonObject.class);
                    } catch (Throwable unused2) {
                        kTypeTypeOf3 = null;
                    }
                    httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass2, false, kTypeTypeOf3));
                    break;
                }
                httpRequestBuilder.setMethod(HttpMethod.Patch);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, $this$patch$iv);
                C01271 c01273 = c01271;
                c01273.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01271.L$1 = SpillingKt.nullOutSpilledVariable(appearance);
                c01271.L$2 = SpillingKt.nullOutSpilledVariable(selected);
                c01271.L$3 = SpillingKt.nullOutSpilledVariable($this$patch$iv);
                c01271.L$4 = SpillingKt.nullOutSpilledVariable("https://apiv2.kawaiianimes.app/api/me/appearance");
                c01271.L$5 = SpillingKt.nullOutSpilledVariable($this$patch$iv);
                c01271.L$6 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01271.L$7 = SpillingKt.nullOutSpilledVariable($this$patch$iv);
                c01271.L$8 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01271.L$9$5f790d9c = kawaiiApiService;
                c01271.label = 1;
                objExecute = httpStatement.execute(c01273);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                KawaiiApiService kawaiiApiService2 = kawaiiApiService;
                HttpResponse $this$body$iv = (HttpResponse) objExecute;
                HttpClientCall call = $this$body$iv.getCall();
                KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(ApiUserDto.class);
                try {
                    kTypeTypeOf = Reflection.typeOf(ApiUserDto.class);
                    break;
                } catch (Throwable unused3) {
                    kTypeTypeOf = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass3, false, kTypeTypeOf);
                C01271 c01274 = c01271;
                c01274.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01271.L$1 = SpillingKt.nullOutSpilledVariable(appearance);
                c01271.L$2 = SpillingKt.nullOutSpilledVariable(selected);
                c01271.L$3 = SpillingKt.nullOutSpilledVariable($this$body$iv);
                c01271.L$4 = kawaiiApiService2;
                c01271.L$5 = null;
                c01271.L$6 = null;
                c01271.L$7 = null;
                c01271.L$8 = null;
                c01271.L$9$5f790d9c = null;
                c01271.label = 2;
                objBodyNullable = call.bodyNullable(typeInfo, c01274);
                if (objBodyNullable == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (objBodyNullable == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.darkdeveloper.kawaiianimes.data.remote.dto.ApiUserDto");
                }
                return toLegacy((ApiUserDto) objBodyNullable);
            case 1:
                kawaiiApiService = c01271.L$9$5f790d9c;
                selected = (ProfileAppearance) c01271.L$2;
                appearance = (ProfileAppearance) c01271.L$1;
                token = (String) c01271.L$0;
                ResultKt.throwOnFailure($result);
                objExecute = $result;
                KawaiiApiService kawaiiApiService3 = kawaiiApiService;
                HttpResponse $this$body$iv2 = (HttpResponse) objExecute;
                HttpClientCall call2 = $this$body$iv2.getCall();
                KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(ApiUserDto.class);
                kTypeTypeOf = Reflection.typeOf(ApiUserDto.class);
                TypeInfo typeInfo2 = new TypeInfo(orCreateKotlinClass4, false, kTypeTypeOf);
                C01271 c01275 = c01271;
                c01275.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01271.L$1 = SpillingKt.nullOutSpilledVariable(appearance);
                c01271.L$2 = SpillingKt.nullOutSpilledVariable(selected);
                c01271.L$3 = SpillingKt.nullOutSpilledVariable($this$body$iv2);
                c01271.L$4 = kawaiiApiService3;
                c01271.L$5 = null;
                c01271.L$6 = null;
                c01271.L$7 = null;
                c01271.L$8 = null;
                c01271.L$9$5f790d9c = null;
                c01271.label = 2;
                objBodyNullable = call2.bodyNullable(typeInfo2, c01275);
                if (objBodyNullable == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (objBodyNullable == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.darkdeveloper.kawaiianimes.data.remote.dto.ApiUserDto");
                }
                return toLegacy((ApiUserDto) objBodyNullable);
            case 2:
                ResultKt.throwOnFailure($result);
                objBodyNullable = $result;
                if (objBodyNullable == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.darkdeveloper.kawaiianimes.data.remote.dto.ApiUserDto");
                }
                return toLegacy((ApiUserDto) objBodyNullable);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x026a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object activatePremiumSession(String token, Continuation<? super ApiPremiumSessionDto> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objDecodeDocument;
        KawaiiApiService kawaiiApiService;
        Object objExecute;
        KType kTypeTypeOf;
        KType kTypeTypeOf2;
        if (continuation instanceof AnonymousClass1) {
            AnonymousClass1 anonymousClass2 = (AnonymousClass1) continuation;
            anonymousClass1 = anonymousClass2;
            if ((anonymousClass2.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                HttpClient $this$post$iv = this.client;
                kawaiiApiService = this;
                HttpMessageBuilder httpRequestBuilder = new HttpRequestBuilder();
                httpRequestBuilder.setMethod(HttpMethod.Post);
                HttpRequestKt.url(httpRequestBuilder, "https://apiv2.kawaiianimes.app/api/me/premium/session");
                UtilsKt.header(httpRequestBuilder, "Authorization", "Bearer " + token);
                HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
                JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                JsonElementBuildersKt.put(builder$iv, "confirm", Boxing.boxBoolean(true));
                Object body$iv = builder$iv.build();
                if (body$iv != null) {
                    httpRequestBuilder.setBody(body$iv);
                    KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(JsonObject.class);
                    try {
                        kTypeTypeOf = Reflection.typeOf(JsonObject.class);
                    } catch (Throwable unused) {
                        kTypeTypeOf = null;
                    }
                    httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass, false, kTypeTypeOf));
                    break;
                } else {
                    httpRequestBuilder.setBody(NullBody.INSTANCE);
                    KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(JsonObject.class);
                    try {
                        kTypeTypeOf2 = Reflection.typeOf(JsonObject.class);
                    } catch (Throwable unused2) {
                        kTypeTypeOf2 = null;
                    }
                    httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass2, false, kTypeTypeOf2));
                    break;
                }
                httpRequestBuilder.setMethod(HttpMethod.Post);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, $this$post$iv);
                AnonymousClass1 anonymousClass3 = anonymousClass1;
                anonymousClass3.L$0 = SpillingKt.nullOutSpilledVariable(token);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable($this$post$iv);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable("https://apiv2.kawaiianimes.app/api/me/premium/session");
                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable($this$post$iv);
                anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable($this$post$iv);
                anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                anonymousClass1.L$7$5f790d9c = kawaiiApiService;
                anonymousClass1.label = 1;
                objExecute = httpStatement.execute(anonymousClass3);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                KSerializer<ApiPremiumSessionDto> kSerializerSerializer = ApiPremiumSessionDto.INSTANCE.serializer();
                AnonymousClass1 anonymousClass4 = anonymousClass1;
                anonymousClass4.L$0 = SpillingKt.nullOutSpilledVariable(token);
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.L$5 = null;
                anonymousClass1.L$6 = null;
                anonymousClass1.L$7$5f790d9c = null;
                anonymousClass1.label = 2;
                objDecodeDocument = kawaiiApiService.decodeDocument((HttpResponse) objExecute, kSerializerSerializer, anonymousClass4);
                if (objDecodeDocument == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return ((ApiDocument) objDecodeDocument).getData();
            case 1:
                kawaiiApiService = anonymousClass1.L$7$5f790d9c;
                token = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objExecute = $result;
                KSerializer<ApiPremiumSessionDto> kSerializerSerializer2 = ApiPremiumSessionDto.INSTANCE.serializer();
                AnonymousClass1 anonymousClass5 = anonymousClass1;
                anonymousClass5.L$0 = SpillingKt.nullOutSpilledVariable(token);
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.L$5 = null;
                anonymousClass1.L$6 = null;
                anonymousClass1.L$7$5f790d9c = null;
                anonymousClass1.label = 2;
                objDecodeDocument = kawaiiApiService.decodeDocument((HttpResponse) objExecute, kSerializerSerializer2, anonymousClass5);
                if (objDecodeDocument == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return ((ApiDocument) objDecodeDocument).getData();
            case 2:
                ResultKt.throwOnFailure($result);
                objDecodeDocument = $result;
                return ((ApiDocument) objDecodeDocument).getData();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:62:0x0410  */
    /* JADX WARN: Code duplicated, block: B:64:0x041a  */
    /* JADX WARN: Code duplicated, block: B:68:0x042b  */
    /* JADX WARN: Code duplicated, block: B:70:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:78:0x076e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    /* JADX WARN: Code duplicated, block: B:83:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:85:0x07e3  */
    /* JADX WARN: Code duplicated, block: B:88:0x07f2  */
    /* JADX WARN: Code duplicated, block: B:90:0x0859  */
    /* JADX WARN: Code duplicated, block: B:94:0x08a3 A[RETURN] */
    public final Object updateProfile(String token, String name, String email, String currentPassword, String password, String avatar, Continuation<? super UserDto> continuation) {
        C01281 c01281;
        Object objBodyNullable;
        KawaiiApiService kawaiiApiService;
        byte[] bytes;
        UserDto user;
        Object objExecute;
        Object objBodyNullable2;
        KawaiiApiService kawaiiApiService2;
        Object objExecute2;
        UserDto legacy;
        KType kTypeTypeOf;
        UserDto userDto;
        Object userData;
        KType kTypeTypeOf2;
        KType kTypeMutableCollectionType;
        if (continuation instanceof C01281) {
            C01281 c01282 = (C01281) continuation;
            c01281 = c01282;
            if ((c01282.label & Integer.MIN_VALUE) != 0) {
                c01281.label -= Integer.MIN_VALUE;
            } else {
                c01281 = new C01281(continuation);
            }
        } else {
            c01281 = new C01281(continuation);
        }
        Object $result = c01281.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01281.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (name != null || email != null || password != null) {
                    HttpClient $this$patch$iv = this.client;
                    kawaiiApiService2 = this;
                    HttpMessageBuilder httpRequestBuilder = new HttpRequestBuilder();
                    httpRequestBuilder.setMethod(HttpMethod.Patch);
                    HttpRequestKt.url(httpRequestBuilder, "https://apiv2.kawaiianimes.app/api/me/profile");
                    UtilsKt.header(httpRequestBuilder, "Authorization", "Bearer " + token);
                    HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
                    Map body = new LinkedHashMap();
                    if (name != null) {
                        body.put("name", name);
                        Unit unit = Unit.INSTANCE;
                    }
                    if (email != null) {
                        body.put("email", email);
                        Unit unit2 = Unit.INSTANCE;
                    }
                    if (password != null) {
                        String str = currentPassword;
                        if (!(!(str == null || StringsKt.isBlank(str)))) {
                            throw new IllegalArgumentException("Current password is required".toString());
                        }
                        body.put("password", password);
                        body.put("password_confirmation", password);
                        body.put("current_password", currentPassword);
                        Unit unit3 = Unit.INSTANCE;
                    }
                    httpRequestBuilder.setBody(body);
                    KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Map.class);
                    boolean zIsMutableMap = TypeIntrinsics.isMutableMap((Object) null);
                    try {
                        kTypeMutableCollectionType = Reflection.mutableCollectionType(Reflection.typeOf(Map.class, KTypeProjection.invariant(Reflection.typeOf(String.class)), KTypeProjection.invariant(Reflection.typeOf(String.class))));
                    } catch (Throwable unused) {
                        kTypeMutableCollectionType = null;
                    }
                    httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass, zIsMutableMap, kTypeMutableCollectionType));
                    httpRequestBuilder.setMethod(HttpMethod.Patch);
                    HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, $this$patch$iv);
                    C01281 c01283 = c01281;
                    c01283.L$0 = token;
                    c01281.L$1 = SpillingKt.nullOutSpilledVariable(name);
                    c01281.L$2 = SpillingKt.nullOutSpilledVariable(email);
                    c01281.L$3 = SpillingKt.nullOutSpilledVariable(currentPassword);
                    c01281.L$4 = SpillingKt.nullOutSpilledVariable(password);
                    c01281.L$5 = avatar;
                    c01281.L$6 = SpillingKt.nullOutSpilledVariable($this$patch$iv);
                    c01281.L$7 = SpillingKt.nullOutSpilledVariable("https://apiv2.kawaiianimes.app/api/me/profile");
                    c01281.L$8 = SpillingKt.nullOutSpilledVariable($this$patch$iv);
                    c01281.L$9 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                    c01281.L$10 = SpillingKt.nullOutSpilledVariable($this$patch$iv);
                    c01281.L$11 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                    c01281.L$12 = kawaiiApiService2;
                    c01281.label = 1;
                    objExecute2 = httpStatement.execute(c01283);
                    if (objExecute2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    KawaiiApiService kawaiiApiService3 = kawaiiApiService2;
                    HttpResponse $this$body$iv = (HttpResponse) objExecute2;
                    HttpClientCall call = $this$body$iv.getCall();
                    KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(ApiUserDto.class);
                    try {
                        kTypeTypeOf = Reflection.typeOf(ApiUserDto.class);
                    } catch (Throwable unused2) {
                        kTypeTypeOf = null;
                    }
                    TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, false, kTypeTypeOf);
                    C01281 c01284 = c01281;
                    c01284.L$0 = token;
                    c01281.L$1 = SpillingKt.nullOutSpilledVariable(name);
                    c01281.L$2 = SpillingKt.nullOutSpilledVariable(email);
                    c01281.L$3 = SpillingKt.nullOutSpilledVariable(currentPassword);
                    c01281.L$4 = SpillingKt.nullOutSpilledVariable(password);
                    c01281.L$5 = avatar;
                    c01281.L$6 = SpillingKt.nullOutSpilledVariable($this$body$iv);
                    c01281.L$7 = kawaiiApiService3;
                    c01281.L$8 = null;
                    c01281.L$9 = null;
                    c01281.L$10 = null;
                    c01281.L$11 = null;
                    c01281.L$12 = null;
                    c01281.label = 2;
                    objBodyNullable2 = call.bodyNullable(typeInfo, c01284);
                    if (objBodyNullable2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (objBodyNullable2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.darkdeveloper.kawaiianimes.data.remote.dto.ApiUserDto");
                    }
                    legacy = toLegacy((ApiUserDto) objBodyNullable2);
                    break;
                } else {
                    legacy = null;
                }
                user = legacy;
                if (avatar != null) {
                    bytes = Base64.decode$default(Base64.Default, StringsKt.substringAfter$default(avatar, "base64,", (String) null, 2, (Object) null), 0, 0, 6, (Object) null);
                    HttpClient $this$submitFormWithBinaryData$iv = this.client;
                    FormBuilder $this$updateProfile_u24lambda_u241 = new FormBuilder();
                    Headers.Companion companion = Headers.Companion;
                    HeadersBuilder $this$updateProfile_u24lambda_u241_u240 = new HeadersBuilder(0, 1, (DefaultConstructorMarker) null);
                    $this$updateProfile_u24lambda_u241_u240.append("Content-Type", "image/webp");
                    $this$updateProfile_u24lambda_u241_u240.append("Content-Disposition", "filename=avatar.webp");
                    Unit unit4 = Unit.INSTANCE;
                    $this$updateProfile_u24lambda_u241.append("avatar", bytes, $this$updateProfile_u24lambda_u241_u240.build());
                    FormPart[] formPartArr = (FormPart[]) $this$updateProfile_u24lambda_u241.build().toArray(new FormPart[0]);
                    List formData$iv = FormDslKt.formData((FormPart[]) Arrays.copyOf(formPartArr, formPartArr.length));
                    kawaiiApiService = this;
                    HttpMessageBuilder httpRequestBuilder2 = new HttpRequestBuilder();
                    httpRequestBuilder2.setMethod(HttpMethod.Post);
                    Object body$iv$iv$iv = new MultiPartFormDataContent(formData$iv, (String) null, (ContentType) null, 6, (DefaultConstructorMarker) null);
                    httpRequestBuilder2.setBody(body$iv$iv$iv);
                    httpRequestBuilder2.setBodyType((TypeInfo) null);
                    HttpRequestKt.url(httpRequestBuilder2, "https://apiv2.kawaiianimes.app/api/me/avatar");
                    UtilsKt.header(httpRequestBuilder2, "Authorization", "Bearer " + token);
                    HttpStatement httpStatement2 = new HttpStatement(httpRequestBuilder2, $this$submitFormWithBinaryData$iv);
                    C01281 c01285 = c01281;
                    c01285.L$0 = token;
                    c01281.L$1 = SpillingKt.nullOutSpilledVariable(name);
                    c01281.L$2 = SpillingKt.nullOutSpilledVariable(email);
                    c01281.L$3 = SpillingKt.nullOutSpilledVariable(currentPassword);
                    c01281.L$4 = SpillingKt.nullOutSpilledVariable(password);
                    c01281.L$5 = SpillingKt.nullOutSpilledVariable(avatar);
                    c01281.L$6 = SpillingKt.nullOutSpilledVariable(user);
                    c01281.L$7 = SpillingKt.nullOutSpilledVariable(bytes);
                    c01281.L$8 = SpillingKt.nullOutSpilledVariable($this$submitFormWithBinaryData$iv);
                    c01281.L$9 = SpillingKt.nullOutSpilledVariable("https://apiv2.kawaiianimes.app/api/me/avatar");
                    c01281.L$10 = SpillingKt.nullOutSpilledVariable(formData$iv);
                    c01281.L$11 = SpillingKt.nullOutSpilledVariable($this$submitFormWithBinaryData$iv);
                    c01281.L$12 = SpillingKt.nullOutSpilledVariable(formData$iv);
                    c01281.L$13 = SpillingKt.nullOutSpilledVariable($this$submitFormWithBinaryData$iv);
                    c01281.L$14 = SpillingKt.nullOutSpilledVariable($this$submitFormWithBinaryData$iv);
                    c01281.L$15 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder2);
                    c01281.L$16$5f790d9c = kawaiiApiService;
                    c01281.label = 3;
                    objExecute = httpStatement2.execute(c01285);
                    if (objExecute == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    KawaiiApiService kawaiiApiService4 = kawaiiApiService;
                    HttpResponse $this$body$iv2 = (HttpResponse) objExecute;
                    HttpClientCall call2 = $this$body$iv2.getCall();
                    KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(ApiUserDto.class);
                    try {
                        kTypeTypeOf2 = Reflection.typeOf(ApiUserDto.class);
                    } catch (Throwable unused3) {
                        kTypeTypeOf2 = null;
                    }
                    TypeInfo typeInfo2 = new TypeInfo(orCreateKotlinClass3, false, kTypeTypeOf2);
                    C01281 c01286 = c01281;
                    c01286.L$0 = token;
                    c01281.L$1 = SpillingKt.nullOutSpilledVariable(name);
                    c01281.L$2 = SpillingKt.nullOutSpilledVariable(email);
                    c01281.L$3 = SpillingKt.nullOutSpilledVariable(currentPassword);
                    c01281.L$4 = SpillingKt.nullOutSpilledVariable(password);
                    c01281.L$5 = SpillingKt.nullOutSpilledVariable(avatar);
                    c01281.L$6 = SpillingKt.nullOutSpilledVariable(user);
                    c01281.L$7 = SpillingKt.nullOutSpilledVariable(bytes);
                    c01281.L$8 = SpillingKt.nullOutSpilledVariable($this$body$iv2);
                    c01281.L$9 = kawaiiApiService4;
                    c01281.L$10 = null;
                    c01281.L$11 = null;
                    c01281.L$12 = null;
                    c01281.L$13 = null;
                    c01281.L$14 = null;
                    c01281.L$15 = null;
                    c01281.L$16$5f790d9c = null;
                    c01281.label = 4;
                    objBodyNullable = call2.bodyNullable(typeInfo2, c01286);
                    if (objBodyNullable == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (objBodyNullable == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.darkdeveloper.kawaiianimes.data.remote.dto.ApiUserDto");
                    }
                    user = toLegacy((ApiUserDto) objBodyNullable);
                    break;
                }
                userDto = user;
                if (userDto != null) {
                    return userDto;
                }
                C01281 c01287 = c01281;
                c01287.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01281.L$1 = SpillingKt.nullOutSpilledVariable(name);
                c01281.L$2 = SpillingKt.nullOutSpilledVariable(email);
                c01281.L$3 = SpillingKt.nullOutSpilledVariable(currentPassword);
                c01281.L$4 = SpillingKt.nullOutSpilledVariable(password);
                c01281.L$5 = SpillingKt.nullOutSpilledVariable(avatar);
                c01281.L$6 = SpillingKt.nullOutSpilledVariable(user);
                c01281.L$7 = null;
                c01281.L$8 = null;
                c01281.L$9 = null;
                c01281.label = 5;
                userData = getUserData(token, c01287);
                if (userData == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return userData;
            case 1:
                kawaiiApiService2 = (KawaiiApiService) c01281.L$12;
                avatar = (String) c01281.L$5;
                password = (String) c01281.L$4;
                currentPassword = (String) c01281.L$3;
                email = (String) c01281.L$2;
                name = (String) c01281.L$1;
                token = (String) c01281.L$0;
                ResultKt.throwOnFailure($result);
                objExecute2 = $result;
                KawaiiApiService kawaiiApiService5 = kawaiiApiService2;
                HttpResponse $this$body$iv3 = (HttpResponse) objExecute2;
                HttpClientCall call3 = $this$body$iv3.getCall();
                KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(ApiUserDto.class);
                kTypeTypeOf = Reflection.typeOf(ApiUserDto.class);
                TypeInfo typeInfo3 = new TypeInfo(orCreateKotlinClass4, false, kTypeTypeOf);
                C01281 c01288 = c01281;
                c01288.L$0 = token;
                c01281.L$1 = SpillingKt.nullOutSpilledVariable(name);
                c01281.L$2 = SpillingKt.nullOutSpilledVariable(email);
                c01281.L$3 = SpillingKt.nullOutSpilledVariable(currentPassword);
                c01281.L$4 = SpillingKt.nullOutSpilledVariable(password);
                c01281.L$5 = avatar;
                c01281.L$6 = SpillingKt.nullOutSpilledVariable($this$body$iv3);
                c01281.L$7 = kawaiiApiService5;
                c01281.L$8 = null;
                c01281.L$9 = null;
                c01281.L$10 = null;
                c01281.L$11 = null;
                c01281.L$12 = null;
                c01281.label = 2;
                objBodyNullable2 = call3.bodyNullable(typeInfo3, c01288);
                if (objBodyNullable2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (objBodyNullable2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.darkdeveloper.kawaiianimes.data.remote.dto.ApiUserDto");
                }
                legacy = toLegacy((ApiUserDto) objBodyNullable2);
                user = legacy;
                if (avatar != null) {
                    bytes = Base64.decode$default(Base64.Default, StringsKt.substringAfter$default(avatar, "base64,", (String) null, 2, (Object) null), 0, 0, 6, (Object) null);
                    HttpClient $this$submitFormWithBinaryData$iv2 = this.client;
                    FormBuilder $this$updateProfile_u24lambda_u242 = new FormBuilder();
                    Headers.Companion companion2 = Headers.Companion;
                    HeadersBuilder $this$updateProfile_u24lambda_u241_u241 = new HeadersBuilder(0, 1, (DefaultConstructorMarker) null);
                    $this$updateProfile_u24lambda_u241_u241.append("Content-Type", "image/webp");
                    $this$updateProfile_u24lambda_u241_u241.append("Content-Disposition", "filename=avatar.webp");
                    Unit unit5 = Unit.INSTANCE;
                    $this$updateProfile_u24lambda_u242.append("avatar", bytes, $this$updateProfile_u24lambda_u241_u241.build());
                    FormPart[] formPartArr2 = (FormPart[]) $this$updateProfile_u24lambda_u242.build().toArray(new FormPart[0]);
                    List formData$iv2 = FormDslKt.formData((FormPart[]) Arrays.copyOf(formPartArr2, formPartArr2.length));
                    kawaiiApiService = this;
                    HttpMessageBuilder httpRequestBuilder3 = new HttpRequestBuilder();
                    httpRequestBuilder3.setMethod(HttpMethod.Post);
                    Object body$iv$iv$iv2 = new MultiPartFormDataContent(formData$iv2, (String) null, (ContentType) null, 6, (DefaultConstructorMarker) null);
                    httpRequestBuilder3.setBody(body$iv$iv$iv2);
                    httpRequestBuilder3.setBodyType((TypeInfo) null);
                    HttpRequestKt.url(httpRequestBuilder3, "https://apiv2.kawaiianimes.app/api/me/avatar");
                    UtilsKt.header(httpRequestBuilder3, "Authorization", "Bearer " + token);
                    HttpStatement httpStatement3 = new HttpStatement(httpRequestBuilder3, $this$submitFormWithBinaryData$iv2);
                    C01281 c01289 = c01281;
                    c01289.L$0 = token;
                    c01281.L$1 = SpillingKt.nullOutSpilledVariable(name);
                    c01281.L$2 = SpillingKt.nullOutSpilledVariable(email);
                    c01281.L$3 = SpillingKt.nullOutSpilledVariable(currentPassword);
                    c01281.L$4 = SpillingKt.nullOutSpilledVariable(password);
                    c01281.L$5 = SpillingKt.nullOutSpilledVariable(avatar);
                    c01281.L$6 = SpillingKt.nullOutSpilledVariable(user);
                    c01281.L$7 = SpillingKt.nullOutSpilledVariable(bytes);
                    c01281.L$8 = SpillingKt.nullOutSpilledVariable($this$submitFormWithBinaryData$iv2);
                    c01281.L$9 = SpillingKt.nullOutSpilledVariable("https://apiv2.kawaiianimes.app/api/me/avatar");
                    c01281.L$10 = SpillingKt.nullOutSpilledVariable(formData$iv2);
                    c01281.L$11 = SpillingKt.nullOutSpilledVariable($this$submitFormWithBinaryData$iv2);
                    c01281.L$12 = SpillingKt.nullOutSpilledVariable(formData$iv2);
                    c01281.L$13 = SpillingKt.nullOutSpilledVariable($this$submitFormWithBinaryData$iv2);
                    c01281.L$14 = SpillingKt.nullOutSpilledVariable($this$submitFormWithBinaryData$iv2);
                    c01281.L$15 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder3);
                    c01281.L$16$5f790d9c = kawaiiApiService;
                    c01281.label = 3;
                    objExecute = httpStatement3.execute(c01289);
                    if (objExecute == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    KawaiiApiService kawaiiApiService6 = kawaiiApiService;
                    HttpResponse $this$body$iv4 = (HttpResponse) objExecute;
                    HttpClientCall call4 = $this$body$iv4.getCall();
                    KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(ApiUserDto.class);
                    kTypeTypeOf2 = Reflection.typeOf(ApiUserDto.class);
                    TypeInfo typeInfo4 = new TypeInfo(orCreateKotlinClass5, false, kTypeTypeOf2);
                    C01281 c012810 = c01281;
                    c012810.L$0 = token;
                    c01281.L$1 = SpillingKt.nullOutSpilledVariable(name);
                    c01281.L$2 = SpillingKt.nullOutSpilledVariable(email);
                    c01281.L$3 = SpillingKt.nullOutSpilledVariable(currentPassword);
                    c01281.L$4 = SpillingKt.nullOutSpilledVariable(password);
                    c01281.L$5 = SpillingKt.nullOutSpilledVariable(avatar);
                    c01281.L$6 = SpillingKt.nullOutSpilledVariable(user);
                    c01281.L$7 = SpillingKt.nullOutSpilledVariable(bytes);
                    c01281.L$8 = SpillingKt.nullOutSpilledVariable($this$body$iv4);
                    c01281.L$9 = kawaiiApiService6;
                    c01281.L$10 = null;
                    c01281.L$11 = null;
                    c01281.L$12 = null;
                    c01281.L$13 = null;
                    c01281.L$14 = null;
                    c01281.L$15 = null;
                    c01281.L$16$5f790d9c = null;
                    c01281.label = 4;
                    objBodyNullable = call4.bodyNullable(typeInfo4, c012810);
                    if (objBodyNullable == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (objBodyNullable == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.darkdeveloper.kawaiianimes.data.remote.dto.ApiUserDto");
                    }
                    user = toLegacy((ApiUserDto) objBodyNullable);
                }
                userDto = user;
                if (userDto != null) {
                    return userDto;
                }
                C01281 c012811 = c01281;
                c012811.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01281.L$1 = SpillingKt.nullOutSpilledVariable(name);
                c01281.L$2 = SpillingKt.nullOutSpilledVariable(email);
                c01281.L$3 = SpillingKt.nullOutSpilledVariable(currentPassword);
                c01281.L$4 = SpillingKt.nullOutSpilledVariable(password);
                c01281.L$5 = SpillingKt.nullOutSpilledVariable(avatar);
                c01281.L$6 = SpillingKt.nullOutSpilledVariable(user);
                c01281.L$7 = null;
                c01281.L$8 = null;
                c01281.L$9 = null;
                c01281.label = 5;
                userData = getUserData(token, c012811);
                if (userData == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return userData;
            case 2:
                avatar = (String) c01281.L$5;
                password = (String) c01281.L$4;
                currentPassword = (String) c01281.L$3;
                email = (String) c01281.L$2;
                name = (String) c01281.L$1;
                token = (String) c01281.L$0;
                ResultKt.throwOnFailure($result);
                objBodyNullable2 = $result;
                if (objBodyNullable2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.darkdeveloper.kawaiianimes.data.remote.dto.ApiUserDto");
                }
                legacy = toLegacy((ApiUserDto) objBodyNullable2);
                user = legacy;
                if (avatar != null) {
                    bytes = Base64.decode$default(Base64.Default, StringsKt.substringAfter$default(avatar, "base64,", (String) null, 2, (Object) null), 0, 0, 6, (Object) null);
                    HttpClient $this$submitFormWithBinaryData$iv3 = this.client;
                    FormBuilder $this$updateProfile_u24lambda_u243 = new FormBuilder();
                    Headers.Companion companion3 = Headers.Companion;
                    HeadersBuilder $this$updateProfile_u24lambda_u241_u242 = new HeadersBuilder(0, 1, (DefaultConstructorMarker) null);
                    $this$updateProfile_u24lambda_u241_u242.append("Content-Type", "image/webp");
                    $this$updateProfile_u24lambda_u241_u242.append("Content-Disposition", "filename=avatar.webp");
                    Unit unit6 = Unit.INSTANCE;
                    $this$updateProfile_u24lambda_u243.append("avatar", bytes, $this$updateProfile_u24lambda_u241_u242.build());
                    FormPart[] formPartArr3 = (FormPart[]) $this$updateProfile_u24lambda_u243.build().toArray(new FormPart[0]);
                    List formData$iv3 = FormDslKt.formData((FormPart[]) Arrays.copyOf(formPartArr3, formPartArr3.length));
                    kawaiiApiService = this;
                    HttpMessageBuilder httpRequestBuilder4 = new HttpRequestBuilder();
                    httpRequestBuilder4.setMethod(HttpMethod.Post);
                    Object body$iv$iv$iv3 = new MultiPartFormDataContent(formData$iv3, (String) null, (ContentType) null, 6, (DefaultConstructorMarker) null);
                    httpRequestBuilder4.setBody(body$iv$iv$iv3);
                    httpRequestBuilder4.setBodyType((TypeInfo) null);
                    HttpRequestKt.url(httpRequestBuilder4, "https://apiv2.kawaiianimes.app/api/me/avatar");
                    UtilsKt.header(httpRequestBuilder4, "Authorization", "Bearer " + token);
                    HttpStatement httpStatement4 = new HttpStatement(httpRequestBuilder4, $this$submitFormWithBinaryData$iv3);
                    C01281 c012812 = c01281;
                    c012812.L$0 = token;
                    c01281.L$1 = SpillingKt.nullOutSpilledVariable(name);
                    c01281.L$2 = SpillingKt.nullOutSpilledVariable(email);
                    c01281.L$3 = SpillingKt.nullOutSpilledVariable(currentPassword);
                    c01281.L$4 = SpillingKt.nullOutSpilledVariable(password);
                    c01281.L$5 = SpillingKt.nullOutSpilledVariable(avatar);
                    c01281.L$6 = SpillingKt.nullOutSpilledVariable(user);
                    c01281.L$7 = SpillingKt.nullOutSpilledVariable(bytes);
                    c01281.L$8 = SpillingKt.nullOutSpilledVariable($this$submitFormWithBinaryData$iv3);
                    c01281.L$9 = SpillingKt.nullOutSpilledVariable("https://apiv2.kawaiianimes.app/api/me/avatar");
                    c01281.L$10 = SpillingKt.nullOutSpilledVariable(formData$iv3);
                    c01281.L$11 = SpillingKt.nullOutSpilledVariable($this$submitFormWithBinaryData$iv3);
                    c01281.L$12 = SpillingKt.nullOutSpilledVariable(formData$iv3);
                    c01281.L$13 = SpillingKt.nullOutSpilledVariable($this$submitFormWithBinaryData$iv3);
                    c01281.L$14 = SpillingKt.nullOutSpilledVariable($this$submitFormWithBinaryData$iv3);
                    c01281.L$15 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder4);
                    c01281.L$16$5f790d9c = kawaiiApiService;
                    c01281.label = 3;
                    objExecute = httpStatement4.execute(c012812);
                    if (objExecute == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    KawaiiApiService kawaiiApiService7 = kawaiiApiService;
                    HttpResponse $this$body$iv5 = (HttpResponse) objExecute;
                    HttpClientCall call5 = $this$body$iv5.getCall();
                    KClass orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(ApiUserDto.class);
                    kTypeTypeOf2 = Reflection.typeOf(ApiUserDto.class);
                    TypeInfo typeInfo5 = new TypeInfo(orCreateKotlinClass6, false, kTypeTypeOf2);
                    C01281 c012813 = c01281;
                    c012813.L$0 = token;
                    c01281.L$1 = SpillingKt.nullOutSpilledVariable(name);
                    c01281.L$2 = SpillingKt.nullOutSpilledVariable(email);
                    c01281.L$3 = SpillingKt.nullOutSpilledVariable(currentPassword);
                    c01281.L$4 = SpillingKt.nullOutSpilledVariable(password);
                    c01281.L$5 = SpillingKt.nullOutSpilledVariable(avatar);
                    c01281.L$6 = SpillingKt.nullOutSpilledVariable(user);
                    c01281.L$7 = SpillingKt.nullOutSpilledVariable(bytes);
                    c01281.L$8 = SpillingKt.nullOutSpilledVariable($this$body$iv5);
                    c01281.L$9 = kawaiiApiService7;
                    c01281.L$10 = null;
                    c01281.L$11 = null;
                    c01281.L$12 = null;
                    c01281.L$13 = null;
                    c01281.L$14 = null;
                    c01281.L$15 = null;
                    c01281.L$16$5f790d9c = null;
                    c01281.label = 4;
                    objBodyNullable = call5.bodyNullable(typeInfo5, c012813);
                    if (objBodyNullable == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (objBodyNullable == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.darkdeveloper.kawaiianimes.data.remote.dto.ApiUserDto");
                    }
                    user = toLegacy((ApiUserDto) objBodyNullable);
                }
                userDto = user;
                if (userDto != null) {
                    return userDto;
                }
                C01281 c012814 = c01281;
                c012814.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01281.L$1 = SpillingKt.nullOutSpilledVariable(name);
                c01281.L$2 = SpillingKt.nullOutSpilledVariable(email);
                c01281.L$3 = SpillingKt.nullOutSpilledVariable(currentPassword);
                c01281.L$4 = SpillingKt.nullOutSpilledVariable(password);
                c01281.L$5 = SpillingKt.nullOutSpilledVariable(avatar);
                c01281.L$6 = SpillingKt.nullOutSpilledVariable(user);
                c01281.L$7 = null;
                c01281.L$8 = null;
                c01281.L$9 = null;
                c01281.label = 5;
                userData = getUserData(token, c012814);
                if (userData == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return userData;
            case 3:
                kawaiiApiService = c01281.L$16$5f790d9c;
                bytes = (byte[]) c01281.L$7;
                user = (UserDto) c01281.L$6;
                avatar = (String) c01281.L$5;
                password = (String) c01281.L$4;
                currentPassword = (String) c01281.L$3;
                email = (String) c01281.L$2;
                name = (String) c01281.L$1;
                token = (String) c01281.L$0;
                ResultKt.throwOnFailure($result);
                objExecute = $result;
                KawaiiApiService kawaiiApiService8 = kawaiiApiService;
                HttpResponse $this$body$iv6 = (HttpResponse) objExecute;
                HttpClientCall call6 = $this$body$iv6.getCall();
                KClass orCreateKotlinClass7 = Reflection.getOrCreateKotlinClass(ApiUserDto.class);
                kTypeTypeOf2 = Reflection.typeOf(ApiUserDto.class);
                TypeInfo typeInfo6 = new TypeInfo(orCreateKotlinClass7, false, kTypeTypeOf2);
                C01281 c012815 = c01281;
                c012815.L$0 = token;
                c01281.L$1 = SpillingKt.nullOutSpilledVariable(name);
                c01281.L$2 = SpillingKt.nullOutSpilledVariable(email);
                c01281.L$3 = SpillingKt.nullOutSpilledVariable(currentPassword);
                c01281.L$4 = SpillingKt.nullOutSpilledVariable(password);
                c01281.L$5 = SpillingKt.nullOutSpilledVariable(avatar);
                c01281.L$6 = SpillingKt.nullOutSpilledVariable(user);
                c01281.L$7 = SpillingKt.nullOutSpilledVariable(bytes);
                c01281.L$8 = SpillingKt.nullOutSpilledVariable($this$body$iv6);
                c01281.L$9 = kawaiiApiService8;
                c01281.L$10 = null;
                c01281.L$11 = null;
                c01281.L$12 = null;
                c01281.L$13 = null;
                c01281.L$14 = null;
                c01281.L$15 = null;
                c01281.L$16$5f790d9c = null;
                c01281.label = 4;
                objBodyNullable = call6.bodyNullable(typeInfo6, c012815);
                if (objBodyNullable == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (objBodyNullable == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.darkdeveloper.kawaiianimes.data.remote.dto.ApiUserDto");
                }
                user = toLegacy((ApiUserDto) objBodyNullable);
                userDto = user;
                if (userDto != null) {
                    return userDto;
                }
                C01281 c012816 = c01281;
                c012816.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01281.L$1 = SpillingKt.nullOutSpilledVariable(name);
                c01281.L$2 = SpillingKt.nullOutSpilledVariable(email);
                c01281.L$3 = SpillingKt.nullOutSpilledVariable(currentPassword);
                c01281.L$4 = SpillingKt.nullOutSpilledVariable(password);
                c01281.L$5 = SpillingKt.nullOutSpilledVariable(avatar);
                c01281.L$6 = SpillingKt.nullOutSpilledVariable(user);
                c01281.L$7 = null;
                c01281.L$8 = null;
                c01281.L$9 = null;
                c01281.label = 5;
                userData = getUserData(token, c012816);
                if (userData == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return userData;
            case 4:
                avatar = (String) c01281.L$5;
                password = (String) c01281.L$4;
                currentPassword = (String) c01281.L$3;
                email = (String) c01281.L$2;
                name = (String) c01281.L$1;
                token = (String) c01281.L$0;
                ResultKt.throwOnFailure($result);
                objBodyNullable = $result;
                if (objBodyNullable == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.darkdeveloper.kawaiianimes.data.remote.dto.ApiUserDto");
                }
                user = toLegacy((ApiUserDto) objBodyNullable);
                userDto = user;
                if (userDto != null) {
                    return userDto;
                }
                C01281 c012817 = c01281;
                c012817.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01281.L$1 = SpillingKt.nullOutSpilledVariable(name);
                c01281.L$2 = SpillingKt.nullOutSpilledVariable(email);
                c01281.L$3 = SpillingKt.nullOutSpilledVariable(currentPassword);
                c01281.L$4 = SpillingKt.nullOutSpilledVariable(password);
                c01281.L$5 = SpillingKt.nullOutSpilledVariable(avatar);
                c01281.L$6 = SpillingKt.nullOutSpilledVariable(user);
                c01281.L$7 = null;
                c01281.L$8 = null;
                c01281.L$9 = null;
                c01281.label = 5;
                userData = getUserData(token, c012817);
                if (userData == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return userData;
            case 5:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private static /* synthetic */ Object updateProfile$default$7b8e3f32(KawaiiApiService kawaiiApiService, String str, String str2, String str3, String str4, String str5, String str6, Continuation continuation, int i) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            str5 = null;
        }
        if ((i & 32) != 0) {
            str6 = null;
        }
        return kawaiiApiService.updateProfile(str, str2, str3, str4, str5, str6, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:23:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:25:0x0225  */
    /* JADX WARN: Code duplicated, block: B:26:0x0242  */
    /* JADX WARN: Code duplicated, block: B:31:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:33:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:34:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:37:0x02df  */
    /* JADX WARN: Code duplicated, block: B:38:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:41:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:42:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:51:0x0377  */
    /* JADX WARN: Code duplicated, block: B:58:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:60:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:61:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:74:0x032a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x029f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /* JADX WARN: Code duplicated, block: B:80:0x0391 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x036d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0414 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x03ce A[SYNTHETIC] */
    public final Object getAllLists(String token, Continuation<? super UserDataDto> continuation) {
        C01101 c01101;
        Object objDecodeDocument;
        Object objExecute;
        Map destination$iv$iv;
        Collection destination$iv$iv2;
        Collection destination$iv$iv3;
        Iterator it;
        Collection destination$iv$iv4;
        Integer intOrNull;
        ProgressDeletionDto progressDeletionDto;
        Integer intOrNull2;
        Integer intOrNull3;
        WatchProgressDto watchProgressDto;
        int episodeId;
        Integer intOrNull4;
        int animeId;
        Integer intOrNull5;
        String list;
        Object value$iv$iv$iv;
        Object obj;
        if (continuation instanceof C01101) {
            C01101 c01102 = (C01101) continuation;
            c01101 = c01102;
            if ((c01102.label & Integer.MIN_VALUE) != 0) {
                c01101.label -= Integer.MIN_VALUE;
            } else {
                c01101 = new C01101(continuation);
            }
        } else {
            c01101 = new C01101(continuation);
        }
        Object $result = c01101.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01101.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                HttpClient $this$get$iv = this.client;
                HttpMessageBuilder httpRequestBuilder = new HttpRequestBuilder();
                HttpRequestKt.url(httpRequestBuilder, "https://apiv2.kawaiianimes.app/api/me/library");
                UtilsKt.header(httpRequestBuilder, "Authorization", "Bearer " + token);
                httpRequestBuilder.setMethod(HttpMethod.Get);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, $this$get$iv);
                C01101 c01103 = c01101;
                c01103.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01101.L$1 = SpillingKt.nullOutSpilledVariable($this$get$iv);
                c01101.L$2 = SpillingKt.nullOutSpilledVariable("https://apiv2.kawaiianimes.app/api/me/library");
                c01101.L$3 = SpillingKt.nullOutSpilledVariable($this$get$iv);
                c01101.L$4 = SpillingKt.nullOutSpilledVariable($this$get$iv);
                c01101.L$5 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01101.L$6 = SpillingKt.nullOutSpilledVariable($this$get$iv);
                c01101.L$7 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01101.label = 1;
                objExecute = httpStatement.execute(c01103);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                HttpResponse response = (HttpResponse) objExecute;
                KSerializer<ApiLibrarySnapshotDto> kSerializerSerializer = ApiLibrarySnapshotDto.INSTANCE.serializer();
                C01101 c01104 = c01101;
                c01104.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01101.L$1 = SpillingKt.nullOutSpilledVariable(response);
                c01101.L$2 = null;
                c01101.L$3 = null;
                c01101.L$4 = null;
                c01101.L$5 = null;
                c01101.L$6 = null;
                c01101.L$7 = null;
                c01101.label = 2;
                objDecodeDocument = decodeDocument(response, kSerializerSerializer, c01104);
                if (objDecodeDocument == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ApiLibrarySnapshotDto snapshot = (ApiLibrarySnapshotDto) ((ApiDocument) objDecodeDocument).getData();
                Iterable $this$groupByTo$iv$iv = snapshot.getLists();
                destination$iv$iv = new LinkedHashMap();
                for (Object element$iv$iv : $this$groupByTo$iv$iv) {
                    list = ((ApiLibraryListItemDto) element$iv$iv).getList();
                    value$iv$iv$iv = destination$iv$iv.get(list);
                    if (value$iv$iv$iv == null) {
                        ArrayList arrayList = new ArrayList();
                        destination$iv$iv.put(list, arrayList);
                        obj = arrayList;
                    } else {
                        obj = value$iv$iv$iv;
                    }
                    ((List) obj).add(element$iv$iv);
                }
                String generation = snapshot.getGeneration();
                List<ListItemDto> allLists$items = getAllLists$items(destination$iv$iv, "favorites");
                List<ListItemDto> allLists$items2 = getAllLists$items(destination$iv$iv, "watching");
                List<ListItemDto> allLists$items3 = getAllLists$items(destination$iv$iv, "viewed");
                List<ListItemDto> allLists$items4 = getAllLists$items(destination$iv$iv, "watch_later");
                Iterable<ApiLibraryProgressDto> $this$mapNotNullTo$iv$iv = snapshot.getProgress();
                destination$iv$iv2 = new ArrayList();
                for (ApiLibraryProgressDto item : $this$mapNotNullTo$iv$iv) {
                    intOrNull3 = StringsKt.toIntOrNull(item.getEpisodeId());
                    if (intOrNull3 != null) {
                        episodeId = intOrNull3.intValue();
                        intOrNull4 = StringsKt.toIntOrNull(item.getAnimeId());
                        if (intOrNull4 != null) {
                            animeId = intOrNull4.intValue();
                            intOrNull5 = StringsKt.toIntOrNull(item.getEpisodeNumber());
                            if (intOrNull5 != null) {
                                int episodeNumber = intOrNull5.intValue();
                                watchProgressDto = new WatchProgressDto(episodeId, animeId, episodeNumber, item.getPositionMs(), item.getDurationMs(), item.getCompleted(), item.getUpdatedAt());
                            } else {
                                watchProgressDto = null;
                            }
                        } else {
                            watchProgressDto = null;
                        }
                    } else {
                        watchProgressDto = null;
                    }
                    if (watchProgressDto != null) {
                        destination$iv$iv2.add(watchProgressDto);
                    }
                }
                ArrayList arrayList2 = (List) destination$iv$iv2;
                String changesCursor = snapshot.getChangesCursor();
                Iterable $this$mapNotNullTo$iv$iv2 = snapshot.getProgressDeletedEpisodes();
                destination$iv$iv3 = new ArrayList();
                it = $this$mapNotNullTo$iv$iv2.iterator();
                while (it.hasNext()) {
                    intOrNull2 = StringsKt.toIntOrNull((String) it.next());
                    if (intOrNull2 != null) {
                        destination$iv$iv3.add(intOrNull2);
                    }
                }
                ArrayList arrayList3 = (List) destination$iv$iv3;
                Iterable<ApiProgressDeletionDto> $this$mapNotNullTo$iv$iv3 = snapshot.getProgressDeleted();
                destination$iv$iv4 = new ArrayList();
                for (ApiProgressDeletionDto it2 : $this$mapNotNullTo$iv$iv3) {
                    intOrNull = StringsKt.toIntOrNull(it2.getAnimeId());
                    if (intOrNull != null) {
                        int animeId2 = intOrNull.intValue();
                        progressDeletionDto = new ProgressDeletionDto(animeId2, it2.getDeletedAt());
                    } else {
                        progressDeletionDto = null;
                    }
                    if (progressDeletionDto != null) {
                        destination$iv$iv4.add(progressDeletionDto);
                    }
                }
                return new UserDataDto(allLists$items, allLists$items2, allLists$items3, allLists$items4, arrayList2, changesCursor, (List) destination$iv$iv4, generation, arrayList3);
            case 1:
                token = (String) c01101.L$0;
                ResultKt.throwOnFailure($result);
                objExecute = $result;
                HttpResponse response2 = (HttpResponse) objExecute;
                KSerializer<ApiLibrarySnapshotDto> kSerializerSerializer2 = ApiLibrarySnapshotDto.INSTANCE.serializer();
                C01101 c01105 = c01101;
                c01105.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01101.L$1 = SpillingKt.nullOutSpilledVariable(response2);
                c01101.L$2 = null;
                c01101.L$3 = null;
                c01101.L$4 = null;
                c01101.L$5 = null;
                c01101.L$6 = null;
                c01101.L$7 = null;
                c01101.label = 2;
                objDecodeDocument = decodeDocument(response2, kSerializerSerializer2, c01105);
                if (objDecodeDocument == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ApiLibrarySnapshotDto snapshot2 = (ApiLibrarySnapshotDto) ((ApiDocument) objDecodeDocument).getData();
                Iterable $this$groupByTo$iv$iv2 = snapshot2.getLists();
                destination$iv$iv = new LinkedHashMap();
                while (r0.hasNext()) {
                    list = ((ApiLibraryListItemDto) element$iv$iv).getList();
                    value$iv$iv$iv = destination$iv$iv.get(list);
                    if (value$iv$iv$iv == null) {
                        ArrayList arrayList4 = new ArrayList();
                        destination$iv$iv.put(list, arrayList4);
                        obj = arrayList4;
                    } else {
                        obj = value$iv$iv$iv;
                    }
                    ((List) obj).add(element$iv$iv);
                }
                String generation2 = snapshot2.getGeneration();
                List<ListItemDto> allLists$items5 = getAllLists$items(destination$iv$iv, "favorites");
                List<ListItemDto> allLists$items6 = getAllLists$items(destination$iv$iv, "watching");
                List<ListItemDto> allLists$items7 = getAllLists$items(destination$iv$iv, "viewed");
                List<ListItemDto> allLists$items8 = getAllLists$items(destination$iv$iv, "watch_later");
                Iterable<ApiLibraryProgressDto> $this$mapNotNullTo$iv$iv4 = snapshot2.getProgress();
                destination$iv$iv2 = new ArrayList();
                while (r0.hasNext()) {
                    intOrNull3 = StringsKt.toIntOrNull(item.getEpisodeId());
                    if (intOrNull3 != null) {
                        episodeId = intOrNull3.intValue();
                        intOrNull4 = StringsKt.toIntOrNull(item.getAnimeId());
                        if (intOrNull4 != null) {
                            animeId = intOrNull4.intValue();
                            intOrNull5 = StringsKt.toIntOrNull(item.getEpisodeNumber());
                            if (intOrNull5 != null) {
                                int episodeNumber2 = intOrNull5.intValue();
                                watchProgressDto = new WatchProgressDto(episodeId, animeId, episodeNumber2, item.getPositionMs(), item.getDurationMs(), item.getCompleted(), item.getUpdatedAt());
                            } else {
                                watchProgressDto = null;
                            }
                        } else {
                            watchProgressDto = null;
                        }
                    } else {
                        watchProgressDto = null;
                    }
                    if (watchProgressDto != null) {
                        destination$iv$iv2.add(watchProgressDto);
                    }
                }
                ArrayList arrayList5 = (List) destination$iv$iv2;
                String changesCursor2 = snapshot2.getChangesCursor();
                Iterable $this$mapNotNullTo$iv$iv5 = snapshot2.getProgressDeletedEpisodes();
                destination$iv$iv3 = new ArrayList();
                it = $this$mapNotNullTo$iv$iv5.iterator();
                while (it.hasNext()) {
                    intOrNull2 = StringsKt.toIntOrNull((String) it.next());
                    if (intOrNull2 != null) {
                        destination$iv$iv3.add(intOrNull2);
                    }
                }
                ArrayList arrayList6 = (List) destination$iv$iv3;
                Iterable<ApiProgressDeletionDto> $this$mapNotNullTo$iv$iv6 = snapshot2.getProgressDeleted();
                destination$iv$iv4 = new ArrayList();
                while (r0.hasNext()) {
                    intOrNull = StringsKt.toIntOrNull(it2.getAnimeId());
                    if (intOrNull != null) {
                        int animeId3 = intOrNull.intValue();
                        progressDeletionDto = new ProgressDeletionDto(animeId3, it2.getDeletedAt());
                    } else {
                        progressDeletionDto = null;
                    }
                    if (progressDeletionDto != null) {
                        destination$iv$iv4.add(progressDeletionDto);
                    }
                }
                return new UserDataDto(allLists$items5, allLists$items6, allLists$items7, allLists$items8, arrayList5, changesCursor2, (List) destination$iv$iv4, generation2, arrayList6);
            case 2:
                ResultKt.throwOnFailure($result);
                objDecodeDocument = $result;
                ApiLibrarySnapshotDto snapshot3 = (ApiLibrarySnapshotDto) ((ApiDocument) objDecodeDocument).getData();
                Iterable $this$groupByTo$iv$iv3 = snapshot3.getLists();
                destination$iv$iv = new LinkedHashMap();
                while (r0.hasNext()) {
                    list = ((ApiLibraryListItemDto) element$iv$iv).getList();
                    value$iv$iv$iv = destination$iv$iv.get(list);
                    if (value$iv$iv$iv == null) {
                        ArrayList arrayList7 = new ArrayList();
                        destination$iv$iv.put(list, arrayList7);
                        obj = arrayList7;
                    } else {
                        obj = value$iv$iv$iv;
                    }
                    ((List) obj).add(element$iv$iv);
                }
                String generation3 = snapshot3.getGeneration();
                List<ListItemDto> allLists$items9 = getAllLists$items(destination$iv$iv, "favorites");
                List<ListItemDto> allLists$items10 = getAllLists$items(destination$iv$iv, "watching");
                List<ListItemDto> allLists$items11 = getAllLists$items(destination$iv$iv, "viewed");
                List<ListItemDto> allLists$items12 = getAllLists$items(destination$iv$iv, "watch_later");
                Iterable<ApiLibraryProgressDto> $this$mapNotNullTo$iv$iv7 = snapshot3.getProgress();
                destination$iv$iv2 = new ArrayList();
                while (r0.hasNext()) {
                    intOrNull3 = StringsKt.toIntOrNull(item.getEpisodeId());
                    if (intOrNull3 != null) {
                        episodeId = intOrNull3.intValue();
                        intOrNull4 = StringsKt.toIntOrNull(item.getAnimeId());
                        if (intOrNull4 != null) {
                            animeId = intOrNull4.intValue();
                            intOrNull5 = StringsKt.toIntOrNull(item.getEpisodeNumber());
                            if (intOrNull5 != null) {
                                int episodeNumber3 = intOrNull5.intValue();
                                watchProgressDto = new WatchProgressDto(episodeId, animeId, episodeNumber3, item.getPositionMs(), item.getDurationMs(), item.getCompleted(), item.getUpdatedAt());
                            } else {
                                watchProgressDto = null;
                            }
                        } else {
                            watchProgressDto = null;
                        }
                    } else {
                        watchProgressDto = null;
                    }
                    if (watchProgressDto != null) {
                        destination$iv$iv2.add(watchProgressDto);
                    }
                }
                ArrayList arrayList8 = (List) destination$iv$iv2;
                String changesCursor3 = snapshot3.getChangesCursor();
                Iterable $this$mapNotNullTo$iv$iv8 = snapshot3.getProgressDeletedEpisodes();
                destination$iv$iv3 = new ArrayList();
                it = $this$mapNotNullTo$iv$iv8.iterator();
                while (it.hasNext()) {
                    intOrNull2 = StringsKt.toIntOrNull((String) it.next());
                    if (intOrNull2 != null) {
                        destination$iv$iv3.add(intOrNull2);
                    }
                }
                ArrayList arrayList9 = (List) destination$iv$iv3;
                Iterable<ApiProgressDeletionDto> $this$mapNotNullTo$iv$iv9 = snapshot3.getProgressDeleted();
                destination$iv$iv4 = new ArrayList();
                while (r0.hasNext()) {
                    intOrNull = StringsKt.toIntOrNull(it2.getAnimeId());
                    if (intOrNull != null) {
                        int animeId4 = intOrNull.intValue();
                        progressDeletionDto = new ProgressDeletionDto(animeId4, it2.getDeletedAt());
                    } else {
                        progressDeletionDto = null;
                    }
                    if (progressDeletionDto != null) {
                        destination$iv$iv4.add(progressDeletionDto);
                    }
                }
                return new UserDataDto(allLists$items9, allLists$items10, allLists$items11, allLists$items12, arrayList8, changesCursor3, (List) destination$iv$iv4, generation3, arrayList9);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private static final List<ListItemDto> getAllLists$items(Map<String, ? extends List<ApiLibraryListItemDto>> map, String name) {
        ListItemDto listItemDto;
        Iterable iterableEmptyList = (List) map.get(name);
        if (iterableEmptyList == null) {
            iterableEmptyList = CollectionsKt.emptyList();
        }
        Iterable<ApiLibraryListItemDto> $this$mapNotNullTo$iv$iv = iterableEmptyList;
        Collection destination$iv$iv = new ArrayList();
        for (ApiLibraryListItemDto item : $this$mapNotNullTo$iv$iv) {
            Integer intOrNull = StringsKt.toIntOrNull(item.getAnimeId());
            if (intOrNull != null) {
                int it = intOrNull.intValue();
                listItemDto = new ListItemDto(it, item.getUpdatedAt());
            } else {
                listItemDto = null;
            }
            if (listItemDto != null) {
                destination$iv$iv.add(listItemDto);
            }
        }
        return (List) destination$iv$iv;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0485  */
    /* JADX WARN: Code duplicated, block: B:146:0x058e  */
    /* JADX WARN: Code duplicated, block: B:148:0x0595  */
    /* JADX WARN: Code duplicated, block: B:150:0x059c  */
    /* JADX WARN: Code duplicated, block: B:152:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:153:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:156:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:158:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:160:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:162:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:163:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:166:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:168:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:170:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:171:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:181:0x02d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x02e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x02ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x02fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x03ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x03e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x037c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x0396 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x0353 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x0353 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x041e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x04c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:0x0499 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x044b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x04a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x043f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x04c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:0x0432 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x0503 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x04e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x04eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x04f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x04f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x0531 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x0538 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x053f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x0546 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x055f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x0566 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x020d  */
    /* JADX WARN: Code duplicated, block: B:210:0x056d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x0574 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x04d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x050f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x041e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:235:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0234  */
    /* JADX WARN: Code duplicated, block: B:27:0x023e  */
    /* JADX WARN: Code duplicated, block: B:30:0x028d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0307  */
    /* JADX WARN: Code duplicated, block: B:45:0x0313  */
    /* JADX WARN: Code duplicated, block: B:47:0x031a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0322  */
    /* JADX WARN: Code duplicated, block: B:52:0x033d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0341  */
    /* JADX WARN: Code duplicated, block: B:55:0x0345  */
    /* JADX WARN: Code duplicated, block: B:56:0x034a  */
    /* JADX WARN: Code duplicated, block: B:62:0x035b  */
    /* JADX WARN: Code duplicated, block: B:64:0x0367  */
    /* JADX WARN: Code duplicated, block: B:66:0x036e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0375  */
    /* JADX WARN: Code duplicated, block: B:71:0x0382  */
    /* JADX WARN: Code duplicated, block: B:77:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:78:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /* JADX WARN: Code duplicated, block: B:93:0x046a  */
    /* JADX WARN: Code duplicated, block: B:95:0x0476  */
    /* JADX WARN: Code duplicated, block: B:97:0x047d  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Object syncLists(String token, String cursor, Continuation<? super SyncListsDeltaDto> continuation) {
        C01261 c01261;
        Object objBodyNullable;
        Object objExecute;
        LinkedHashMap linkedHashMap;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Iterator<T> it;
        ApiAccountChangeAttributesDto attributes;
        ApiAccountChangeResourceDto resource;
        String type;
        JsonObject attributes2;
        Integer intOrNull;
        String recordedAt;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitive;
        Integer intOrNull2;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitive2;
        String content;
        Integer intOrNull3;
        int iIntValue;
        int i;
        ArrayList arrayList4;
        JsonElement jsonElement3;
        JsonPrimitive jsonPrimitive3;
        String content2;
        Integer intOrNull4;
        int iIntValue2;
        JsonElement jsonElement4;
        JsonPrimitive jsonPrimitive4;
        String content3;
        Integer intOrNull5;
        JsonElement jsonElement5;
        long jLongValue;
        JsonElement jsonElement6;
        long jLongValue2;
        JsonElement jsonElement7;
        boolean zBooleanValue;
        JsonPrimitive jsonPrimitive5;
        Boolean booleanOrNull;
        JsonPrimitive jsonPrimitive6;
        String content4;
        Long longOrNull;
        JsonPrimitive jsonPrimitive7;
        String content5;
        Long longOrNull2;
        Integer intOrNull6;
        JsonObject attributes3;
        String strSubstringBefore;
        boolean z;
        String content6;
        String str;
        Integer intOrNull7;
        int iIntValue3;
        int i2;
        Object obj;
        Object obj2;
        MutableDelta mutableDelta;
        JsonElement jsonElement8;
        JsonPrimitive jsonPrimitive8;
        String content7;
        Integer intOrNull8;
        JsonElement jsonElement9;
        JsonPrimitive jsonPrimitive9;
        KType kTypeTypeOf;
        if (continuation instanceof C01261) {
            C01261 c01262 = (C01261) continuation;
            c01261 = c01262;
            if ((c01262.label & Integer.MIN_VALUE) != 0) {
                c01261.label -= Integer.MIN_VALUE;
            } else {
                c01261 = new C01261(continuation);
            }
        } else {
            c01261 = new C01261(continuation);
        }
        Object $result = c01261.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01261.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                HttpClient $this$get$iv = this.client;
                HttpMessageBuilder httpRequestBuilder = new HttpRequestBuilder();
                HttpRequestKt.url(httpRequestBuilder, "https://apiv2.kawaiianimes.app/api/me/changes");
                UtilsKt.header(httpRequestBuilder, "Authorization", "Bearer " + token);
                UtilsKt.parameter(httpRequestBuilder, "page[cursor]", cursor);
                UtilsKt.parameter(httpRequestBuilder, "page[size]", Boxing.boxInt(500));
                httpRequestBuilder.setMethod(HttpMethod.Get);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, $this$get$iv);
                C01261 c01263 = c01261;
                c01263.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01261.L$1 = SpillingKt.nullOutSpilledVariable(cursor);
                c01261.L$2 = SpillingKt.nullOutSpilledVariable($this$get$iv);
                c01261.L$3 = SpillingKt.nullOutSpilledVariable("https://apiv2.kawaiianimes.app/api/me/changes");
                c01261.L$4 = SpillingKt.nullOutSpilledVariable($this$get$iv);
                c01261.L$5 = SpillingKt.nullOutSpilledVariable($this$get$iv);
                c01261.L$6 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01261.L$7 = SpillingKt.nullOutSpilledVariable($this$get$iv);
                c01261.L$8 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01261.label = 1;
                objExecute = httpStatement.execute(c01263);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                HttpResponse $this$body$iv = (HttpResponse) objExecute;
                HttpClientCall call = $this$body$iv.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ApiAccountChangesDto.class);
                try {
                    kTypeTypeOf = Reflection.typeOf(ApiAccountChangesDto.class);
                    break;
                } catch (Throwable unused) {
                    kTypeTypeOf = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, false, kTypeTypeOf);
                C01261 c01264 = c01261;
                c01264.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01261.L$1 = SpillingKt.nullOutSpilledVariable(cursor);
                c01261.L$2 = SpillingKt.nullOutSpilledVariable($this$body$iv);
                c01261.L$3 = null;
                c01261.L$4 = null;
                c01261.L$5 = null;
                c01261.L$6 = null;
                c01261.L$7 = null;
                c01261.L$8 = null;
                c01261.label = 2;
                objBodyNullable = call.bodyNullable(typeInfo, c01264);
                if (objBodyNullable == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (objBodyNullable == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.darkdeveloper.kawaiianimes.data.remote.dto.ApiAccountChangesDto");
                }
                ApiAccountChangesDto apiAccountChangesDto = (ApiAccountChangesDto) objBodyNullable;
                linkedHashMap = new LinkedHashMap();
                arrayList = new ArrayList();
                arrayList2 = new ArrayList();
                arrayList3 = new ArrayList();
                it = apiAccountChangesDto.getData().iterator();
                while (it.hasNext()) {
                    attributes = ((ApiAccountChangeDto) it.next()).getAttributes();
                    resource = attributes.getResource();
                    type = resource.getType();
                    switch (type.hashCode()) {
                        case -2132772501:
                            if (type.equals("watch-progress")) {
                                break;
                            }
                            break;
                        case -739702938:
                            if (type.equals("anime-progress")) {
                                break;
                            }
                            break;
                        case 363100759:
                            if (type.equals("anime-list")) {
                                attributes3 = resource.getAttributes();
                                if (attributes3 != null) {
                                    jsonElement9 = (JsonElement) attributes3.get("list");
                                    if (jsonElement9 != null) {
                                        jsonPrimitive9 = JsonElementKt.getJsonPrimitive(jsonElement9);
                                        if (jsonPrimitive9 == null) {
                                            strSubstringBefore = StringsKt.substringBefore(resource.getId(), ':', "");
                                            if (StringsKt.isBlank(strSubstringBefore)) {
                                                z = false;
                                            } else {
                                                z = true;
                                            }
                                            if (z) {
                                                content6 = strSubstringBefore;
                                            } else {
                                                content6 = null;
                                            }
                                            if (content6 != null) {
                                                str = content6;
                                                if (attributes3 != null) {
                                                    intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                    if (intOrNull7 != null) {
                                                        iIntValue3 = intOrNull7.intValue();
                                                        i2 = iIntValue3;
                                                        obj = linkedHashMap.get(str);
                                                        if (obj == null) {
                                                            MutableDelta mutableDelta2 = new MutableDelta(null, null, 3);
                                                            linkedHashMap.put(str, mutableDelta2);
                                                            obj2 = mutableDelta2;
                                                        } else {
                                                            obj2 = obj;
                                                        }
                                                        mutableDelta = (MutableDelta) obj2;
                                                        if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                            mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                        } else {
                                                            mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                        }
                                                    }
                                                } else {
                                                    jsonElement8 = (JsonElement) attributes3.get("anime_id");
                                                    if (jsonElement8 != null) {
                                                        jsonPrimitive8 = JsonElementKt.getJsonPrimitive(jsonElement8);
                                                        if (jsonPrimitive8 != null) {
                                                            content7 = jsonPrimitive8.getContent();
                                                            if (content7 != null) {
                                                                intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                                if (intOrNull7 != null) {
                                                                    iIntValue3 = intOrNull7.intValue();
                                                                    i2 = iIntValue3;
                                                                    obj = linkedHashMap.get(str);
                                                                    if (obj == null) {
                                                                        MutableDelta mutableDelta3 = new MutableDelta(null, null, 3);
                                                                        linkedHashMap.put(str, mutableDelta3);
                                                                        obj2 = mutableDelta3;
                                                                    } else {
                                                                        obj2 = obj;
                                                                    }
                                                                    mutableDelta = (MutableDelta) obj2;
                                                                    if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                                        mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                                    } else {
                                                                        mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                                    }
                                                                }
                                                            } else {
                                                                intOrNull8 = StringsKt.toIntOrNull(content7);
                                                                if (intOrNull8 != null) {
                                                                    iIntValue3 = intOrNull8.intValue();
                                                                } else {
                                                                    intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                                    if (intOrNull7 != null) {
                                                                        iIntValue3 = intOrNull7.intValue();
                                                                    }
                                                                }
                                                                i2 = iIntValue3;
                                                                obj = linkedHashMap.get(str);
                                                                if (obj == null) {
                                                                    MutableDelta mutableDelta4 = new MutableDelta(null, null, 3);
                                                                    linkedHashMap.put(str, mutableDelta4);
                                                                    obj2 = mutableDelta4;
                                                                } else {
                                                                    obj2 = obj;
                                                                }
                                                                mutableDelta = (MutableDelta) obj2;
                                                                if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                                    mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                                } else {
                                                                    mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                                }
                                                            }
                                                        } else {
                                                            intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                            if (intOrNull7 != null) {
                                                                iIntValue3 = intOrNull7.intValue();
                                                                i2 = iIntValue3;
                                                                obj = linkedHashMap.get(str);
                                                                if (obj == null) {
                                                                    MutableDelta mutableDelta5 = new MutableDelta(null, null, 3);
                                                                    linkedHashMap.put(str, mutableDelta5);
                                                                    obj2 = mutableDelta5;
                                                                } else {
                                                                    obj2 = obj;
                                                                }
                                                                mutableDelta = (MutableDelta) obj2;
                                                                if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                                    mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                                } else {
                                                                    mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                        if (intOrNull7 != null) {
                                                            iIntValue3 = intOrNull7.intValue();
                                                            i2 = iIntValue3;
                                                            obj = linkedHashMap.get(str);
                                                            if (obj == null) {
                                                                MutableDelta mutableDelta6 = new MutableDelta(null, null, 3);
                                                                linkedHashMap.put(str, mutableDelta6);
                                                                obj2 = mutableDelta6;
                                                            } else {
                                                                obj2 = obj;
                                                            }
                                                            mutableDelta = (MutableDelta) obj2;
                                                            if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                                mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                            } else {
                                                                mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            content6 = jsonPrimitive9.getContent();
                                            if (content6 == null) {
                                                strSubstringBefore = StringsKt.substringBefore(resource.getId(), ':', "");
                                                if (StringsKt.isBlank(strSubstringBefore)) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                if (z) {
                                                    content6 = strSubstringBefore;
                                                } else {
                                                    content6 = null;
                                                }
                                                if (content6 != null) {
                                                }
                                            }
                                            str = content6;
                                            if (attributes3 != null) {
                                                intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                if (intOrNull7 != null) {
                                                    iIntValue3 = intOrNull7.intValue();
                                                    i2 = iIntValue3;
                                                    obj = linkedHashMap.get(str);
                                                    if (obj == null) {
                                                        MutableDelta mutableDelta7 = new MutableDelta(null, null, 3);
                                                        linkedHashMap.put(str, mutableDelta7);
                                                        obj2 = mutableDelta7;
                                                    } else {
                                                        obj2 = obj;
                                                    }
                                                    mutableDelta = (MutableDelta) obj2;
                                                    if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                        mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                    } else {
                                                        mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                    }
                                                }
                                            } else {
                                                jsonElement8 = (JsonElement) attributes3.get("anime_id");
                                                if (jsonElement8 != null) {
                                                    jsonPrimitive8 = JsonElementKt.getJsonPrimitive(jsonElement8);
                                                    if (jsonPrimitive8 != null) {
                                                        content7 = jsonPrimitive8.getContent();
                                                        if (content7 != null) {
                                                            intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                            if (intOrNull7 != null) {
                                                                iIntValue3 = intOrNull7.intValue();
                                                                i2 = iIntValue3;
                                                                obj = linkedHashMap.get(str);
                                                                if (obj == null) {
                                                                    MutableDelta mutableDelta8 = new MutableDelta(null, null, 3);
                                                                    linkedHashMap.put(str, mutableDelta8);
                                                                    obj2 = mutableDelta8;
                                                                } else {
                                                                    obj2 = obj;
                                                                }
                                                                mutableDelta = (MutableDelta) obj2;
                                                                if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                                    mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                                } else {
                                                                    mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                                }
                                                            }
                                                        } else {
                                                            intOrNull8 = StringsKt.toIntOrNull(content7);
                                                            if (intOrNull8 != null) {
                                                                iIntValue3 = intOrNull8.intValue();
                                                            } else {
                                                                intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                                if (intOrNull7 != null) {
                                                                    iIntValue3 = intOrNull7.intValue();
                                                                }
                                                            }
                                                            i2 = iIntValue3;
                                                            obj = linkedHashMap.get(str);
                                                            if (obj == null) {
                                                                MutableDelta mutableDelta9 = new MutableDelta(null, null, 3);
                                                                linkedHashMap.put(str, mutableDelta9);
                                                                obj2 = mutableDelta9;
                                                            } else {
                                                                obj2 = obj;
                                                            }
                                                            mutableDelta = (MutableDelta) obj2;
                                                            if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                                mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                            } else {
                                                                mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                            }
                                                        }
                                                    } else {
                                                        intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                        if (intOrNull7 != null) {
                                                            iIntValue3 = intOrNull7.intValue();
                                                            i2 = iIntValue3;
                                                            obj = linkedHashMap.get(str);
                                                            if (obj == null) {
                                                                MutableDelta mutableDelta10 = new MutableDelta(null, null, 3);
                                                                linkedHashMap.put(str, mutableDelta10);
                                                                obj2 = mutableDelta10;
                                                            } else {
                                                                obj2 = obj;
                                                            }
                                                            mutableDelta = (MutableDelta) obj2;
                                                            if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                                mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                            } else {
                                                                mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                    if (intOrNull7 != null) {
                                                        iIntValue3 = intOrNull7.intValue();
                                                        i2 = iIntValue3;
                                                        obj = linkedHashMap.get(str);
                                                        if (obj == null) {
                                                            MutableDelta mutableDelta11 = new MutableDelta(null, null, 3);
                                                            linkedHashMap.put(str, mutableDelta11);
                                                            obj2 = mutableDelta11;
                                                        } else {
                                                            obj2 = obj;
                                                        }
                                                        mutableDelta = (MutableDelta) obj2;
                                                        if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                            mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                        } else {
                                                            mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        strSubstringBefore = StringsKt.substringBefore(resource.getId(), ':', "");
                                        if (StringsKt.isBlank(strSubstringBefore)) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (z) {
                                            content6 = strSubstringBefore;
                                        } else {
                                            content6 = null;
                                        }
                                        if (content6 != null) {
                                            str = content6;
                                            if (attributes3 != null) {
                                                intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                if (intOrNull7 != null) {
                                                    iIntValue3 = intOrNull7.intValue();
                                                    i2 = iIntValue3;
                                                    obj = linkedHashMap.get(str);
                                                    if (obj == null) {
                                                        MutableDelta mutableDelta12 = new MutableDelta(null, null, 3);
                                                        linkedHashMap.put(str, mutableDelta12);
                                                        obj2 = mutableDelta12;
                                                    } else {
                                                        obj2 = obj;
                                                    }
                                                    mutableDelta = (MutableDelta) obj2;
                                                    if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                        mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                    } else {
                                                        mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                    }
                                                }
                                            } else {
                                                jsonElement8 = (JsonElement) attributes3.get("anime_id");
                                                if (jsonElement8 != null) {
                                                    jsonPrimitive8 = JsonElementKt.getJsonPrimitive(jsonElement8);
                                                    if (jsonPrimitive8 != null) {
                                                        content7 = jsonPrimitive8.getContent();
                                                        if (content7 != null) {
                                                            intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                            if (intOrNull7 != null) {
                                                                iIntValue3 = intOrNull7.intValue();
                                                                i2 = iIntValue3;
                                                                obj = linkedHashMap.get(str);
                                                                if (obj == null) {
                                                                    MutableDelta mutableDelta13 = new MutableDelta(null, null, 3);
                                                                    linkedHashMap.put(str, mutableDelta13);
                                                                    obj2 = mutableDelta13;
                                                                } else {
                                                                    obj2 = obj;
                                                                }
                                                                mutableDelta = (MutableDelta) obj2;
                                                                if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                                    mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                                } else {
                                                                    mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                                }
                                                            }
                                                        } else {
                                                            intOrNull8 = StringsKt.toIntOrNull(content7);
                                                            if (intOrNull8 != null) {
                                                                iIntValue3 = intOrNull8.intValue();
                                                            } else {
                                                                intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                                if (intOrNull7 != null) {
                                                                    iIntValue3 = intOrNull7.intValue();
                                                                }
                                                            }
                                                            i2 = iIntValue3;
                                                            obj = linkedHashMap.get(str);
                                                            if (obj == null) {
                                                                MutableDelta mutableDelta14 = new MutableDelta(null, null, 3);
                                                                linkedHashMap.put(str, mutableDelta14);
                                                                obj2 = mutableDelta14;
                                                            } else {
                                                                obj2 = obj;
                                                            }
                                                            mutableDelta = (MutableDelta) obj2;
                                                            if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                                mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                            } else {
                                                                mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                            }
                                                        }
                                                    } else {
                                                        intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                        if (intOrNull7 != null) {
                                                            iIntValue3 = intOrNull7.intValue();
                                                            i2 = iIntValue3;
                                                            obj = linkedHashMap.get(str);
                                                            if (obj == null) {
                                                                MutableDelta mutableDelta15 = new MutableDelta(null, null, 3);
                                                                linkedHashMap.put(str, mutableDelta15);
                                                                obj2 = mutableDelta15;
                                                            } else {
                                                                obj2 = obj;
                                                            }
                                                            mutableDelta = (MutableDelta) obj2;
                                                            if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                                mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                            } else {
                                                                mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                    if (intOrNull7 != null) {
                                                        iIntValue3 = intOrNull7.intValue();
                                                        i2 = iIntValue3;
                                                        obj = linkedHashMap.get(str);
                                                        if (obj == null) {
                                                            MutableDelta mutableDelta16 = new MutableDelta(null, null, 3);
                                                            linkedHashMap.put(str, mutableDelta16);
                                                            obj2 = mutableDelta16;
                                                        } else {
                                                            obj2 = obj;
                                                        }
                                                        mutableDelta = (MutableDelta) obj2;
                                                        if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                            mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                        } else {
                                                            mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    strSubstringBefore = StringsKt.substringBefore(resource.getId(), ':', "");
                                    if (StringsKt.isBlank(strSubstringBefore)) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        content6 = strSubstringBefore;
                                    } else {
                                        content6 = null;
                                    }
                                    if (content6 != null) {
                                        str = content6;
                                        if (attributes3 != null) {
                                            intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                            if (intOrNull7 != null) {
                                                iIntValue3 = intOrNull7.intValue();
                                                i2 = iIntValue3;
                                                obj = linkedHashMap.get(str);
                                                if (obj == null) {
                                                    MutableDelta mutableDelta17 = new MutableDelta(null, null, 3);
                                                    linkedHashMap.put(str, mutableDelta17);
                                                    obj2 = mutableDelta17;
                                                } else {
                                                    obj2 = obj;
                                                }
                                                mutableDelta = (MutableDelta) obj2;
                                                if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                    mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                } else {
                                                    mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                }
                                            }
                                        } else {
                                            jsonElement8 = (JsonElement) attributes3.get("anime_id");
                                            if (jsonElement8 != null) {
                                                jsonPrimitive8 = JsonElementKt.getJsonPrimitive(jsonElement8);
                                                if (jsonPrimitive8 != null) {
                                                    content7 = jsonPrimitive8.getContent();
                                                    if (content7 != null) {
                                                        intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                        if (intOrNull7 != null) {
                                                            iIntValue3 = intOrNull7.intValue();
                                                            i2 = iIntValue3;
                                                            obj = linkedHashMap.get(str);
                                                            if (obj == null) {
                                                                MutableDelta mutableDelta18 = new MutableDelta(null, null, 3);
                                                                linkedHashMap.put(str, mutableDelta18);
                                                                obj2 = mutableDelta18;
                                                            } else {
                                                                obj2 = obj;
                                                            }
                                                            mutableDelta = (MutableDelta) obj2;
                                                            if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                                mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                            } else {
                                                                mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                            }
                                                        }
                                                    } else {
                                                        intOrNull8 = StringsKt.toIntOrNull(content7);
                                                        if (intOrNull8 != null) {
                                                            iIntValue3 = intOrNull8.intValue();
                                                        } else {
                                                            intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                            if (intOrNull7 != null) {
                                                                iIntValue3 = intOrNull7.intValue();
                                                            }
                                                        }
                                                        i2 = iIntValue3;
                                                        obj = linkedHashMap.get(str);
                                                        if (obj == null) {
                                                            MutableDelta mutableDelta19 = new MutableDelta(null, null, 3);
                                                            linkedHashMap.put(str, mutableDelta19);
                                                            obj2 = mutableDelta19;
                                                        } else {
                                                            obj2 = obj;
                                                        }
                                                        mutableDelta = (MutableDelta) obj2;
                                                        if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                            mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                        } else {
                                                            mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                        }
                                                    }
                                                } else {
                                                    intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                    if (intOrNull7 != null) {
                                                        iIntValue3 = intOrNull7.intValue();
                                                        i2 = iIntValue3;
                                                        obj = linkedHashMap.get(str);
                                                        if (obj == null) {
                                                            MutableDelta mutableDelta110 = new MutableDelta(null, null, 3);
                                                            linkedHashMap.put(str, mutableDelta110);
                                                            obj2 = mutableDelta110;
                                                        } else {
                                                            obj2 = obj;
                                                        }
                                                        mutableDelta = (MutableDelta) obj2;
                                                        if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                            mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                        } else {
                                                            mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                        }
                                                    }
                                                }
                                            } else {
                                                intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                if (intOrNull7 != null) {
                                                    iIntValue3 = intOrNull7.intValue();
                                                    i2 = iIntValue3;
                                                    obj = linkedHashMap.get(str);
                                                    if (obj == null) {
                                                        MutableDelta mutableDelta111 = new MutableDelta(null, null, 3);
                                                        linkedHashMap.put(str, mutableDelta111);
                                                        obj2 = mutableDelta111;
                                                    } else {
                                                        obj2 = obj;
                                                    }
                                                    mutableDelta = (MutableDelta) obj2;
                                                    if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                        mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                    } else {
                                                        mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                continue;
                                continue;
                                continue;
                            }
                            break;
                        default:
                            continue;
                            continue;
                            continue;
                    }
                    attributes2 = resource.getAttributes();
                    if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                        if (Intrinsics.areEqual(resource.getType(), "anime-progress")) {
                            intOrNull = StringsKt.toIntOrNull(resource.getId());
                            if (intOrNull != null) {
                                int iIntValue4 = intOrNull.intValue();
                                ArrayList arrayList5 = arrayList3;
                                if (attributes2 == null) {
                                    recordedAt = attributes.getRecordedAt();
                                } else {
                                    jsonElement = (JsonElement) attributes2.get("deleted_at");
                                    if (jsonElement != null) {
                                        jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement);
                                        if (jsonPrimitive != null) {
                                            recordedAt = jsonPrimitive.getContent();
                                            if (recordedAt == null) {
                                                recordedAt = attributes.getRecordedAt();
                                            }
                                        } else {
                                            recordedAt = attributes.getRecordedAt();
                                        }
                                    } else {
                                        recordedAt = attributes.getRecordedAt();
                                    }
                                }
                                arrayList5.add(new ProgressDeletionDto(iIntValue4, recordedAt));
                            }
                        } else {
                            intOrNull2 = StringsKt.toIntOrNull(resource.getId());
                            if (intOrNull2 != null) {
                                arrayList2.add(Integer.valueOf(intOrNull2.intValue()));
                            }
                        }
                    } else if (attributes2 != null) {
                        if (Intrinsics.areEqual(resource.getType(), "anime-progress")) {
                            jsonElement2 = (JsonElement) attributes2.get("episode_id");
                            if (jsonElement2 != null) {
                                jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement2);
                                if (jsonPrimitive2 != null) {
                                    content = jsonPrimitive2.getContent();
                                    if (content != null) {
                                        intOrNull3 = StringsKt.toIntOrNull(content);
                                        if (intOrNull3 != null) {
                                            iIntValue = intOrNull3.intValue();
                                            i = iIntValue;
                                            arrayList4 = arrayList;
                                            jsonElement3 = (JsonElement) attributes2.get("anime_id");
                                            if (jsonElement3 != null) {
                                                jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement3);
                                                if (jsonPrimitive3 != null) {
                                                    content2 = jsonPrimitive3.getContent();
                                                    if (content2 != null) {
                                                        intOrNull4 = StringsKt.toIntOrNull(content2);
                                                        if (intOrNull4 != null) {
                                                            iIntValue2 = intOrNull4.intValue();
                                                            jsonElement4 = (JsonElement) attributes2.get("episode_number");
                                                            if (jsonElement4 != null) {
                                                                jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement4);
                                                                if (jsonPrimitive4 != null) {
                                                                    content3 = jsonPrimitive4.getContent();
                                                                    if (content3 != null) {
                                                                        intOrNull5 = StringsKt.toIntOrNull(content3);
                                                                        if (intOrNull5 != null) {
                                                                            int iIntValue5 = intOrNull5.intValue();
                                                                            jsonElement5 = (JsonElement) attributes2.get("position_ms");
                                                                            if (jsonElement5 != null) {
                                                                                jsonPrimitive7 = JsonElementKt.getJsonPrimitive(jsonElement5);
                                                                                if (jsonPrimitive7 != null) {
                                                                                    content5 = jsonPrimitive7.getContent();
                                                                                    if (content5 != null) {
                                                                                        longOrNull2 = StringsKt.toLongOrNull(content5);
                                                                                        if (longOrNull2 != null) {
                                                                                            jLongValue = longOrNull2.longValue();
                                                                                        } else {
                                                                                            jLongValue = 0;
                                                                                        }
                                                                                    } else {
                                                                                        jLongValue = 0;
                                                                                    }
                                                                                } else {
                                                                                    jLongValue = 0;
                                                                                }
                                                                            } else {
                                                                                jLongValue = 0;
                                                                            }
                                                                            jsonElement6 = (JsonElement) attributes2.get("duration_ms");
                                                                            if (jsonElement6 != null) {
                                                                                jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement6);
                                                                                if (jsonPrimitive6 != null) {
                                                                                    content4 = jsonPrimitive6.getContent();
                                                                                    if (content4 != null) {
                                                                                        longOrNull = StringsKt.toLongOrNull(content4);
                                                                                        if (longOrNull != null) {
                                                                                            jLongValue2 = longOrNull.longValue();
                                                                                        } else {
                                                                                            jLongValue2 = 0;
                                                                                        }
                                                                                    } else {
                                                                                        jLongValue2 = 0;
                                                                                    }
                                                                                } else {
                                                                                    jLongValue2 = 0;
                                                                                }
                                                                            } else {
                                                                                jLongValue2 = 0;
                                                                            }
                                                                            jsonElement7 = (JsonElement) attributes2.get("completed");
                                                                            if (jsonElement7 != null) {
                                                                                jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement7);
                                                                                if (jsonPrimitive5 != null) {
                                                                                    booleanOrNull = JsonElementKt.getBooleanOrNull(jsonPrimitive5);
                                                                                    if (booleanOrNull != null) {
                                                                                        zBooleanValue = booleanOrNull.booleanValue();
                                                                                    } else {
                                                                                        zBooleanValue = false;
                                                                                    }
                                                                                } else {
                                                                                    zBooleanValue = false;
                                                                                }
                                                                            } else {
                                                                                zBooleanValue = false;
                                                                            }
                                                                            long j = jLongValue;
                                                                            arrayList4.add(new WatchProgressDto(i, iIntValue2, iIntValue5, j, jLongValue2, zBooleanValue, attributes.getRecordedAt()));
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            intOrNull6 = StringsKt.toIntOrNull(resource.getId());
                            if (intOrNull6 != null) {
                                iIntValue = intOrNull6.intValue();
                                i = iIntValue;
                                arrayList4 = arrayList;
                                jsonElement3 = (JsonElement) attributes2.get("anime_id");
                                if (jsonElement3 != null) {
                                    jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement3);
                                    if (jsonPrimitive3 != null) {
                                        content2 = jsonPrimitive3.getContent();
                                        if (content2 != null) {
                                            intOrNull4 = StringsKt.toIntOrNull(content2);
                                            if (intOrNull4 != null) {
                                                iIntValue2 = intOrNull4.intValue();
                                                jsonElement4 = (JsonElement) attributes2.get("episode_number");
                                                if (jsonElement4 != null) {
                                                    jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement4);
                                                    if (jsonPrimitive4 != null) {
                                                        content3 = jsonPrimitive4.getContent();
                                                        if (content3 != null) {
                                                            intOrNull5 = StringsKt.toIntOrNull(content3);
                                                            if (intOrNull5 != null) {
                                                                int iIntValue6 = intOrNull5.intValue();
                                                                jsonElement5 = (JsonElement) attributes2.get("position_ms");
                                                                if (jsonElement5 != null) {
                                                                    jsonPrimitive7 = JsonElementKt.getJsonPrimitive(jsonElement5);
                                                                    if (jsonPrimitive7 != null) {
                                                                        content5 = jsonPrimitive7.getContent();
                                                                        if (content5 != null) {
                                                                            longOrNull2 = StringsKt.toLongOrNull(content5);
                                                                            if (longOrNull2 != null) {
                                                                                jLongValue = longOrNull2.longValue();
                                                                            } else {
                                                                                jLongValue = 0;
                                                                            }
                                                                        } else {
                                                                            jLongValue = 0;
                                                                        }
                                                                    } else {
                                                                        jLongValue = 0;
                                                                    }
                                                                } else {
                                                                    jLongValue = 0;
                                                                }
                                                                jsonElement6 = (JsonElement) attributes2.get("duration_ms");
                                                                if (jsonElement6 != null) {
                                                                    jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement6);
                                                                    if (jsonPrimitive6 != null) {
                                                                        content4 = jsonPrimitive6.getContent();
                                                                        if (content4 != null) {
                                                                            longOrNull = StringsKt.toLongOrNull(content4);
                                                                            if (longOrNull != null) {
                                                                                jLongValue2 = longOrNull.longValue();
                                                                            } else {
                                                                                jLongValue2 = 0;
                                                                            }
                                                                        } else {
                                                                            jLongValue2 = 0;
                                                                        }
                                                                    } else {
                                                                        jLongValue2 = 0;
                                                                    }
                                                                } else {
                                                                    jLongValue2 = 0;
                                                                }
                                                                jsonElement7 = (JsonElement) attributes2.get("completed");
                                                                if (jsonElement7 != null) {
                                                                    jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement7);
                                                                    if (jsonPrimitive5 != null) {
                                                                        booleanOrNull = JsonElementKt.getBooleanOrNull(jsonPrimitive5);
                                                                        if (booleanOrNull != null) {
                                                                            zBooleanValue = booleanOrNull.booleanValue();
                                                                        } else {
                                                                            zBooleanValue = false;
                                                                        }
                                                                    } else {
                                                                        zBooleanValue = false;
                                                                    }
                                                                } else {
                                                                    zBooleanValue = false;
                                                                }
                                                                long j2 = jLongValue;
                                                                arrayList4.add(new WatchProgressDto(i, iIntValue2, iIntValue6, j2, jLongValue2, zBooleanValue, attributes.getRecordedAt()));
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return new SyncListsDeltaDto(toLegacyDelta$delta(linkedHashMap, "favorites"), toLegacyDelta$delta(linkedHashMap, "watching"), toLegacyDelta$delta(linkedHashMap, "viewed"), toLegacyDelta$delta(linkedHashMap, "watch_later"), arrayList, arrayList2, arrayList3, apiAccountChangesDto.getMeta().getNextCursor(), apiAccountChangesDto.getMeta().getHasMore());
            case 1:
                cursor = (String) c01261.L$1;
                token = (String) c01261.L$0;
                ResultKt.throwOnFailure($result);
                objExecute = $result;
                HttpResponse $this$body$iv2 = (HttpResponse) objExecute;
                HttpClientCall call2 = $this$body$iv2.getCall();
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(ApiAccountChangesDto.class);
                kTypeTypeOf = Reflection.typeOf(ApiAccountChangesDto.class);
                TypeInfo typeInfo2 = new TypeInfo(orCreateKotlinClass2, false, kTypeTypeOf);
                C01261 c01265 = c01261;
                c01265.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01261.L$1 = SpillingKt.nullOutSpilledVariable(cursor);
                c01261.L$2 = SpillingKt.nullOutSpilledVariable($this$body$iv2);
                c01261.L$3 = null;
                c01261.L$4 = null;
                c01261.L$5 = null;
                c01261.L$6 = null;
                c01261.L$7 = null;
                c01261.L$8 = null;
                c01261.label = 2;
                objBodyNullable = call2.bodyNullable(typeInfo2, c01265);
                if (objBodyNullable == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (objBodyNullable == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.darkdeveloper.kawaiianimes.data.remote.dto.ApiAccountChangesDto");
                }
                ApiAccountChangesDto apiAccountChangesDto2 = (ApiAccountChangesDto) objBodyNullable;
                linkedHashMap = new LinkedHashMap();
                arrayList = new ArrayList();
                arrayList2 = new ArrayList();
                arrayList3 = new ArrayList();
                it = apiAccountChangesDto2.getData().iterator();
                while (it.hasNext()) {
                    attributes = ((ApiAccountChangeDto) it.next()).getAttributes();
                    resource = attributes.getResource();
                    type = resource.getType();
                    switch (type.hashCode()) {
                        case -2132772501:
                            if (type.equals("watch-progress")) {
                                break;
                            }
                            break;
                        case -739702938:
                            if (type.equals("anime-progress")) {
                                break;
                            }
                            break;
                        case 363100759:
                            if (type.equals("anime-list")) {
                                continue;
                                continue;
                                continue;
                            } else {
                                attributes3 = resource.getAttributes();
                                if (attributes3 != null) {
                                    jsonElement9 = (JsonElement) attributes3.get("list");
                                    if (jsonElement9 != null) {
                                        jsonPrimitive9 = JsonElementKt.getJsonPrimitive(jsonElement9);
                                        if (jsonPrimitive9 == null) {
                                            strSubstringBefore = StringsKt.substringBefore(resource.getId(), ':', "");
                                            if (StringsKt.isBlank(strSubstringBefore)) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            if (z) {
                                                content6 = strSubstringBefore;
                                            } else {
                                                content6 = null;
                                            }
                                            if (content6 != null) {
                                                str = content6;
                                                if (attributes3 != null) {
                                                    intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                    if (intOrNull7 != null) {
                                                        iIntValue3 = intOrNull7.intValue();
                                                        i2 = iIntValue3;
                                                        obj = linkedHashMap.get(str);
                                                        if (obj == null) {
                                                            MutableDelta mutableDelta112 = new MutableDelta(null, null, 3);
                                                            linkedHashMap.put(str, mutableDelta112);
                                                            obj2 = mutableDelta112;
                                                        } else {
                                                            obj2 = obj;
                                                        }
                                                        mutableDelta = (MutableDelta) obj2;
                                                        if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                            mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                        } else {
                                                            mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                        }
                                                    }
                                                } else {
                                                    jsonElement8 = (JsonElement) attributes3.get("anime_id");
                                                    if (jsonElement8 != null) {
                                                        jsonPrimitive8 = JsonElementKt.getJsonPrimitive(jsonElement8);
                                                        if (jsonPrimitive8 != null) {
                                                            content7 = jsonPrimitive8.getContent();
                                                            if (content7 != null) {
                                                                intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                                if (intOrNull7 != null) {
                                                                    iIntValue3 = intOrNull7.intValue();
                                                                    i2 = iIntValue3;
                                                                    obj = linkedHashMap.get(str);
                                                                    if (obj == null) {
                                                                        MutableDelta mutableDelta113 = new MutableDelta(null, null, 3);
                                                                        linkedHashMap.put(str, mutableDelta113);
                                                                        obj2 = mutableDelta113;
                                                                    } else {
                                                                        obj2 = obj;
                                                                    }
                                                                    mutableDelta = (MutableDelta) obj2;
                                                                    if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                                        mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                                    } else {
                                                                        mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                                    }
                                                                }
                                                            } else {
                                                                intOrNull8 = StringsKt.toIntOrNull(content7);
                                                                if (intOrNull8 != null) {
                                                                    iIntValue3 = intOrNull8.intValue();
                                                                } else {
                                                                    intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                                    if (intOrNull7 != null) {
                                                                        iIntValue3 = intOrNull7.intValue();
                                                                    }
                                                                }
                                                                i2 = iIntValue3;
                                                                obj = linkedHashMap.get(str);
                                                                if (obj == null) {
                                                                    MutableDelta mutableDelta114 = new MutableDelta(null, null, 3);
                                                                    linkedHashMap.put(str, mutableDelta114);
                                                                    obj2 = mutableDelta114;
                                                                } else {
                                                                    obj2 = obj;
                                                                }
                                                                mutableDelta = (MutableDelta) obj2;
                                                                if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                                    mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                                } else {
                                                                    mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                                }
                                                            }
                                                        } else {
                                                            intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                            if (intOrNull7 != null) {
                                                                iIntValue3 = intOrNull7.intValue();
                                                                i2 = iIntValue3;
                                                                obj = linkedHashMap.get(str);
                                                                if (obj == null) {
                                                                    MutableDelta mutableDelta115 = new MutableDelta(null, null, 3);
                                                                    linkedHashMap.put(str, mutableDelta115);
                                                                    obj2 = mutableDelta115;
                                                                } else {
                                                                    obj2 = obj;
                                                                }
                                                                mutableDelta = (MutableDelta) obj2;
                                                                if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                                    mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                                } else {
                                                                    mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                        if (intOrNull7 != null) {
                                                            iIntValue3 = intOrNull7.intValue();
                                                            i2 = iIntValue3;
                                                            obj = linkedHashMap.get(str);
                                                            if (obj == null) {
                                                                MutableDelta mutableDelta116 = new MutableDelta(null, null, 3);
                                                                linkedHashMap.put(str, mutableDelta116);
                                                                obj2 = mutableDelta116;
                                                            } else {
                                                                obj2 = obj;
                                                            }
                                                            mutableDelta = (MutableDelta) obj2;
                                                            if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                                mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                            } else {
                                                                mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            content6 = jsonPrimitive9.getContent();
                                            if (content6 == null) {
                                                strSubstringBefore = StringsKt.substringBefore(resource.getId(), ':', "");
                                                if (StringsKt.isBlank(strSubstringBefore)) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                if (z) {
                                                    content6 = strSubstringBefore;
                                                } else {
                                                    content6 = null;
                                                }
                                                if (content6 != null) {
                                                }
                                            }
                                            str = content6;
                                            if (attributes3 != null) {
                                                intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                if (intOrNull7 != null) {
                                                    iIntValue3 = intOrNull7.intValue();
                                                    i2 = iIntValue3;
                                                    obj = linkedHashMap.get(str);
                                                    if (obj == null) {
                                                        MutableDelta mutableDelta117 = new MutableDelta(null, null, 3);
                                                        linkedHashMap.put(str, mutableDelta117);
                                                        obj2 = mutableDelta117;
                                                    } else {
                                                        obj2 = obj;
                                                    }
                                                    mutableDelta = (MutableDelta) obj2;
                                                    if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                        mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                    } else {
                                                        mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                    }
                                                }
                                            } else {
                                                jsonElement8 = (JsonElement) attributes3.get("anime_id");
                                                if (jsonElement8 != null) {
                                                    jsonPrimitive8 = JsonElementKt.getJsonPrimitive(jsonElement8);
                                                    if (jsonPrimitive8 != null) {
                                                        content7 = jsonPrimitive8.getContent();
                                                        if (content7 != null) {
                                                            intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                            if (intOrNull7 != null) {
                                                                iIntValue3 = intOrNull7.intValue();
                                                                i2 = iIntValue3;
                                                                obj = linkedHashMap.get(str);
                                                                if (obj == null) {
                                                                    MutableDelta mutableDelta118 = new MutableDelta(null, null, 3);
                                                                    linkedHashMap.put(str, mutableDelta118);
                                                                    obj2 = mutableDelta118;
                                                                } else {
                                                                    obj2 = obj;
                                                                }
                                                                mutableDelta = (MutableDelta) obj2;
                                                                if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                                    mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                                } else {
                                                                    mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                                }
                                                            }
                                                        } else {
                                                            intOrNull8 = StringsKt.toIntOrNull(content7);
                                                            if (intOrNull8 != null) {
                                                                iIntValue3 = intOrNull8.intValue();
                                                            } else {
                                                                intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                                if (intOrNull7 != null) {
                                                                    iIntValue3 = intOrNull7.intValue();
                                                                }
                                                            }
                                                            i2 = iIntValue3;
                                                            obj = linkedHashMap.get(str);
                                                            if (obj == null) {
                                                                MutableDelta mutableDelta119 = new MutableDelta(null, null, 3);
                                                                linkedHashMap.put(str, mutableDelta119);
                                                                obj2 = mutableDelta119;
                                                            } else {
                                                                obj2 = obj;
                                                            }
                                                            mutableDelta = (MutableDelta) obj2;
                                                            if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                                mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                            } else {
                                                                mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                            }
                                                        }
                                                    } else {
                                                        intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                        if (intOrNull7 != null) {
                                                            iIntValue3 = intOrNull7.intValue();
                                                            i2 = iIntValue3;
                                                            obj = linkedHashMap.get(str);
                                                            if (obj == null) {
                                                                MutableDelta mutableDelta1110 = new MutableDelta(null, null, 3);
                                                                linkedHashMap.put(str, mutableDelta1110);
                                                                obj2 = mutableDelta1110;
                                                            } else {
                                                                obj2 = obj;
                                                            }
                                                            mutableDelta = (MutableDelta) obj2;
                                                            if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                                mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                            } else {
                                                                mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                    if (intOrNull7 != null) {
                                                        iIntValue3 = intOrNull7.intValue();
                                                        i2 = iIntValue3;
                                                        obj = linkedHashMap.get(str);
                                                        if (obj == null) {
                                                            MutableDelta mutableDelta1111 = new MutableDelta(null, null, 3);
                                                            linkedHashMap.put(str, mutableDelta1111);
                                                            obj2 = mutableDelta1111;
                                                        } else {
                                                            obj2 = obj;
                                                        }
                                                        mutableDelta = (MutableDelta) obj2;
                                                        if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                            mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                        } else {
                                                            mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        strSubstringBefore = StringsKt.substringBefore(resource.getId(), ':', "");
                                        if (StringsKt.isBlank(strSubstringBefore)) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (z) {
                                            content6 = strSubstringBefore;
                                        } else {
                                            content6 = null;
                                        }
                                        if (content6 != null) {
                                            str = content6;
                                            if (attributes3 != null) {
                                                intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                if (intOrNull7 != null) {
                                                    iIntValue3 = intOrNull7.intValue();
                                                    i2 = iIntValue3;
                                                    obj = linkedHashMap.get(str);
                                                    if (obj == null) {
                                                        MutableDelta mutableDelta1112 = new MutableDelta(null, null, 3);
                                                        linkedHashMap.put(str, mutableDelta1112);
                                                        obj2 = mutableDelta1112;
                                                    } else {
                                                        obj2 = obj;
                                                    }
                                                    mutableDelta = (MutableDelta) obj2;
                                                    if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                        mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                    } else {
                                                        mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                    }
                                                }
                                            } else {
                                                jsonElement8 = (JsonElement) attributes3.get("anime_id");
                                                if (jsonElement8 != null) {
                                                    jsonPrimitive8 = JsonElementKt.getJsonPrimitive(jsonElement8);
                                                    if (jsonPrimitive8 != null) {
                                                        content7 = jsonPrimitive8.getContent();
                                                        if (content7 != null) {
                                                            intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                            if (intOrNull7 != null) {
                                                                iIntValue3 = intOrNull7.intValue();
                                                                i2 = iIntValue3;
                                                                obj = linkedHashMap.get(str);
                                                                if (obj == null) {
                                                                    MutableDelta mutableDelta1113 = new MutableDelta(null, null, 3);
                                                                    linkedHashMap.put(str, mutableDelta1113);
                                                                    obj2 = mutableDelta1113;
                                                                } else {
                                                                    obj2 = obj;
                                                                }
                                                                mutableDelta = (MutableDelta) obj2;
                                                                if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                                    mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                                } else {
                                                                    mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                                }
                                                            }
                                                        } else {
                                                            intOrNull8 = StringsKt.toIntOrNull(content7);
                                                            if (intOrNull8 != null) {
                                                                iIntValue3 = intOrNull8.intValue();
                                                            } else {
                                                                intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                                if (intOrNull7 != null) {
                                                                    iIntValue3 = intOrNull7.intValue();
                                                                }
                                                            }
                                                            i2 = iIntValue3;
                                                            obj = linkedHashMap.get(str);
                                                            if (obj == null) {
                                                                MutableDelta mutableDelta1114 = new MutableDelta(null, null, 3);
                                                                linkedHashMap.put(str, mutableDelta1114);
                                                                obj2 = mutableDelta1114;
                                                            } else {
                                                                obj2 = obj;
                                                            }
                                                            mutableDelta = (MutableDelta) obj2;
                                                            if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                                mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                            } else {
                                                                mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                            }
                                                        }
                                                    } else {
                                                        intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                        if (intOrNull7 != null) {
                                                            iIntValue3 = intOrNull7.intValue();
                                                            i2 = iIntValue3;
                                                            obj = linkedHashMap.get(str);
                                                            if (obj == null) {
                                                                MutableDelta mutableDelta1115 = new MutableDelta(null, null, 3);
                                                                linkedHashMap.put(str, mutableDelta1115);
                                                                obj2 = mutableDelta1115;
                                                            } else {
                                                                obj2 = obj;
                                                            }
                                                            mutableDelta = (MutableDelta) obj2;
                                                            if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                                mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                            } else {
                                                                mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                    if (intOrNull7 != null) {
                                                        iIntValue3 = intOrNull7.intValue();
                                                        i2 = iIntValue3;
                                                        obj = linkedHashMap.get(str);
                                                        if (obj == null) {
                                                            MutableDelta mutableDelta1116 = new MutableDelta(null, null, 3);
                                                            linkedHashMap.put(str, mutableDelta1116);
                                                            obj2 = mutableDelta1116;
                                                        } else {
                                                            obj2 = obj;
                                                        }
                                                        mutableDelta = (MutableDelta) obj2;
                                                        if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                            mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                        } else {
                                                            mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    strSubstringBefore = StringsKt.substringBefore(resource.getId(), ':', "");
                                    if (StringsKt.isBlank(strSubstringBefore)) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        content6 = strSubstringBefore;
                                    } else {
                                        content6 = null;
                                    }
                                    if (content6 != null) {
                                        str = content6;
                                        if (attributes3 != null) {
                                            intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                            if (intOrNull7 != null) {
                                                iIntValue3 = intOrNull7.intValue();
                                                i2 = iIntValue3;
                                                obj = linkedHashMap.get(str);
                                                if (obj == null) {
                                                    MutableDelta mutableDelta1117 = new MutableDelta(null, null, 3);
                                                    linkedHashMap.put(str, mutableDelta1117);
                                                    obj2 = mutableDelta1117;
                                                } else {
                                                    obj2 = obj;
                                                }
                                                mutableDelta = (MutableDelta) obj2;
                                                if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                    mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                } else {
                                                    mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                }
                                            }
                                        } else {
                                            jsonElement8 = (JsonElement) attributes3.get("anime_id");
                                            if (jsonElement8 != null) {
                                                jsonPrimitive8 = JsonElementKt.getJsonPrimitive(jsonElement8);
                                                if (jsonPrimitive8 != null) {
                                                    content7 = jsonPrimitive8.getContent();
                                                    if (content7 != null) {
                                                        intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                        if (intOrNull7 != null) {
                                                            iIntValue3 = intOrNull7.intValue();
                                                            i2 = iIntValue3;
                                                            obj = linkedHashMap.get(str);
                                                            if (obj == null) {
                                                                MutableDelta mutableDelta1118 = new MutableDelta(null, null, 3);
                                                                linkedHashMap.put(str, mutableDelta1118);
                                                                obj2 = mutableDelta1118;
                                                            } else {
                                                                obj2 = obj;
                                                            }
                                                            mutableDelta = (MutableDelta) obj2;
                                                            if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                                mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                            } else {
                                                                mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                            }
                                                        }
                                                    } else {
                                                        intOrNull8 = StringsKt.toIntOrNull(content7);
                                                        if (intOrNull8 != null) {
                                                            iIntValue3 = intOrNull8.intValue();
                                                        } else {
                                                            intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                            if (intOrNull7 != null) {
                                                                iIntValue3 = intOrNull7.intValue();
                                                            }
                                                        }
                                                        i2 = iIntValue3;
                                                        obj = linkedHashMap.get(str);
                                                        if (obj == null) {
                                                            MutableDelta mutableDelta1119 = new MutableDelta(null, null, 3);
                                                            linkedHashMap.put(str, mutableDelta1119);
                                                            obj2 = mutableDelta1119;
                                                        } else {
                                                            obj2 = obj;
                                                        }
                                                        mutableDelta = (MutableDelta) obj2;
                                                        if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                            mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                        } else {
                                                            mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                        }
                                                    }
                                                } else {
                                                    intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                    if (intOrNull7 != null) {
                                                        iIntValue3 = intOrNull7.intValue();
                                                        i2 = iIntValue3;
                                                        obj = linkedHashMap.get(str);
                                                        if (obj == null) {
                                                            MutableDelta mutableDelta11110 = new MutableDelta(null, null, 3);
                                                            linkedHashMap.put(str, mutableDelta11110);
                                                            obj2 = mutableDelta11110;
                                                        } else {
                                                            obj2 = obj;
                                                        }
                                                        mutableDelta = (MutableDelta) obj2;
                                                        if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                            mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                        } else {
                                                            mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                        }
                                                    }
                                                }
                                            } else {
                                                intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                if (intOrNull7 != null) {
                                                    iIntValue3 = intOrNull7.intValue();
                                                    i2 = iIntValue3;
                                                    obj = linkedHashMap.get(str);
                                                    if (obj == null) {
                                                        MutableDelta mutableDelta11111 = new MutableDelta(null, null, 3);
                                                        linkedHashMap.put(str, mutableDelta11111);
                                                        obj2 = mutableDelta11111;
                                                    } else {
                                                        obj2 = obj;
                                                    }
                                                    mutableDelta = (MutableDelta) obj2;
                                                    if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                        mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                    } else {
                                                        mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            continue;
                            continue;
                            continue;
                    }
                    attributes2 = resource.getAttributes();
                    if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                        if (Intrinsics.areEqual(resource.getType(), "anime-progress")) {
                            intOrNull = StringsKt.toIntOrNull(resource.getId());
                            if (intOrNull != null) {
                                int iIntValue7 = intOrNull.intValue();
                                ArrayList arrayList6 = arrayList3;
                                if (attributes2 == null) {
                                    recordedAt = attributes.getRecordedAt();
                                } else {
                                    jsonElement = (JsonElement) attributes2.get("deleted_at");
                                    if (jsonElement != null) {
                                        jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement);
                                        if (jsonPrimitive != null) {
                                            recordedAt = jsonPrimitive.getContent();
                                            if (recordedAt == null) {
                                                recordedAt = attributes.getRecordedAt();
                                            }
                                        } else {
                                            recordedAt = attributes.getRecordedAt();
                                        }
                                    } else {
                                        recordedAt = attributes.getRecordedAt();
                                    }
                                }
                                arrayList6.add(new ProgressDeletionDto(iIntValue7, recordedAt));
                            }
                        } else {
                            intOrNull2 = StringsKt.toIntOrNull(resource.getId());
                            if (intOrNull2 != null) {
                                arrayList2.add(Integer.valueOf(intOrNull2.intValue()));
                            }
                        }
                    } else if (attributes2 != null) {
                        if (Intrinsics.areEqual(resource.getType(), "anime-progress")) {
                            jsonElement2 = (JsonElement) attributes2.get("episode_id");
                            if (jsonElement2 != null) {
                                jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement2);
                                if (jsonPrimitive2 != null) {
                                    content = jsonPrimitive2.getContent();
                                    if (content != null) {
                                        intOrNull3 = StringsKt.toIntOrNull(content);
                                        if (intOrNull3 != null) {
                                            iIntValue = intOrNull3.intValue();
                                            i = iIntValue;
                                            arrayList4 = arrayList;
                                            jsonElement3 = (JsonElement) attributes2.get("anime_id");
                                            if (jsonElement3 != null) {
                                                jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement3);
                                                if (jsonPrimitive3 != null) {
                                                    content2 = jsonPrimitive3.getContent();
                                                    if (content2 != null) {
                                                        intOrNull4 = StringsKt.toIntOrNull(content2);
                                                        if (intOrNull4 != null) {
                                                            iIntValue2 = intOrNull4.intValue();
                                                            jsonElement4 = (JsonElement) attributes2.get("episode_number");
                                                            if (jsonElement4 != null) {
                                                                jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement4);
                                                                if (jsonPrimitive4 != null) {
                                                                    content3 = jsonPrimitive4.getContent();
                                                                    if (content3 != null) {
                                                                        intOrNull5 = StringsKt.toIntOrNull(content3);
                                                                        if (intOrNull5 != null) {
                                                                            int iIntValue8 = intOrNull5.intValue();
                                                                            jsonElement5 = (JsonElement) attributes2.get("position_ms");
                                                                            if (jsonElement5 != null) {
                                                                                jsonPrimitive7 = JsonElementKt.getJsonPrimitive(jsonElement5);
                                                                                if (jsonPrimitive7 != null) {
                                                                                    content5 = jsonPrimitive7.getContent();
                                                                                    if (content5 != null) {
                                                                                        longOrNull2 = StringsKt.toLongOrNull(content5);
                                                                                        if (longOrNull2 != null) {
                                                                                            jLongValue = longOrNull2.longValue();
                                                                                        } else {
                                                                                            jLongValue = 0;
                                                                                        }
                                                                                    } else {
                                                                                        jLongValue = 0;
                                                                                    }
                                                                                } else {
                                                                                    jLongValue = 0;
                                                                                }
                                                                            } else {
                                                                                jLongValue = 0;
                                                                            }
                                                                            jsonElement6 = (JsonElement) attributes2.get("duration_ms");
                                                                            if (jsonElement6 != null) {
                                                                                jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement6);
                                                                                if (jsonPrimitive6 != null) {
                                                                                    content4 = jsonPrimitive6.getContent();
                                                                                    if (content4 != null) {
                                                                                        longOrNull = StringsKt.toLongOrNull(content4);
                                                                                        if (longOrNull != null) {
                                                                                            jLongValue2 = longOrNull.longValue();
                                                                                        } else {
                                                                                            jLongValue2 = 0;
                                                                                        }
                                                                                    } else {
                                                                                        jLongValue2 = 0;
                                                                                    }
                                                                                } else {
                                                                                    jLongValue2 = 0;
                                                                                }
                                                                            } else {
                                                                                jLongValue2 = 0;
                                                                            }
                                                                            jsonElement7 = (JsonElement) attributes2.get("completed");
                                                                            if (jsonElement7 != null) {
                                                                                jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement7);
                                                                                if (jsonPrimitive5 != null) {
                                                                                    booleanOrNull = JsonElementKt.getBooleanOrNull(jsonPrimitive5);
                                                                                    if (booleanOrNull != null) {
                                                                                        zBooleanValue = booleanOrNull.booleanValue();
                                                                                    } else {
                                                                                        zBooleanValue = false;
                                                                                    }
                                                                                } else {
                                                                                    zBooleanValue = false;
                                                                                }
                                                                            } else {
                                                                                zBooleanValue = false;
                                                                            }
                                                                            long j3 = jLongValue;
                                                                            arrayList4.add(new WatchProgressDto(i, iIntValue2, iIntValue8, j3, jLongValue2, zBooleanValue, attributes.getRecordedAt()));
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            intOrNull6 = StringsKt.toIntOrNull(resource.getId());
                            if (intOrNull6 != null) {
                                iIntValue = intOrNull6.intValue();
                                i = iIntValue;
                                arrayList4 = arrayList;
                                jsonElement3 = (JsonElement) attributes2.get("anime_id");
                                if (jsonElement3 != null) {
                                    jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement3);
                                    if (jsonPrimitive3 != null) {
                                        content2 = jsonPrimitive3.getContent();
                                        if (content2 != null) {
                                            intOrNull4 = StringsKt.toIntOrNull(content2);
                                            if (intOrNull4 != null) {
                                                iIntValue2 = intOrNull4.intValue();
                                                jsonElement4 = (JsonElement) attributes2.get("episode_number");
                                                if (jsonElement4 != null) {
                                                    jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement4);
                                                    if (jsonPrimitive4 != null) {
                                                        content3 = jsonPrimitive4.getContent();
                                                        if (content3 != null) {
                                                            intOrNull5 = StringsKt.toIntOrNull(content3);
                                                            if (intOrNull5 != null) {
                                                                int iIntValue9 = intOrNull5.intValue();
                                                                jsonElement5 = (JsonElement) attributes2.get("position_ms");
                                                                if (jsonElement5 != null) {
                                                                    jsonPrimitive7 = JsonElementKt.getJsonPrimitive(jsonElement5);
                                                                    if (jsonPrimitive7 != null) {
                                                                        content5 = jsonPrimitive7.getContent();
                                                                        if (content5 != null) {
                                                                            longOrNull2 = StringsKt.toLongOrNull(content5);
                                                                            if (longOrNull2 != null) {
                                                                                jLongValue = longOrNull2.longValue();
                                                                            } else {
                                                                                jLongValue = 0;
                                                                            }
                                                                        } else {
                                                                            jLongValue = 0;
                                                                        }
                                                                    } else {
                                                                        jLongValue = 0;
                                                                    }
                                                                } else {
                                                                    jLongValue = 0;
                                                                }
                                                                jsonElement6 = (JsonElement) attributes2.get("duration_ms");
                                                                if (jsonElement6 != null) {
                                                                    jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement6);
                                                                    if (jsonPrimitive6 != null) {
                                                                        content4 = jsonPrimitive6.getContent();
                                                                        if (content4 != null) {
                                                                            longOrNull = StringsKt.toLongOrNull(content4);
                                                                            if (longOrNull != null) {
                                                                                jLongValue2 = longOrNull.longValue();
                                                                            } else {
                                                                                jLongValue2 = 0;
                                                                            }
                                                                        } else {
                                                                            jLongValue2 = 0;
                                                                        }
                                                                    } else {
                                                                        jLongValue2 = 0;
                                                                    }
                                                                } else {
                                                                    jLongValue2 = 0;
                                                                }
                                                                jsonElement7 = (JsonElement) attributes2.get("completed");
                                                                if (jsonElement7 != null) {
                                                                    jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement7);
                                                                    if (jsonPrimitive5 != null) {
                                                                        booleanOrNull = JsonElementKt.getBooleanOrNull(jsonPrimitive5);
                                                                        if (booleanOrNull != null) {
                                                                            zBooleanValue = booleanOrNull.booleanValue();
                                                                        } else {
                                                                            zBooleanValue = false;
                                                                        }
                                                                    } else {
                                                                        zBooleanValue = false;
                                                                    }
                                                                } else {
                                                                    zBooleanValue = false;
                                                                }
                                                                long j4 = jLongValue;
                                                                arrayList4.add(new WatchProgressDto(i, iIntValue2, iIntValue9, j4, jLongValue2, zBooleanValue, attributes.getRecordedAt()));
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return new SyncListsDeltaDto(toLegacyDelta$delta(linkedHashMap, "favorites"), toLegacyDelta$delta(linkedHashMap, "watching"), toLegacyDelta$delta(linkedHashMap, "viewed"), toLegacyDelta$delta(linkedHashMap, "watch_later"), arrayList, arrayList2, arrayList3, apiAccountChangesDto2.getMeta().getNextCursor(), apiAccountChangesDto2.getMeta().getHasMore());
            case 2:
                ResultKt.throwOnFailure($result);
                objBodyNullable = $result;
                if (objBodyNullable == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.darkdeveloper.kawaiianimes.data.remote.dto.ApiAccountChangesDto");
                }
                ApiAccountChangesDto apiAccountChangesDto3 = (ApiAccountChangesDto) objBodyNullable;
                linkedHashMap = new LinkedHashMap();
                arrayList = new ArrayList();
                arrayList2 = new ArrayList();
                arrayList3 = new ArrayList();
                it = apiAccountChangesDto3.getData().iterator();
                while (it.hasNext()) {
                    attributes = ((ApiAccountChangeDto) it.next()).getAttributes();
                    resource = attributes.getResource();
                    type = resource.getType();
                    switch (type.hashCode()) {
                        case -2132772501:
                            if (type.equals("watch-progress")) {
                                break;
                            }
                            break;
                        case -739702938:
                            if (type.equals("anime-progress")) {
                                break;
                            }
                            break;
                        case 363100759:
                            if (type.equals("anime-list")) {
                                continue;
                                continue;
                                continue;
                            } else {
                                attributes3 = resource.getAttributes();
                                if (attributes3 != null) {
                                    jsonElement9 = (JsonElement) attributes3.get("list");
                                    if (jsonElement9 != null) {
                                        jsonPrimitive9 = JsonElementKt.getJsonPrimitive(jsonElement9);
                                        if (jsonPrimitive9 == null) {
                                            strSubstringBefore = StringsKt.substringBefore(resource.getId(), ':', "");
                                            if (StringsKt.isBlank(strSubstringBefore)) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            if (z) {
                                                content6 = strSubstringBefore;
                                            } else {
                                                content6 = null;
                                            }
                                            if (content6 != null) {
                                                str = content6;
                                                if (attributes3 != null) {
                                                    intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                    if (intOrNull7 != null) {
                                                        iIntValue3 = intOrNull7.intValue();
                                                        i2 = iIntValue3;
                                                        obj = linkedHashMap.get(str);
                                                        if (obj == null) {
                                                            MutableDelta mutableDelta11112 = new MutableDelta(null, null, 3);
                                                            linkedHashMap.put(str, mutableDelta11112);
                                                            obj2 = mutableDelta11112;
                                                        } else {
                                                            obj2 = obj;
                                                        }
                                                        mutableDelta = (MutableDelta) obj2;
                                                        if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                            mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                        } else {
                                                            mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                        }
                                                    }
                                                } else {
                                                    jsonElement8 = (JsonElement) attributes3.get("anime_id");
                                                    if (jsonElement8 != null) {
                                                        jsonPrimitive8 = JsonElementKt.getJsonPrimitive(jsonElement8);
                                                        if (jsonPrimitive8 != null) {
                                                            content7 = jsonPrimitive8.getContent();
                                                            if (content7 != null) {
                                                                intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                                if (intOrNull7 != null) {
                                                                    iIntValue3 = intOrNull7.intValue();
                                                                    i2 = iIntValue3;
                                                                    obj = linkedHashMap.get(str);
                                                                    if (obj == null) {
                                                                        MutableDelta mutableDelta11113 = new MutableDelta(null, null, 3);
                                                                        linkedHashMap.put(str, mutableDelta11113);
                                                                        obj2 = mutableDelta11113;
                                                                    } else {
                                                                        obj2 = obj;
                                                                    }
                                                                    mutableDelta = (MutableDelta) obj2;
                                                                    if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                                        mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                                    } else {
                                                                        mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                                    }
                                                                }
                                                            } else {
                                                                intOrNull8 = StringsKt.toIntOrNull(content7);
                                                                if (intOrNull8 != null) {
                                                                    iIntValue3 = intOrNull8.intValue();
                                                                } else {
                                                                    intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                                    if (intOrNull7 != null) {
                                                                        iIntValue3 = intOrNull7.intValue();
                                                                    }
                                                                }
                                                                i2 = iIntValue3;
                                                                obj = linkedHashMap.get(str);
                                                                if (obj == null) {
                                                                    MutableDelta mutableDelta11114 = new MutableDelta(null, null, 3);
                                                                    linkedHashMap.put(str, mutableDelta11114);
                                                                    obj2 = mutableDelta11114;
                                                                } else {
                                                                    obj2 = obj;
                                                                }
                                                                mutableDelta = (MutableDelta) obj2;
                                                                if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                                    mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                                } else {
                                                                    mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                                }
                                                            }
                                                        } else {
                                                            intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                            if (intOrNull7 != null) {
                                                                iIntValue3 = intOrNull7.intValue();
                                                                i2 = iIntValue3;
                                                                obj = linkedHashMap.get(str);
                                                                if (obj == null) {
                                                                    MutableDelta mutableDelta11115 = new MutableDelta(null, null, 3);
                                                                    linkedHashMap.put(str, mutableDelta11115);
                                                                    obj2 = mutableDelta11115;
                                                                } else {
                                                                    obj2 = obj;
                                                                }
                                                                mutableDelta = (MutableDelta) obj2;
                                                                if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                                    mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                                } else {
                                                                    mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                        if (intOrNull7 != null) {
                                                            iIntValue3 = intOrNull7.intValue();
                                                            i2 = iIntValue3;
                                                            obj = linkedHashMap.get(str);
                                                            if (obj == null) {
                                                                MutableDelta mutableDelta11116 = new MutableDelta(null, null, 3);
                                                                linkedHashMap.put(str, mutableDelta11116);
                                                                obj2 = mutableDelta11116;
                                                            } else {
                                                                obj2 = obj;
                                                            }
                                                            mutableDelta = (MutableDelta) obj2;
                                                            if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                                mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                            } else {
                                                                mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            content6 = jsonPrimitive9.getContent();
                                            if (content6 == null) {
                                                strSubstringBefore = StringsKt.substringBefore(resource.getId(), ':', "");
                                                if (StringsKt.isBlank(strSubstringBefore)) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                if (z) {
                                                    content6 = strSubstringBefore;
                                                } else {
                                                    content6 = null;
                                                }
                                                if (content6 != null) {
                                                }
                                            }
                                            str = content6;
                                            if (attributes3 != null) {
                                                intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                if (intOrNull7 != null) {
                                                    iIntValue3 = intOrNull7.intValue();
                                                    i2 = iIntValue3;
                                                    obj = linkedHashMap.get(str);
                                                    if (obj == null) {
                                                        MutableDelta mutableDelta11117 = new MutableDelta(null, null, 3);
                                                        linkedHashMap.put(str, mutableDelta11117);
                                                        obj2 = mutableDelta11117;
                                                    } else {
                                                        obj2 = obj;
                                                    }
                                                    mutableDelta = (MutableDelta) obj2;
                                                    if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                        mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                    } else {
                                                        mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                    }
                                                }
                                            } else {
                                                jsonElement8 = (JsonElement) attributes3.get("anime_id");
                                                if (jsonElement8 != null) {
                                                    jsonPrimitive8 = JsonElementKt.getJsonPrimitive(jsonElement8);
                                                    if (jsonPrimitive8 != null) {
                                                        content7 = jsonPrimitive8.getContent();
                                                        if (content7 != null) {
                                                            intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                            if (intOrNull7 != null) {
                                                                iIntValue3 = intOrNull7.intValue();
                                                                i2 = iIntValue3;
                                                                obj = linkedHashMap.get(str);
                                                                if (obj == null) {
                                                                    MutableDelta mutableDelta11118 = new MutableDelta(null, null, 3);
                                                                    linkedHashMap.put(str, mutableDelta11118);
                                                                    obj2 = mutableDelta11118;
                                                                } else {
                                                                    obj2 = obj;
                                                                }
                                                                mutableDelta = (MutableDelta) obj2;
                                                                if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                                    mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                                } else {
                                                                    mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                                }
                                                            }
                                                        } else {
                                                            intOrNull8 = StringsKt.toIntOrNull(content7);
                                                            if (intOrNull8 != null) {
                                                                iIntValue3 = intOrNull8.intValue();
                                                            } else {
                                                                intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                                if (intOrNull7 != null) {
                                                                    iIntValue3 = intOrNull7.intValue();
                                                                }
                                                            }
                                                            i2 = iIntValue3;
                                                            obj = linkedHashMap.get(str);
                                                            if (obj == null) {
                                                                MutableDelta mutableDelta11119 = new MutableDelta(null, null, 3);
                                                                linkedHashMap.put(str, mutableDelta11119);
                                                                obj2 = mutableDelta11119;
                                                            } else {
                                                                obj2 = obj;
                                                            }
                                                            mutableDelta = (MutableDelta) obj2;
                                                            if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                                mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                            } else {
                                                                mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                            }
                                                        }
                                                    } else {
                                                        intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                        if (intOrNull7 != null) {
                                                            iIntValue3 = intOrNull7.intValue();
                                                            i2 = iIntValue3;
                                                            obj = linkedHashMap.get(str);
                                                            if (obj == null) {
                                                                MutableDelta mutableDelta111110 = new MutableDelta(null, null, 3);
                                                                linkedHashMap.put(str, mutableDelta111110);
                                                                obj2 = mutableDelta111110;
                                                            } else {
                                                                obj2 = obj;
                                                            }
                                                            mutableDelta = (MutableDelta) obj2;
                                                            if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                                mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                            } else {
                                                                mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                    if (intOrNull7 != null) {
                                                        iIntValue3 = intOrNull7.intValue();
                                                        i2 = iIntValue3;
                                                        obj = linkedHashMap.get(str);
                                                        if (obj == null) {
                                                            MutableDelta mutableDelta111111 = new MutableDelta(null, null, 3);
                                                            linkedHashMap.put(str, mutableDelta111111);
                                                            obj2 = mutableDelta111111;
                                                        } else {
                                                            obj2 = obj;
                                                        }
                                                        mutableDelta = (MutableDelta) obj2;
                                                        if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                            mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                        } else {
                                                            mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        strSubstringBefore = StringsKt.substringBefore(resource.getId(), ':', "");
                                        if (StringsKt.isBlank(strSubstringBefore)) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (z) {
                                            content6 = strSubstringBefore;
                                        } else {
                                            content6 = null;
                                        }
                                        if (content6 != null) {
                                            str = content6;
                                            if (attributes3 != null) {
                                                intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                if (intOrNull7 != null) {
                                                    iIntValue3 = intOrNull7.intValue();
                                                    i2 = iIntValue3;
                                                    obj = linkedHashMap.get(str);
                                                    if (obj == null) {
                                                        MutableDelta mutableDelta111112 = new MutableDelta(null, null, 3);
                                                        linkedHashMap.put(str, mutableDelta111112);
                                                        obj2 = mutableDelta111112;
                                                    } else {
                                                        obj2 = obj;
                                                    }
                                                    mutableDelta = (MutableDelta) obj2;
                                                    if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                        mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                    } else {
                                                        mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                    }
                                                }
                                            } else {
                                                jsonElement8 = (JsonElement) attributes3.get("anime_id");
                                                if (jsonElement8 != null) {
                                                    jsonPrimitive8 = JsonElementKt.getJsonPrimitive(jsonElement8);
                                                    if (jsonPrimitive8 != null) {
                                                        content7 = jsonPrimitive8.getContent();
                                                        if (content7 != null) {
                                                            intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                            if (intOrNull7 != null) {
                                                                iIntValue3 = intOrNull7.intValue();
                                                                i2 = iIntValue3;
                                                                obj = linkedHashMap.get(str);
                                                                if (obj == null) {
                                                                    MutableDelta mutableDelta111113 = new MutableDelta(null, null, 3);
                                                                    linkedHashMap.put(str, mutableDelta111113);
                                                                    obj2 = mutableDelta111113;
                                                                } else {
                                                                    obj2 = obj;
                                                                }
                                                                mutableDelta = (MutableDelta) obj2;
                                                                if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                                    mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                                } else {
                                                                    mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                                }
                                                            }
                                                        } else {
                                                            intOrNull8 = StringsKt.toIntOrNull(content7);
                                                            if (intOrNull8 != null) {
                                                                iIntValue3 = intOrNull8.intValue();
                                                            } else {
                                                                intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                                if (intOrNull7 != null) {
                                                                    iIntValue3 = intOrNull7.intValue();
                                                                }
                                                            }
                                                            i2 = iIntValue3;
                                                            obj = linkedHashMap.get(str);
                                                            if (obj == null) {
                                                                MutableDelta mutableDelta111114 = new MutableDelta(null, null, 3);
                                                                linkedHashMap.put(str, mutableDelta111114);
                                                                obj2 = mutableDelta111114;
                                                            } else {
                                                                obj2 = obj;
                                                            }
                                                            mutableDelta = (MutableDelta) obj2;
                                                            if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                                mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                            } else {
                                                                mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                            }
                                                        }
                                                    } else {
                                                        intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                        if (intOrNull7 != null) {
                                                            iIntValue3 = intOrNull7.intValue();
                                                            i2 = iIntValue3;
                                                            obj = linkedHashMap.get(str);
                                                            if (obj == null) {
                                                                MutableDelta mutableDelta111115 = new MutableDelta(null, null, 3);
                                                                linkedHashMap.put(str, mutableDelta111115);
                                                                obj2 = mutableDelta111115;
                                                            } else {
                                                                obj2 = obj;
                                                            }
                                                            mutableDelta = (MutableDelta) obj2;
                                                            if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                                mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                            } else {
                                                                mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                    if (intOrNull7 != null) {
                                                        iIntValue3 = intOrNull7.intValue();
                                                        i2 = iIntValue3;
                                                        obj = linkedHashMap.get(str);
                                                        if (obj == null) {
                                                            MutableDelta mutableDelta111116 = new MutableDelta(null, null, 3);
                                                            linkedHashMap.put(str, mutableDelta111116);
                                                            obj2 = mutableDelta111116;
                                                        } else {
                                                            obj2 = obj;
                                                        }
                                                        mutableDelta = (MutableDelta) obj2;
                                                        if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                            mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                        } else {
                                                            mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    strSubstringBefore = StringsKt.substringBefore(resource.getId(), ':', "");
                                    if (StringsKt.isBlank(strSubstringBefore)) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        content6 = strSubstringBefore;
                                    } else {
                                        content6 = null;
                                    }
                                    if (content6 != null) {
                                        str = content6;
                                        if (attributes3 != null) {
                                            intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                            if (intOrNull7 != null) {
                                                iIntValue3 = intOrNull7.intValue();
                                                i2 = iIntValue3;
                                                obj = linkedHashMap.get(str);
                                                if (obj == null) {
                                                    MutableDelta mutableDelta111117 = new MutableDelta(null, null, 3);
                                                    linkedHashMap.put(str, mutableDelta111117);
                                                    obj2 = mutableDelta111117;
                                                } else {
                                                    obj2 = obj;
                                                }
                                                mutableDelta = (MutableDelta) obj2;
                                                if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                    mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                } else {
                                                    mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                }
                                            }
                                        } else {
                                            jsonElement8 = (JsonElement) attributes3.get("anime_id");
                                            if (jsonElement8 != null) {
                                                jsonPrimitive8 = JsonElementKt.getJsonPrimitive(jsonElement8);
                                                if (jsonPrimitive8 != null) {
                                                    content7 = jsonPrimitive8.getContent();
                                                    if (content7 != null) {
                                                        intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                        if (intOrNull7 != null) {
                                                            iIntValue3 = intOrNull7.intValue();
                                                            i2 = iIntValue3;
                                                            obj = linkedHashMap.get(str);
                                                            if (obj == null) {
                                                                MutableDelta mutableDelta111118 = new MutableDelta(null, null, 3);
                                                                linkedHashMap.put(str, mutableDelta111118);
                                                                obj2 = mutableDelta111118;
                                                            } else {
                                                                obj2 = obj;
                                                            }
                                                            mutableDelta = (MutableDelta) obj2;
                                                            if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                                mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                            } else {
                                                                mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                            }
                                                        }
                                                    } else {
                                                        intOrNull8 = StringsKt.toIntOrNull(content7);
                                                        if (intOrNull8 != null) {
                                                            iIntValue3 = intOrNull8.intValue();
                                                        } else {
                                                            intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                            if (intOrNull7 != null) {
                                                                iIntValue3 = intOrNull7.intValue();
                                                            }
                                                        }
                                                        i2 = iIntValue3;
                                                        obj = linkedHashMap.get(str);
                                                        if (obj == null) {
                                                            MutableDelta mutableDelta111119 = new MutableDelta(null, null, 3);
                                                            linkedHashMap.put(str, mutableDelta111119);
                                                            obj2 = mutableDelta111119;
                                                        } else {
                                                            obj2 = obj;
                                                        }
                                                        mutableDelta = (MutableDelta) obj2;
                                                        if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                            mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                        } else {
                                                            mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                        }
                                                    }
                                                } else {
                                                    intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                    if (intOrNull7 != null) {
                                                        iIntValue3 = intOrNull7.intValue();
                                                        i2 = iIntValue3;
                                                        obj = linkedHashMap.get(str);
                                                        if (obj == null) {
                                                            MutableDelta mutableDelta1111110 = new MutableDelta(null, null, 3);
                                                            linkedHashMap.put(str, mutableDelta1111110);
                                                            obj2 = mutableDelta1111110;
                                                        } else {
                                                            obj2 = obj;
                                                        }
                                                        mutableDelta = (MutableDelta) obj2;
                                                        if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                            mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                        } else {
                                                            mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                        }
                                                    }
                                                }
                                            } else {
                                                intOrNull7 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                if (intOrNull7 != null) {
                                                    iIntValue3 = intOrNull7.intValue();
                                                    i2 = iIntValue3;
                                                    obj = linkedHashMap.get(str);
                                                    if (obj == null) {
                                                        MutableDelta mutableDelta1111111 = new MutableDelta(null, null, 3);
                                                        linkedHashMap.put(str, mutableDelta1111111);
                                                        obj2 = mutableDelta1111111;
                                                    } else {
                                                        obj2 = obj;
                                                    }
                                                    mutableDelta = (MutableDelta) obj2;
                                                    if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                        mutableDelta.getRemoved().add(Integer.valueOf(i2));
                                                    } else {
                                                        mutableDelta.getAdded().add(new ListItemDto(i2, attributes.getRecordedAt()));
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            continue;
                            continue;
                            continue;
                    }
                    attributes2 = resource.getAttributes();
                    if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                        if (Intrinsics.areEqual(resource.getType(), "anime-progress")) {
                            intOrNull = StringsKt.toIntOrNull(resource.getId());
                            if (intOrNull != null) {
                                int iIntValue10 = intOrNull.intValue();
                                ArrayList arrayList7 = arrayList3;
                                if (attributes2 == null) {
                                    recordedAt = attributes.getRecordedAt();
                                } else {
                                    jsonElement = (JsonElement) attributes2.get("deleted_at");
                                    if (jsonElement != null) {
                                        jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement);
                                        if (jsonPrimitive != null) {
                                            recordedAt = jsonPrimitive.getContent();
                                            if (recordedAt == null) {
                                                recordedAt = attributes.getRecordedAt();
                                            }
                                        } else {
                                            recordedAt = attributes.getRecordedAt();
                                        }
                                    } else {
                                        recordedAt = attributes.getRecordedAt();
                                    }
                                }
                                arrayList7.add(new ProgressDeletionDto(iIntValue10, recordedAt));
                            }
                        } else {
                            intOrNull2 = StringsKt.toIntOrNull(resource.getId());
                            if (intOrNull2 != null) {
                                arrayList2.add(Integer.valueOf(intOrNull2.intValue()));
                            }
                        }
                    } else if (attributes2 != null) {
                        if (Intrinsics.areEqual(resource.getType(), "anime-progress")) {
                            jsonElement2 = (JsonElement) attributes2.get("episode_id");
                            if (jsonElement2 != null) {
                                jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement2);
                                if (jsonPrimitive2 != null) {
                                    content = jsonPrimitive2.getContent();
                                    if (content != null) {
                                        intOrNull3 = StringsKt.toIntOrNull(content);
                                        if (intOrNull3 != null) {
                                            iIntValue = intOrNull3.intValue();
                                            i = iIntValue;
                                            arrayList4 = arrayList;
                                            jsonElement3 = (JsonElement) attributes2.get("anime_id");
                                            if (jsonElement3 != null) {
                                                jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement3);
                                                if (jsonPrimitive3 != null) {
                                                    content2 = jsonPrimitive3.getContent();
                                                    if (content2 != null) {
                                                        intOrNull4 = StringsKt.toIntOrNull(content2);
                                                        if (intOrNull4 != null) {
                                                            iIntValue2 = intOrNull4.intValue();
                                                            jsonElement4 = (JsonElement) attributes2.get("episode_number");
                                                            if (jsonElement4 != null) {
                                                                jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement4);
                                                                if (jsonPrimitive4 != null) {
                                                                    content3 = jsonPrimitive4.getContent();
                                                                    if (content3 != null) {
                                                                        intOrNull5 = StringsKt.toIntOrNull(content3);
                                                                        if (intOrNull5 != null) {
                                                                            int iIntValue11 = intOrNull5.intValue();
                                                                            jsonElement5 = (JsonElement) attributes2.get("position_ms");
                                                                            if (jsonElement5 != null) {
                                                                                jsonPrimitive7 = JsonElementKt.getJsonPrimitive(jsonElement5);
                                                                                if (jsonPrimitive7 != null) {
                                                                                    content5 = jsonPrimitive7.getContent();
                                                                                    if (content5 != null) {
                                                                                        longOrNull2 = StringsKt.toLongOrNull(content5);
                                                                                        if (longOrNull2 != null) {
                                                                                            jLongValue = longOrNull2.longValue();
                                                                                        } else {
                                                                                            jLongValue = 0;
                                                                                        }
                                                                                    } else {
                                                                                        jLongValue = 0;
                                                                                    }
                                                                                } else {
                                                                                    jLongValue = 0;
                                                                                }
                                                                            } else {
                                                                                jLongValue = 0;
                                                                            }
                                                                            jsonElement6 = (JsonElement) attributes2.get("duration_ms");
                                                                            if (jsonElement6 != null) {
                                                                                jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement6);
                                                                                if (jsonPrimitive6 != null) {
                                                                                    content4 = jsonPrimitive6.getContent();
                                                                                    if (content4 != null) {
                                                                                        longOrNull = StringsKt.toLongOrNull(content4);
                                                                                        if (longOrNull != null) {
                                                                                            jLongValue2 = longOrNull.longValue();
                                                                                        } else {
                                                                                            jLongValue2 = 0;
                                                                                        }
                                                                                    } else {
                                                                                        jLongValue2 = 0;
                                                                                    }
                                                                                } else {
                                                                                    jLongValue2 = 0;
                                                                                }
                                                                            } else {
                                                                                jLongValue2 = 0;
                                                                            }
                                                                            jsonElement7 = (JsonElement) attributes2.get("completed");
                                                                            if (jsonElement7 != null) {
                                                                                jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement7);
                                                                                if (jsonPrimitive5 != null) {
                                                                                    booleanOrNull = JsonElementKt.getBooleanOrNull(jsonPrimitive5);
                                                                                    if (booleanOrNull != null) {
                                                                                        zBooleanValue = booleanOrNull.booleanValue();
                                                                                    } else {
                                                                                        zBooleanValue = false;
                                                                                    }
                                                                                } else {
                                                                                    zBooleanValue = false;
                                                                                }
                                                                            } else {
                                                                                zBooleanValue = false;
                                                                            }
                                                                            long j5 = jLongValue;
                                                                            arrayList4.add(new WatchProgressDto(i, iIntValue2, iIntValue11, j5, jLongValue2, zBooleanValue, attributes.getRecordedAt()));
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            intOrNull6 = StringsKt.toIntOrNull(resource.getId());
                            if (intOrNull6 != null) {
                                iIntValue = intOrNull6.intValue();
                                i = iIntValue;
                                arrayList4 = arrayList;
                                jsonElement3 = (JsonElement) attributes2.get("anime_id");
                                if (jsonElement3 != null) {
                                    jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement3);
                                    if (jsonPrimitive3 != null) {
                                        content2 = jsonPrimitive3.getContent();
                                        if (content2 != null) {
                                            intOrNull4 = StringsKt.toIntOrNull(content2);
                                            if (intOrNull4 != null) {
                                                iIntValue2 = intOrNull4.intValue();
                                                jsonElement4 = (JsonElement) attributes2.get("episode_number");
                                                if (jsonElement4 != null) {
                                                    jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement4);
                                                    if (jsonPrimitive4 != null) {
                                                        content3 = jsonPrimitive4.getContent();
                                                        if (content3 != null) {
                                                            intOrNull5 = StringsKt.toIntOrNull(content3);
                                                            if (intOrNull5 != null) {
                                                                int iIntValue12 = intOrNull5.intValue();
                                                                jsonElement5 = (JsonElement) attributes2.get("position_ms");
                                                                if (jsonElement5 != null) {
                                                                    jsonPrimitive7 = JsonElementKt.getJsonPrimitive(jsonElement5);
                                                                    if (jsonPrimitive7 != null) {
                                                                        content5 = jsonPrimitive7.getContent();
                                                                        if (content5 != null) {
                                                                            longOrNull2 = StringsKt.toLongOrNull(content5);
                                                                            if (longOrNull2 != null) {
                                                                                jLongValue = longOrNull2.longValue();
                                                                            } else {
                                                                                jLongValue = 0;
                                                                            }
                                                                        } else {
                                                                            jLongValue = 0;
                                                                        }
                                                                    } else {
                                                                        jLongValue = 0;
                                                                    }
                                                                } else {
                                                                    jLongValue = 0;
                                                                }
                                                                jsonElement6 = (JsonElement) attributes2.get("duration_ms");
                                                                if (jsonElement6 != null) {
                                                                    jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement6);
                                                                    if (jsonPrimitive6 != null) {
                                                                        content4 = jsonPrimitive6.getContent();
                                                                        if (content4 != null) {
                                                                            longOrNull = StringsKt.toLongOrNull(content4);
                                                                            if (longOrNull != null) {
                                                                                jLongValue2 = longOrNull.longValue();
                                                                            } else {
                                                                                jLongValue2 = 0;
                                                                            }
                                                                        } else {
                                                                            jLongValue2 = 0;
                                                                        }
                                                                    } else {
                                                                        jLongValue2 = 0;
                                                                    }
                                                                } else {
                                                                    jLongValue2 = 0;
                                                                }
                                                                jsonElement7 = (JsonElement) attributes2.get("completed");
                                                                if (jsonElement7 != null) {
                                                                    jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement7);
                                                                    if (jsonPrimitive5 != null) {
                                                                        booleanOrNull = JsonElementKt.getBooleanOrNull(jsonPrimitive5);
                                                                        if (booleanOrNull != null) {
                                                                            zBooleanValue = booleanOrNull.booleanValue();
                                                                        } else {
                                                                            zBooleanValue = false;
                                                                        }
                                                                    } else {
                                                                        zBooleanValue = false;
                                                                    }
                                                                } else {
                                                                    zBooleanValue = false;
                                                                }
                                                                long j6 = jLongValue;
                                                                arrayList4.add(new WatchProgressDto(i, iIntValue2, iIntValue12, j6, jLongValue2, zBooleanValue, attributes.getRecordedAt()));
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return new SyncListsDeltaDto(toLegacyDelta$delta(linkedHashMap, "favorites"), toLegacyDelta$delta(linkedHashMap, "watching"), toLegacyDelta$delta(linkedHashMap, "viewed"), toLegacyDelta$delta(linkedHashMap, "watch_later"), arrayList, arrayList2, arrayList3, apiAccountChangesDto3.getMeta().getNextCursor(), apiAccountChangesDto3.getMeta().getHasMore());
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object restoreFromApp(String token, ReverseSyncPayload payload, Continuation<? super Unit> continuation) {
        C01201 c01201;
        KType kTypeTypeOf;
        if (continuation instanceof C01201) {
            C01201 c01202 = (C01201) continuation;
            c01201 = c01202;
            if ((c01202.label & Integer.MIN_VALUE) != 0) {
                c01201.label -= Integer.MIN_VALUE;
            } else {
                c01201 = new C01201(continuation);
            }
        } else {
            c01201 = new C01201(continuation);
        }
        Object $result = c01201.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01201.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                List $this$restoreFromApp_u24lambda_u240 = CollectionsKt.createListBuilder();
                for (ReverseSyncListItem it : payload.getFavorites()) {
                    $this$restoreFromApp_u24lambda_u240.add(new ApiRestoreListItemDto("favorites", it.getId()));
                }
                for (ReverseSyncListItem it2 : payload.getViews()) {
                    $this$restoreFromApp_u24lambda_u240.add(new ApiRestoreListItemDto("viewed", it2.getId()));
                }
                for (ReverseSyncListItem it3 : payload.getWatching()) {
                    $this$restoreFromApp_u24lambda_u240.add(new ApiRestoreListItemDto("watching", it3.getId()));
                }
                for (ReverseSyncListItem it4 : payload.getWatchlater()) {
                    $this$restoreFromApp_u24lambda_u240.add(new ApiRestoreListItemDto("watch_later", it4.getId()));
                }
                List lists = CollectionsKt.build($this$restoreFromApp_u24lambda_u240);
                HttpClient $this$put$iv = this.client;
                HttpMessageBuilder httpRequestBuilder = new HttpRequestBuilder();
                httpRequestBuilder.setMethod(HttpMethod.Put);
                HttpRequestKt.url(httpRequestBuilder, "https://apiv2.kawaiianimes.app/api/me/library");
                UtilsKt.header(httpRequestBuilder, "Authorization", "Bearer " + token);
                HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
                Iterable $this$map$iv = payload.getProgress();
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    ReverseSyncProgress progress = (ReverseSyncProgress) item$iv$iv;
                    destination$iv$iv.add(new ApiRestoreProgressDto(progress.getEpisodeId(), progress.getAnimeId(), String.valueOf(progress.getEpisodeNumber()), progress.getPositionMs(), progress.getDurationMs(), progress.getCompleted()));
                }
                Object body$iv = new ApiRestoreLibraryRequestDto(lists, (List) destination$iv$iv);
                httpRequestBuilder.setBody(body$iv);
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ApiRestoreLibraryRequestDto.class);
                try {
                    kTypeTypeOf = Reflection.typeOf(ApiRestoreLibraryRequestDto.class);
                } catch (Throwable unused) {
                    kTypeTypeOf = null;
                }
                httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass, false, kTypeTypeOf));
                httpRequestBuilder.setMethod(HttpMethod.Put);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, $this$put$iv);
                C01201 c01203 = c01201;
                c01203.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01201.L$1 = SpillingKt.nullOutSpilledVariable(payload);
                c01201.L$2 = SpillingKt.nullOutSpilledVariable(lists);
                c01201.L$3 = SpillingKt.nullOutSpilledVariable($this$put$iv);
                c01201.L$4 = SpillingKt.nullOutSpilledVariable("https://apiv2.kawaiianimes.app/api/me/library");
                c01201.L$5 = SpillingKt.nullOutSpilledVariable($this$put$iv);
                c01201.L$6 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01201.L$7 = SpillingKt.nullOutSpilledVariable($this$put$iv);
                c01201.L$8 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01201.label = 1;
                if (httpStatement.execute(c01203) == coroutine_suspended) {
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

    public final Object addFavorite$3a0a37ce(String token, int animeId, Continuation<? super String> continuation) {
        return addToList(token, "favorites", animeId, continuation);
    }

    public final Object removeFavorite$3a0a37ce(String token, int animeId, Continuation<? super Unit> continuation) {
        Object objRemoveFromList = removeFromList(token, "favorites", animeId, continuation);
        return objRemoveFromList == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRemoveFromList : Unit.INSTANCE;
    }

    public final Object addView$3a0a37ce(String token, int animeId, Continuation<? super String> continuation) {
        return addToList(token, "viewed", animeId, continuation);
    }

    public final Object removeView$3a0a37ce(String token, int animeId, Continuation<? super Unit> continuation) {
        Object objRemoveFromList = removeFromList(token, "viewed", animeId, continuation);
        return objRemoveFromList == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRemoveFromList : Unit.INSTANCE;
    }

    public final Object addWatching$3a0a37ce(String token, int animeId, Continuation<? super String> continuation) {
        return addToList(token, "watching", animeId, continuation);
    }

    public final Object removeWatching$3a0a37ce(String token, int animeId, Continuation<? super Unit> continuation) {
        Object objRemoveFromList = removeFromList(token, "watching", animeId, continuation);
        return objRemoveFromList == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRemoveFromList : Unit.INSTANCE;
    }

    public final Object addWatchlater$3a0a37ce(String token, int animeId, Continuation<? super String> continuation) {
        return addToList(token, "watch_later", animeId, continuation);
    }

    public final Object removeWatchlater$3a0a37ce(String token, int animeId, Continuation<? super Unit> continuation) {
        Object objRemoveFromList = removeFromList(token, "watch_later", animeId, continuation);
        return objRemoveFromList == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRemoveFromList : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:22:0x0226  */
    /* JADX WARN: Code duplicated, block: B:24:0x0237  */
    /* JADX WARN: Code duplicated, block: B:26:0x0245  */
    /* JADX WARN: Code duplicated, block: B:27:0x0249  */
    /* JADX WARN: Code duplicated, block: B:29:0x024d  */
    /* JADX WARN: Code duplicated, block: B:31:0x025e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    private final Object addToList(String token, String list, int animeId, Continuation<? super String> continuation) {
        Continuation<? super String> continuation2;
        Continuation<? super String> c01051;
        Object objDecodeDocument;
        KawaiiApiService kawaiiApiService;
        Object objExecute;
        Long longOrNull;
        long epoch;
        boolean z;
        if (continuation instanceof C01051) {
            Continuation<? super String> continuation3 = (C01051) continuation;
            c01051 = continuation3;
            if ((continuation3.label & Integer.MIN_VALUE) != 0) {
                c01051.label -= Integer.MIN_VALUE;
            } else {
                continuation2 = continuation;
                c01051 = new C01051(continuation2);
            }
        } else {
            continuation2 = continuation;
            c01051 = new C01051(continuation2);
        }
        Object $result = c01051.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01051.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                HttpClient $this$put$iv = this.client;
                String urlString$iv = "https://apiv2.kawaiianimes.app/api/me/lists/" + list + "/" + animeId;
                kawaiiApiService = this;
                HttpMessageBuilder httpRequestBuilder = new HttpRequestBuilder();
                httpRequestBuilder.setMethod(HttpMethod.Put);
                HttpRequestKt.url(httpRequestBuilder, urlString$iv);
                UtilsKt.header(httpRequestBuilder, "Authorization", "Bearer " + token);
                httpRequestBuilder.setMethod(HttpMethod.Put);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, $this$put$iv);
                Continuation<? super String> continuation4 = c01051;
                continuation4.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01051.L$1 = SpillingKt.nullOutSpilledVariable(list);
                c01051.L$2 = SpillingKt.nullOutSpilledVariable($this$put$iv);
                c01051.L$3 = SpillingKt.nullOutSpilledVariable(urlString$iv);
                c01051.L$4 = SpillingKt.nullOutSpilledVariable($this$put$iv);
                c01051.L$5 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01051.L$6 = SpillingKt.nullOutSpilledVariable($this$put$iv);
                c01051.L$7 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01051.L$8$5f790d9c = kawaiiApiService;
                c01051.I$0 = animeId;
                c01051.label = 1;
                objExecute = httpStatement.execute(continuation4);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                KSerializer<ApiLibraryMutationDto> kSerializerSerializer = ApiLibraryMutationDto.INSTANCE.serializer();
                continuation2 = c01051;
                continuation2.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01051.L$1 = SpillingKt.nullOutSpilledVariable(list);
                c01051.L$2 = null;
                c01051.L$3 = null;
                c01051.L$4 = null;
                c01051.L$5 = null;
                c01051.L$6 = null;
                c01051.L$7 = null;
                c01051.L$8$5f790d9c = null;
                c01051.I$0 = animeId;
                c01051.label = 2;
                objDecodeDocument = kawaiiApiService.decodeDocument((HttpResponse) objExecute, kSerializerSerializer, continuation2);
                if (objDecodeDocument == coroutine_suspended) {
                    return coroutine_suspended;
                }
                longOrNull = StringsKt.toLongOrNull(((ApiLibraryMutationDto) ((ApiDocument) objDecodeDocument).getData()).getRevision());
                if (longOrNull == null) {
                    throw new IllegalArgumentException("Missing server revision".toString());
                }
                epoch = longOrNull.longValue();
                if (epoch >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return TimeProviderKt.formatUtcMillis(epoch * 1000);
                }
                throw new IllegalArgumentException("Invalid server revision".toString());
            case 1:
                animeId = c01051.I$0;
                kawaiiApiService = c01051.L$8$5f790d9c;
                list = (String) c01051.L$1;
                token = (String) c01051.L$0;
                ResultKt.throwOnFailure($result);
                objExecute = $result;
                KSerializer<ApiLibraryMutationDto> kSerializerSerializer2 = ApiLibraryMutationDto.INSTANCE.serializer();
                continuation2 = c01051;
                continuation2.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01051.L$1 = SpillingKt.nullOutSpilledVariable(list);
                c01051.L$2 = null;
                c01051.L$3 = null;
                c01051.L$4 = null;
                c01051.L$5 = null;
                c01051.L$6 = null;
                c01051.L$7 = null;
                c01051.L$8$5f790d9c = null;
                c01051.I$0 = animeId;
                c01051.label = 2;
                objDecodeDocument = kawaiiApiService.decodeDocument((HttpResponse) objExecute, kSerializerSerializer2, continuation2);
                if (objDecodeDocument == coroutine_suspended) {
                    return coroutine_suspended;
                }
                longOrNull = StringsKt.toLongOrNull(((ApiLibraryMutationDto) ((ApiDocument) objDecodeDocument).getData()).getRevision());
                if (longOrNull == null) {
                    throw new IllegalArgumentException("Missing server revision".toString());
                }
                epoch = longOrNull.longValue();
                if (epoch >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    throw new IllegalArgumentException("Invalid server revision".toString());
                }
                return TimeProviderKt.formatUtcMillis(epoch * 1000);
            case 2:
                int i = c01051.I$0;
                ResultKt.throwOnFailure($result);
                objDecodeDocument = $result;
                longOrNull = StringsKt.toLongOrNull(((ApiLibraryMutationDto) ((ApiDocument) objDecodeDocument).getData()).getRevision());
                if (longOrNull == null) {
                    throw new IllegalArgumentException("Missing server revision".toString());
                }
                epoch = longOrNull.longValue();
                if (epoch >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    throw new IllegalArgumentException("Invalid server revision".toString());
                }
                return TimeProviderKt.formatUtcMillis(epoch * 1000);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    private final Object removeFromList(String token, String list, int animeId, Continuation<? super Unit> continuation) {
        C01171 c01171;
        if (continuation instanceof C01171) {
            C01171 c01172 = (C01171) continuation;
            c01171 = c01172;
            if ((c01172.label & Integer.MIN_VALUE) != 0) {
                c01171.label -= Integer.MIN_VALUE;
            } else {
                c01171 = new C01171(continuation);
            }
        } else {
            c01171 = new C01171(continuation);
        }
        Object $result = c01171.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01171.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                HttpClient $this$delete$iv = this.client;
                String urlString$iv = "https://apiv2.kawaiianimes.app/api/me/lists/" + list + "/" + animeId;
                HttpMessageBuilder httpRequestBuilder = new HttpRequestBuilder();
                httpRequestBuilder.setMethod(HttpMethod.Delete);
                HttpRequestKt.url(httpRequestBuilder, urlString$iv);
                UtilsKt.header(httpRequestBuilder, "Authorization", "Bearer " + token);
                httpRequestBuilder.setMethod(HttpMethod.Delete);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, $this$delete$iv);
                C01171 c01173 = c01171;
                c01173.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01171.L$1 = SpillingKt.nullOutSpilledVariable(list);
                c01171.L$2 = SpillingKt.nullOutSpilledVariable($this$delete$iv);
                c01171.L$3 = SpillingKt.nullOutSpilledVariable(urlString$iv);
                c01171.L$4 = SpillingKt.nullOutSpilledVariable($this$delete$iv);
                c01171.L$5 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01171.L$6 = SpillingKt.nullOutSpilledVariable($this$delete$iv);
                c01171.L$7 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01171.I$0 = animeId;
                c01171.label = 1;
                if (httpStatement.execute(c01173) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                int i = c01171.I$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:29:0x0313  */
    /* JADX WARN: Code duplicated, block: B:31:0x0322  */
    /* JADX WARN: Code duplicated, block: B:33:0x0331  */
    /* JADX WARN: Code duplicated, block: B:34:0x0335  */
    /* JADX WARN: Code duplicated, block: B:36:0x0339  */
    /* JADX WARN: Code duplicated, block: B:38:0x0348  */
    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    public final Object updateProgress(String token, int episodeId, int animeId, int episodeNumber, long positionMs, long durationMs, boolean completed, String updatedAt, Continuation<? super WatchProgress> continuation) {
        C01291 c01291;
        Object objDecodeDocument;
        KawaiiApiService kawaiiApiService;
        Object objExecute;
        ApiLibraryProgressDto p;
        boolean z;
        KType kTypeTypeOf;
        if (continuation instanceof C01291) {
            C01291 c01292 = (C01291) continuation;
            c01291 = c01292;
            if ((c01292.label & Integer.MIN_VALUE) != 0) {
                c01291.label -= Integer.MIN_VALUE;
            } else {
                c01291 = new C01291(continuation);
            }
        } else {
            c01291 = new C01291(continuation);
        }
        Object $result = c01291.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01291.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                HttpClient $this$put$iv = this.client;
                kawaiiApiService = this;
                HttpMessageBuilder httpRequestBuilder = new HttpRequestBuilder();
                httpRequestBuilder.setMethod(HttpMethod.Put);
                HttpRequestKt.url(httpRequestBuilder, "https://apiv2.kawaiianimes.app/api/me/progress");
                UtilsKt.header(httpRequestBuilder, "Authorization", "Bearer " + token);
                HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
                Object body$iv = new ApiRestoreProgressDto(episodeId, animeId, String.valueOf(episodeNumber), positionMs, durationMs, completed);
                httpRequestBuilder.setBody(body$iv);
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ApiRestoreProgressDto.class);
                try {
                    kTypeTypeOf = Reflection.typeOf(ApiRestoreProgressDto.class);
                    break;
                } catch (Throwable unused) {
                    kTypeTypeOf = null;
                }
                httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass, false, kTypeTypeOf));
                httpRequestBuilder.setMethod(HttpMethod.Put);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, $this$put$iv);
                C01291 c01293 = c01291;
                c01293.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01291.L$1 = SpillingKt.nullOutSpilledVariable(updatedAt);
                c01291.L$2 = SpillingKt.nullOutSpilledVariable($this$put$iv);
                c01291.L$3 = SpillingKt.nullOutSpilledVariable("https://apiv2.kawaiianimes.app/api/me/progress");
                c01291.L$4 = SpillingKt.nullOutSpilledVariable($this$put$iv);
                c01291.L$5 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01291.L$6 = SpillingKt.nullOutSpilledVariable($this$put$iv);
                c01291.L$7 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01291.L$8$5f790d9c = kawaiiApiService;
                c01291.I$0 = episodeId;
                c01291.I$1 = animeId;
                c01291.I$2 = episodeNumber;
                c01291.J$0 = positionMs;
                c01291.J$1 = durationMs;
                c01291.Z$0 = completed;
                c01291.label = 1;
                objExecute = httpStatement.execute(c01293);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                KSerializer<ApiLibraryMutationDto> kSerializerSerializer = ApiLibraryMutationDto.INSTANCE.serializer();
                C01291 c01294 = c01291;
                c01294.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01291.L$1 = SpillingKt.nullOutSpilledVariable(updatedAt);
                c01291.L$2 = null;
                c01291.L$3 = null;
                c01291.L$4 = null;
                c01291.L$5 = null;
                c01291.L$6 = null;
                c01291.L$7 = null;
                c01291.L$8$5f790d9c = null;
                c01291.I$0 = episodeId;
                c01291.I$1 = animeId;
                c01291.I$2 = episodeNumber;
                c01291.J$0 = positionMs;
                c01291.J$1 = durationMs;
                c01291.Z$0 = completed;
                c01291.label = 2;
                objDecodeDocument = kawaiiApiService.decodeDocument((HttpResponse) objExecute, kSerializerSerializer, c01294);
                if (objDecodeDocument == coroutine_suspended) {
                    return coroutine_suspended;
                }
                p = ((ApiLibraryMutationDto) ((ApiDocument) objDecodeDocument).getData()).getProgress();
                if (p == null) {
                    throw new IllegalArgumentException("Missing confirmed server progress".toString());
                }
                if (StringsKt.isBlank(p.getUpdatedAt())) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    return new WatchProgress(Integer.parseInt(p.getEpisodeId()), Integer.parseInt(p.getAnimeId()), Integer.parseInt(p.getEpisodeNumber()), p.getPositionMs(), p.getDurationMs(), p.getCompleted(), p.getUpdatedAt());
                }
                throw new IllegalArgumentException("Missing server timestamp".toString());
            case 1:
                completed = c01291.Z$0;
                durationMs = c01291.J$1;
                positionMs = c01291.J$0;
                episodeNumber = c01291.I$2;
                animeId = c01291.I$1;
                episodeId = c01291.I$0;
                kawaiiApiService = c01291.L$8$5f790d9c;
                updatedAt = (String) c01291.L$1;
                token = (String) c01291.L$0;
                ResultKt.throwOnFailure($result);
                objExecute = $result;
                KSerializer<ApiLibraryMutationDto> kSerializerSerializer2 = ApiLibraryMutationDto.INSTANCE.serializer();
                C01291 c01295 = c01291;
                c01295.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01291.L$1 = SpillingKt.nullOutSpilledVariable(updatedAt);
                c01291.L$2 = null;
                c01291.L$3 = null;
                c01291.L$4 = null;
                c01291.L$5 = null;
                c01291.L$6 = null;
                c01291.L$7 = null;
                c01291.L$8$5f790d9c = null;
                c01291.I$0 = episodeId;
                c01291.I$1 = animeId;
                c01291.I$2 = episodeNumber;
                c01291.J$0 = positionMs;
                c01291.J$1 = durationMs;
                c01291.Z$0 = completed;
                c01291.label = 2;
                objDecodeDocument = kawaiiApiService.decodeDocument((HttpResponse) objExecute, kSerializerSerializer2, c01295);
                if (objDecodeDocument == coroutine_suspended) {
                    return coroutine_suspended;
                }
                p = ((ApiLibraryMutationDto) ((ApiDocument) objDecodeDocument).getData()).getProgress();
                if (p == null) {
                    throw new IllegalArgumentException("Missing confirmed server progress".toString());
                }
                if (StringsKt.isBlank(p.getUpdatedAt())) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    throw new IllegalArgumentException("Missing server timestamp".toString());
                }
                return new WatchProgress(Integer.parseInt(p.getEpisodeId()), Integer.parseInt(p.getAnimeId()), Integer.parseInt(p.getEpisodeNumber()), p.getPositionMs(), p.getDurationMs(), p.getCompleted(), p.getUpdatedAt());
            case 2:
                boolean z2 = c01291.Z$0;
                long j = c01291.J$1;
                long j2 = c01291.J$0;
                int i = c01291.I$2;
                int i2 = c01291.I$1;
                int i3 = c01291.I$0;
                ResultKt.throwOnFailure($result);
                objDecodeDocument = $result;
                p = ((ApiLibraryMutationDto) ((ApiDocument) objDecodeDocument).getData()).getProgress();
                if (p == null) {
                    throw new IllegalArgumentException("Missing confirmed server progress".toString());
                }
                if (StringsKt.isBlank(p.getUpdatedAt())) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    throw new IllegalArgumentException("Missing server timestamp".toString());
                }
                return new WatchProgress(Integer.parseInt(p.getEpisodeId()), Integer.parseInt(p.getAnimeId()), Integer.parseInt(p.getEpisodeNumber()), p.getPositionMs(), p.getDurationMs(), p.getCompleted(), p.getUpdatedAt());
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object deleteAnimeProgress(String token, int animeId, Continuation<? super Unit> continuation) {
        C01081 c01081;
        if (continuation instanceof C01081) {
            C01081 c01082 = (C01081) continuation;
            c01081 = c01082;
            if ((c01082.label & Integer.MIN_VALUE) != 0) {
                c01081.label -= Integer.MIN_VALUE;
            } else {
                c01081 = new C01081(continuation);
            }
        } else {
            c01081 = new C01081(continuation);
        }
        Object $result = c01081.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01081.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                HttpClient $this$delete$iv = this.client;
                String urlString$iv = "https://apiv2.kawaiianimes.app/api/me/progress/animes/" + animeId;
                HttpMessageBuilder httpRequestBuilder = new HttpRequestBuilder();
                httpRequestBuilder.setMethod(HttpMethod.Delete);
                HttpRequestKt.url(httpRequestBuilder, urlString$iv);
                UtilsKt.header(httpRequestBuilder, "Authorization", "Bearer " + token);
                httpRequestBuilder.setMethod(HttpMethod.Delete);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, $this$delete$iv);
                C01081 c01083 = c01081;
                c01083.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01081.L$1 = SpillingKt.nullOutSpilledVariable($this$delete$iv);
                c01081.L$2 = SpillingKt.nullOutSpilledVariable(urlString$iv);
                c01081.L$3 = SpillingKt.nullOutSpilledVariable($this$delete$iv);
                c01081.L$4 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01081.L$5 = SpillingKt.nullOutSpilledVariable($this$delete$iv);
                c01081.L$6 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01081.I$0 = animeId;
                c01081.label = 1;
                if (httpStatement.execute(c01083) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                int i = c01081.I$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object getPointsStatus(String token, Continuation<? super PointsResponseDto> continuation) {
        C01111 c01111;
        Object objDecodeDocument;
        KawaiiApiService kawaiiApiService;
        Object objExecute;
        if (continuation instanceof C01111) {
            C01111 c01112 = (C01111) continuation;
            c01111 = c01112;
            if ((c01112.label & Integer.MIN_VALUE) != 0) {
                c01111.label -= Integer.MIN_VALUE;
            } else {
                c01111 = new C01111(continuation);
            }
        } else {
            c01111 = new C01111(continuation);
        }
        Object $result = c01111.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01111.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                HttpClient $this$get$iv = this.client;
                kawaiiApiService = this;
                HttpMessageBuilder httpRequestBuilder = new HttpRequestBuilder();
                HttpRequestKt.url(httpRequestBuilder, "https://apiv2.kawaiianimes.app/api/me/points");
                UtilsKt.header(httpRequestBuilder, "Authorization", "Bearer " + token);
                httpRequestBuilder.setMethod(HttpMethod.Get);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, $this$get$iv);
                C01111 c01113 = c01111;
                c01113.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01111.L$1 = SpillingKt.nullOutSpilledVariable($this$get$iv);
                c01111.L$2 = SpillingKt.nullOutSpilledVariable("https://apiv2.kawaiianimes.app/api/me/points");
                c01111.L$3 = SpillingKt.nullOutSpilledVariable($this$get$iv);
                c01111.L$4 = SpillingKt.nullOutSpilledVariable($this$get$iv);
                c01111.L$5 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01111.L$6 = SpillingKt.nullOutSpilledVariable($this$get$iv);
                c01111.L$7 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01111.L$8$5f790d9c = kawaiiApiService;
                c01111.label = 1;
                objExecute = httpStatement.execute(c01113);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                KSerializer<ApiPointWalletDto> kSerializerSerializer = ApiPointWalletDto.INSTANCE.serializer();
                C01111 c01114 = c01111;
                c01114.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01111.L$1 = null;
                c01111.L$2 = null;
                c01111.L$3 = null;
                c01111.L$4 = null;
                c01111.L$5 = null;
                c01111.L$6 = null;
                c01111.L$7 = null;
                c01111.L$8$5f790d9c = null;
                c01111.label = 2;
                objDecodeDocument = kawaiiApiService.decodeDocument((HttpResponse) objExecute, kSerializerSerializer, c01114);
                if (objDecodeDocument == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return toLegacy((ApiPointWalletDto) ((ApiDocument) objDecodeDocument).getData());
            case 1:
                kawaiiApiService = c01111.L$8$5f790d9c;
                token = (String) c01111.L$0;
                ResultKt.throwOnFailure($result);
                objExecute = $result;
                KSerializer<ApiPointWalletDto> kSerializerSerializer2 = ApiPointWalletDto.INSTANCE.serializer();
                C01111 c01115 = c01111;
                c01115.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01111.L$1 = null;
                c01111.L$2 = null;
                c01111.L$3 = null;
                c01111.L$4 = null;
                c01111.L$5 = null;
                c01111.L$6 = null;
                c01111.L$7 = null;
                c01111.L$8$5f790d9c = null;
                c01111.label = 2;
                objDecodeDocument = kawaiiApiService.decodeDocument((HttpResponse) objExecute, kSerializerSerializer2, c01115);
                if (objDecodeDocument == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return toLegacy((ApiPointWalletDto) ((ApiDocument) objDecodeDocument).getData());
            case 2:
                ResultKt.throwOnFailure($result);
                objDecodeDocument = $result;
                return toLegacy((ApiPointWalletDto) ((ApiDocument) objDecodeDocument).getData());
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x01af  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object spendPoint(String token, Continuation<? super PointsResponseDto> continuation) {
        C01241 c01241;
        Object objDecodeDocument;
        KawaiiApiService kawaiiApiService;
        Object objExecute;
        if (continuation instanceof C01241) {
            C01241 c01242 = (C01241) continuation;
            c01241 = c01242;
            if ((c01242.label & Integer.MIN_VALUE) != 0) {
                c01241.label -= Integer.MIN_VALUE;
            } else {
                c01241 = new C01241(continuation);
            }
        } else {
            c01241 = new C01241(continuation);
        }
        Object $result = c01241.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01241.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                HttpClient $this$post$iv = this.client;
                kawaiiApiService = this;
                HttpMessageBuilder httpRequestBuilder = new HttpRequestBuilder();
                httpRequestBuilder.setMethod(HttpMethod.Post);
                HttpRequestKt.url(httpRequestBuilder, "https://apiv2.kawaiianimes.app/api/me/points/spends");
                UtilsKt.header(httpRequestBuilder, "Authorization", "Bearer " + token);
                httpRequestBuilder.setMethod(HttpMethod.Post);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, $this$post$iv);
                C01241 c01243 = c01241;
                c01243.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01241.L$1 = SpillingKt.nullOutSpilledVariable($this$post$iv);
                c01241.L$2 = SpillingKt.nullOutSpilledVariable("https://apiv2.kawaiianimes.app/api/me/points/spends");
                c01241.L$3 = SpillingKt.nullOutSpilledVariable($this$post$iv);
                c01241.L$4 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01241.L$5 = SpillingKt.nullOutSpilledVariable($this$post$iv);
                c01241.L$6 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01241.L$7$5f790d9c = kawaiiApiService;
                c01241.label = 1;
                objExecute = httpStatement.execute(c01243);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                KSerializer<ApiPointWalletDto> kSerializerSerializer = ApiPointWalletDto.INSTANCE.serializer();
                C01241 c01244 = c01241;
                c01244.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01241.L$1 = null;
                c01241.L$2 = null;
                c01241.L$3 = null;
                c01241.L$4 = null;
                c01241.L$5 = null;
                c01241.L$6 = null;
                c01241.L$7$5f790d9c = null;
                c01241.label = 2;
                objDecodeDocument = kawaiiApiService.decodeDocument((HttpResponse) objExecute, kSerializerSerializer, c01244);
                if (objDecodeDocument == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return toLegacy((ApiPointWalletDto) ((ApiDocument) objDecodeDocument).getData());
            case 1:
                kawaiiApiService = c01241.L$7$5f790d9c;
                token = (String) c01241.L$0;
                ResultKt.throwOnFailure($result);
                objExecute = $result;
                KSerializer<ApiPointWalletDto> kSerializerSerializer2 = ApiPointWalletDto.INSTANCE.serializer();
                C01241 c01245 = c01241;
                c01245.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01241.L$1 = null;
                c01241.L$2 = null;
                c01241.L$3 = null;
                c01241.L$4 = null;
                c01241.L$5 = null;
                c01241.L$6 = null;
                c01241.L$7$5f790d9c = null;
                c01241.label = 2;
                objDecodeDocument = kawaiiApiService.decodeDocument((HttpResponse) objExecute, kSerializerSerializer2, c01245);
                if (objDecodeDocument == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return toLegacy((ApiPointWalletDto) ((ApiDocument) objDecodeDocument).getData());
            case 2:
                ResultKt.throwOnFailure($result);
                objDecodeDocument = $result;
                return toLegacy((ApiPointWalletDto) ((ApiDocument) objDecodeDocument).getData());
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final AuthResponseDto toLegacy(ApiSessionResource $this$toLegacy) {
        return toLegacy($this$toLegacy.getAttributes());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    private final <T> Object decodeDocument(HttpResponse $this$decodeDocument, KSerializer<T> kSerializer, Continuation<? super ApiDocument<T>> continuation) {
        C01071 c01071;
        DeserializationStrategy deserializationStrategy;
        Json json;
        Object objBodyAsText$default;
        if (continuation instanceof C01071) {
            C01071 c01072 = (C01071) continuation;
            c01071 = c01072;
            if ((c01072.label & Integer.MIN_VALUE) != 0) {
                c01071.label -= Integer.MIN_VALUE;
            } else {
                c01071 = new C01071(continuation);
            }
        } else {
            c01071 = new C01071(continuation);
        }
        Object $result = c01071.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01071.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Json json2 = lenientJson;
                deserializationStrategy = (DeserializationStrategy) ApiDocument.INSTANCE.serializer(kSerializer);
                json = json2;
                c01071.L$0 = SpillingKt.nullOutSpilledVariable($this$decodeDocument);
                c01071.L$1 = SpillingKt.nullOutSpilledVariable(kSerializer);
                c01071.L$2$5f790d9c = json;
                c01071.L$3$5f790d9c = deserializationStrategy;
                c01071.label = 1;
                objBodyAsText$default = HttpResponseKt.bodyAsText$default($this$decodeDocument, (Charset) null, c01071, 1, (Object) null);
                if (objBodyAsText$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                deserializationStrategy = c01071.L$3$5f790d9c;
                json = c01071.L$2$5f790d9c;
                ResultKt.throwOnFailure($result);
                objBodyAsText$default = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return json.decodeFromString(deserializationStrategy, (String) objBodyAsText$default);
    }

    private final AuthResponseDto toLegacy(ApiSessionAttributes $this$toLegacy) {
        return new AuthResponseDto($this$toLegacy.getAccessToken(), toLegacy($this$toLegacy.getUser()), $this$toLegacy.getPreviousSessionsClosed());
    }

    private static UserDto toLegacy(ApiUserDto $this$toLegacy) {
        int i = Integer.parseInt($this$toLegacy.getId());
        String name = $this$toLegacy.getName();
        String email = $this$toLegacy.getEmail();
        String avatarUrl = $this$toLegacy.getAvatarUrl();
        int i2 = Intrinsics.areEqual($this$toLegacy.getPremium(), Boolean.TRUE) ? 1 : 0;
        Integer points = $this$toLegacy.getPoints();
        return new UserDto(i, name, email, avatarUrl, i2, points != null ? points.intValue() : 0, (String) null, (String) null, $this$toLegacy.getAppearance().normalized(), 192);
    }

    private static PointsResponseDto toLegacy(ApiPointWalletDto $this$toLegacy) {
        return new PointsResponseDto(null, $this$toLegacy.getBalance(), $this$toLegacy.getCooldownSeconds(), $this$toLegacy.getDailyLimit(), $this$toLegacy.getEarnedToday(), $this$toLegacy.getRemainingToday(), $this$toLegacy.getConsecutiveAds(), $this$toLegacy.getMaxConsecutiveAds());
    }

    /* JADX INFO: compiled from: KawaiiApiService.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$toLegacyDelta$MutableDelta.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000+\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B'\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J.\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0016"}, d2 = {"com/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$toLegacyDelta$MutableDelta", "", "added", "", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ListItemDto;", "removed", "", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getAdded", "()Ljava/util/List;", "getRemoved", "component1", "component2", "copy", "(Ljava/util/List;Ljava/util/List;)Lcom/darkdeveloper/kawaiianimes/data/remote/api/KawaiiApiService$toLegacyDelta$MutableDelta;", "equals", "", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp"})
    public static final /* data */ class MutableDelta {
        private final List<ListItemDto> added;
        private final List<Integer> removed;

        private List<ListItemDto> component1() {
            return this.added;
        }

        private List<Integer> component2() {
            return this.removed;
        }

        private static MutableDelta copy(List<ListItemDto> added, List<Integer> removed) {
            Intrinsics.checkNotNullParameter(added, "added");
            Intrinsics.checkNotNullParameter(removed, "removed");
            return new MutableDelta(added, removed);
        }

        public final String toString() {
            return "MutableDelta(added=" + this.added + ", removed=" + this.removed + ")";
        }

        public final int hashCode() {
            return (this.added.hashCode() * 31) + this.removed.hashCode();
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MutableDelta)) {
                return false;
            }
            MutableDelta mutableDelta = (MutableDelta) other;
            return Intrinsics.areEqual(this.added, mutableDelta.added) && Intrinsics.areEqual(this.removed, mutableDelta.removed);
        }

        private MutableDelta(List<ListItemDto> list, List<Integer> list2) {
            Intrinsics.checkNotNullParameter(list, "added");
            Intrinsics.checkNotNullParameter(list2, "removed");
            this.added = list;
            this.removed = list2;
        }

        public /* synthetic */ MutableDelta(List list, List list2, int i) {
            this(new ArrayList(), new ArrayList());
        }

        public final List<ListItemDto> getAdded() {
            return this.added;
        }

        public final List<Integer> getRemoved() {
            return this.removed;
        }

        private static /* synthetic */ MutableDelta copy$default$e15df76(MutableDelta mutableDelta, List list, List list2, int i) {
            if ((i & 1) != 0) {
                list = mutableDelta.added;
            }
            if ((i & 2) != 0) {
                list2 = mutableDelta.removed;
            }
            List list3 = list;
            List list4 = list2;
            Intrinsics.checkNotNullParameter(list3, "added");
            Intrinsics.checkNotNullParameter(list4, "removed");
            return new MutableDelta(list3, list4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0349  */
    /* JADX WARN: Code duplicated, block: B:123:0x0350  */
    /* JADX WARN: Code duplicated, block: B:125:0x0357  */
    /* JADX WARN: Code duplicated, block: B:127:0x035e  */
    /* JADX WARN: Code duplicated, block: B:128:0x0364  */
    /* JADX WARN: Code duplicated, block: B:131:0x0374  */
    /* JADX WARN: Code duplicated, block: B:133:0x037b  */
    /* JADX WARN: Code duplicated, block: B:135:0x0382  */
    /* JADX WARN: Code duplicated, block: B:137:0x0389  */
    /* JADX WARN: Code duplicated, block: B:138:0x038f  */
    /* JADX WARN: Code duplicated, block: B:141:0x039f  */
    /* JADX WARN: Code duplicated, block: B:143:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:145:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:146:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:156:0x01bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x01a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x0138 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x010f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x02ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x02f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x02fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x0301 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x031a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x0321 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x0328 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x032f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x003e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x003e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x003e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x003e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:0x003e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x003e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x003e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x003e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x003e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x003e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x00de  */
    /* JADX WARN: Code duplicated, block: B:27:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:28:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:30:0x0101  */
    /* JADX WARN: Code duplicated, block: B:31:0x0106  */
    /* JADX WARN: Code duplicated, block: B:37:0x0117  */
    /* JADX WARN: Code duplicated, block: B:39:0x0123  */
    /* JADX WARN: Code duplicated, block: B:41:0x012a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0131  */
    /* JADX WARN: Code duplicated, block: B:46:0x013e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0174  */
    /* JADX WARN: Code duplicated, block: B:53:0x0191  */
    /* JADX WARN: Code duplicated, block: B:75:0x0241  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static SyncListsDeltaDto toLegacyDelta(ApiAccountChangesDto $this$toLegacyDelta) {
        String recordedAt;
        int iIntValue;
        int episodeId;
        List list;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitive;
        String content;
        Integer intOrNull;
        int iIntValue2;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitive2;
        String content2;
        Integer intOrNull2;
        JsonElement jsonElement3;
        long jLongValue;
        JsonElement jsonElement4;
        long jLongValue2;
        JsonElement jsonElement5;
        boolean zBooleanValue;
        JsonPrimitive jsonPrimitive3;
        Boolean booleanOrNull;
        JsonPrimitive jsonPrimitive4;
        String content3;
        Long longOrNull;
        JsonPrimitive jsonPrimitive5;
        String content4;
        Long longOrNull2;
        String strSubstringBefore;
        boolean z;
        String content5;
        String list2;
        Integer intOrNull3;
        int iIntValue3;
        int animeId;
        Object value$iv;
        Object obj;
        MutableDelta delta;
        JsonElement jsonElement6;
        JsonPrimitive jsonPrimitive6;
        String content6;
        Integer intOrNull4;
        Map lists = new LinkedHashMap();
        List progress = new ArrayList();
        List deletedProgress = new ArrayList();
        List progressDeletions = new ArrayList();
        Iterator<T> it = $this$toLegacyDelta.getData().iterator();
        while (it.hasNext()) {
            ApiAccountChangeAttributesDto attributes = ((ApiAccountChangeDto) it.next()).getAttributes();
            ApiAccountChangeResourceDto resource = attributes.getResource();
            String type = resource.getType();
            switch (type.hashCode()) {
                case -2132772501:
                    if (type.equals("watch-progress")) {
                        break;
                    }
                    break;
                case -739702938:
                    if (type.equals("anime-progress")) {
                        break;
                    }
                    break;
                case 363100759:
                    if (type.equals("anime-list")) {
                        JsonObject values = resource.getAttributes();
                        if (values != null) {
                            JsonElement jsonElement7 = (JsonElement) values.get("list");
                            if (jsonElement7 != null) {
                                JsonPrimitive jsonPrimitive7 = JsonElementKt.getJsonPrimitive(jsonElement7);
                                if (jsonPrimitive7 == null) {
                                    strSubstringBefore = StringsKt.substringBefore(resource.getId(), ':', "");
                                    if (StringsKt.isBlank(strSubstringBefore)) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z) {
                                        content5 = strSubstringBefore;
                                    } else {
                                        content5 = null;
                                    }
                                    if (content5 != null) {
                                        list2 = content5;
                                        if (values != null) {
                                            intOrNull3 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                            if (intOrNull3 != null) {
                                                iIntValue3 = intOrNull3.intValue();
                                                animeId = iIntValue3;
                                                value$iv = lists.get(list2);
                                                if (value$iv == null) {
                                                    MutableDelta mutableDelta = new MutableDelta(null, null, 3);
                                                    lists.put(list2, mutableDelta);
                                                    obj = mutableDelta;
                                                } else {
                                                    obj = value$iv;
                                                }
                                                delta = (MutableDelta) obj;
                                                if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                    delta.getRemoved().add(Integer.valueOf(animeId));
                                                } else {
                                                    delta.getAdded().add(new ListItemDto(animeId, attributes.getRecordedAt()));
                                                }
                                            }
                                        } else {
                                            jsonElement6 = (JsonElement) values.get("anime_id");
                                            if (jsonElement6 != null) {
                                                jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement6);
                                                if (jsonPrimitive6 != null) {
                                                    content6 = jsonPrimitive6.getContent();
                                                    if (content6 != null) {
                                                        intOrNull3 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                        if (intOrNull3 != null) {
                                                            iIntValue3 = intOrNull3.intValue();
                                                            animeId = iIntValue3;
                                                            value$iv = lists.get(list2);
                                                            if (value$iv == null) {
                                                                MutableDelta mutableDelta2 = new MutableDelta(null, null, 3);
                                                                lists.put(list2, mutableDelta2);
                                                                obj = mutableDelta2;
                                                            } else {
                                                                obj = value$iv;
                                                            }
                                                            delta = (MutableDelta) obj;
                                                            if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                                delta.getRemoved().add(Integer.valueOf(animeId));
                                                            } else {
                                                                delta.getAdded().add(new ListItemDto(animeId, attributes.getRecordedAt()));
                                                            }
                                                        }
                                                    } else {
                                                        intOrNull4 = StringsKt.toIntOrNull(content6);
                                                        if (intOrNull4 != null) {
                                                            iIntValue3 = intOrNull4.intValue();
                                                        } else {
                                                            intOrNull3 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                            if (intOrNull3 != null) {
                                                                iIntValue3 = intOrNull3.intValue();
                                                            }
                                                        }
                                                        animeId = iIntValue3;
                                                        value$iv = lists.get(list2);
                                                        if (value$iv == null) {
                                                            MutableDelta mutableDelta3 = new MutableDelta(null, null, 3);
                                                            lists.put(list2, mutableDelta3);
                                                            obj = mutableDelta3;
                                                        } else {
                                                            obj = value$iv;
                                                        }
                                                        delta = (MutableDelta) obj;
                                                        if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                            delta.getRemoved().add(Integer.valueOf(animeId));
                                                        } else {
                                                            delta.getAdded().add(new ListItemDto(animeId, attributes.getRecordedAt()));
                                                        }
                                                    }
                                                } else {
                                                    intOrNull3 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                    if (intOrNull3 != null) {
                                                        iIntValue3 = intOrNull3.intValue();
                                                        animeId = iIntValue3;
                                                        value$iv = lists.get(list2);
                                                        if (value$iv == null) {
                                                            MutableDelta mutableDelta4 = new MutableDelta(null, null, 3);
                                                            lists.put(list2, mutableDelta4);
                                                            obj = mutableDelta4;
                                                        } else {
                                                            obj = value$iv;
                                                        }
                                                        delta = (MutableDelta) obj;
                                                        if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                            delta.getRemoved().add(Integer.valueOf(animeId));
                                                        } else {
                                                            delta.getAdded().add(new ListItemDto(animeId, attributes.getRecordedAt()));
                                                        }
                                                    }
                                                }
                                            } else {
                                                intOrNull3 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                if (intOrNull3 != null) {
                                                    iIntValue3 = intOrNull3.intValue();
                                                    animeId = iIntValue3;
                                                    value$iv = lists.get(list2);
                                                    if (value$iv == null) {
                                                        MutableDelta mutableDelta5 = new MutableDelta(null, null, 3);
                                                        lists.put(list2, mutableDelta5);
                                                        obj = mutableDelta5;
                                                    } else {
                                                        obj = value$iv;
                                                    }
                                                    delta = (MutableDelta) obj;
                                                    if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                        delta.getRemoved().add(Integer.valueOf(animeId));
                                                    } else {
                                                        delta.getAdded().add(new ListItemDto(animeId, attributes.getRecordedAt()));
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    content5 = jsonPrimitive7.getContent();
                                    if (content5 == null) {
                                        strSubstringBefore = StringsKt.substringBefore(resource.getId(), ':', "");
                                        if (StringsKt.isBlank(strSubstringBefore)) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (z) {
                                            content5 = strSubstringBefore;
                                        } else {
                                            content5 = null;
                                        }
                                        if (content5 != null) {
                                        }
                                    }
                                    list2 = content5;
                                    if (values != null) {
                                        intOrNull3 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                        if (intOrNull3 != null) {
                                            iIntValue3 = intOrNull3.intValue();
                                            animeId = iIntValue3;
                                            value$iv = lists.get(list2);
                                            if (value$iv == null) {
                                                MutableDelta mutableDelta6 = new MutableDelta(null, null, 3);
                                                lists.put(list2, mutableDelta6);
                                                obj = mutableDelta6;
                                            } else {
                                                obj = value$iv;
                                            }
                                            delta = (MutableDelta) obj;
                                            if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                delta.getRemoved().add(Integer.valueOf(animeId));
                                            } else {
                                                delta.getAdded().add(new ListItemDto(animeId, attributes.getRecordedAt()));
                                            }
                                        }
                                    } else {
                                        jsonElement6 = (JsonElement) values.get("anime_id");
                                        if (jsonElement6 != null) {
                                            jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement6);
                                            if (jsonPrimitive6 != null) {
                                                content6 = jsonPrimitive6.getContent();
                                                if (content6 != null) {
                                                    intOrNull3 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                    if (intOrNull3 != null) {
                                                        iIntValue3 = intOrNull3.intValue();
                                                        animeId = iIntValue3;
                                                        value$iv = lists.get(list2);
                                                        if (value$iv == null) {
                                                            MutableDelta mutableDelta7 = new MutableDelta(null, null, 3);
                                                            lists.put(list2, mutableDelta7);
                                                            obj = mutableDelta7;
                                                        } else {
                                                            obj = value$iv;
                                                        }
                                                        delta = (MutableDelta) obj;
                                                        if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                            delta.getRemoved().add(Integer.valueOf(animeId));
                                                        } else {
                                                            delta.getAdded().add(new ListItemDto(animeId, attributes.getRecordedAt()));
                                                        }
                                                    }
                                                } else {
                                                    intOrNull4 = StringsKt.toIntOrNull(content6);
                                                    if (intOrNull4 != null) {
                                                        iIntValue3 = intOrNull4.intValue();
                                                    } else {
                                                        intOrNull3 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                        if (intOrNull3 != null) {
                                                            iIntValue3 = intOrNull3.intValue();
                                                        }
                                                    }
                                                    animeId = iIntValue3;
                                                    value$iv = lists.get(list2);
                                                    if (value$iv == null) {
                                                        MutableDelta mutableDelta8 = new MutableDelta(null, null, 3);
                                                        lists.put(list2, mutableDelta8);
                                                        obj = mutableDelta8;
                                                    } else {
                                                        obj = value$iv;
                                                    }
                                                    delta = (MutableDelta) obj;
                                                    if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                        delta.getRemoved().add(Integer.valueOf(animeId));
                                                    } else {
                                                        delta.getAdded().add(new ListItemDto(animeId, attributes.getRecordedAt()));
                                                    }
                                                }
                                            } else {
                                                intOrNull3 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                if (intOrNull3 != null) {
                                                    iIntValue3 = intOrNull3.intValue();
                                                    animeId = iIntValue3;
                                                    value$iv = lists.get(list2);
                                                    if (value$iv == null) {
                                                        MutableDelta mutableDelta9 = new MutableDelta(null, null, 3);
                                                        lists.put(list2, mutableDelta9);
                                                        obj = mutableDelta9;
                                                    } else {
                                                        obj = value$iv;
                                                    }
                                                    delta = (MutableDelta) obj;
                                                    if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                        delta.getRemoved().add(Integer.valueOf(animeId));
                                                    } else {
                                                        delta.getAdded().add(new ListItemDto(animeId, attributes.getRecordedAt()));
                                                    }
                                                }
                                            }
                                        } else {
                                            intOrNull3 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                            if (intOrNull3 != null) {
                                                iIntValue3 = intOrNull3.intValue();
                                                animeId = iIntValue3;
                                                value$iv = lists.get(list2);
                                                if (value$iv == null) {
                                                    MutableDelta mutableDelta10 = new MutableDelta(null, null, 3);
                                                    lists.put(list2, mutableDelta10);
                                                    obj = mutableDelta10;
                                                } else {
                                                    obj = value$iv;
                                                }
                                                delta = (MutableDelta) obj;
                                                if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                    delta.getRemoved().add(Integer.valueOf(animeId));
                                                } else {
                                                    delta.getAdded().add(new ListItemDto(animeId, attributes.getRecordedAt()));
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                strSubstringBefore = StringsKt.substringBefore(resource.getId(), ':', "");
                                if (StringsKt.isBlank(strSubstringBefore)) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    content5 = strSubstringBefore;
                                } else {
                                    content5 = null;
                                }
                                if (content5 != null) {
                                    list2 = content5;
                                    if (values != null) {
                                        intOrNull3 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                        if (intOrNull3 != null) {
                                            iIntValue3 = intOrNull3.intValue();
                                            animeId = iIntValue3;
                                            value$iv = lists.get(list2);
                                            if (value$iv == null) {
                                                MutableDelta mutableDelta11 = new MutableDelta(null, null, 3);
                                                lists.put(list2, mutableDelta11);
                                                obj = mutableDelta11;
                                            } else {
                                                obj = value$iv;
                                            }
                                            delta = (MutableDelta) obj;
                                            if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                delta.getRemoved().add(Integer.valueOf(animeId));
                                            } else {
                                                delta.getAdded().add(new ListItemDto(animeId, attributes.getRecordedAt()));
                                            }
                                        }
                                    } else {
                                        jsonElement6 = (JsonElement) values.get("anime_id");
                                        if (jsonElement6 != null) {
                                            jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement6);
                                            if (jsonPrimitive6 != null) {
                                                content6 = jsonPrimitive6.getContent();
                                                if (content6 != null) {
                                                    intOrNull3 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                    if (intOrNull3 != null) {
                                                        iIntValue3 = intOrNull3.intValue();
                                                        animeId = iIntValue3;
                                                        value$iv = lists.get(list2);
                                                        if (value$iv == null) {
                                                            MutableDelta mutableDelta12 = new MutableDelta(null, null, 3);
                                                            lists.put(list2, mutableDelta12);
                                                            obj = mutableDelta12;
                                                        } else {
                                                            obj = value$iv;
                                                        }
                                                        delta = (MutableDelta) obj;
                                                        if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                            delta.getRemoved().add(Integer.valueOf(animeId));
                                                        } else {
                                                            delta.getAdded().add(new ListItemDto(animeId, attributes.getRecordedAt()));
                                                        }
                                                    }
                                                } else {
                                                    intOrNull4 = StringsKt.toIntOrNull(content6);
                                                    if (intOrNull4 != null) {
                                                        iIntValue3 = intOrNull4.intValue();
                                                    } else {
                                                        intOrNull3 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                        if (intOrNull3 != null) {
                                                            iIntValue3 = intOrNull3.intValue();
                                                        }
                                                    }
                                                    animeId = iIntValue3;
                                                    value$iv = lists.get(list2);
                                                    if (value$iv == null) {
                                                        MutableDelta mutableDelta13 = new MutableDelta(null, null, 3);
                                                        lists.put(list2, mutableDelta13);
                                                        obj = mutableDelta13;
                                                    } else {
                                                        obj = value$iv;
                                                    }
                                                    delta = (MutableDelta) obj;
                                                    if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                        delta.getRemoved().add(Integer.valueOf(animeId));
                                                    } else {
                                                        delta.getAdded().add(new ListItemDto(animeId, attributes.getRecordedAt()));
                                                    }
                                                }
                                            } else {
                                                intOrNull3 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                if (intOrNull3 != null) {
                                                    iIntValue3 = intOrNull3.intValue();
                                                    animeId = iIntValue3;
                                                    value$iv = lists.get(list2);
                                                    if (value$iv == null) {
                                                        MutableDelta mutableDelta14 = new MutableDelta(null, null, 3);
                                                        lists.put(list2, mutableDelta14);
                                                        obj = mutableDelta14;
                                                    } else {
                                                        obj = value$iv;
                                                    }
                                                    delta = (MutableDelta) obj;
                                                    if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                        delta.getRemoved().add(Integer.valueOf(animeId));
                                                    } else {
                                                        delta.getAdded().add(new ListItemDto(animeId, attributes.getRecordedAt()));
                                                    }
                                                }
                                            }
                                        } else {
                                            intOrNull3 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                            if (intOrNull3 != null) {
                                                iIntValue3 = intOrNull3.intValue();
                                                animeId = iIntValue3;
                                                value$iv = lists.get(list2);
                                                if (value$iv == null) {
                                                    MutableDelta mutableDelta15 = new MutableDelta(null, null, 3);
                                                    lists.put(list2, mutableDelta15);
                                                    obj = mutableDelta15;
                                                } else {
                                                    obj = value$iv;
                                                }
                                                delta = (MutableDelta) obj;
                                                if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                    delta.getRemoved().add(Integer.valueOf(animeId));
                                                } else {
                                                    delta.getAdded().add(new ListItemDto(animeId, attributes.getRecordedAt()));
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            strSubstringBefore = StringsKt.substringBefore(resource.getId(), ':', "");
                            if (StringsKt.isBlank(strSubstringBefore)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                content5 = strSubstringBefore;
                            } else {
                                content5 = null;
                            }
                            if (content5 != null) {
                                list2 = content5;
                                if (values != null) {
                                    intOrNull3 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                    if (intOrNull3 != null) {
                                        iIntValue3 = intOrNull3.intValue();
                                        animeId = iIntValue3;
                                        value$iv = lists.get(list2);
                                        if (value$iv == null) {
                                            MutableDelta mutableDelta16 = new MutableDelta(null, null, 3);
                                            lists.put(list2, mutableDelta16);
                                            obj = mutableDelta16;
                                        } else {
                                            obj = value$iv;
                                        }
                                        delta = (MutableDelta) obj;
                                        if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                            delta.getRemoved().add(Integer.valueOf(animeId));
                                        } else {
                                            delta.getAdded().add(new ListItemDto(animeId, attributes.getRecordedAt()));
                                        }
                                    }
                                } else {
                                    jsonElement6 = (JsonElement) values.get("anime_id");
                                    if (jsonElement6 != null) {
                                        jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement6);
                                        if (jsonPrimitive6 != null) {
                                            content6 = jsonPrimitive6.getContent();
                                            if (content6 != null) {
                                                intOrNull3 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                if (intOrNull3 != null) {
                                                    iIntValue3 = intOrNull3.intValue();
                                                    animeId = iIntValue3;
                                                    value$iv = lists.get(list2);
                                                    if (value$iv == null) {
                                                        MutableDelta mutableDelta17 = new MutableDelta(null, null, 3);
                                                        lists.put(list2, mutableDelta17);
                                                        obj = mutableDelta17;
                                                    } else {
                                                        obj = value$iv;
                                                    }
                                                    delta = (MutableDelta) obj;
                                                    if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                        delta.getRemoved().add(Integer.valueOf(animeId));
                                                    } else {
                                                        delta.getAdded().add(new ListItemDto(animeId, attributes.getRecordedAt()));
                                                    }
                                                }
                                            } else {
                                                intOrNull4 = StringsKt.toIntOrNull(content6);
                                                if (intOrNull4 != null) {
                                                    iIntValue3 = intOrNull4.intValue();
                                                } else {
                                                    intOrNull3 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                                    if (intOrNull3 != null) {
                                                        iIntValue3 = intOrNull3.intValue();
                                                    }
                                                }
                                                animeId = iIntValue3;
                                                value$iv = lists.get(list2);
                                                if (value$iv == null) {
                                                    MutableDelta mutableDelta18 = new MutableDelta(null, null, 3);
                                                    lists.put(list2, mutableDelta18);
                                                    obj = mutableDelta18;
                                                } else {
                                                    obj = value$iv;
                                                }
                                                delta = (MutableDelta) obj;
                                                if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                    delta.getRemoved().add(Integer.valueOf(animeId));
                                                } else {
                                                    delta.getAdded().add(new ListItemDto(animeId, attributes.getRecordedAt()));
                                                }
                                            }
                                        } else {
                                            intOrNull3 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                            if (intOrNull3 != null) {
                                                iIntValue3 = intOrNull3.intValue();
                                                animeId = iIntValue3;
                                                value$iv = lists.get(list2);
                                                if (value$iv == null) {
                                                    MutableDelta mutableDelta19 = new MutableDelta(null, null, 3);
                                                    lists.put(list2, mutableDelta19);
                                                    obj = mutableDelta19;
                                                } else {
                                                    obj = value$iv;
                                                }
                                                delta = (MutableDelta) obj;
                                                if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                    delta.getRemoved().add(Integer.valueOf(animeId));
                                                } else {
                                                    delta.getAdded().add(new ListItemDto(animeId, attributes.getRecordedAt()));
                                                }
                                            }
                                        }
                                    } else {
                                        intOrNull3 = StringsKt.toIntOrNull(StringsKt.substringAfter(resource.getId(), ':', ""));
                                        if (intOrNull3 != null) {
                                            iIntValue3 = intOrNull3.intValue();
                                            animeId = iIntValue3;
                                            value$iv = lists.get(list2);
                                            if (value$iv == null) {
                                                MutableDelta mutableDelta110 = new MutableDelta(null, null, 3);
                                                lists.put(list2, mutableDelta110);
                                                obj = mutableDelta110;
                                            } else {
                                                obj = value$iv;
                                            }
                                            delta = (MutableDelta) obj;
                                            if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                                                delta.getRemoved().add(Integer.valueOf(animeId));
                                            } else {
                                                delta.getAdded().add(new ListItemDto(animeId, attributes.getRecordedAt()));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        continue;
                    }
                    break;
                default:
                    continue;
            }
            JsonObject values2 = resource.getAttributes();
            if (Intrinsics.areEqual(attributes.getOperation(), "delete")) {
                if (Intrinsics.areEqual(resource.getType(), "anime-progress")) {
                    Integer intOrNull5 = StringsKt.toIntOrNull(resource.getId());
                    if (intOrNull5 != null) {
                        int animeId2 = intOrNull5.intValue();
                        List list3 = progressDeletions;
                        if (values2 == null) {
                            recordedAt = attributes.getRecordedAt();
                        } else {
                            JsonElement jsonElement8 = (JsonElement) values2.get("deleted_at");
                            if (jsonElement8 != null) {
                                JsonPrimitive jsonPrimitive8 = JsonElementKt.getJsonPrimitive(jsonElement8);
                                if (jsonPrimitive8 != null) {
                                    recordedAt = jsonPrimitive8.getContent();
                                    if (recordedAt == null) {
                                        recordedAt = attributes.getRecordedAt();
                                    }
                                } else {
                                    recordedAt = attributes.getRecordedAt();
                                }
                            } else {
                                recordedAt = attributes.getRecordedAt();
                            }
                        }
                        list3.add(new ProgressDeletionDto(animeId2, recordedAt));
                    }
                } else {
                    Integer intOrNull6 = StringsKt.toIntOrNull(resource.getId());
                    if (intOrNull6 != null) {
                        int it2 = intOrNull6.intValue();
                        deletedProgress.add(Integer.valueOf(it2));
                    }
                }
            } else if (values2 != null) {
                if (Intrinsics.areEqual(resource.getType(), "anime-progress")) {
                    JsonElement jsonElement9 = (JsonElement) values2.get("episode_id");
                    if (jsonElement9 != null) {
                        JsonPrimitive jsonPrimitive9 = JsonElementKt.getJsonPrimitive(jsonElement9);
                        if (jsonPrimitive9 != null) {
                            String content7 = jsonPrimitive9.getContent();
                            if (content7 != null) {
                                Integer intOrNull7 = StringsKt.toIntOrNull(content7);
                                if (intOrNull7 != null) {
                                    iIntValue = intOrNull7.intValue();
                                    episodeId = iIntValue;
                                    list = progress;
                                    jsonElement = (JsonElement) values2.get("anime_id");
                                    if (jsonElement != null) {
                                        jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement);
                                        if (jsonPrimitive != null) {
                                            content = jsonPrimitive.getContent();
                                            if (content != null) {
                                                intOrNull = StringsKt.toIntOrNull(content);
                                                if (intOrNull != null) {
                                                    iIntValue2 = intOrNull.intValue();
                                                    jsonElement2 = (JsonElement) values2.get("episode_number");
                                                    if (jsonElement2 != null) {
                                                        jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement2);
                                                        if (jsonPrimitive2 != null) {
                                                            content2 = jsonPrimitive2.getContent();
                                                            if (content2 != null) {
                                                                intOrNull2 = StringsKt.toIntOrNull(content2);
                                                                if (intOrNull2 != null) {
                                                                    int iIntValue4 = intOrNull2.intValue();
                                                                    jsonElement3 = (JsonElement) values2.get("position_ms");
                                                                    if (jsonElement3 != null) {
                                                                        jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement3);
                                                                        if (jsonPrimitive5 != null) {
                                                                            content4 = jsonPrimitive5.getContent();
                                                                            if (content4 != null) {
                                                                                longOrNull2 = StringsKt.toLongOrNull(content4);
                                                                                if (longOrNull2 != null) {
                                                                                    jLongValue = longOrNull2.longValue();
                                                                                } else {
                                                                                    jLongValue = 0;
                                                                                }
                                                                            } else {
                                                                                jLongValue = 0;
                                                                            }
                                                                        } else {
                                                                            jLongValue = 0;
                                                                        }
                                                                    } else {
                                                                        jLongValue = 0;
                                                                    }
                                                                    jsonElement4 = (JsonElement) values2.get("duration_ms");
                                                                    if (jsonElement4 != null) {
                                                                        jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement4);
                                                                        if (jsonPrimitive4 != null) {
                                                                            content3 = jsonPrimitive4.getContent();
                                                                            if (content3 != null) {
                                                                                longOrNull = StringsKt.toLongOrNull(content3);
                                                                                if (longOrNull != null) {
                                                                                    jLongValue2 = longOrNull.longValue();
                                                                                } else {
                                                                                    jLongValue2 = 0;
                                                                                }
                                                                            } else {
                                                                                jLongValue2 = 0;
                                                                            }
                                                                        } else {
                                                                            jLongValue2 = 0;
                                                                        }
                                                                    } else {
                                                                        jLongValue2 = 0;
                                                                    }
                                                                    jsonElement5 = (JsonElement) values2.get("completed");
                                                                    if (jsonElement5 != null) {
                                                                        jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement5);
                                                                        if (jsonPrimitive3 != null) {
                                                                            booleanOrNull = JsonElementKt.getBooleanOrNull(jsonPrimitive3);
                                                                            if (booleanOrNull != null) {
                                                                                zBooleanValue = booleanOrNull.booleanValue();
                                                                            } else {
                                                                                zBooleanValue = false;
                                                                            }
                                                                        } else {
                                                                            zBooleanValue = false;
                                                                        }
                                                                    } else {
                                                                        zBooleanValue = false;
                                                                    }
                                                                    long j = jLongValue2;
                                                                    long j2 = jLongValue;
                                                                    list.add(new WatchProgressDto(episodeId, iIntValue2, iIntValue4, j2, j, zBooleanValue, attributes.getRecordedAt()));
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    Integer intOrNull8 = StringsKt.toIntOrNull(resource.getId());
                    if (intOrNull8 != null) {
                        iIntValue = intOrNull8.intValue();
                        episodeId = iIntValue;
                        list = progress;
                        jsonElement = (JsonElement) values2.get("anime_id");
                        if (jsonElement != null) {
                            jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement);
                            if (jsonPrimitive != null) {
                                content = jsonPrimitive.getContent();
                                if (content != null) {
                                    intOrNull = StringsKt.toIntOrNull(content);
                                    if (intOrNull != null) {
                                        iIntValue2 = intOrNull.intValue();
                                        jsonElement2 = (JsonElement) values2.get("episode_number");
                                        if (jsonElement2 != null) {
                                            jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement2);
                                            if (jsonPrimitive2 != null) {
                                                content2 = jsonPrimitive2.getContent();
                                                if (content2 != null) {
                                                    intOrNull2 = StringsKt.toIntOrNull(content2);
                                                    if (intOrNull2 != null) {
                                                        int iIntValue5 = intOrNull2.intValue();
                                                        jsonElement3 = (JsonElement) values2.get("position_ms");
                                                        if (jsonElement3 != null) {
                                                            jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement3);
                                                            if (jsonPrimitive5 != null) {
                                                                content4 = jsonPrimitive5.getContent();
                                                                if (content4 != null) {
                                                                    longOrNull2 = StringsKt.toLongOrNull(content4);
                                                                    if (longOrNull2 != null) {
                                                                        jLongValue = longOrNull2.longValue();
                                                                    } else {
                                                                        jLongValue = 0;
                                                                    }
                                                                } else {
                                                                    jLongValue = 0;
                                                                }
                                                            } else {
                                                                jLongValue = 0;
                                                            }
                                                        } else {
                                                            jLongValue = 0;
                                                        }
                                                        jsonElement4 = (JsonElement) values2.get("duration_ms");
                                                        if (jsonElement4 != null) {
                                                            jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement4);
                                                            if (jsonPrimitive4 != null) {
                                                                content3 = jsonPrimitive4.getContent();
                                                                if (content3 != null) {
                                                                    longOrNull = StringsKt.toLongOrNull(content3);
                                                                    if (longOrNull != null) {
                                                                        jLongValue2 = longOrNull.longValue();
                                                                    } else {
                                                                        jLongValue2 = 0;
                                                                    }
                                                                } else {
                                                                    jLongValue2 = 0;
                                                                }
                                                            } else {
                                                                jLongValue2 = 0;
                                                            }
                                                        } else {
                                                            jLongValue2 = 0;
                                                        }
                                                        jsonElement5 = (JsonElement) values2.get("completed");
                                                        if (jsonElement5 != null) {
                                                            jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement5);
                                                            if (jsonPrimitive3 != null) {
                                                                booleanOrNull = JsonElementKt.getBooleanOrNull(jsonPrimitive3);
                                                                if (booleanOrNull != null) {
                                                                    zBooleanValue = booleanOrNull.booleanValue();
                                                                } else {
                                                                    zBooleanValue = false;
                                                                }
                                                            } else {
                                                                zBooleanValue = false;
                                                            }
                                                        } else {
                                                            zBooleanValue = false;
                                                        }
                                                        long j3 = jLongValue2;
                                                        long j4 = jLongValue;
                                                        list.add(new WatchProgressDto(episodeId, iIntValue2, iIntValue5, j4, j3, zBooleanValue, attributes.getRecordedAt()));
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return new SyncListsDeltaDto(toLegacyDelta$delta(lists, "favorites"), toLegacyDelta$delta(lists, "watching"), toLegacyDelta$delta(lists, "viewed"), toLegacyDelta$delta(lists, "watch_later"), progress, deletedProgress, progressDeletions, $this$toLegacyDelta.getMeta().getNextCursor(), $this$toLegacyDelta.getMeta().getHasMore());
    }

    private static final ListDeltaDto toLegacyDelta$delta(Map<String, MutableDelta> map, String name) {
        MutableDelta it = map.get(name);
        if (it != null) {
            return new ListDeltaDto(it.getAdded(), it.getRemoved());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0207  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object earnPoint(String token, Continuation<? super PointsResponseDto> continuation) {
        C01091 c01091;
        Object objDecodeDocument;
        KawaiiApiService kawaiiApiService;
        String proof;
        String token2;
        Object objExecute;
        if (continuation instanceof C01091) {
            C01091 c01092 = (C01091) continuation;
            c01091 = c01092;
            if ((c01092.label & Integer.MIN_VALUE) != 0) {
                c01091.label -= Integer.MIN_VALUE;
            } else {
                c01091 = new C01091(continuation);
            }
        } else {
            c01091 = new C01091(continuation);
        }
        Object $result = c01091.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01091.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                c01091.L$0 = token;
                c01091.label = 1;
                throw new IllegalStateException("Los puntos se consiguen viendo anuncios desde Android.".toString());
            case 1:
                token2 = (String) c01091.L$0;
                ResultKt.throwOnFailure($result);
                proof = (String) $result;
                HttpClient $this$post$iv = this.client;
                kawaiiApiService = this;
                HttpMessageBuilder httpRequestBuilder = new HttpRequestBuilder();
                httpRequestBuilder.setMethod(HttpMethod.Post);
                HttpRequestKt.url(httpRequestBuilder, "https://apiv2.kawaiianimes.app/api/me/points/rewards");
                UtilsKt.header(httpRequestBuilder, "Authorization", "Bearer " + token2);
                UtilsKt.header(httpRequestBuilder, "X-Kawaii-Point-Reward", proof);
                httpRequestBuilder.setMethod(HttpMethod.Post);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, $this$post$iv);
                C01091 c01093 = c01091;
                c01093.L$0 = SpillingKt.nullOutSpilledVariable(token2);
                c01091.L$1 = SpillingKt.nullOutSpilledVariable(proof);
                c01091.L$2 = SpillingKt.nullOutSpilledVariable($this$post$iv);
                c01091.L$3 = SpillingKt.nullOutSpilledVariable("https://apiv2.kawaiianimes.app/api/me/points/rewards");
                c01091.L$4 = SpillingKt.nullOutSpilledVariable($this$post$iv);
                c01091.L$5 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01091.L$6 = SpillingKt.nullOutSpilledVariable($this$post$iv);
                c01091.L$7 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                c01091.L$8$5f790d9c = kawaiiApiService;
                c01091.label = 2;
                objExecute = httpStatement.execute(c01093);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                KSerializer<ApiPointWalletDto> kSerializerSerializer = ApiPointWalletDto.INSTANCE.serializer();
                C01091 c01094 = c01091;
                c01094.L$0 = SpillingKt.nullOutSpilledVariable(token2);
                c01091.L$1 = SpillingKt.nullOutSpilledVariable(proof);
                c01091.L$2 = null;
                c01091.L$3 = null;
                c01091.L$4 = null;
                c01091.L$5 = null;
                c01091.L$6 = null;
                c01091.L$7 = null;
                c01091.L$8$5f790d9c = null;
                c01091.label = 3;
                objDecodeDocument = kawaiiApiService.decodeDocument((HttpResponse) objExecute, kSerializerSerializer, c01094);
                if (objDecodeDocument == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return toLegacy((ApiPointWalletDto) ((ApiDocument) objDecodeDocument).getData());
            case 2:
                kawaiiApiService = c01091.L$8$5f790d9c;
                proof = (String) c01091.L$1;
                token2 = (String) c01091.L$0;
                ResultKt.throwOnFailure($result);
                objExecute = $result;
                KSerializer<ApiPointWalletDto> kSerializerSerializer2 = ApiPointWalletDto.INSTANCE.serializer();
                C01091 c01095 = c01091;
                c01095.L$0 = SpillingKt.nullOutSpilledVariable(token2);
                c01091.L$1 = SpillingKt.nullOutSpilledVariable(proof);
                c01091.L$2 = null;
                c01091.L$3 = null;
                c01091.L$4 = null;
                c01091.L$5 = null;
                c01091.L$6 = null;
                c01091.L$7 = null;
                c01091.L$8$5f790d9c = null;
                c01091.label = 3;
                objDecodeDocument = kawaiiApiService.decodeDocument((HttpResponse) objExecute, kSerializerSerializer2, c01095);
                if (objDecodeDocument == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return toLegacy((ApiPointWalletDto) ((ApiDocument) objDecodeDocument).getData());
            case 3:
                ResultKt.throwOnFailure($result);
                objDecodeDocument = $result;
                return toLegacy((ApiPointWalletDto) ((ApiDocument) objDecodeDocument).getData());
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
