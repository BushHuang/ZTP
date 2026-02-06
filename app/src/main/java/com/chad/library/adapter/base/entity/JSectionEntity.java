package com.chad.library.adapter.base.entity;

import com.chad.library.adapter.base.entity.SectionEntity;

public abstract class JSectionEntity implements SectionEntity {
    @Override
    public int getItemType() {
        if (isHeader()) {
            SectionEntity.Companion companion = SectionEntity.INSTANCE;
            return -99;
        }
        SectionEntity.Companion companion2 = SectionEntity.INSTANCE;
        return -100;
    }
}
