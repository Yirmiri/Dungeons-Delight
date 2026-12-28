package net.yirmiri.dungeonsdelight.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.yirmiri.dungeonsdelight.core.init.DDDamageTypes;
import net.yirmiri.dungeonsdelight.core.registry.*;

import java.util.function.Supplier;

public class DDLangProvider extends FabricLanguageProvider {
    public DDLangProvider(FabricDataOutput dataOutput) {
        super(dataOutput);
    }

    @Override
    public void generateTranslations(TranslationBuilder build) {
        //-------------------------MISC-------------------------
        build.add("itemgroup.dungeonsdelight", "Dungeon's Delight");
        build.add("itemgroup.dungeonsdelight_integration", "Dungeon's Delight Integration");
        build.add("item.dungeonsdelight.music_disc_malady.desc", "Artyrian - Malady");
        build.add("item.dungeonsdelight.music_disc_malady_b_side.desc", "Artyrian - Malady (B-Side)");
        build.add("item.dungeonsdelight.music_disc_macabre.desc", "SuperSMZ - Macabre");
        build.add("resourcepacks.dungeonsdelight.dungeonsdelight_classic.title", "Dungeon's Delight Classic");
        build.add("resourcepacks.dungeonsdelight.dungeonsdelight_classic.desc", "The original textures of Dungeon's Delight.");
        build.add("resourcepacks.dungeonsdelight.dungeonsdelight_vanilla_overrides.title", "Dungeon's Delight Retextures");
        build.add("resourcepacks.dungeonsdelight.dungeonsdelight_vanilla_overrides.desc", "The tweaked vanilla textures of Dungeon's Delight.");
        build.add("container.dungeonsdelight.monster_pot", "Monster Pot");
        build.add("tooltip.container.dungeonsdelight.heated", "Heated by living heat source");
        build.add("tooltip.container.dungeonsdelight.not_heated", "Requires a living heat source");
        build.add("tooltip.container.dungeonsdelight.bowl_slot", "Add container item");
        build.add("gui.recipebook.dungeonsdelight.toggleRecipes.monsterpot", "Showing Cookable");

        //-------------------------TOOLTIPS-------------------------
        build.add("tooltip.dungeonsdelight.grate.desc1", "Interact with Item:");
        build.add("tooltip.dungeonsdelight.grate.desc2", "Sets Item Displayed");
        build.add("tooltip.dungeonsdelight.detection_range", "Detection Range");
        build.add("tooltip.dungeonsdelight.homeward.no_spawn", "You have no homeward point or it was obstructed");
        build.add("tooltip.dungeonsdelight.homeward.no_spawn_point_in_dimension", "Must be in dimension of homeward point");
        build.add("tooltip.dungeonsdelight.homeward.bound", "Homeward point set");
        build.add("tooltip.dungeonsdelight.homeward.empty_or_no_pearl", "Homeward point is missing an ender pearl to teleport to");
        build.add("tooltip.dungeonsdelight.homeward.missing_telepotage", "The position you're attempting to homeward to is not a Telepotage Cauldron");
        build.add("tooltip.dungeonsdelight.when_consumed", "When Consumed:");
        build.add("tooltip.dungeonsdelight.effect.cleanse_effects", "Cleanses active effects");
        build.add("tooltip.dungeonsdelight.effect.cleanse_poison", "Cleanses Poison");
        build.add("tooltip.dungeonsdelight.effect.random_teleport", "Randomly teleports user");
        build.add("tooltip.dungeonsdelight.effect.raw_creeper", "Explodes and leaks active effects");
        build.add("tooltip.dungeonsdelight.effect.chance_to_not_consume", "chance to not consume");
        build.add("tooltip.dungeonsdelight.effect.chance_to_echo_blast_1", "chance to conjure small Echo Blast");
        build.add("tooltip.dungeonsdelight.effect.chance_to_echo_blast_2", "chance to conjure sizeable Echo Blast");
        build.add("tooltip.dungeonsdelight.effect.chance_to_echo_blast_3", "chance to conjure large Echo Blast");
        build.add("tooltip.dungeonsdelight.effect.echo_blast_1", "Conjures small Echo Blast");
        build.add("tooltip.dungeonsdelight.effect.echo_blast_2", "Conjures sizeable Echo Blast");
        build.add("tooltip.dungeonsdelight.effect.echo_blast_3", "Conjures large Echo Blast");
        build.add("tooltip.dungeonsdelight.effect.monsterize_bad_omen", "Monsterizes Bad Omen");
        build.add("tooltip.dungeonsdelight.effect.homeward_teleport", "Teleports user to Homeward Point");
        build.add("tooltip.dungeonsdelight.effect.homeward_bound", "Homeward Point found");
        build.add("tooltip.dungeonsdelight.effect.homeward_unbound", "Homeward Point not found");
        build.add("tooltip.dungeonsdelight.effect.random_increase_amplifier", "+1 random effect amplifier");
        build.add("tooltip.dungeonsdelight.effect.random_increase_duration", "+100% random effect duration");
        build.add("tooltip.dungeonsdelight.effect.random_decrease_amplifier", "-1 random effect amplifier");
        build.add("tooltip.dungeonsdelight.effect.random_decrease_duration", "0.5x random effect duration");
        build.add("tooltip.dungeonsdelight.effect.reduce_hunger", "Reduces hunger");
        build.add("tooltip.dungeonsdelight.effect.unknown_effect", "Unknown Effect (?:??)");
        build.add("tooltip.dungeonsdelight.effect.fake_tenacity", "Tenacity");
        build.add("tooltip.dungeonsdelight.effect.vexing_fangs", "Conjures Vexing Fangs");
        build.add("tooltip.dungeonsdelight.when_thrown", "When Thrown:");
        build.add("tooltip.dungeonsdelight.effect.rot_crops", "Putrefies crops");

        //-------------------------BLOCKS-------------------------
        addWithYT(build, DDBlocks.MONSTERRA.get(), "Monsterra", "Mud that has been 'fertilized' to allow putrid flora to grow, requires water within 4 blocks and will burn while in sunlight");
        addWithYT(build, DDBlocks.WORMOUTH.get(), "Wormouth",  "It feels like it's tasting you as you grasp it in your hand");
        addWithYT(build, DDBlocks.WORMROOT_STALK.get(), "Wormroot Stalk",  "It feels like it's creeping around you as you grasp it in your hand");
        addWithYT(build, DDBlocks.WORMWOOD_PLANKS.get(), "Wormwood Planks", "Peculiar planks constructed from wormroots");
        addWithYT(build, DDBlocks.WORMWOOD_MOSAIC.get(), "Wormwood Mosaic", "Peculiar planks that have been finely chiseled");
        addWithYT(build, DDBlocks.WORMWOOD_STAIRS.get(), "Wormwood Stairs", "Sinister stairs constructed from wormroots");
        addWithYT(build, DDBlocks.WORMWOOD_MOSAIC_STAIRS.get(), "Wormwood Mosaic Stairs", "Sinister stairs constructed from wormwood mosaic");
        addWithYT(build, DDBlocks.WORMWOOD_SLAB.get(), "Wormwood Slab", "Insidious slabs constructed from wormroots");
        addWithYT(build, DDBlocks.WORMWOOD_MOSAIC_SLAB.get(), "Wormwood Mosaic Slab", "Insidious slabs constructed from wormwood mosaic");
        addWithYT(build, DDBlocks.WORMWOOD_FENCE.get(), "Wormwood Fence", "To keep THEM out or to keep you in...");
        addWithYT(build, DDBlocks.WORMWOOD_FENCE_GATE.get(), "Wormwood Fence Gate", "Can be opened, but who would want to do that...");
        addWithYT(build, DDBlocks.WORMWOOD_DOOR.get(), "Wormwood Door", "When a house is both hungry and awake, every room becomes a mouth...");
        addWithYT(build, DDBlocks.WORMWOOD_TRAPDOOR.get(), "Wormwood Trapdoor", "This sinister smirk seems to be beckoning you into a trap");
        addWithYT(build, DDBlocks.WORMWOOD_BUTTON.get(), "Wormwood Button", "Can be pushed by players, arrows, and tridents, stays pushed for longer the darker it is");
        addWithYT(build, DDBlocks.WORMWOOD_PRESSURE_PLATE.get(), "Wormwood Pressure Plate", "Produces a redstone signal when ANY entity makes contact with it");
        addWithYT(build, DDBlocks.WORMROOT_TENDRILS.get(), "Wormroot Tendrils", "It feels like it's wrapping around you as you grasp it in your hand");
        addWithYT(build, DDBlocks.WORMROOTS_BLOCK.get(), "Block of Wormroots", "Wormroots compacted into a block");
        addWithYT(build, DDBlocks.STAINED_SCRAP_BLOCK.get(), "Block of Stained Scrap", "A metal block constructed from a collection of stained scrap");
        addWithYT(build, DDBlocks.CHISELED_STAINED_SCRAP.get(), "Chiseled Stained Scrap", "A metal block that has been engraved");
        addWithYT(build, DDBlocks.STAINED_SCRAP_PILLAR.get(), "Stained Scrap Pillar", "Metal that has been carved and filled with strange pink gems");
        addWithYT(build, DDBlocks.STAINED_SCRAP_DOOR.get(), "Stained Scrap Door", "A menacing skull that awaits those that pass...");
        addWithYT(build, DDBlocks.STAINED_SCRAP_TRAPDOOR.get(), "Stained Scrap Trapdoor", "This is just screaming to lead to a trap...");
        addWithYT(build, DDBlocks.STAINED_LANTERN.get(), "Stained Lantern", "Not to be confused with Living Lanterns!");
        addWithYT(build, DDBlocks.STAINED_SCRAP_BARS.get(), "Stained Scrap Bars", "Metal bars constructed from stained scrap, prevents jumping or climbing over");
        addWithYT(build, DDBlocks.STAINED_SCRAP_GATE.get(), "Stained Scrap Gate", "A metal gate constructed from stained scrap, prevents jumping or climbing over");
        addWithYT(build, DDBlocks.CUT_STAINED_SCRAP.get(), "Cut Stained Scrap", "A stained scrap block that has been cut into tiles");
        addWithYT(build, DDBlocks.CUT_STAINED_SCRAP_STAIRS.get(), "Cut Stained Scrap Stairs", "Metallic stairs constructed from stained scrap");
        addWithYT(build, DDBlocks.CUT_STAINED_SCRAP_SLAB.get(), "Cut Stained Scrap Slab", "Metallic slabs constructed from stained scrap");
        addWithYT(build, DDBlocks.STAINED_SCRAP_GRATE.get(), "Stained Scrap Grate", "A metallic grate constructed from stained scrap that allows items to pass through it - isn't that great?");
        addWithYT(build, DDBlocks.STAINED_SCRAP_CHAIN.get(), "Stained Scrap Chain", "Heavy metal that hangs");
        build.add(DDBlocks.BLEETS.get(), "Bleets");
        addWithYT(build, DDBlocks.MONSTER_POT.get(), "Monster Pot", "A sinister cooking station that uses the essence of life to cook delicacies");
        addWithYT(build, DDBlocks.DUNGEON_STOVE.get(), "Dungeon Stove", "A sinister grin to stare at you while it heats stuff using living essence");
        addWithYT(build, DDBlocks.WORMWOOD_CLEAVING_BOARD.get(), "Wormwood Cleaving Board", "Not to be confused with a cutting board");
        addWithYT(build, DDBlocks.BAMBOO_CLEAVING_BOARD.get(), "Bamboo Cleaving Board", "Not to be confused with a cutting board");
        addWithYT(build, DDBlocks.ROTTEN_FLESH_BLOCK.get(), "Block of Rotten Flesh", "A foul block constructed from a collection of rotten flesh");
        addWithYT(build, DDBlocks.SCULK_MAYONNAISE_BLOCK.get(), "Block of Sculk Mayonnaise", "A cubic meter of goopy mayonnaise");
        addWithYT(build, DDBlocks.EMBEDDED_EGGS.get(), "Heap of Embedded Eggs", "A heap of eggs that when left to fester will become a perfect vessel for souls");
        addWithYT(build, DDBlocks.GUNK_BLOCK.get(), "Block of Gunk", "Gunk that has been compacted, it still wriggles slowly...");
        addWithYT(build, DDBlocks.TELEPOTAGE_BLOCK.get(), "Cauldron of Telepotage", "Can set a homeward when interacted with telepotage");
        addWithYT(build, DDBlocks.ROTTEN_SPAWNER.get(), "Rotten Spawner", "\"When life seeps into an organism without sentience what happens...?\"");
        addWithYT(build, DDBlocks.COBBLED_BRICKS.get(), "Cobbled Bricks", "Cobblestone and cobbled deepslate compacted into bricks");
        addWithYT(build, DDBlocks.COBBLED_BRICK_STAIRS.get(), "Cobbled Brick Stairs", "Cobbled stairs constructed from cobblestone and cobbled deepslate");
        addWithYT(build, DDBlocks.COBBLED_BRICK_SLAB.get(), "Cobbled Brick Slab", "Cobbled slabs constructed from cobblestone and cobbled deepslate");
        addWithYT(build, DDBlocks.COBBLED_BRICK_WALL.get(), "Cobbled Brick Wall", "A cobbled wall that can connect to other walls, too high to jump over");
        addWithYT(build, DDBlocks.MOSSY_COBBLED_BRICKS.get(), "Mossy Cobbled Bricks", "Cobblestone and cobbled deepslate that has been stacked together");
        addWithYT(build, DDBlocks.MOSSY_COBBLED_BRICK_STAIRS.get(), "Mossy Cobbled Brick Stairs", "Cobbled stairs constructed from cobblestone and cobbled deepslate");
        addWithYT(build, DDBlocks.MOSSY_COBBLED_BRICK_SLAB.get(), "Mossy Cobbled Brick Slab", "Cobbled slabs constructed from cobblestone and cobbled deepslate");
        addWithYT(build, DDBlocks.MOSSY_COBBLED_BRICK_WALL.get(), "Mossy Cobbled Brick Wall", "A cobbled wall that can connect to other walls, too high to jump over");
        addWithYT(build, DDBlocks.ROOTED_COBBLED_BRICKS.get(), "Rooted Cobbled Bricks", "Cobblestone and cobbled deepslate that has been stacked together");
        addWithYT(build, DDBlocks.ROOTED_COBBLED_BRICK_STAIRS.get(), "Rooted Cobbled Brick Stairs", "Cobbled stairs constructed from cobblestone and cobbled deepslate");
        addWithYT(build, DDBlocks.ROOTED_COBBLED_BRICK_SLAB.get(), "Rooted Cobbled Brick Slab", "Cobbled slabs constructed from cobblestone and cobbled deepslate");
        addWithYT(build, DDBlocks.ROOTED_COBBLED_BRICK_WALL.get(), "Rooted Cobbled Brick Wall", "A cobbled wall that can connect to other walls, too high to jump over");
        addWithYT(build, DDBlocks.ROOTED_COBBLESTONE.get(), "Rooted Cobblestone", "Cobblestone infested with wormroot");
        addWithYT(build, DDBlocks.ROOTED_COBBLESTONE_STAIRS.get(), "Rooted Cobblestone Stairs", "Rooted stairs constructed from rooted cobblestone");
        addWithYT(build, DDBlocks.ROOTED_COBBLESTONE_SLAB.get(), "Rooted Cobblestone Slab", "Rooted slabs constructed from rooted cobblestone");
        addWithYT(build, DDBlocks.ROOTED_COBBLESTONE_WALL.get(), "Rooted Cobblestone Wall", "A rooted wall that can connect to other walls, too high to jump over");
        addWithYT(build, DDBlocks.CRACKED_COBBLED_BRICKS.get(), "Cracked Cobbled Bricks", "Cobbled bricks that took a beating");
        addWithYT(build, DDBlocks.COBBLED_TILES.get(), "Cobbled Tiles", "Cobblestone and cobbled deepslate compacted into tiles");
        addWithYT(build, DDBlocks.COBBLED_TILE_STAIRS.get(), "Cobbled Tile Stairs", "Cobbled stairs constructed from cobblestone and cobbled deepslate");
        addWithYT(build, DDBlocks.COBBLED_TILE_SLAB.get(), "Cobbled Tile Slab", "Cobbled slabs constructed from cobblestone and cobbled deepslate");
        addWithYT(build, DDBlocks.SPIKE_TRAP.get(), "Spike Trap", "A collection of sharpened wormroots used for impaling");
        addWithYT(build, DDBlocks.LIVING_CAMPFIRE.get(), "Living Campfire", "Life swirls around the campfire, knowledge can be stored inside");
        addWithYT(build, DDBlocks.LIVING_CANDLE.get(), "Living Candle", "Gunk trickles down the candle");
        addWithYT(build, DDBlocks.LIVING_LANTERN.get(), "Living Lantern", "The chain that can hold this lantern can vary based on context");
        addWithYT(build, DDBlocks.CHISELED_COBBLE.get(), "Chiseled Cobble", "Cobbled bricks that have been carved into many varying patterns");
        //addWithYT(build, DDBlocks.ENAMELED_GLASS.get(), "Enameled Glass", "It depicts two different essences combining into a new form while being surrounded by evil");
        addWithYT(build, DDBlocks.ENDELVE_BLOCK.get(), "Block of Endelve", "Endelves that has been compacted into a crate for mass storage");
        addWithYT(build, DDBlocks.MANALLIUM_BLOCK.get(), "Block of Manallium", "Manalliums that has been compacted into a crate for mass storage");
        addWithYT(build, DDBlocks.BLEET_BLOCK.get(), "Block of Bleet", "Bleets that has been compacted into a crate for mass storage");
        addWithYT(build, DDBlocks.ROTBULB_BLOCK.get(), "Block of Rotbulb", "Rotbulbs that has been compacted into a crate for mass storage");
        addWithYT(build, DDBlocks.POISONOUS_POTATO_BLOCK.get(), "Block of Poisonous Potatoes", "Poisonous potatoes that has been compacted into a crate for mass storage");
        addWithYT(build, DDBlocks.BONES_BLOCK.get(), "Block of Bones", "Not to be confused with bone block");
        addWithYT(build, DDBlocks.SOUL_PEPPER_BLOCK.get(), "Block of Soul Pepper", "Soul Peppers that has been compacted into a crate for mass storage");
        addWithYT(build, DDBlocks.SILVERFISH_ABDOMEN_BLOCK.get(), "Block of Silverfish Abdomen", "Silverfish abdomens that have been compacted into a very questionable block");
        addWithYT(build, DDBlocks.SPIDER_MEAT_BLOCK.get(), "Block of Spider Meat", "Spider Meat that has been compacted into a very questionable block");
        addWithYT(build, DDBlocks.CREEPERILLA_BLOCK.get(), "Block of Creeperilla", "Creeperilla that has been compacted into a bushy block");


        //-------------------------ITEMS-------------------------
        addWithYT(build, DDItems.LOGO_ITEM.get(), "Logo Item", "you probably aren't meant to have this");
        addWithYT(build, DDItems.MUSIC_DISC_MALADY.get(), "Music Disc", "Can be inserted into a jukebox to play horrifying tunes");
        addWithYT(build, DDItems.MUSIC_DISC_MALADY_B_SIDE.get(), "Music Disc", "Can be inserted into a jukebox to play even more horrifying tunes - thanks for playing Dungeon's Delight. :)");
        addWithYT(build, DDItems.MUSIC_DISC_MACABRE.get(), "Music Disc", "Can be inserted into a jukebox to play spooky tunes");
        addWithYT(build, DDItems.GLUTTONY_POTTERY_SHERD.get(), "Gluttony Pottery Sherd", "\"It does what it do!\"");
        addWithYT(build, DDItems.WOODEN_CLEAVER.get(), "Wooden Cleaver", "A crude wooden blade, time to slice and dice!");
        addWithYT(build, DDItems.STONE_CLEAVER.get(), "Stone Cleaver", "A tough stone blade, time to slice and dice!");
        addWithYT(build, DDItems.IRON_CLEAVER.get(), "Iron Cleaver", "A strong iron blade, time to slice and dice!");
        addWithYT(build, DDItems.GOLDEN_CLEAVER.get(), "Golden Cleaver", "A hasty golden blade, time to slice and dice!");
        addWithYT(build, DDItems.DIAMOND_CLEAVER.get(), "Diamond Cleaver", "A shimmering diamond blade, time to slice and dice!");
        addWithYT(build, DDItems.NETHERITE_CLEAVER.get(), "Netherite Cleaver", "A durable netherite blade, time to slice and dice!");
        addWithYT(build, DDItems.SPIDER_MEAT.get(), "Raw Spider Meat", "A raw chunk of spider, probably will make you sick");
        addWithYT(build, DDItems.COOKED_SPIDER_MEAT.get(), "Cooked Spider Meat", "Vague hint of acidity, slight hint of crab, and a big chunk of charcoal");
        addWithYT(build, DDItems.STAINED_SCRAP.get(), "Stained Scrap", "A cold slice of metal that has the ability to conduct living essence");
        addWithYT(build, DDItems.STAINED_SCRAP_FRAGMENT.get(), "Stained Scrap Fragment", "A fragment with a weak life conduction");
        addWithYT(build, DDItems.CREEPERILLA.get(), "Creeperilla", "A crunchy leaf-like plant filled with gunpowder, be careful with how you cut");
        addWithYT(build, DDItems.CREEPERILLA_SQUIB.get(), "Creeperilla Squib", "Why are you wasting your time reading this...");
        addWithYT(build, DDItems.ROTTEN_TRIPE.get(), "Rotten Tripe", "Rotten flesh that has been trimmed of the most unsafe spots");
        addWithYT(build, DDItems.SLIME_NOODLES.get(), "Slime Noodles", "Slippery noodles that almost snake and move on their own");
        addWithYT(build, DDItems.MAGMARONI.get(), "Magmaroni", "Hecco's favorite!!!");
        addWithYT(build, DDItems.GHAST_TENTACLE.get(), "Ghast Tentacle", "A slimy limb cut straight from a Ghast, hope you don't mind the texture of suction cups");
        addWithYT(build, DDItems.SILVERFISH_ABDOMEN.get(), "Silverfish Abdomen", "Protein rich with minerals to burrow your face into");
        addWithYT(build, DDItems.SNIFFER_SHANK.get(), "Raw Sniffer Shank", "Only a monster would consume such a joyful creature");
        addWithYT(build, DDItems.COOKED_SNIFFER_SHANK.get(), "Cooked Sniffer Shank", "The cooked leg of a once joyful creature");
        addWithYT(build, DDItems.BLEET.get(), "Bleet", "A sanguine beet-like fruit that pulses slowly in your hands");
        addWithYT(build, DDItems.BLEET_SEEDS.get(), "Bleet Seeds", "When planted they will grow into a bleet crop");
        addWithYT(build, DDItems.ENDELVE.get(), "Endelve", "A rotten leafy vegetable that provides many health benefits to your diet");
        addWithYT(build, DDItems.MANALLIUM.get(), "Manallium", "A rotting flower-like vegetable that grows it's roots in eerie shapes");
        addWithYT(build, DDItems.ROTBULB.get(), "Rotbulb", "A starchy root vegetable that when bitten is like biting into a sack of fetid wax");
        addWithYT(build, DDItems.GUNK.get(), "Gunk", "The purest form of disgust localized within your hands");
        addWithYT(build, DDItems.AMETHYST_ROCK_CANDY.get(), "Amethyst Rock Candy", "Abigail's favorite treat! Can be used on small mobs to imprison them");
        addWithYT(build, DDItems.CANDIED_SILVERFISH_SUCKER.get(), "Candied Silverfish Sucker", "Edible pest control");
        addWithYT(build, DDItems.CANDIED_VEX_SUCKER.get(), "Candied Vex Sucker", "An even sweeter revenge");
        addWithYT(build, DDItems.CANDIED_ENDERMITE_SUCKER.get(), "Candied Endermite Sucker", "It desperately tries to teleport await to no avail");
        addWithYT(build, DDItems.GHOULASH.get(), "Ghoulash", "The most approachable of monster delights");
        addWithYT(build, DDItems.SPIDER_TANGHULU.get(), "Spider Tanghulu", "You feel an evil presence watching you...");
        addWithYT(build, DDItems.FOUL_SKEWER.get(), "Foul Skewer", "Foul flesh hangs flimsily onto the bone");
        addWithYT(build, DDItems.SALMAGUNDI.get(), "Salmagundi", "A violent mixture of various spider guts");
        addWithYT(build, DDItems.SILVERFISH_FRIED_RICE.get(), "Silverfish Fried Rice", "It did what now!?");
        addWithYT(build, DDItems.GUNPOWDER_BAKED_ARACHNID.get(), "Gunpowder Baked Arachnid", "Rice was out of stock so gunpowder was the next best option...");
        addWithYT(build, DDItems.BLACK_APPLE.get(), "Foul Apple", "Foul repulsion.");
        addWithYT(build, DDItems.CAMEL_HUSK_SPAWN_EGG.get(), "Camel Husk Spawn Egg", "A camel that succumbed a terrible fate");
        addWithYT(build, DDItems.SPIDER_EXTRACT.get(), "Spider Extract", "Don't ask where it comes from.");
        addWithYT(build, DDItems.DYNAMITE_ROLL.get(), "Dynamite Roll", "An explosive range of tastes that will surely keep you busy elsewhere...");
        addWithYT(build, DDItems.SPIDER_PIE.get(), "Spider Pie", "Natural sweeteners");
        addWithYT(build, DDItems.SLICORICE.get(), "Slicorice", "Rawboy");
        addWithYT(build, DDItems.GHAST_ROLL.get(), "Ghast Roll", "A delicious mixture of ghast and flesh");
        addWithYT(build, DDItems.GHAST_CALAMARI.get(), "Ghast Calamari", "If it weren't for the ring shape it would slip out your hands");
        addWithYT(build, DDItems.COOKED_GHAST_CALAMARI.get(), "Fried Ghast Calamari", "Basically knockoff onion rings");
        addWithYT(build, DDItems.TELEPOTAGE.get(), "Telepotage", "Teleports the user to their homeward position if not damaged before homeward expires");
        addWithYT(build, DDItems.SCULK_POLYP.get(), "Sculk Polyp", "Spirit essence floats around within");
        addWithYT(build, DDItems.ANCIENT_EGG.get(), "Ancient Egg", "An unborn delicacy");
        addWithYT(build, DDItems.CLEAVED_ANCIENT_EGG.get(), "Cleaved Ancient Egg", "An ancient egg pierced straight through it’s leathery skin");
        addWithYT(build, DDItems.SCULK_MAYONNAISE.get(), "Sculk Mayonnaise", "You either love it or you hate it");
        addWithYT(build, DDItems.SCULK_APPLE.get(), "Sculk Apple", "...and my sculk armor and my sculk sword for my sculk dimension");
        addWithYT(build, DDItems.LIVING_TORCH.get(), "Living Torch", "Life essence keeps the flame ablaze");
        addWithYT(build, DDItems.EGGNOG.get(), "Eggnog", "A soulful treat for winter nights");
        addWithYT(build, DDItems.TARO_MILK_TEA.get(), "Taro Milk Tea", "The milk and sugar's taste seems to cancel out the spoiled rot");
        addWithYT(build, DDItems.BUBBLE_EYE_TEA.get(), "Bubble Eye Tea", "Can you pop them all?");
        addWithYT(build, DDItems.BUBBLEGUNK.get(), "Bubblegunk", "I have come to chew bubblegunk and kick cubes. And I'm all out of bubblegunk.");
        addWithYT(build, DDItems.ROTBULB_SEEDS.get(), "Rotbulb Seeds", "When planted they will grow into a rotbulb crop");
        addWithYT(build, DDItems.WILD_ROTBULB.get(), "Wild Rotbulb", "Rotbulb that has bloomed on it's own in the wild");
        addWithYT(build, DDItems.RANCID_REDUCTION.get(), "Rancid Reduction", "A little bottle of rot that emits a foul smell.");
        addWithYT(build, DDItems.MONSTER_YAM_SPAWN_EGG.get(), "Monster Yam Spawn Egg", "A flower that became stained with the life essence of a monster");
        addWithYT(build, DDItems.SOUL_PEPPER.get(), "Soul Pepper", "Averaging around 6.66 million Scoville Heat Units, it will physically try to steal your life");
        addWithYT(build, DDItems.SOUL_PEPPER_SEEDS.get(), "Soul Pepper Seeds", "When planted they will grow into a soul pepper crop");
        addWithYT(build, DDBlocks.WILD_ENDELVES.get(), "Wild Endelves", "Endelve that has bloomed on it's own in the wild");
        addWithYT(build, DDBlocks.WILD_BLEETS.get(), "Wild Bleets", "Bleet that has bloomed on it's own in the wild");
        addWithYT(build, DDBlocks.WILD_MANALLIUMS.get(), "Wild Manalliums", "Manallium that has bloomed on it's own in the wild");
        //addWithYT(build, DDItems.TREASURE_BUG_SPAWN_EGG.get(), "Treasure Bug Spawn Egg", "It is unknown whether the bug or the treasure came first");
        addWithYT(build, DDItems.TREASURE_BUG_ABDOMEN.get(), "Treasure Bug Abdomen", "An (au)some treat to enjoy while dungeoneering");
        addWithYT(build, DDItems.ROT_AND_STEEL.get(), "Rot and Steel", "Remnants of living essence is attracted towards the stained scrap");
        addWithYT(build, DDItems.MONSTER_BURGER.get(), "Monster Burger", "Every sin, disease, and unhealthy treat, merged together between two slices of bread...");
        addWithYT(build, DDItems.POMACE.get(), "Pomace", "A pulpy, sticky residue cocktail that can be thrown for rotten leftovers");
        addWithYT(build, DDItems.GRENADEDINE.get(), "Grenadedine", "An appetizing syrup cocktail that can be thrown for fruit leftovers");
        addWithYT(build, DDItems.COCKTAIL_OF_DEAD.get(), "Cocktail of Dead", "A cocktail of souls that can be thrown for Nether leftovers");
        addWithYT(build, DDItems.STAINED_ATRIUM.get(), "Stained Atrium", "A cold center piece of some scrapped down contraption, it's shaped like a skull");
        addWithYT(build, DDItems.HAND_PIE.get(), "Hand Pie", "A flaky finger food with a foul interior");
        addWithYT(build, DDItems.FOUL_FEAST.get(), "Foul Feast", "It's too gross to even look at. A bizarre smell issues forth from this heap. Eating it won't hurt you though... probably.");
        addWithYT(build, DDItems.COB_SALAD.get(), "Cob Salad", "Take a bite and try to pull the string as far as you can before snapping it");
        addWithYT(build, DDItems.TEARAMISU.get(), "Tearamisu", "A delicious treat that makes you feel full but doesn't really satiate much");
        addWithYT(build, DDItems.PUTRESCE_BUCKET.get(), "Putresce Bucket", "A liquid that attracts the undead and rot to those who enter it");

        //-------------------------ENTITIES-------------------------
        build.add("entity.dungeonsdelight.cleaver", "Cleaver");
        build.add("entity.dungeonsdelight.echo_blast", "Echo Blast");
        build.add("entity.dungeonsdelight.camel_husk", "Camel Husk");
        build.add("entity.dungeonsdelight.vexing_fangs", "Vexing Fangs");
        build.add("entity.dungeonsdelight.rancid_reduction", "Rancid Reduction");
        build.add("entity.dungeonsdelight.ancient_egg", "Ancient Egg");
        build.add("entity.dungeonsdelight.creeperilla_squib", "Creeperilla Squib");
        build.add("entity.dungeonsdelight.monster_yam", "Monster Yam");
        build.add("entity.dungeonsdelight.leftovers", "Leftovers");
        build.add("entity.dungeonsdelight.cocktail", "Cocktail");

        //-------------------------ATTRIBUTES-------------------------
        build.add("attribute.dungeonsdelight.throwing_range", "Throwing Range");
        build.add("attribute.dungeonsdelight.charge_multiplier", "Charge Multiplier");
        build.add("attribute.dungeonsdelight.air_control", "Air Control");

        //-------------------------EFFECTS-------------------------
        build.add(DDEffects.RAVENOUS_RUSH.get(), "Ravenous Rush");
        build.add(DDEffects.HOMEWARD.get(), "Homeward");
        build.add(DDEffects.SERRATED.get(), "Serrated");
        build.add(DDEffects.TENACITY.get(), "Tenacity");
        build.add(DDEffects.PUTRID_SCENT.get(), "Putrid Scent");
        build.add(DDEffects.SERENDIPITY.get(), "Serendipity");

        //---------------------MONSTER EFFECTS---------------------
        build.add(DDEffects.EXUDATION.get(), "Exudation");
        build.add(DDEffects.BURROW_GUT.get(), "Burrow Gut");
        build.add(DDEffects.VORACITY.get(), "Voracity");
        build.add(DDEffects.DEBRIDEMENT.get(), "Debridement");
        build.add(DDEffects.POUNCING.get(), "Pouncing");
        build.add(DDEffects.DECISIVE.get(), "Effloresce");
        build.add(DDEffects.DIVER_DOWN.get(), "Diver Down");
        build.add(DDEffects.HOLLOWING_CURSE.get(), "Hollowing Curse");

        //-------------------------JEED (INTEGRATION)-------------------------
        build.add("effect.dungeonsdelight.ravenous_rush.description",
                "The user of this effect gains unique bonuses for each monster effect they have.");

        build.add("effect.dungeonsdelight.hollowed.description",
                "The user of this effect becomes undead temporarily, becoming undead comes with both bonuses and downsides."); //todo

        build.add("effect.dungeonsdelight.serrated.description",
                "The user of this effect takes armor piercing damage over time.");

        build.add("effect.dungeonsdelight.tenacity.description",
                "Natural regeneration of the user increases in speed the lower their hunger is (slower when near or at full hunger) and prevents the user from taking starving damage.");

        build.add("effect.dungeonsdelight.putrid_scent.description",
                "The user of this effect is targeted by all undead in the surrounding area.");

        build.add("effect.dungeonsdelight.homeward.description",
                "The user of this effect is sent back to their spawn point when the effect ends, taking damage will cancel the teleportation.");

        build.add("effect.dungeonsdelight.serendipity.description",
                "The user of this effect has increased luck and some chance based things are in the user's favor.");

        //MONSTER EFFECTS
        build.add("effect.dungeonsdelight.burrow_gut.description",
                "Monsterizes Haste, desc NA."); //todo

        build.add("effect.dungeonsdelight.voracity.description",
                "Monsterizes Tenacity, desc NA."); //todo

        build.add("effect.dungeonsdelight.debridement.description",
                "Monsterizes Regeneration, desc NA."); //todo

        build.add("effect.dungeonsdelight.pouncing.description",
                "Monsterizes Speed, the user of this effect can sneak midair to pounce forwards.");

        build.add("effect.dungeonsdelight.decisive.description",
                "Monsterizes Strength, desc NA."); //todo

        build.add("effect.dungeonsdelight.exudation.description",
                "Monsterizes Absorption, grants exudation hearts which unleash a vile blast when damaged but the user takes increased damage to all sources.");

        build.add("effect.dungeonsdelight.horde_omen.description",
                "Monsterizes Bad Omen, the user of this effect initiates a horde when entering a village.");

        build.add("effect.dungeonsdelight.diver_down.description",
                "Monsterizes Fire Resistance, desc NA."); //todo

        //-------------------------ENCHANTMENTS-------------------------
        build.add(DDEnchantments.RICOCHET.get(), "Ricochet");
        build.add(DDEnchantments.SERRATED_STRIKE.get(), "Serrated Strike");
        build.add(DDEnchantments.DARTING.get(), "Darting");
        build.add(DDEnchantments.REBOUND.get(), "Rebound");
        build.add(DDEnchantments.TUSKED.get(), "Tusked");
        build.add(DDEnchantments.PURIFICATION.get(), "Purification");

        //-------------------------ENCHANTMENT DESCRIPTIONS (INTEGRATION)-------------------------
        build.add("enchantment.dungeonsdelight.ricochet.desc",
                "Thrown cleavers now bounce and don't have a cooldown upon missing an entity, each bounce increases the damage by 1.1x.");

        build.add("enchantment.dungeonsdelight.serrated_strike.desc",
                "Cleavers inflict serrated onto struck entities causing protection bypassing damage.");

        build.add("enchantment.dungeonsdelight.darting.desc",
                "Increased throwing range of cleavers and decreased charge time.");

        build.add("enchantment.dungeonsdelight.purification.desc",
                "Deals 2.5x increased damage to rotten entities.");

        //-------------------------DAMAGE TYPES-------------------------
        addDamage(build, DDDamageTypes.CLEAVER, "%1$s was sliced and diced into a delight",
                "%2$s sliced and diced %1$s into a delight");

        addDamage(build, DDDamageTypes.SERRATED, "%1$s was left to bleed out their wounds",
                "%2$s left %1$s to bleed out their wounds");

        addDamage(build, DDDamageTypes.RAW_CREEPER, "%1$s combusted from the inside out",
                "%2$s watched %1$s combust from the inside out");

        addDamage(build, DDDamageTypes.EXUDATION_BLAST, "%1$s was vaporized by a monstrous blast",
                "%1$s was vaporized by the monstrous blast of %2$s");

        addDamage(build, DDDamageTypes.TRAMPLED, "%1$s was trampled upon by a mount",
                "%2$s walked on %1$s like a set of stairs");

        addDamage(build, DDDamageTypes.HORSE_TRAMPLED, "%1$s is attempting to change the leading cause of death",
                "%2$s had their horse kick %1$s in an attempt to change the leading cause of death");

        addDamage(build, DDDamageTypes.DONKEY_TRAMPLED, "%1$s was kicked by a Donkey",
                "%2$s had their donkey kick the light out of %1$s");

        addDamage(build, DDDamageTypes.ECHO_BLAST, "%1$s had their whole body pulverized by an Echo Blast",
                "%1$s was pulverized via Echo Blast by %2$s");

        addDamage(build, DDDamageTypes.ANCIENT_EGG, "%1$s had their soul festered by sculk",
                "%2$s watched as %1$s had their soul festered by sculk");

        addDamage(build, DDDamageTypes.DUNGEON_STOVE_BURN, "%1$s was monstrously grilled to perfection",
                "The Monstrous Chef %2$s grilled %1$s to perfection");

        addDamage(build, DDDamageTypes.VEXING_FANGS, "%1$s was devoured by Vexing Fangs",
                "%2$s watched %1$s get devoured by Vexing Fangs");

        addDamage(build, DDDamageTypes.RANCID_REDUCTION, "%1$s was bonked by a bottle of Rancid Reduction",
                "%1$s was bonked with a bottle of Rancid Reduction by %2$s");

        addDamage(build, DDDamageTypes.SPIKE_TRAP, "%1$s was turned into swiss cheese by a Spike Trap",
                "%2$s watched as %1$s became swiss cheese to a Spike Trap");

        addDamage(build, DDDamageTypes.LIFE_STEAL, "%1$s was deprived of experience and became a mindless husk",
                "%2$s watched as %1$s was deprived of their experience and became a mindless husk");

        addDamage(build, DDDamageTypes.CREEPERILLA_BLAST, "%1$s didn't realize Creeperilla Squibs expired that quickly",
                "%2$s made %1$s forget they were holding a Creeperilla Squib");

        addDamage(build, DDDamageTypes.FOUL_FEAST, "%1$s was §kFaced the consequences of extracting living essence from the wrong place§r",
                "%1$s would rather eat §kTerrible Treat§r than face %2$s");

        addDamage(build, DDDamageTypes.DUBIOUS_DISH, "%1$s was §kFaced the consequences of extracting living essence from the wrong place§r",
                "%1$s would rather eat §kTerrible Treat§r than face %2$s");

        addDamage(build, DDDamageTypes.TERRIBLE_TREAT, "%1$s was §kFaced the consequences of extracting living essence from the wrong place§r",
                "%1$s would rather eat §kTerrible Treat§r than face %2$s");

        //-------------------------POTION-------------------------
        build.add("item.minecraft.potion.effect.dungeonsdelight.hollowed", "Potion of Hollowing Curse");
        build.add("item.minecraft.splash_potion.effect.dungeonsdelight.hollowed", "Splash Potion of Hollowing Curse");
        build.add("item.minecraft.lingering_potion.effect.dungeonsdelight.hollowed", "Lingering Potion of Hollowing Curse");
        build.add("item.minecraft.tipped_arrow.effect.dungeonsdelight.hollowed", "Arrow of Hollowing Curse");
        build.add("item.minecraft.potion.effect.dungeonsdelight.long_hollowed", "Potion of Hollowing Curse");
        build.add("item.minecraft.splash_potion.effect.dungeonsdelight.long_hollowed", "Splash Potion of Hollowing Curse");
        build.add("item.minecraft.lingering_potion.effect.dungeonsdelight.long_hollowed", "Lingering Potion of Hollowing Curse");
        build.add("item.minecraft.tipped_arrow.effect.dungeonsdelight.long_hollowed", "Arrow of Hollowing Curse");

        //------------------------STATS-------------------------
        build.add("stat.dungeonsdelight.interact_with_monster_pot", "Interactions with Monster Pot");
        build.add("stat.dungeonsdelight.interact_with_cleaving_board", "Items Cut with Cleaving Board");
        build.add("stat.dungeonsdelight.items_spiked", "Items Spiked");
        build.add("stat.dungeonsdelight.mobs_encased_with_rock_candy", "Mobs Encased with Rock Candy");
        build.add("stat.dungeonsdelight.homeward", "Homewards");
        build.add("stat.dungeonsdelight.experience_stored", "Experience Stored");
        build.add("stat.dungeonsdelight.cleavers_thrown", "Cleavers Thrown");

        //-------------------------SUBTITLES-------------------------
        build.add("subtitles.effect.generic.monsterize", "Effect monsterizes");
        build.add("subtitles.effect.generic.harmonize", "Effect harmonizes");
        build.add("subtitles.effect.generic.hollow", "Something hollows");
        build.add("subtitles.effect.generic.hollow.infect", "Hollow corrupts");
        build.add("subtitles.effect.acidic_hiss", "Acidic vaporizes");
        build.add("subtitles.effect.echo_blast", "Echo Blast booms");

        build.add("subtitles.item.cleaver.hit_block", "Cleaver hits block");
        build.add("subtitles.item.cleaver.hit_entity", "Cleaver cleaves entity");
        build.add("subtitles.item.cleaver.ready", "Cleaver fully readies");
        build.add("subtitles.item.cleaver.flying", "Cleaver whooshes");
        build.add("subtitles.item.cleaver.throw", "Cleaver throws");
        build.add("subtitles.item.cleaver.ricochet", "Cleaver ricochets");
        build.add("subtitles.item.cleaver.serrated_strike", "Cleaver serrates entity");
        build.add("subtitles.item.cleaver.cleave", "Cleaver cleaves");
        build.add("subtitles.item.cleaver.cleave_fail", "Cleaver fails to cleave");
        build.add("subtitles.item.rancid_reduction.rot", "Rancid Reduction rots crop");
        build.add("subtitles.item.rot_and_steel.use", "Rot and Steel click");

        build.add("subtitles.block.wormouth.eat", "Wormouth chews");
        build.add("subtitles.block.wormouth.open", "Wormouth spits");
        build.add("subtitles.block.wormouth.panic", "Wormouth panics");
        build.add("subtitles.block.wormouth.shut", "Wormouth hides from light");
        build.add("subtitles.block.wormouth.unshut", "Wormouth reopens");
        build.add("subtitles.block.spike_trap.sheath", "Spike Trap sheathes");
        build.add("subtitles.block.spike_trap.unsheath", "Spike Trap unsheathes");
        build.add("subtitles.block.bones_block.fall_smash", "Bones shatter");
        build.add("subtitles.block.cleaving_board.add_item", "Cleaving Board fills");
        build.add("subtitles.block.cleaving_board.remove_item", "Cleaving Board empties");

        build.add("subtitles.entity.monster_yam.ambient", "Monster Yam gurgles");
        build.add("subtitles.entity.monster_yam.hurt", "Monster Yam hurts");
        build.add("subtitles.entity.ancient_egg.throw", "Ancient Egg flies");
        build.add("subtitles.entity.creeperilla_squib.throw", "Creeperilla Squib flies");

        //-------------------------ADVANCEMENTS-------------------------
        build.add("advancement.dungeonsdelight.root", "Dungeon's Delight");
        build.add("advancement.dungeonsdelight.root.desc", "A world of monsters await you!");

        build.add("advancement.dungeonsdelight.obtain_stained_scrap", "Heavy Metal");
        build.add("advancement.dungeonsdelight.obtain_stained_scrap.desc", "Collect a scrap of stained metal, a unique material with the power to conduct life");

        build.add("advancement.dungeonsdelight.place_monster_pot", "Delicious in a Dungeon");
        build.add("advancement.dungeonsdelight.place_monster_pot.desc", "Set down a Monster Pot and start preparing monstrous meals imbued with the living properties of monstrous remains");

        build.add("advancement.dungeonsdelight.place_dungeon_stove", "Turn Up the Heat");
        build.add("advancement.dungeonsdelight.place_dungeon_stove.desc", "Place down a Dungeon Stove, a sinister source of life essence which can heat Monster Pots");

        build.add("advancement.dungeonsdelight.eat_monster_food", "Ah, Dungeon Food");
        build.add("advancement.dungeonsdelight.eat_monster_food.desc", "Conjure various monsters and ingredients together to create and consume your first monster food");

        build.add("advancement.dungeonsdelight.monsterize_effect", "To Become the Monster");
        build.add("advancement.dungeonsdelight.monsterize_effect.desc", "While under the effect on a monsterizable effect, obtain its monsterized effect to transform it");

        build.add("advancement.dungeonsdelight.use_cleaver", "Heaven Pierce Her");
        build.add("advancement.dungeonsdelight.use_cleaver.desc", "Throw a cleaver at an entity to reap extra goods");

        build.add("advancement.dungeonsdelight.obtain_netherite_cleaver", "Hell's Kitchen");
        build.add("advancement.dungeonsdelight.obtain_netherite_cleaver.desc", "Upgrade your cleaver using a Netherite Ingot");

        build.add("advancement.dungeonsdelight.knife_fight", "Knife to a Sniper Duel");
        build.add("advancement.dungeonsdelight.knife_fight.desc", "Kill a Skeleton with a thrown cleaver from at least 25 meters away");

        build.add("advancement.dungeonsdelight.cleaving_board", "Death by a Thousand Cleaves");
        build.add("advancement.dungeonsdelight.cleaving_board.desc", "Place a monster drop on a Cleaving Board, then throw a Cleaver at it to turn it into ingredients");

        build.add("advancement.dungeonsdelight.obtain_slime_noodles", "Creepy Pasta");
        build.add("advancement.dungeonsdelight.obtain_slime_noodles.desc", "Cleave a Slime or its remaining ball into Slime Noodles");

        build.add("advancement.dungeonsdelight.obtain_sculk_polyp", "Apple of the Earth");
        build.add("advancement.dungeonsdelight.obtain_sculk_polyp.desc", "Obtain a Sculk Polyp by either breaking or cleaving a Sculk block with a Cleaver");

        build.add("advancement.dungeonsdelight.place_embedded_eggs", "Won't Take a Century");
        build.add("advancement.dungeonsdelight.place_embedded_eggs.desc", "Place down a Heap of Embedded Eggs and let them fester in the darkness");

        build.add("advancement.dungeonsdelight.obtain_candied_sucker", "Sweet Revenge!");
        build.add("advancement.dungeonsdelight.obtain_candied_sucker.desc", "Imprison a Silverfish, Endermite, or Vex in Amethyst Rock Candy");

        build.add("advancement.dungeonsdelight.obtain_monsterra", "Morbid Mush");
        build.add("advancement.dungeonsdelight.obtain_monsterra.desc", "Obtain Monsterra, an undead soil rich with foul matter to grow rotten crops upon");

        build.add("advancement.dungeonsdelight.plant_all_rotten_crops", "Harvest Moon");
        build.add("advancement.dungeonsdelight.plant_all_rotten_crops.desc", "Plant all rotten crops and watch them flourish in darkness");

        build.add("advancement.dungeonsdelight.eat_soul_pepper", "Soul Pepper Challenge");
        build.add("advancement.dungeonsdelight.eat_soul_pepper.desc", "Consume a pepper so spicy, it feels as if it's clutching at your soul");

        build.add("advancement.dungeonsdelight.eat_sculk_food", "Paint the Town Blue");
        build.add("advancement.dungeonsdelight.eat_sculk_food.desc", "Consume any food that uses Sculk to causes a shockwave that knocks entities far back");

        build.add("advancement.dungeonsdelight.sick_throw_dude", "Crackshot");
        build.add("advancement.dungeonsdelight.sick_throw_dude.desc", "Use a Cleaver to slice an airborne Ancient Egg in half");

        build.add("advancement.dungeonsdelight.cleave_creeperilla", "Evergreen Misery");
        build.add("advancement.dungeonsdelight.cleave_creeperilla.desc", "Cleave Creeperilla on a Cleaving Board... you better act fast");

        build.add("advancement.dungeonsdelight.eat_creeper_food", "Another One Bites the Dust");
        build.add("advancement.dungeonsdelight.eat_creeper_food.desc", "Consume any food that uses Creeperilla to obtain Decisive. Decisive grants the ability to explode killed entities, any entities killed by the explosion drop food scraps that grant bonuses.");

        build.add("advancement.dungeonsdelight.give_creeperilla", "Sheer Heart Attack");
        build.add("advancement.dungeonsdelight.give_creeperilla.desc", "Throw a Creeperilla Squib to another Player or Zombie");

        build.add("advancement.dungeonsdelight.hollow_entity", "To Take the Dead");
        build.add("advancement.dungeonsdelight.hollow_entity.desc", "Hollow any zombifiable mob by using Hollowing Curse and a Foul Apple");

        //NIRVANA INTEGRATION
        addWithYT(build, "item.nirvana.creepers_lettuce", "Creeper's Lettuce", "Pass the nirvana");
        build.add("effect.nirvana.greened_out", "Greened Out");

        //SUBTERROUS INTEGRATION
        addWithYT(build, "item.subterrous.wolfram_cleaver", "Wolfram Cleaver", "A heavy wolfram blade, time to slice and dice!");
        addWithYT(build, "item.farmersdelight.flint_cleaver", "Flint Cleaver", "A crude flint blade, time to slice and dice!");
    }

