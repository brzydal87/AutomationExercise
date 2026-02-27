package tests.testcontext;

import java.util.ArrayList;
import java.util.List;

public class TestContext {

    private final List<Object> cleanup = new ArrayList<>();

    public void registerForCleanup(Object obj) {
        cleanup.add(obj);
    }

    public List<Object> getCleanupObjects() {
        return cleanup;
    }
}