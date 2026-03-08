package site.scalarstudios.scalar2026ahelper;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

@Mod(value = Scalar2026aHelper.MODID, dist = Dist.CLIENT)

@EventBusSubscriber(modid = Scalar2026aHelper.MODID, value = Dist.CLIENT)
public class Scalar2026aHelperClient {
    public Scalar2026aHelperClient(ModContainer container) {    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {}
}
