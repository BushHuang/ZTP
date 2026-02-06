package org.mockito.internal.verification;

import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import org.mockito.invocation.Invocation;

public class SingleRegisteredInvocation implements RegisteredInvocations, Serializable {
    private Invocation invocation;

    @Override
    public void add(Invocation invocation) {
        this.invocation = invocation;
    }

    @Override
    public void clear() {
        this.invocation = null;
    }

    @Override
    public List<Invocation> getAll() {
        return Collections.emptyList();
    }

    @Override
    public boolean isEmpty() {
        return this.invocation == null;
    }

    @Override
    public void removeLast() {
        this.invocation = null;
    }
}
