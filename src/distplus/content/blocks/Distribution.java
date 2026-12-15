package distplus.content.blocks;

import mindustry.content.Items;
import mindustry.type.Category;
import static mindustry.type.ItemStack.with;
import mindustry.world.Block;

public class Distribution{
    public static Block
        redirector;
    public static void load(){
        {
            {
                redirector = new Redirector("Redirector"){
                    {
                        requirements(Category.distribution, with(Items.copper,500));
                        researchCost = with(Items.copper,1);
                    }
                };
            }
        }
    }
}