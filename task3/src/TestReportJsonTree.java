import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

public class TestReportJsonTree {
    @JsonProperty("tests")
    List<TestNode> tests = new ArrayList<>();
}
