package org.mockito.internal.debugging;

import java.util.Collection;
import org.mockito.Mockito;
import org.mockito.internal.util.collections.ListUtil;
import org.mockito.invocation.Invocation;
import org.mockito.stubbing.Stubbing;

public class InvocationsPrinter {
    public String printInvocations(Object obj) {
        Collection<Invocation> invocations = Mockito.mockingDetails(obj).getInvocations();
        Collection<Stubbing> stubbings = Mockito.mockingDetails(obj).getStubbings();
        if (invocations.isEmpty() && stubbings.isEmpty()) {
            return "No interactions and stubbings found for mock: " + obj;
        }
        StringBuilder sb = new StringBuilder();
        int i = 1;
        int i2 = 1;
        for (Invocation invocation : invocations) {
            if (i2 == 1) {
                sb.append("[Mockito] Interactions of: ");
                sb.append(obj);
                sb.append("\n");
            }
            sb.append(" ");
            int i3 = i2 + 1;
            sb.append(i2);
            sb.append(". ");
            sb.append(invocation.toString());
            sb.append("\n");
            sb.append("  ");
            sb.append(invocation.getLocation());
            sb.append("\n");
            if (invocation.stubInfo() != null) {
                sb.append("   - stubbed ");
                sb.append(invocation.stubInfo().stubbedAt());
                sb.append("\n");
            }
            i2 = i3;
        }
        if (ListUtil.filter(stubbings, new ListUtil.Filter<Stubbing>() {
            @Override
            public boolean isOut(Stubbing stubbing) {
                return stubbing.wasUsed();
            }
        }).isEmpty()) {
            return sb.toString();
        }
        sb.append("[Mockito] Unused stubbings of: ");
        sb.append(obj);
        sb.append("\n");
        for (Stubbing stubbing : stubbings) {
            sb.append(" ");
            sb.append(i);
            sb.append(". ");
            sb.append(stubbing.getInvocation());
            sb.append("\n");
            sb.append("  - stubbed ");
            sb.append(stubbing.getInvocation().getLocation());
            sb.append("\n");
            i++;
        }
        return sb.toString();
    }
}
