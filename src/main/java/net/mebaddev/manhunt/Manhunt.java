package net.mebaddev.manhunt;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.ResourceArgument;
import net.minecraft.commands.synchronization.SuggestionProviders;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;

public class Manhunt implements ModInitializer {
	public static final String MOD_ID = "manhunt";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
			dispatcher.register(Commands.literal("command_with_suggestions").then(
					Commands.argument("action", StringArgumentType.string()).suggests(new ManhuntSuggestionProvider()).executes(context -> {
						String action = StringArgumentType.getString(context, "action");
						switch (action) {
							case "about":
								// TODO: make actual about info
								context.getSource().sendSuccess(() -> Component.literal("about awa"), false);
								break;
							case "config":
								break;
							case "start":
								break;
							case "pause":
								break;
							case "stop":
								break;
							default:
								context.getSource().sendFailure(Component.literal("Unknown action: " + action + ". Check about for a list of valid commands"));
								return 0;
						}
						return 1;
					})));
		});
	}
}