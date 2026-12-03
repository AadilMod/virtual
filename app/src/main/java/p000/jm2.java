package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class jm2 {

    /* JADX INFO: renamed from: b */
    public static final dg1 f6268b;

    /* JADX INFO: renamed from: c */
    public static final dg1 f6269c;

    /* JADX INFO: renamed from: d */
    public static final dg1 f6270d;

    /* JADX INFO: renamed from: e */
    public static final dg1 f6271e;

    /* JADX INFO: renamed from: a */
    public final sn1 f6272a;

    static {
        dg1 dg1Var;
        rn1 rn1VarM7062c = rn1.m7062c();
        f6268b = rn1VarM7062c.m7066f("grpc.subchannel.disconnections", "EXPERIMENTAL. Number of times the selected subchannel becomes disconnected", "{disconnection}", e20.m2511D("grpc.target"), e20.m2511D("grpc.lb.backend_service", "grpc.lb.locality", "grpc.disconnect_error"));
        f6269c = rn1VarM7062c.m7066f("grpc.subchannel.connection_attempts_succeeded", "EXPERIMENTAL. Number of successful connection attempts", "{attempt}", e20.m2511D("grpc.target"), e20.m2511D("grpc.lb.backend_service", "grpc.lb.locality"));
        f6270d = rn1VarM7062c.m7066f("grpc.subchannel.connection_attempts_failed", "EXPERIMENTAL. Number of failed connection attempts", "{attempt}", e20.m2511D("grpc.target"), e20.m2511D("grpc.lb.backend_service", "grpc.lb.locality"));
        ArrayList arrayListM2511D = e20.m2511D("grpc.target");
        ArrayList arrayListM2511D2 = e20.m2511D("grpc.security_level", "grpc.lb.backend_service", "grpc.lb.locality");
        wx0.m8383g("missing metric name", !AbstractC0694on.m6247o("grpc.subchannel.open_connections"));
        synchronized (rn1VarM7062c.f11607c) {
            if (((HashSet) rn1VarM7062c.f11605a).contains("grpc.subchannel.open_connections")) {
                throw new IllegalStateException("Metric with name grpc.subchannel.open_connections already exists");
            }
            int i = rn1VarM7062c.f11606b;
            int i2 = i + 1;
            dg1[] dg1VarArr = (dg1[]) rn1VarM7062c.f11608d;
            if (i2 == dg1VarArr.length) {
                rn1VarM7062c.f11608d = (dg1[]) Arrays.copyOf(dg1VarArr, dg1VarArr.length + 5);
            }
            dg1Var = new dg1(i, "grpc.subchannel.open_connections", arrayListM2511D, arrayListM2511D2);
            ((dg1[]) rn1VarM7062c.f11608d)[i] = dg1Var;
            ((HashSet) rn1VarM7062c.f11605a).add("grpc.subchannel.open_connections");
            rn1VarM7062c.f11606b++;
        }
        f6271e = dg1Var;
    }

    public jm2(sn1 sn1Var) {
        this.f6272a = sn1Var;
    }
}
