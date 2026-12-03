package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class jo3 extends vf3 {
    public static final Parcelable.Creator<jo3> CREATOR = new in3(2);

    /* JADX INFO: renamed from: m */
    public static final C0942va f6294m;

    /* JADX INFO: renamed from: a */
    public final int f6295a;

    /* JADX INFO: renamed from: b */
    public final List f6296b;

    /* JADX INFO: renamed from: c */
    public final List f6297c;

    /* JADX INFO: renamed from: d */
    public final List f6298d;

    /* JADX INFO: renamed from: e */
    public final List f6299e;

    /* JADX INFO: renamed from: f */
    public final List f6300f;

    static {
        C0942va c0942va = new C0942va(0);
        f6294m = c0942va;
        c0942va.put("registered", ij0.m4111c(2, "registered"));
        c0942va.put("in_progress", ij0.m4111c(3, "in_progress"));
        c0942va.put("success", ij0.m4111c(4, "success"));
        c0942va.put("failed", ij0.m4111c(5, "failed"));
        c0942va.put("escrowed", ij0.m4111c(6, "escrowed"));
    }

    public jo3(int i, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5) {
        this.f6295a = i;
        this.f6296b = arrayList;
        this.f6297c = arrayList2;
        this.f6298d = arrayList3;
        this.f6299e = arrayList4;
        this.f6300f = arrayList5;
    }

    @Override // p000.lj0
    /* JADX INFO: renamed from: a */
    public final Map mo3041a() {
        return f6294m;
    }

    @Override // p000.lj0
    /* JADX INFO: renamed from: b */
    public final Object mo3820b(ij0 ij0Var) {
        int i = ij0Var.f5615m;
        switch (i) {
            case 1:
                return Integer.valueOf(this.f6295a);
            case 2:
                return this.f6296b;
            case 3:
                return this.f6297c;
            case 4:
                return this.f6298d;
            case 5:
                return this.f6299e;
            case 6:
                return this.f6300f;
            default:
                C0933v1.m7860g(hl0.m3740e(i, "Unknown SafeParcelable id="));
                return null;
        }
    }

    @Override // p000.lj0
    /* JADX INFO: renamed from: d */
    public final boolean mo3821d(ij0 ij0Var) {
        return true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f6295a);
        f40.m2905K(parcel, 2, this.f6296b);
        f40.m2905K(parcel, 3, this.f6297c);
        f40.m2905K(parcel, 4, this.f6298d);
        f40.m2905K(parcel, 5, this.f6299e);
        f40.m2905K(parcel, 6, this.f6300f);
        f40.m2926d0(parcel, iM2916W);
    }
}
