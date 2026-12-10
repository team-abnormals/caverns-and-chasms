package com.teamabnormals.caverns_and_chasms.client.renderer.entity.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.teamabnormals.caverns_and_chasms.client.model.DeeperModel;
import com.teamabnormals.caverns_and_chasms.client.renderer.entity.DeeperRenderer;
import com.teamabnormals.caverns_and_chasms.common.entity.monster.creeper.Deeper;
import com.teamabnormals.caverns_and_chasms.common.entity.monster.creeper.DeeperHat;
import com.teamabnormals.caverns_and_chasms.common.entity.monster.creeper.DeeperHat.DeeperHatAssetGroup;
import com.teamabnormals.caverns_and_chasms.common.entity.monster.creeper.Evendeeper;
import com.teamabnormals.caverns_and_chasms.core.registry.datapack.CCDeeperHats;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.core.Holder;

public class DeeperHatLayer<T extends Deeper, M extends DeeperModel<T>> extends RenderLayer<T, M> {

	public DeeperHatLayer(RenderLayerParent<T, M> renderer) {
		super(renderer);
	}

	@Override
	public void render(PoseStack stack, MultiBufferSource buffer, int packedLight, T deeper, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
		Holder<DeeperHat> hat = deeper.getHat();
		if (hat.is(CCDeeperHats.NONE))
			return;
		DeeperHatAssetGroup assets = hat.value().assets();
		VertexConsumer vertexconsumer = buffer.getBuffer(RenderType.entityTranslucent((deeper instanceof Evendeeper ? assets.evendeeperTexture() : assets.deeperTexture()).withPath(path -> "textures/" + path + ".png")));
		this.getParentModel().renderToBuffer(stack, vertexconsumer, packedLight, LivingEntityRenderer.getOverlayCoords(deeper, deeper.isPowered() ? DeeperRenderer.getExplosionEmissionProgress(deeper, partialTick, true) : 0.0F));
	}
}