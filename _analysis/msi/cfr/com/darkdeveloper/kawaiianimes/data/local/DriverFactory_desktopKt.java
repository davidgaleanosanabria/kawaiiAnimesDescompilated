/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  app.cash.sqldelight.TransactionWithoutReturn
 *  app.cash.sqldelight.db.AfterVersion
 *  app.cash.sqldelight.db.QueryResult
 *  app.cash.sqldelight.db.QueryResult$Value
 *  app.cash.sqldelight.db.SqlCursor
 *  app.cash.sqldelight.db.SqlDriver
 *  app.cash.sqldelight.db.SqlDriver$DefaultImpls
 *  app.cash.sqldelight.db.SqlPreparedStatement
 *  app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  java.sql.SQLException
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.ArraysKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.io.ByteStreamsKt
 *  kotlin.io.CloseableKt
 *  kotlin.jdk7.AutoCloseableKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.InlineMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.Dispatchers
 */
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
import com.darkdeveloper.kawaiianimes.data.local.CatalogProtection;
import com.darkdeveloper.kawaiianimes.data.local.CatalogSyncBaseline;
import com.darkdeveloper.kawaiianimes.data.local.CompactCatalogLink;
import com.darkdeveloper.kawaiianimes.data.local.DatabaseFactoryKt;
import com.darkdeveloper.kawaiianimes.data.local.DatabaseMigrationManifest;
import com.darkdeveloper.kawaiianimes.data.local.DesktopPublisherSettingsKt;
import com.darkdeveloper.kawaiianimes.data.local.DriverFactory;
import com.darkdeveloper.kawaiianimes.data.local.MigrationCopyPolicy;
import com.darkdeveloper.kawaiianimes.data.local.MigrationTableSpec;
import com.darkdeveloper.kawaiianimes.data.local.ProtectedCatalogValue;
import com.darkdeveloper.kawaiianimes.data.local.RestoredRowsPolicy;
import com.darkdeveloper.kawaiianimes.db.KawaiiDatabase;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.lang.invoke.LambdaMetafactory;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.security.Key;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.Mac;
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
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u0088\u0001\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0011\u001a\b\u0010\u0013\u001a\u00020\u0014H\u0002\u001a*\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u00162\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00190\u0018H\u0080@\u00a2\u0006\u0002\u0010\u001a\u001a\u0018\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u0014H\u0002\u001a\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u0014H\u0002\u001a$\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\n0!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0001H\u0002\u001a\"\u0010%\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u00142\b\u0010&\u001a\u0004\u0018\u00010'H\u0000\u001a\u0018\u0010(\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u00142\u0006\u0010*\u001a\u00020+H\u0000\u001a\b\u0010,\u001a\u00020'H\u0002\u001a\u0010\u0010-\u001a\u00020'2\u0006\u0010\u001c\u001a\u00020'H\u0000\u001a\u0018\u0010.\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020#2\u0006\u0010/\u001a\u00020'H\u0000\u001a&\u00100\u001a\b\u0012\u0004\u0012\u0002010\u00162\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00012\u0006\u00102\u001a\u00020\u0001H\u0002\u001a8\u00103\u001a\u00020\u00012\u0006\u0010/\u001a\u00020'2\u0006\u00104\u001a\u00020\u00012\u0006\u00105\u001a\u00020\n2\u0006\u00106\u001a\u00020\u00012\u0006\u00107\u001a\u00020\u00012\u0006\u00108\u001a\u000209H\u0002\u001a \u0010:\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020#2\u0006\u0010;\u001a\u00020+2\u0006\u0010<\u001a\u00020\u0001H\u0002\u001a\u0010\u0010=\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020#H\u0002\u001a\u0018\u0010>\u001a\u00020\n2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0001H\u0002\u001a\u001a\u0010?\u001a\u00020#2\u0006\u0010)\u001a\u00020\u00142\b\b\u0002\u0010@\u001a\u00020AH\u0000\u001a\u0018\u0010B\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020#2\u0006\u0010@\u001a\u00020AH\u0002\u001a*\u0010C\u001a\u0002HD\"\u0004\b\u0000\u0010D2\u0006\u0010E\u001a\u00020\u00142\f\u0010F\u001a\b\u0012\u0004\u0012\u0002HD0GH\u0082\b\u00a2\u0006\u0002\u0010H\u001a\u0018\u0010I\u001a\u00020#2\u0006\u0010)\u001a\u00020\u00142\u0006\u0010@\u001a\u00020AH\u0002\u001a\u0018\u0010J\u001a\u00020#2\u0006\u0010)\u001a\u00020\u00142\u0006\u0010@\u001a\u00020AH\u0002\u001a\u0018\u0010K\u001a\u00020+2\u0006\u0010)\u001a\u00020\u00142\u0006\u0010@\u001a\u00020AH\u0002\u001a\u0018\u0010L\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u00142\u0006\u0010@\u001a\u00020AH\u0002\u001a\u0018\u0010M\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u00142\u0006\u0010@\u001a\u00020AH\u0002\u001a\u0010\u0010N\u001a\u00020\u00192\u0006\u0010O\u001a\u00020\u0014H\u0000\u001a \u0010P\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u00142\u0006\u0010Q\u001a\u00020\u00142\u0006\u0010@\u001a\u00020AH\u0002\u001a\u0018\u0010R\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020#2\u0006\u0010S\u001a\u00020TH\u0002\u001a\u0010\u0010U\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u0014H\u0002\u001a!\u0010V\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u00142\n\b\u0002\u0010W\u001a\u0004\u0018\u00010\bH\u0002\u00a2\u0006\u0002\u0010X\u001a\u0010\u0010Y\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u0014H\u0002\u001a\u0010\u0010Z\u001a\u00020\b2\u0006\u0010\"\u001a\u00020#H\u0002\u001a\u0012\u0010[\u001a\u0004\u0018\u00010\u00012\u0006\u0010)\u001a\u00020\u0014H\u0002\u001a\u0010\u0010\\\u001a\u00020+2\u0006\u0010\u001d\u001a\u00020\u0014H\u0002\u001a\u0018\u0010]\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u0014H\u0002\u001a\u0018\u0010^\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u0014H\u0002\u001a \u0010_\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u00142\u0006\u0010Q\u001a\u00020\u00142\u0006\u0010@\u001a\u00020AH\u0002\u001a\u0010\u0010`\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u0014H\u0002\u001a\u0010\u0010a\u001a\u00020\u00192\u0006\u0010O\u001a\u00020\u0014H\u0002\u001a*\u0010b\u001a\u0002HD\"\u0004\b\u0000\u0010D2\u0006\u0010c\u001a\u00020\u00012\f\u0010F\u001a\b\u0012\u0004\u0012\u0002HD0GH\u0082\b\u00a2\u0006\u0002\u0010d\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\bX\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\nX\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\bX\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\bX\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\bX\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006e"}, d2={"DB_NAME", "", "UPGRADE_BACKUP_NAME", "UPGRADE_BACKUP_STAGING_NAME", "UPGRADE_DATABASE_STAGING_NAME", "UPGRADE_RECOVERY_STAGING_NAME", "UPGRADE_LOCK_NAME", "FILE_OPERATION_ATTEMPTS", "", "FILE_OPERATION_RETRY_MS", "", "CATALOG_ENVELOPE_VERSION", "CATALOG_CONTENT_KEY_BYTES", "CATALOG_NONCE_BYTES", "CATALOG_GCM_TAG_BITS", "catalogContentKeyIdPattern", "Lkotlin/text/Regex;", "catalogSecureRandom", "Ljava/security/SecureRandom;", "debugDatabaseFile", "Ljava/io/File;", "publishPrepopulatedDatabase", "", "onProgress", "Lkotlin/Function1;", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "writeCatalogBaselineConfig", "source", "destination", "readCatalogSyncBaseline", "Lcom/darkdeveloper/kawaiianimes/data/local/CatalogSyncBaseline;", "latestUpdatedCursor", "Lkotlin/Pair;", "driver", "Lapp/cash/sqldelight/db/SqlDriver;", "table", "createPrepopulatedDatabase", "androidCatalogProtection", "Lcom/darkdeveloper/kawaiianimes/data/local/CatalogProtection;", "validatePrepopulatedDatabase", "dbFile", "expectProtectedCatalog", "", "readCatalogProtectionFromEnvironment", "portableCatalogProtection", "protectCatalog", "protection", "readCatalogValues", "Lcom/darkdeveloper/kawaiianimes/data/local/ProtectedCatalogValue;", "column", "encryptCatalogValue", "type", "id", "field", "plaintext", "cipher", "Ljavax/crypto/Cipher;", "validateCatalogProtection", "expectProtected", "databaseName", "validateEmptyUserTables", "rowCount", "createDesktopDriverAt", "log", "Lco/touchlab/kermit/Logger;", "enableDesktopWal", "withUpgradeLock", "T", "dbDir", "block", "Lkotlin/Function0;", "(Ljava/io/File;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "createDriverLocked", "createEmptyDatabase", "installPrepopulatedDatabase", "restoreInterruptedUpgradeIfNeeded", "replaceAndRestoreKmpUserData", "checkpointDesktopDatabaseForCopy", "file", "restoreKmpUserDataTransaction", "backupFile", "verifyRestoredRows", "spec", "Lcom/darkdeveloper/kawaiianimes/data/local/MigrationTableSpec;", "validateUpgradedDatabase", "validateDatabase", "expectedVersion", "(Ljava/io/File;Ljava/lang/Integer;)V", "readDatabaseVersion", "readUserVersion", "readMigrationSource", "copyPackagedDatabaseTo", "copyFileDurably", "replaceFileAtomically", "restoreOriginalBackup", "deleteDatabaseSidecars", "deleteIfExistsWithRetry", "retryFileOperation", "description", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nDriverFactory.desktop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DriverFactory.desktop.kt\ncom/darkdeveloper/kawaiianimes/data/local/DriverFactory_desktopKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Logger.kt\nco/touchlab/kermit/Logger\n+ 5 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,964:1\n509#1,5:983\n948#1,14:1192\n948#1,14:1218\n1#2:965\n2199#3,2:966\n2199#3,2:968\n2199#3,2:970\n1945#3,3:972\n1945#3,3:975\n3076#3,3:978\n2199#3,2:981\n2199#3,2:1232\n133#4,2:988\n135#4:999\n133#4,2:1000\n135#4:1011\n102#4,2:1012\n104#4:1023\n133#4,2:1024\n135#4:1035\n102#4,2:1036\n104#4:1047\n102#4,2:1048\n104#4:1059\n102#4,2:1060\n104#4:1071\n102#4,2:1072\n104#4:1083\n133#4,2:1084\n135#4:1095\n133#4,2:1096\n135#4:1107\n133#4,2:1108\n135#4:1119\n133#4,2:1120\n135#4:1131\n102#4,2:1132\n104#4:1143\n102#4,2:1144\n104#4:1155\n102#4,2:1156\n104#4:1167\n102#4,2:1168\n104#4:1179\n164#4,2:1180\n166#4:1191\n133#4,2:1206\n135#4:1217\n102#4,2:1234\n104#4:1245\n31#5,9:990\n31#5,9:1002\n31#5,9:1014\n31#5,9:1026\n31#5,9:1038\n31#5,9:1050\n31#5,9:1062\n31#5,9:1074\n31#5,9:1086\n31#5,9:1098\n31#5,9:1110\n31#5,9:1122\n31#5,9:1134\n31#5,9:1146\n31#5,9:1158\n31#5,9:1170\n31#5,9:1182\n31#5,9:1208\n31#5,9:1236\n*S KotlinDebug\n*F\n+ 1 DriverFactory.desktop.kt\ncom/darkdeveloper/kawaiianimes/data/local/DriverFactory_desktopKt\n*L\n475#1:983,5\n904#1:1192,14\n942#1:1218,14\n296#1:966,2\n348#1:968,2\n361#1:970,2\n437#1:972,3\n438#1:975,3\n442#1:978,3\n449#1:981,2\n258#1:1232,2\n496#1:988,2\n496#1:999\n500#1:1000,2\n500#1:1011\n525#1:1012,2\n525#1:1023\n527#1:1024,2\n527#1:1035\n551#1:1036,2\n551#1:1047\n566#1:1048,2\n566#1:1059\n573#1:1060,2\n573#1:1071\n601#1:1072,2\n601#1:1083\n638#1:1084,2\n638#1:1095\n652#1:1096,2\n652#1:1107\n658#1:1108,2\n658#1:1119\n668#1:1120,2\n668#1:1131\n694#1:1132,2\n694#1:1143\n701#1:1144,2\n701#1:1155\n712#1:1156,2\n712#1:1167\n717#1:1168,2\n717#1:1179\n719#1:1180,2\n719#1:1191\n931#1:1206,2\n931#1:1217\n769#1:1234,2\n769#1:1245\n496#1:990,9\n500#1:1002,9\n525#1:1014,9\n527#1:1026,9\n551#1:1038,9\n566#1:1050,9\n573#1:1062,9\n601#1:1074,9\n638#1:1086,9\n652#1:1098,9\n658#1:1110,9\n668#1:1122,9\n694#1:1134,9\n701#1:1146,9\n712#1:1158,9\n717#1:1170,9\n719#1:1182,9\n931#1:1208,9\n769#1:1236,9\n*E\n"})
public final class DriverFactory_desktopKt {
    private static final String DB_NAME = "kawaii.db";
    private static final String UPGRADE_BACKUP_NAME = "kawaii_upgrade_backup.db";
    private static final String UPGRADE_BACKUP_STAGING_NAME = "kawaii_upgrade_backup.db.tmp";
    private static final String UPGRADE_DATABASE_STAGING_NAME = "kawaii_upgrade_new.db";
    private static final String UPGRADE_RECOVERY_STAGING_NAME = "kawaii_upgrade_recovery.db";
    private static final String UPGRADE_LOCK_NAME = "kawaii_upgrade.lock";
    private static final int FILE_OPERATION_ATTEMPTS = 5;
    private static final long FILE_OPERATION_RETRY_MS = 100L;
    private static final String CATALOG_ENVELOPE_VERSION = "kce1";
    private static final int CATALOG_CONTENT_KEY_BYTES = 32;
    private static final int CATALOG_NONCE_BYTES = 12;
    private static final int CATALOG_GCM_TAG_BITS = 128;
    private static final Regex catalogContentKeyIdPattern = new Regex("^[A-Za-z0-9_-]{1,64}$");
    private static final SecureRandom catalogSecureRandom = new SecureRandom();

