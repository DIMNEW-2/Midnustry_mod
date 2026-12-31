package dimnew;

import arc.Core;
import arc.scene.event.Touchable;
import arc.scene.ui.layout.Table;
import mindustry.Vars;
import mindustry.mod.Mod;
import mindustry.ui.Styles;

public class DimnewMod extends Mod{
    private Table creditOverlay;

    @Override
    public void init(){
        // init() runs on the client after the UI is created. Servers have no scene.
        if(Vars.headless || creditOverlay != null) return;

        creditOverlay = new Table();
        creditOverlay.setFillParent(true);
        creditOverlay.touchable = Touchable.disabled;
        creditOverlay.bottom().right();
        creditOverlay.add("by DIMNEW", Styles.outlineLabel).pad(8);

        Core.scene.add(creditOverlay);
    }

    @Override
    public void loadContent(){
        // Add blocks, items, units and other game content here.
    }
}
