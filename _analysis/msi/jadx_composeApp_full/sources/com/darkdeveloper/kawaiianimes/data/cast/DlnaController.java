package com.darkdeveloper.kawaiianimes.data.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

/* JADX INFO: compiled from: DlnaController.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DlnaController.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:\u0001jB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0012\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0002J\u000e\u00104\u001a\u00020\b2\u0006\u00105\u001a\u00020\u000eJ\b\u00106\u001a\u00020\u000bH\u0002J\u001d\u00107\u001a\u00020\b2\u0006\u00105\u001a\u00020\u000e2\u0006\u00108\u001a\u00020\u000eH\u0000¢\u0006\u0002\b9J<\u0010:\u001a\u0004\u0018\u00010\u000e2\u0006\u0010;\u001a\u00020\u000e2\u0006\u0010<\u001a\u00020\u000e2\b\b\u0002\u0010=\u001a\u00020\u000e2\b\b\u0002\u0010>\u001a\u00020?2\u000e\b\u0002\u0010@\u001a\b\u0012\u0004\u0012\u00020\b0\nJ\u0006\u0010A\u001a\u00020\bJ\u0006\u0010B\u001a\u00020\bJ\u0006\u0010C\u001a\u00020\bJ\u000e\u0010D\u001a\u00020\b2\u0006\u0010E\u001a\u00020?J\r\u0010F\u001a\u0004\u0018\u00010G¢\u0006\u0002\u0010HJ\u000e\u0010I\u001a\u00020\b2\u0006\u0010J\u001a\u00020GJ\r\u0010K\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010LJ\u000e\u0010M\u001a\u00020\b2\u0006\u0010N\u001a\u00020\bJ\b\u0010O\u001a\u00020\u000bH\u0002J\b\u0010P\u001a\u0004\u0018\u00010QJ\b\u0010R\u001a\u0004\u0018\u00010\u000eJC\u0010S\u001a\u0004\u0018\u0001HT\"\u0004\b\u0000\u0010T2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010U\u001a\u00020\u000e2\u0006\u0010V\u001a\u00020\u000e2\u0014\u0010W\u001a\u0010\u0012\u0004\u0012\u00020X\u0012\u0006\u0012\u0004\u0018\u0001HT0/H\u0002¢\u0006\u0002\u0010YJ\u0010\u0010Z\u001a\u00020?2\u0006\u0010[\u001a\u00020\u000eH\u0002J\"\u0010\\\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010U\u001a\u00020\u000e2\u0006\u0010V\u001a\u00020\u000eH\u0002J\"\u0010]\u001a\u00020\u000e2\u0006\u0010^\u001a\u00020\u000e2\u0006\u0010_\u001a\u00020\u000e2\b\b\u0002\u0010`\u001a\u00020\u000eH\u0002J\u0010\u0010a\u001a\u00020\u000e2\u0006\u00105\u001a\u00020\u000eH\u0002J\u0010\u0010b\u001a\u00020\u000e2\u0006\u0010c\u001a\u00020\u000eH\u0002J\u0010\u0010d\u001a\u00020\u000e2\u0006\u0010e\u001a\u00020?H\u0002J\u0012\u0010f\u001a\u0004\u0018\u00010\u000e2\u0006\u00108\u001a\u00020\u000eH\u0002J\u001a\u0010c\u001a\u0004\u0018\u00010\u000e2\u0006\u0010g\u001a\u00020X2\u0006\u0010h\u001a\u00020\u000eH\u0002J\u0010\u0010i\u001a\u00020X2\u0006\u00108\u001a\u00020\u000eH\u0002RN\u0010\u0004\u001aB\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\b0\b \u0007* \u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\b0\b\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u00020\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u001f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\"\u0010\"\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\"\u0010$\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0011\u0010&\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b'\u0010\u0016R\u000e\u0010(\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010*\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b+\u0010!R\"\u0010,\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b-\u0010!R(\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b\u0018\u00010/X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103Ê\u0001\f\bl\u0012\b\bm\u0012\u0004\b\u0003\u0010\u0000¨\u0006k"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaController;", "", "<init>", "()V", "activeConnections", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "Ljava/net/HttpURLConnection;", "kotlin.jvm.PlatformType", "", "pendingCancellation", "Lkotlin/Function0;", "", "openConnection", "url", "", "disconnect", "connection", "log", "Lco/touchlab/kermit/Logger;", "controlUrl", "hasAvTransport", "getHasAvTransport$KawaiiAnimesKMP_composeApp", "()Z", "renderingUrl", "renderingType", "renderingDescription", "volumeRangeLoaded", "volumeMin", "", "volumeMax", "value", "stableId", "getStableId", "()Ljava/lang/String;", "manufacturer", "getManufacturer", "model", "getModel", "supportsVolume", "getSupportsVolume", "transportType", "preferredSeekUnit", "deviceName", "getDeviceName", "lastError", "getLastError", "onDiagnostic", "Lkotlin/Function1;", "getOnDiagnostic", "()Lkotlin/jvm/functions/Function1;", "setOnDiagnostic", "(Lkotlin/jvm/functions/Function1;)V", "connect", "locationUrl", "resetDescription", "connectDescription", "xml", "connectDescription$KawaiiAnimesKMP_composeApp", "playMedia", "mediaUrl", "title", "mimeType", "durationMs", "", "continuePlayback", "play", "pause", "stop", "seek", "positionMs", "getVolume", "", "()Ljava/lang/Float;", "setVolume", "volume", "getMute", "()Ljava/lang/Boolean;", "setMute", "muted", "loadVolumeRange", "getPositionInfo", "Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaController$PositionInfo;", "getTransportState", "sendSoapQuery", "T", "soapAction", "body", "parser", "Lorg/w3c/dom/Document;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "parseTime", "timeStr", "sendSoapAction", "soapEnvelope", "action", "innerXml", "serviceType", "extractBaseUrl", "escapeXml", "text", "formatTime", "ms", "parseSoapFault", "doc", "tag", "parseXml", "PositionInfo", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nDlnaController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DlnaController.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DlnaController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Logger.kt\nco/touchlab/kermit/Logger\n+ 4 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,552:1\n1#2:553\n164#3,2:554\n166#3:565\n71#3,2:566\n73#3:577\n71#3,2:578\n73#3:589\n102#3,2:590\n104#3:601\n133#3,2:602\n135#3:613\n164#3,2:614\n166#3:625\n164#3,2:626\n166#3:637\n102#3,2:638\n104#3:649\n102#3,2:650\n104#3:661\n164#3,2:662\n166#3:673\n102#3,2:674\n104#3:685\n164#3,2:686\n166#3:697\n71#3,2:698\n73#3:709\n71#3,2:710\n73#3:721\n164#3,2:722\n166#3:733\n164#3,2:734\n166#3:745\n31#4,9:556\n31#4,9:568\n31#4,9:580\n31#4,9:592\n31#4,9:604\n31#4,9:616\n31#4,9:628\n31#4,9:640\n31#4,9:652\n31#4,9:664\n31#4,9:676\n31#4,9:688\n31#4,9:700\n31#4,9:712\n31#4,9:724\n31#4,9:736\n2199#5,2:746\n*S KotlinDebug\n*F\n+ 1 DlnaController.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DlnaController\n*L\n94#1:554,2\n94#1:565\n129#1:566,2\n129#1:577\n148#1:578,2\n148#1:589\n156#1:590,2\n156#1:601\n167#1:602,2\n167#1:613\n172#1:614,2\n172#1:625\n189#1:626,2\n189#1:637\n194#1:638,2\n194#1:649\n195#1:650,2\n195#1:661\n232#1:662,2\n232#1:673\n238#1:674,2\n238#1:685\n253#1:686,2\n253#1:697\n444#1:698,2\n444#1:709\n464#1:710,2\n464#1:721\n479#1:722,2\n479#1:733\n484#1:734,2\n484#1:745\n94#1:556,9\n129#1:568,9\n148#1:580,9\n156#1:592,9\n167#1:604,9\n172#1:616,9\n189#1:628,9\n194#1:640,9\n195#1:652,9\n232#1:664,9\n238#1:676,9\n253#1:688,9\n444#1:700,9\n464#1:712,9\n479#1:724,9\n484#1:736,9\n34#1:746,2\n*E\n"})
public final class DlnaController {
    private String controlUrl;
    private String renderingUrl;
    private String renderingDescription;
    private boolean volumeRangeLoaded;
    private int volumeMin;
    private String stableId;
    private String manufacturer;
    private String model;
    private String deviceName;
    private String lastError;
    private Function1<? super String, Unit> onDiagnostic;

    @JvmField
    private static int $stable;
    private final ConcurrentHashMap.KeySetView<HttpURLConnection, Boolean> activeConnections = ConcurrentHashMap.newKeySet();
    private final Logger log = Logger.Companion.withTag("DlnaController");
    private String renderingType = "urn:schemas-upnp-org:service:RenderingControl:1";
    private int volumeMax = 100;
    private String transportType = "urn:schemas-upnp-org:service:AVTransport:1";
    private String preferredSeekUnit = "REL_TIME";

    public final Function0<Unit> pendingCancellation() {
        ConcurrentHashMap.KeySetView<HttpURLConnection, Boolean> keySetView = this.activeConnections;
        Intrinsics.checkNotNullExpressionValue(keySetView, "activeConnections");
        List list = CollectionsKt.toList(keySetView);
        return () -> {
            return pendingCancellation$lambda$0(r0, r1);
        };
    }

    private static final Unit pendingCancellation$lambda$0(List $pending, DlnaController this$0) {
        Iterator it = $pending.iterator();
        while (it.hasNext()) {
            HttpURLConnection it2 = (HttpURLConnection) it.next();
            try {
                Result.Companion companion = Result.Companion;
                it2.disconnect();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
        return Unit.INSTANCE;
    }

    private final HttpURLConnection openConnection(String url) throws IOException {
        URLConnection uRLConnectionOpenConnection = new URL(url).openConnection();
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection it = (HttpURLConnection) uRLConnectionOpenConnection;
        this.activeConnections.add(it);
        return it;
    }

    private final void disconnect(HttpURLConnection connection) {
        if (connection != null) {
            this.activeConnections.remove(connection);
            connection.disconnect();
        }
    }

    public final boolean getHasAvTransport$KawaiiAnimesKMP_composeApp() {
        return this.controlUrl != null;
    }

    public final String getStableId() {
        return this.stableId;
    }

    public final String getManufacturer() {
        return this.manufacturer;
    }

    public final String getModel() {
        return this.model;
    }

    public final boolean getSupportsVolume() {
        return this.renderingUrl != null;
    }

    public final String getDeviceName() {
        return this.deviceName;
    }

    public final String getLastError() {
        return this.lastError;
    }

    private Function1<String, Unit> getOnDiagnostic() {
        return this.onDiagnostic;
    }

    private void setOnDiagnostic(Function1<? super String, Unit> function1) {
        this.onDiagnostic = function1;
    }

    public final boolean connect(String locationUrl) {
        boolean zConnectDescription$KawaiiAnimesKMP_composeApp;
        Intrinsics.checkNotNullParameter(locationUrl, "locationUrl");
        resetDescription();
        try {
            try {
                HttpURLConnection connection = openConnection(locationUrl);
                connection.setConnectTimeout(5000);
                connection.setReadTimeout(5000);
                InputStream inputStream = connection.getInputStream();
                try {
                    InputStream it = inputStream;
                    Intrinsics.checkNotNull(it);
                    String text = TextStreamsKt.readText(new BufferedReader(new InputStreamReader(it, Charsets.UTF_8), 8192));
                    CloseableKt.closeFinally(inputStream, (Throwable) null);
                    zConnectDescription$KawaiiAnimesKMP_composeApp = connectDescription$KawaiiAnimesKMP_composeApp(locationUrl, text);
                    disconnect(connection);
                    return zConnectDescription$KawaiiAnimesKMP_composeApp;
                } catch (Throwable th) {
                    CloseableKt.closeFinally(inputStream, (Throwable) null);
                    throw th;
                }
            } catch (Exception e) {
                String message = e.getMessage();
                if (message == null) {
                    message = e.getClass().getSimpleName();
                }
                this.lastError = message;
                BaseLogger baseLogger = this.log;
                Exception exc = e;
                baseLogger.getTag();
                BaseLogger this_$iv$iv = baseLogger;
                if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Error) <= 0) {
                    String str = "Error al obtener descripción: " + locationUrl;
                }
                zConnectDescription$KawaiiAnimesKMP_composeApp = false;
                disconnect(null);
            }
        } catch (Throwable th2) {
            disconnect(null);
            throw th2;
        }
    }

    private final void resetDescription() {
        this.controlUrl = null;
        this.renderingUrl = null;
        this.renderingDescription = null;
        this.volumeRangeLoaded = false;
        this.volumeMin = 0;
        this.volumeMax = 100;
        this.deviceName = null;
        this.stableId = null;
        this.manufacturer = null;
        this.model = null;
        this.lastError = null;
        this.preferredSeekUnit = "REL_TIME";
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0390  */
    /* JADX WARN: Code duplicated, block: B:124:0x0320 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x0395 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x0395 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0078  */
    /* JADX WARN: Code duplicated, block: B:78:0x02ba A[Catch: Exception -> 0x03e3, TryCatch #0 {Exception -> 0x03e3, blocks: (B:3:0x0010, B:5:0x0047, B:7:0x0054, B:18:0x0079, B:20:0x00b1, B:21:0x00bd, B:24:0x00cf, B:27:0x0100, B:29:0x0116, B:32:0x0123, B:33:0x0128, B:34:0x014c, B:43:0x0173, B:45:0x017e, B:37:0x0159, B:55:0x01ab, B:40:0x0166, B:51:0x0198, B:59:0x01bb, B:60:0x01c1, B:62:0x01ed, B:63:0x01f7, B:65:0x020f, B:70:0x0222, B:72:0x025d, B:73:0x026d, B:74:0x026e, B:76:0x02a9, B:102:0x0395, B:78:0x02ba, B:80:0x02d2, B:85:0x02e5, B:87:0x0320, B:88:0x0330, B:89:0x0331, B:99:0x036d, B:101:0x0392, B:103:0x039b, B:107:0x03a4, B:109:0x03d0), top: B:121:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x02d2 A[Catch: Exception -> 0x03e3, TryCatch #0 {Exception -> 0x03e3, blocks: (B:3:0x0010, B:5:0x0047, B:7:0x0054, B:18:0x0079, B:20:0x00b1, B:21:0x00bd, B:24:0x00cf, B:27:0x0100, B:29:0x0116, B:32:0x0123, B:33:0x0128, B:34:0x014c, B:43:0x0173, B:45:0x017e, B:37:0x0159, B:55:0x01ab, B:40:0x0166, B:51:0x0198, B:59:0x01bb, B:60:0x01c1, B:62:0x01ed, B:63:0x01f7, B:65:0x020f, B:70:0x0222, B:72:0x025d, B:73:0x026d, B:74:0x026e, B:76:0x02a9, B:102:0x0395, B:78:0x02ba, B:80:0x02d2, B:85:0x02e5, B:87:0x0320, B:88:0x0330, B:89:0x0331, B:99:0x036d, B:101:0x0392, B:103:0x039b, B:107:0x03a4, B:109:0x03d0), top: B:121:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:83:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:85:0x02e5 A[Catch: Exception -> 0x03e3, TryCatch #0 {Exception -> 0x03e3, blocks: (B:3:0x0010, B:5:0x0047, B:7:0x0054, B:18:0x0079, B:20:0x00b1, B:21:0x00bd, B:24:0x00cf, B:27:0x0100, B:29:0x0116, B:32:0x0123, B:33:0x0128, B:34:0x014c, B:43:0x0173, B:45:0x017e, B:37:0x0159, B:55:0x01ab, B:40:0x0166, B:51:0x0198, B:59:0x01bb, B:60:0x01c1, B:62:0x01ed, B:63:0x01f7, B:65:0x020f, B:70:0x0222, B:72:0x025d, B:73:0x026d, B:74:0x026e, B:76:0x02a9, B:102:0x0395, B:78:0x02ba, B:80:0x02d2, B:85:0x02e5, B:87:0x0320, B:88:0x0330, B:89:0x0331, B:99:0x036d, B:101:0x0392, B:103:0x039b, B:107:0x03a4, B:109:0x03d0), top: B:121:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0331 A[Catch: Exception -> 0x03e3, TryCatch #0 {Exception -> 0x03e3, blocks: (B:3:0x0010, B:5:0x0047, B:7:0x0054, B:18:0x0079, B:20:0x00b1, B:21:0x00bd, B:24:0x00cf, B:27:0x0100, B:29:0x0116, B:32:0x0123, B:33:0x0128, B:34:0x014c, B:43:0x0173, B:45:0x017e, B:37:0x0159, B:55:0x01ab, B:40:0x0166, B:51:0x0198, B:59:0x01bb, B:60:0x01c1, B:62:0x01ed, B:63:0x01f7, B:65:0x020f, B:70:0x0222, B:72:0x025d, B:73:0x026d, B:74:0x026e, B:76:0x02a9, B:102:0x0395, B:78:0x02ba, B:80:0x02d2, B:85:0x02e5, B:87:0x0320, B:88:0x0330, B:89:0x0331, B:99:0x036d, B:101:0x0392, B:103:0x039b, B:107:0x03a4, B:109:0x03d0), top: B:121:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0355  */
    /* JADX WARN: Code duplicated, block: B:92:0x0359  */
    /* JADX WARN: Code duplicated, block: B:95:0x0363  */
    /* JADX WARN: Code duplicated, block: B:96:0x0368  */
    /* JADX WARN: Code duplicated, block: B:99:0x036d A[Catch: Exception -> 0x03e3, TryCatch #0 {Exception -> 0x03e3, blocks: (B:3:0x0010, B:5:0x0047, B:7:0x0054, B:18:0x0079, B:20:0x00b1, B:21:0x00bd, B:24:0x00cf, B:27:0x0100, B:29:0x0116, B:32:0x0123, B:33:0x0128, B:34:0x014c, B:43:0x0173, B:45:0x017e, B:37:0x0159, B:55:0x01ab, B:40:0x0166, B:51:0x0198, B:59:0x01bb, B:60:0x01c1, B:62:0x01ed, B:63:0x01f7, B:65:0x020f, B:70:0x0222, B:72:0x025d, B:73:0x026d, B:74:0x026e, B:76:0x02a9, B:102:0x0395, B:78:0x02ba, B:80:0x02d2, B:85:0x02e5, B:87:0x0320, B:88:0x0330, B:89:0x0331, B:99:0x036d, B:101:0x0392, B:103:0x039b, B:107:0x03a4, B:109:0x03d0), top: B:121:0x0010 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean connectDescription$KawaiiAnimesKMP_composeApp(String locationUrl, String xml) {
        String str;
        boolean z;
        URI resolved;
        String it;
        boolean z2;
        boolean z3;
        DlnaController dlnaController;
        String it2;
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(locationUrl, "locationUrl");
        Intrinsics.checkNotNullParameter(xml, "xml");
        resetDescription();
        try {
            Document doc = parseXml(xml);
            this.deviceName = text(doc, "friendlyName");
            this.stableId = text(doc, "UDN");
            this.manufacturer = text(doc, "manufacturer");
            this.model = text(doc, "modelName");
            String strText = text(doc, "URLBase");
            if (strText == null || (string2 = StringsKt.trim(strText).toString()) == null) {
                str = locationUrl;
            } else {
                str = string2.length() > 0 ? string2 : null;
                if (str == null) {
                    str = locationUrl;
                }
            }
            String baseUrl = str;
            NodeList serviceNodes = doc.getElementsByTagNameNS("*", "service");
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                String str2 = "Servicios encontrados: " + serviceNodes.getLength();
            }
            int length = serviceNodes.getLength();
            for (int i = 0; i < length; i++) {
                NodeList children = serviceNodes.item(i).getChildNodes();
                String str3 = "";
                Object serviceControlUrl = "";
                String serviceDescription = "";
                int length2 = children.getLength();
                for (int j = 0; j < length2; j++) {
                    Node child = children.item(j);
                    String localName = child.getLocalName();
                    if (localName == null) {
                        localName = child.getNodeName();
                    }
                    String str4 = localName;
                    if (localName != null) {
                        switch (str4.hashCode()) {
                            case -1928370289:
                                if (str4.equals("serviceType")) {
                                    String textContent = child.getTextContent();
                                    String string3 = textContent != null ? StringsKt.trim(textContent).toString() : null;
                                    if (string3 == null) {
                                        string3 = "";
                                    }
                                    str3 = string3;
                                }
                                break;
                            case -1652460917:
                                if (str4.equals("SCPDURL")) {
                                    String textContent2 = child.getTextContent();
                                    if (textContent2 == null) {
                                        textContent2 = "";
                                    }
                                    serviceDescription = textContent2;
                                }
                                break;
                            case 637405906:
                                if (str4.equals("controlURL")) {
                                    Object textContent3 = child.getTextContent();
                                    if (textContent3 == null) {
                                        textContent3 = "";
                                    }
                                    serviceControlUrl = textContent3;
                                }
                                break;
                        }
                    }
                }
                BaseLogger baseLogger2 = this.log;
                baseLogger2.getTag();
                BaseLogger this_$iv$iv2 = baseLogger2;
                if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                    String str5 = "  Servicio: " + str3 + " -> " + serviceControlUrl;
                }
                if (new Regex("urn:schemas-upnp-org:service:AVTransport:[0-9]+").matches(str3)) {
                    if (!StringsKt.isBlank((CharSequence) serviceControlUrl)) {
                        URI resolved2 = new URI(baseUrl).resolve(StringsKt.trim((CharSequence) serviceControlUrl).toString());
                        if (!CollectionsKt.listOf(new String[]{"http", "https"}).contains(resolved2.getScheme())) {
                            throw new IllegalArgumentException("Failed requirement.".toString());
                        }
                        this.controlUrl = resolved2.toString();
                        this.transportType = str3;
                        BaseLogger baseLogger3 = this.log;
                        baseLogger3.getTag();
                        BaseLogger this_$iv$iv3 = baseLogger3;
                        if (this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                            String str6 = "✅ AVTransport encontrado: " + this.controlUrl + " (dispositivo: " + this.deviceName + ")";
                        }
                    } else if (new Regex("urn:schemas-upnp-org:service:RenderingControl:[0-9]+").matches(str3)) {
                        if (StringsKt.isBlank((CharSequence) serviceControlUrl)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z) {
                            resolved = new URI(baseUrl).resolve(StringsKt.trim((CharSequence) serviceControlUrl).toString());
                            if (!CollectionsKt.listOf(new String[]{"http", "https"}).contains(resolved.getScheme())) {
                                throw new IllegalArgumentException("Failed requirement.".toString());
                            }
                            this.renderingUrl = resolved.toString();
                            this.renderingType = str3;
                            it = serviceDescription;
                            if (StringsKt.isBlank(it)) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            z3 = z2;
                            dlnaController = this;
                            if (z3) {
                                it2 = it;
                            } else {
                                it2 = null;
                            }
                            if (it2 != null) {
                                dlnaController = dlnaController;
                                string = new URI(baseUrl).resolve(StringsKt.trim(it2).toString()).toString();
                            } else {
                                string = null;
                            }
                            dlnaController.renderingDescription = string;
                        } else {
                            continue;
                        }
                    } else {
                        continue;
                    }
                } else if (new Regex("urn:schemas-upnp-org:service:RenderingControl:[0-9]+").matches(str3)) {
                    continue;
                } else {
                    if (StringsKt.isBlank((CharSequence) serviceControlUrl)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        resolved = new URI(baseUrl).resolve(StringsKt.trim((CharSequence) serviceControlUrl).toString());
                        if (!CollectionsKt.listOf(new String[]{"http", "https"}).contains(resolved.getScheme())) {
                            throw new IllegalArgumentException("Failed requirement.".toString());
                        }
                        this.renderingUrl = resolved.toString();
                        this.renderingType = str3;
                        it = serviceDescription;
                        if (StringsKt.isBlank(it)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z3 = z2;
                        dlnaController = this;
                        if (z3) {
                            it2 = it;
                        } else {
                            it2 = null;
                        }
                        if (it2 != null) {
                            dlnaController = dlnaController;
                            string = new URI(baseUrl).resolve(StringsKt.trim(it2).toString()).toString();
                        } else {
                            string = null;
                        }
                        dlnaController.renderingDescription = string;
                    } else {
                        continue;
                    }
                }
            }
            if (this.controlUrl != null) {
                return true;
            }
            BaseLogger baseLogger4 = this.log;
            baseLogger4.getTag();
            BaseLogger this_$iv$iv4 = baseLogger4;
            if (this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                String str7 = "❌ No se encontró AVTransport en " + locationUrl + " (dispositivo: " + this.deviceName + ", servicios: " + serviceNodes.getLength() + ")";
                return false;
            }
            return false;
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            this.lastError = message;
            BaseLogger baseLogger5 = this.log;
            baseLogger5.getTag();
            BaseLogger this_$iv$iv5 = baseLogger5;
            if (this_$iv$iv5.getConfig().getMinSeverity().compareTo(Severity.Error) <= 0) {
                String str8 = "Error al analizar descripción: " + locationUrl;
                return false;
            }
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static /* synthetic */ String playMedia$default$1bf04e8b(DlnaController dlnaController, String str, String str2, String str3, long j, Function0 function0, int i) {
        if ((i & 4) != 0) {
            str3 = "video/mpeg";
        }
        if ((i & 8) != 0) {
            j = 0;
        }
        if ((i & 16) != 0) {
            function0 = DlnaController::playMedia$lambda$0;
        }
        return dlnaController.playMedia(str, str2, str3, j, function0);
    }

    private static final boolean playMedia$lambda$0() {
        return true;
    }

    public final String playMedia(String mediaUrl, String title, String mimeType, long durationMs, Function0<Boolean> continuePlayback) throws InterruptedException {
        Intrinsics.checkNotNullParameter(mediaUrl, "mediaUrl");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(continuePlayback, "continuePlayback");
        if (!((Boolean) continuePlayback.invoke()).booleanValue()) {
            return "Cancelled";
        }
        String url = this.controlUrl;
        if (url == null) {
            DlnaController $this$playMedia_u24lambda_u241 = this;
            $this$playMedia_u24lambda_u241.lastError = "controlUrl es NULL — connect() no se completó o falló";
            BaseLogger baseLogger = $this$playMedia_u24lambda_u241.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Error) <= 0) {
                Intrinsics.checkNotNull($this$playMedia_u24lambda_u241.lastError);
            }
            Function1<? super String, Unit> function1 = $this$playMedia_u24lambda_u241.onDiagnostic;
            if (function1 != null) {
                function1.invoke("❌ " + $this$playMedia_u24lambda_u241.lastError);
            }
            return $this$playMedia_u24lambda_u241.lastError;
        }
        BaseLogger baseLogger2 = this.log;
        baseLogger2.getTag();
        BaseLogger this_$iv$iv2 = baseLogger2;
        if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
            String str = "playMedia -> controlUrl=" + url;
        }
        BaseLogger baseLogger3 = this.log;
        baseLogger3.getTag();
        BaseLogger this_$iv$iv3 = baseLogger3;
        if (this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
            String str2 = "playMedia -> mime: " + mimeType;
        }
        Function1<? super String, Unit> function2 = this.onDiagnostic;
        if (function2 != null) {
            function2.invoke("⏹️ Enviando STOP previo a la TV...");
        }
        String stopResult = sendSoapAction(url, this.transportType + "#Stop", soapEnvelope$default$6c7ed2fe(this, "Stop", "", null, 4));
        Function1<? super String, Unit> function3 = this.onDiagnostic;
        if (function3 != null) {
            String str3 = stopResult;
            if (str3 == null) {
                str3 = "OK";
            }
            function3.invoke("⏹️ STOP: " + str3);
        }
        Thread.sleep(1500L);
        if (!((Boolean) continuePlayback.invoke()).booleanValue()) {
            return "Cancelled";
        }
        Function1<? super String, Unit> function4 = this.onDiagnostic;
        if (function4 != null) {
            function4.invoke("📡 Enviando SetAVTransportURI...");
        }
        String duration = durationMs > 0 ? " duration=\"" + formatTime(durationMs) + "\"" : "";
        String protocolInfo = "http-get:*:" + escapeXml(mimeType) + ":DLNA.ORG_OP=01;DLNA.ORG_CI=0;DLNA.ORG_FLAGS=01700000000000000000000000000000";
        String metadata = "<DIDL-Lite xmlns=\"urn:schemas-upnp-org:metadata-1-0/DIDL-Lite/\" xmlns:dc=\"http://purl.org/dc/elements/1.1/\" xmlns:upnp=\"urn:schemas-upnp-org:metadata-1-0/upnp/\" xmlns:dlna=\"urn:schemas-dlna-org:metadata-1-0/\"><item id=\"0\" parentID=\"-1\" restricted=\"1\"><dc:title>" + escapeXml(title) + "</dc:title><upnp:class>object.item.videoItem</upnp:class><res protocolInfo=\"" + protocolInfo + "\"" + duration + ">" + escapeXml(mediaUrl) + "</res></item></DIDL-Lite>";
        String setUriBody = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\" s:encodingStyle=\"http://schemas.xmlsoap.org/soap/encoding/\">\n  <s:Body>\n    <u:SetAVTransportURI xmlns:u=\"" + this.transportType + "\">\n      <InstanceID>0</InstanceID>\n      <CurrentURI>" + escapeXml(mediaUrl) + "</CurrentURI>\n      <CurrentURIMetaData>" + escapeXml(metadata) + "</CurrentURIMetaData>\n    </u:SetAVTransportURI>\n  </s:Body>\n</s:Envelope>";
        String setUriResult = sendSoapAction(url, this.transportType + "#SetAVTransportURI", setUriBody);
        if (setUriResult != null) {
            this.lastError = "SetAVTransportURI falló: " + setUriResult;
            BaseLogger baseLogger4 = this.log;
            baseLogger4.getTag();
            BaseLogger this_$iv$iv4 = baseLogger4;
            if (this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Error) <= 0) {
                Intrinsics.checkNotNull(this.lastError);
            }
            Function1<? super String, Unit> function5 = this.onDiagnostic;
            if (function5 != null) {
                function5.invoke("❌ SetURI FALLÓ: " + setUriResult);
            }
            return this.lastError;
        }
        Function1<? super String, Unit> function6 = this.onDiagnostic;
        if (function6 != null) {
            function6.invoke("✅ SetAVTransportURI OK. Esperando 500ms...");
        }
        BaseLogger baseLogger5 = this.log;
        baseLogger5.getTag();
        BaseLogger this_$iv$iv5 = baseLogger5;
        this_$iv$iv5.getConfig().getMinSeverity().compareTo(Severity.Info);
        Thread.sleep(500L);
        if (!((Boolean) continuePlayback.invoke()).booleanValue()) {
            return "Cancelled";
        }
        Function1<? super String, Unit> function7 = this.onDiagnostic;
        if (function7 != null) {
            function7.invoke("▶️ Enviando Play...");
        }
        String playResult = sendSoapAction(url, this.transportType + "#Play", soapEnvelope$default$6c7ed2fe(this, "Play", "<Speed>1</Speed>", null, 4));
        if (playResult != null) {
            this.lastError = "Play falló: " + playResult;
            BaseLogger baseLogger6 = this.log;
            baseLogger6.getTag();
            BaseLogger this_$iv$iv6 = baseLogger6;
            if (this_$iv$iv6.getConfig().getMinSeverity().compareTo(Severity.Error) <= 0) {
                Intrinsics.checkNotNull(this.lastError);
            }
            Function1<? super String, Unit> function8 = this.onDiagnostic;
            if (function8 != null) {
                function8.invoke("❌ Play FALLÓ: " + playResult);
            }
            return this.lastError;
        }
        Function1<? super String, Unit> function9 = this.onDiagnostic;
        if (function9 != null) {
            function9.invoke("✅ Play OK — esperando que la TV pida el M3U8...");
        }
        this.lastError = null;
        return null;
    }

    public final boolean play() {
        String url = this.controlUrl;
        if (url == null) {
            return false;
        }
        String body = soapEnvelope$default$6c7ed2fe(this, "Play", "<Speed>1</Speed>", null, 4);
        return sendSoapAction(url, this.transportType + "#Play", body) == null;
    }

    public final boolean pause() {
        String url = this.controlUrl;
        if (url == null) {
            return false;
        }
        String body = soapEnvelope$default$6c7ed2fe(this, "Pause", "", null, 4);
        return sendSoapAction(url, this.transportType + "#Pause", body) == null;
    }

    public final boolean stop() {
        String url = this.controlUrl;
        if (url == null) {
            return false;
        }
        String body = soapEnvelope$default$6c7ed2fe(this, "Stop", "", null, 4);
        return sendSoapAction(url, this.transportType + "#Stop", body) == null;
    }

    public final boolean seek(long positionMs) {
        String url = this.controlUrl;
        if (url == null) {
            return false;
        }
        String target = formatTime(RangesKt.coerceAtLeast(positionMs, 0L));
        String result = seek$request(this, url, target, this.preferredSeekUnit);
        if (result == null) {
            this.lastError = null;
            return true;
        }
        if (new Regex("UPnP Error [0-9]+:").containsMatchIn(result)) {
            String result2 = Intrinsics.areEqual(this.preferredSeekUnit, "REL_TIME") ? "ABS_TIME" : "REL_TIME";
            String retry = seek$request(this, url, target, result2);
            if (retry != null) {
                this.lastError = retry;
                return false;
            }
            this.preferredSeekUnit = result2;
            this.lastError = null;
            return true;
        }
        this.lastError = result;
        return false;
    }

    private static final String seek$request(DlnaController this$0, String url, String target, String unit) {
        return this$0.sendSoapAction(url, this$0.transportType + "#Seek", soapEnvelope$default$6c7ed2fe(this$0, "Seek", "<Unit>" + unit + "</Unit><Target>" + target + "</Target>", null, 4));
    }

    public final Float getVolume() {
        String url = this.renderingUrl;
        if (url == null) {
            return null;
        }
        loadVolumeRange();
        String body = soapEnvelope("GetVolume", "<Channel>Master</Channel>", this.renderingType);
        return (Float) sendSoapQuery(url, this.renderingType + "#GetVolume", body, (v1) -> {
            return getVolume$lambda$0(r4, v1);
        });
    }

    private static final Float getVolume$lambda$0(DlnaController this$0, Document doc) {
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(doc, "doc");
        String strText = text(doc, "CurrentVolume");
        if (strText == null || (intOrNull = StringsKt.toIntOrNull(strText)) == null) {
            return null;
        }
        return Float.valueOf(RangesKt.coerceIn((intOrNull.intValue() - this$0.volumeMin) / (this$0.volumeMax - this$0.volumeMin), 0.0f, 1.0f));
    }

    public final boolean setVolume(float volume) {
        String url = this.renderingUrl;
        if (url == null) {
            return false;
        }
        loadVolumeRange();
        int level = (int) (this.volumeMin + (RangesKt.coerceIn(volume, 0.0f, 1.0f) * (this.volumeMax - this.volumeMin)));
        String body = soapEnvelope("SetVolume", "<Channel>Master</Channel><DesiredVolume>" + level + "</DesiredVolume>", this.renderingType);
        return sendSoapAction(url, this.renderingType + "#SetVolume", body) == null;
    }

    public final Boolean getMute() {
        String url = this.renderingUrl;
        if (url == null) {
            return null;
        }
        return (Boolean) sendSoapQuery(url, this.renderingType + "#GetMute", soapEnvelope("GetMute", "<Channel>Master</Channel>", this.renderingType), (v1) -> {
            return getMute$lambda$0(r4, v1);
        });
    }

    /* JADX WARN: Code duplicated, block: B:7:0x002c  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static final Boolean getMute$lambda$0(DlnaController this$0, Document doc) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(doc, "doc");
        String strText = text(doc, "CurrentMute");
        if (strText != null) {
            String string = StringsKt.trim(strText).toString();
            if (string != null) {
                lowerCase = string.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
        } else {
            lowerCase = null;
        }
        String str = lowerCase;
        if (lowerCase != null) {
            switch (str.hashCode()) {
                case 48:
                    if (!str.equals("0")) {
                        return null;
                    }
                    return Boolean.FALSE;
                case 49:
                    if (!str.equals("1")) {
                        return null;
                    }
                    break;
                case 3521:
                    if (!str.equals("no")) {
                        return null;
                    }
                    return Boolean.FALSE;
                case 119527:
                    if (!str.equals("yes")) {
                        return null;
                    }
                    break;
                case 3569038:
                    if (!str.equals("true")) {
                        return null;
                    }
                    break;
                case 97196323:
                    if (!str.equals("false")) {
                        return null;
                    }
                    return Boolean.FALSE;
                default:
                    return null;
            }
            return Boolean.TRUE;
        }
        return null;
    }

    public final boolean setMute(boolean muted) {
        String url = this.renderingUrl;
        if (url == null) {
            return false;
        }
        String body = soapEnvelope("SetMute", "<Channel>Master</Channel><DesiredMute>" + (muted) + "</DesiredMute>", this.renderingType);
        return sendSoapAction(url, this.renderingType + "#SetMute", body) == null;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x011d  */
    /* JADX WARN: Code duplicated, block: B:49:0x014c  */
    private final void loadVolumeRange() {
        int iIntValue;
        int iIntValue2;
        if (this.volumeRangeLoaded) {
            return;
        }
        this.volumeRangeLoaded = true;
        String url = this.renderingDescription;
        if (url == null) {
            return;
        }
        HttpURLConnection connection = null;
        try {
            HttpURLConnection httpURLConnectionOpenConnection = openConnection(url);
            connection = httpURLConnectionOpenConnection;
            httpURLConnectionOpenConnection.setConnectTimeout(2000);
            connection.setReadTimeout(2000);
            InputStream inputStream = connection.getInputStream();
            try {
                InputStream it = inputStream;
                Intrinsics.checkNotNull(it);
                Document xml = parseXml(TextStreamsKt.readText(new BufferedReader(new InputStreamReader(it, Charsets.UTF_8), 8192)));
                CloseableKt.closeFinally(inputStream, (Throwable) null);
                NodeList variables = xml.getElementsByTagNameNS("*", "stateVariable");
                int length = variables.getLength();
                for (int i = 0; i < length; i++) {
                    Node nodeItem = variables.item(i);
                    Element element = nodeItem instanceof Element ? (Element) nodeItem : null;
                    if (element != null) {
                        Element node = element;
                        Node nodeItem2 = element.getElementsByTagNameNS("*", "name").item(0);
                        if (Intrinsics.areEqual(nodeItem2 != null ? nodeItem2.getTextContent() : null, "Volume")) {
                            Node nodeItem3 = node.getElementsByTagNameNS("*", "minimum").item(0);
                            if (nodeItem3 != null) {
                                String textContent = nodeItem3.getTextContent();
                                if (textContent != null) {
                                    Integer intOrNull = StringsKt.toIntOrNull(textContent);
                                    if (intOrNull != null) {
                                        iIntValue = intOrNull.intValue();
                                    } else {
                                        iIntValue = 0;
                                    }
                                } else {
                                    iIntValue = 0;
                                }
                            } else {
                                iIntValue = 0;
                            }
                            int min = iIntValue;
                            Node nodeItem4 = node.getElementsByTagNameNS("*", "maximum").item(0);
                            if (nodeItem4 != null) {
                                String textContent2 = nodeItem4.getTextContent();
                                if (textContent2 != null) {
                                    Integer intOrNull2 = StringsKt.toIntOrNull(textContent2);
                                    if (intOrNull2 != null) {
                                        iIntValue2 = intOrNull2.intValue();
                                    } else {
                                        iIntValue2 = 100;
                                    }
                                } else {
                                    iIntValue2 = 100;
                                }
                            } else {
                                iIntValue2 = 100;
                            }
                            int max = iIntValue2;
                            if (iIntValue2 > min) {
                                this.volumeMin = min;
                                this.volumeMax = max;
                            }
                        }
                    }
                }
                disconnect(connection);
            } catch (Throwable th) {
                CloseableKt.closeFinally(inputStream, (Throwable) null);
                throw th;
            }
        } catch (Exception unused) {
            disconnect(connection);
        } catch (Throwable th2) {
            disconnect(connection);
            throw th2;
        }
    }

    /* JADX INFO: compiled from: DlnaController.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DlnaController$PositionInfo.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bÊ\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0014"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaController$PositionInfo;", "", "positionMs", "", "durationMs", "<init>", "(JJ)V", "getPositionMs", "()J", "getDurationMs", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class PositionInfo {
        private final long positionMs;
        private final long durationMs;

        @JvmField
        private static int $stable;

        private long component1() {
            return this.positionMs;
        }

        private long component2() {
            return this.durationMs;
        }

        private static PositionInfo copy(long positionMs, long durationMs) {
            return new PositionInfo(positionMs, durationMs);
        }

        public final String toString() {
            long j = this.positionMs;
            long j2 = this.durationMs;
            return "PositionInfo(positionMs=" + j + ", durationMs=" + j + ")";
        }

        public final int hashCode() {
            return (Long.hashCode(this.positionMs) * 31) + Long.hashCode(this.durationMs);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PositionInfo)) {
                return false;
            }
            PositionInfo positionInfo = (PositionInfo) other;
            return this.positionMs == positionInfo.positionMs && this.durationMs == positionInfo.durationMs;
        }

        public PositionInfo(long positionMs, long durationMs) {
            this.positionMs = positionMs;
            this.durationMs = durationMs;
        }

        public final long getPositionMs() {
            return this.positionMs;
        }

        public final long getDurationMs() {
            return this.durationMs;
        }

        private static /* synthetic */ PositionInfo copy$default$71c91646(PositionInfo positionInfo, long j, long j2, int i) {
            if ((i & 1) != 0) {
                j = positionInfo.positionMs;
            }
            if ((i & 2) != 0) {
                j2 = positionInfo.durationMs;
            }
            return new PositionInfo(j, j2);
        }
    }

    public final PositionInfo getPositionInfo() {
        String url = this.controlUrl;
        if (url == null) {
            return null;
        }
        String body = soapEnvelope$default$6c7ed2fe(this, "GetPositionInfo", "", null, 4);
        return (PositionInfo) sendSoapQuery(url, this.transportType + "#GetPositionInfo", body, (v1) -> {
            return getPositionInfo$lambda$0(r4, v1);
        });
    }

    private static final PositionInfo getPositionInfo$lambda$0(DlnaController this$0, Document doc) {
        Intrinsics.checkNotNullParameter(doc, "doc");
        String strText = text(doc, "RelTime");
        if (strText == null) {
            strText = "0:00:00";
        }
        String relTime = strText;
        String strText2 = text(doc, "TrackDuration");
        if (strText2 == null) {
            strText2 = "0:00:00";
        }
        String duration = strText2;
        return new PositionInfo(parseTime(relTime), parseTime(duration));
    }

    public final String getTransportState() {
        String url = this.controlUrl;
        if (url == null) {
            return null;
        }
        String body = soapEnvelope$default$6c7ed2fe(this, "GetTransportInfo", "", null, 4);
        return (String) sendSoapQuery(url, this.transportType + "#GetTransportInfo", body, (v1) -> {
            return getTransportState$lambda$0(r4, v1);
        });
    }

    private static final String getTransportState$lambda$0(DlnaController this$0, Document doc) {
        Intrinsics.checkNotNullParameter(doc, "doc");
        String strText = text(doc, "CurrentTransportState");
        if (strText != null) {
            return StringsKt.trim(strText).toString();
        }
        return null;
    }

    private final <T> T sendSoapQuery(String controlUrl, String soapAction, String body, Function1<? super Document, ? extends T> parser) {
        try {
            HttpURLConnection httpURLConnectionOpenConnection = openConnection(controlUrl);
            httpURLConnectionOpenConnection.setRequestMethod("POST");
            httpURLConnectionOpenConnection.setDoOutput(true);
            httpURLConnectionOpenConnection.setConnectTimeout(3000);
            httpURLConnectionOpenConnection.setReadTimeout(3000);
            httpURLConnectionOpenConnection.setRequestProperty("Content-Type", "text/xml; charset=\"utf-8\"");
            httpURLConnectionOpenConnection.setRequestProperty("SOAPAction", "\"" + soapAction + "\"");
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpURLConnectionOpenConnection.getOutputStream(), "UTF-8");
            outputStreamWriter.write(body);
            outputStreamWriter.flush();
            outputStreamWriter.close();
            int responseCode = httpURLConnectionOpenConnection.getResponseCode();
            boolean z = 200 <= responseCode && responseCode < 300;
            if (!z) {
                disconnect(httpURLConnectionOpenConnection);
                return null;
            }
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnectionOpenConnection.getInputStream()));
            try {
                try {
                    String text = TextStreamsKt.readText(bufferedReader);
                    CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                    if (parseSoapFault(text) != null) {
                        disconnect(httpURLConnectionOpenConnection);
                        return null;
                    }
                    T t = (T) parser.invoke(parseXml(text));
                    disconnect(httpURLConnectionOpenConnection);
                    return t;
                } catch (Throwable th) {
                    throw th;
                }
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                throw th2;
            }
        } catch (Exception unused) {
            disconnect(null);
            return null;
        } catch (Throwable th3) {
            disconnect(null);
            throw th3;
        }
    }

    private static long parseTime(String timeStr) {
        long j;
        long j2;
        try {
            List parts = StringsKt.split$default(StringsKt.trim(timeStr).toString(), new String[]{":"}, false, 0, 6, (Object) null);
            if (parts.size() >= 3) {
                Long longOrNull = StringsKt.toLongOrNull((String) parts.get(0));
                long hours = longOrNull != null ? longOrNull.longValue() : 0L;
                Long longOrNull2 = StringsKt.toLongOrNull((String) parts.get(1));
                long minutes = longOrNull2 != null ? longOrNull2.longValue() : 0L;
                Long longOrNull3 = StringsKt.toLongOrNull((String) StringsKt.split$default((CharSequence) parts.get(2), new String[]{"."}, false, 0, 6, (Object) null).get(0));
                long seconds = longOrNull3 != null ? longOrNull3.longValue() : 0L;
                j2 = ((hours * 3600) + (minutes * 60) + seconds) * 1000;
            } else {
                j2 = 0;
            }
            j = j2;
        } catch (Exception unused) {
            j = 0;
        }
        return j;
    }

    private final String sendSoapAction(String controlUrl, String soapAction, String body) {
        String str;
        Object obj = null;
        try {
            try {
                BaseLogger baseLogger = this.log;
                baseLogger.getTag();
                BaseLogger this_$iv$iv = baseLogger;
                if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                    String str2 = "SOAP -> " + controlUrl + " | Action: " + soapAction;
                }
                HttpURLConnection connection = openConnection(controlUrl);
                connection.setRequestMethod("POST");
                connection.setDoOutput(true);
                connection.setConnectTimeout(5000);
                connection.setReadTimeout(5000);
                connection.setRequestProperty("Content-Type", "text/xml; charset=\"utf-8\"");
                connection.setRequestProperty("SOAPAction", "\"" + soapAction + "\"");
                OutputStreamWriter writer = new OutputStreamWriter(connection.getOutputStream(), "UTF-8");
                writer.write(body);
                writer.flush();
                writer.close();
                int responseCode = connection.getResponseCode();
                boolean z = 200 <= responseCode && responseCode < 300;
                if (z) {
                    InputStream inputStream = connection.getInputStream();
                    Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8), 8192);
                    try {
                        String bodyText = TextStreamsKt.readText(bufferedReader);
                        CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                        String it = parseSoapFault(bodyText);
                        if (it != null) {
                            String str3 = "HTTP " + responseCode + ": " + it;
                            disconnect(connection);
                            return str3;
                        }
                        BaseLogger baseLogger2 = this.log;
                        baseLogger2.getTag();
                        BaseLogger this_$iv$iv2 = baseLogger2;
                        if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                            String str4 = "SOAP OK (" + responseCode + ")";
                        }
                        disconnect(connection);
                        return null;
                    } catch (Throwable th) {
                        CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                        throw th;
                    }
                }
                InputStream errorStream = connection.getErrorStream();
                if (errorStream != null) {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(errorStream));
                    try {
                        String text = TextStreamsKt.readText(bufferedReader2);
                        CloseableKt.closeFinally(bufferedReader2, (Throwable) null);
                        str = text;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(bufferedReader2, (Throwable) null);
                        throw th2;
                    }
                } else {
                    str = "sin detalle";
                }
                String errorBody = str;
                String parsedError = parseSoapFault(errorBody);
                String msg = parsedError != null ? "HTTP " + responseCode + ": " + parsedError : "HTTP " + responseCode + ": " + errorBody;
                BaseLogger baseLogger3 = this.log;
                baseLogger3.getTag();
                BaseLogger this_$iv$iv3 = baseLogger3;
                if (this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Error) <= 0) {
                    String str5 = "SOAP Error: " + msg;
                }
                disconnect(connection);
                return msg;
            } catch (Exception e) {
                String msg2 = obj.getClass().getSimpleName() + ": " + e.getMessage();
                BaseLogger baseLogger4 = this.log;
                Exception exc = e;
                baseLogger4.getTag();
                BaseLogger this_$iv$iv4 = baseLogger4;
                if (this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Error) <= 0) {
                    String str6 = "SOAP Exception: " + msg2;
                }
                disconnect(null);
                return msg2;
            }
        } catch (Throwable th3) {
            disconnect(null);
            throw th3;
        }
    }

    private static /* synthetic */ String soapEnvelope$default$6c7ed2fe(DlnaController dlnaController, String str, String str2, String str3, int i) {
        return soapEnvelope(str, str2, dlnaController.transportType);
    }

    private static String soapEnvelope(String action, String innerXml, String serviceType) {
        return "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\" s:encodingStyle=\"http://schemas.xmlsoap.org/soap/encoding/\">\n  <s:Body>\n    <u:" + action + " xmlns:u=\"" + serviceType + "\">\n      <InstanceID>0</InstanceID>\n      " + innerXml + "\n    </u:" + action + ">\n  </s:Body>\n</s:Envelope>";
    }

    private static String extractBaseUrl(String locationUrl) {
        URL url = new URL(locationUrl);
        return url.getProtocol() + "://" + url.getHost() + ((url.getPort() == -1 || url.getPort() == url.getDefaultPort()) ? "" : ":" + url.getPort()) + "/";
    }

    private static String escapeXml(String text) {
        return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(text, "&", "&amp;", false, 4, (Object) null), "<", "&lt;", false, 4, (Object) null), ">", "&gt;", false, 4, (Object) null), "\"", "&quot;", false, 4, (Object) null), "'", "&apos;", false, 4, (Object) null);
    }

    private static String formatTime(long ms) {
        long totalSeconds = ms / 1000;
        long hours = totalSeconds / 3600;
        long minutes = (totalSeconds % 3600) / 60;
        long seconds = totalSeconds % 60;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Locale locale = Locale.US;
        Object[] objArr = {Long.valueOf(hours), Long.valueOf(minutes), Long.valueOf(seconds)};
        String str = String.format(locale, "%02d:%02d:%02d", Arrays.copyOf(objArr, objArr.length));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0049 A[Catch: Exception -> 0x0058, TryCatch #0 {Exception -> 0x0058, blocks: (B:2:0x0000, B:5:0x0012, B:8:0x0020, B:13:0x0035, B:18:0x0049), top: B:24:0x0000 }] */
    private final String parseSoapFault(String xml) {
        String str;
        String str2;
        try {
            Document doc = parseXml(xml);
            String strText = text(doc, "errorCode");
            if (strText == null) {
                strText = "";
            }
            String errorCode = strText;
            String strText2 = text(doc, "errorDescription");
            if (strText2 == null) {
                strText2 = "";
            }
            String errorDesc = strText2;
            if (errorCode.length() > 0) {
                str2 = "UPnP Error " + errorCode + ": " + errorDesc;
            } else {
                if (errorDesc.length() > 0) {
                    str2 = "UPnP Error " + errorCode + ": " + errorDesc;
                } else {
                    str2 = null;
                }
            }
            str = str2;
        } catch (Exception unused) {
            str = null;
        }
        return str;
    }

    private static String text(Document doc, String tag) {
        Node nodeItem = doc.getElementsByTagNameNS("*", tag).item(0);
        if (nodeItem != null) {
            return nodeItem.getTextContent();
        }
        return null;
    }

    private static Document parseXml(String xml) throws ParserConfigurationException, SAXException, IOException {
        if (!((StringsKt.contains(xml, "<!DOCTYPE", true) || StringsKt.contains(xml, "<!ENTITY", true)) ? false : true)) {
            throw new IllegalArgumentException("External XML declarations not allowed".toString());
        }
        DocumentBuilderFactory $this$parseXml_u24lambda_u241 = DocumentBuilderFactory.newInstance();
        $this$parseXml_u24lambda_u241.setNamespaceAware(true);
        $this$parseXml_u24lambda_u241.setExpandEntityReferences(false);
        DocumentBuilder documentBuilderNewDocumentBuilder = $this$parseXml_u24lambda_u241.newDocumentBuilder();
        byte[] bytes = xml.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        Document document = documentBuilderNewDocumentBuilder.parse(new ByteArrayInputStream(bytes));
        Intrinsics.checkNotNullExpressionValue(document, "parse(...)");
        return document;
    }
}
