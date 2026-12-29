package com.darkdeveloper.kawaiianimes.data.update;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpStatusCodeKt;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.SwitchBootstraps;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: UpdateChecker.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/update/UpdateChecker.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0000¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/update/UpdateChecker;", "", "httpClient", "Lio/ktor/client/HttpClient;", "<init>", "(Lio/ktor/client/HttpClient;)V", "log", "Lco/touchlab/kermit/Logger;", "checkForUpdate", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInfo;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class UpdateChecker {
    private final HttpClient httpClient;
    private final Logger log;

    @JvmField
    private static int $stable;
    private static final String DOWNLOAD_WEB_URL = "https://kawaiianimes.app";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final Json versionJson = JsonKt.Json$default((Json) null, UpdateChecker::versionJson$lambda$0, 1, (Object) null);

    public UpdateChecker(HttpClient httpClient) {
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        this.httpClient = httpClient;
        this.log = Logger.Companion.withTag("UpdateChecker");
    }

    /* JADX INFO: compiled from: UpdateChecker.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/update/UpdateChecker$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\n\u001a\u00020\u0005JC\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0000¢\u0006\u0002\b\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/update/UpdateChecker$Companion;", "", "<init>", "()V", "DOWNLOAD_WEB_URL", "", "versionJson", "Lkotlinx/serialization/json/Json;", "parseCleanChangelog", "", "rawHtml", "parseVersionConfig", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInfo;", "rawJson", "currentVersionCode", "", "currentVersionName", "defaultDownloadUrl", "platform", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdatePlatform;", "testingChannel", "", "parseVersionConfig$KawaiiAnimesKMP_composeApp", "KawaiiAnimesKMP:composeApp"})
    @SourceDebugExtension({"SMAP\nUpdateChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdateChecker.kt\ncom/darkdeveloper/kawaiianimes/data/update/UpdateChecker$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Json.kt\nkotlinx/serialization/json/Json\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,181:1\n1745#2:182\n1820#2,3:183\n777#2:186\n873#2,2:187\n1801#2,10:190\n2199#2:200\n2200#2:202\n1811#2:203\n777#2:204\n873#2,2:205\n222#3:189\n1#4:201\n1#4:207\n*S KotlinDebug\n*F\n+ 1 UpdateChecker.kt\ncom/darkdeveloper/kawaiianimes/data/update/UpdateChecker$Companion\n*L\n86#1:182\n86#1:183,3\n89#1:186\n89#1:187,2\n109#1:190,10\n109#1:200\n109#1:202\n109#1:203\n110#1:204\n110#1:205,2\n100#1:189\n109#1:201\n*E\n"})
    public static final class Companion {

        /* JADX INFO: compiled from: UpdateChecker.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/update/UpdateChecker$Companion$WhenMappings.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[UpdatePlatform.values().length];
                try {
                    iArr[UpdatePlatform.ANDROID.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[UpdatePlatform.WINDOWS.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[UpdatePlatform.MACOS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[UpdatePlatform.LINUX.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[UpdatePlatform.IOS.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        private static List<String> parseCleanChangelog(String rawHtml) {
            Intrinsics.checkNotNullParameter(rawHtml, "rawHtml");
            if (StringsKt.isBlank(rawHtml)) {
                return CollectionsKt.emptyList();
            }
            Iterable $this$map$iv = StringsKt.lines(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(new Regex("<[^>]*>").replace(new Regex("(?i)</p>|<br\\s*/?>|</li>|</div>").replace(rawHtml, "\n"), ""), "&nbsp;", " ", false, 4, (Object) null), "&amp;", "&", false, 4, (Object) null), "&lt;", "<", false, 4, (Object) null), "&gt;", ">", false, 4, (Object) null));
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                String line = (String) item$iv$iv;
                destination$iv$iv.add(StringsKt.trim(StringsKt.removePrefix(StringsKt.removePrefix(StringsKt.removePrefix(StringsKt.trim(line).toString(), "•"), "-"), "*")).toString());
            }
            Iterable $this$filterTo$iv$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                if (((String) element$iv$iv).length() > 0) {
                    destination$iv$iv2.add(element$iv$iv);
                }
            }
            return (List) destination$iv$iv2;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:93:0x039f  */
        public static /* synthetic */ UpdateInfo parseVersionConfig$KawaiiAnimesKMP_composeApp$default$665791b(Companion companion, String str, int i, String str2, String str3, UpdatePlatform updatePlatform, boolean z, int i2) throws NoWhenBranchMatchedException {
            int iIntValue;
            ArrayList arrayListEmptyList;
            String downloadUrlIos;
            String str4;
            boolean zEndsWith$default;
            UpdatePlatform updatePlatform2 = UpdateInstaller_desktopKt.getUpdatePlatform();
            Intrinsics.checkNotNullParameter(str, "rawJson");
            Intrinsics.checkNotNullParameter(str2, "currentVersionName");
            Intrinsics.checkNotNullParameter(str3, "defaultDownloadUrl");
            Intrinsics.checkNotNullParameter(updatePlatform2, "platform");
            Json json = UpdateChecker.versionJson;
            json.getSerializersModule();
            GitHubVersionConfig gitHubVersionConfig = (GitHubVersionConfig) json.decodeFromString(GitHubVersionConfig.INSTANCE.serializer(), str);
            Integer versionCode = gitHubVersionConfig.getVersionCode();
            if (versionCode != null) {
                iIntValue = versionCode.intValue();
            } else {
                Integer minVersionCode = gitHubVersionConfig.getMinVersionCode();
                if (minVersionCode == null) {
                    throw new IllegalStateException("El JSON de actualización no contiene versionCode".toString());
                }
                iIntValue = minVersionCode.intValue();
            }
            int i3 = iIntValue;
            if (i >= i3) {
                return null;
            }
            String versionName = gitHubVersionConfig.getVersionName();
            if (versionName == null) {
                versionName = gitHubVersionConfig.getLatestVersionName();
                if (versionName == null) {
                    versionName = String.valueOf(i3);
                }
            }
            String str5 = versionName;
            Iterable changelog = gitHubVersionConfig.getChangelog();
            switch ((int) SwitchBootstraps.typeSwitch(MethodHandles.lookup(), "typeSwitch", MethodType.methodType(Integer.TYPE, Object.class, Integer.TYPE), JsonArray.class, JsonPrimitive.class).dynamicInvoker().invoke(changelog, 0) /* invoke-custom */) {
                case 0:
                    Iterable iterable = changelog;
                    ArrayList arrayList = new ArrayList();
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        String contentOrNull = JsonElementKt.getContentOrNull(JsonElementKt.getJsonPrimitive((JsonElement) it.next()));
                        String string = contentOrNull != null ? StringsKt.trim(contentOrNull).toString() : null;
                        if (string != null) {
                            arrayList.add(string);
                        }
                    }
                    ArrayList arrayList2 = arrayList;
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : arrayList2) {
                        if (((String) obj).length() > 0) {
                            arrayList3.add(obj);
                        }
                    }
                    arrayListEmptyList = arrayList3;
                    break;
                case 1:
                    String contentOrNull2 = JsonElementKt.getContentOrNull((JsonPrimitive) changelog);
                    if (contentOrNull2 == null) {
                        contentOrNull2 = "";
                    }
                    String str6 = contentOrNull2;
                    Intrinsics.checkNotNullParameter(contentOrNull2, "rawHtml");
                    if (StringsKt.isBlank(str6)) {
                        arrayListEmptyList = CollectionsKt.emptyList();
                    } else {
                        List listLines = StringsKt.lines(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(new Regex("<[^>]*>").replace(new Regex("(?i)</p>|<br\\s*/?>|</li>|</div>").replace(str6, "\n"), ""), "&nbsp;", " ", false, 4, (Object) null), "&amp;", "&", false, 4, (Object) null), "&lt;", "<", false, 4, (Object) null), "&gt;", ">", false, 4, (Object) null));
                        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listLines, 10));
                        Iterator it2 = listLines.iterator();
                        while (it2.hasNext()) {
                            arrayList4.add(StringsKt.trim(StringsKt.removePrefix(StringsKt.removePrefix(StringsKt.removePrefix(StringsKt.trim((String) it2.next()).toString(), "•"), "-"), "*")).toString());
                        }
                        ArrayList arrayList5 = arrayList4;
                        ArrayList arrayList6 = new ArrayList();
                        for (Object obj2 : arrayList5) {
                            if (((String) obj2).length() > 0) {
                                arrayList6.add(obj2);
                            }
                        }
                        arrayListEmptyList = arrayList6;
                    }
                    break;
                default:
                    arrayListEmptyList = CollectionsKt.emptyList();
                    break;
            }
            List list = arrayListEmptyList;
            switch (WhenMappings.$EnumSwitchMapping$0[updatePlatform2.ordinal()]) {
                case 1:
                    downloadUrlIos = z ? gitHubVersionConfig.getDownloadUrlBeta() : gitHubVersionConfig.getDownloadUrlDirect();
                    break;
                case 2:
                    downloadUrlIos = gitHubVersionConfig.getDownloadUrlWindows();
                    if (downloadUrlIos == null) {
                        downloadUrlIos = gitHubVersionConfig.getDownloadUrlDirect();
                    }
                    break;
                case 3:
                    downloadUrlIos = gitHubVersionConfig.getDownloadUrlMac();
                    if (downloadUrlIos == null) {
                        downloadUrlIos = gitHubVersionConfig.getDownloadUrlDirect();
                    }
                    break;
                case 4:
                    downloadUrlIos = gitHubVersionConfig.getDownloadUrlLinux();
                    if (downloadUrlIos == null) {
                        downloadUrlIos = gitHubVersionConfig.getDownloadUrlDirect();
                    }
                    break;
                case 5:
                    downloadUrlIos = gitHubVersionConfig.getDownloadUrlIos();
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            String str7 = downloadUrlIos;
            if (downloadUrlIos != null) {
                str4 = !StringsKt.isBlank(downloadUrlIos) ? downloadUrlIos : null;
                if (str4 == null) {
                    str4 = str3;
                }
            } else {
                str4 = str3;
            }
            String str8 = str4;
            String str9 = str4;
            Intrinsics.checkNotNullParameter(updatePlatform2, "<this>");
            Intrinsics.checkNotNullParameter(str9, "url");
            String lowerCase = StringsKt.substringBefore$default(StringsKt.substringBefore$default(str9, '?', (String) null, 2, (Object) null), '#', (String) null, 2, (Object) null).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            switch (UpdateInstallerKt.WhenMappings.$EnumSwitchMapping$0[updatePlatform2.ordinal()]) {
                case 1:
                    zEndsWith$default = StringsKt.endsWith$default(lowerCase, ".apk", false, 2, (Object) null);
                    break;
                case 2:
                case 3:
                case 4:
                    zEndsWith$default = false;
                    break;
                case 5:
                    zEndsWith$default = StringsKt.startsWith$default(str9, "https://apps.apple.com/", false, 2, (Object) null) || StringsKt.startsWith$default(str9, "itms-apps://", false, 2, (Object) null) || StringsKt.startsWith$default(str9, "https://testflight.apple.com/", false, 2, (Object) null);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            String str10 = zEndsWith$default ? str8 : null;
            if (str10 == null) {
                str10 = "";
            }
            String str11 = str10;
            String str12 = str7 != null ? SetsKt.setOf(new UpdatePlatform[]{UpdatePlatform.WINDOWS, UpdatePlatform.MACOS, UpdatePlatform.LINUX}).contains(updatePlatform2) && StringsKt.isBlank(str11) && StringsKt.startsWith(str7, "https://", true) && !StringsKt.endsWith(StringsKt.substringBefore$default(StringsKt.substringBefore$default(str7, '?', (String) null, 2, (Object) null), '#', (String) null, 2, (Object) null), ".apk", true) ? str7 : null : null;
            String str13 = str5;
            String str14 = str2;
            String str15 = str11;
            String str16 = str12;
            if (str16 == null) {
                String downloadUrlWeb = gitHubVersionConfig.getDownloadUrlWeb();
                if (downloadUrlWeb != null) {
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = !StringsKt.isBlank(downloadUrlWeb) ? downloadUrlWeb : null;
                } else {
                    str16 = null;
                }
                if (str16 == null) {
                    str16 = UpdateChecker.DOWNLOAD_WEB_URL;
                }
            }
            return new UpdateInfo(str13, str14, str15, str16, CollectionsKt.joinToString$default(list, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, Companion::parseVersionConfig$lambda$5, 30, (Object) null), list, true);
        }

        private static final CharSequence parseVersionConfig$lambda$5(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return "• " + it;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:93:0x0387  */
        private UpdateInfo parseVersionConfig$KawaiiAnimesKMP_composeApp(String rawJson, int currentVersionCode, String currentVersionName, String defaultDownloadUrl, UpdatePlatform platform, boolean testingChannel) throws NoWhenBranchMatchedException {
            int iIntValue;
            ArrayList arrayListEmptyList;
            String downloadUrlIos;
            String str;
            boolean zEndsWith$default;
            Intrinsics.checkNotNullParameter(rawJson, "rawJson");
            Intrinsics.checkNotNullParameter(currentVersionName, "currentVersionName");
            Intrinsics.checkNotNullParameter(defaultDownloadUrl, "defaultDownloadUrl");
            Intrinsics.checkNotNullParameter(platform, "platform");
            Json this_$iv = UpdateChecker.versionJson;
            this_$iv.getSerializersModule();
            GitHubVersionConfig config = (GitHubVersionConfig) this_$iv.decodeFromString(GitHubVersionConfig.INSTANCE.serializer(), rawJson);
            Integer versionCode = config.getVersionCode();
            if (versionCode != null) {
                iIntValue = versionCode.intValue();
            } else {
                Integer minVersionCode = config.getMinVersionCode();
                if (minVersionCode == null) {
                    throw new IllegalStateException("El JSON de actualización no contiene versionCode".toString());
                }
                iIntValue = minVersionCode.intValue();
            }
            int latestVersionCode = iIntValue;
            if (currentVersionCode >= latestVersionCode) {
                return null;
            }
            String versionName = config.getVersionName();
            if (versionName == null) {
                versionName = config.getLatestVersionName();
                if (versionName == null) {
                    versionName = String.valueOf(latestVersionCode);
                }
            }
            String latestVersionName = versionName;
            Iterable changelog = config.getChangelog();
            switch ((int) SwitchBootstraps.typeSwitch(MethodHandles.lookup(), "typeSwitch", MethodType.methodType(Integer.TYPE, Object.class, Integer.TYPE), JsonArray.class, JsonPrimitive.class).dynamicInvoker().invoke(changelog, 0) /* invoke-custom */) {
                case 0:
                    Iterable $this$mapNotNullTo$iv$iv = changelog;
                    Collection destination$iv$iv = new ArrayList();
                    Iterator it = $this$mapNotNullTo$iv$iv.iterator();
                    while (it.hasNext()) {
                        String contentOrNull = JsonElementKt.getContentOrNull(JsonElementKt.getJsonPrimitive((JsonElement) it.next()));
                        String string = contentOrNull != null ? StringsKt.trim(contentOrNull).toString() : null;
                        if (string != null) {
                            destination$iv$iv.add(string);
                        }
                    }
                    Iterable $this$filterTo$iv$iv = (List) destination$iv$iv;
                    Collection destination$iv$iv2 = new ArrayList();
                    for (Object element$iv$iv : $this$filterTo$iv$iv) {
                        if (((String) element$iv$iv).length() > 0) {
                            destination$iv$iv2.add(element$iv$iv);
                        }
                    }
                    arrayListEmptyList = (List) destination$iv$iv2;
                    break;
                case 1:
                    String contentOrNull2 = JsonElementKt.getContentOrNull((JsonPrimitive) changelog);
                    if (contentOrNull2 == null) {
                        contentOrNull2 = "";
                    }
                    String str2 = contentOrNull2;
                    Intrinsics.checkNotNullParameter(contentOrNull2, "rawHtml");
                    if (StringsKt.isBlank(str2)) {
                        arrayListEmptyList = CollectionsKt.emptyList();
                    } else {
                        List listLines = StringsKt.lines(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(new Regex("<[^>]*>").replace(new Regex("(?i)</p>|<br\\s*/?>|</li>|</div>").replace(str2, "\n"), ""), "&nbsp;", " ", false, 4, (Object) null), "&amp;", "&", false, 4, (Object) null), "&lt;", "<", false, 4, (Object) null), "&gt;", ">", false, 4, (Object) null));
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listLines, 10));
                        Iterator it2 = listLines.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(StringsKt.trim(StringsKt.removePrefix(StringsKt.removePrefix(StringsKt.removePrefix(StringsKt.trim((String) it2.next()).toString(), "•"), "-"), "*")).toString());
                        }
                        ArrayList arrayList2 = arrayList;
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : arrayList2) {
                            if (((String) obj).length() > 0) {
                                arrayList3.add(obj);
                            }
                        }
                        arrayListEmptyList = arrayList3;
                    }
                    break;
                default:
                    arrayListEmptyList = CollectionsKt.emptyList();
                    break;
            }
            List changelogList = arrayListEmptyList;
            switch (WhenMappings.$EnumSwitchMapping$0[platform.ordinal()]) {
                case 1:
                    downloadUrlIos = testingChannel ? config.getDownloadUrlBeta() : config.getDownloadUrlDirect();
                    break;
                case 2:
                    downloadUrlIos = config.getDownloadUrlWindows();
                    if (downloadUrlIos == null) {
                        downloadUrlIos = config.getDownloadUrlDirect();
                    }
                    break;
                case 3:
                    downloadUrlIos = config.getDownloadUrlMac();
                    if (downloadUrlIos == null) {
                        downloadUrlIos = config.getDownloadUrlDirect();
                    }
                    break;
                case 4:
                    downloadUrlIos = config.getDownloadUrlLinux();
                    if (downloadUrlIos == null) {
                        downloadUrlIos = config.getDownloadUrlDirect();
                    }
                    break;
                case 5:
                    downloadUrlIos = config.getDownloadUrlIos();
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            String platformUrl = downloadUrlIos;
            if (downloadUrlIos != null) {
                str = !StringsKt.isBlank(downloadUrlIos) ? downloadUrlIos : null;
                if (str == null) {
                    str = defaultDownloadUrl;
                }
            } else {
                str = defaultDownloadUrl;
            }
            String str3 = str;
            String it3 = str;
            Intrinsics.checkNotNullParameter(platform, "<this>");
            Intrinsics.checkNotNullParameter(it3, "url");
            String lowerCase = StringsKt.substringBefore$default(StringsKt.substringBefore$default(it3, '?', (String) null, 2, (Object) null), '#', (String) null, 2, (Object) null).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            switch (UpdateInstallerKt.WhenMappings.$EnumSwitchMapping$0[platform.ordinal()]) {
                case 1:
                    zEndsWith$default = StringsKt.endsWith$default(lowerCase, ".apk", false, 2, (Object) null);
                    break;
                case 2:
                case 3:
                case 4:
                    zEndsWith$default = false;
                    break;
                case 5:
                    zEndsWith$default = StringsKt.startsWith$default(it3, "https://apps.apple.com/", false, 2, (Object) null) || StringsKt.startsWith$default(it3, "itms-apps://", false, 2, (Object) null) || StringsKt.startsWith$default(it3, "https://testflight.apple.com/", false, 2, (Object) null);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            String str4 = zEndsWith$default ? str3 : null;
            if (str4 == null) {
                str4 = "";
            }
            String directUrl = str4;
            String desktopDownloadPage = platformUrl != null ? SetsKt.setOf(new UpdatePlatform[]{UpdatePlatform.WINDOWS, UpdatePlatform.MACOS, UpdatePlatform.LINUX}).contains(platform) && StringsKt.isBlank(directUrl) && StringsKt.startsWith(platformUrl, "https://", true) && !StringsKt.endsWith(StringsKt.substringBefore$default(StringsKt.substringBefore$default(platformUrl, '?', (String) null, 2, (Object) null), '#', (String) null, 2, (Object) null), ".apk", true) ? platformUrl : null : null;
            String str5 = latestVersionName;
            String str6 = currentVersionName;
            String str7 = directUrl;
            String str8 = desktopDownloadPage;
            if (str8 == null) {
                String it4 = config.getDownloadUrlWeb();
                if (it4 != null) {
                    str5 = str5;
                    str6 = str6;
                    str7 = str7;
                    str8 = !StringsKt.isBlank(it4) ? it4 : null;
                } else {
                    str8 = null;
                }
                if (str8 == null) {
                    str8 = UpdateChecker.DOWNLOAD_WEB_URL;
                }
            }
            return new UpdateInfo(str5, str6, str7, str8, CollectionsKt.joinToString$default(changelogList, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, Companion::parseVersionConfig$lambda$5, 30, (Object) null), changelogList, true);
        }
    }

    private static final Unit versionJson$lambda$0(JsonBuilder $this$Json) {
        Intrinsics.checkNotNullParameter($this$Json, "$this$Json");
        $this$Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.update.UpdateChecker$checkForUpdate$2, reason: invalid class name */
    /* JADX INFO: compiled from: UpdateChecker.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/update/UpdateChecker$checkForUpdate$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInfo;", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "UpdateChecker.kt", l = {193, 154}, nl = {192, 155}, i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1"}, n = {"versionJsonUrl", "$this$get_u24default$iv", "urlString$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "versionJsonUrl", "response"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.update.UpdateChecker$checkForUpdate$2", v = 2)
    @SourceDebugExtension({"SMAP\nUpdateChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdateChecker.kt\ncom/darkdeveloper/kawaiianimes/data/update/UpdateChecker$checkForUpdate$2\n+ 2 builders.kt\nio/ktor/client/request/BuildersKt\n+ 3 builders.kt\nio/ktor/client/request/BuildersKt$get$4\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Logger.kt\nco/touchlab/kermit/Logger\n+ 6 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,181:1\n592#2,4:182\n377#2:186\n596#2,2:187\n598#2:190\n201#2,2:191\n42#2:193\n594#3:189\n1#4:194\n71#5,2:195\n73#5:206\n102#5,2:207\n104#5:218\n133#5,2:219\n135#5:230\n31#6,9:197\n31#6,9:209\n31#6,9:221\n*S KotlinDebug\n*F\n+ 1 UpdateChecker.kt\ncom/darkdeveloper/kawaiianimes/data/update/UpdateChecker$checkForUpdate$2\n*L\n152#1:182,4\n152#1:186\n152#1:187,2\n152#1:190\n152#1:191,2\n152#1:193\n152#1:189\n165#1:195,2\n165#1:206\n167#1:207,2\n167#1:218\n176#1:219,2\n176#1:230\n165#1:197,9\n167#1:209,9\n176#1:221,9\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super UpdateInfo>, Object> {
        private Object L$0;
        private Object L$1;
        private Object L$2;
        private Object L$3;
        private Object L$4;
        private Object L$5;
        private Object L$6;
        private Object L$7;
        private int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return UpdateChecker.this.new AnonymousClass2(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super UpdateInfo> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:18:0x0078  */
        /* JADX WARN: Code duplicated, block: B:20:0x0085  */
        /* JADX WARN: Code duplicated, block: B:21:0x008a  */
        /* JADX WARN: Code duplicated, block: B:35:0x0182 A[Catch: CancellationException -> 0x0299, Exception -> 0x029c, TryCatch #2 {CancellationException -> 0x0299, Exception -> 0x029c, blocks: (B:26:0x0099, B:33:0x0174, B:35:0x0182, B:36:0x019a, B:37:0x019b, B:44:0x01f7, B:46:0x0220, B:48:0x024f, B:50:0x0259, B:52:0x0288, B:32:0x016f, B:43:0x01f2), top: B:66:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:37:0x019b A[Catch: CancellationException -> 0x0299, Exception -> 0x029c, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x0299, Exception -> 0x029c, blocks: (B:26:0x0099, B:33:0x0174, B:35:0x0182, B:36:0x019a, B:37:0x019b, B:44:0x01f7, B:46:0x0220, B:48:0x024f, B:50:0x0259, B:52:0x0288, B:32:0x016f, B:43:0x01f2), top: B:66:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:40:0x01df  */
        /* JADX WARN: Code duplicated, block: B:46:0x0220 A[Catch: CancellationException -> 0x0299, Exception -> 0x029c, TryCatch #2 {CancellationException -> 0x0299, Exception -> 0x029c, blocks: (B:26:0x0099, B:33:0x0174, B:35:0x0182, B:36:0x019a, B:37:0x019b, B:44:0x01f7, B:46:0x0220, B:48:0x024f, B:50:0x0259, B:52:0x0288, B:32:0x016f, B:43:0x01f2), top: B:66:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:48:0x024f A[Catch: CancellationException -> 0x0299, Exception -> 0x029c, TryCatch #2 {CancellationException -> 0x0299, Exception -> 0x029c, blocks: (B:26:0x0099, B:33:0x0174, B:35:0x0182, B:36:0x019a, B:37:0x019b, B:44:0x01f7, B:46:0x0220, B:48:0x024f, B:50:0x0259, B:52:0x0288, B:32:0x016f, B:43:0x01f2), top: B:66:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:50:0x0259 A[Catch: CancellationException -> 0x0299, Exception -> 0x029c, TryCatch #2 {CancellationException -> 0x0299, Exception -> 0x029c, blocks: (B:26:0x0099, B:33:0x0174, B:35:0x0182, B:36:0x019a, B:37:0x019b, B:44:0x01f7, B:46:0x0220, B:48:0x024f, B:50:0x0259, B:52:0x0288, B:32:0x016f, B:43:0x01f2), top: B:66:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:52:0x0288 A[Catch: CancellationException -> 0x0299, Exception -> 0x029c, TryCatch #2 {CancellationException -> 0x0299, Exception -> 0x029c, blocks: (B:26:0x0099, B:33:0x0174, B:35:0x0182, B:36:0x019a, B:37:0x019b, B:44:0x01f7, B:46:0x0220, B:48:0x024f, B:50:0x0259, B:52:0x0288, B:32:0x016f, B:43:0x01f2), top: B:66:0x0009 }] */
        /* JADX WARN: Type inference failed for: r0v2, types: [int, java.lang.Throwable] */
        public final Object invokeSuspend(Object $result) throws NoWhenBranchMatchedException {
            UpdateInfo updateInfo;
            Object objBodyAsText$default;
            String versionJsonUrl;
            Object objExecute;
            int currentVersionCode;
            String currentVersionName;
            UpdateInfo update;
            BaseLogger this_$iv$iv;
            BaseLogger this_$iv$iv2;
            HttpResponse response;
            String str;
            String property;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r0 = this.label;
            try {
                switch (r0) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        if (SetsKt.setOf(new String[]{"dev", "testing"}).contains(System.getProperty("kawaii.env")) && (property = System.getProperty("kawaii.updateConfigUrl")) != null) {
                            String str2 = !StringsKt.isBlank(property) ? property : null;
                            String str3 = str2;
                            if (str2 != null) {
                                str = str3;
                            } else if (Intrinsics.areEqual(System.getProperty("kawaii.env"), "testing")) {
                                str = "";
                            } else {
                                str = "https://raw.githubusercontent.com/animelhd/kawaii-animes/refs/heads/main/version_pc.json";
                            }
                        } else if (Intrinsics.areEqual(System.getProperty("kawaii.env"), "testing")) {
                            str = "";
                        } else {
                            str = "https://raw.githubusercontent.com/animelhd/kawaii-animes/refs/heads/main/version_pc.json";
                        }
                        versionJsonUrl = str;
                        if (StringsKt.isBlank(str)) {
                            return null;
                        }
                        HttpClient $this$get_u24default$iv = UpdateChecker.this.httpClient;
                        HttpRequestBuilder builder$iv$iv$iv = new HttpRequestBuilder();
                        HttpRequestKt.url(builder$iv$iv$iv, versionJsonUrl);
                        builder$iv$iv$iv.setMethod(HttpMethod.Get);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(versionJsonUrl);
                        this.L$1 = SpillingKt.nullOutSpilledVariable($this$get_u24default$iv);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(versionJsonUrl);
                        this.L$3 = SpillingKt.nullOutSpilledVariable($this$get_u24default$iv);
                        this.L$4 = SpillingKt.nullOutSpilledVariable($this$get_u24default$iv);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(builder$iv$iv$iv);
                        this.L$6 = SpillingKt.nullOutSpilledVariable($this$get_u24default$iv);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(builder$iv$iv$iv);
                        this.label = 1;
                        objExecute = new HttpStatement(builder$iv$iv$iv, $this$get_u24default$iv).execute((Continuation) this);
                        if (objExecute == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        response = (HttpResponse) objExecute;
                        if (!HttpStatusCodeKt.isSuccess(response.getStatus())) {
                            throw new IllegalStateException(("Error HTTP " + response.getStatus().getValue() + " al consultar la actualización").toString());
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable(versionJsonUrl);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(response);
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.label = 2;
                        objBodyAsText$default = HttpResponseKt.bodyAsText$default(response, (Charset) null, (Continuation) this, 1, (Object) null);
                        if (objBodyAsText$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        String body = (String) objBodyAsText$default;
                        currentVersionCode = UpdateChecker_desktopKt.getAppVersionCode();
                        currentVersionName = UpdateChecker_desktopKt.getAppVersionName();
                        update = Companion.parseVersionConfig$KawaiiAnimesKMP_composeApp$default$665791b(UpdateChecker.INSTANCE, body, currentVersionCode, currentVersionName, "", null, Intrinsics.areEqual(System.getProperty("kawaii.env"), "testing"), 16);
                        if (update == null) {
                            BaseLogger baseLogger = UpdateChecker.this.log;
                            baseLogger.getTag();
                            this_$iv$iv2 = baseLogger;
                            if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                                String str4 = "App is up to date (" + currentVersionName + ")";
                            }
                        } else {
                            BaseLogger baseLogger2 = UpdateChecker.this.log;
                            baseLogger2.getTag();
                            this_$iv$iv = baseLogger2;
                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                                String str5 = "Update available on GitHub: " + currentVersionCode + " (" + currentVersionName + ") → " + update.getLatestVersion();
                            }
                        }
                        updateInfo = update;
                        return updateInfo;
                    case 1:
                        versionJsonUrl = (String) this.L$0;
                        ResultKt.throwOnFailure($result);
                        objExecute = $result;
                        response = (HttpResponse) objExecute;
                        if (!HttpStatusCodeKt.isSuccess(response.getStatus())) {
                            throw new IllegalStateException(("Error HTTP " + response.getStatus().getValue() + " al consultar la actualización").toString());
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable(versionJsonUrl);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(response);
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.label = 2;
                        objBodyAsText$default = HttpResponseKt.bodyAsText$default(response, (Charset) null, (Continuation) this, 1, (Object) null);
                        if (objBodyAsText$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        String body2 = (String) objBodyAsText$default;
                        currentVersionCode = UpdateChecker_desktopKt.getAppVersionCode();
                        currentVersionName = UpdateChecker_desktopKt.getAppVersionName();
                        update = Companion.parseVersionConfig$KawaiiAnimesKMP_composeApp$default$665791b(UpdateChecker.INSTANCE, body2, currentVersionCode, currentVersionName, "", null, Intrinsics.areEqual(System.getProperty("kawaii.env"), "testing"), 16);
                        if (update == null) {
                            BaseLogger baseLogger3 = UpdateChecker.this.log;
                            baseLogger3.getTag();
                            this_$iv$iv2 = baseLogger3;
                            if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                                String str6 = "App is up to date (" + currentVersionName + ")";
                            }
                        } else {
                            BaseLogger baseLogger4 = UpdateChecker.this.log;
                            baseLogger4.getTag();
                            this_$iv$iv = baseLogger4;
                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                                String str7 = "Update available on GitHub: " + currentVersionCode + " (" + currentVersionName + ") → " + update.getLatestVersion();
                            }
                        }
                        updateInfo = update;
                        return updateInfo;
                    case 2:
                        ResultKt.throwOnFailure($result);
                        objBodyAsText$default = $result;
                        String body3 = (String) objBodyAsText$default;
                        currentVersionCode = UpdateChecker_desktopKt.getAppVersionCode();
                        currentVersionName = UpdateChecker_desktopKt.getAppVersionName();
                        update = Companion.parseVersionConfig$KawaiiAnimesKMP_composeApp$default$665791b(UpdateChecker.INSTANCE, body3, currentVersionCode, currentVersionName, "", null, Intrinsics.areEqual(System.getProperty("kawaii.env"), "testing"), 16);
                        if (update == null) {
                            BaseLogger baseLogger5 = UpdateChecker.this.log;
                            baseLogger5.getTag();
                            this_$iv$iv2 = baseLogger5;
                            if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                                String str8 = "App is up to date (" + currentVersionName + ")";
                            }
                        } else {
                            BaseLogger baseLogger6 = UpdateChecker.this.log;
                            baseLogger6.getTag();
                            this_$iv$iv = baseLogger6;
                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                                String str9 = "Update available on GitHub: " + currentVersionCode + " (" + currentVersionName + ") → " + update.getLatestVersion();
                            }
                        }
                        updateInfo = update;
                        return updateInfo;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (CancellationException e) {
                throw r0;
            } catch (Exception e2) {
                BaseLogger baseLogger7 = UpdateChecker.this.log;
                baseLogger7.getTag();
                BaseLogger this_$iv$iv3 = baseLogger7;
                if (this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                    String str10 = "Update check failed: " + e2.getMessage();
                }
                updateInfo = null;
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Object checkForUpdate(Continuation<? super UpdateInfo> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
    }
}
