package com.fever.visual;

import com.fever.visual.config.ConfigManager;
import com.fever.visual.gui.ClickGUI;
import com.fever.visual.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import org.lwjgl.glfw.GLFW;

public class FeverVisualClient implements ClientModInitializer {
    public static final String MOD_ID = "fever-visual";
    
    private static ModuleManager moduleManager;
    private static ConfigManager configManager;
    private static ClickGUI clickGUI;
    
    public static KeyBinding openGuiKey;

    @Override
    public void onInitializeClient() {
        // 1. Initialize Modules first
        moduleManager = new ModuleManager();
        moduleManager.initialize();
        
        // 2. Load Config
        config