    private static final File debugDatabaseFile() {
        File file = new File("kawaii_prepopulated.db").getAbsoluteFile();
        Intrinsics.checkNotNullExpressionValue((Object)file, (String)"getAbsoluteFile(...)");
        return file;
    }

    /*
     * WARNING - void declaration
     */
    public static final Object publishPrepopulatedDatabase(Function1<? super String, Unit> onProgress, Continuation<? super List<String>> $completion) {
        void var1_1;
        Function1<? super String, Unit> function1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object>(function1, null){
            private int label;
            private /* synthetic */ Function1<String, Unit> $onProgress;
            {
                void var2_2;
                void var1_1;
                this.$onProgress = var1_1;
                super(2, (Continuation)var2_2);
            }

            public final Object invokeSuspend(Object $result) {
                String string2;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)string2);
                string2 = "La publicaci\u00f3n de la DB solo est\u00e1 disponible en modo debug";
                throw new IllegalStateException(string2.toString());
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
            private Object invoke(CoroutineScope p1, Continuation<? super List<String>> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (Continuation)var1_1);
    }

    private static /* synthetic */ Object publishPrepopulatedDatabase$default$78b20500(Function1 function1, Continuation continuation, int n) {
        if ((n & 1) != 0) {
            function1 = DriverFactory_desktopKt::publishPrepopulatedDatabase$lambda$0;
        }
        return DriverFactory_desktopKt.publishPrepopulatedDatabase((Function1<? super String, Unit>)function1, (Continuation<? super List<String>>)continuation);
    }

