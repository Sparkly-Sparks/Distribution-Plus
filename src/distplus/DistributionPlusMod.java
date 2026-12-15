package distplus;

import arc.Core;
import arc.Events;
import arc.util.Log;
import arc.util.Time;
import distplus.content.blocks.Blocks;
import mindustry.game.EventType.ClientLoadEvent;
import mindustry.mod.Mod;
import mindustry.ui.dialogs.BaseDialog;

public class DistributionPlusMod extends Mod{

    public DistributionPlusMod(){
        Log.info("Loaded DistributionPlusMod constructor.");

        //listen for game load event
        Events.on(ClientLoadEvent.class, e -> {
            //show dialog upon startup
            Time.runTask(10f, () -> {
                BaseDialog dialog = new BaseDialog("Redirector");
                dialog.cont.add("behold").row();
                //mod sprites are prefixed with the mod name (this mod is called 'example-java-mod' in its config)
                dialog.cont.image(Core.atlas.find("dist-plus-Redirector")).pad(20f).row();
                dialog.cont.button("I see", dialog::hide).size(100f, 50f);
                dialog.show();
            });
        });
    }

    @Override
    public void loadContent(){
        Blocks.load();
    }

}
