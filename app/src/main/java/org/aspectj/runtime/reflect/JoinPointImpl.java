package org.aspectj.runtime.reflect;

import java.util.Stack;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.reflect.SourceLocation;
import org.aspectj.runtime.internal.AroundClosure;

class JoinPointImpl implements ProceedingJoinPoint {
    Object _this;
    private AroundClosure arc = null;
    private Stack<AroundClosure> arcs = null;
    Object[] args;
    JoinPoint.StaticPart staticPart;
    Object target;

    static class EnclosingStaticPartImpl extends StaticPartImpl implements JoinPoint.EnclosingStaticPart {
        public EnclosingStaticPartImpl(int i, String str, Signature signature, SourceLocation sourceLocation) {
            super(i, str, signature, sourceLocation);
        }
    }

    static class StaticPartImpl implements JoinPoint.StaticPart {
        private int id;
        String kind;
        Signature signature;
        SourceLocation sourceLocation;

        public StaticPartImpl(int i, String str, Signature signature, SourceLocation sourceLocation) {
            this.kind = str;
            this.signature = signature;
            this.sourceLocation = sourceLocation;
            this.id = i;
        }

        @Override
        public int getId() {
            return this.id;
        }

        @Override
        public String getKind() {
            return this.kind;
        }

        @Override
        public Signature getSignature() {
            return this.signature;
        }

        @Override
        public SourceLocation getSourceLocation() {
            return this.sourceLocation;
        }

        @Override
        public final String toLongString() {
            return toString(StringMaker.longStringMaker);
        }

        @Override
        public final String toShortString() {
            return toString(StringMaker.shortStringMaker);
        }

        @Override
        public final String toString() {
            return toString(StringMaker.middleStringMaker);
        }

        String toString(StringMaker stringMaker) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(stringMaker.makeKindName(getKind()));
            stringBuffer.append("(");
            stringBuffer.append(((SignatureImpl) getSignature()).toString(stringMaker));
            stringBuffer.append(")");
            return stringBuffer.toString();
        }
    }

    public JoinPointImpl(JoinPoint.StaticPart staticPart, Object obj, Object obj2, Object[] objArr) {
        this.staticPart = staticPart;
        this._this = obj;
        this.target = obj2;
        this.args = objArr;
    }

    @Override
    public Object[] getArgs() {
        if (this.args == null) {
            this.args = new Object[0];
        }
        Object[] objArr = this.args;
        Object[] objArr2 = new Object[objArr.length];
        System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
        return objArr2;
    }

    @Override
    public String getKind() {
        return this.staticPart.getKind();
    }

    @Override
    public Signature getSignature() {
        return this.staticPart.getSignature();
    }

    @Override
    public SourceLocation getSourceLocation() {
        return this.staticPart.getSourceLocation();
    }

    @Override
    public JoinPoint.StaticPart getStaticPart() {
        return this.staticPart;
    }

    @Override
    public Object getTarget() {
        return this.target;
    }

    @Override
    public Object getThis() {
        return this._this;
    }

    @Override
    public Object proceed() throws Throwable {
        Stack<AroundClosure> stack = this.arcs;
        if (stack != null) {
            return stack.peek().run(this.arcs.peek().getState());
        }
        AroundClosure aroundClosure = this.arc;
        if (aroundClosure == null) {
            return null;
        }
        return aroundClosure.run(aroundClosure.getState());
    }

    @Override
    public Object proceed(Object[] objArr) throws Throwable {
        int i;
        Stack<AroundClosure> stack = this.arcs;
        AroundClosure aroundClosurePeek = stack == null ? this.arc : stack.peek();
        if (aroundClosurePeek == null) {
            return null;
        }
        int flags = aroundClosurePeek.getFlags();
        int i2 = 1048576 & flags;
        boolean z = (65536 & flags) != 0;
        int i3 = (flags & 4096) != 0 ? 1 : 0;
        int i4 = (flags & 256) != 0 ? 1 : 0;
        boolean z2 = (flags & 16) != 0;
        boolean z3 = (flags & 1) != 0;
        Object[] state = aroundClosurePeek.getState();
        int i5 = i3 + 0 + ((!z2 || z) ? 0 : 1);
        if (i3 == 0 || i4 == 0) {
            i = 0;
        } else {
            state[0] = objArr[0];
            i = 1;
        }
        if (z2 && z3) {
            if (z) {
                i = i4 + 1;
                state[0] = objArr[i4];
            } else {
                char c = (i3 == 0 || i4 == 0) ? (char) 0 : (char) 1;
                int i6 = (i3 == 0 || i4 == 0) ? 0 : 1;
                int i7 = (z2 && z3 && !z) ? 1 : 0;
                state[i3] = objArr[c];
                i = i6 + i7;
            }
        }
        for (int i8 = i; i8 < objArr.length; i8++) {
            state[(i8 - i) + i5] = objArr[i8];
        }
        return aroundClosurePeek.run(state);
    }

    @Override
    public void set$AroundClosure(AroundClosure aroundClosure) {
        this.arc = aroundClosure;
    }

    @Override
    public void stack$AroundClosure(AroundClosure aroundClosure) {
        if (this.arcs == null) {
            this.arcs = new Stack<>();
        }
        if (aroundClosure == null) {
            this.arcs.pop();
        } else {
            this.arcs.push(aroundClosure);
        }
    }

    @Override
    public final String toLongString() {
        return this.staticPart.toLongString();
    }

    @Override
    public final String toShortString() {
        return this.staticPart.toShortString();
    }

    @Override
    public final String toString() {
        return this.staticPart.toString();
    }
}
