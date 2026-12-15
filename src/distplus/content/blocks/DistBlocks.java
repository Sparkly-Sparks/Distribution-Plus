package distplus.content.blocks;

public class DistBlocks{
    public static Redirector redirector;
    public static void load(){
        redirector = new Redirector("redirector");
        DistBlocks.load();
    }
}
