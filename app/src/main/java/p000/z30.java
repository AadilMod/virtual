package p000;

import com.aadil.virtual.helper.NativeBridge;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class z30 {

    /* JADX INFO: renamed from: d */
    public static final HashSet f15232d = new HashSet(Arrays.asList("date", "x-google-backends", "x-google-netmon-label", "x-google-service", "x-google-gfe-request-trace"));

    /* JADX INFO: renamed from: a */
    public final x30 f15233a;

    /* JADX INFO: renamed from: b */
    public final C0980wb f15234b;

    /* JADX INFO: renamed from: c */
    public final ao0 f15235c;

    public z30(C0980wb c0980wb, x30 x30Var, ao0 ao0Var) {
        this.f15234b = c0980wb;
        this.f15233a = x30Var;
        this.f15235c = ao0Var;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m9053a(ak2 ak2Var) {
        um0 um0Var = (um0) um0.f12884q.get(ak2Var.f312a.f15587a, um0.UNKNOWN);
        switch (um0Var.ordinal()) {
            case 0:
                pt1.m6581o("Treated status OK as error");
                return false;
            case 1:
            case 2:
            case 4:
            case 8:
            case 13:
            case NativeBridge.STR_DF_PROJECT /* 14 */:
            case 16:
                return false;
            case 3:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
            case 12:
            case 15:
                return true;
            default:
                p41.m6413m(um0Var, "Unknown gRPC status code: ");
                return false;
        }
    }
}
