package wildycraft.biomes;

import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.init.Blocks;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.feature.WorldGenerator;
import wildycraft.Wildycraft;
import wildycraft.entity.EntityTurtle;
import wildycraft.world.WorldGenBloodwoodGiantTree;

public class BiomeGenRSdemonic extends Biome {

    public BiomeGenRSdemonic() {
        super(new BiomeProperties("Volcanic Lands").setBaseHeight(0.1F).setHeightVariation(0.03F));

        this.spawnableCreatureList.clear();
        this.spawnableMonsterList.clear();
        this.spawnableMonsterList.add(new Biome.SpawnListEntry(EntityEnderman.class, 10, 1, 4));
        this.topBlock = Wildycraft.rsLavastone.getDefaultState(); // Assuming rsLavastone is a Block type
        this.fillerBlock = Blocks.OBSIDIAN.getDefaultState();
        this.decorator.treesPerChunk = 1;
        //this.decorator.grassPerChunk = 2; Uncomment if you want grass generation.
    }

    @Override
    public WorldGenerator getRandomWorldGenForTrees(Random rand) {
        return new WorldGenBloodwoodGiantTree(false);
    }
}
