package zabeenia.buildersaviation.client.model;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public final class CookingPotHelmetModel {

    public static LayerDefinition createBodyLayer() {

        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition root = meshdefinition.getRoot();

        // Doppelte Modellkoordinaten für ganzzahlige Box-UVs.
        // Die Untergruppen stellen die ursprüngliche Größe wieder her.
        PartDefinition head = root.addOrReplaceChild(
                "Head", CubeListBuilder.create(),
                PartPose.offset(0.0F, 0.0F, 0.0F)
        );

        head.addOrReplaceChild(
                "Pot",
                CubeListBuilder.create()
                        .texOffs(1, 58).addBox(-10.0F, -19.0F, -10.0F, 20.0F, 2.0F, 20.0F, new CubeDeformation(0.0F))
                        .texOffs(1, 1).addBox(10.0F, -17.0F, -10.0F, 1.0F, 10.0F, 20.0F, new CubeDeformation(0.0F))
                        .texOffs(45, 1).addBox(-11.0F, -17.0F, -10.0F, 1.0F, 10.0F, 20.0F, new CubeDeformation(0.0F))
                        .texOffs(83, 58).addBox(-10.0F, -17.0F, -11.0F, 20.0F, 10.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(83, 71).addBox(-10.0F, -17.0F, 10.0F, 20.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 0.0F, 0.0F).withScale(0.5F)
        );

        head.addOrReplaceChild(
                "Frame",
                CubeListBuilder.create()
                        .texOffs(1, 82).addBox(-12.0F, -7.0F, 10.0F, 24.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                        .texOffs(51, 33).addBox(-12.0F, -7.0F, -12.0F, 2.0F, 1.0F, 22.0F, new CubeDeformation(0.0F))
                        .texOffs(1, 33).addBox(10.0F, -7.0F, -12.0F, 2.0F, 1.0F, 22.0F, new CubeDeformation(0.0F))
                        .texOffs(55, 84).addBox(-10.0F, -7.0F, -12.0F, 20.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 0.0F, 0.0F).withScale(0.5F)
        );

        head.addOrReplaceChild(
                "Handle",
                CubeListBuilder.create()
                        .texOffs(105, 1).addBox(12.0F, -11.0F, -3.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
                        .texOffs(121, 1).addBox(11.0F, -11.0F, -3.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(121, 5).addBox(11.0F, -11.0F, 2.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(89, 1).addBox(-13.0F, -11.0F, -3.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
                        .texOffs(121, 9).addBox(-12.0F, -11.0F, -3.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(89, 10).addBox(-12.0F, -11.0F, 2.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 0.0F, 0.0F).withScale(0.5F)
        );

        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    private CookingPotHelmetModel() {
    }
}