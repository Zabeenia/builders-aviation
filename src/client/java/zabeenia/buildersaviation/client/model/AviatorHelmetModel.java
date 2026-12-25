package zabeenia.buildersaviation.client.model;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public class AviatorHelmetModel {

    public static LayerDefinition createBodyLayer() {

        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        // Helmet
        PartDefinition Head = partdefinition.addOrReplaceChild(
                "Head",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-5.0F, -9.5F, -5.0F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.0F))
                        .texOffs(29, 12).addBox(-4.0F, -10.5F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
                        .texOffs(29, 22).addBox(4.5F, -8.5F, -3.0F, 1.0F, 7.0F, 8.0F, new CubeDeformation(-0.001F))
                        .texOffs(0, 45).addBox(5.5F, -7.0F, -2.0F, 1.0F, 5.0F, 6.0F, new CubeDeformation(0.0F))
                        .texOffs(48, 34).addBox(4.5F, -1.5F, -2.0F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.0F))
                        .texOffs(29, 38).addBox(-5.5F, -8.5F, -3.0F, 1.0F, 7.0F, 8.0F, new CubeDeformation(-0.001F))
                        .texOffs(48, 22).addBox(-6.5F, -7.0F, -2.0F, 1.0F, 5.0F, 6.0F, new CubeDeformation(0.0F))
                        .texOffs(48, 43).addBox(-5.5F, -1.5F, -2.0F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.0F))
                        .texOffs(41, 0).addBox(-4.5F, -8.5F, 4.5F, 9.0F, 8.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(15, 54).addBox(-3.5F, -7.5F, 5.5F, 7.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(48, 52).addBox(-4.5F, -8.5F, -5.5F, 9.0F, 2.0F, 1.0F, new CubeDeformation(-0.001F))
                        .texOffs(43, 56).addBox(4.5F, -8.5F, -5.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.0F))
                        .texOffs(50, 56).addBox(-5.5F, -8.5F, -5.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 0.0F, 0.0F)
        );

        // Double local coordinates for whole-pixel box UVs. Keep both pivots in head space.
        Head.addOrReplaceChild(
                "Goggles",
                CubeListBuilder.create()
                        .texOffs(72, 2).addBox(5.0F, -5.0F, 0.0F, 8.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(94, 2).addBox(-5.0F, -5.0F, 0.0F, 8.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(116, 2).addBox(3.0F, -3.0F, 0.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(72, 13).addBox(6.0F, -4.0F, -1.0F, 6.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(90, 13).addBox(-4.0F, -4.0F, -1.0F, 6.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(72, 22).addBox(15.0F, -3.0F, 2.0F, 1.0F, 2.0F, 20.0F, new CubeDeformation(0.0F))
                        .texOffs(72, 48).addBox(-8.0F, -3.0F, 2.0F, 1.0F, 2.0F, 20.0F, new CubeDeformation(0.0F))
                        .texOffs(72, 95).addBox(-6.0F, -3.0F, 23.0F, 20.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(72, 102).addBox(13.0F, -3.0F, 1.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(84, 102).addBox(13.0F, -3.0F, 22.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(96, 102).addBox(-8.0F, -3.0F, 1.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(108, 102).addBox(-8.0F, -3.0F, 22.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(72, 109).addBox(-6.0F, -3.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(80, 109).addBox(13.0F, -3.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-2.0F, -7.0F, -6.0F).withScale(0.5F)
        );

        // The 0.6 x 1.4 buckle needs fivefold coordinates, including its deformation.
        Head.addOrReplaceChild(
                "Buckle",
                CubeListBuilder.create()
                        .texOffs(72, 74).addBox(37.5F, -8.5F, 22.5F, 3.0F, 7.0F, 10.0F, new CubeDeformation(-0.005F)),
                PartPose.offset(-2.0F, -7.0F, -6.0F).withScale(0.2F)
        );

        return LayerDefinition.create(meshdefinition, 128, 128);
    }
}