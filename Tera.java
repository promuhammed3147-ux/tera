/*
 * Decompiled with CFR 0.152.
 */
package jako;

import com.mojang.logging.LogUtils;
import jako.core.Core;
import jako.core.Managers;
import jako.core.hooks.ManagerShutdownHook;
import jako.core.hooks.ModuleShutdownHook;
import jako.core.manager.client.ModuleManager;
import jako.utility.render.Render2DEngine;
import java.awt.Color;
import java.lang.invoke.MethodHandles;
import meteordevelopment.orbit.EventBus;
import meteordevelopment.orbit.IEventBus;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.fabricmc.loader.api.metadata.ModMetadata;
import net.minecraft.class_2338;
import net.minecraft.class_310;
import org.slf4j.Logger;

public class Tera
implements ModInitializer {
    final public static ModMetadata MOD_META;
    final public static String MOD_ID = "tera";
    final public static String VERSION = "1.7b2407";
    public static String GITHUB_HASH;
    public static String BUILD_DATE;
    final public static Logger LOGGER;
    final public static Runtime RUNTIME;
    final public static IEventBus EVENT_BUS;
    public static String[] contributors;
    public static Color copy_color;
    public static KeyListening currentKeyListener;
    public static class_2338 gps_position;
    public static float TICK_TIMER;
    public static class_310 mc;
    public static long initTime;
    public static Core core;

    public void onInitialize() {
        mc = class_310.method_1551();
        initTime = System.currentTimeMillis();
        EVENT_BUS.registerLambdaFactory("jako", (lookupInMethod, klass) -> (MethodHandles.Lookup)lookupInMethod.invoke(null, klass, MethodHandles.lookup()));
        EVENT_BUS.subscribe(core);
        Managers.init();
        Managers.subscribe();
        Render2DEngine.initShaders();
        ModuleManager.rpc.startRpc();
        LOGGER.info("[Tera] Init time: {} ms.", (Object)(System.currentTimeMillis() - initTime));
        initTime = System.currentTimeMillis();
        RUNTIME.addShutdownHook(new ManagerShutdownHook());
        RUNTIME.addShutdownHook(new ModuleShutdownHook());
    }

    public static boolean isFuturePresent() {
        return FabricLoader.getInstance().getModContainer("future").isPresent();
    }

    static {
        GITHUB_HASH = "0";
        BUILD_DATE = "1 Jan 1970";
        LOGGER = LogUtils.getLogger();
        RUNTIME = Runtime.getRuntime();
        EVENT_BUS = new EventBus();
        contributors = new String[32];
        copy_color = new Color(-1);
        TICK_TIMER = 1.0f;
        core = new Core();
        MOD_META = ((ModContainer)FabricLoader.getInstance().getModContainer(MOD_ID).orElseThrow()).getMetadata();
    }

    public static enum KeyListening {
        ClickGui,
        Search,
        Sliders,
        Strings;

    }
}

