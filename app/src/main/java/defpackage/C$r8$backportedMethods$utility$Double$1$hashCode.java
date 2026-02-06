package defpackage;

public class C$r8$backportedMethods$utility$Double$1$hashCode {
    public static int hashCode(double d) {
        long jDoubleToLongBits = Double.doubleToLongBits(d);
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }
}
