package com.darkdeveloper.kawaiianimes.data.local;

import app.cash.sqldelight.TransactionWithoutReturn;
import app.cash.sqldelight.db.AfterVersion;
import app.cash.sqldelight.db.QueryResult;
import app.cash.sqldelight.db.SqlCursor;
import app.cash.sqldelight.db.SqlDriver;
import app.cash.sqldelight.db.SqlPreparedStatement;
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.db.KawaiiDatabase;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: DriverFactory.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/local/DriverFactory_desktopKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u0088\u0001\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0011\u001a\b\u0010\u0013\u001a\u00020\u0014H\u0002\u001a*\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u00162\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00190\u0018H\u0080@¢\u0006\u0002\u0010\u001a\u001a\u0018\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u0014H\u0002\u001a\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u0014H\u0002\u001a$\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\n0!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0001H\u0002\u001a\"\u0010%\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u00142\b\u0010&\u001a\u0004\u0018\u00010'H\u0000\u001a\u0018\u0010(\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u00142\u0006\u0010*\u001a\u00020+H\u0000\u001a\b\u0010,\u001a\u00020'H\u0002\u001a\u0010\u0010-\u001a\u00020'2\u0006\u0010\u001c\u001a\u00020'H\u0000\u001a\u0018\u0010.\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020#2\u0006\u0010/\u001a\u00020'H\u0000\u001a&\u00100\u001a\b\u0012\u0004\u0012\u0002010\u00162\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00012\u0006\u00102\u001a\u00020\u0001H\u0002\u001a8\u00103\u001a\u00020\u00012\u0006\u0010/\u001a\u00020'2\u0006\u00104\u001a\u00020\u00012\u0006\u00105\u001a\u00020\n2\u0006\u00106\u001a\u00020\u00012\u0006\u00107\u001a\u00020\u00012\u0006\u00108\u001a\u000209H\u0002\u001a \u0010:\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020#2\u0006\u0010;\u001a\u00020+2\u0006\u0010<\u001a\u00020\u0001H\u0002\u001a\u0010\u0010=\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020#H\u0002\u001a\u0018\u0010>\u001a\u00020\n2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0001H\u0002\u001a\u001a\u0010?\u001a\u00020#2\u0006\u0010)\u001a\u00020\u00142\b\b\u0002\u0010@\u001a\u00020AH\u0000\u001a\u0018\u0010B\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020#2\u0006\u0010@\u001a\u00020AH\u0002\u001a*\u0010C\u001a\u0002HD\"\u0004\b\u0000\u0010D2\u0006\u0010E\u001a\u00020\u00142\f\u0010F\u001a\b\u0012\u0004\u0012\u0002HD0GH\u0082\b¢\u0006\u0002\u0010H\u001a\u0018\u0010I\u001a\u00020#2\u0006\u0010)\u001a\u00020\u00142\u0006\u0010@\u001a\u00020AH\u0002\u001a\u0018\u0010J\u001a\u00020#2\u0006\u0010)\u001a\u00020\u00142\u0006\u0010@\u001a\u00020AH\u0002\u001a\u0018\u0010K\u001a\u00020+2\u0006\u0010)\u001a\u00020\u00142\u0006\u0010@\u001a\u00020AH\u0002\u001a\u0018\u0010L\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u00142\u0006\u0010@\u001a\u00020AH\u0002\u001a\u0018\u0010M\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u00142\u0006\u0010@\u001a\u00020AH\u0002\u001a\u0010\u0010N\u001a\u00020\u00192\u0006\u0010O\u001a\u00020\u0014H\u0000\u001a \u0010P\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u00142\u0006\u0010Q\u001a\u00020\u00142\u0006\u0010@\u001a\u00020AH\u0002\u001a\u0018\u0010R\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020#2\u0006\u0010S\u001a\u00020TH\u0002\u001a\u0010\u0010U\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u0014H\u0002\u001a!\u0010V\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u00142\n\b\u0002\u0010W\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0002\u0010X\u001a\u0010\u0010Y\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u0014H\u0002\u001a\u0010\u0010Z\u001a\u00020\b2\u0006\u0010\"\u001a\u00020#H\u0002\u001a\u0012\u0010[\u001a\u0004\u0018\u00010\u00012\u0006\u0010)\u001a\u00020\u0014H\u0002\u001a\u0010\u0010\\\u001a\u00020+2\u0006\u0010\u001d\u001a\u00020\u0014H\u0002\u001a\u0018\u0010]\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u0014H\u0002\u001a\u0018\u0010^\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u0014H\u0002\u001a \u0010_\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u00142\u0006\u0010Q\u001a\u00020\u00142\u0006\u0010@\u001a\u00020AH\u0002\u001a\u0010\u0010`\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u0014H\u0002\u001a\u0010\u0010a\u001a\u00020\u00192\u0006\u0010O\u001a\u00020\u0014H\u0002\u001a*\u0010b\u001a\u0002HD\"\u0004\b\u0000\u0010D2\u0006\u0010c\u001a\u00020\u00012\f\u0010F\u001a\b\u0012\u0004\u0012\u0002HD0GH\u0082\b¢\u0006\u0002\u0010d\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006e"}, d2 = {"DB_NAME", "", "UPGRADE_BACKUP_NAME", "UPGRADE_BACKUP_STAGING_NAME", "UPGRADE_DATABASE_STAGING_NAME", "UPGRADE_RECOVERY_STAGING_NAME", "UPGRADE_LOCK_NAME", "FILE_OPERATION_ATTEMPTS", "", "FILE_OPERATION_RETRY_MS", "", "CATALOG_ENVELOPE_VERSION", "CATALOG_CONTENT_KEY_BYTES", "CATALOG_NONCE_BYTES", "CATALOG_GCM_TAG_BITS", "catalogContentKeyIdPattern", "Lkotlin/text/Regex;", "catalogSecureRandom", "Ljava/security/SecureRandom;", "debugDatabaseFile", "Ljava/io/File;", "publishPrepopulatedDatabase", "", "onProgress", "Lkotlin/Function1;", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "writeCatalogBaselineConfig", "source", "destination", "readCatalogSyncBaseline", "Lcom/darkdeveloper/kawaiianimes/data/local/CatalogSyncBaseline;", "latestUpdatedCursor", "Lkotlin/Pair;", "driver", "Lapp/cash/sqldelight/db/SqlDriver;", "table", "createPrepopulatedDatabase", "androidCatalogProtection", "Lcom/darkdeveloper/kawaiianimes/data/local/CatalogProtection;", "validatePrepopulatedDatabase", "dbFile", "expectProtectedCatalog", "", "readCatalogProtectionFromEnvironment", "portableCatalogProtection", "protectCatalog", "protection", "readCatalogValues", "Lcom/darkdeveloper/kawaiianimes/data/local/ProtectedCatalogValue;", "column", "encryptCatalogValue", "type", "id", "field", "plaintext", "cipher", "Ljavax/crypto/Cipher;", "validateCatalogProtection", "expectProtected", "databaseName", "validateEmptyUserTables", "rowCount", "createDesktopDriverAt", "log", "Lco/touchlab/kermit/Logger;", "enableDesktopWal", "withUpgradeLock", "T", "dbDir", "block", "Lkotlin/Function0;", "(Ljava/io/File;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "createDriverLocked", "createEmptyDatabase", "installPrepopulatedDatabase", "restoreInterruptedUpgradeIfNeeded", "replaceAndRestoreKmpUserData", "checkpointDesktopDatabaseForCopy", "file", "restoreKmpUserDataTransaction", "backupFile", "verifyRestoredRows", "spec", "Lcom/darkdeveloper/kawaiianimes/data/local/MigrationTableSpec;", "validateUpgradedDatabase", "validateDatabase", "expectedVersion", "(Ljava/io/File;Ljava/lang/Integer;)V", "readDatabaseVersion", "readUserVersion", "readMigrationSource", "copyPackagedDatabaseTo", "copyFileDurably", "replaceFileAtomically", "restoreOriginalBackup", "deleteDatabaseSidecars", "deleteIfExistsWithRetry", "retryFileOperation", "description", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nDriverFactory.desktop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DriverFactory.desktop.kt\ncom/darkdeveloper/kawaiianimes/data/local/DriverFactory_desktopKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Logger.kt\nco/touchlab/kermit/Logger\n+ 5 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,964:1\n509#1,5:983\n948#1,14:1192\n948#1,14:1218\n1#2:965\n2199#3,2:966\n2199#3,2:968\n2199#3,2:970\n1945#3,3:972\n1945#3,3:975\n3076#3,3:978\n2199#3,2:981\n2199#3,2:1232\n133#4,2:988\n135#4:999\n133#4,2:1000\n135#4:1011\n102#4,2:1012\n104#4:1023\n133#4,2:1024\n135#4:1035\n102#4,2:1036\n104#4:1047\n102#4,2:1048\n104#4:1059\n102#4,2:1060\n104#4:1071\n102#4,2:1072\n104#4:1083\n133#4,2:1084\n135#4:1095\n133#4,2:1096\n135#4:1107\n133#4,2:1108\n135#4:1119\n133#4,2:1120\n135#4:1131\n102#4,2:1132\n104#4:1143\n102#4,2:1144\n104#4:1155\n102#4,2:1156\n104#4:1167\n102#4,2:1168\n104#4:1179\n164#4,2:1180\n166#4:1191\n133#4,2:1206\n135#4:1217\n102#4,2:1234\n104#4:1245\n31#5,9:990\n31#5,9:1002\n31#5,9:1014\n31#5,9:1026\n31#5,9:1038\n31#5,9:1050\n31#5,9:1062\n31#5,9:1074\n31#5,9:1086\n31#5,9:1098\n31#5,9:1110\n31#5,9:1122\n31#5,9:1134\n31#5,9:1146\n31#5,9:1158\n31#5,9:1170\n31#5,9:1182\n31#5,9:1208\n31#5,9:1236\n*S KotlinDebug\n*F\n+ 1 DriverFactory.desktop.kt\ncom/darkdeveloper/kawaiianimes/data/local/DriverFactory_desktopKt\n*L\n475#1:983,5\n904#1:1192,14\n942#1:1218,14\n296#1:966,2\n348#1:968,2\n361#1:970,2\n437#1:972,3\n438#1:975,3\n442#1:978,3\n449#1:981,2\n258#1:1232,2\n496#1:988,2\n496#1:999\n500#1:1000,2\n500#1:1011\n525#1:1012,2\n525#1:1023\n527#1:1024,2\n527#1:1035\n551#1:1036,2\n551#1:1047\n566#1:1048,2\n566#1:1059\n573#1:1060,2\n573#1:1071\n601#1:1072,2\n601#1:1083\n638#1:1084,2\n638#1:1095\n652#1:1096,2\n652#1:1107\n658#1:1108,2\n658#1:1119\n668#1:1120,2\n668#1:1131\n694#1:1132,2\n694#1:1143\n701#1:1144,2\n701#1:1155\n712#1:1156,2\n712#1:1167\n717#1:1168,2\n717#1:1179\n719#1:1180,2\n719#1:1191\n931#1:1206,2\n931#1:1217\n769#1:1234,2\n769#1:1245\n496#1:990,9\n500#1:1002,9\n525#1:1014,9\n527#1:1026,9\n551#1:1038,9\n566#1:1050,9\n573#1:1062,9\n601#1:1074,9\n638#1:1086,9\n652#1:1098,9\n658#1:1110,9\n668#1:1122,9\n694#1:1134,9\n701#1:1146,9\n712#1:1158,9\n717#1:1170,9\n719#1:1182,9\n931#1:1208,9\n769#1:1236,9\n*E\n"})
public final class DriverFactory_desktopKt {
    private static final String DB_NAME = "kawaii.db";
    private static final String UPGRADE_BACKUP_NAME = "kawaii_upgrade_backup.db";
    private static final String UPGRADE_BACKUP_STAGING_NAME = "kawaii_upgrade_backup.db.tmp";
    private static final String UPGRADE_DATABASE_STAGING_NAME = "kawaii_upgrade_new.db";
    private static final String UPGRADE_RECOVERY_STAGING_NAME = "kawaii_upgrade_recovery.db";
    private static final String UPGRADE_LOCK_NAME = "kawaii_upgrade.lock";
    private static final int FILE_OPERATION_ATTEMPTS = 5;
    private static final long FILE_OPERATION_RETRY_MS = 100;
    private static final String CATALOG_ENVELOPE_VERSION = "kce1";
    private static final int CATALOG_CONTENT_KEY_BYTES = 32;
    private static final int CATALOG_NONCE_BYTES = 12;
    private static final int CATALOG_GCM_TAG_BITS = 128;
    private static final Regex catalogContentKeyIdPattern = new Regex("^[A-Za-z0-9_-]{1,64}$");
    private static final SecureRandom catalogSecureRandom = new SecureRandom();

