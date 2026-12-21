package distplus.content.blocks;

import arc.util.Nullable;
import mindustry.gen.Building;
import mindustry.type.Item;
import mindustry.world.blocks.distribution.OverflowGate;

public class Redirector extends OverflowGate{

    public Redirector(String name){
        super(name);
        rotate = true;
    }

    public class RedirectorBuild extends OverflowGateBuild{

        public @Nullable @Override Building getTileTarget(Item item, Building src, boolean flip){
            int from = relativeToEdge(src.tile);
            if(from == -1) return null;
            int direction = 1;
            if(from % 2 == rotation % 2) direction *= -1;
            Building to = nearby((from + direction) % 4);
            boolean
                fromInst = src.block.instantTransfer,
                canForward = to != null && to.team == team && !(fromInst && to.block.instantTransfer) && to.acceptItem(this, item);
            
            if(!canForward) return null;
            return to;
        }
    }
}