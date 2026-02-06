package org.mockito.internal.debugging;

import java.util.Arrays;
import java.util.List;
import org.mockito.MockitoDebugger;
import org.mockito.internal.invocation.UnusedStubsFinder;
import org.mockito.internal.invocation.finder.AllInvocationsFinder;
import org.mockito.invocation.Invocation;

public class MockitoDebuggerImpl implements MockitoDebugger {
    private final UnusedStubsFinder unusedStubsFinder = new UnusedStubsFinder();

    private String line(String str) {
        return str + "\n";
    }

    private String print(String str) {
        System.out.println(str);
        return str;
    }

    @Override
    @Deprecated
    public String printInvocations(Object... objArr) {
        List<Invocation> listFind = AllInvocationsFinder.find(Arrays.asList(objArr));
        String string = (("" + line("********************************")) + line("*** Mockito interactions log ***")) + line("********************************");
        for (Invocation invocation : listFind) {
            String str = string + line(invocation.toString());
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(line(" invoked: " + invocation.getLocation()));
            string = sb.toString();
            if (invocation.stubInfo() != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(string);
                sb2.append(line(" stubbed: " + invocation.stubInfo().stubbedAt().toString()));
                string = sb2.toString();
            }
        }
        List<Invocation> listFind2 = this.unusedStubsFinder.find(Arrays.asList(objArr));
        if (listFind2.isEmpty()) {
            return print(string);
        }
        String string2 = ((string + line("********************************")) + line("***       Unused stubs       ***")) + line("********************************");
        for (Invocation invocation2 : listFind2) {
            String str2 = string2 + line(invocation2.toString());
            StringBuilder sb3 = new StringBuilder();
            sb3.append(str2);
            sb3.append(line(" stubbed: " + invocation2.getLocation()));
            string2 = sb3.toString();
        }
        return print(string2);
    }
}
