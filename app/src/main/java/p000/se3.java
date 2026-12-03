package p000;

import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class se3 {

    /* JADX INFO: renamed from: a */
    public static final Logger f11935a = Logger.getLogger(se3.class.getName());

    /* JADX INFO: renamed from: b */
    public static final gj0 f11936b;

    static {
        he3 he3VarM4013w = ie3.m4013w();
        he3VarM4013w.m5854c();
        ((ie3) he3VarM4013w.f8956b).zzd = -62135596800L;
        he3VarM4013w.m5854c();
        ((ie3) he3VarM4013w.f8956b).zze = 0;
        he3 he3VarM4013w2 = ie3.m4013w();
        he3VarM4013w2.m5854c();
        ((ie3) he3VarM4013w2.f8956b).zzd = 253402300799L;
        he3VarM4013w2.m5854c();
        ((ie3) he3VarM4013w2.f8956b).zze = 999999999;
        he3 he3VarM4013w3 = ie3.m4013w();
        he3VarM4013w3.m5854c();
        ((ie3) he3VarM4013w3.f8956b).zzd = 0L;
        he3VarM4013w3.m5854c();
        ((ie3) he3VarM4013w3.f8956b).zze = 0;
        f11936b = new gj0(7);
        try {
            Class.forName("java.time.Instant").getMethod("now", null);
        } catch (Exception unused) {
        }
        try {
            Class.forName("java.time.Instant").getMethod("getEpochSecond", null);
        } catch (Exception unused2) {
        }
        try {
            Class.forName("java.time.Instant").getMethod("getNano", null);
        } catch (Exception unused3) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m7267a(ie3 ie3Var) {
        long jM4017v = ie3Var.m4017v();
        boolean z = jM4017v >= -62135596800L && jM4017v <= 253402300799L;
        int iM4016u = ie3Var.m4016u();
        if (!z || iM4016u < 0 || iM4016u >= 1000000000) {
            p41.m6407f("Timestamp is not valid. See proto definition for valid values. Seconds (", jM4017v, ") must be in range [-62,135,596,800, +253,402,300,799]. Nanos (", iM4016u, ") must be in range [0, +999,999,999].");
        }
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v30 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    /* JADX INFO: renamed from: b */
    public static p000.ie3 m7268b(java.lang.String r17) {
        /*
            Method dump skipped, instruction units count: 540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.se3.m7268b(java.lang.String):ie3");
    }
}
