package autotests.payloads;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Setter;
import lombok.experimental.Accessors;

@Setter
@Accessors(fluent = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DuckCreateRequest {
    @JsonProperty
    private String color;
    @JsonProperty
    private double height;
    @JsonProperty
    private String material;
    @JsonProperty
    private String sound;
    @JsonProperty
    private String wingsState;

    public String color() {
        return color;
    }
    public double height() {
        return height;
    }
    public String material() {
        return material;
    }
    public String sound() {
        return sound;
    }
    public String wingsState() {
        return wingsState;
    }
}
