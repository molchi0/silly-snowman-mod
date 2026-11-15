package net.sillysnowman.client;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;
import net.sillysnowman.SillySnowmanMod;
import net.sillysnowman.entity.SillySnowman;

public class SillySnowmanRenderer extends MobRenderer<SillySnowman, LivingEntityRenderState, SillySnowmanModel> {
    private static final Identifier TEXTURE = SillySnowmanMod.id("textures/entity/silly_snowman.png");

    public SillySnowmanRenderer(EntityRendererProvider.Context context) {
        // Модель запекается напрямую, без регистрации слоя: так меньше зависимостей от API Fabric.
        super(context, new SillySnowmanModel(SillySnowmanModel.createBodyLayer().bakeRoot()), 0.5F);
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        return TEXTURE;
    }
}
