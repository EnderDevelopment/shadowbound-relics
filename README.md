# Shadowbound Relics Minecraft Plugin

Shadowbound Relics is a Minecraft plugin that adds three custom combat and stealth items: Hidden Potential, The Decay, and the Netherite Mace. The plugin provides custom item abilities, invisibility modes, wither attacks, dash movement, stealth effects, movement bonuses, safe-fall behavior, and teleportation.

## Install

1. Use a Minecraft server compatible with the Paper or Spigot 1.21 API.
2. Place the compiled plugin JAR in the server's `plugins` folder.
3. Restart the server.
4. Confirm that Shadowbound Relics loads without errors in the server console.

## Use

Players can obtain the custom items with these commands:

- `/givehiddenpotential`
- `/givedecay`
- `/givemace`

Hidden Potential:

1. Hold Hidden Potential in the main hand.
2. Interact with the item to cycle through its three stored modes.
3. Mode 0 turns player invisibility off.
4. Mode 1 makes the player invisible.
5. Mode 2 also makes the player invisible. Armor and tool invisibility are not implemented in the current version.
6. The invisibility state remains active after the item is moved out of the main hand until another mode is selected.

The Decay:

1. Hold The Decay diamond sword.
2. Attack a player to apply Wither for 15 seconds.
3. Interact while holding the sword to dash forward.
4. The dash has a five-second cooldown.
5. The sword is created with Sharpness V.

Netherite Mace:

1. Hold the Netherite Mace, which is implemented as a netherite axe.
2. Holding it applies a movement-speed increase and modifies fall-distance handling.
3. Landing a hit while holding it applies Invisibility for three seconds.
4. Sneak on the ground while holding it to teleport five blocks in the direction you are looking.
5. The ground teleport has a five-second cooldown.

The requested midair Void Ambush ability, armor and tool invisibility, nametag hiding, chat-name removal, and tab-list removal are not implemented in the current source.

---

More Minecraft plugin projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/139c1cdc-c30a-445d-99e0-a40edb37d425?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=139c1cdc-c30a-445d-99e0-a40edb37d425
