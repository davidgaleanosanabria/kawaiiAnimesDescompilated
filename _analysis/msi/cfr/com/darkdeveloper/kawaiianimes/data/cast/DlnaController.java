/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.io.CloseableKt
 *  kotlin.io.TextStreamsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.Charsets
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.data.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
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
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:\u0001jB\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0012\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0002J\u000e\u00104\u001a\u00020\b2\u0006\u00105\u001a\u00020\u000eJ\b\u00106\u001a\u00020\u000bH\u0002J\u001d\u00107\u001a\u00020\b2\u0006\u00105\u001a\u00020\u000e2\u0006\u00108\u001a\u00020\u000eH\u0000\u00a2\u0006\u0002\b9J<\u0010:\u001a\u0004\u0018\u00010\u000e2\u0006\u0010;\u001a\u00020\u000e2\u0006\u0010<\u001a\u00020\u000e2\b\b\u0002\u0010=\u001a\u00020\u000e2\b\b\u0002\u0010>\u001a\u00020?2\u000e\b\u0002\u0010@\u001a\b\u0012\u0004\u0012\u00020\b0\nJ\u0006\u0010A\u001a\u00020\bJ\u0006\u0010B\u001a\u00020\bJ\u0006\u0010C\u001a\u00020\bJ\u000e\u0010D\u001a\u00020\b2\u0006\u0010E\u001a\u00020?J\r\u0010F\u001a\u0004\u0018\u00010G\u00a2\u0006\u0002\u0010HJ\u000e\u0010I\u001a\u00020\b2\u0006\u0010J\u001a\u00020GJ\r\u0010K\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0002\u0010LJ\u000e\u0010M\u001a\u00020\b2\u0006\u0010N\u001a\u00020\bJ\b\u0010O\u001a\u00020\u000bH\u0002J\b\u0010P\u001a\u0004\u0018\u00010QJ\b\u0010R\u001a\u0004\u0018\u00010\u000eJC\u0010S\u001a\u0004\u0018\u0001HT\"\u0004\b\u0000\u0010T2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010U\u001a\u00020\u000e2\u0006\u0010V\u001a\u00020\u000e2\u0014\u0010W\u001a\u0010\u0012\u0004\u0012\u00020X\u0012\u0006\u0012\u0004\u0018\u0001HT0/H\u0002\u00a2\u0006\u0002\u0010YJ\u0010\u0010Z\u001a\u00020?2\u0006\u0010[\u001a\u00020\u000eH\u0002J\"\u0010\\\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010U\u001a\u00020\u000e2\u0006\u0010V\u001a\u00020\u000eH\u0002J\"\u0010]\u001a\u00020\u000e2\u0006\u0010^\u001a\u00020\u000e2\u0006\u0010_\u001a\u00020\u000e2\b\b\u0002\u0010`\u001a\u00020\u000eH\u0002J\u0010\u0010a\u001a\u00020\u000e2\u0006\u00105\u001a\u00020\u000eH\u0002J\u0010\u0010b\u001a\u00020\u000e2\u0006\u0010c\u001a\u00020\u000eH\u0002J\u0010\u0010d\u001a\u00020\u000e2\u0006\u0010e\u001a\u00020?H\u0002J\u0012\u0010f\u001a\u0004\u0018\u00010\u000e2\u0006\u00108\u001a\u00020\u000eH\u0002J\u001a\u0010c\u001a\u0004\u0018\u00010\u000e2\u0006\u0010g\u001a\u00020X2\u0006\u0010h\u001a\u00020\u000eH\u0002J\u0010\u0010i\u001a\u00020X2\u0006\u00108\u001a\u00020\u000eH\u0002RN\u0010\u0004\u001aB\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\b0\b \u0007* \u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\b0\b\u0018\u00010\u00050\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u00020\b8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\"\u0010\u001f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000e@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R\"\u0010\"\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000e@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\"\u0010$\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000e@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0011\u0010&\u001a\u00020\b8F\u00a2\u0006\u0006\u001a\u0004\b'\u0010\u0016R\u000e\u0010(\u001a\u00020\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\"\u0010*\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000e@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010!R\"\u0010,\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000e@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010!R(\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b\u0018\u00010/X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103\u00ca\u0001\f\bl\u0012\b\bm\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006k"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaController;", "", "<init>", "()V", "activeConnections", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "Ljava/net/HttpURLConnection;", "kotlin.jvm.PlatformType", "", "pendingCancellation", "Lkotlin/Function0;", "", "openConnection", "url", "", "disconnect", "connection", "log", "Lco/touchlab/kermit/Logger;", "controlUrl", "hasAvTransport", "getHasAvTransport$KawaiiAnimesKMP_composeApp", "()Z", "renderingUrl", "renderingType", "renderingDescription", "volumeRangeLoaded", "volumeMin", "", "volumeMax", "value", "stableId", "getStableId", "()Ljava/lang/String;", "manufacturer", "getManufacturer", "model", "getModel", "supportsVolume", "getSupportsVolume", "transportType", "preferredSeekUnit", "deviceName", "getDeviceName", "lastError", "getLastError", "onDiagnostic", "Lkotlin/Function1;", "getOnDiagnostic", "()Lkotlin/jvm/functions/Function1;", "setOnDiagnostic", "(Lkotlin/jvm/functions/Function1;)V", "connect", "locationUrl", "resetDescription", "connectDescription", "xml", "connectDescription$KawaiiAnimesKMP_composeApp", "playMedia", "mediaUrl", "title", "mimeType", "durationMs", "", "continuePlayback", "play", "pause", "stop", "seek", "positionMs", "getVolume", "", "()Ljava/lang/Float;", "setVolume", "volume", "getMute", "()Ljava/lang/Boolean;", "setMute", "muted", "loadVolumeRange", "getPositionInfo", "Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaController$PositionInfo;", "getTransportState", "sendSoapQuery", "T", "soapAction", "body", "parser", "Lorg/w3c/dom/Document;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "parseTime", "timeStr", "sendSoapAction", "soapEnvelope", "action", "innerXml", "serviceType", "extractBaseUrl", "escapeXml", "text", "formatTime", "ms", "parseSoapFault", "doc", "tag", "parseXml", "PositionInfo", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nDlnaController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DlnaController.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DlnaController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Logger.kt\nco/touchlab/kermit/Logger\n+ 4 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,552:1\n1#2:553\n164#3,2:554\n166#3:565\n71#3,2:566\n73#3:577\n71#3,2:578\n73#3:589\n102#3,2:590\n104#3:601\n133#3,2:602\n135#3:613\n164#3,2:614\n166#3:625\n164#3,2:626\n166#3:637\n102#3,2:638\n104#3:649\n102#3,2:650\n104#3:661\n164#3,2:662\n166#3:673\n102#3,2:674\n104#3:685\n164#3,2:686\n166#3:697\n71#3,2:698\n73#3:709\n71#3,2:710\n73#3:721\n164#3,2:722\n166#3:733\n164#3,2:734\n166#3:745\n31#4,9:556\n31#4,9:568\n31#4,9:580\n31#4,9:592\n31#4,9:604\n31#4,9:616\n31#4,9:628\n31#4,9:640\n31#4,9:652\n31#4,9:664\n31#4,9:676\n31#4,9:688\n31#4,9:700\n31#4,9:712\n31#4,9:724\n31#4,9:736\n2199#5,2:746\n*S KotlinDebug\n*F\n+ 1 DlnaController.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DlnaController\n*L\n94#1:554,2\n94#1:565\n129#1:566,2\n129#1:577\n148#1:578,2\n148#1:589\n156#1:590,2\n156#1:601\n167#1:602,2\n167#1:613\n172#1:614,2\n172#1:625\n189#1:626,2\n189#1:637\n194#1:638,2\n194#1:649\n195#1:650,2\n195#1:661\n232#1:662,2\n232#1:673\n238#1:674,2\n238#1:685\n253#1:686,2\n253#1:697\n444#1:698,2\n444#1:709\n464#1:710,2\n464#1:721\n479#1:722,2\n479#1:733\n484#1:734,2\n484#1:745\n94#1:556,9\n129#1:568,9\n148#1:580,9\n156#1:592,9\n167#1:604,9\n172#1:616,9\n189#1:628,9\n194#1:640,9\n195#1:652,9\n232#1:664,9\n238#1:676,9\n253#1:688,9\n444#1:700,9\n464#1:712,9\n479#1:724,9\n484#1:736,9\n34#1:746,2\n*E\n"})
public final class DlnaController {
    private final ConcurrentHashMap.KeySetView<HttpURLConnection, Boolean> activeConnections = ConcurrentHashMap.newKeySet();
    private final Logger log = Logger.Companion.withTag("DlnaController");
    private String controlUrl;
    private String renderingUrl;
    private String renderingType = "urn:schemas-upnp-org:service:RenderingControl:1";
    private String renderingDescription;
    private boolean volumeRangeLoaded;
    private int volumeMin;
    private int volumeMax = 100;
    private String stableId;
    private String manufacturer;
    private String model;
    private String transportType = "urn:schemas-upnp-org:service:AVTransport:1";
    private String preferredSeekUnit = "REL_TIME";
    private String deviceName;
    private String lastError;
    private Function1<? super String, Unit> onDiagnostic;
    @JvmField
    private static int $stable;

