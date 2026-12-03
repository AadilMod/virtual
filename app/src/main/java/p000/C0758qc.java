package p000;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: qc */
/* JADX INFO: loaded from: classes.dex */
public final class C0758qc extends AbstractC0333f1 {
    public static final Parcelable.Creator<C0758qc> CREATOR = new m73(1);

    /* JADX INFO: renamed from: a */
    public final String f10838a;

    /* JADX INFO: renamed from: b */
    public final String f10839b;

    /* JADX INFO: renamed from: c */
    public final String f10840c;

    /* JADX INFO: renamed from: d */
    public final List f10841d;

    /* JADX INFO: renamed from: e */
    public final GoogleSignInAccount f10842e;

    /* JADX INFO: renamed from: f */
    public final PendingIntent f10843f;

    public C0758qc(String str, String str2, String str3, ArrayList arrayList, GoogleSignInAccount googleSignInAccount, PendingIntent pendingIntent) {
        this.f10838a = str;
        this.f10839b = str2;
        this.f10840c = str3;
        do0.m2306i(arrayList);
        this.f10841d = arrayList;
        this.f10843f = pendingIntent;
        this.f10842e = googleSignInAccount;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0758qc)) {
            return false;
        }
        C0758qc c0758qc = (C0758qc) obj;
        return gf2.m3360n(this.f10838a, c0758qc.f10838a) && gf2.m3360n(this.f10839b, c0758qc.f10839b) && gf2.m3360n(this.f10840c, c0758qc.f10840c) && gf2.m3360n(this.f10841d, c0758qc.f10841d) && gf2.m3360n(this.f10843f, c0758qc.f10843f) && gf2.m3360n(this.f10842e, c0758qc.f10842e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10838a, this.f10839b, this.f10840c, this.f10841d, this.f10843f, this.f10842e});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2904I(parcel, 1, this.f10838a, false);
        f40.m2904I(parcel, 2, this.f10839b, false);
        f40.m2904I(parcel, 3, this.f10840c, false);
        f40.m2905K(parcel, 4, this.f10841d);
        f40.m2903H(parcel, 5, this.f10842e, i, false);
        f40.m2903H(parcel, 6, this.f10843f, i, false);
        f40.m2926d0(parcel, iM2916W);
    }
}
