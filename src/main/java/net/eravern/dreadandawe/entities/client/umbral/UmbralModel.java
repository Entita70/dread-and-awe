package net.eravern.dreadandawe.entities.client.umbral;

import net.eravern.dreadandawe.entities.entities.UmbralEntity;
import net.minecraft.client.model.AbstractZombieModel;
import net.minecraft.client.model.geom.ModelPart;

public class UmbralModel<T extends UmbralEntity> extends AbstractZombieModel<T>{
    protected UmbralModel(ModelPart root) {
        super(root);
    }

    @Override
    public boolean isAggressive(T entity) {
        return entity.isAggressive();
    }
}
