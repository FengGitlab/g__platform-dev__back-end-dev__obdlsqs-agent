package lab.s2jh.orbita.lsqs.entity;

import com.fasterxml.jackson.annotation.JsonView;
import lab.s2jh.core.annotation.MetaData;
import lab.s2jh.core.entity.BaseNativeEntity;
import lab.s2jh.core.web.json.JsonViews;
import lombok.Getter;
import lombok.Setter;
import org.apache.commons.lang3.StringUtils;

import javax.persistence.Entity;
import javax.persistence.Table;
import java.util.Arrays;

@MetaData("卫星信息")
@Getter
@Setter
@Entity
@Table(name = "lsqs_satellite")
public class Satellite extends BaseNativeEntity {

    @MetaData("卫星名")
    @JsonView(JsonViews.Public.class)
    private String name;

    @MetaData("卫星别名")
    @JsonView(JsonViews.Public.class)
    private String alias;

    @MetaData("分辨率")
    @JsonView(JsonViews.Public.class)
    private Double resolution;

    @MetaData("幅宽")
    @JsonView(JsonViews.Public.class)
    private Double width;

    @MetaData("卫星代码")
    @JsonView(JsonViews.Public.class)
    private String code;

    @MetaData("TLE参数")
    @JsonView(JsonViews.Admin.class)
    private String tle;

    @MetaData("模型图片")
    @JsonView(JsonViews.Public.class)
    private String modelImgPath;

    @MetaData("排序号")
    @JsonView(JsonViews.Public.class)
    private Double sort = 0.0;

    @MetaData("禁用标识")
    @JsonView({JsonViews.Admin.class})
    private Boolean disabled = false;

    public String[] getThreeLines() {
        if (StringUtils.isBlank(this.tle)) return null;
        return Arrays.stream(this.tle.trim().split("\n")).map(String::trim).toArray(String[]::new);
    }

    public void setThreeLines(String[] threeLines) {
        if (threeLines == null) {
            this.tle = null;
        } else {
            StringBuilder tleBuilder = new StringBuilder();
            for (String threeLine : threeLines) {
                tleBuilder.append(threeLine).append("\n");
            }
            this.tle = tleBuilder.toString().trim();
        }
    }

}
