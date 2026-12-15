package distplus.content.blocks;
import distplus.content.blocks.Redirector;

public class DistBlocks{
    public static void load(){
        Redirector redirector = new Redirector(Redirector);
        redirector.load();
    }
}
