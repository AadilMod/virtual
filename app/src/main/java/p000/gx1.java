package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class gx1 extends AbstractC0527kc implements Cloneable {
    public static final Parcelable.Creator<gx1> CREATOR = new m73(29);

    /* JADX INFO: renamed from: a */
    public final String f4721a;

    /* JADX INFO: renamed from: b */
    public final String f4722b;

    /* JADX INFO: renamed from: c */
    public final String f4723c;

    /* JADX INFO: renamed from: d */
    public boolean f4724d;

    /* JADX INFO: renamed from: e */
    public final String f4725e;

    public gx1(String str, String str2, String str3, String str4, boolean z) {
        boolean z2 = true;
        if ((TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) && (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4))) {
            z2 = false;
        }
        do0.m2301d("Cannot create PhoneAuthCredential without either sessionInfo + smsCode or temporary proof + phoneNumber.", z2);
        this.f4721a = str;
        this.f4722b = str2;
        this.f4723c = str3;
        this.f4724d = z;
        this.f4725e = str4;
    }

    @Override // p000.AbstractC0527kc
    /* JADX INFO: renamed from: c */
    public final String mo1267c() {
        return "phone";
    }

    public final Object clone() {
        boolean z = this.f4724d;
        return new gx1(this.f4721a, this.f4722b, this.f4723c, this.f4725e, z);
    }

    @Override // p000.AbstractC0527kc
    /* JADX INFO: renamed from: d */
    public final AbstractC0527kc mo1268d() {
        boolean z = this.f4724d;
        return new gx1(this.f4721a, this.f4722b, this.f4723c, this.f4725e, z);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2904I(parcel, 1, this.f4721a, false);
        f40.m2904I(parcel, 2, this.f4722b, false);
        f40.m2904I(parcel, 4, this.f4723c, false);
        boolean z = this.f4724d;
        f40.m2915V(parcel, 5, 4);
        parcel.writeInt(z ? 1 : 0);
        f40.m2904I(parcel, 6, this.f4725e, false);
        f40.m2926d0(parcel, iM2916W);
    }
}
