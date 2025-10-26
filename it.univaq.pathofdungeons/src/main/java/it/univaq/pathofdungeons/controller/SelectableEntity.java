package it.univaq.pathofdungeons.controller;

import it.univaq.pathofdungeons.domain.entity.Entity;
import javafx.scene.control.Button;

public class SelectableEntity {
    private Button button;
    private Entity entity;
    private BattleViewController controller;

    public SelectableEntity(Button b, Entity e, BattleViewController bvc){
        this.button = b;
        this.entity = e;
        this.controller = bvc;

        this.button.setOnAction((event) -> {
            this.controller.setSelected(this);
        });
    }

    public Entity getEntity(){ return this.entity; }
    public Button getButton(){ return this.button; }
}