    private void addDamage(TranslationBuilder build, ResourceKey<DamageType> type, String deathMsg, String killMsg) {
        build.add(type.location().toLanguageKey(), deathMsg);
        build.add("death.attack." + type.location().toLanguageKey(), deathMsg);
        build.add("death.attack." + type.location().toLanguageKey() + ".player", killMsg);
    }

    public static void addYT(FabricLanguageProvider.TranslationBuilder build, Block block, String tooltip) {
        build.add("yapping_tooltips." + block.getDescriptionId() + ".desc", tooltip);
    }

    public static void addYT(FabricLanguageProvider.TranslationBuilder build, Supplier<Block> block, String tooltip) {
        build.add("yapping_tooltips." + block.get().getDescriptionId() + ".desc", tooltip);
    }

    public static void addYT(FabricLanguageProvider.TranslationBuilder builder, Item item, String tooltip) {
        builder.add("yapping_tooltips." + item.getDescriptionId() + ".desc", tooltip);
    }

    public static void addYT(FabricLanguageProvider.TranslationBuilder builder, String desc, String tooltip) {
        builder.add("yapping_tooltips." + desc + ".desc", tooltip);
    }

    public static void addWithYT(FabricLanguageProvider.TranslationBuilder build, Item item, String name, String ytDesc) {
        build.add(item, name);
        addYT(build, item, ytDesc);
    }

    public static void addWithYT(FabricLanguageProvider.TranslationBuilder build, Block block, String name, String ytDesc) {
        build.add(block, name);
        addYT(build, block, ytDesc);
    }

    public static void addWithYT(FabricLanguageProvider.TranslationBuilder build, String desc, String name, String ytDesc) {
        build.add(desc, name);
        addYT(build, desc, ytDesc);
    }
}
