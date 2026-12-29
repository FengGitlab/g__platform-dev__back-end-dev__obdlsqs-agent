package lab.s2jh.orbita.lsqs.entity;

import com.fasterxml.jackson.annotation.JsonView;
import lab.s2jh.core.annotation.MetaData;
import lab.s2jh.core.entity.BaseNativeEntity;
import lab.s2jh.core.web.json.JsonViews;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.Entity;
import javax.persistence.Table;

@MetaData("地面站")
@Getter
@Setter
@Entity
@Table(name = "lsqs_ground_station")
public class GroundStation extends BaseNativeEntity {

    @MetaData("站名")
    @JsonView(JsonViews.Public.class)
    private String name;

    @MetaData("x")
    @JsonView(JsonViews.Public.class)
    private Double x;

    @MetaData("y")
    @JsonView(JsonViews.Public.class)
    private Double y;

    @MetaData("半径（km）")
    @JsonView(JsonViews.Public.class)
    private Double radius;

    @MetaData("禁用标识")
    @JsonView({JsonViews.Admin.class})
    private Boolean disabled = false;

}