    /*
     * WARNING - void declaration
     */
    private static final void writeCatalogBaselineConfig(File source, File destination) {
        Object timestampPattern = new Regex("^\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}(?:\\.\\d{1,6})?$");
        CatalogSyncBaseline baseline = DriverFactory_desktopKt.readCatalogSyncBaseline(source);
        if (!timestampPattern.matches((CharSequence)baseline.getAnimeUpdatedAt())) {
            timestampPattern = "Cursor de anime inv\u00e1lido";
            throw new IllegalStateException(timestampPattern.toString());
        }
        if (!timestampPattern.matches((CharSequence)baseline.getPlayerUpdatedAt())) {
            timestampPattern = "Cursor de player inv\u00e1lido";
            throw new IllegalStateException(timestampPattern.toString());
        }
        if (!timestampPattern.matches((CharSequence)baseline.getEpisodeUpdatedAt())) {
            timestampPattern = "Cursor de episodio inv\u00e1lido";
            throw new IllegalStateException(timestampPattern.toString());
        }
        CatalogSyncBaseline content = StringsKt.trimIndent((String)("\n        <?php\n\n        // Generado por el publicador de la DB prepoblada de Desktop.\n        // /api/sync nunca entrega filas anteriores a estos cursores.\n        return [\n            'episode_id' => " + baseline.getEpisodeId() + ",\n            'episode_updated_at' => '" + baseline.getEpisodeUpdatedAt() + "',\n            'episode_updated_id' => " + baseline.getEpisodeUpdatedId() + ",\n            'anime_updated_at' => '" + baseline.getAnimeUpdatedAt() + "',\n            'anime_id' => " + baseline.getAnimeId() + ",\n            'player_updated_at' => '" + baseline.getPlayerUpdatedAt() + "',\n            'player_id' => " + baseline.getPlayerId() + ",\n        ];\n    ")) + "\n";
        File file = destination.getParentFile();
        if (file == null) {
            String string2 = "Required value was null.";
            throw new IllegalStateException(string2.toString());
        }
        File directory = file;
        if (!(file.exists() || directory.mkdirs())) {
            String string3 = "No se pudo crear " + directory.getAbsolutePath();
            throw new IllegalStateException(string3.toString());
        }
        File staging = new File(directory, destination.getName() + ".publishing");
        DriverFactory_desktopKt.deleteIfExistsWithRetry(staging);
        try {
            void var1_2;
            CatalogSyncBaseline catalogSyncBaseline;
            Closeable closeable = new FileOutputStream(staging);
            Throwable throwable = null;
            try {
                FileOutputStream output = (FileOutputStream)closeable;
                output.write(StringsKt.encodeToByteArray((String)((Object)catalogSyncBaseline)));
                output.getFD().sync();
            }
            catch (Throwable throwable2) {
                try {
                    catalogSyncBaseline = throwable2;
                    throwable = throwable2;
                    throw catalogSyncBaseline;
                }
                catch (Throwable throwable3) {
                    CloseableKt.closeFinally((Closeable)closeable, (Throwable)throwable);
                    throw throwable3;
                }
            }
            CloseableKt.closeFinally((Closeable)closeable, null);
            DriverFactory_desktopKt.replaceFileAtomically(staging, (File)var1_2);
            return;
        }
        catch (Exception error) {
            void var3_7;
            void var2_3;
            DriverFactory_desktopKt.deleteIfExistsWithRetry((File)var2_3);
            throw var3_7;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final CatalogSyncBaseline readCatalogSyncBaseline(File source) {
        CatalogSyncBaseline catalogSyncBaseline;
        File driver = new JdbcSqliteDriver("jdbc:sqlite:" + source.getAbsolutePath(), null, 2, null);
        try {
            void var1_3;
            void var2_1;
            long episodeId = ((Number)SqlDriver.DefaultImpls.executeQuery$default((SqlDriver)((SqlDriver)driver), null, (String)"SELECT COALESCE(MAX(id), 0) FROM EpisodeEntity", DriverFactory_desktopKt::readCatalogSyncBaseline$lambda$0, (int)0, null, (int)16, null).getValue()).longValue();
            Pair<String, Long> anime = DriverFactory_desktopKt.latestUpdatedCursor((SqlDriver)driver, "AnimeEntity");
            Pair<String, Long> player = DriverFactory_desktopKt.latestUpdatedCursor((SqlDriver)driver, "PlayerEntity");
            Pair<String, Long> episode = DriverFactory_desktopKt.latestUpdatedCursor((SqlDriver)driver, "EpisodeEntity");
            catalogSyncBaseline = new CatalogSyncBaseline((long)var2_1, (String)episode.getFirst(), ((Number)episode.getSecond()).longValue(), (String)anime.getFirst(), ((Number)var1_3.getSecond()).longValue(), (String)player.getFirst(), ((Number)player.getSecond()).longValue());
        }
        catch (Throwable throwable) {
            File file;
            file.close();
            throw throwable;
        }
        driver.close();
        return catalogSyncBaseline;
    }

    /*
     * WARNING - void declaration
     */
    private static final Pair<String, Long> latestUpdatedCursor(SqlDriver driver, String table) {
        void var1_1;
        return (Pair)SqlDriver.DefaultImpls.executeQuery$default((SqlDriver)driver, null, (String)("SELECT updated_at, id FROM " + table + " ORDER BY updated_at DESC, id DESC LIMIT 1"), arg_0 -> DriverFactory_desktopKt.latestUpdatedCursor$lambda$0((String)var1_1, arg_0), (int)0, null, (int)16, null).getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static void createPrepopulatedDatabase(File source, File destination, CatalogProtection androidCatalogProtection) {
        Intrinsics.checkNotNullParameter((Object)source, (String)"source");
        Intrinsics.checkNotNullParameter((Object)destination, (String)"destination");
        JdbcSqliteDriver driver = new JdbcSqliteDriver("jdbc:sqlite:" + destination.getAbsolutePath(), null, 2, null);
        String string2 = source.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"getAbsolutePath(...)");
        String escapedSourcePath = StringsKt.replace$default((String)StringsKt.replace$default((String)string2, (String)"\\", (String)"/", (boolean)false, (int)4, null), (String)"'", (String)"''", (boolean)false, (int)4, null);
        try {
            void var2_3;
            String string3;
            KawaiiDatabase.Companion.getSchema().create((SqlDriver)driver);
            DatabaseFactoryKt.createKawaiiDatabase((SqlDriver)driver).transaction(true, arg_0 -> DriverFactory_desktopKt.createPrepopulatedDatabase$lambda$0(driver, string3, (CatalogProtection)var2_3, arg_0));
            SqlDriver.DefaultImpls.execute$default((SqlDriver)((SqlDriver)driver), null, (String)"VACUUM", (int)0, null, (int)8, null);
            DatabaseMigrationManifest.INSTANCE.validateCurrentSchema((SqlDriver)driver);
            DriverFactory_desktopKt.validateEmptyUserTables((SqlDriver)driver);
        }
        catch (Throwable throwable) {
            void var1_2;
            var1_2.close();
            throw throwable;
        }
        driver.close();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private static void validatePrepopulatedDatabase(File dbFile, boolean expectProtectedCatalog) {
        block17: {
            Intrinsics.checkNotNullParameter((Object)dbFile, (String)"dbFile");
            DriverFactory_desktopKt.validateDatabase((File)dbFile, 5);
            driver = new JdbcSqliteDriver("jdbc:sqlite:" + dbFile.getAbsolutePath(), null, 2, null);
            try {
                block18: {
                    DatabaseMigrationManifest.INSTANCE.validateCurrentSchema((SqlDriver)driver);
                    DriverFactory_desktopKt.validateEmptyUserTables((SqlDriver)driver);
                    if (!Intrinsics.areEqual((Object)DriverFactory_desktopKt.readMigrationSource((File)dbFile), (Object)"FRESH_INSTALL")) {
                        dbFile = dbFile.getName() + " no est\u00e1 marcada como FRESH_INSTALL";
                        throw new IllegalStateException(dbFile.toString());
                    }
                    v0 = new String[4];
                    var3_5 = v0;
                    v0[0] = "AnimeEntity";
                    var3_5[1] = "EpisodeEntity";
                    var3_5[2] = "PlayerEntity";
                    var3_5[3] = "ServerEntity";
                    var3_5 = CollectionsKt.listOf((Object[])var3_5);
                    var3_5 = var3_5.iterator();
                    while (var3_5.hasNext()) {
                        var4_7 /* !! */  = var3_5.next();
                        table = (String)var4_7 /* !! */ ;
                        if (DriverFactory_desktopKt.rowCount((SqlDriver)driver, table) > 0L) continue;
                        dbFile = table + " est\u00e1 vac\u00eda en " + dbFile.getName();
                        throw new IllegalStateException(dbFile.toString());
                    }
                    v1 = (SqlDriver)driver;
                    v2 = var0.getName();
                    Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"getName(...)");
                    var3_5 = v2;
                    var0 = v1;
                    var4_7 /* !! */  = DriverFactory_desktopKt.readCatalogValues(v1, "PlayerEntity", "link");
                    var0 = DriverFactory_desktopKt.readCatalogValues((SqlDriver)var0, "ServerEntity", "embed");
                    if (!(((Collection)var4_7 /* !! */ ).isEmpty() == false)) {
                        var0 = (String)var3_5 + " no contiene reproductores";
                        throw new IllegalStateException(var0.toString());
                    }
                    if (var1_1 == false) break block18;
                    var1_2 = (Iterable)var4_7 /* !! */ ;
                    if (!(var1_2 instanceof Collection) || !((Collection)var1_2).isEmpty()) {
                        var1_2 = var1_2.iterator();
                        while (var1_2.hasNext()) {
                            var4_7 /* !! */  = var1_2.next();
                            if (StringsKt.startsWith$default((String)(var4_7 /* !! */  = (ProtectedCatalogValue)var4_7 /* !! */ ).getValue(), (String)"kp2:", (boolean)false, (int)2, null)) continue;
                            v3 = false;
                            break;
                        }
                    } else {
                        v3 = true;
                    }
                    if (!v3) ** GOTO lbl-1000
                    var1_2 = (Iterable)var0;
                    if (!(var1_2 instanceof Collection) || !((Collection)var1_2).isEmpty()) {
                        var1_2 = var1_2.iterator();
                        while (var1_2.hasNext()) {
                            var4_7 /* !! */  = var1_2.next();
                            if (StringsKt.startsWith$default((String)(var4_7 /* !! */  = (ProtectedCatalogValue)var4_7 /* !! */ ).getValue(), (String)"kce1.", (boolean)false, (int)2, null)) continue;
                            v4 = false;
                            break;
                        }
                    } else {
                        v4 = true;
                    }
                    if (v4) {
                        v5 = true;
                    } else lbl-1000:
                    // 2 sources

                    {
                        v5 = false;
                    }
                    if (!v5) {
                        var0 = (String)var3_5 + " no contiene enlaces compactos y embeds cifrados";
                        throw new IllegalStateException(var0.toString());
                    }
                    break block17;
                }
                var1_3 = CollectionsKt.plus((Collection)((Collection)var4_7 /* !! */ ), (Iterable)((Iterable)var0));
                if (!(var1_3 instanceof Collection) || !((Collection)var1_3).isEmpty()) {
                    var1_3 = var1_3.iterator();
                    while (var1_3.hasNext()) {
                        var4_7 /* !! */  = var1_3.next();
                        if (!(StringsKt.startsWith$default((String)(var4_7 /* !! */  = (ProtectedCatalogValue)var4_7 /* !! */ ).getValue(), (String)"kp2:", (boolean)false, (int)2, null) != false || StringsKt.startsWith$default((String)var4_7 /* !! */ .getValue(), (String)"kce1.", (boolean)false, (int)2, null) != false)) continue;
                        v6 = false;
                        break;
                    }
                } else {
                    v6 = true;
                }
                if (v6) break block17;
                var0 = (String)var3_5 + " recibi\u00f3 valores Android aunque no es Android";
                throw new IllegalStateException(var0.toString());
            }
            catch (Throwable var3_6) {
                var2_4.close();
                throw var3_6;
            }
        }
        driver.close();
    }

    /*
     * WARNING - void declaration
     */
    private static final CatalogProtection readCatalogProtectionFromEnvironment() {
        void var1_2;
        void var0;
        DesktopPublisherSettingsKt.desktopPublisherSetting("CATALOG_CONTENT_KEY_ID");
        String keyId = "";
        if (!catalogContentKeyIdPattern.matches((CharSequence)keyId)) {
            String string2 = "KAWAII_CATALOG_CONTENT_KEY_ID debe contener entre 1 y 64 caracteres alfanum\u00e9ricos, '_' o '-'";
            throw new IllegalStateException(string2.toString());
        }
        DesktopPublisherSettingsKt.desktopPublisherSetting("CATALOG_CONTENT_KEY");
        Object encodedKey = "";
        try {
            encodedKey = Base64.getDecoder().decode((String)encodedKey);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw new IllegalStateException("KAWAII_CATALOG_CONTENT_KEY no contiene Base64 v\u00e1lido".toString());
        }
        Object decodedKey = encodedKey;
        if (!(((Object)decodedKey).length == 32)) {
            keyId = "KAWAII_CATALOG_CONTENT_KEY debe decodificar exactamente 32 bytes";
            throw new IllegalStateException(keyId.toString());
        }
        Intrinsics.checkNotNull((Object)decodedKey);
        return new CatalogProtection((String)var0, (byte[])var1_2);
    }

    /*
     * WARNING - void declaration
     */
    private static CatalogProtection portableCatalogProtection(CatalogProtection source) {
        Object object;
        void var1_1;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)source, (String)"source");
        byte[] byArray = MessageDigest.getInstance("SHA-256").digest(StringsKt.encodeToByteArray((String)(source.getKeyId() + ":portable-v2")));
        Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"digest(...)");
        String idHash = ArraysKt.joinToString$default((byte[])byArray, (CharSequence)"", null, null, (int)0, null, DriverFactory_desktopKt::portableCatalogProtection$lambda$0, (int)30, null);
        Mac $this$portableCatalogProtection_u24lambda_u241 = Mac.getInstance("HmacSHA256");
        $this$portableCatalogProtection_u24lambda_u241.init(new SecretKeySpec(source.getKey(), "HmacSHA256"));
        Object key = var2_2.doFinal(StringsKt.encodeToByteArray((String)"kawaii-catalog-portable-v2"));
        String string2 = "c2_" + StringsKt.take((String)var1_1, (int)24);
        Intrinsics.checkNotNull((Object)key);
        return new CatalogProtection(string2, (byte[])object);
    }

    private static void protectCatalog(SqlDriver driver, CatalogProtection protection) {
        Intrinsics.checkNotNullParameter((Object)driver, (String)"driver");
        Intrinsics.checkNotNullParameter((Object)protection, (String)"protection");
        if (!catalogContentKeyIdPattern.matches((CharSequence)protection.getKeyId())) {
            String string2 = "keyId de cat\u00e1logo inv\u00e1lido";
            throw new IllegalArgumentException(string2.toString());
        }
        if (!(protection.getKey().length == 32)) {
            String string3 = "La clave de cat\u00e1logo debe tener 32 bytes";
            throw new IllegalArgumentException(string3.toString());
        }
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        Iterable<ProtectedCatalogValue> iterable = DriverFactory_desktopKt.readCatalogValues(driver, "PlayerEntity", "link");
        iterable = iterable;
        for (Object e : iterable) {
            Object row = (ProtectedCatalogValue)e;
            if (!(!StringsKt.startsWith$default((String)((ProtectedCatalogValue)row).getValue(), (String)"kce1.", (boolean)false, (int)2, null) && !StringsKt.startsWith$default((String)((ProtectedCatalogValue)row).getValue(), (String)"kp2:", (boolean)false, (int)2, null))) {
                String string2 = "PlayerEntity " + ((ProtectedCatalogValue)row).getId() + " ya estaba protegido; se evit\u00f3 transformarlo dos veces";
                throw new IllegalStateException(string2.toString());
            }
            String object2 = ((Object)StringsKt.reversed((CharSequence)((ProtectedCatalogValue)row).getValue())).toString();
            object2 = CompactCatalogLink.encode$default$f079792(CompactCatalogLink.INSTANCE, object2, protection.getKey(), null, 4);
            driver.execute(null, "UPDATE PlayerEntity SET link = ? WHERE id = ?", 2, arg_0 -> DriverFactory_desktopKt.protectCatalog$lambda$2$1(object2, (ProtectedCatalogValue)row, arg_0));
        }
        iterable = DriverFactory_desktopKt.readCatalogValues(driver, "ServerEntity", "embed");
        iterable = iterable;
        for (Object row : iterable) {
            ProtectedCatalogValue row2 = (ProtectedCatalogValue)row;
            if (!(!StringsKt.startsWith$default((String)row2.getValue(), (String)"kce1.", (boolean)false, (int)2, null) && !StringsKt.startsWith$default((String)row2.getValue(), (String)"kp2:", (boolean)false, (int)2, null))) {
                String string4 = "ServerEntity " + row2.getId() + " ya estaba cifrado; se evit\u00f3 cifrarlo dos veces";
                throw new IllegalStateException(string4.toString());
            }
            long l = row2.getId();
            Object[] objectArray = row2.getValue();
            Intrinsics.checkNotNull((Object)cipher);
            Cipher cipher2 = cipher;
            Object[] objectArray2 = objectArray;
            String string5 = "embed";
            long l2 = l;
            String string6 = "server";
            row = protection;
            Object object = new byte[12];
            Object object2 = catalogSecureRandom;
            Object object3 = object;
            ((SecureRandom)object2).nextBytes((byte[])object3);
            byte[] byArray = object;
            object = string6 + ":" + l2 + ":" + string5 + ":v1";
            cipher2.init(1, (Key)new SecretKeySpec(((CatalogProtection)row).getKey(), "AES"), new GCMParameterSpec(128, byArray));
            cipher2.updateAAD(StringsKt.encodeToByteArray((String)object));
            object2 = cipher2.doFinal(StringsKt.encodeToByteArray((String)objectArray2));
            object3 = Base64.getUrlEncoder().withoutPadding();
            Object[] objectArray3 = new String[7];
            objectArray2 = objectArray3;
            objectArray3[0] = CATALOG_ENVELOPE_VERSION;
            objectArray2[1] = ((CatalogProtection)row).getKeyId();
            objectArray2[2] = string6;
            objectArray2[3] = String.valueOf(l2);
            objectArray2[4] = string5;
            objectArray2[5] = ((Base64.Encoder)object3).encodeToString(byArray);
            objectArray2[6] = ((Base64.Encoder)object3).encodeToString((byte[])object2);
            String envelope = CollectionsKt.joinToString$default((Iterable)CollectionsKt.listOf((Object[])objectArray2), (CharSequence)".", null, null, (int)0, null, null, (int)62, null);
            driver.execute(null, "UPDATE ServerEntity SET embed = ? WHERE id = ?", 2, arg_0 -> DriverFactory_desktopKt.protectCatalog$lambda$3$1(envelope, iterable, arg_0));
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final List<ProtectedCatalogValue> readCatalogValues(SqlDriver driver, String table, String column) {
        void var2_2;
        void var1_1;
        return (List)SqlDriver.DefaultImpls.executeQuery$default((SqlDriver)driver, null, (String)("SELECT id, " + column + " FROM " + table + " WHERE " + column + " IS NOT NULL"), arg_0 -> DriverFactory_desktopKt.readCatalogValues$lambda$0((String)var1_1, (String)var2_2, arg_0), (int)0, null, (int)16, null).getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final String encryptCatalogValue(CatalogProtection protection, String type, long id, String field, String plaintext, Cipher cipher) {
        void var2_2;
        void var1_1;
        CatalogProtection catalogProtection;
        byte[] byArray = new byte[12];
        SecureRandom secureRandom = catalogSecureRandom;
        byte[] p0 = byArray;
        secureRandom.nextBytes(p0);
        byte[] nonce = byArray;
        String aad = type + ":" + id + ":" + field + ":v1";
        cipher.init(1, (Key)new SecretKeySpec(protection.getKey(), "AES"), new GCMParameterSpec(128, nonce));
        cipher.updateAAD(StringsKt.encodeToByteArray((String)aad));
        byte[] ciphertextAndTag = cipher.doFinal(StringsKt.encodeToByteArray((String)plaintext));
        Base64.Encoder encoder = Base64.getUrlEncoder().withoutPadding();
        Object[] objectArray = new String[7];
        Object[] objectArray2 = objectArray;
        objectArray[0] = CATALOG_ENVELOPE_VERSION;
        objectArray2[1] = catalogProtection.getKeyId();
        objectArray2[2] = var1_1;
        objectArray2[3] = String.valueOf((long)var2_2);
        objectArray2[4] = field;
        objectArray2[5] = encoder.encodeToString(nonce);
        objectArray2[6] = encoder.encodeToString(ciphertextAndTag);
        return CollectionsKt.joinToString$default((Iterable)CollectionsKt.listOf((Object[])objectArray2), (CharSequence)".", null, null, (int)0, null, null, (int)62, null);
    }

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static final void validateCatalogProtection(SqlDriver driver, boolean expectProtected, String databaseName) {
        void var2_4;
        void var3_5;
        ProtectedCatalogValue it;
        Iterator iterator;
        String string2;
        Object players = DriverFactory_desktopKt.readCatalogValues(driver, "PlayerEntity", "link");
        String servers = DriverFactory_desktopKt.readCatalogValues(driver, "ServerEntity", "embed");
        if (!(!((Collection)players).isEmpty())) {
            servers = databaseName + " no contiene reproductores";
            throw new IllegalStateException(servers.toString());
        }
        if (expectProtected) {
            boolean bl;
            Object $this$all$iv = (Iterable)players;
            if (!($this$all$iv instanceof Collection) || !((Collection)$this$all$iv).isEmpty()) {
                $this$all$iv = $this$all$iv.iterator();
                while ($this$all$iv.hasNext()) {
                    players = $this$all$iv.next();
                    if (StringsKt.startsWith$default((String)((ProtectedCatalogValue)(players = (ProtectedCatalogValue)players)).getValue(), (String)"kp2:", (boolean)false, (int)2, null)) continue;
                    bl = false;
                    break;
                }
            } else {
                bl = true;
            }
            if (bl) {
                $this$all$iv = (Iterable)((Object)servers);
                if ($this$all$iv instanceof Collection) {
                    if (((Collection)$this$all$iv).isEmpty()) return;
                }
                $this$all$iv = $this$all$iv.iterator();
                do {
                    if (!$this$all$iv.hasNext()) return;
                    players = $this$all$iv.next();
                } while (StringsKt.startsWith$default((String)((ProtectedCatalogValue)(players = (ProtectedCatalogValue)players)).getValue(), (String)"kce1.", (boolean)false, (int)2, null));
                boolean bl2 = false;
                if (bl2) {
                    return;
                }
            }
            boolean bl3 = false;
            if (bl3) return;
            servers = databaseName + " no contiene enlaces compactos y embeds cifrados";
            throw new IllegalStateException(servers.toString());
        }
        Iterable $this$none$iv = CollectionsKt.plus((Collection)((Collection)players), (Iterable)((Iterable)((Object)string2)));
        if ($this$none$iv instanceof Collection) {
            if (((Collection)$this$none$iv).isEmpty()) return;
        }
        iterator = iterator.iterator();
        do {
            if (!iterator.hasNext()) return;
        } while (!(StringsKt.startsWith$default((String)(it = (ProtectedCatalogValue)(players = iterator.next())).getValue(), (String)"kp2:", (boolean)false, (int)2, null) || StringsKt.startsWith$default((String)var3_5.getValue(), (String)"kce1.", (boolean)false, (int)2, null)));
        boolean bl = false;
        if (bl) return;
        string2 = (String)var2_4 + " recibi\u00f3 valores Android aunque no es Android";
        throw new IllegalStateException(string2.toString());
    }

    private static final void validateEmptyUserTables(SqlDriver driver) {
        Object object = DatabaseMigrationManifest.INSTANCE.getCopiedUserTables();
        object = object.iterator();
        while (object.hasNext()) {
            Object e = object.next();
            MigrationTableSpec table = (MigrationTableSpec)e;
            if (DriverFactory_desktopKt.rowCount((SqlDriver)driver, table.getName()) == 0L) continue;
            driver = "La DB prepoblada contiene datos locales en " + ((MigrationTableSpec)e).getName();
            throw new IllegalStateException(driver.toString());
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final long rowCount(SqlDriver driver, String table) {
        void var1_1;
        return ((Number)SqlDriver.DefaultImpls.executeQuery$default((SqlDriver)driver, null, (String)("SELECT COUNT(*) FROM " + (String)var1_1), DriverFactory_desktopKt::rowCount$lambda$0, (int)0, null, (int)16, null).getValue()).longValue();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static final SqlDriver createDesktopDriverAt(File dbFile, Logger log) {
        Intrinsics.checkNotNullParameter((Object)dbFile, (String)"dbFile");
        Intrinsics.checkNotNullParameter((Object)log, (String)"log");
        v0 = dbFile.getParentFile();
        if (v0 == null) {
            dbFile = "No se pudo determinar el directorio de la DB Desktop";
            throw new IllegalStateException(dbFile.toString());
        }
        dbDir = v0;
        if (!(v0.exists() != false || dbDir.mkdirs() != false)) {
            dbFile = "No se pudo crear el directorio de la DB: " + dbDir.getAbsolutePath();
            throw new IllegalStateException(dbFile.toString());
        }
        lockFile$iv = new File((File)dbDir$iv, "kawaii_upgrade.lock");
        var2_5 = new RandomAccessFile((File)var2_5, "rw").getChannel();
        var3_6 = null;
        try {
            var4_7 = (FileChannel)var2_5;
            var4_7 = var4_7.lock();
            var5_8 = null;
            try {
                (FileLock)var4_7;
                var9_9 = log;
                var8_10 = dbFile;
                DriverFactory_desktopKt.restoreInterruptedUpgradeIfNeeded((File)var8_10, var9_9);
                if (var8_10.exists()) ** GOTO lbl-1000
                var10_11 /* !! */  = var9_9;
                var10_11 /* !! */ .getTag();
                var6_12 = (BaseLogger)var10_11 /* !! */ ;
                var11_13 = Severity.Info;
                var6_12.getConfig().getMinSeverity().compareTo((Enum)var11_13);
                var7_17 /* !! */  = var9_9;
                var6_12 = var8_10;
                var10_11 /* !! */  = new File(var6_12.getParentFile(), "kawaii_upgrade_new.db");
                DriverFactory_desktopKt.deleteIfExistsWithRetry((File)var10_11 /* !! */ );
                if (!DriverFactory_desktopKt.copyPackagedDatabaseTo((File)var10_11 /* !! */ )) {
                    v1 = false;
                } else {
                    DriverFactory_desktopKt.validateDatabase((File)var10_11 /* !! */ , 5);
                    DriverFactory_desktopKt.replaceFileAtomically((File)var10_11 /* !! */ , (File)var6_12);
                    DriverFactory_desktopKt.validateDatabase((File)var6_12, 5);
                    var7_17 /* !! */ .getTag();
                    var10_11 /* !! */  = (BaseLogger)var7_17 /* !! */ ;
                    var7_17 /* !! */  = Severity.Info;
                    if (var10_11 /* !! */ .getConfig().getMinSeverity().compareTo((Enum)var7_17 /* !! */ ) <= 0) {
                        "\u2705 DB prepoblada copiada: " + var6_12.length() + " bytes";
                    }
                    v1 = true;
                }
                if (!v1) {
                    var10_11 /* !! */  = var9_9;
                    var10_11 /* !! */ .getTag();
                    var6_12 = (BaseLogger)var10_11 /* !! */ ;
                    var11_13 = Severity.Warn;
                    var6_12.getConfig().getMinSeverity().compareTo((Enum)var11_13);
                    var7_17 /* !! */  = var9_9;
                    var6_12 = var8_10;
                    var10_11 /* !! */  = var7_17 /* !! */ ;
                    var10_11 /* !! */ .getTag();
                    var7_17 /* !! */  = (BaseLogger)var10_11 /* !! */ ;
                    var10_11 /* !! */  = Severity.Info;
                    if (var7_17 /* !! */ .getConfig().getMinSeverity().compareTo((Enum)var10_11 /* !! */ ) <= 0) {
                        "Creando " + var6_12.getName() + " de cero con schema completo";
                    }
                    var10_11 /* !! */  = new JdbcSqliteDriver("jdbc:sqlite:" + var6_12.getAbsolutePath(), null, 2, null);
                    KawaiiDatabase.Companion.getSchema().create((SqlDriver)var10_11 /* !! */ );
                    SqlDriver.DefaultImpls.execute$default((SqlDriver)((SqlDriver)var10_11 /* !! */ ), null, (String)"PRAGMA user_version = 5", (int)0, null, (int)8, null);
                    var10_11 /* !! */ .execute(null, "INSERT OR REPLACE INTO AppMigrationState(id, source) VALUES (1, ?)", 1, (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, createEmptyDatabase$lambda$1(app.cash.sqldelight.db.SqlPreparedStatement ), (Lapp/cash/sqldelight/db/SqlPreparedStatement;)Lkotlin/Unit;)());
                    v2 = (SqlDriver)var10_11 /* !! */ ;
                } else if ((var11_14 = DriverFactory_desktopKt.readUserVersion((SqlDriver)(var10_11 /* !! */  = new JdbcSqliteDriver("jdbc:sqlite:" + var8_10.getAbsolutePath(), null, 2, null)))) < 5) {
                    var12_18 = var9_9;
                    var12_18.getTag();
                    var12_18 = (BaseLogger)var12_18;
                    var13_19 = Severity.Info;
                    if (var12_18.getConfig().getMinSeverity().compareTo((Enum)var13_19) <= 0) {
                        "Upgrade detectado en PC (v" + var11_14 + " \u2192 v5) \u2014 reemplazando DB prepoblada y conservando datos KMP del usuario";
                    }
                    var10_11 /* !! */ .close();
                    DriverFactory_desktopKt.replaceAndRestoreKmpUserData((File)var8_10, var9_9);
                    v2 = (SqlDriver)new JdbcSqliteDriver("jdbc:sqlite:" + var8_10.getAbsolutePath(), null, 2, null);
                } else {
                    if (var11_14 > 5) {
                        var10_11 /* !! */ .close();
                        throw new IllegalStateException(("DB v" + var11_14 + " no compatible con esta app (m\u00e1ximo v5)").toString());
                    }
                    var12_18 = var9_9;
                    var12_18.getTag();
                    var12_18 = (BaseLogger)var12_18;
                    var13_19 = Severity.Info;
                    if (var12_18.getConfig().getMinSeverity().compareTo((Enum)var13_19) <= 0) {
                        "DB al d\u00eda, version=" + var11_14;
                    }
                    v2 = (SqlDriver)var10_11 /* !! */ ;
                }
                var6_12 = (Closeable)v2;
                var7_17 /* !! */  = null;
                try {
                    driver = (SqlDriver)var6_12;
                    DatabaseMigrationManifest.INSTANCE.validateCurrentSchema(driver);
                    var9_9 = var1_4;
                    try {
                        var10_11 /* !! */  = (String)SqlDriver.DefaultImpls.executeQuery$default((SqlDriver)driver, null, (String)"PRAGMA journal_mode = WAL", (Function1)(Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, enableDesktopWal$lambda$0(app.cash.sqldelight.db.SqlCursor ), (Lapp/cash/sqldelight/db/SqlCursor;)Lapp/cash/sqldelight/db/QueryResult;)(), (int)0, null, (int)16, null).getValue();
                        if (!StringsKt.equals((String)var10_11 /* !! */ , (String)"wal", (boolean)true)) {
                            var11_15 = var9_9;
                            var11_15.getTag();
                            var11_15 = (BaseLogger)var11_15;
                            var12_18 = Severity.Warn;
                            if (var11_15.getConfig().getMinSeverity().compareTo((Enum)var12_18) <= 0) {
                                "SQLite conserv\u00f3 el modo de diario " + (String)var10_11 /* !! */ ;
                            }
                        }
                    }
                    catch (SQLException v3) {
                        var10_11 /* !! */  = v3;
                        var11_16 = v3.getErrorCode() & 255;
                        if (var11_16 != 5 && var11_16 != 6) {
                            throw var10_11 /* !! */ ;
                        }
                        var12_18 = var9_9;
                        (Throwable)var10_11 /* !! */ ;
                        var12_18.getTag();
                        var12_18 = (BaseLogger)var12_18;
                        var13_19 = Severity.Warn;
                        var12_18.getConfig().getMinSeverity().compareTo((Enum)var13_19);
                    }
                }
                catch (Throwable v4) {
                    try {
                        dbFile = v4;
                        var7_17 /* !! */  = v4;
                        throw dbFile;
                    }
                    catch (Throwable dbFile) {
                        CloseableKt.closeFinally((Closeable)var6_12, (Throwable)var7_17 /* !! */ );
                        throw dbFile;
                    }
                }
                CloseableKt.closeFinally((Closeable)var6_12, null);
                var7_17 /* !! */  = new Properties();
                $this$createDesktopDriverAt_u24lambda_u242_u241 = var7_17 /* !! */ ;
                var7_17 /* !! */ .setProperty("busy_timeout", "5000");
                $this$createDesktopDriverAt_u24lambda_u242_u241.setProperty("synchronous", "FULL");
                properties /* !! */  = var7_17 /* !! */ ;
                var0 = new JdbcSqliteDriver("jdbc:sqlite:" + var0.getAbsolutePath(), (Properties)properties /* !! */ );
            }
            catch (Throwable v5) {
                try {
                    var0 = v5;
                    var5_8 = v5;
                    throw var0;
                }
                catch (Throwable var0_2) {
                    AutoCloseableKt.closeFinally((AutoCloseable)var4_7, (Throwable)var5_8);
                    throw var0_2;
                }
            }
            AutoCloseableKt.closeFinally((AutoCloseable)var4_7, null);
            var4_7 = var0;
        }
        catch (Throwable v6) {
            try {
                var0 = v6;
                var3_6 = v6;
                throw var0;
            }
            catch (Throwable var0_3) {
                CloseableKt.closeFinally((Closeable)var2_5, (Throwable)var3_6);
                throw var0_3;
            }
        }
        CloseableKt.closeFinally((Closeable)var2_5, null);
        return (SqlDriver)var4_7;
    }

    private static /* synthetic */ SqlDriver createDesktopDriverAt$default$694a08bb(File file, Logger logger, int n) {
        if ((n & 2) != 0) {
            logger = Logger.Companion.withTag("DriverFactory");
        }
        return DriverFactory_desktopKt.createDesktopDriverAt(file, logger);
    }

    /*
     * WARNING - void declaration
     */
    private static final void enableDesktopWal(SqlDriver driver, Logger log) {
        try {
            Object mode = (String)SqlDriver.DefaultImpls.executeQuery$default((SqlDriver)driver, null, (String)"PRAGMA journal_mode = WAL", DriverFactory_desktopKt::enableDesktopWal$lambda$0, (int)0, null, (int)16, null).getValue();
            if (!StringsKt.equals((String)mode, (String)"wal", (boolean)true)) {
                void this_$iv$iv;
                Logger $this$iv = log;
                $this$iv.getTag();
                $this$iv = (BaseLogger)$this$iv;
                Severity severity$iv$iv = Severity.Warn;
                if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                    String cfr_ignored_0 = "SQLite conserv\u00f3 el modo de diario " + (String)mode;
                }
                return;
            }
        }
        catch (SQLException sQLException) {
            Object object;
            void var3_5;
            void var1_1;
            void $this$iv;
            void var2_3;
            Object error = sQLException;
            int result2 = sQLException.getErrorCode() & 0xFF;
            if (result2 != 5 && var2_3 != 6) {
                throw error;
            }
            Throwable cfr_ignored_1 = (Throwable)error;
            $this$iv.getTag();
            BaseLogger severity$iv$iv = (BaseLogger)var1_1;
            Object severity$iv$iv2 = Severity.Warn;
            var3_5.getConfig().getMinSeverity().compareTo((Enum)object);
        }
    }

    private static final <T> T withUpgradeLock(File dbDir, Function0<? extends T> block) {
        Object object;
        Object object2;
        File file;
        File lockFile = new File(dbDir, UPGRADE_LOCK_NAME);
        file = new RandomAccessFile(file, "rw").getChannel();
        Throwable throwable = null;
        try {
            object2 = (FileChannel)((Object)file);
            object2 = ((FileChannel)object2).lock();
            Throwable throwable2 = null;
            try {
                FileLock cfr_ignored_0 = (FileLock)object2;
                object = object.invoke();
            }
            catch (Throwable throwable3) {
                try {
                    object = throwable3;
                    throwable2 = throwable3;
                    throw object;
                }
                catch (Throwable throwable4) {
                    InlineMarker.finallyStart((int)1);
                    AutoCloseableKt.closeFinally((AutoCloseable)object2, (Throwable)throwable2);
                    InlineMarker.finallyEnd((int)1);
                    throw throwable4;
                }
            }
            InlineMarker.finallyStart((int)1);
            AutoCloseableKt.closeFinally((AutoCloseable)object2, null);
            InlineMarker.finallyEnd((int)1);
            object2 = object;
        }
        catch (Throwable throwable5) {
            try {
                object = throwable5;
                throwable = throwable5;
                throw object;
            }
            catch (Throwable throwable6) {
                InlineMarker.finallyStart((int)1);
                CloseableKt.closeFinally((Closeable)((Object)file), (Throwable)throwable);
                InlineMarker.finallyEnd((int)1);
                throw throwable6;
            }
        }
        InlineMarker.finallyStart((int)1);
        CloseableKt.closeFinally((Closeable)((Object)file), null);
        InlineMarker.finallyEnd((int)1);
        return (T)object2;
    }

    /*
     * WARNING - void declaration
     */
    private static final SqlDriver createDriverLocked(File dbFile, Logger log) {
        void var2_2;
        void this_$iv$iv;
        void var1_1;
        JdbcSqliteDriver driver;
        int currentVersion;
        DriverFactory_desktopKt.restoreInterruptedUpgradeIfNeeded(dbFile, log);
        if (!dbFile.exists()) {
            void this_$iv$iv2;
            Logger $this$iv = log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Info;
            this_$iv$iv2.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
            if (!DriverFactory_desktopKt.installPrepopulatedDatabase(dbFile, log)) {
                $this$iv = log;
                $this$iv.getTag();
                $this$iv = (BaseLogger)$this$iv;
                severity$iv$iv = Severity.Warn;
                this_$iv$iv2.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                return DriverFactory_desktopKt.createEmptyDatabase(dbFile, log);
            }
        }
        if ((currentVersion = DriverFactory_desktopKt.readUserVersion((SqlDriver)(driver = new JdbcSqliteDriver("jdbc:sqlite:" + dbFile.getAbsolutePath(), null, 2, null)))) < 5) {
            File file;
            void this_$iv$iv3;
            Logger $this$iv = log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Info;
            if (this_$iv$iv3.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                String cfr_ignored_0 = "Upgrade detectado en PC (v" + currentVersion + " \u2192 v5) \u2014 reemplazando DB prepoblada y conservando datos KMP del usuario";
            }
            driver.close();
            DriverFactory_desktopKt.replaceAndRestoreKmpUserData(dbFile, log);
            return (SqlDriver)new JdbcSqliteDriver("jdbc:sqlite:" + file.getAbsolutePath(), null, 2, null);
        }
        if (currentVersion > 5) {
            driver.close();
            throw new IllegalStateException(("DB v" + currentVersion + " no compatible con esta app (m\u00e1ximo v5)").toString());
        }
        BaseLogger $this$iv = var1_1;
        $this$iv.getTag();
        $this$iv = $this$iv;
        Severity severity$iv$iv = Severity.Info;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
            void var3_4;
            String cfr_ignored_1 = "DB al d\u00eda, version=" + (int)var3_4;
        }
        return (SqlDriver)var2_2;
    }

    /*
     * WARNING - void declaration
     */
    private static final SqlDriver createEmptyDatabase(File dbFile, Logger log) {
        void var1_1;
        File file;
        void var2_2;
        void this_$iv$iv;
        Logger $this$iv = log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Info;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)var2_2) <= 0) {
            String cfr_ignored_0 = "Creando " + dbFile.getName() + " de cero con schema completo";
        }
        JdbcSqliteDriver driver = new JdbcSqliteDriver("jdbc:sqlite:" + file.getAbsolutePath(), null, 2, null);
        KawaiiDatabase.Companion.getSchema().create((SqlDriver)driver);
        SqlDriver.DefaultImpls.execute$default((SqlDriver)((SqlDriver)driver), null, (String)"PRAGMA user_version = 5", (int)0, null, (int)8, null);
        driver.execute(null, "INSERT OR REPLACE INTO AppMigrationState(id, source) VALUES (1, ?)", 1, DriverFactory_desktopKt::createEmptyDatabase$lambda$1);
        return (SqlDriver)var1_1;
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean installPrepopulatedDatabase(File dbFile, Logger log) {
        void var2_2;
        void var1_1;
        File stagingFile = new File(dbFile.getParentFile(), UPGRADE_DATABASE_STAGING_NAME);
        DriverFactory_desktopKt.deleteIfExistsWithRetry(stagingFile);
        if (!DriverFactory_desktopKt.copyPackagedDatabaseTo(stagingFile)) {
            return false;
        }
        DriverFactory_desktopKt.validateDatabase(stagingFile, 5);
        DriverFactory_desktopKt.replaceFileAtomically(stagingFile, dbFile);
        DriverFactory_desktopKt.validateDatabase(dbFile, 5);
        Logger $this$iv = log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Info;
        if (var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_2) <= 0) {
            File file;
            String cfr_ignored_0 = "\u2705 DB prepoblada copiada: " + file.length() + " bytes";
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    private static final void restoreInterruptedUpgradeIfNeeded(File dbFile, Logger log) {
        BaseLogger this_$iv$iv;
        Object backupStagingFile62222;
        File file = dbFile.getParentFile();
        if (file == null) {
            String string2 = "Required value was null.";
            throw new IllegalStateException(string2.toString());
        }
        File dbDir = file;
        File backupFile = new File(dbDir, UPGRADE_BACKUP_NAME);
        File databaseStagingFile = new File(dbDir, UPGRADE_DATABASE_STAGING_NAME);
        File backupStagingFile62222 = new File(dbDir, UPGRADE_BACKUP_STAGING_NAME);
        File recoveryStagingFile = new File(dbDir, UPGRADE_RECOVERY_STAGING_NAME);
        DriverFactory_desktopKt.deleteIfExistsWithRetry(backupStagingFile62222);
        DriverFactory_desktopKt.deleteIfExistsWithRetry(recoveryStagingFile);
        if (!backupFile.exists()) {
            DriverFactory_desktopKt.deleteIfExistsWithRetry(databaseStagingFile);
            return;
        }
        int backupStagingFile62222 = 2;
        Object backupStagingFile62222 = null;
        backupStagingFile62222 = backupFile;
        DriverFactory_desktopKt.validateDatabase((File)backupStagingFile62222, null);
        if (!dbFile.exists()) {
            DriverFactory_desktopKt.restoreOriginalBackup(dbFile, backupFile, log);
            DriverFactory_desktopKt.deleteIfExistsWithRetry(databaseStagingFile);
            return;
        }
        try {
            backupStagingFile62222 = Result.constructor-impl((Object)DriverFactory_desktopKt.readDatabaseVersion(dbFile));
        }
        catch (Throwable backupStagingFile62222) {
            backupStagingFile62222 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)backupStagingFile62222));
        }
        Integer currentVersion = (Integer)(Result.isFailure-impl((Object)backupStagingFile62222) ? null : backupStagingFile62222);
        try {
            int backupStagingFile62222 = 2;
            backupStagingFile62222 = null;
            backupStagingFile62222 = dbFile;
            DriverFactory_desktopKt.validateDatabase((File)backupStagingFile62222, null);
            backupStagingFile62222 = Result.constructor-impl((Object)Unit.INSTANCE);
        }
        catch (Throwable backupStagingFile62222) {
            backupStagingFile62222 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)backupStagingFile62222));
        }
        boolean backupStagingFile62222 = Result.isSuccess-impl((Object)backupStagingFile62222);
        if (!backupStagingFile62222 || currentVersion == null) {
            Logger $this$iv = log;
            $this$iv.getTag();
            currentVersion = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Warn;
            this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
            DriverFactory_desktopKt.restoreOriginalBackup(dbFile, backupFile, log);
        } else if (this_$iv$iv.intValue() == 4 && DriverFactory_desktopKt.readDatabaseVersion(backupFile) < this_$iv$iv.intValue() && !Intrinsics.areEqual((Object)DriverFactory_desktopKt.readMigrationSource(dbFile), (Object)"KMP_SCHEMA_UPGRADE")) {
            DriverFactory_desktopKt.restoreKmpUserDataTransaction(dbFile, backupFile, log);
            DriverFactory_desktopKt.deleteIfExistsWithRetry(backupFile);
        } else if (this_$iv$iv.intValue() < 5) {
            DriverFactory_desktopKt.deleteIfExistsWithRetry(backupFile);
            Logger $this$iv = log;
            $this$iv.getTag();
            this_$iv$iv = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Warn;
            this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
        } else if (this_$iv$iv.intValue() == 5 && !Intrinsics.areEqual((Object)DriverFactory_desktopKt.readMigrationSource(dbFile), (Object)"KMP_SCHEMA_UPGRADE")) {
            Logger $this$iv = log;
            $this$iv.getTag();
            this_$iv$iv = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Warn;
            this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
            DriverFactory_desktopKt.restoreKmpUserDataTransaction(dbFile, backupFile, log);
            DriverFactory_desktopKt.validateUpgradedDatabase(dbFile);
            DriverFactory_desktopKt.deleteIfExistsWithRetry(backupFile);
        } else if (this_$iv$iv.intValue() == 5) {
            void var1_1;
            File file2;
            DriverFactory_desktopKt.validateUpgradedDatabase(file2);
            DriverFactory_desktopKt.deleteIfExistsWithRetry(backupFile);
            void $this$iv = var1_1;
            $this$iv.getTag();
            this_$iv$iv = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Warn;
            var2_4.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
        } else {
            void var3_5;
            throw new IllegalStateException(("DB v" + (Integer)var2_4 + " no compatible con esta app (m\u00e1ximo v5); se conserv\u00f3 el backup " + var3_5.getAbsolutePath()).toString());
        }
        DriverFactory_desktopKt.deleteIfExistsWithRetry(databaseStagingFile);
    }

    /*
     * WARNING - void declaration
     */
    private static final void replaceAndRestoreKmpUserData(File dbFile, Logger log) {
        File file = dbFile.getParentFile();
        if (file == null) {
            String string2 = "Required value was null.";
            throw new IllegalStateException(string2.toString());
        }
        File dbDir = file;
        File backupFile = new File(dbDir, UPGRADE_BACKUP_NAME);
        File backupStagingFile = new File(dbDir, UPGRADE_BACKUP_STAGING_NAME);
        File databaseStagingFile = new File(dbDir, UPGRADE_DATABASE_STAGING_NAME);
        DriverFactory_desktopKt.checkpointDesktopDatabaseForCopy(dbFile);
        try {
            void this_$iv$iv42222;
            Logger $this$iv = log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            Object severity$iv$iv = Severity.Info;
            if (this_$iv$iv42222.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                String cfr_ignored_0 = "Creando backup validado de datos KMP en " + backupFile.getAbsolutePath();
            }
            DriverFactory_desktopKt.deleteIfExistsWithRetry(backupStagingFile);
            DriverFactory_desktopKt.copyFileDurably(dbFile, backupStagingFile);
            int this_$iv$iv42222 = 2;
            File this_$iv$iv42222 = null;
            this_$iv$iv42222 = backupStagingFile;
            DriverFactory_desktopKt.validateDatabase(this_$iv$iv42222, null);
            DriverFactory_desktopKt.replaceFileAtomically(backupStagingFile, backupFile);
            int this_$iv$iv42222 = 2;
            File this_$iv$iv42222 = null;
            this_$iv$iv42222 = backupFile;
            DriverFactory_desktopKt.validateDatabase(this_$iv$iv42222, null);
            $this$iv = log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            severity$iv$iv = Severity.Info;
            this_$iv$iv42222.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
            DriverFactory_desktopKt.deleteIfExistsWithRetry(databaseStagingFile);
            if (!DriverFactory_desktopKt.copyPackagedDatabaseTo(databaseStagingFile)) {
                severity$iv$iv = "No se encontr\u00f3 DB prepoblada en resources: databases/kawaii.db";
                throw new IllegalStateException(severity$iv$iv.toString());
            }
            DriverFactory_desktopKt.validateDatabase(databaseStagingFile, 5);
            DriverFactory_desktopKt.deleteDatabaseSidecars(dbFile);
            DriverFactory_desktopKt.replaceFileAtomically(databaseStagingFile, dbFile);
            DriverFactory_desktopKt.validateDatabase(dbFile, 5);
            $this$iv = log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            severity$iv$iv = Severity.Info;
            this_$iv$iv42222.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
            DriverFactory_desktopKt.restoreKmpUserDataTransaction(dbFile, backupFile, log);
            DriverFactory_desktopKt.validateUpgradedDatabase(dbFile);
            DriverFactory_desktopKt.deleteIfExistsWithRetry(backupFile);
            $this$iv = log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            severity$iv$iv = Severity.Info;
            this_$iv$iv42222.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
            return;
        }
        catch (Exception e) {
            void var2_4;
            void this_$iv$iv;
            BaseLogger $this$iv;
            Logger severity$iv$iv = log;
            $this$iv.getTag();
            $this$iv = $this$iv;
            Severity severity$iv$iv2 = Severity.Error;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv2) <= 0) {
                String cfr_ignored_2 = "\u274c Error durante upgrade KMP en PC: " + e.getMessage();
            }
            DriverFactory_desktopKt.deleteIfExistsWithRetry((File)var2_4);
            DriverFactory_desktopKt.deleteIfExistsWithRetry(backupStagingFile);
            if (backupFile.exists()) {
                void var1_1;
                void var3_5;
                File file2;
                DriverFactory_desktopKt.restoreOriginalBackup(file2, (File)var3_5, (Logger)var1_1);
            }
            throw e;
        }
    }

    private static void checkpointDesktopDatabaseForCopy(File file) {
        Closeable closeable;
        block4: {
            Intrinsics.checkNotNullParameter((Object)file, (String)"file");
            closeable = (Closeable)new JdbcSqliteDriver("jdbc:sqlite:" + ((File)((Object)closeable)).getAbsolutePath(), null, 2, null);
            Throwable throwable = null;
            try {
                JdbcSqliteDriver jdbcSqliteDriver = (JdbcSqliteDriver)closeable;
                boolean bl = (Boolean)SqlDriver.DefaultImpls.executeQuery$default((SqlDriver)((SqlDriver)jdbcSqliteDriver), null, (String)"PRAGMA wal_checkpoint(FULL)", DriverFactory_desktopKt::checkpointDesktopDatabaseForCopy$lambda$0$0, (int)0, null, (int)16, null).getValue();
                if (bl) break block4;
                String string2 = "No se pudo completar el checkpoint de SQLite antes del respaldo";
                throw new IllegalStateException(string2.toString());
            }
            catch (Throwable throwable2) {
                try {
                    Throwable throwable3 = throwable2;
                    throwable = throwable2;
                    throw throwable3;
                }
                catch (Throwable throwable4) {
                    CloseableKt.closeFinally((Closeable)closeable, (Throwable)throwable);
                    throw throwable4;
                }
            }
        }
        CloseableKt.closeFinally((Closeable)closeable, null);
        return;
    }

    /*
     * WARNING - void declaration
     */
    private static final void restoreKmpUserDataTransaction(File dbFile, File backupFile, Logger log) {
        File driver = new JdbcSqliteDriver("jdbc:sqlite:" + dbFile.getAbsolutePath(), null, 2, null);
        String string2 = backupFile.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"getAbsolutePath(...)");
        String escapedBackupPath = StringsKt.replace$default((String)StringsKt.replace$default((String)string2, (String)"\\", (String)"/", (boolean)false, (int)4, null), (String)"'", (String)"''", (boolean)false, (int)4, null);
        try {
            void var2_3;
            void var1_1;
            DatabaseFactoryKt.createKawaiiDatabase((SqlDriver)driver).transaction(true, arg_0 -> DriverFactory_desktopKt.restoreKmpUserDataTransaction$lambda$0((JdbcSqliteDriver)driver, (String)var1_1, (Logger)var2_3, arg_0));
        }
        catch (Throwable throwable) {
            File file;
            file.close();
            throw throwable;
        }
        driver.close();
    }

    /*
     * WARNING - void declaration
     */
    private static final void verifyRestoredRows(SqlDriver driver, MigrationTableSpec spec) {
        String string2;
        if (spec.getRestoredRowsPolicy() != RestoredRowsPolicy.SOURCE_ROWS_MUST_EXIST) {
            return;
        }
        long missingRows = ((Number)SqlDriver.DefaultImpls.executeQuery$default((SqlDriver)string2, null, (String)spec.getMissingRestoredRowsSql(), DriverFactory_desktopKt::verifyRestoredRows$lambda$0, (int)0, null, (int)16, null).getValue()).longValue();
        if (!(missingRows == 0L)) {
            void var2_2;
            void var1_1;
            string2 = "Restauraci\u00f3n incompleta de " + var1_1.getName() + ": faltan " + (long)var2_2 + " filas del backup";
            throw new IllegalStateException(string2.toString());
        }
    }

    private static final void validateUpgradedDatabase(File dbFile) {
        String string2;
        DriverFactory_desktopKt.validateDatabase(dbFile, 5);
        if (!Intrinsics.areEqual((Object)DriverFactory_desktopKt.readMigrationSource((File)((Object)string2)), (Object)"KMP_SCHEMA_UPGRADE")) {
            string2 = "La DB actualizada no qued\u00f3 marcada como KMP_SCHEMA_UPGRADE";
            throw new IllegalStateException(string2.toString());
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final void validateDatabase(File dbFile, Integer expectedVersion) {
        JdbcSqliteDriver driver;
        block4: {
            if (!(((File)dbFile).exists() && ((File)dbFile).length() > 0L)) {
                String string2 = "Archivo SQLite inexistente o vac\u00edo: " + ((File)dbFile).getAbsolutePath();
                throw new IllegalStateException(string2.toString());
            }
            driver = new JdbcSqliteDriver("jdbc:sqlite:" + ((File)dbFile).getAbsolutePath(), null, 2, null);
            try {
                void var1_1;
                void var3_4;
                String string3;
                int version;
                String quickCheck = (String)SqlDriver.DefaultImpls.executeQuery$default((SqlDriver)((SqlDriver)driver), null, (String)"PRAGMA quick_check", DriverFactory_desktopKt::validateDatabase$lambda$1, (int)0, null, (int)16, null).getValue();
                if (!Intrinsics.areEqual((Object)quickCheck, (Object)"ok")) {
                    dbFile = "PRAGMA quick_check fall\u00f3 para " + ((File)dbFile).getName() + ": " + quickCheck;
                    throw new IllegalStateException(dbFile.toString());
                }
                if (expectedVersion == null || (version = DriverFactory_desktopKt.readUserVersion((SqlDriver)driver)) == expectedVersion) break block4;
                string3 = "La DB " + ((File)((Object)string3)).getName() + " tiene versi\u00f3n " + (int)var3_4 + "; se esperaba " + (Integer)var1_1;
                throw new IllegalStateException(string3.toString());
            }
            catch (Throwable throwable) {
                void var2_6;
                var2_6.close();
                throw throwable;
            }
        }
        driver.close();
    }

    private static /* synthetic */ void validateDatabase$default$4838f88c(File file, Integer n, int n2) {
        DriverFactory_desktopKt.validateDatabase(file, null);
    }

    private static final int readDatabaseVersion(File dbFile) {
        int n;
        File driver = new JdbcSqliteDriver("jdbc:sqlite:" + dbFile.getAbsolutePath(), null, 2, null);
        try {
            n = DriverFactory_desktopKt.readUserVersion((SqlDriver)driver);
        }
        catch (Throwable throwable) {
            File file;
            file.close();
            throw throwable;
        }
        driver.close();
        return n;
    }

    private static final int readUserVersion(SqlDriver driver) {
        return ((Number)SqlDriver.DefaultImpls.executeQuery$default((SqlDriver)driver, null, (String)"PRAGMA user_version", DriverFactory_desktopKt::readUserVersion$lambda$0, (int)0, null, (int)16, null).getValue()).intValue();
    }

    private static final String readMigrationSource(File dbFile) {
        String string2;
        File driver = new JdbcSqliteDriver("jdbc:sqlite:" + dbFile.getAbsolutePath(), null, 2, null);
        try {
            string2 = (String)SqlDriver.DefaultImpls.executeQuery$default((SqlDriver)((SqlDriver)driver), null, (String)"SELECT source FROM AppMigrationState WHERE id = 1", DriverFactory_desktopKt::readMigrationSource$lambda$0, (int)0, null, (int)16, null).getValue();
        }
        catch (Exception exception) {
            string2 = null;
            driver.close();
        }
        catch (Throwable throwable) {
            File file;
            file.close();
            throw throwable;
        }
        driver.close();
        return string2;
    }

    private static final boolean copyPackagedDatabaseTo(File destination) {
        Object object;
        InputStream inputStream;
        Object object2;
        Object object3 = DriverFactory.class.getClassLoader();
        if (object3 != null && (object2 = ((ClassLoader)object3).getResourceAsStream("databases/kawaii.db")) != null) {
            inputStream = object2;
        } else {
            object = Thread.currentThread().getContextClassLoader();
            inputStream = object != null ? ((ClassLoader)object).getResourceAsStream("databases/kawaii.db") : null;
            if (inputStream == null) {
                return false;
            }
        }
        object3 = inputStream;
        object3 = inputStream;
        object2 = null;
        try {
            Closeable closeable;
            InputStream input = (InputStream)object3;
            closeable = new FileOutputStream((File)((Object)closeable));
            Throwable throwable = null;
            try {
                FileOutputStream output = (FileOutputStream)closeable;
                ByteStreamsKt.copyTo$default((InputStream)object, (OutputStream)output, (int)0, (int)2, null);
                output.getFD().sync();
            }
            catch (Throwable throwable2) {
                try {
                    object = throwable2;
                    throwable = throwable2;
                    throw object;
                }
                catch (Throwable throwable3) {
                    CloseableKt.closeFinally((Closeable)closeable, (Throwable)throwable);
                    throw throwable3;
                }
            }
            CloseableKt.closeFinally((Closeable)closeable, null);
        }
        catch (Throwable throwable) {
            try {
                object = throwable;
                object2 = throwable;
                throw object;
            }
            catch (Throwable throwable4) {
                CloseableKt.closeFinally((Closeable)object3, (Throwable)object2);
                throw throwable4;
            }
        }
        CloseableKt.closeFinally((Closeable)object3, null);
        return true;
    }

    private static final void copyFileDurably(File source, File destination) {
        Object object;
        Closeable closeable;
        closeable = new FileInputStream((File)((Object)closeable));
        Throwable throwable = null;
        try {
            Throwable throwable2;
            FileInputStream input = (FileInputStream)closeable;
            object = new FileOutputStream((File)object);
            Throwable throwable3 = null;
            try {
                FileOutputStream output = (FileOutputStream)object;
                ByteStreamsKt.copyTo$default((InputStream)((InputStream)((Object)throwable2)), (OutputStream)output, (int)0, (int)2, null);
                output.getFD().sync();
            }
            catch (Throwable throwable4) {
                try {
                    throwable2 = throwable4;
                    throwable3 = throwable4;
                    throw throwable2;
                }
                catch (Throwable throwable5) {
                    CloseableKt.closeFinally((Closeable)object, (Throwable)throwable3);
                    throw throwable5;
                }
            }
            CloseableKt.closeFinally((Closeable)object, null);
        }
        catch (Throwable throwable6) {
            try {
                object = throwable6;
                throwable = throwable6;
                throw object;
            }
            catch (Throwable throwable7) {
                CloseableKt.closeFinally((Closeable)closeable, (Throwable)throwable);
                throw throwable7;
            }
        }
        CloseableKt.closeFinally((Closeable)closeable, null);
        return;
    }

    /*
     * WARNING - void declaration
     */
    private static final void replaceFileAtomically(File source, File destination) {
        block5: {
            void var3_3;
            void var2_2;
            String description$iv = "reemplazar " + destination.getName();
            CopyOption[] lastError$iv = null;
            for (int i = 0; i < 5; ++i) {
                int attempt$iv = i;
                try {
                    try {
                        CopyOption[] copyOptionArray = new CopyOption[2];
                        lastError$iv = copyOptionArray;
                        copyOptionArray[0] = StandardCopyOption.ATOMIC_MOVE;
                        lastError$iv[1] = StandardCopyOption.REPLACE_EXISTING;
                        Files.move(source.toPath(), destination.toPath(), lastError$iv);
                        break block5;
                    }
                    catch (AtomicMoveNotSupportedException atomicMoveNotSupportedException) {
                        CopyOption[] copyOptionArray = new CopyOption[1];
                        lastError$iv = copyOptionArray;
                        copyOptionArray[0] = StandardCopyOption.REPLACE_EXISTING;
                        Files.move(source.toPath(), destination.toPath(), lastError$iv);
                        return;
                    }
                }
                catch (IOException copyOptionArray) {
                    lastError$iv = copyOptionArray;
                    lastError$iv = copyOptionArray;
                    if (attempt$iv >= 4) continue;
                    Thread.sleep(100L * (long)(attempt$iv + 1));
                    continue;
                }
            }
            throw new IOException("No se pudo " + (String)var2_2 + " despu\u00e9s de 5 intentos", (Throwable)var3_3);
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final void restoreOriginalBackup(File dbFile, File backupFile, Logger log) {
        void var1_1;
        File file;
        void var2_2;
        void var3_3;
        File recoveryFile = new File(dbFile.getParentFile(), UPGRADE_RECOVERY_STAGING_NAME);
        DriverFactory_desktopKt.deleteIfExistsWithRetry(recoveryFile);
        DriverFactory_desktopKt.copyFileDurably(backupFile, recoveryFile);
        int n = 2;
        File file2 = null;
        file2 = recoveryFile;
        DriverFactory_desktopKt.validateDatabase(file2, null);
        DriverFactory_desktopKt.deleteDatabaseSidecars(dbFile);
        DriverFactory_desktopKt.replaceFileAtomically((File)var3_3, dbFile);
        int n2 = 2;
        File file3 = null;
        file3 = dbFile;
        DriverFactory_desktopKt.validateDatabase(file3, null);
        DriverFactory_desktopKt.deleteIfExistsWithRetry(backupFile);
        File $this$iv = var2_2;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Warn;
        file.getConfig().getMinSeverity().compareTo((Enum)var1_1);
    }

    private static final void deleteDatabaseSidecars(File dbFile) {
        File file;
        DriverFactory_desktopKt.deleteIfExistsWithRetry(new File(dbFile.getAbsolutePath() + "-wal"));
        DriverFactory_desktopKt.deleteIfExistsWithRetry(new File(dbFile.getAbsolutePath() + "-shm"));
        DriverFactory_desktopKt.deleteIfExistsWithRetry(new File(file.getAbsolutePath() + "-journal"));
    }

    /*
     * WARNING - void declaration
     */
    private static final void deleteIfExistsWithRetry(File file) {
        void var2_2;
        void var1_1;
        if (!file.exists()) {
            return;
        }
        String description$iv = "eliminar " + file.getName();
        IOException lastError$iv = null;
        for (int i = 0; i < 5; ++i) {
            int attempt$iv = i;
            try {
                Files.deleteIfExists(file.toPath());
                return;
            }
            catch (IOException iOException) {
                lastError$iv = iOException;
                lastError$iv = iOException;
                if (attempt$iv >= 4) continue;
                Thread.sleep(100L * (long)(attempt$iv + 1));
                continue;
            }
        }
        throw new IOException("No se pudo " + (String)var1_1 + " despu\u00e9s de 5 intentos", (Throwable)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    private static final <T> T retryFileOperation(String description, Function0<? extends T> block) {
        void var2_2;
        String string2;
        IOException lastError = null;
        for (int i = 0; i < 5; ++i) {
            int attempt = i;
            try {
                return (T)block.invoke();
            }
            catch (IOException iOException) {
                lastError = iOException;
                lastError = iOException;
                if (attempt >= 4) continue;
                Thread.sleep(100L * (long)(attempt + 1));
                continue;
            }
        }
        throw new IOException("No se pudo " + string2 + " despu\u00e9s de 5 intentos", (Throwable)var2_2);
    }

    private static final Unit publishPrepopulatedDatabase$lambda$0(String it) {
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return Unit.INSTANCE;
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final QueryResult readCatalogSyncBaseline$lambda$0(SqlCursor cursor) {
        long l;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        if (((Boolean)cursor.next().getValue()).booleanValue()) {
            SqlCursor sqlCursor;
            Long l2 = sqlCursor.getLong(0);
            if (l2 != null) {
                l = l2;
                return (QueryResult)QueryResult.Value.box-impl((Object)QueryResult.Value.constructor-impl((Object)l));
            }
        }
        l = 0L;
        return (QueryResult)QueryResult.Value.box-impl((Object)QueryResult.Value.constructor-impl((Object)l));
    }

    /*
     * WARNING - void declaration
     */
    private static final QueryResult latestUpdatedCursor$lambda$0(String $table, SqlCursor cursor) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        if (!((Boolean)cursor.next().getValue()).booleanValue()) {
            $table = (String)$table + " est\u00e1 vac\u00eda; no se puede publicar su cursor";
            throw new IllegalStateException($table.toString());
        }
        String string2 = cursor.getString(0);
        if (string2 == null) {
            $table = (String)$table + ".updated_at es nulo";
            throw new IllegalStateException($table.toString());
        }
        Long l = var1_1.getLong(1);
        if (l == null) {
            String string3;
            string3 = (String)string3 + ".id es nulo";
            throw new IllegalStateException(string3.toString());
        }
        return (QueryResult)QueryResult.Value.box-impl((Object)QueryResult.Value.constructor-impl((Object)TuplesKt.to((Object)string2, (Object)l)));
    }

    private static final Unit createPrepopulatedDatabase$lambda$0$1(SqlPreparedStatement $this$execute) {
        SqlPreparedStatement sqlPreparedStatement;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        sqlPreparedStatement.bindString(0, "FRESH_INSTALL");
        return Unit.INSTANCE;
    }

    private static final Unit createPrepopulatedDatabase$lambda$0(JdbcSqliteDriver $driver, String $escapedSourcePath, CatalogProtection $androidCatalogProtection, TransactionWithoutReturn $this$transaction) {
        Object object;
        Object object2;
        Intrinsics.checkNotNullParameter((Object)$this$transaction, (String)"$this$transaction");
        SqlDriver.DefaultImpls.execute$default((SqlDriver)((SqlDriver)$driver), null, (String)("ATTACH DATABASE '" + (String)object2 + "' AS source"), (int)0, null, (int)8, null);
        Object[] objectArray = new String[4];
        object2 = objectArray;
        objectArray[0] = "AnimeEntity";
        object2[1] = "EpisodeEntity";
        object2[2] = "PlayerEntity";
        object2[3] = "ServerEntity";
        object2 = CollectionsKt.listOf((Object[])object2);
        object2 = object2.iterator();
        while (object2.hasNext()) {
            $this$transaction = object2.next();
            String table = (String)$this$transaction;
            if (!DatabaseMigrationManifest.tableExists((SqlDriver)$driver, "source", table)) {
                $driver = "La DB generada no contiene la tabla requerida " + table;
                throw new IllegalStateException($driver.toString());
            }
            void v1 = object;
            SqlDriver.DefaultImpls.execute$default((SqlDriver)((SqlDriver)$driver), null, (String)("INSERT INTO main." + (String)v1 + " SELECT * FROM source." + (String)v1), (int)0, null, (int)8, null);
        }
        SqlDriver.DefaultImpls.execute$default((SqlDriver)((SqlDriver)$driver), null, (String)"PRAGMA user_version = 5", (int)0, null, (int)8, null);
        $driver.execute(null, "INSERT OR REPLACE INTO AppMigrationState(id, source) VALUES (1, ?)", 1, DriverFactory_desktopKt::createPrepopulatedDatabase$lambda$0$1);
        if ($androidCatalogProtection != null) {
            Object object3;
            Object object4;
            JdbcSqliteDriver jdbcSqliteDriver;
            Cipher cipher;
            object2 = cipher;
            jdbcSqliteDriver = (SqlDriver)jdbcSqliteDriver;
            Intrinsics.checkNotNullParameter((Object)jdbcSqliteDriver, (String)"driver");
            Intrinsics.checkNotNullParameter((Object)object2, (String)"protection");
            if (!catalogContentKeyIdPattern.matches((CharSequence)((CatalogProtection)object2).getKeyId())) {
                object = "keyId de cat\u00e1logo inv\u00e1lido";
                throw new IllegalArgumentException(object.toString());
            }
            if (!(((CatalogProtection)object2).getKey().length == 32)) {
                object = "La clave de cat\u00e1logo debe tener 32 bytes";
                throw new IllegalArgumentException(object.toString());
            }
            cipher = Cipher.getInstance("AES/GCM/NoPadding");
            object = DriverFactory_desktopKt.readCatalogValues((SqlDriver)jdbcSqliteDriver, "PlayerEntity", "link");
            object = (Iterable)object;
            object = object.iterator();
            while (object.hasNext()) {
                object4 = object.next();
                object3 = (ProtectedCatalogValue)object4;
                if (!(!StringsKt.startsWith$default((String)((ProtectedCatalogValue)object3).getValue(), (String)"kce1.", (boolean)false, (int)2, null) && !StringsKt.startsWith$default((String)((ProtectedCatalogValue)object3).getValue(), (String)"kp2:", (boolean)false, (int)2, null))) {
                    object4 = "PlayerEntity " + ((ProtectedCatalogValue)object3).getId() + " ya estaba protegido; se evit\u00f3 transformarlo dos veces";
                    throw new IllegalStateException(object4.toString());
                }
                object4 = ((Object)StringsKt.reversed((CharSequence)((ProtectedCatalogValue)object3).getValue())).toString();
                object4 = CompactCatalogLink.encode$default$f079792(CompactCatalogLink.INSTANCE, (String)object4, ((CatalogProtection)object2).getKey(), null, 4);
                jdbcSqliteDriver.execute(null, "UPDATE PlayerEntity SET link = ? WHERE id = ?", 2, arg_0 -> DriverFactory_desktopKt.protectCatalog$lambda$2$1((String)object4, (ProtectedCatalogValue)object3, arg_0));
            }
            object = DriverFactory_desktopKt.readCatalogValues((SqlDriver)jdbcSqliteDriver, "ServerEntity", "embed");
            object = (Iterable)object;
            object4 = object.iterator();
            while (object4.hasNext()) {
                object3 = object4.next();
                object = (ProtectedCatalogValue)object3;
                if (!(!StringsKt.startsWith$default((String)((ProtectedCatalogValue)object).getValue(), (String)"kce1.", (boolean)false, (int)2, null) && !StringsKt.startsWith$default((String)((ProtectedCatalogValue)object).getValue(), (String)"kp2:", (boolean)false, (int)2, null))) {
                    object4 = "ServerEntity " + ((ProtectedCatalogValue)object).getId() + " ya estaba cifrado; se evit\u00f3 cifrarlo dos veces";
                    throw new IllegalStateException(object4.toString());
                }
                long l = ((ProtectedCatalogValue)object).getId();
                Object[] objectArray2 = ((ProtectedCatalogValue)object).getValue();
                Intrinsics.checkNotNull((Object)cipher);
                Cipher cipher2 = cipher;
                Object[] objectArray3 = objectArray2;
                String string2 = "embed";
                long l2 = l;
                String string3 = "server";
                object3 = object2;
                Object object5 = new byte[12];
                Object object6 = catalogSecureRandom;
                Object object7 = object5;
                ((SecureRandom)object6).nextBytes((byte[])object7);
                byte[] byArray = object5;
                object5 = string3 + ":" + l2 + ":" + string2 + ":v1";
                cipher2.init(1, (Key)new SecretKeySpec(((CatalogProtection)object3).getKey(), "AES"), new GCMParameterSpec(128, byArray));
                cipher2.updateAAD(StringsKt.encodeToByteArray((String)object5));
                object6 = cipher2.doFinal(StringsKt.encodeToByteArray((String)objectArray3));
                object7 = Base64.getUrlEncoder().withoutPadding();
                Object[] objectArray4 = new String[7];
                objectArray3 = objectArray4;
                objectArray4[0] = CATALOG_ENVELOPE_VERSION;
                objectArray3[1] = ((CatalogProtection)object3).getKeyId();
                objectArray3[2] = string3;
                objectArray3[3] = String.valueOf(l2);
                objectArray3[4] = string2;
                objectArray3[5] = ((Base64.Encoder)object7).encodeToString(byArray);
                objectArray3[6] = ((Base64.Encoder)object7).encodeToString((byte[])object6);
                object3 = CollectionsKt.joinToString$default((Iterable)CollectionsKt.listOf((Object[])objectArray3), (CharSequence)".", null, null, (int)0, null, null, (int)62, null);
                jdbcSqliteDriver.execute(null, "UPDATE ServerEntity SET embed = ? WHERE id = ?", 2, arg_0 -> DriverFactory_desktopKt.protectCatalog$lambda$3$1((String)object3, (ProtectedCatalogValue)object, arg_0));
            }
        }
        return Unit.INSTANCE;
    }

    private static final CharSequence portableCatalogProtection$lambda$0(byte it) {
        byte by;
        String string2 = "%02x";
        Object[] objectArray = new Object[1];
        Object[] objectArray2 = objectArray;
        objectArray[0] = by;
        String string3 = String.format(string2, Arrays.copyOf(objectArray2, objectArray2.length));
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"format(...)");
        return string3;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit protectCatalog$lambda$2$1(String $envelope, ProtectedCatalogValue $row, SqlPreparedStatement $this$execute) {
        void var1_1;
        void var2_2;
        String string2;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        $this$execute.bindString(0, string2);
        var2_2.bindLong(1, Long.valueOf(var1_1.getId()));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit protectCatalog$lambda$3$1(String $envelope, ProtectedCatalogValue $row, SqlPreparedStatement $this$execute) {
        void var1_1;
        void var2_2;
        String string2;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        $this$execute.bindString(0, string2);
        var2_2.bindLong(1, Long.valueOf(var1_1.getId()));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final QueryResult readCatalogValues$lambda$0(String $table, String $column, SqlCursor cursor) {
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        List rows = new ArrayList();
        while (((Boolean)cursor.next().getValue()).booleanValue()) {
            String value;
            Long l = cursor.getLong(0);
            if (l == null) {
                $table = (String)$table + " contiene un id nulo";
                throw new IllegalStateException($table.toString());
            }
            long id = ((Number)l).longValue();
            if (cursor.getString(1) == null) {
                $table = (String)$table + "." + $column + " contiene un valor nulo";
                throw new IllegalStateException($table.toString());
            }
            ((Collection)rows).add(new ProtectedCatalogValue(id, value));
        }
        return (QueryResult)QueryResult.Value.box-impl((Object)QueryResult.Value.constructor-impl((Object)var3_3));
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final QueryResult rowCount$lambda$0(SqlCursor cursor) {
        long l;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        if (((Boolean)cursor.next().getValue()).booleanValue()) {
            SqlCursor sqlCursor;
            Long l2 = sqlCursor.getLong(0);
            if (l2 != null) {
                l = l2;
                return (QueryResult)QueryResult.Value.box-impl((Object)QueryResult.Value.constructor-impl((Object)l));
            }
        }
        l = 0L;
        return (QueryResult)QueryResult.Value.box-impl((Object)QueryResult.Value.constructor-impl((Object)l));
    }

    private static final QueryResult enableDesktopWal$lambda$0(SqlCursor cursor) {
        SqlCursor sqlCursor;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        return (QueryResult)QueryResult.Value.box-impl((Object)QueryResult.Value.constructor-impl((Boolean)cursor.next().getValue() != false ? sqlCursor.getString(0) : null));
    }

    /*
     * Unable to fully structure code
     */
    private static final Unit createDriverLocked$lambda$2(int $currentVersion, JdbcSqliteDriver $driver, TransactionWithoutReturn $this$transaction) {
        Intrinsics.checkNotNullParameter((Object)$this$transaction, (String)"$this$transaction");
        if ($currentVersion != 4 || DatabaseMigrationManifest.tableColumns$default$7a9199de(DatabaseMigrationManifest.INSTANCE, (SqlDriver)$driver, "EpisodeEntity", null, 4).contains("updated_at")) ** GOTO lbl-1000
        if (!DatabaseMigrationManifest.tableExists((SqlDriver)$driver, "main", "NotificationEntry")) {
            v0 = 3;
        } else lbl-1000:
        // 2 sources

        {
            v0 = schemaVersion;
        }
        schemaVersion = v0;
        KawaiiDatabase.Companion.getSchema().migrate((SqlDriver)$driver, (long)var0, 5L, new AfterVersion[0]);
        SqlDriver.DefaultImpls.execute$default((SqlDriver)((SqlDriver)var1_1), null, (String)"PRAGMA user_version = 5", (int)0, null, (int)8, null);
        return Unit.INSTANCE;
    }

    private static final Unit createEmptyDatabase$lambda$1(SqlPreparedStatement $this$execute) {
        SqlPreparedStatement sqlPreparedStatement;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        sqlPreparedStatement.bindString(0, "FRESH_INSTALL");
        return Unit.INSTANCE;
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final QueryResult checkpointDesktopDatabaseForCopy$lambda$0$0(SqlCursor cursor) {
        boolean bl;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        if (((Boolean)cursor.next().getValue()).booleanValue()) {
            SqlCursor sqlCursor;
            Long l = cursor.getLong(0);
            if (l != null && l == 0L && Intrinsics.areEqual((Object)cursor.getLong(1), (Object)sqlCursor.getLong(2))) {
                bl = true;
                return (QueryResult)QueryResult.Value.box-impl((Object)QueryResult.Value.constructor-impl((Object)bl));
            }
        }
        bl = false;
        return (QueryResult)QueryResult.Value.box-impl((Object)QueryResult.Value.constructor-impl((Object)bl));
    }

    private static final Unit restoreKmpUserDataTransaction$lambda$0$2(SqlPreparedStatement $this$execute) {
        SqlPreparedStatement sqlPreparedStatement;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        sqlPreparedStatement.bindString(0, "KMP_SCHEMA_UPGRADE");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit restoreKmpUserDataTransaction$lambda$0(JdbcSqliteDriver $driver, String $escapedBackupPath, Logger $log, TransactionWithoutReturn $this$transaction) {
        JdbcSqliteDriver jdbcSqliteDriver;
        Iterator<MigrationTableSpec> iterator;
        Intrinsics.checkNotNullParameter((Object)$this$transaction, (String)"$this$transaction");
        SqlDriver.DefaultImpls.execute$default((SqlDriver)((SqlDriver)$driver), null, (String)("ATTACH DATABASE '" + (String)((Object)iterator) + "' AS bk"), (int)0, null, (int)8, null);
        for (MigrationTableSpec spec : DatabaseMigrationManifest.INSTANCE.getCopiedUserTables()) {
            long l;
            SqlDriver sqlDriver;
            void this_$iv$iv2;
            boolean exists = DatabaseMigrationManifest.tableExists((SqlDriver)$driver, "bk", spec.getName());
            if (!exists && spec.getCopyPolicy() == MigrationCopyPolicy.IF_PRESENT) {
                void this_$iv$iv2;
                Logger $this$iv = $log;
                $this$iv.getTag();
                $this$iv = (BaseLogger)$this$iv;
                Severity severity$iv$iv = Severity.Info;
                if (this_$iv$iv2.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) > 0) continue;
                String cfr_ignored_0 = spec.getName() + " no existe en el schema anterior; comienza vac\u00eda";
                continue;
            }
            if (this_$iv$iv2 == false) {
                String this_$iv$iv2 = "La DB KMP anterior no contiene la tabla requerida " + spec.getName();
                throw new IllegalStateException(this_$iv$iv2.toString());
            }
            Set<String> sourceColumns = DatabaseMigrationManifest.tableColumns((SqlDriver)$driver, spec.getName(), "bk");
            SqlDriver.DefaultImpls.execute$default((SqlDriver)((SqlDriver)$driver), null, (String)spec.copySqlForSourceColumns(sourceColumns), (int)0, null, (int)8, null);
            void var4_4 = sqlDriver;
            sqlDriver = (SqlDriver)$driver;
            if (var4_4.getRestoredRowsPolicy() != RestoredRowsPolicy.SOURCE_ROWS_MUST_EXIST || (l = ((Number)SqlDriver.DefaultImpls.executeQuery$default((SqlDriver)sqlDriver, null, (String)var4_4.getMissingRestoredRowsSql(), DriverFactory_desktopKt::verifyRestoredRows$lambda$0, (int)0, null, (int)16, null).getValue()).longValue()) == 0L) continue;
            $driver = "Restauraci\u00f3n incompleta de " + var4_4.getName() + ": faltan " + l + " filas del backup";
            throw new IllegalStateException($driver.toString());
        }
        jdbcSqliteDriver.execute(null, "INSERT OR REPLACE INTO AppMigrationState(id, source) VALUES (1, ?)", 1, DriverFactory_desktopKt::restoreKmpUserDataTransaction$lambda$0$2);
        return Unit.INSTANCE;
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final QueryResult verifyRestoredRows$lambda$0(SqlCursor cursor) {
        long l;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        if (((Boolean)cursor.next().getValue()).booleanValue()) {
            SqlCursor sqlCursor;
            Long l2 = sqlCursor.getLong(0);
            if (l2 != null) {
                l = l2;
                return (QueryResult)QueryResult.Value.box-impl((Object)QueryResult.Value.constructor-impl((Object)l));
            }
        }
        l = 0L;
        return (QueryResult)QueryResult.Value.box-impl((Object)QueryResult.Value.constructor-impl((Object)l));
    }

    private static final QueryResult validateDatabase$lambda$1(SqlCursor cursor) {
        SqlCursor sqlCursor;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        return (QueryResult)QueryResult.Value.box-impl((Object)QueryResult.Value.constructor-impl((Boolean)cursor.next().getValue() != false ? sqlCursor.getString(0) : null));
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final QueryResult readUserVersion$lambda$0(SqlCursor cursor) {
        int n;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        if (((Boolean)cursor.next().getValue()).booleanValue()) {
            SqlCursor sqlCursor;
            Long l = sqlCursor.getLong(0);
            if (l != null) {
                n = (int)l.longValue();
                return (QueryResult)QueryResult.Value.box-impl((Object)QueryResult.Value.constructor-impl((Object)n));
            }
        }
        n = 0;
        return (QueryResult)QueryResult.Value.box-impl((Object)QueryResult.Value.constructor-impl((Object)n));
    }

    private static final QueryResult readMigrationSource$lambda$0(SqlCursor cursor) {
        SqlCursor sqlCursor;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        return (QueryResult)QueryResult.Value.box-impl((Object)QueryResult.Value.constructor-impl((Boolean)cursor.next().getValue() != false ? sqlCursor.getString(0) : null));
    }

    private static /* synthetic */ File access$debugDatabaseFile() {
        File file = new File("kawaii_prepopulated.db").getAbsoluteFile();
        Intrinsics.checkNotNullExpressionValue((Object)file, (String)"getAbsoluteFile(...)");
        return file;
    }

    private static /* synthetic */ CatalogProtection access$readCatalogProtectionFromEnvironment() {
        return DriverFactory_desktopKt.readCatalogProtectionFromEnvironment();
    }

    private static /* synthetic */ void access$deleteIfExistsWithRetry(File file) {
        DriverFactory_desktopKt.deleteIfExistsWithRetry(file);
    }

    /*
     * WARNING - void declaration
     */
    private static /* synthetic */ void access$replaceFileAtomically(File source, File destination) {
        void var1_1;
        DriverFactory_desktopKt.replaceFileAtomically(source, (File)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    private static /* synthetic */ void access$writeCatalogBaselineConfig(File source, File destination) {
        void var1_2;
        Object object = source;
        Object object2 = new Regex("^\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}(?:\\.\\d{1,6})?$");
        if (!object2.matches((CharSequence)((CatalogSyncBaseline)(object = DriverFactory_desktopKt.readCatalogSyncBaseline((File)object))).getAnimeUpdatedAt())) {
            object2 = "Cursor de anime inv\u00e1lido";
            throw new IllegalStateException(object2.toString());
        }
        if (!object2.matches((CharSequence)((CatalogSyncBaseline)object).getPlayerUpdatedAt())) {
            object2 = "Cursor de player inv\u00e1lido";
            throw new IllegalStateException(object2.toString());
        }
        if (!object2.matches((CharSequence)((CatalogSyncBaseline)object).getEpisodeUpdatedAt())) {
            object2 = "Cursor de episodio inv\u00e1lido";
            throw new IllegalStateException(object2.toString());
        }
        object = StringsKt.trimIndent((String)("\n        <?php\n\n        // Generado por el publicador de la DB prepoblada de Desktop.\n        // /api/sync nunca entrega filas anteriores a estos cursores.\n        return [\n            'episode_id' => " + ((CatalogSyncBaseline)object).getEpisodeId() + ",\n            'episode_updated_at' => '" + ((CatalogSyncBaseline)object).getEpisodeUpdatedAt() + "',\n            'episode_updated_id' => " + ((CatalogSyncBaseline)object).getEpisodeUpdatedId() + ",\n            'anime_updated_at' => '" + ((CatalogSyncBaseline)object).getAnimeUpdatedAt() + "',\n            'anime_id' => " + ((CatalogSyncBaseline)object).getAnimeId() + ",\n            'player_updated_at' => '" + ((CatalogSyncBaseline)object).getPlayerUpdatedAt() + "',\n            'player_id' => " + ((CatalogSyncBaseline)object).getPlayerId() + ",\n        ];\n    ")) + "\n";
        File file = var1_2.getParentFile();
        if (file == null) {
            String string2 = "Required value was null.";
            throw new IllegalStateException(string2.toString());
        }
        object2 = file;
        if (!(file.exists() || ((File)object2).mkdirs())) {
            String string3 = "No se pudo crear " + ((File)object2).getAbsolutePath();
            throw new IllegalStateException(string3.toString());
        }
        object2 = new File((File)object2, var1_2.getName() + ".publishing");
        DriverFactory_desktopKt.deleteIfExistsWithRetry((File)object2);
        try {
            Closeable closeable = new FileOutputStream((File)object2);
            Throwable throwable = null;
            try {
                FileOutputStream fileOutputStream = (FileOutputStream)closeable;
                fileOutputStream.write(StringsKt.encodeToByteArray((String)object));
                fileOutputStream.getFD().sync();
            }
            catch (Throwable throwable2) {
                try {
                    object = throwable2;
                    throwable = throwable2;
                    throw object;
                }
                catch (Throwable throwable3) {
                    CloseableKt.closeFinally((Closeable)closeable, (Throwable)throwable);
                    throw throwable3;
                }
            }
            CloseableKt.closeFinally((Closeable)closeable, null);
            DriverFactory_desktopKt.replaceFileAtomically((File)object2, (File)var1_2);
            return;
        }
        catch (Exception exception) {
            DriverFactory_desktopKt.deleteIfExistsWithRetry((File)object2);
            throw exception;
        }
    }
}

