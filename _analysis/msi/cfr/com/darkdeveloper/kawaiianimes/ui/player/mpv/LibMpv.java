/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sun.jna.Library
 *  com.sun.jna.Native
 *  com.sun.jna.NativeLibrary
 *  com.sun.jna.Pointer
 *  com.sun.jna.ptr.PointerByReference
 *  kotlin.Metadata
 */
package com.darkdeveloper.kawaiianimes.ui.player.mpv;

import com.darkdeveloper.kawaiianimes.native.DesktopNativeRuntime;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.MpvNode;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.MpvRenderUpdateCallback;
import com.sun.jna.Library;
import com.sun.jna.Native;
import com.sun.jna.NativeLibrary;
import com.sun.jna.Pointer;
import com.sun.jna.ptr.PointerByReference;
import kotlin.Metadata;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 02\u00020\u0001:\u00010J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u0003H&J\u0012\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0003H&J \u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\rH&J\u0018\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003H&J\"\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H&J \u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\rH&J\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J(\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0003H&J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0003H&J(\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0005H&J\u0018\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001eH&J\u0010\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u0003H&J\u0018\u0010 \u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\rH&J\u0012\u0010\"\u001a\u0004\u0018\u00010\u00032\u0006\u0010#\u001a\u00020\u0005H&J \u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u0003H&J\u0018\u0010)\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u0003H&J$\u0010*\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00032\b\u0010+\u001a\u0004\u0018\u00010,2\b\u0010-\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010.\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u0003H&J\u0010\u0010/\u001a\u00020\u001b2\u0006\u0010\u0006\u001a\u00020\u0003H&\u00a8\u00061\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/LibMpv;", "Lcom/sun/jna/Library;", "mpv_create", "Lcom/sun/jna/Pointer;", "mpv_initialize", "", "ctx", "mpv_terminate_destroy", "", "mpv_free", "data", "mpv_set_option_string", "name", "", "mpv_command", "args", "mpv_command_node", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNode;", "result", "mpv_set_property_string", "mpv_get_property_string", "mpv_get_property", "format", "mpv_free_node_contents", "node", "mpv_observe_property", "reply_userdata", "", "mpv_wait_event", "timeout", "", "mpv_wakeup", "mpv_request_log_messages", "min_level", "mpv_error_string", "error", "mpv_render_context_create", "res", "Lcom/sun/jna/ptr/PointerByReference;", "mpv", "params", "mpv_render_context_render", "mpv_render_context_set_update_callback", "callback", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvRenderUpdateCallback;", "cbCtx", "mpv_render_context_free", "mpv_render_context_update", "Companion", "KawaiiAnimesKMP:composeApp"})
public interface LibMpv
extends Library {
    public static final Companion Companion = com.darkdeveloper.kawaiianimes.ui.player.mpv.LibMpv$Companion.$$INSTANCE;
    public static final int MPV_FORMAT_NONE = 0;
    public static final int MPV_FORMAT_STRING = 1;
    public static final int MPV_FORMAT_FLAG = 3;
    public static final int MPV_FORMAT_INT64 = 4;
    public static final int MPV_FORMAT_DOUBLE = 5;
    public static final int MPV_FORMAT_NODE = 6;
    public static final int MPV_FORMAT_NODE_ARRAY = 7;
    public static final int MPV_FORMAT_NODE_MAP = 8;
    public static final int MPV_EVENT_NONE = 0;
    public static final int MPV_EVENT_SHUTDOWN = 1;
    public static final int MPV_EVENT_LOG_MESSAGE = 2;
    public static final int MPV_EVENT_GET_PROPERTY_REPLY = 3;
    public static final int MPV_EVENT_SET_PROPERTY_REPLY = 4;
    public static final int MPV_EVENT_COMMAND_REPLY = 5;
    public static final int MPV_EVENT_START_FILE = 6;
    public static final int MPV_EVENT_END_FILE = 7;
    public static final int MPV_EVENT_FILE_LOADED = 8;
    public static final int MPV_EVENT_IDLE = 11;
    public static final int MPV_EVENT_VIDEO_RECONFIG = 17;
    public static final int MPV_EVENT_SEEK = 20;
    public static final int MPV_EVENT_PLAYBACK_RESTART = 21;
    public static final int MPV_EVENT_PROPERTY_CHANGE = 22;
    public static final int MPV_RENDER_PARAM_INVALID = 0;
    public static final int MPV_RENDER_PARAM_API_TYPE = 1;
    public static final int MPV_RENDER_PARAM_OPENGL_INIT_PARAMS = 2;
    public static final int MPV_RENDER_PARAM_OPENGL_FBO = 3;
    public static final int MPV_RENDER_PARAM_FLIP_Y = 4;
    public static final int MPV_RENDER_PARAM_DEPTH = 5;
    public static final int MPV_RENDER_PARAM_ADVANCED_CONTROL = 10;
    public static final int MPV_RENDER_PARAM_SW_SIZE = 17;
    public static final int MPV_RENDER_PARAM_SW_FORMAT = 18;
    public static final int MPV_RENDER_PARAM_SW_STRIDE = 19;
    public static final int MPV_RENDER_PARAM_SW_POINTER = 20;
    public static final long MPV_RENDER_UPDATE_FRAME = 1L;

    public Pointer mpv_create();

    public int mpv_initialize(Pointer var1);

    public void mpv_terminate_destroy(Pointer var1);

    public void mpv_free(Pointer var1);

    public int mpv_set_option_string(Pointer var1, String var2, String var3);

    public int mpv_command(Pointer var1, Pointer var2);

    public int mpv_command_node(Pointer var1, MpvNode var2, Pointer var3);

    public int mpv_set_property_string(Pointer var1, String var2, String var3);

    public Pointer mpv_get_property_string(Pointer var1, String var2);

    public int mpv_get_property(Pointer var1, String var2, int var3, Pointer var4);

    public void mpv_free_node_contents(Pointer var1);

    public int mpv_observe_property(Pointer var1, long var2, String var4, int var5);

    public Pointer mpv_wait_event(Pointer var1, double var2);

    public void mpv_wakeup(Pointer var1);

    public int mpv_request_log_messages(Pointer var1, String var2);

    public Pointer mpv_error_string(int var1);

    public int mpv_render_context_create(PointerByReference var1, Pointer var2, Pointer var3);

    public int mpv_render_context_render(Pointer var1, Pointer var2);

    public void mpv_render_context_set_update_callback(Pointer var1, MpvRenderUpdateCallback var2, Pointer var3);

    public void mpv_render_context_free(Pointer var1);

    public long mpv_render_context_update(Pointer var1);

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b!\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010(\u001a\u0004\u0018\u00010)R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0086T\u00a2\u0006\u0002\n\u0000R\"\u0010,\u001a\u0004\u0018\u00010+2\b\u0010*\u001a\u0004\u0018\u00010+@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010.\u00a8\u0006/"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/LibMpv$Companion;", "", "<init>", "()V", "MPV_FORMAT_NONE", "", "MPV_FORMAT_STRING", "MPV_FORMAT_FLAG", "MPV_FORMAT_INT64", "MPV_FORMAT_DOUBLE", "MPV_FORMAT_NODE", "MPV_FORMAT_NODE_ARRAY", "MPV_FORMAT_NODE_MAP", "MPV_EVENT_NONE", "MPV_EVENT_SHUTDOWN", "MPV_EVENT_LOG_MESSAGE", "MPV_EVENT_GET_PROPERTY_REPLY", "MPV_EVENT_SET_PROPERTY_REPLY", "MPV_EVENT_COMMAND_REPLY", "MPV_EVENT_START_FILE", "MPV_EVENT_END_FILE", "MPV_EVENT_FILE_LOADED", "MPV_EVENT_IDLE", "MPV_EVENT_VIDEO_RECONFIG", "MPV_EVENT_SEEK", "MPV_EVENT_PLAYBACK_RESTART", "MPV_EVENT_PROPERTY_CHANGE", "MPV_RENDER_PARAM_INVALID", "MPV_RENDER_PARAM_API_TYPE", "MPV_RENDER_PARAM_OPENGL_INIT_PARAMS", "MPV_RENDER_PARAM_OPENGL_FBO", "MPV_RENDER_PARAM_FLIP_Y", "MPV_RENDER_PARAM_DEPTH", "MPV_RENDER_PARAM_ADVANCED_CONTROL", "MPV_RENDER_PARAM_SW_SIZE", "MPV_RENDER_PARAM_SW_FORMAT", "MPV_RENDER_PARAM_SW_STRIDE", "MPV_RENDER_PARAM_SW_POINTER", "MPV_RENDER_UPDATE_FRAME", "", "load", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/LibMpv;", "value", "", "lastLoadFailureMessage", "getLastLoadFailureMessage", "()Ljava/lang/String;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE;
        public static final int MPV_FORMAT_NONE = 0;
        public static final int MPV_FORMAT_STRING = 1;
        public static final int MPV_FORMAT_FLAG = 3;
        public static final int MPV_FORMAT_INT64 = 4;
        public static final int MPV_FORMAT_DOUBLE = 5;
        public static final int MPV_FORMAT_NODE = 6;
        public static final int MPV_FORMAT_NODE_ARRAY = 7;
        public static final int MPV_FORMAT_NODE_MAP = 8;
        public static final int MPV_EVENT_NONE = 0;
        public static final int MPV_EVENT_SHUTDOWN = 1;
        public static final int MPV_EVENT_LOG_MESSAGE = 2;
        public static final int MPV_EVENT_GET_PROPERTY_REPLY = 3;
        public static final int MPV_EVENT_SET_PROPERTY_REPLY = 4;
        public static final int MPV_EVENT_COMMAND_REPLY = 5;
        public static final int MPV_EVENT_START_FILE = 6;
        public static final int MPV_EVENT_END_FILE = 7;
        public static final int MPV_EVENT_FILE_LOADED = 8;
        public static final int MPV_EVENT_IDLE = 11;
        public static final int MPV_EVENT_VIDEO_RECONFIG = 17;
        public static final int MPV_EVENT_SEEK = 20;
        public static final int MPV_EVENT_PLAYBACK_RESTART = 21;
        public static final int MPV_EVENT_PROPERTY_CHANGE = 22;
        public static final int MPV_RENDER_PARAM_INVALID = 0;
        public static final int MPV_RENDER_PARAM_API_TYPE = 1;
        public static final int MPV_RENDER_PARAM_OPENGL_INIT_PARAMS = 2;
        public static final int MPV_RENDER_PARAM_OPENGL_FBO = 3;
        public static final int MPV_RENDER_PARAM_FLIP_Y = 4;
        public static final int MPV_RENDER_PARAM_DEPTH = 5;
        public static final int MPV_RENDER_PARAM_ADVANCED_CONTROL = 10;
        public static final int MPV_RENDER_PARAM_SW_SIZE = 17;
        public static final int MPV_RENDER_PARAM_SW_FORMAT = 18;
        public static final int MPV_RENDER_PARAM_SW_STRIDE = 19;
        public static final int MPV_RENDER_PARAM_SW_POINTER = 20;
        public static final long MPV_RENDER_UPDATE_FRAME = 1L;
        private static volatile String lastLoadFailureMessage;

        private Companion() {
        }

        /*
         * WARNING - void declaration
         */
        public final LibMpv load() {
            LibMpv libMpv;
            DesktopNativeRuntime.Payload resolvedPayload = null;
            lastLoadFailureMessage = null;
            try {
                Object payload = DesktopNativeRuntime.INSTANCE.requirePayload();
                resolvedPayload = payload;
                NativeLibrary.addSearchPath((String)"mpv", (String)((DesktopNativeRuntime.Payload)payload).getDirectory().getAbsolutePath());
                NativeLibrary.addSearchPath((String)"libmpv-2", (String)((DesktopNativeRuntime.Payload)payload).getDirectory().getAbsolutePath());
                System.setProperty("jna.library.path", ((DesktopNativeRuntime.Payload)payload).getDirectory().getAbsolutePath());
                String cfr_ignored_0 = "[LibMpv] Using self-contained runtime: " + ((DesktopNativeRuntime.Payload)payload).getDirectory().getAbsolutePath();
                payload = (LibMpv)Native.load((String)((DesktopNativeRuntime.Payload)payload).getLibMpv().getAbsolutePath(), LibMpv.class);
            }
            catch (LinkageError error2) {
                lastLoadFailureMessage = DesktopNativeRuntime.INSTANCE.nativeLoadFailureMessage(resolvedPayload, error2);
                String cfr_ignored_1 = "[LibMpv] Failed to load: " + lastLoadFailureMessage;
                Object error2 = null;
            }
            catch (Exception e) {
                void var2_4;
                void var1_1;
                lastLoadFailureMessage = DesktopNativeRuntime.INSTANCE.nativeLoadFailureMessage((DesktopNativeRuntime.Payload)var1_1, (Throwable)var2_4);
                String cfr_ignored_2 = "[LibMpv] Failed to load: " + lastLoadFailureMessage;
                libMpv = null;
            }
            return libMpv;
        }

        public final String getLastLoadFailureMessage() {
            return lastLoadFailureMessage;
        }

        static {
            $$INSTANCE = new Companion();
        }
    }
}

