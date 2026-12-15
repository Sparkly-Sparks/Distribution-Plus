package distplus.content.blocks;

public class DistBlocks{
    public static Redirector oredirector;
    public static void load(){
        oredirector = new Redirector("oredirector");
        oredirector.load();
    }
}
