package eu.pb4.styledsidebars;

import net.fabricmc.fabric.api.permission.v1.PermissionPredicates;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.resources.Identifier;
import net.minecraft.server.permissions.PermissionLevel;

import java.util.function.Predicate;

/**
 * Temporary wrapper for permission checks, targets yet to be merged fabric-permission-api-v1, making the mod support it before it's finalized.
 * Also contains a fallback when it's not present or it changes and fails to adapt.
 */
public class FabricPermissionBridge {


    public static Predicate<CommandSourceStack> require(Identifier permission, PermissionLevel level) {
        return PermissionPredicates.require(permission, level);
    }

    public static Predicate<CommandSourceStack> require(Identifier permission, boolean def) {
        return PermissionPredicates.require(permission, def);
    }
}