    public final Function0<Unit> pendingCancellation() {
        ConcurrentHashMap.KeySetView<HttpURLConnection, Boolean> keySetView = this.activeConnections;
        Intrinsics.checkNotNullExpressionValue(keySetView, (String)"activeConnections");
        List list = CollectionsKt.toList((Iterable)keySetView);
        return () -> DlnaController.pendingCancellation$lambda$0(list, this);
    }

    /*
     * WARNING - void declaration
     */
    private final HttpURLConnection openConnection(String url) {
        void var2_2;
        HttpURLConnection httpURLConnection;
        URLConnection uRLConnection = new URL((String)((Object)httpURLConnection)).openConnection();
        Intrinsics.checkNotNull((Object)uRLConnection, (String)"null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection it = httpURLConnection = (HttpURLConnection)uRLConnection;
        this.activeConnections.add((HttpURLConnection)var2_2);
        return httpURLConnection;
    }

    /*
     * WARNING - void declaration
     */
    private final void disconnect(HttpURLConnection connection) {
        if (connection != null) {
            void var1_1;
            this.activeConnections.remove(connection);
            var1_1.disconnect();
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

    /*
     * WARNING - void declaration
     */
    private void setOnDiagnostic(Function1<? super String, Unit> function1) {
        void var1_1;
        this.onDiagnostic = var1_1;
    }

    /*
     * WARNING - void declaration
     */
    public final boolean connect(String locationUrl) {
        boolean bl;
        Intrinsics.checkNotNullParameter((Object)locationUrl, (String)"locationUrl");
        this.resetDescription();
        HttpURLConnection connection = null;
        try {
            Object it2;
            connection = this.openConnection(locationUrl);
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);
            Object object = connection.getInputStream();
            String string2 = locationUrl;
            DlnaController dlnaController = this;
            Throwable throwable = null;
            try {
                it2 = (InputStream)object;
                Intrinsics.checkNotNull((Object)it2);
                Charset charset = Charsets.UTF_8;
                it2 = new InputStreamReader((InputStream)it2, charset);
                it2 = TextStreamsKt.readText((Reader)new BufferedReader((Reader)it2, 8192));
            }
            catch (Throwable throwable2) {
                try {
                    Throwable it2 = throwable2;
                    throwable = throwable2;
                    throw it2;
                }
                catch (Throwable it2) {
                    CloseableKt.closeFinally((Closeable)object, (Throwable)throwable);
                    throw it2;
                }
            }
            CloseableKt.closeFinally((Closeable)object, null);
            object = it2;
            bl = dlnaController.connectDescription$KawaiiAnimesKMP_composeApp(string2, (String)object);
            this.disconnect(connection);
        }
        catch (Exception e) {
            try {
                void var3_5;
                void this_$iv$iv;
                BaseLogger $this$iv;
                String string3 = e.getMessage();
                if (string3 == null) {
                    string3 = e.getClass().getSimpleName();
                }
                this.lastError = string3;
                Logger it2 = this.log;
                $this$iv.getTag();
                $this$iv = $this$iv;
                Severity severity$iv$iv = Severity.Error;
                if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)var3_5) <= 0) {
                    void var1_1;
                    String cfr_ignored_1 = "Error al obtener descripci\u00f3n: " + (String)var1_1;
                }
                bl = false;
                this.disconnect(connection);
            }
            catch (Throwable throwable) {
                void var2_2;
                this.disconnect((HttpURLConnection)var2_2);
                throw throwable;
            }
        }
        return bl;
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