    private static final Unit publishPrepopulatedDatabase$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    private static final File debugDatabaseFile() {
        File absoluteFile = new File("kawaii_prepopulated.db").getAbsoluteFile();
        Intrinsics.checkNotNullExpressionValue(absoluteFile, "getAbsoluteFile(...)");
        return absoluteFile;
    }

    private static /* synthetic */ Object publishPrepopulatedDatabase$default$78b20500(Function1 function1, Continuation continuation, int i) {
        if ((i & 1) != 0) {
            function1 = DriverFactory_desktopKt::publishPrepopulatedDatabase$lambda$0;
        }
        return publishPrepopulatedDatabase(function1, continuation);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.local.DriverFactory_desktopKt$publishPrepopulatedDatabase$3, reason: invalid class name */
    /* JADX INFO: compiled from: DriverFactory.desktop.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/local/DriverFactory_desktopKt$publishPrepopulatedDatabase$3.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DriverFactory.desktop.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.local.DriverFactory_desktopKt$publishPrepopulatedDatabase$3", v = 2)
    @SourceDebugExtension({"SMAP\nDriverFactory.desktop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DriverFactory.desktop.kt\ncom/darkdeveloper/kawaiianimes/data/local/DriverFactory_desktopKt$publishPrepopulatedDatabase$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,964:1\n1#2:965\n1745#3:966\n1820#3,3:967\n*S KotlinDebug\n*F\n+ 1 DriverFactory.desktop.kt\ncom/darkdeveloper/kawaiianimes/data/local/DriverFactory_desktopKt$publishPrepopulatedDatabase$3\n*L\n124#1:966\n124#1:967,3\n*E\n"})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object> {
        private int label;
        private /* synthetic */ Function1<String, Unit> $onProgress;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(Function1<? super String, Unit> function1, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$onProgress = function1;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new AnonymousClass3(this.$onProgress, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super List<String>> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            throw new IllegalStateException("La publicación de la DB solo está disponible en modo debug".toString());
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Object publishPrepopulatedDatabase(Function1<? super String, Unit> function1, Continuation<? super List<String>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass3(function1, null), continuation);
    }

    private static final void writeCatalogBaselineConfig(File source, File destination) throws Exception {
        CatalogSyncBaseline baseline = readCatalogSyncBaseline(source);
        Regex timestampPattern = new Regex("^\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}(?:\\.\\d{1,6})?$");
        if (!timestampPattern.matches(baseline.getAnimeUpdatedAt())) {
            throw new IllegalStateException("Cursor de anime inválido".toString());
        }
        if (!timestampPattern.matches(baseline.getPlayerUpdatedAt())) {
            throw new IllegalStateException("Cursor de player inválido".toString());
        }
        if (!timestampPattern.matches(baseline.getEpisodeUpdatedAt())) {
            throw new IllegalStateException("Cursor de episodio inválido".toString());
        }
        long episodeId = baseline.getEpisodeId();
        String episodeUpdatedAt = baseline.getEpisodeUpdatedAt();
        long episodeUpdatedId = baseline.getEpisodeUpdatedId();
        String animeUpdatedAt = baseline.getAnimeUpdatedAt();
        long animeId = baseline.getAnimeId();
        baseline.getPlayerUpdatedAt();
        baseline.getPlayerId();
        String content = StringsKt.trimIndent("\n        <?php\n\n        // Generado por el publicador de la DB prepoblada de Desktop.\n        // /api/sync nunca entrega filas anteriores a estos cursores.\n        return [\n            'episode_id' => " + episodeId + ",\n            'episode_updated_at' => '" + episodeId + "',\n            'episode_updated_id' => " + episodeUpdatedAt + ",\n            'anime_updated_at' => '" + episodeUpdatedId + "',\n            'anime_id' => " + episodeId + ",\n            'player_updated_at' => '" + animeUpdatedAt + "',\n            'player_id' => " + animeId + ",\n        ];\n    ") + "\n";
        File directory = destination.getParentFile();
        if (directory == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        if (!(directory.exists() || directory.mkdirs())) {
            throw new IllegalStateException(("No se pudo crear " + directory.getAbsolutePath()).toString());
        }
        File staging = new File(directory, destination.getName() + ".publishing");
        deleteIfExistsWithRetry(staging);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(staging);
            try {
                FileOutputStream output = fileOutputStream;
                output.write(StringsKt.encodeToByteArray(content));
                output.getFD().sync();
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
                replaceFileAtomically(staging, destination);
            } catch (Throwable th) {
                CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
                throw th;
            }
        } catch (Exception error) {
            deleteIfExistsWithRetry(staging);
            throw error;
        }
    }

    private static final CatalogSyncBaseline readCatalogSyncBaseline(File source) {
        SqlDriver jdbcSqliteDriver = new JdbcSqliteDriver("jdbc:sqlite:" + source.getAbsolutePath(), (Properties) null, 2, (DefaultConstructorMarker) null);
        try {
            long episodeId = ((Number) SqlDriver.DefaultImpls.executeQuery$default(jdbcSqliteDriver, (Integer) null, "SELECT COALESCE(MAX(id), 0) FROM EpisodeEntity", DriverFactory_desktopKt::readCatalogSyncBaseline$lambda$0, 0, (Function1) null, 16, (Object) null).getValue()).longValue();
            Pair<String, Long> pairLatestUpdatedCursor = latestUpdatedCursor(jdbcSqliteDriver, "AnimeEntity");
            Pair<String, Long> pairLatestUpdatedCursor2 = latestUpdatedCursor(jdbcSqliteDriver, "PlayerEntity");
            Pair<String, Long> pairLatestUpdatedCursor3 = latestUpdatedCursor(jdbcSqliteDriver, "EpisodeEntity");
            return new CatalogSyncBaseline(episodeId, (String) pairLatestUpdatedCursor3.getFirst(), ((Number) pairLatestUpdatedCursor3.getSecond()).longValue(), (String) pairLatestUpdatedCursor.getFirst(), ((Number) pairLatestUpdatedCursor.getSecond()).longValue(), (String) pairLatestUpdatedCursor2.getFirst(), ((Number) pairLatestUpdatedCursor2.getSecond()).longValue());
        } finally {
            jdbcSqliteDriver.close();
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002c  */
    private static final QueryResult readCatalogSyncBaseline$lambda$0(SqlCursor cursor) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        if (((Boolean) cursor.next().getValue()).booleanValue()) {
            Long l = cursor.getLong(0);
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
        } else {
            jLongValue = 0;
        }
        return QueryResult.Value.box-impl(QueryResult.Value.constructor-impl(Long.valueOf(jLongValue)));
    }

    private static final Pair<String, Long> latestUpdatedCursor(SqlDriver driver, String table) {
        return (Pair) SqlDriver.DefaultImpls.executeQuery$default(driver, (Integer) null, "SELECT updated_at, id FROM " + table + " ORDER BY updated_at DESC, id DESC LIMIT 1", (v1) -> {
            return latestUpdatedCursor$lambda$0(r3, v1);
        }, 0, (Function1) null, 16, (Object) null).getValue();
    }

    private static final QueryResult latestUpdatedCursor$lambda$0(String $table, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        if (!((Boolean) cursor.next().getValue()).booleanValue()) {
            throw new IllegalStateException(($table + " está vacía; no se puede publicar su cursor").toString());
        }
        String string = cursor.getString(0);
        if (string == null) {
            throw new IllegalStateException(($table + ".updated_at es nulo").toString());
        }
        Long l = cursor.getLong(1);
        if (l != null) {
            return QueryResult.Value.box-impl(QueryResult.Value.constructor-impl(TuplesKt.to(string, l)));
        }
        throw new IllegalStateException(($table + ".id es nulo").toString());
    }

    private static void createPrepopulatedDatabase(File source, File destination, CatalogProtection androidCatalogProtection) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(destination, "destination");
        SqlDriver jdbcSqliteDriver = new JdbcSqliteDriver("jdbc:sqlite:" + destination.getAbsolutePath(), (Properties) null, 2, (DefaultConstructorMarker) null);
        String absolutePath = source.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        String escapedSourcePath = StringsKt.replace$default(StringsKt.replace$default(absolutePath, "\\", "/", false, 4, (Object) null), "'", "''", false, 4, (Object) null);
        try {
            KawaiiDatabase.Companion companion = KawaiiDatabase.INSTANCE;
            KawaiiDatabase.Companion.getSchema().create(jdbcSqliteDriver);
            DatabaseFactoryKt.createKawaiiDatabase(jdbcSqliteDriver).transaction(true, (v3) -> {
                return createPrepopulatedDatabase$lambda$0(r2, r3, r4, v3);
            });
            SqlDriver.DefaultImpls.execute$default(jdbcSqliteDriver, (Integer) null, "VACUUM", 0, (Function1) null, 8, (Object) null);
            DatabaseMigrationManifest.INSTANCE.validateCurrentSchema(jdbcSqliteDriver);
            validateEmptyUserTables(jdbcSqliteDriver);
        } finally {
            jdbcSqliteDriver.close();
        }
    }

    private static final Unit createPrepopulatedDatabase$lambda$0$1(SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindString(0, "FRESH_INSTALL");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x01b5  */
    private static void validatePrepopulatedDatabase(File dbFile, boolean expectProtectedCatalog) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Intrinsics.checkNotNullParameter(dbFile, "dbFile");
        validateDatabase(dbFile, 5);
        SqlDriver jdbcSqliteDriver = new JdbcSqliteDriver("jdbc:sqlite:" + dbFile.getAbsolutePath(), (Properties) null, 2, (DefaultConstructorMarker) null);
        try {
            DatabaseMigrationManifest.INSTANCE.validateCurrentSchema(jdbcSqliteDriver);
            validateEmptyUserTables(jdbcSqliteDriver);
            if (!Intrinsics.areEqual(readMigrationSource(dbFile), "FRESH_INSTALL")) {
                throw new IllegalStateException((dbFile.getName() + " no está marcada como FRESH_INSTALL").toString());
            }
            for (String table : CollectionsKt.listOf(new String[]{"AnimeEntity", "EpisodeEntity", "PlayerEntity", "ServerEntity"})) {
                if (!(rowCount(jdbcSqliteDriver, table) > 0)) {
                    throw new IllegalStateException((table + " está vacía en " + dbFile.getName()).toString());
                }
            }
            SqlDriver sqlDriver = jdbcSqliteDriver;
            String name = dbFile.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            List<ProtectedCatalogValue> catalogValues = readCatalogValues(sqlDriver, "PlayerEntity", "link");
            List<ProtectedCatalogValue> catalogValues2 = readCatalogValues(sqlDriver, "ServerEntity", "embed");
            if (!(!catalogValues.isEmpty())) {
                throw new IllegalStateException((name + " no contiene reproductores").toString());
            }
            if (expectProtectedCatalog) {
                List<ProtectedCatalogValue> list = catalogValues;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!StringsKt.startsWith$default(((ProtectedCatalogValue) it.next()).getValue(), "kp2:", false, 2, (Object) null)) {
                                z2 = false;
                                break;
                            }
                        } else {
                            z2 = true;
                            break;
                        }
                    }
                } else {
                    z2 = true;
                    break;
                }
                if (z2) {
                    List<ProtectedCatalogValue> list2 = catalogValues2;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator<T> it2 = list2.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (!StringsKt.startsWith$default(((ProtectedCatalogValue) it2.next()).getValue(), "kce1.", false, 2, (Object) null)) {
                                    z4 = false;
                                    break;
                                }
                            } else {
                                z4 = true;
                                break;
                            }
                        }
                    } else {
                        z4 = true;
                        break;
                    }
                    if (z4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                } else {
                    z3 = false;
                }
                if (!z3) {
                    throw new IllegalStateException((name + " no contiene enlaces compactos y embeds cifrados").toString());
                }
            } else {
                List listPlus = CollectionsKt.plus(catalogValues, catalogValues2);
                if (!(listPlus instanceof Collection) || !listPlus.isEmpty()) {
                    Iterator it3 = listPlus.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            z = true;
                            break;
                        }
                        ProtectedCatalogValue protectedCatalogValue = (ProtectedCatalogValue) it3.next();
                        if (StringsKt.startsWith$default(protectedCatalogValue.getValue(), "kp2:", false, 2, (Object) null) || StringsKt.startsWith$default(protectedCatalogValue.getValue(), "kce1.", false, 2, (Object) null)) {
                            z = false;
                            break;
                        }
                    }
                } else {
                    z = true;
                    break;
                }
                if (!z) {
                    throw new IllegalStateException((name + " recibió valores Android aunque no es Android").toString());
                }
            }
            jdbcSqliteDriver.close();
        } catch (Throwable th) {
            jdbcSqliteDriver.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CatalogProtection readCatalogProtectionFromEnvironment() {
        DesktopPublisherSettingsKt.desktopPublisherSetting("CATALOG_CONTENT_KEY_ID");
        if (!catalogContentKeyIdPattern.matches("")) {
            throw new IllegalStateException("KAWAII_CATALOG_CONTENT_KEY_ID debe contener entre 1 y 64 caracteres alfanuméricos, '_' o '-'".toString());
        }
        DesktopPublisherSettingsKt.desktopPublisherSetting("CATALOG_CONTENT_KEY");
        try {
            byte[] decodedKey = Base64.getDecoder().decode("");
            if (!(decodedKey.length == 32)) {
                throw new IllegalStateException("KAWAII_CATALOG_CONTENT_KEY debe decodificar exactamente 32 bytes".toString());
            }
            Intrinsics.checkNotNull(decodedKey);
            return new CatalogProtection("", decodedKey);
        } catch (IllegalArgumentException unused) {
            throw new IllegalStateException("KAWAII_CATALOG_CONTENT_KEY no contiene Base64 válido".toString());
        }
    }

    private static CatalogProtection portableCatalogProtection(CatalogProtection source) throws NoSuchAlgorithmException, InvalidKeyException {
        Intrinsics.checkNotNullParameter(source, "source");
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(StringsKt.encodeToByteArray(source.getKeyId() + ":portable-v2"));
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        String idHash = ArraysKt.joinToString$default(bArrDigest, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (v0) -> {
            return portableCatalogProtection$lambda$0(v0);
        }, 30, (Object) null);
        Mac $this$portableCatalogProtection_u24lambda_u241 = Mac.getInstance("HmacSHA256");
        $this$portableCatalogProtection_u24lambda_u241.init(new SecretKeySpec(source.getKey(), "HmacSHA256"));
        byte[] key = $this$portableCatalogProtection_u24lambda_u241.doFinal(StringsKt.encodeToByteArray("kawaii-catalog-portable-v2"));
        String str = "c2_" + StringsKt.take(idHash, 24);
        Intrinsics.checkNotNull(key);
        return new CatalogProtection(str, key);
    }

    private static final CharSequence portableCatalogProtection$lambda$0(byte it) {
        Object[] objArr = {Byte.valueOf(it)};
        String str = String.format("%02x", Arrays.copyOf(objArr, objArr.length));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private static void protectCatalog(SqlDriver driver, CatalogProtection protection) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(driver, "driver");
        Intrinsics.checkNotNullParameter(protection, "protection");
        if (!catalogContentKeyIdPattern.matches(protection.getKeyId())) {
            throw new IllegalArgumentException("keyId de catálogo inválido".toString());
        }
        if (!(protection.getKey().length == 32)) {
            throw new IllegalArgumentException("La clave de catálogo debe tener 32 bytes".toString());
        }
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        for (ProtectedCatalogValue row : readCatalogValues(driver, "PlayerEntity", "link")) {
            if (!((StringsKt.startsWith$default(row.getValue(), "kce1.", false, 2, (Object) null) || StringsKt.startsWith$default(row.getValue(), "kp2:", false, 2, (Object) null)) ? false : true)) {
                throw new IllegalStateException(("PlayerEntity " + row.getId() + " ya estaba protegido; se evitó transformarlo dos veces").toString());
            }
            String plainLink = StringsKt.reversed(row.getValue()).toString();
            String envelope = CompactCatalogLink.encode$default$f079792(CompactCatalogLink.INSTANCE, plainLink, protection.getKey(), null, 4);
            driver.execute((Integer) null, "UPDATE PlayerEntity SET link = ? WHERE id = ?", 2, (v2) -> {
                return protectCatalog$lambda$2$1(r4, r5, v2);
            });
        }
        for (ProtectedCatalogValue row2 : readCatalogValues(driver, "ServerEntity", "embed")) {
            if (!((StringsKt.startsWith$default(row2.getValue(), "kce1.", false, 2, (Object) null) || StringsKt.startsWith$default(row2.getValue(), "kp2:", false, 2, (Object) null)) ? false : true)) {
                throw new IllegalStateException(("ServerEntity " + row2.getId() + " ya estaba cifrado; se evitó cifrarlo dos veces").toString());
            }
            long id = row2.getId();
            String value = row2.getValue();
            Intrinsics.checkNotNull(cipher);
            byte[] bArr = new byte[12];
            catalogSecureRandom.nextBytes(bArr);
            cipher.init(1, new SecretKeySpec(protection.getKey(), "AES"), new GCMParameterSpec(CATALOG_GCM_TAG_BITS, bArr));
            cipher.updateAAD(StringsKt.encodeToByteArray("server" + ":" + id + ":" + "server" + ":v1"));
            byte[] bArrDoFinal = cipher.doFinal(StringsKt.encodeToByteArray(value));
            Base64.Encoder encoderWithoutPadding = Base64.getUrlEncoder().withoutPadding();
            String envelope2 = CollectionsKt.joinToString$default(CollectionsKt.listOf(new String[]{CATALOG_ENVELOPE_VERSION, protection.getKeyId(), "server", String.valueOf(id), "embed", encoderWithoutPadding.encodeToString(bArr), encoderWithoutPadding.encodeToString(bArrDoFinal)}), ".", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            driver.execute((Integer) null, "UPDATE ServerEntity SET embed = ? WHERE id = ?", 2, (v2) -> {
                return protectCatalog$lambda$3$1(r4, r5, v2);
            });
        }
    }

    private static final Unit protectCatalog$lambda$2$1(String $envelope, ProtectedCatalogValue $row, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindString(0, $envelope);
        $this$execute.bindLong(1, Long.valueOf($row.getId()));
        return Unit.INSTANCE;
    }

    private static final Unit protectCatalog$lambda$3$1(String $envelope, ProtectedCatalogValue $row, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindString(0, $envelope);
        $this$execute.bindLong(1, Long.valueOf($row.getId()));
        return Unit.INSTANCE;
    }

    private static final List<ProtectedCatalogValue> readCatalogValues(SqlDriver driver, String table, String column) {
        return (List) SqlDriver.DefaultImpls.executeQuery$default(driver, (Integer) null, "SELECT id, " + column + " FROM " + table + " WHERE " + column + " IS NOT NULL", (v2) -> {
            return readCatalogValues$lambda$0(r3, r4, v2);
        }, 0, (Function1) null, 16, (Object) null).getValue();
    }

    private static final QueryResult readCatalogValues$lambda$0(String $table, String $column, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        List rows = new ArrayList();
        while (((Boolean) cursor.next().getValue()).booleanValue()) {
            Long l = cursor.getLong(0);
            if (l == null) {
                throw new IllegalStateException(($table + " contiene un id nulo").toString());
            }
            long id = l.longValue();
            String value = cursor.getString(1);
            if (value == null) {
                throw new IllegalStateException(($table + "." + $column + " contiene un valor nulo").toString());
            }
            rows.add(new ProtectedCatalogValue(id, value));
        }
        return QueryResult.Value.box-impl(QueryResult.Value.constructor-impl(rows));
    }

    private static final String encryptCatalogValue(CatalogProtection protection, String type, long id, String field, String plaintext, Cipher cipher) throws BadPaddingException, IllegalBlockSizeException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] p0 = new byte[12];
        catalogSecureRandom.nextBytes(p0);
        String aad = type + ":" + id + ":" + type + ":v1";
        cipher.init(1, new SecretKeySpec(protection.getKey(), "AES"), new GCMParameterSpec(CATALOG_GCM_TAG_BITS, p0));
        cipher.updateAAD(StringsKt.encodeToByteArray(aad));
        byte[] ciphertextAndTag = cipher.doFinal(StringsKt.encodeToByteArray(plaintext));
        Base64.Encoder encoder = Base64.getUrlEncoder().withoutPadding();
        return CollectionsKt.joinToString$default(CollectionsKt.listOf(new String[]{CATALOG_ENVELOPE_VERSION, protection.getKeyId(), type, String.valueOf(id), field, encoder.encodeToString(p0), encoder.encodeToString(ciphertextAndTag)}), ".", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00d7  */
    private static final void validateCatalogProtection(SqlDriver driver, boolean expectProtected, String databaseName) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Iterable catalogValues = readCatalogValues(driver, "PlayerEntity", "link");
        Iterable catalogValues2 = readCatalogValues(driver, "ServerEntity", "embed");
        if (!(!((Collection) catalogValues).isEmpty())) {
            throw new IllegalStateException((databaseName + " no contiene reproductores").toString());
        }
        if (!expectProtected) {
            Iterable<ProtectedCatalogValue> $this$none$iv = CollectionsKt.plus((Collection) catalogValues, catalogValues2);
            if (($this$none$iv instanceof Collection) && ((Collection) $this$none$iv).isEmpty()) {
                z = true;
            } else {
                for (ProtectedCatalogValue it : $this$none$iv) {
                    if (StringsKt.startsWith$default(it.getValue(), "kp2:", false, 2, (Object) null) || StringsKt.startsWith$default(it.getValue(), "kce1.", false, 2, (Object) null)) {
                        z = false;
                    }
                }
                z = true;
            }
            if (!z) {
                throw new IllegalStateException((databaseName + " recibió valores Android aunque no es Android").toString());
            }
            return;
        }
        Iterable $this$all$iv = catalogValues;
        if (!($this$all$iv instanceof Collection) || !((Collection) $this$all$iv).isEmpty()) {
            Iterator it2 = $this$all$iv.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (!StringsKt.startsWith$default(((ProtectedCatalogValue) it2.next()).getValue(), "kp2:", false, 2, (Object) null)) {
                        z2 = false;
                        break;
                    }
                } else {
                    z2 = true;
                    break;
                }
            }
        } else {
            z2 = true;
            break;
        }
        if (z2) {
            Iterable $this$all$iv2 = catalogValues2;
            if (!($this$all$iv2 instanceof Collection) || !((Collection) $this$all$iv2).isEmpty()) {
                Iterator it3 = $this$all$iv2.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        if (!StringsKt.startsWith$default(((ProtectedCatalogValue) it3.next()).getValue(), "kce1.", false, 2, (Object) null)) {
                            z4 = false;
                            break;
                        }
                    } else {
                        z4 = true;
                        break;
                    }
                }
            } else {
                z4 = true;
                break;
            }
            if (z4) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            z3 = false;
        }
        if (!z3) {
            throw new IllegalStateException((databaseName + " no contiene enlaces compactos y embeds cifrados").toString());
        }
    }

    private static final void validateEmptyUserTables(SqlDriver driver) {
        DatabaseMigrationManifest databaseMigrationManifest = DatabaseMigrationManifest.INSTANCE;
        for (MigrationTableSpec table : DatabaseMigrationManifest.getCopiedUserTables()) {
            if (!(rowCount(driver, table.getName()) == 0)) {
                throw new IllegalStateException(("La DB prepoblada contiene datos locales en " + table.getName()).toString());
            }
        }
    }

    private static final long rowCount(SqlDriver driver, String table) {
        return ((Number) SqlDriver.DefaultImpls.executeQuery$default(driver, (Integer) null, "SELECT COUNT(*) FROM " + table, DriverFactory_desktopKt::rowCount$lambda$0, 0, (Function1) null, 16, (Object) null).getValue()).longValue();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002c  */
    private static final QueryResult rowCount$lambda$0(SqlCursor cursor) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        if (((Boolean) cursor.next().getValue()).booleanValue()) {
            Long l = cursor.getLong(0);
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
        } else {
            jLongValue = 0;
        }
        return QueryResult.Value.box-impl(QueryResult.Value.constructor-impl(Long.valueOf(jLongValue)));
    }

    private static /* synthetic */ SqlDriver createDesktopDriverAt$default$694a08bb(File file, Logger logger, int i) {
        if ((i & 2) != 0) {
            logger = Logger.Companion.withTag("DriverFactory");
        }
        return createDesktopDriverAt(file, logger);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x01f4 A[Catch: Throwable -> 0x03e4, all -> 0x03ea, Throwable -> 0x0400, all -> 0x0405, TryCatch #2 {, blocks: (B:16:0x0071, B:17:0x0083, B:19:0x009d, B:27:0x013f, B:29:0x0199, B:30:0x01a4, B:45:0x02c4, B:46:0x02cc, B:47:0x02e2, B:49:0x0308, B:51:0x0332, B:61:0x0387, B:62:0x038d, B:69:0x03a4, B:70:0x03dc, B:54:0x033e, B:59:0x0357, B:60:0x0358, B:65:0x0399, B:67:0x039b, B:68:0x03a3, B:22:0x00ed, B:24:0x0130, B:31:0x01f4, B:33:0x0218, B:35:0x0242, B:36:0x024a, B:39:0x0276, B:40:0x028c, B:41:0x028d, B:43:0x02b7, B:44:0x02bf, B:73:0x03e9, B:75:0x03eb, B:76:0x03f3), top: B:89:0x0071, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0218 A[Catch: Throwable -> 0x03e4, all -> 0x03ea, Throwable -> 0x0400, all -> 0x0405, TryCatch #2 {, blocks: (B:16:0x0071, B:17:0x0083, B:19:0x009d, B:27:0x013f, B:29:0x0199, B:30:0x01a4, B:45:0x02c4, B:46:0x02cc, B:47:0x02e2, B:49:0x0308, B:51:0x0332, B:61:0x0387, B:62:0x038d, B:69:0x03a4, B:70:0x03dc, B:54:0x033e, B:59:0x0357, B:60:0x0358, B:65:0x0399, B:67:0x039b, B:68:0x03a3, B:22:0x00ed, B:24:0x0130, B:31:0x01f4, B:33:0x0218, B:35:0x0242, B:36:0x024a, B:39:0x0276, B:40:0x028c, B:41:0x028d, B:43:0x02b7, B:44:0x02bf, B:73:0x03e9, B:75:0x03eb, B:76:0x03f3), top: B:89:0x0071, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0242 A[Catch: Throwable -> 0x03e4, all -> 0x03ea, Throwable -> 0x0400, all -> 0x0405, TryCatch #2 {, blocks: (B:16:0x0071, B:17:0x0083, B:19:0x009d, B:27:0x013f, B:29:0x0199, B:30:0x01a4, B:45:0x02c4, B:46:0x02cc, B:47:0x02e2, B:49:0x0308, B:51:0x0332, B:61:0x0387, B:62:0x038d, B:69:0x03a4, B:70:0x03dc, B:54:0x033e, B:59:0x0357, B:60:0x0358, B:65:0x0399, B:67:0x039b, B:68:0x03a3, B:22:0x00ed, B:24:0x0130, B:31:0x01f4, B:33:0x0218, B:35:0x0242, B:36:0x024a, B:39:0x0276, B:40:0x028c, B:41:0x028d, B:43:0x02b7, B:44:0x02bf, B:73:0x03e9, B:75:0x03eb, B:76:0x03f3), top: B:89:0x0071, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0270  */
    /* JADX WARN: Code duplicated, block: B:39:0x0276 A[Catch: Throwable -> 0x03e4, all -> 0x03ea, Throwable -> 0x0400, all -> 0x0405, TryCatch #2 {, blocks: (B:16:0x0071, B:17:0x0083, B:19:0x009d, B:27:0x013f, B:29:0x0199, B:30:0x01a4, B:45:0x02c4, B:46:0x02cc, B:47:0x02e2, B:49:0x0308, B:51:0x0332, B:61:0x0387, B:62:0x038d, B:69:0x03a4, B:70:0x03dc, B:54:0x033e, B:59:0x0357, B:60:0x0358, B:65:0x0399, B:67:0x039b, B:68:0x03a3, B:22:0x00ed, B:24:0x0130, B:31:0x01f4, B:33:0x0218, B:35:0x0242, B:36:0x024a, B:39:0x0276, B:40:0x028c, B:41:0x028d, B:43:0x02b7, B:44:0x02bf, B:73:0x03e9, B:75:0x03eb, B:76:0x03f3), top: B:89:0x0071, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x028d A[Catch: Throwable -> 0x03e4, all -> 0x03ea, Throwable -> 0x0400, all -> 0x0405, TryCatch #2 {, blocks: (B:16:0x0071, B:17:0x0083, B:19:0x009d, B:27:0x013f, B:29:0x0199, B:30:0x01a4, B:45:0x02c4, B:46:0x02cc, B:47:0x02e2, B:49:0x0308, B:51:0x0332, B:61:0x0387, B:62:0x038d, B:69:0x03a4, B:70:0x03dc, B:54:0x033e, B:59:0x0357, B:60:0x0358, B:65:0x0399, B:67:0x039b, B:68:0x03a3, B:22:0x00ed, B:24:0x0130, B:31:0x01f4, B:33:0x0218, B:35:0x0242, B:36:0x024a, B:39:0x0276, B:40:0x028c, B:41:0x028d, B:43:0x02b7, B:44:0x02bf, B:73:0x03e9, B:75:0x03eb, B:76:0x03f3), top: B:89:0x0071, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x02b7 A[Catch: Throwable -> 0x03e4, all -> 0x03ea, Throwable -> 0x0400, all -> 0x0405, TryCatch #2 {, blocks: (B:16:0x0071, B:17:0x0083, B:19:0x009d, B:27:0x013f, B:29:0x0199, B:30:0x01a4, B:45:0x02c4, B:46:0x02cc, B:47:0x02e2, B:49:0x0308, B:51:0x0332, B:61:0x0387, B:62:0x038d, B:69:0x03a4, B:70:0x03dc, B:54:0x033e, B:59:0x0357, B:60:0x0358, B:65:0x0399, B:67:0x039b, B:68:0x03a3, B:22:0x00ed, B:24:0x0130, B:31:0x01f4, B:33:0x0218, B:35:0x0242, B:36:0x024a, B:39:0x0276, B:40:0x028c, B:41:0x028d, B:43:0x02b7, B:44:0x02bf, B:73:0x03e9, B:75:0x03eb, B:76:0x03f3), top: B:89:0x0071, outer: #1 }] */
    public static final SqlDriver createDesktopDriverAt(File dbFile, Logger log) {
        SqlDriver jdbcSqliteDriver;
        int userVersion;
        SqlDriver jdbcSqliteDriver2;
        boolean z;
        Intrinsics.checkNotNullParameter(dbFile, "dbFile");
        Intrinsics.checkNotNullParameter(log, "log");
        File dbDir = dbFile.getParentFile();
        if (dbDir == null) {
            throw new IllegalStateException("No se pudo determinar el directorio de la DB Desktop".toString());
        }
        if (!(dbDir.exists() || dbDir.mkdirs())) {
            throw new IllegalStateException(("No se pudo crear el directorio de la DB: " + dbDir.getAbsolutePath()).toString());
        }
        File lockFile$iv = new File(dbDir, UPGRADE_LOCK_NAME);
        FileChannel channel = new RandomAccessFile(lockFile$iv, "rw").getChannel();
        try {
            FileLock fileLockLock = channel.lock();
            try {
                FileLock fileLock = fileLockLock;
                restoreInterruptedUpgradeIfNeeded(dbFile, log);
                if (dbFile.exists()) {
                    jdbcSqliteDriver = new JdbcSqliteDriver("jdbc:sqlite:" + dbFile.getAbsolutePath(), (Properties) null, 2, (DefaultConstructorMarker) null);
                    userVersion = readUserVersion(jdbcSqliteDriver);
                    if (userVersion < 5) {
                        log.getTag();
                        if (((BaseLogger) log).getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                            String str = "Upgrade detectado en PC (v" + userVersion + " → v5) — reemplazando DB prepoblada y conservando datos KMP del usuario";
                        }
                        jdbcSqliteDriver.close();
                        replaceAndRestoreKmpUserData(dbFile, log);
                        jdbcSqliteDriver2 = new JdbcSqliteDriver("jdbc:sqlite:" + dbFile.getAbsolutePath(), (Properties) null, 2, (DefaultConstructorMarker) null);
                    } else {
                        if (userVersion > 5) {
                            jdbcSqliteDriver.close();
                            throw new IllegalStateException(("DB v" + userVersion + " no compatible con esta app (máximo v5)").toString());
                        }
                        log.getTag();
                        if (((BaseLogger) log).getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                            String str2 = "DB al día, version=" + userVersion;
                        }
                        jdbcSqliteDriver2 = jdbcSqliteDriver;
                    }
                } else {
                    log.getTag();
                    ((BaseLogger) log).getConfig().getMinSeverity().compareTo(Severity.Info);
                    File file = new File(dbFile.getParentFile(), UPGRADE_DATABASE_STAGING_NAME);
                    deleteIfExistsWithRetry(file);
                    if (copyPackagedDatabaseTo(file)) {
                        validateDatabase(file, 5);
                        replaceFileAtomically(file, dbFile);
                        validateDatabase(dbFile, 5);
                        log.getTag();
                        if (((BaseLogger) log).getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                            String str3 = "✅ DB prepoblada copiada: " + dbFile.length() + " bytes";
                        }
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        jdbcSqliteDriver = new JdbcSqliteDriver("jdbc:sqlite:" + dbFile.getAbsolutePath(), (Properties) null, 2, (DefaultConstructorMarker) null);
                        userVersion = readUserVersion(jdbcSqliteDriver);
                        if (userVersion < 5) {
                            log.getTag();
                            if (((BaseLogger) log).getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                                String str4 = "Upgrade detectado en PC (v" + userVersion + " → v5) — reemplazando DB prepoblada y conservando datos KMP del usuario";
                            }
                            jdbcSqliteDriver.close();
                            replaceAndRestoreKmpUserData(dbFile, log);
                            jdbcSqliteDriver2 = new JdbcSqliteDriver("jdbc:sqlite:" + dbFile.getAbsolutePath(), (Properties) null, 2, (DefaultConstructorMarker) null);
                        } else {
                            if (userVersion > 5) {
                                jdbcSqliteDriver.close();
                                throw new IllegalStateException(("DB v" + userVersion + " no compatible con esta app (máximo v5)").toString());
                            }
                            log.getTag();
                            if (((BaseLogger) log).getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                                String str5 = "DB al día, version=" + userVersion;
                            }
                            jdbcSqliteDriver2 = jdbcSqliteDriver;
                        }
                    } else {
                        log.getTag();
                        ((BaseLogger) log).getConfig().getMinSeverity().compareTo(Severity.Warn);
                        log.getTag();
                        if (((BaseLogger) log).getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                            String str6 = "Creando " + dbFile.getName() + " de cero con schema completo";
                        }
                        SqlDriver jdbcSqliteDriver3 = new JdbcSqliteDriver("jdbc:sqlite:" + dbFile.getAbsolutePath(), (Properties) null, 2, (DefaultConstructorMarker) null);
                        KawaiiDatabase.Companion companion = KawaiiDatabase.INSTANCE;
                        KawaiiDatabase.Companion.getSchema().create(jdbcSqliteDriver3);
                        SqlDriver.DefaultImpls.execute$default(jdbcSqliteDriver3, (Integer) null, "PRAGMA user_version = 5", 0, (Function1) null, 8, (Object) null);
                        jdbcSqliteDriver3.execute((Integer) null, "INSERT OR REPLACE INTO AppMigrationState(id, source) VALUES (1, ?)", 1, DriverFactory_desktopKt::createEmptyDatabase$lambda$1);
                        jdbcSqliteDriver2 = jdbcSqliteDriver3;
                    }
                }
                SqlDriver sqlDriver = (Closeable) jdbcSqliteDriver2;
                try {
                    SqlDriver driver = sqlDriver;
                    DatabaseMigrationManifest.INSTANCE.validateCurrentSchema(driver);
                    SqlDriver sqlDriver2 = driver;
                    try {
                        String str7 = (String) SqlDriver.DefaultImpls.executeQuery$default(sqlDriver2, (Integer) null, "PRAGMA journal_mode = WAL", DriverFactory_desktopKt::enableDesktopWal$lambda$0, 0, (Function1) null, 16, (Object) null).getValue();
                        if (!StringsKt.equals(str7, "wal", true)) {
                            log.getTag();
                            if (((BaseLogger) log).getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                                sqlDriver2 = "SQLite conservó el modo de diario " + str7;
                            }
                        }
                    } catch (SQLException e) {
                        int errorCode = sqlDriver2.getErrorCode() & 255;
                        if (errorCode != 5 && errorCode != 6) {
                            throw e;
                        }
                        SQLException sQLException = e;
                        log.getTag();
                        ((BaseLogger) log).getConfig().getMinSeverity().compareTo(Severity.Warn);
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(sqlDriver, (Throwable) null);
                    Properties $this$createDesktopDriverAt_u24lambda_u242_u241 = new Properties();
                    $this$createDesktopDriverAt_u24lambda_u242_u241.setProperty("busy_timeout", "5000");
                    $this$createDesktopDriverAt_u24lambda_u242_u241.setProperty("synchronous", "FULL");
                    SqlDriver jdbcSqliteDriver4 = new JdbcSqliteDriver("jdbc:sqlite:" + dbFile.getAbsolutePath(), $this$createDesktopDriverAt_u24lambda_u242_u241);
                    AutoCloseableKt.closeFinally(fileLockLock, (Throwable) null);
                    CloseableKt.closeFinally(channel, (Throwable) null);
                    return jdbcSqliteDriver4;
                } catch (Throwable th) {
                    CloseableKt.closeFinally(sqlDriver, (Throwable) null);
                    throw th;
                }
            } catch (Throwable th2) {
                AutoCloseableKt.closeFinally(fileLockLock, (Throwable) null);
                throw th2;
            }
        } catch (Throwable th3) {
            CloseableKt.closeFinally(channel, (Throwable) null);
            throw th3;
        }
    }

    /* JADX WARN: Type inference failed for: r0v32, types: [java.lang.String, java.sql.SQLException] */
    private static final void enableDesktopWal(SqlDriver driver, Logger log) throws SQLException {
        ?? r0;
        try {
            String mode = (String) SqlDriver.DefaultImpls.executeQuery$default(driver, (Integer) null, "PRAGMA journal_mode = WAL", DriverFactory_desktopKt::enableDesktopWal$lambda$0, 0, (Function1) null, 16, (Object) null).getValue();
            if (StringsKt.equals(mode, "wal", true)) {
                return;
            }
            log.getTag();
            BaseLogger this_$iv$iv = (BaseLogger) log;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                r0 = "SQLite conservó el modo de diario " + mode;
            }
        } catch (SQLException error) {
            int result = r0.getErrorCode() & 255;
            if (result != 5 && result != 6) {
                throw error;
            }
            log.getTag();
            BaseLogger this_$iv$iv2 = (BaseLogger) log;
            this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Warn);
        }
    }

    private static final QueryResult enableDesktopWal$lambda$0(SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        return QueryResult.Value.box-impl(QueryResult.Value.constructor-impl(((Boolean) cursor.next().getValue()).booleanValue() ? cursor.getString(0) : null));
    }

    private static final <T> T withUpgradeLock(File file, Function0<? extends T> function0) {
        FileChannel channel = new RandomAccessFile(new File(file, UPGRADE_LOCK_NAME), "rw").getChannel();
        try {
            FileLock fileLockLock = channel.lock();
            try {
                FileLock fileLock = fileLockLock;
                T t = (T) function0.invoke();
                InlineMarker.finallyStart(1);
                AutoCloseableKt.closeFinally(fileLockLock, (Throwable) null);
                InlineMarker.finallyEnd(1);
                InlineMarker.finallyStart(1);
                CloseableKt.closeFinally(channel, (Throwable) null);
                InlineMarker.finallyEnd(1);
                return t;
            } catch (Throwable th) {
                InlineMarker.finallyStart(1);
                AutoCloseableKt.closeFinally(fileLockLock, (Throwable) null);
                InlineMarker.finallyEnd(1);
                throw th;
            }
        } catch (Throwable th2) {
            InlineMarker.finallyStart(1);
            CloseableKt.closeFinally(channel, (Throwable) null);
            InlineMarker.finallyEnd(1);
            throw th2;
        }
    }

    private static final SqlDriver createDriverLocked(File dbFile, Logger log) throws Exception {
        restoreInterruptedUpgradeIfNeeded(dbFile, log);
        if (!dbFile.exists()) {
            log.getTag();
            BaseLogger this_$iv$iv = (BaseLogger) log;
            this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info);
            if (!installPrepopulatedDatabase(dbFile, log)) {
                log.getTag();
                BaseLogger this_$iv$iv2 = (BaseLogger) log;
                this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Warn);
                return createEmptyDatabase(dbFile, log);
            }
        }
        SqlDriver jdbcSqliteDriver = new JdbcSqliteDriver("jdbc:sqlite:" + dbFile.getAbsolutePath(), (Properties) null, 2, (DefaultConstructorMarker) null);
        int currentVersion = readUserVersion(jdbcSqliteDriver);
        if (currentVersion < 5) {
            log.getTag();
            BaseLogger this_$iv$iv3 = (BaseLogger) log;
            if (this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                String str = "Upgrade detectado en PC (v" + currentVersion + " → v5) — reemplazando DB prepoblada y conservando datos KMP del usuario";
            }
            jdbcSqliteDriver.close();
            replaceAndRestoreKmpUserData(dbFile, log);
            return new JdbcSqliteDriver("jdbc:sqlite:" + dbFile.getAbsolutePath(), (Properties) null, 2, (DefaultConstructorMarker) null);
        }
        if (currentVersion > 5) {
            jdbcSqliteDriver.close();
            throw new IllegalStateException(("DB v" + currentVersion + " no compatible con esta app (máximo v5)").toString());
        }
        log.getTag();
        BaseLogger this_$iv$iv4 = (BaseLogger) log;
        if (this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
            String str2 = "DB al día, version=" + currentVersion;
        }
        return jdbcSqliteDriver;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0039  */
    private static final Unit createDriverLocked$lambda$2(int $currentVersion, JdbcSqliteDriver $driver, TransactionWithoutReturn $this$transaction) {
        int i;
        Intrinsics.checkNotNullParameter($this$transaction, "$this$transaction");
        if ($currentVersion != 4 || DatabaseMigrationManifest.tableColumns$default$7a9199de(DatabaseMigrationManifest.INSTANCE, (SqlDriver) $driver, "EpisodeEntity", null, 4).contains("updated_at")) {
            i = $currentVersion;
        } else {
            DatabaseMigrationManifest databaseMigrationManifest = DatabaseMigrationManifest.INSTANCE;
            if (DatabaseMigrationManifest.tableExists((SqlDriver) $driver, "main", "NotificationEntry")) {
                i = $currentVersion;
            } else {
                i = 3;
            }
        }
        int schemaVersion = i;
        KawaiiDatabase.Companion companion = KawaiiDatabase.INSTANCE;
        KawaiiDatabase.Companion.getSchema().migrate((SqlDriver) $driver, schemaVersion, 5L, new AfterVersion[0]);
        SqlDriver.DefaultImpls.execute$default((SqlDriver) $driver, (Integer) null, "PRAGMA user_version = 5", 0, (Function1) null, 8, (Object) null);
        return Unit.INSTANCE;
    }

    private static final SqlDriver createEmptyDatabase(File dbFile, Logger log) {
        log.getTag();
        BaseLogger this_$iv$iv = (BaseLogger) log;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
            String str = "Creando " + dbFile.getName() + " de cero con schema completo";
        }
        SqlDriver jdbcSqliteDriver = new JdbcSqliteDriver("jdbc:sqlite:" + dbFile.getAbsolutePath(), (Properties) null, 2, (DefaultConstructorMarker) null);
        KawaiiDatabase.Companion companion = KawaiiDatabase.INSTANCE;
        KawaiiDatabase.Companion.getSchema().create(jdbcSqliteDriver);
        SqlDriver.DefaultImpls.execute$default(jdbcSqliteDriver, (Integer) null, "PRAGMA user_version = 5", 0, (Function1) null, 8, (Object) null);
        jdbcSqliteDriver.execute((Integer) null, "INSERT OR REPLACE INTO AppMigrationState(id, source) VALUES (1, ?)", 1, DriverFactory_desktopKt::createEmptyDatabase$lambda$1);
        return jdbcSqliteDriver;
    }

    private static final Unit createEmptyDatabase$lambda$1(SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindString(0, "FRESH_INSTALL");
        return Unit.INSTANCE;
    }

    private static final boolean installPrepopulatedDatabase(File dbFile, Logger log) throws InterruptedException, IOException {
        File stagingFile = new File(dbFile.getParentFile(), UPGRADE_DATABASE_STAGING_NAME);
        deleteIfExistsWithRetry(stagingFile);
        if (!copyPackagedDatabaseTo(stagingFile)) {
            return false;
        }
        validateDatabase(stagingFile, 5);
        replaceFileAtomically(stagingFile, dbFile);
        validateDatabase(dbFile, 5);
        log.getTag();
        BaseLogger this_$iv$iv = (BaseLogger) log;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
            String str = "✅ DB prepoblada copiada: " + dbFile.length() + " bytes";
            return true;
        }
        return true;
    }

    private static final void replaceAndRestoreKmpUserData(File dbFile, Logger log) throws Exception {
        File dbDir = dbFile.getParentFile();
        if (dbDir == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        File backupFile = new File(dbDir, UPGRADE_BACKUP_NAME);
        File backupStagingFile = new File(dbDir, UPGRADE_BACKUP_STAGING_NAME);
        File databaseStagingFile = new File(dbDir, UPGRADE_DATABASE_STAGING_NAME);
        checkpointDesktopDatabaseForCopy(dbFile);
        try {
            log.getTag();
            BaseLogger this_$iv$iv = (BaseLogger) log;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                String str = "Creando backup validado de datos KMP en " + backupFile.getAbsolutePath();
            }
            deleteIfExistsWithRetry(backupStagingFile);
            copyFileDurably(dbFile, backupStagingFile);
            validateDatabase(backupStagingFile, null);
            replaceFileAtomically(backupStagingFile, backupFile);
            validateDatabase(backupFile, null);
            log.getTag();
            BaseLogger this_$iv$iv2 = (BaseLogger) log;
            this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Info);
            deleteIfExistsWithRetry(databaseStagingFile);
            if (!copyPackagedDatabaseTo(databaseStagingFile)) {
                throw new IllegalStateException("No se encontró DB prepoblada en resources: databases/kawaii.db".toString());
            }
            validateDatabase(databaseStagingFile, 5);
            deleteDatabaseSidecars(dbFile);
            replaceFileAtomically(databaseStagingFile, dbFile);
            validateDatabase(dbFile, 5);
            log.getTag();
            BaseLogger this_$iv$iv3 = (BaseLogger) log;
            this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Info);
            restoreKmpUserDataTransaction(dbFile, backupFile, log);
            validateUpgradedDatabase(dbFile);
            deleteIfExistsWithRetry(backupFile);
            log.getTag();
            BaseLogger this_$iv$iv4 = (BaseLogger) log;
            this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Info);
        } catch (Exception e) {
            log.getTag();
            BaseLogger this_$iv$iv5 = (BaseLogger) log;
            if (this_$iv$iv5.getConfig().getMinSeverity().compareTo(Severity.Error) <= 0) {
                String str2 = "❌ Error durante upgrade KMP en PC: " + e.getMessage();
            }
            deleteIfExistsWithRetry(databaseStagingFile);
            deleteIfExistsWithRetry(backupStagingFile);
            if (backupFile.exists()) {
                restoreOriginalBackup(dbFile, backupFile, log);
            }
            throw e;
        }
    }

    private static void checkpointDesktopDatabaseForCopy(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        SqlDriver sqlDriver = (Closeable) new JdbcSqliteDriver("jdbc:sqlite:" + file.getAbsolutePath(), (Properties) null, 2, (DefaultConstructorMarker) null);
        try {
            if (!((Boolean) SqlDriver.DefaultImpls.executeQuery$default((JdbcSqliteDriver) sqlDriver, (Integer) null, "PRAGMA wal_checkpoint(FULL)", DriverFactory_desktopKt::checkpointDesktopDatabaseForCopy$lambda$0$0, 0, (Function1) null, 16, (Object) null).getValue()).booleanValue()) {
                throw new IllegalStateException("No se pudo completar el checkpoint de SQLite antes del respaldo".toString());
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(sqlDriver, (Throwable) null);
        } catch (Throwable th) {
            CloseableKt.closeFinally(sqlDriver, (Throwable) null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0049  */
    private static final QueryResult checkpointDesktopDatabaseForCopy$lambda$0$0(SqlCursor cursor) {
        boolean z;
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        if (((Boolean) cursor.next().getValue()).booleanValue()) {
            Long l = cursor.getLong(0);
            if (l != null && l.longValue() == 0 && Intrinsics.areEqual(cursor.getLong(1), cursor.getLong(2))) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        return QueryResult.Value.box-impl(QueryResult.Value.constructor-impl(Boolean.valueOf(z)));
    }

    private static final void restoreKmpUserDataTransaction(File dbFile, File backupFile, Logger log) {
        SqlDriver jdbcSqliteDriver = new JdbcSqliteDriver("jdbc:sqlite:" + dbFile.getAbsolutePath(), (Properties) null, 2, (DefaultConstructorMarker) null);
        String absolutePath = backupFile.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        String escapedBackupPath = StringsKt.replace$default(StringsKt.replace$default(absolutePath, "\\", "/", false, 4, (Object) null), "'", "''", false, 4, (Object) null);
        try {
            DatabaseFactoryKt.createKawaiiDatabase(jdbcSqliteDriver).transaction(true, (v3) -> {
                return restoreKmpUserDataTransaction$lambda$0(r2, r3, r4, v3);
            });
        } finally {
            jdbcSqliteDriver.close();
        }
    }

    private static final Unit restoreKmpUserDataTransaction$lambda$0(JdbcSqliteDriver $driver, String $escapedBackupPath, Logger $log, TransactionWithoutReturn $this$transaction) {
        Intrinsics.checkNotNullParameter($this$transaction, "$this$transaction");
        SqlDriver.DefaultImpls.execute$default((SqlDriver) $driver, (Integer) null, "ATTACH DATABASE '" + $escapedBackupPath + "' AS bk", 0, (Function1) null, 8, (Object) null);
        DatabaseMigrationManifest databaseMigrationManifest = DatabaseMigrationManifest.INSTANCE;
        for (MigrationTableSpec spec : DatabaseMigrationManifest.getCopiedUserTables()) {
            DatabaseMigrationManifest databaseMigrationManifest2 = DatabaseMigrationManifest.INSTANCE;
            boolean zTableExists = DatabaseMigrationManifest.tableExists((SqlDriver) $driver, "bk", spec.getName());
            if (!zTableExists && spec.getCopyPolicy() == MigrationCopyPolicy.IF_PRESENT) {
                $log.getTag();
                BaseLogger this_$iv$iv = (BaseLogger) $log;
                if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                    String str = spec.getName() + " no existe en el schema anterior; comienza vacía";
                }
            } else {
                if (!zTableExists) {
                    throw new IllegalStateException(("La DB KMP anterior no contiene la tabla requerida " + spec.getName()).toString());
                }
                DatabaseMigrationManifest databaseMigrationManifest3 = DatabaseMigrationManifest.INSTANCE;
                SqlDriver.DefaultImpls.execute$default((SqlDriver) $driver, (Integer) null, spec.copySqlForSourceColumns(DatabaseMigrationManifest.tableColumns((SqlDriver) $driver, spec.getName(), "bk")), 0, (Function1) null, 8, (Object) null);
                SqlDriver sqlDriver = (SqlDriver) $driver;
                if (spec.getRestoredRowsPolicy() == RestoredRowsPolicy.SOURCE_ROWS_MUST_EXIST) {
                    long jLongValue = ((Number) SqlDriver.DefaultImpls.executeQuery$default(sqlDriver, (Integer) null, spec.getMissingRestoredRowsSql(), DriverFactory_desktopKt::verifyRestoredRows$lambda$0, 0, (Function1) null, 16, (Object) null).getValue()).longValue();
                    if (!(jLongValue == 0)) {
                        throw new IllegalStateException(("Restauración incompleta de " + spec.getName() + ": faltan " + jLongValue + " filas del backup").toString());
                    }
                } else {
                    continue;
                }
            }
        }
        $driver.execute((Integer) null, "INSERT OR REPLACE INTO AppMigrationState(id, source) VALUES (1, ?)", 1, DriverFactory_desktopKt::restoreKmpUserDataTransaction$lambda$0$2);
        return Unit.INSTANCE;
    }

    private static final Unit restoreKmpUserDataTransaction$lambda$0$2(SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindString(0, "KMP_SCHEMA_UPGRADE");
        return Unit.INSTANCE;
    }

    private static final void verifyRestoredRows(SqlDriver driver, MigrationTableSpec spec) {
        if (spec.getRestoredRowsPolicy() != RestoredRowsPolicy.SOURCE_ROWS_MUST_EXIST) {
            return;
        }
        long missingRows = ((Number) SqlDriver.DefaultImpls.executeQuery$default(driver, (Integer) null, spec.getMissingRestoredRowsSql(), DriverFactory_desktopKt::verifyRestoredRows$lambda$0, 0, (Function1) null, 16, (Object) null).getValue()).longValue();
        if (!(missingRows == 0)) {
            throw new IllegalStateException(("Restauración incompleta de " + spec.getName() + ": faltan " + missingRows + " filas del backup").toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002c  */
    private static final QueryResult verifyRestoredRows$lambda$0(SqlCursor cursor) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        if (((Boolean) cursor.next().getValue()).booleanValue()) {
            Long l = cursor.getLong(0);
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
        } else {
            jLongValue = 0;
        }
        return QueryResult.Value.box-impl(QueryResult.Value.constructor-impl(Long.valueOf(jLongValue)));
    }

    private static final void validateUpgradedDatabase(File dbFile) {
        validateDatabase(dbFile, 5);
        if (!Intrinsics.areEqual(readMigrationSource(dbFile), "KMP_SCHEMA_UPGRADE")) {
            throw new IllegalStateException("La DB actualizada no quedó marcada como KMP_SCHEMA_UPGRADE".toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void validateDatabase(File dbFile, Integer expectedVersion) {
        if (!(dbFile.exists() && dbFile.length() > 0)) {
            throw new IllegalStateException(("Archivo SQLite inexistente o vacío: " + dbFile.getAbsolutePath()).toString());
        }
        SqlDriver jdbcSqliteDriver = new JdbcSqliteDriver("jdbc:sqlite:" + dbFile.getAbsolutePath(), (Properties) null, 2, (DefaultConstructorMarker) null);
        try {
            String quickCheck = (String) SqlDriver.DefaultImpls.executeQuery$default(jdbcSqliteDriver, (Integer) null, "PRAGMA quick_check", DriverFactory_desktopKt::validateDatabase$lambda$1, 0, (Function1) null, 16, (Object) null).getValue();
            if (!Intrinsics.areEqual(quickCheck, "ok")) {
                throw new IllegalStateException(("PRAGMA quick_check falló para " + dbFile.getName() + ": " + quickCheck).toString());
            }
            if (expectedVersion != null) {
                int version = readUserVersion(jdbcSqliteDriver);
                if (!(version == expectedVersion.intValue())) {
                    throw new IllegalStateException(("La DB " + dbFile.getName() + " tiene versión " + version + "; se esperaba " + expectedVersion).toString());
                }
            }
            jdbcSqliteDriver.close();
        } catch (Throwable th) {
            jdbcSqliteDriver.close();
            throw th;
        }
    }

    private static final QueryResult validateDatabase$lambda$1(SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        return QueryResult.Value.box-impl(QueryResult.Value.constructor-impl(((Boolean) cursor.next().getValue()).booleanValue() ? cursor.getString(0) : null));
    }

    private static final int readDatabaseVersion(File dbFile) {
        SqlDriver jdbcSqliteDriver = new JdbcSqliteDriver("jdbc:sqlite:" + dbFile.getAbsolutePath(), (Properties) null, 2, (DefaultConstructorMarker) null);
        try {
            return readUserVersion(jdbcSqliteDriver);
        } finally {
            jdbcSqliteDriver.close();
        }
    }

    private static final int readUserVersion(SqlDriver driver) {
        return ((Number) SqlDriver.DefaultImpls.executeQuery$default(driver, (Integer) null, "PRAGMA user_version", DriverFactory_desktopKt::readUserVersion$lambda$0, 0, (Function1) null, 16, (Object) null).getValue()).intValue();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002d  */
    private static final QueryResult readUserVersion$lambda$0(SqlCursor cursor) {
        int iLongValue;
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        if (((Boolean) cursor.next().getValue()).booleanValue()) {
            Long l = cursor.getLong(0);
            if (l != null) {
                iLongValue = (int) l.longValue();
            } else {
                iLongValue = 0;
            }
        } else {
            iLongValue = 0;
        }
        return QueryResult.Value.box-impl(QueryResult.Value.constructor-impl(Integer.valueOf(iLongValue)));
    }

    private static final String readMigrationSource(File dbFile) {
        String str;
        SqlDriver jdbcSqliteDriver = new JdbcSqliteDriver("jdbc:sqlite:" + dbFile.getAbsolutePath(), (Properties) null, 2, (DefaultConstructorMarker) null);
        try {
            str = (String) SqlDriver.DefaultImpls.executeQuery$default(jdbcSqliteDriver, (Integer) null, "SELECT source FROM AppMigrationState WHERE id = 1", DriverFactory_desktopKt::readMigrationSource$lambda$0, 0, (Function1) null, 16, (Object) null).getValue();
        } catch (Exception unused) {
            str = null;
        } finally {
            jdbcSqliteDriver.close();
        }
        return str;
    }

    private static final QueryResult readMigrationSource$lambda$0(SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        return QueryResult.Value.box-impl(QueryResult.Value.constructor-impl(((Boolean) cursor.next().getValue()).booleanValue() ? cursor.getString(0) : null));
    }

    private static final boolean copyPackagedDatabaseTo(File destination) {
        InputStream resourceAsStream;
        InputStream resourceAsStream2;
        ClassLoader classLoader = DriverFactory.class.getClassLoader();
        if (classLoader == null || (resourceAsStream2 = classLoader.getResourceAsStream("databases/kawaii.db")) == null) {
            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
            resourceAsStream = contextClassLoader != null ? contextClassLoader.getResourceAsStream("databases/kawaii.db") : null;
            if (resourceAsStream == null) {
                return false;
            }
        } else {
            resourceAsStream = resourceAsStream2;
        }
        InputStream inputStream = resourceAsStream;
        try {
            InputStream input = inputStream;
            FileOutputStream fileOutputStream = new FileOutputStream(destination);
            try {
                FileOutputStream output = fileOutputStream;
                ByteStreamsKt.copyTo$default(input, output, 0, 2, (Object) null);
                output.getFD().sync();
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(inputStream, (Throwable) null);
                return true;
            } catch (Throwable th) {
                CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
                throw th;
            }
        } catch (Throwable th2) {
            CloseableKt.closeFinally(inputStream, (Throwable) null);
            throw th2;
        }
    }

    private static final void copyFileDurably(File source, File destination) {
        FileInputStream fileInputStream = new FileInputStream(source);
        try {
            FileInputStream input = fileInputStream;
            FileOutputStream fileOutputStream = new FileOutputStream(destination);
            try {
                FileOutputStream output = fileOutputStream;
                ByteStreamsKt.copyTo$default(input, output, 0, 2, (Object) null);
                output.getFD().sync();
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(fileInputStream, (Throwable) null);
            } catch (Throwable th) {
                CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
                throw th;
            }
        } catch (Throwable th2) {
            CloseableKt.closeFinally(fileInputStream, (Throwable) null);
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.nio.file.Path] */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.nio.file.Path] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v3 */
    public static final void replaceFileAtomically(File source, File destination) throws InterruptedException, IOException {
        String description$iv = "reemplazar " + destination.getName();
        ?? r9 = 0;
        for (int i = 0; i < 5; i++) {
            ?? Move = i;
            try {
                try {
                    Move = Files.move(source.toPath(), destination.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                    return;
                } catch (AtomicMoveNotSupportedException unused) {
                    Move = Files.move(source.toPath(), destination.toPath(), StandardCopyOption.REPLACE_EXISTING);
                    return;
                }
            } catch (IOException e) {
                r9 = Move;
                if (Move < 4) {
                    Thread.sleep(FILE_OPERATION_RETRY_MS * ((long) (Move + 1)));
                }
            }
        }
        throw new IOException("No se pudo " + description$iv + " después de 5 intentos", (Throwable) r9);
    }

    private static final void deleteDatabaseSidecars(File dbFile) throws InterruptedException, IOException {
        deleteIfExistsWithRetry(new File(dbFile.getAbsolutePath() + "-wal"));
        deleteIfExistsWithRetry(new File(dbFile.getAbsolutePath() + "-shm"));
        deleteIfExistsWithRetry(new File(dbFile.getAbsolutePath() + "-journal"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v3 */
    public static final void deleteIfExistsWithRetry(File file) throws InterruptedException, IOException {
        if (file.exists()) {
            String str = "eliminar " + file.getName();
            ?? r7 = 0;
            for (int i = 0; i < 5; i++) {
                ?? DeleteIfExists = i;
                try {
                    DeleteIfExists = Files.deleteIfExists(file.toPath());
                    return;
                } catch (IOException e) {
                    r7 = DeleteIfExists;
                    if (DeleteIfExists < 4) {
                        Thread.sleep(FILE_OPERATION_RETRY_MS * ((long) ((DeleteIfExists == true ? 1 : 0) + 1)));
                    }
                }
            }
            throw new IOException("No se pudo " + str + " después de 5 intentos", (Throwable) r7);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v3 */
    private static final <T> T retryFileOperation(String str, Function0<? extends T> function0) throws InterruptedException, IOException {
        ?? r7 = 0;
        int i = 0;
        while (i < 5) {
            ?? r0 = (T) (i == true ? 1 : 0);
            try {
                r0 = (T) function0.invoke();
                return r0;
            } catch (IOException e) {
                r7 = r0;
                if (r0 < 4) {
                    Thread.sleep(FILE_OPERATION_RETRY_MS * ((long) (r0 + 1)));
                }
                i++;
            }
        }
        throw new IOException("No se pudo " + str + " después de 5 intentos", (Throwable) r7);
    }

    private static final Unit createPrepopulatedDatabase$lambda$0(JdbcSqliteDriver $driver, String $escapedSourcePath, CatalogProtection $androidCatalogProtection, TransactionWithoutReturn $this$transaction) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter($this$transaction, "$this$transaction");
        SqlDriver.DefaultImpls.execute$default((SqlDriver) $driver, (Integer) null, "ATTACH DATABASE '" + $escapedSourcePath + "' AS source", 0, (Function1) null, 8, (Object) null);
        for (String table : CollectionsKt.listOf(new String[]{"AnimeEntity", "EpisodeEntity", "PlayerEntity", "ServerEntity"})) {
            DatabaseMigrationManifest databaseMigrationManifest = DatabaseMigrationManifest.INSTANCE;
            if (!DatabaseMigrationManifest.tableExists((SqlDriver) $driver, "source", table)) {
                throw new IllegalStateException(("La DB generada no contiene la tabla requerida " + table).toString());
            }
            SqlDriver.DefaultImpls.execute$default((SqlDriver) $driver, (Integer) null, "INSERT INTO main." + table + " SELECT * FROM source." + table, 0, (Function1) null, 8, (Object) null);
        }
        SqlDriver.DefaultImpls.execute$default((SqlDriver) $driver, (Integer) null, "PRAGMA user_version = 5", 0, (Function1) null, 8, (Object) null);
        $driver.execute((Integer) null, "INSERT OR REPLACE INTO AppMigrationState(id, source) VALUES (1, ?)", 1, DriverFactory_desktopKt::createPrepopulatedDatabase$lambda$0$1);
        if ($androidCatalogProtection != null) {
            SqlDriver sqlDriver = (SqlDriver) $driver;
            Intrinsics.checkNotNullParameter(sqlDriver, "driver");
            Intrinsics.checkNotNullParameter($androidCatalogProtection, "protection");
            if (!catalogContentKeyIdPattern.matches($androidCatalogProtection.getKeyId())) {
                throw new IllegalArgumentException("keyId de catálogo inválido".toString());
            }
            if (!($androidCatalogProtection.getKey().length == 32)) {
                throw new IllegalArgumentException("La clave de catálogo debe tener 32 bytes".toString());
            }
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            for (ProtectedCatalogValue protectedCatalogValue : readCatalogValues(sqlDriver, "PlayerEntity", "link")) {
                if (!((StringsKt.startsWith$default(protectedCatalogValue.getValue(), "kce1.", false, 2, (Object) null) || StringsKt.startsWith$default(protectedCatalogValue.getValue(), "kp2:", false, 2, (Object) null)) ? false : true)) {
                    throw new IllegalStateException(("PlayerEntity " + protectedCatalogValue.getId() + " ya estaba protegido; se evitó transformarlo dos veces").toString());
                }
                String strEncode$default$f079792 = CompactCatalogLink.encode$default$f079792(CompactCatalogLink.INSTANCE, StringsKt.reversed(protectedCatalogValue.getValue()).toString(), $androidCatalogProtection.getKey(), null, 4);
                sqlDriver.execute((Integer) null, "UPDATE PlayerEntity SET link = ? WHERE id = ?", 2, (v2) -> {
                    return protectCatalog$lambda$2$1(r4, r5, v2);
                });
            }
            for (ProtectedCatalogValue protectedCatalogValue2 : readCatalogValues(sqlDriver, "ServerEntity", "embed")) {
                if (!((StringsKt.startsWith$default(protectedCatalogValue2.getValue(), "kce1.", false, 2, (Object) null) || StringsKt.startsWith$default(protectedCatalogValue2.getValue(), "kp2:", false, 2, (Object) null)) ? false : true)) {
                    throw new IllegalStateException(("ServerEntity " + protectedCatalogValue2.getId() + " ya estaba cifrado; se evitó cifrarlo dos veces").toString());
                }
                long id = protectedCatalogValue2.getId();
                String value = protectedCatalogValue2.getValue();
                Intrinsics.checkNotNull(cipher);
                byte[] bArr = new byte[12];
                catalogSecureRandom.nextBytes(bArr);
                cipher.init(1, new SecretKeySpec($androidCatalogProtection.getKey(), "AES"), new GCMParameterSpec(CATALOG_GCM_TAG_BITS, bArr));
                cipher.updateAAD(StringsKt.encodeToByteArray("server" + ":" + id + ":" + "server" + ":v1"));
                byte[] bArrDoFinal = cipher.doFinal(StringsKt.encodeToByteArray(value));
                Base64.Encoder encoderWithoutPadding = Base64.getUrlEncoder().withoutPadding();
                String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOf(new String[]{CATALOG_ENVELOPE_VERSION, $androidCatalogProtection.getKeyId(), "server", String.valueOf(id), "embed", encoderWithoutPadding.encodeToString(bArr), encoderWithoutPadding.encodeToString(bArrDoFinal)}), ".", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                sqlDriver.execute((Integer) null, "UPDATE ServerEntity SET embed = ? WHERE id = ?", 2, (v2) -> {
                    return protectCatalog$lambda$3$1(r4, r5, v2);
                });
            }
        }
        return Unit.INSTANCE;
    }

    private static final void restoreInterruptedUpgradeIfNeeded(File dbFile, Logger log) throws InterruptedException, IOException {
        Object obj;
        Object obj2;
        File dbDir = dbFile.getParentFile();
        if (dbDir == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        File backupFile = new File(dbDir, UPGRADE_BACKUP_NAME);
        File databaseStagingFile = new File(dbDir, UPGRADE_DATABASE_STAGING_NAME);
        File backupStagingFile = new File(dbDir, UPGRADE_BACKUP_STAGING_NAME);
        File recoveryStagingFile = new File(dbDir, UPGRADE_RECOVERY_STAGING_NAME);
        deleteIfExistsWithRetry(backupStagingFile);
        deleteIfExistsWithRetry(recoveryStagingFile);
        if (!backupFile.exists()) {
            deleteIfExistsWithRetry(databaseStagingFile);
            return;
        }
        validateDatabase(backupFile, null);
        if (!dbFile.exists()) {
            restoreOriginalBackup(dbFile, backupFile, log);
            deleteIfExistsWithRetry(databaseStagingFile);
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(Integer.valueOf(readDatabaseVersion(dbFile)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Integer currentVersion = (Integer) (Result.isFailure-impl(obj) ? null : obj);
        try {
            Result.Companion companion3 = Result.Companion;
            validateDatabase(dbFile, null);
            obj2 = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        if (!Result.isSuccess-impl(obj2) || currentVersion == null) {
            log.getTag();
            BaseLogger this_$iv$iv = (BaseLogger) log;
            this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn);
            restoreOriginalBackup(dbFile, backupFile, log);
        } else if (currentVersion.intValue() == 4 && readDatabaseVersion(backupFile) < currentVersion.intValue() && !Intrinsics.areEqual(readMigrationSource(dbFile), "KMP_SCHEMA_UPGRADE")) {
            restoreKmpUserDataTransaction(dbFile, backupFile, log);
            deleteIfExistsWithRetry(backupFile);
        } else if (currentVersion.intValue() < 5) {
            deleteIfExistsWithRetry(backupFile);
            log.getTag();
            BaseLogger this_$iv$iv2 = (BaseLogger) log;
            this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Warn);
        } else if (currentVersion.intValue() == 5 && !Intrinsics.areEqual(readMigrationSource(dbFile), "KMP_SCHEMA_UPGRADE")) {
            log.getTag();
            BaseLogger this_$iv$iv3 = (BaseLogger) log;
            this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Warn);
            restoreKmpUserDataTransaction(dbFile, backupFile, log);
            validateUpgradedDatabase(dbFile);
            deleteIfExistsWithRetry(backupFile);
        } else {
            if (currentVersion.intValue() != 5) {
                throw new IllegalStateException(("DB v" + currentVersion + " no compatible con esta app (máximo v5); se conservó el backup " + backupFile.getAbsolutePath()).toString());
            }
            validateUpgradedDatabase(dbFile);
            deleteIfExistsWithRetry(backupFile);
            log.getTag();
            BaseLogger this_$iv$iv4 = (BaseLogger) log;
            this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Warn);
        }
        deleteIfExistsWithRetry(databaseStagingFile);
    }

    private static final void restoreOriginalBackup(File dbFile, File backupFile, Logger log) throws InterruptedException, IOException {
        File recoveryFile = new File(dbFile.getParentFile(), UPGRADE_RECOVERY_STAGING_NAME);
        deleteIfExistsWithRetry(recoveryFile);
        copyFileDurably(backupFile, recoveryFile);
        validateDatabase(recoveryFile, null);
        deleteDatabaseSidecars(dbFile);
        replaceFileAtomically(recoveryFile, dbFile);
        validateDatabase(dbFile, null);
        deleteIfExistsWithRetry(backupFile);
        log.getTag();
        BaseLogger this_$iv$iv = (BaseLogger) log;
        this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn);
    }

    private static /* synthetic */ File access$debugDatabaseFile() {
        File absoluteFile = new File("kawaii_prepopulated.db").getAbsoluteFile();
        Intrinsics.checkNotNullExpressionValue(absoluteFile, "getAbsoluteFile(...)");
        return absoluteFile;
    }

    private static /* synthetic */ void access$writeCatalogBaselineConfig(File source, File destination) throws Exception {
        CatalogSyncBaseline catalogSyncBaseline = readCatalogSyncBaseline(source);
        Regex regex = new Regex("^\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}(?:\\.\\d{1,6})?$");
        if (!regex.matches(catalogSyncBaseline.getAnimeUpdatedAt())) {
            throw new IllegalStateException("Cursor de anime inválido".toString());
        }
        if (!regex.matches(catalogSyncBaseline.getPlayerUpdatedAt())) {
            throw new IllegalStateException("Cursor de player inválido".toString());
        }
        if (!regex.matches(catalogSyncBaseline.getEpisodeUpdatedAt())) {
            throw new IllegalStateException("Cursor de episodio inválido".toString());
        }
        long episodeId = catalogSyncBaseline.getEpisodeId();
        String episodeUpdatedAt = catalogSyncBaseline.getEpisodeUpdatedAt();
        long episodeUpdatedId = catalogSyncBaseline.getEpisodeUpdatedId();
        String animeUpdatedAt = catalogSyncBaseline.getAnimeUpdatedAt();
        long animeId = catalogSyncBaseline.getAnimeId();
        catalogSyncBaseline.getPlayerUpdatedAt();
        catalogSyncBaseline.getPlayerId();
        String str = StringsKt.trimIndent("\n        <?php\n\n        // Generado por el publicador de la DB prepoblada de Desktop.\n        // /api/sync nunca entrega filas anteriores a estos cursores.\n        return [\n            'episode_id' => " + episodeId + ",\n            'episode_updated_at' => '" + episodeId + "',\n            'episode_updated_id' => " + episodeUpdatedAt + ",\n            'anime_updated_at' => '" + episodeUpdatedId + "',\n            'anime_id' => " + episodeId + ",\n            'player_updated_at' => '" + animeUpdatedAt + "',\n            'player_id' => " + animeId + ",\n        ];\n    ") + "\n";
        File parentFile = destination.getParentFile();
        if (parentFile == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        if (!(parentFile.exists() || parentFile.mkdirs())) {
            throw new IllegalStateException(("No se pudo crear " + parentFile.getAbsolutePath()).toString());
        }
        File file = new File(parentFile, destination.getName() + ".publishing");
        deleteIfExistsWithRetry(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                FileOutputStream fileOutputStream2 = fileOutputStream;
                fileOutputStream2.write(StringsKt.encodeToByteArray(str));
                fileOutputStream2.getFD().sync();
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
                replaceFileAtomically(file, destination);
            } catch (Throwable th) {
                CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
                throw th;
            }
        } catch (Exception e) {
            deleteIfExistsWithRetry(file);
            throw e;
        }
    }
}
