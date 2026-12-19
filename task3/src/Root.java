import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

public class Root {
    @JsonProperty("tests")
    List<Node> tests = new ArrayList<>();
}
