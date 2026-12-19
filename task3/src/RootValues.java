import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

public class RootValues {
    @JsonProperty("values")
    List<TestValue> values = new ArrayList<>();
}
