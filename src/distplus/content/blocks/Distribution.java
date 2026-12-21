package distplus.content.blocks;

import mindustry.content.Items;
import mindustry.type.Category;
import static mindustry.type.ItemStack.with;
import mindustry.world.Block;

public class Distribution{
    public static Block
        redirector, splitter;
    public static void load(){
        {
            {
                redirector = new Redirector("redirector"){
                    {
                        requirements(Category.distribution, with(Items.copper,2,Items.graphite,2));
                        unlocked = true;
                    }
                };
                splitter = new Splitter("splitter"){
                    {
                        requirements(Category.distribution, with(Items.silicon,2,Items.titanium,2,Items.copper,1));
                        unlocked = true;
                    }
                };
            }
        }
    }
}