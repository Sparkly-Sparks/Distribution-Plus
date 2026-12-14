package distplus.content.blocks;
import distplus.content.blocks.Redirector;

public class DistBlocks{
    public static void load(){
        block(class){
            this = class;
        }
        Redirector = new block(Redirector);
        Redirector.load();
    }
}
