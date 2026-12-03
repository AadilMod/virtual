package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: renamed from: vh */
/* JADX INFO: loaded from: classes.dex */
public final class C0949vh extends AbstractC0333f1 {
    public static final Parcelable.Creator<C0949vh> CREATOR = new m73(2);

    /* JADX INFO: renamed from: a */
    public final C0912uh f13370a;

    /* JADX INFO: renamed from: b */
    public final C0800rh f13371b;

    /* JADX INFO: renamed from: c */
    public final String f13372c;

    /* JADX INFO: renamed from: d */
    public final boolean f13373d;

    /* JADX INFO: renamed from: e */
    public final int f13374e;

    /* JADX INFO: renamed from: f */
    public final C0875th f13375f;

    /* JADX INFO: renamed from: m */
    public final C0837sh f13376m;

    /* JADX INFO: renamed from: n */
    public final boolean f13377n;

    public C0949vh(C0912uh c0912uh, C0800rh c0800rh, String str, boolean z, int i, C0875th c0875th, C0837sh c0837sh, boolean z2) {
        do0.m2306i(c0912uh);
        this.f13370a = c0912uh;
        do0.m2306i(c0800rh);
        this.f13371b = c0800rh;
        this.f13372c = str;
        this.f13373d = z;
        this.f13374e = i;
        this.f13375f = c0875th == null ? new C0875th(false, null, null) : c0875th;
        this.f13376m = c0837sh == null ? new C0837sh(null, false) : c0837sh;
        this.f13377n = z2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0949vh)) {
            return false;
        }
        C0949vh c0949vh = (C0949vh) obj;
        return gf2.m3360n(this.f13370a, c0949vh.f13370a) && gf2.m3360n(this.f13371b, c0949vh.f13371b) && gf2.m3360n(this.f13375f, c0949vh.f13375f) && gf2.m3360n(this.f13376m, c0949vh.f13376m) && gf2.m3360n(this.f13372c, c0949vh.f13372c) && this.f13373d == c0949vh.f13373d && this.f13374e == c0949vh.f13374e && this.f13377n == c0949vh.f13377n;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f13370a, this.f13371b, this.f13375f, this.f13376m, this.f13372c, Boolean.valueOf(this.f13373d), Integer.valueOf(this.f13374e), Boolean.valueOf(this.f13377n)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2903H(parcel, 1, this.f13370a, i, false);
        f40.m2903H(parcel, 2, this.f13371b, i, false);
        f40.m2904I(parcel, 3, this.f13372c, false);
        f40.m2915V(parcel, 4, 4);
        parcel.writeInt(this.f13373d ? 1 : 0);
        f40.m2915V(parcel, 5, 4);
        parcel.writeInt(this.f13374e);
        f40.m2903H(parcel, 6, this.f13375f, i, false);
        f40.m2903H(parcel, 7, this.f13376m, i, false);
        f40.m2915V(parcel, 8, 4);
        parcel.writeInt(this.f13377n ? 1 : 0);
        f40.m2926d0(parcel, iM2916W);
    }
}
