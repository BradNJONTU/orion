package cm.zukunft.orion;

import java.util.List;

public record QueryResult(List<String> headers, List<List<Object>> rows) {
}
