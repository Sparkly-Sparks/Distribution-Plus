package distplus.content.blocks;

import arc.util.Nullable;
import mindustry.gen.Building;
import mindustry.type.Item;
import mindustry.world.blocks.distribution.OverflowGate;

public class Splitter extends OverflowGate{

    public Splitter(String name){
        super(name);
        rotate = true;
    }
    public class SplitterBuild extends OverflowGateBuild{

        public @Nullable @Override Building getTileTarget(Item item, Building src, boolean flip){
                int from = relativeToEdge(src.tile);
                if(from == -1) return null;
                Building to = nearby(from);
                boolean
                    fromInst = src.block.instantTransfer;

                if(from % 2 == rotation % 2){
                    Building a = nearby((from - 1) % 4);
                    Building b = nearby((from + 1) % 4);
                    boolean ac = a != null && !(fromInst && a.block.instantTransfer) && a.team == team && a.acceptItem(this, item);
                    boolean bc = b != null && !(fromInst && b.block.instantTransfer) && b.team == team && b.acceptItem(this, item);

                    if(ac && !bc){
                        to = a;
                    }else if(bc && !ac){
                        to = b;
                    }else{
                        to = (rotation & (1 << from)) == 0 ? a : b;
                        if(flip) rotation ^= (1 << from);
                    }
                }

                return to;
        }
    }
}