    /*
     * WARNING - void declaration
     */
    public final boolean connectDescription$KawaiiAnimesKMP_composeApp(String locationUrl, String xml2) {
        Object serviceNodes;
        Intrinsics.checkNotNullParameter((Object)locationUrl, (String)"locationUrl");
        Intrinsics.checkNotNullParameter((Object)xml2, (String)"xml");
        this.resetDescription();
        try {
            Object severity$iv$iv;
            Node this_$iv$iv;
            String string2;
            String string3;
            Document doc;
            block37: {
                block36: {
                    doc = DlnaController.parseXml(xml2);
                    this.deviceName = DlnaController.text(doc, "friendlyName");
                    this.stableId = DlnaController.text(doc, "UDN");
                    this.manufacturer = DlnaController.text(doc, "manufacturer");
                    this.model = DlnaController.text(doc, "modelName");
                    string3 = DlnaController.text(doc, "URLBase");
                    if (string3 == null || (string3 = ((Object)StringsKt.trim((CharSequence)string3)).toString()) == null) break block36;
                    string2 = string3;
                    String string4 = string3;
                    if ((string3 = ((CharSequence)string3).length() > 0 ? string2 : null) != null) break block37;
                }
                string3 = locationUrl;
            }
            String baseUrl = string3;
            serviceNodes = doc.getElementsByTagNameNS("*", "service");
            Logger $this$iv = this.log;
            $this$iv.getTag();
            string2 = (BaseLogger)$this$iv;
            Severity severity$iv$iv2 = Severity.Debug;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv2) <= 0) {
                String cfr_ignored_0 = "Servicios encontrados: " + serviceNodes.getLength();
            }
            int n = serviceNodes.getLength();
            for (int i = 0; i < n; ++i) {
                String string5;
                String it;
                CharSequence this_$iv$iv2;
                String string6;
                URI resolved;
                void this_$iv$iv32;
                String string7;
                this_$iv$iv = serviceNodes.item(i);
                NodeList children = this_$iv$iv.getChildNodes();
                String serviceType = "";
                String serviceControlUrl = "";
                String serviceDescription = "";
                int n2 = children.getLength();
                block13: for (int j = 0; j < n2; ++j) {
                    Node child = children.item(j);
                    String string8 = child.getLocalName();
                    if (string8 == null) {
                        string8 = string7 = child.getNodeName();
                    }
                    if (string8 == null) continue;
                    int n3 = -1;
                    switch (string7.hashCode()) {
                        case -1928370289: {
                            if (string7.equals("serviceType")) {
                                n3 = 1;
                            }
                            break;
                        }
                        case -1652460917: {
                            if (string7.equals("SCPDURL")) {
                                n3 = 2;
                            }
                            break;
                        }
                        case 637405906: {
                            if (string7.equals("controlURL")) {
                                n3 = 3;
                            }
                            break;
                        }
                    }
                    switch (n3) {
                        case 1: {
                            String string9 = child.getTextContent();
                            String string10 = string9 != null ? ((Object)StringsKt.trim((CharSequence)string9)).toString() : null;
                            if (string10 == null) {
                                string10 = "";
                            }
                            serviceType = string10;
                            continue block13;
                        }
                        case 3: {
                            String string11 = child.getTextContent();
                            if (string11 == null) {
                                string11 = "";
                            }
                            serviceControlUrl = string11;
                            continue block13;
                        }
                        case 2: {
                            String string12 = child.getTextContent();
                            if (string12 == null) {
                                string12 = "";
                            }
                            serviceDescription = string12;
                        }
                    }
                }
                Logger $this$iv2 = this.log;
                $this$iv2.getTag();
                children = (BaseLogger)$this$iv2;
                Object severity$iv$iv3 = Severity.Debug;
                if (this_$iv$iv32.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv3) <= 0) {
                    String cfr_ignored_1 = "  Servicio: " + serviceType + " -> " + serviceControlUrl;
                }
                if (new Regex("urn:schemas-upnp-org:service:AVTransport:[0-9]+").matches((CharSequence)(severity$iv$iv3 = (CharSequence)serviceType)) && !StringsKt.isBlank((CharSequence)serviceControlUrl)) {
                    resolved = new URI(baseUrl).resolve(((Object)StringsKt.trim((CharSequence)serviceControlUrl)).toString());
                    Object[] objectArray = new String[2];
                    Object[] objectArray2 = objectArray;
                    objectArray[0] = "http";
                    objectArray2[1] = "https";
                    if (!CollectionsKt.listOf((Object[])objectArray2).contains(resolved.getScheme())) {
                        string6 = "Failed requirement.";
                        throw new IllegalArgumentException(string6.toString());
                    }
                    this.controlUrl = resolved.toString();
                    this.transportType = serviceType;
                    Logger $this$iv3 = this.log;
                    $this$iv3.getTag();
                    resolved = (BaseLogger)$this$iv3;
                    severity$iv$iv = Severity.Info;
                    if (this_$iv$iv2.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) > 0) continue;
                    String cfr_ignored_2 = "\u2705 AVTransport encontrado: " + this.controlUrl + " (dispositivo: " + this.deviceName + ")";
                    continue;
                }
                this_$iv$iv2 = (CharSequence)severity$iv$iv;
                if (!new Regex("urn:schemas-upnp-org:service:RenderingControl:[0-9]+").matches(this_$iv$iv2) || !(!StringsKt.isBlank((CharSequence)serviceControlUrl))) continue;
                resolved = new URI(baseUrl).resolve(((Object)StringsKt.trim((CharSequence)serviceControlUrl)).toString());
                Object[] objectArray = new String[2];
                Object[] objectArray3 = objectArray;
                objectArray[0] = "http";
                objectArray3[1] = "https";
                if (!CollectionsKt.listOf((Object[])objectArray3).contains(resolved.getScheme())) {
                    string6 = "Failed requirement.";
                    throw new IllegalArgumentException(string6.toString());
                }
                this.renderingUrl = resolved.toString();
                this.renderingType = severity$iv$iv;
                string7 = string6 = serviceDescription;
                severity$iv$iv = this;
                boolean this_$iv$iv32 = !StringsKt.isBlank((CharSequence)it);
                Object object = severity$iv$iv;
                if ((this_$iv$iv32 ? string6 : null) != null) {
                    it = it;
                    severity$iv$iv = object;
                    string5 = new URI(baseUrl).resolve(((Object)StringsKt.trim((CharSequence)it)).toString()).toString();
                    object = severity$iv$iv;
                } else {
                    string5 = null;
                }
                object.renderingDescription = string5;
            }
            if (this.controlUrl != null) {
                return true;
            }
            $this$iv = this.log;
            $this$iv.getTag();
            severity$iv$iv = (BaseLogger)$this$iv;
            severity$iv$iv2 = Severity.Warn;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv2) <= 0) {
                String cfr_ignored_3 = "\u274c No se encontr\u00f3 AVTransport en " + locationUrl + " (dispositivo: " + this.deviceName + ", servicios: " + serviceNodes.getLength() + ")";
            }
            return false;
        }
        catch (Exception e) {
            void var2_2;
            void $this$iv;
            void var3_9;
            String string13 = e.getMessage();
            if (string13 == null) {
                string13 = e.getClass().getSimpleName();
            }
            this.lastError = string13;
            serviceNodes = this.log;
            Throwable cfr_ignored_4 = (Throwable)var3_9;
            $this$iv.getTag();
            BaseLogger this_$iv$iv32 = (BaseLogger)var2_2;
            Severity severity$iv$iv = Severity.Error;
            if (this_$iv$iv32.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                void var1_1;
                String cfr_ignored_5 = "Error al analizar descripci\u00f3n: " + (String)var1_1;
            }
            return false;
        }
    }

    /*
     * WARNING - void declaration
     */
    public final String playMedia(String mediaUrl, String title, String mimeType, long durationMs, Function0<Boolean> continuePlayback) {
        Logger $this$iv;
        void this_$iv$iv;
        void this_$iv$iv2;
        Severity severity$iv$iv;
        DlnaController $this$playMedia_u24lambda_u241;
        Intrinsics.checkNotNullParameter((Object)mediaUrl, (String)"mediaUrl");
        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
        Intrinsics.checkNotNullParameter((Object)mimeType, (String)"mimeType");
        Intrinsics.checkNotNullParameter(continuePlayback, (String)"continuePlayback");
        if (!((Boolean)continuePlayback.invoke()).booleanValue()) {
            return "Cancelled";
        }
        String string2 = this.controlUrl;
        if (string2 == null) {
            $this$playMedia_u24lambda_u241 = this;
            this.lastError = "controlUrl es NULL \u2014 connect() no se complet\u00f3 o fall\u00f3";
            Logger $this$iv2 = $this$playMedia_u24lambda_u241.log;
            $this$iv2.getTag();
            mediaUrl = (BaseLogger)$this$iv2;
            severity$iv$iv = Severity.Error;
            if (this_$iv$iv2.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                Intrinsics.checkNotNull((Object)$this$playMedia_u24lambda_u241.lastError);
            }
            Function1<? super String, Unit> function1 = $this$playMedia_u24lambda_u241.onDiagnostic;
            if (function1 != null) {
                function1.invoke((Object)("\u274c " + $this$playMedia_u24lambda_u241.lastError));
            }
            return $this$playMedia_u24lambda_u241.lastError;
        }
        String url = string2;
        Logger $this$iv3 = this.log;
        $this$iv3.getTag();
        $this$iv3 = (BaseLogger)$this$iv3;
        Severity severity$iv$iv2 = Severity.Info;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv2) <= 0) {
            String cfr_ignored_0 = "playMedia -> controlUrl=" + url;
        }
        $this$iv3 = this.log;
        $this$iv3.getTag();
        $this$iv3 = (BaseLogger)$this$iv3;
        severity$iv$iv2 = Severity.Info;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv2) <= 0) {
            String cfr_ignored_1 = "playMedia -> mime: " + (String)((Object)$this$playMedia_u24lambda_u241);
        }
        Function1<? super String, Unit> function1 = this.onDiagnostic;
        if (function1 != null) {
            function1.invoke((Object)"\u23f9\ufe0f Enviando STOP previo a la TV...");
        }
        String stopResult = this.sendSoapAction(url, this.transportType + "#Stop", DlnaController.soapEnvelope$default$6c7ed2fe(this, "Stop", "", null, 4));
        Function1<? super String, Unit> function12 = this.onDiagnostic;
        if (function12 != null) {
            String string3 = stopResult;
            if (string3 == null) {
                string3 = "OK";
            }
            function12.invoke((Object)("\u23f9\ufe0f STOP: " + string3));
        }
        Thread.sleep(1500L);
        if (!((Boolean)continuePlayback.invoke()).booleanValue()) {
            return "Cancelled";
        }
        Function1<? super String, Unit> function13 = this.onDiagnostic;
        if (function13 != null) {
            function13.invoke((Object)"\ud83d\udce1 Enviando SetAVTransportURI...");
        }
        String duration = durationMs > 0L ? " duration=\"" + DlnaController.formatTime(durationMs) + "\"" : "";
        String protocolInfo = "http-get:*:" + DlnaController.escapeXml((String)((Object)$this$playMedia_u24lambda_u241)) + ":DLNA.ORG_OP=01;DLNA.ORG_CI=0;DLNA.ORG_FLAGS=01700000000000000000000000000000";
        String metadata = "<DIDL-Lite xmlns=\"urn:schemas-upnp-org:metadata-1-0/DIDL-Lite/\" xmlns:dc=\"http://purl.org/dc/elements/1.1/\" xmlns:upnp=\"urn:schemas-upnp-org:metadata-1-0/upnp/\" xmlns:dlna=\"urn:schemas-dlna-org:metadata-1-0/\"><item id=\"0\" parentID=\"-1\" restricted=\"1\"><dc:title>" + DlnaController.escapeXml((String)severity$iv$iv) + "</dc:title><upnp:class>object.item.videoItem</upnp:class><res protocolInfo=\"" + protocolInfo + "\"" + duration + ">" + DlnaController.escapeXml((String)this_$iv$iv2) + "</res></item></DIDL-Lite>";
        String setUriBody = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\" s:encodingStyle=\"http://schemas.xmlsoap.org/soap/encoding/\">\n  <s:Body>\n    <u:SetAVTransportURI xmlns:u=\"" + this.transportType + "\">\n      <InstanceID>0</InstanceID>\n      <CurrentURI>" + DlnaController.escapeXml((String)this_$iv$iv2) + "</CurrentURI>\n      <CurrentURIMetaData>" + DlnaController.escapeXml(metadata) + "</CurrentURIMetaData>\n    </u:SetAVTransportURI>\n  </s:Body>\n</s:Envelope>";
        String setUriResult = this.sendSoapAction(url, this.transportType + "#SetAVTransportURI", setUriBody);
        if (setUriResult != null) {
            this.lastError = "SetAVTransportURI fall\u00f3: " + setUriResult;
            $this$iv = this.log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            severity$iv$iv = Severity.Error;
            if (this_$iv$iv2.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                Intrinsics.checkNotNull((Object)this.lastError);
            }
            Function1<? super String, Unit> function14 = this.onDiagnostic;
            if (function14 != null) {
                function14.invoke((Object)("\u274c SetURI FALL\u00d3: " + setUriResult));
            }
            return this.lastError;
        }
        Function1<? super String, Unit> function15 = this.onDiagnostic;
        if (function15 != null) {
            function15.invoke((Object)"\u2705 SetAVTransportURI OK. Esperando 500ms...");
        }
        $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        severity$iv$iv = Severity.Info;
        this_$iv$iv2.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
        Thread.sleep(500L);
        if (!((Boolean)continuePlayback.invoke()).booleanValue()) {
            return "Cancelled";
        }
        Function1<? super String, Unit> function16 = this.onDiagnostic;
        if (function16 != null) {
            function16.invoke((Object)"\u25b6\ufe0f Enviando Play...");
        }
        String playResult = this.sendSoapAction(url, this.transportType + "#Play", DlnaController.soapEnvelope$default$6c7ed2fe(this, "Play", "<Speed>1</Speed>", null, 4));
        if (playResult != null) {
            void var3_3;
            void var2_2;
            this.lastError = "Play fall\u00f3: " + playResult;
            Logger $this$iv4 = this.log;
            $this$iv4.getTag();
            $this$iv4 = (BaseLogger)$this$iv4;
            Severity severity$iv$iv3 = Severity.Error;
            if (var2_2.getConfig().getMinSeverity().compareTo((Enum)var3_3) <= 0) {
                Intrinsics.checkNotNull((Object)this.lastError);
            }
            Function1<? super String, Unit> function17 = this.onDiagnostic;
            if (function17 != null) {
                void var1_1;
                function17.invoke((Object)("\u274c Play FALL\u00d3: " + (String)var1_1));
            }
            return this.lastError;
        }
        Function1<? super String, Unit> function18 = this.onDiagnostic;
        if (function18 != null) {
            function18.invoke((Object)"\u2705 Play OK \u2014 esperando que la TV pida el M3U8...");
        }
        this.lastError = null;
        return null;
    }

    private static /* synthetic */ String playMedia$default$1bf04e8b(DlnaController dlnaController, String string2, String string3, String string4, long l, Function0 function0, int n) {
        if ((n & 4) != 0) {
            string4 = "video/mpeg";
        }
        if ((n & 8) != 0) {
            l = 0L;
        }
        if ((n & 0x10) != 0) {
            function0 = DlnaController::playMedia$lambda$0;
        }
        return dlnaController.playMedia(string2, string3, string4, l, (Function0<Boolean>)function0);
    }

    /*
     * WARNING - void declaration
     */
    public final boolean play() {
        void var2_2;
        void var1_1;
        String string2 = this.controlUrl;
        if (string2 == null) {
            return false;
        }
        String url = string2;
        String body = DlnaController.soapEnvelope$default$6c7ed2fe(this, "Play", "<Speed>1</Speed>", null, 4);
        return this.sendSoapAction((String)var1_1, this.transportType + "#Play", (String)var2_2) == null;
    }

    /*
     * WARNING - void declaration
     */
    public final boolean pause() {
        void var2_2;
        void var1_1;
        String string2 = this.controlUrl;
        if (string2 == null) {
            return false;
        }
        String url = string2;
        String body = DlnaController.soapEnvelope$default$6c7ed2fe(this, "Pause", "", null, 4);
        return this.sendSoapAction((String)var1_1, this.transportType + "#Pause", (String)var2_2) == null;
    }

    /*
     * WARNING - void declaration
     */
    public final boolean stop() {
        void var2_2;
        void var1_1;
        String string2 = this.controlUrl;
        if (string2 == null) {
            return false;
        }
        String url = string2;
        String body = DlnaController.soapEnvelope$default$6c7ed2fe(this, "Stop", "", null, 4);
        return this.sendSoapAction((String)var1_1, this.transportType + "#Stop", (String)var2_2) == null;
    }

    /*
     * WARNING - void declaration
     */
    public final boolean seek(long positionMs) {
        String string2 = this.controlUrl;
        if (string2 == null) {
            return false;
        }
        String url = string2;
        String target = DlnaController.formatTime(RangesKt.coerceAtLeast((long)positionMs, (long)0L));
        String result2 = DlnaController.seek$request(this, url, target, this.preferredSeekUnit);
        if (result2 == null) {
            this.lastError = null;
            return true;
        }
        if (new Regex("UPnP Error [0-9]+:").containsMatchIn((CharSequence)result2)) {
            void var1_2;
            void var3_3;
            String alternative = Intrinsics.areEqual((Object)this.preferredSeekUnit, (Object)"REL_TIME") ? "ABS_TIME" : "REL_TIME";
            String retry = DlnaController.seek$request(this, (String)var3_3, target, alternative);
            if (retry == null) {
                this.preferredSeekUnit = var2_4;
                this.lastError = null;
                return true;
            }
            this.lastError = var1_2;
        } else {
            this.lastError = var2_4;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public final Float getVolume() {
        void var2_2;
        void var1_1;
        String string2 = this.renderingUrl;
        if (string2 == null) {
            return null;
        }
        String url = string2;
        this.loadVolumeRange();
        String body = DlnaController.soapEnvelope("GetVolume", "<Channel>Master</Channel>", this.renderingType);
        return (Float)this.sendSoapQuery((String)var1_1, this.renderingType + "#GetVolume", (String)var2_2, arg_0 -> DlnaController.getVolume$lambda$0(this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final boolean setVolume(float volume) {
        void var1_3;
        void var2_4;
        String string2 = this.renderingUrl;
        if (string2 == null) {
            return false;
        }
        String url = string2;
        this.loadVolumeRange();
        int level = (int)((float)this.volumeMin + RangesKt.coerceIn((float)volume, (float)0.0f, (float)1.0f) * (float)(this.volumeMax - this.volumeMin));
        String body = DlnaController.soapEnvelope("SetVolume", "<Channel>Master</Channel><DesiredVolume>" + level + "</DesiredVolume>", this.renderingType);
        return this.sendSoapAction((String)var2_4, this.renderingType + "#SetVolume", (String)var1_3) == null;
    }

    /*
     * WARNING - void declaration
     */
    public final Boolean getMute() {
        void var1_1;
        String string2 = this.renderingUrl;
        if (string2 == null) {
            return null;
        }
        String url = string2;
        return (Boolean)this.sendSoapQuery((String)var1_1, this.renderingType + "#GetMute", DlnaController.soapEnvelope("GetMute", "<Channel>Master</Channel>", this.renderingType), arg_0 -> DlnaController.getMute$lambda$0(this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final boolean setMute(boolean muted) {
        void var1_2;
        void var2_3;
        String string2 = this.renderingUrl;
        if (string2 == null) {
            return false;
        }
        String url = string2;
        String body = DlnaController.soapEnvelope("SetMute", "<Channel>Master</Channel><DesiredMute>" + (muted ? 1 : 0) + "</DesiredMute>", this.renderingType);
        return this.sendSoapAction((String)var2_3, this.renderingType + "#SetMute", (String)var1_2) == null;
    }

    /*
     * WARNING - void declaration
     */
    private final void loadVolumeRange() {
        if (this.volumeRangeLoaded) {
            return;
        }
        this.volumeRangeLoaded = true;
        String string2 = this.renderingDescription;
        if (string2 == null) {
            return;
        }
        Object url = string2;
        HttpURLConnection connection = null;
        try {
            Object object;
            Object object2;
            connection = this.openConnection((String)url);
            connection.setConnectTimeout(2000);
            connection.setReadTimeout(2000);
            url = connection.getInputStream();
            Throwable throwable = null;
            try {
                InputStream it = (InputStream)url;
                Intrinsics.checkNotNull((Object)it);
                InputStream inputStream = it;
                object2 = Charsets.UTF_8;
                object = new InputStreamReader(inputStream, (Charset)object2);
                object = DlnaController.parseXml(TextStreamsKt.readText((Reader)new BufferedReader((Reader)object, 8192)));
            }
            catch (Throwable throwable2) {
                try {
                    Throwable throwable3 = throwable2;
                    throwable = throwable2;
                    throw throwable3;
                }
                catch (Throwable throwable4) {
                    CloseableKt.closeFinally((Closeable)url, (Throwable)throwable);
                    throw throwable4;
                }
            }
            CloseableKt.closeFinally((Closeable)url, null);
            url = object;
            NodeList variables = url.getElementsByTagNameNS("*", "stateVariable");
            int n = variables.getLength();
            for (int i = 0; i < n; ++i) {
                int max;
                Element node;
                object2 = variables.item(i);
                if ((object2 instanceof Element ? (Element)object2 : null) == null) continue;
                node = node;
                Node node2 = node.getElementsByTagNameNS("*", "name").item(0);
                if (!Intrinsics.areEqual((Object)(node2 != null ? node2.getTextContent() : null), (Object)"Volume")) continue;
                Object object3 = node.getElementsByTagNameNS("*", "minimum").item(0);
                int min = object3 != null && (object3 = object3.getTextContent()) != null && (object3 = StringsKt.toIntOrNull((String)object3)) != null ? (Integer)object3 : 0;
                Object object4 = node.getElementsByTagNameNS("*", "maximum").item(0);
                if ((object4 != null && (object4 = object4.getTextContent()) != null && (object4 = StringsKt.toIntOrNull((String)object4)) != null ? (Integer)object4 : (max = 100)) <= min) continue;
                this.volumeMin = min;
                this.volumeMax = max;
            }
            this.disconnect(connection);
            return;
        }
        catch (Exception exception) {
            this.disconnect(connection);
            return;
        }
        catch (Throwable throwable) {
            void var2_3;
            this.disconnect((HttpURLConnection)var2_3);
            throw throwable;
        }
    }

    /*
     * WARNING - void declaration
     */
    public final PositionInfo getPositionInfo() {
        void var2_2;
        void var1_1;
        String string2 = this.controlUrl;
        if (string2 == null) {
            return null;
        }
        String url = string2;
        String body = DlnaController.soapEnvelope$default$6c7ed2fe(this, "GetPositionInfo", "", null, 4);
        return (PositionInfo)this.sendSoapQuery((String)var1_1, this.transportType + "#GetPositionInfo", (String)var2_2, arg_0 -> DlnaController.getPositionInfo$lambda$0(this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final String getTransportState() {
        void var2_2;
        void var1_1;
        String string2 = this.controlUrl;
        if (string2 == null) {
            return null;
        }
        String url = string2;
        String body = DlnaController.soapEnvelope$default$6c7ed2fe(this, "GetTransportInfo", "", null, 4);
        return (String)this.sendSoapQuery((String)var1_1, this.transportType + "#GetTransportInfo", (String)var2_2, arg_0 -> DlnaController.getTransportState$lambda$0(this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private final <T> T sendSoapQuery(String controlUrl, String soapAction, String body, Function1<? super Document, ? extends T> parser) {
        block10: {
            HttpURLConnection connection = null;
            try {
                void var1_1;
                Object object;
                Object object2;
                connection = this.openConnection(controlUrl);
                connection.setRequestMethod("POST");
                connection.setDoOutput(true);
                connection.setConnectTimeout(3000);
                connection.setReadTimeout(3000);
                connection.setRequestProperty("Content-Type", "text/xml; charset=\"utf-8\"");
                connection.setRequestProperty("SOAPAction", "\"" + (String)object2 + "\"");
                Closeable writer32 = new OutputStreamWriter(connection.getOutputStream(), "UTF-8");
                writer32.write((String)object);
                writer32.flush();
                writer32.close();
                int writer32 = connection.getResponseCode();
                boolean bl = 200 <= writer32 ? writer32 < 300 : false;
                if (!bl) break block10;
                writer32 = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                object2 = null;
                try {
                    object = (BufferedReader)writer32;
                    object = TextStreamsKt.readText((Reader)((Reader)object));
                }
                catch (Throwable throwable) {
                    try {
                        object = throwable;
                        object2 = throwable;
                        throw object;
                    }
                    catch (Throwable throwable2) {
                        CloseableKt.closeFinally((Closeable)writer32, (Throwable)object2);
                        throw throwable2;
                    }
                }
                CloseableKt.closeFinally((Closeable)writer32, null);
                Object responseBody = object;
                if (this.parseSoapFault((String)responseBody) != null) {
                    return null;
                }
                Document doc = DlnaController.parseXml((String)responseBody);
                object2 = parser.invoke((Object)var1_1);
                return (T)object2;
            }
            catch (Exception exception) {
            }
            finally {
                this.disconnect(connection);
            }
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    private static long parseTime(String timeStr) {
        long l;
        try {
            long l2;
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = ":";
            List parts = StringsKt.split$default((CharSequence)((Object)StringsKt.trim((CharSequence)timeStr)).toString(), (String[])stringArray2, (boolean)false, (int)0, (int)6, null);
            if (parts.size() >= 3) {
                void var2_2;
                void var1_3;
                Long l3 = StringsKt.toLongOrNull((String)((String)parts.get(0)));
                long hours = l3 != null ? l3 : 0L;
                Long l4 = StringsKt.toLongOrNull((String)((String)parts.get(1)));
                long minutes = l4 != null ? l4 : 0L;
                String[] stringArray3 = new String[1];
                String[] stringArray4 = stringArray3;
                stringArray3[0] = ".";
                Long l5 = StringsKt.toLongOrNull((String)((String)StringsKt.split$default((CharSequence)((CharSequence)var1_3.get(2)), (String[])stringArray4, (boolean)false, (int)0, (int)6, null).get(0)));
                long seconds = l5 != null ? l5 : 0L;
                l2 = (var2_2 * 3600L + minutes * 60L + seconds) * 1000L;
            } else {
                l2 = 0L;
            }
            l = l2;
        }
        catch (Exception exception) {
            l = 0L;
        }
        return l;
    }

    /*
     * WARNING - void declaration
     */
    private final String sendSoapAction(String controlUrl, String soapAction2, String body) {
        Object errorBody;
        Throwable this_$iv$iv4;
        Object severity$iv$iv;
        BaseLogger $this$iv;
        Object it;
        int responseCode22;
        HttpURLConnection connection;
        block18: {
            block19: {
                void this_$iv$iv2;
                connection = null;
                Logger $this$iv2 = this.log;
                $this$iv2.getTag();
                $this$iv2 = (BaseLogger)$this$iv2;
                Object severity$iv$iv2 = Severity.Debug;
                if (this_$iv$iv2.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv2) <= 0) {
                    String cfr_ignored_0 = "SOAP -> " + controlUrl + " | Action: " + (String)soapAction2;
                }
                connection = this.openConnection(controlUrl);
                connection.setRequestMethod("POST");
                connection.setDoOutput(true);
                connection.setConnectTimeout(5000);
                connection.setReadTimeout(5000);
                connection.setRequestProperty("Content-Type", "text/xml; charset=\"utf-8\"");
                connection.setRequestProperty("SOAPAction", "\"" + (String)soapAction2 + "\"");
                Object writer = new OutputStreamWriter(connection.getOutputStream(), "UTF-8");
                ((Writer)writer).write((String)body);
                ((OutputStreamWriter)writer).flush();
                ((OutputStreamWriter)writer).close();
                responseCode22 = connection.getResponseCode();
                boolean bl = 200 <= responseCode22 ? responseCode22 < 300 : false;
                if (!bl) break block18;
                InputStream inputStream = connection.getInputStream();
                Intrinsics.checkNotNullExpressionValue((Object)inputStream, (String)"getInputStream(...)");
                body = inputStream;
                writer = Charsets.UTF_8;
                severity$iv$iv2 = new InputStreamReader((InputStream)body, (Charset)writer);
                body = new BufferedReader((Reader)severity$iv$iv2, 8192);
                writer = null;
                try {
                    severity$iv$iv2 = (BufferedReader)body;
                    severity$iv$iv2 = TextStreamsKt.readText((Reader)((Reader)severity$iv$iv2));
                }
                catch (Throwable throwable) {
                    try {
                        soapAction2 = throwable;
                        writer = throwable;
                        throw soapAction2;
                    }
                    catch (Throwable soapAction2) {
                        CloseableKt.closeFinally((Closeable)body, (Throwable)writer);
                        throw soapAction2;
                    }
                }
                CloseableKt.closeFinally((Closeable)body, null);
                Object bodyText = severity$iv$iv2;
                body = this.parseSoapFault((String)bodyText);
                if (body == null) break block19;
                it = body;
                String responseCode22 = "HTTP " + responseCode22 + ": " + (String)it;
                this.disconnect(connection);
                return responseCode22;
            }
            $this$iv = this.log;
            $this$iv.getTag();
            severity$iv$iv = Severity.Debug;
            if (this_$iv$iv4.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                String cfr_ignored_1 = "SOAP OK (" + responseCode22 + ")";
            }
            this.disconnect(connection);
            return null;
        }
        try {
            void this_$iv$iv3;
            Object object;
            block22: {
                block21: {
                    Object errorStream = connection.getErrorStream();
                    if (errorStream == null) break block21;
                    severity$iv$iv = new BufferedReader(new InputStreamReader((InputStream)errorStream));
                    it = null;
                    try {
                        errorStream = (BufferedReader)severity$iv$iv;
                        errorStream = TextStreamsKt.readText((Reader)((Reader)errorStream));
                    }
                    catch (Throwable throwable) {
                        try {
                            this_$iv$iv4 = throwable;
                            it = throwable;
                            throw this_$iv$iv4;
                        }
                        catch (Throwable this_$iv$iv4) {
                            CloseableKt.closeFinally((Closeable)severity$iv$iv, (Throwable)it);
                            throw this_$iv$iv4;
                        }
                    }
                    CloseableKt.closeFinally((Closeable)severity$iv$iv, null);
                    object = errorStream;
                    break block22;
                }
                object = "sin detalle";
            }
            errorBody = object;
            String parsedError = this.parseSoapFault((String)errorBody);
            String msg = parsedError != null ? "HTTP " + responseCode22 + ": " + parsedError : "HTTP " + responseCode22 + ": " + (String)errorBody;
            Logger $this$iv3 = this.log;
            $this$iv3.getTag();
            BaseLogger responseCode = (BaseLogger)$this$iv3;
            Object severity$iv$iv3 = Severity.Error;
            if (this_$iv$iv3.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv3) <= 0) {
                String cfr_ignored_2 = "SOAP Error: " + msg;
            }
            severity$iv$iv3 = msg;
            this.disconnect(connection);
            return severity$iv$iv3;
        }
        catch (Exception exception) {
            try {
                void var2_6;
                void var3_8;
                void var1_1;
                Exception e = exception;
                String msg = exception.getClass().getSimpleName() + ": " + e.getMessage();
                errorBody = this.log;
                Throwable cfr_ignored_3 = (Throwable)var1_1;
                $this$iv.getTag();
                $this$iv = $this$iv;
                severity$iv$iv = Severity.Error;
                if (var3_8.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                    String cfr_ignored_4 = "SOAP Exception: " + msg;
                }
                var3_8 = var2_6;
                this.disconnect(connection);
                return var3_8;
            }
            catch (Throwable throwable) {
                this.disconnect(connection);
                throw throwable;
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    private static String soapEnvelope(String action, String innerXml, String serviceType) {
        String string2;
        void var1_1;
        void var2_2;
        return "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\" s:encodingStyle=\"http://schemas.xmlsoap.org/soap/encoding/\">\n  <s:Body>\n    <u:" + action + " xmlns:u=\"" + (String)var2_2 + "\">\n      <InstanceID>0</InstanceID>\n      " + (String)var1_1 + "\n    </u:" + string2 + ">\n  </s:Body>\n</s:Envelope>";
    }

    private static /* synthetic */ String soapEnvelope$default$6c7ed2fe(DlnaController dlnaController, String string2, String string3, String string4, int n) {
        string4 = dlnaController.transportType;
        return DlnaController.soapEnvelope(string2, string3, string4);
    }

    private static String extractBaseUrl(String locationUrl) {
        URL uRL;
        URL url = new URL(locationUrl);
        return url.getProtocol() + "://" + url.getHost() + (String)(url.getPort() != -1 && url.getPort() != url.getDefaultPort() ? ":" + uRL.getPort() : "") + "/";
    }

    private static String escapeXml(String text) {
        return StringsKt.replace$default((String)StringsKt.replace$default((String)StringsKt.replace$default((String)StringsKt.replace$default((String)StringsKt.replace$default((String)text, (String)"&", (String)"&amp;", (boolean)false, (int)4, null), (String)"<", (String)"&lt;", (boolean)false, (int)4, null), (String)">", (String)"&gt;", (boolean)false, (int)4, null), (String)"\"", (String)"&quot;", (boolean)false, (int)4, null), (String)"'", (String)"&apos;", (boolean)false, (int)4, null);
    }

    /*
     * WARNING - void declaration
     */
    private static String formatTime(long ms) {
        void var2_2;
        long totalSeconds = ms / 1000L;
        long hours = totalSeconds / 3600L;
        long minutes = totalSeconds % 3600L / 60L;
        void seconds = var2_2 % 60L;
        Locale locale = Locale.US;
        String string2 = "%02d:%02d:%02d";
        Object[] objectArray = new Object[3];
        Object[] objectArray2 = objectArray;
        objectArray[0] = hours;
        objectArray2[1] = minutes;
        objectArray2[2] = (long)seconds;
        String string3 = String.format(locale, string2, Arrays.copyOf(objectArray2, objectArray2.length));
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"format(...)");
        return string3;
    }

    /*
     * WARNING - void declaration
     */
    private final String parseSoapFault(String xml2) {
        String string2;
        try {
            void var2_2;
            String string3;
            String errorCode;
            Document doc = DlnaController.parseXml(xml2);
            String string4 = DlnaController.text(doc, "errorCode");
            if (string4 == null) {
                string4 = errorCode = "";
            }
            if ((string3 = DlnaController.text(doc, "errorDescription")) == null) {
                string3 = "";
            }
            String errorDesc = string3;
            string2 = ((CharSequence)errorCode).length() > 0 || ((CharSequence)errorDesc).length() > 0 ? "UPnP Error " + (String)var2_2 + ": " + string2 : null;
        }
        catch (Exception exception) {
            string2 = null;
        }
        return string2;
    }

    /*
     * WARNING - void declaration
     */
    private static String text(Document doc, String tag) {
        void var1_1;
        Node node = doc.getElementsByTagNameNS("*", (String)var1_1).item(0);
        if (node != null) {
            return node.getTextContent();
        }
        return null;
    }

    private static Document parseXml(String xml2) {
        String string2;
        Charset charset;
        if (!(!StringsKt.contains((CharSequence)xml2, (CharSequence)"<!DOCTYPE", (boolean)true) && !StringsKt.contains((CharSequence)xml2, (CharSequence)"<!ENTITY", (boolean)true))) {
            String string3 = "External XML declarations not allowed";
            throw new IllegalArgumentException(string3.toString());
        }
        Object object = DocumentBuilderFactory.newInstance();
        DocumentBuilderFactory $this$parseXml_u24lambda_u241 = object;
        ((DocumentBuilderFactory)object).setNamespaceAware(true);
        ((DocumentBuilderFactory)((Object)charset)).setExpandEntityReferences(false);
        DocumentBuilder documentBuilder = ((DocumentBuilderFactory)object).newDocumentBuilder();
        object = string2;
        charset = Charsets.UTF_8;
        byte[] byArray = ((String)object).getBytes(charset);
        Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"getBytes(...)");
        Document document = documentBuilder.parse(new ByteArrayInputStream(byArray));
        Intrinsics.checkNotNullExpressionValue((Object)document, (String)"parse(...)");
        return document;
    }

    /*
     * WARNING - void declaration
     */
    private static final String seek$request(DlnaController this$0, String url, String target, String unit) {
        void var2_2;
        void var3_3;
        DlnaController dlnaController;
        void var1_1;
        return this$0.sendSoapAction((String)var1_1, this$0.transportType + "#Seek", DlnaController.soapEnvelope$default$6c7ed2fe(dlnaController, "Seek", "<Unit>" + (String)var3_3 + "</Unit><Target>" + (String)var2_2 + "</Target>", null, 4));
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit pendingCancellation$lambda$0(List $pending, DlnaController this$0) {
        Object object = $pending;
        object = object.iterator();
        while (object.hasNext()) {
            this$0 = object.next();
            HttpURLConnection it = (HttpURLConnection)((Object)this$0);
            try {
                void var1_1;
                var1_1.disconnect();
                Result.constructor-impl((Object)Unit.INSTANCE);
            }
            catch (Throwable throwable) {
                Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
            }
        }
        return Unit.INSTANCE;
    }

    private static final boolean playMedia$lambda$0() {
        return true;
    }

    /*
     * WARNING - void declaration
     */
    private static final Float getVolume$lambda$0(DlnaController this$0, Document doc) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)doc, (String)"doc");
        Object object = DlnaController.text((Document)var1_1, "CurrentVolume");
        if (object != null && (object = StringsKt.toIntOrNull((String)object)) != null) {
            DlnaController dlnaController;
            int n = ((Number)object).intValue();
            return Float.valueOf(RangesKt.coerceIn((float)((float)(n - this$0.volumeMin) / (float)(this$0.volumeMax - dlnaController.volumeMin)), (float)0.0f, (float)1.0f));
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    private static final Boolean getMute$lambda$0(DlnaController this$0, Document doc) {
        block20: {
            DlnaController dlnaController;
            Object object;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)doc, (String)"doc");
            String string2 = DlnaController.text((Document)var1_1, "CurrentMute");
            if (string2 != null && (string2 = ((Object)StringsKt.trim((CharSequence)string2)).toString()) != null) {
                String string3 = string2.toLowerCase(Locale.ROOT);
                object = string3;
                Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toLowerCase(...)");
            } else {
                object = dlnaController = null;
            }
            if (object == null) break block20;
            int n = -1;
            switch (((String)((Object)dlnaController)).hashCode()) {
                case 48: {
                    if (((String)((Object)dlnaController)).equals("0")) {
                        n = 1;
                    }
                    break;
                }
                case 49: {
                    if (((String)((Object)dlnaController)).equals("1")) {
                        n = 2;
                    }
                    break;
                }
                case 3521: {
                    if (((String)((Object)dlnaController)).equals("no")) {
                        n = 1;
                    }
                    break;
                }
                case 119527: {
                    if (((String)((Object)dlnaController)).equals("yes")) {
                        n = 2;
                    }
                    break;
                }
                case 3569038: {
                    if (((String)((Object)dlnaController)).equals("true")) {
                        n = 2;
                    }
                    break;
                }
                case 97196323: {
                    if (((String)((Object)dlnaController)).equals("false")) {
                        n = 1;
                    }
                    break;
                }
            }
            switch (n) {
                case 2: {
                    return Boolean.TRUE;
                }
                case 1: {
                    return Boolean.FALSE;
                }
            }
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    private static final PositionInfo getPositionInfo$lambda$0(DlnaController this$0, Document doc) {
        void var1_1;
        Object object;
        String string2;
        Intrinsics.checkNotNullParameter((Object)doc, (String)"doc");
        Object object2 = DlnaController.text(doc, "RelTime");
        if (object2 == null) {
            Object relTime;
            object2 = relTime = "0:00:00";
        }
        if ((string2 = DlnaController.text(doc, "TrackDuration")) == null) {
            string2 = "0:00:00";
        }
        String duration = string2;
        return new PositionInfo(DlnaController.parseTime((String)object), DlnaController.parseTime((String)var1_1));
    }

    /*
     * WARNING - void declaration
     */
    private static final String getTransportState$lambda$0(DlnaController this$0, Document doc) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)doc, (String)"doc");
        String string2 = DlnaController.text((Document)var1_1, "CurrentTransportState");
        if (string2 != null) {
            return ((Object)StringsKt.trim((CharSequence)string2)).toString();
        }
        return null;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011H\u00d6\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u00ca\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0014"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaController$PositionInfo;", "", "positionMs", "", "durationMs", "<init>", "(JJ)V", "getPositionMs", "()J", "getDurationMs", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class PositionInfo {
        private final long positionMs;
        private final long durationMs;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public PositionInfo(long positionMs, long durationMs) {
            void var3_2;
            void var1_1;
            this.positionMs = var1_1;
            this.durationMs = var3_2;
        }

        public final long getPositionMs() {
            return this.positionMs;
        }

        public final long getDurationMs() {
            return this.durationMs;
        }

        private long component1() {
            return this.positionMs;
        }

        private long component2() {
            return this.durationMs;
        }

        /*
         * WARNING - void declaration
         */
        private static PositionInfo copy(long positionMs, long durationMs) {
            void var2_1;
            long l;
            return new PositionInfo(l, (long)var2_1);
        }

        private static /* synthetic */ PositionInfo copy$default$71c91646(PositionInfo positionInfo, long l, long l2, int n) {
            if ((n & 1) != 0) {
                l = positionInfo.positionMs;
            }
            if ((n & 2) != 0) {
                l2 = positionInfo.durationMs;
            }
            long l3 = l2;
            long l4 = l;
            return new PositionInfo(l4, l3);
        }

        public final String toString() {
            return "PositionInfo(positionMs=" + this.positionMs + ", durationMs=" + this.durationMs + ")";
        }

        public final int hashCode() {
            int n = Long.hashCode(this.positionMs);
            n = n * 31 + Long.hashCode(this.durationMs);
            return n;
        }

        public final boolean equals(Object other) {
            PositionInfo positionInfo;
            if (this == other) {
                return true;
            }
            if (!(other instanceof PositionInfo)) {
                return false;
            }
            positionInfo = positionInfo;
            if (this.positionMs != positionInfo.positionMs) {
                return false;
            }
            return this.durationMs == positionInfo.durationMs;
        }
    }
}

