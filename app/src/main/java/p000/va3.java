package p000;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class va3 extends AbstractC0333f1 implements wv2 {
    public static final Parcelable.Creator<va3> CREATOR = new m73(18);

    /* JADX INFO: renamed from: a */
    public pc3 f13239a;

    /* JADX INFO: renamed from: b */
    public h83 f13240b;

    /* JADX INFO: renamed from: c */
    public final String f13241c;

    /* JADX INFO: renamed from: d */
    public final String f13242d;

    /* JADX INFO: renamed from: e */
    public List f13243e;

    /* JADX INFO: renamed from: f */
    public List f13244f;

    /* JADX INFO: renamed from: m */
    public String f13245m;

    /* JADX INFO: renamed from: n */
    public Boolean f13246n;

    /* JADX INFO: renamed from: o */
    public hb3 f13247o;

    /* JADX INFO: renamed from: p */
    public boolean f13248p;

    /* JADX INFO: renamed from: q */
    public wh3 f13249q;

    /* JADX INFO: renamed from: r */
    public if3 f13250r;

    /* JADX INFO: renamed from: s */
    public List f13251s;

    public va3(pc3 pc3Var, h83 h83Var, String str, String str2, ArrayList arrayList, ArrayList arrayList2, String str3, Boolean bool, hb3 hb3Var, boolean z, wh3 wh3Var, if3 if3Var, ArrayList arrayList3) {
        this.f13239a = pc3Var;
        this.f13240b = h83Var;
        this.f13241c = str;
        this.f13242d = str2;
        this.f13243e = arrayList;
        this.f13244f = arrayList2;
        this.f13245m = str3;
        this.f13246n = bool;
        this.f13247o = hb3Var;
        this.f13248p = z;
        this.f13249q = wh3Var;
        this.f13250r = if3Var;
        this.f13251s = arrayList3;
    }

    @Override // p000.wv2
    /* JADX INFO: renamed from: b */
    public final String mo3643b() {
        return this.f13240b.f4864b;
    }

    /* JADX INFO: renamed from: c */
    public final Uri m7962c() {
        h83 h83Var = this.f13240b;
        String str = h83Var.f4866d;
        if (!TextUtils.isEmpty(str) && h83Var.f4867e == null) {
            h83Var.f4867e = Uri.parse(str);
        }
        return h83Var.f4867e;
    }

    /* JADX INFO: renamed from: d */
    public final String m7963d() {
        String str;
        Map map;
        pc3 pc3Var = this.f13239a;
        if (pc3Var == null || (str = pc3Var.f10274b) == null || (map = (Map) ff3.m3055a(str).f5862b.get("firebase")) == null) {
            return null;
        }
        return (String) map.get("tenant");
    }

    /* JADX INFO: renamed from: e */
    public final boolean m7964e() {
        String str;
        Boolean bool = this.f13246n;
        if (bool == null || bool.booleanValue()) {
            pc3 pc3Var = this.f13239a;
            if (pc3Var != null) {
                Map map = (Map) ff3.m3055a(pc3Var.f10274b).f5862b.get("firebase");
                str = map != null ? (String) map.get("sign_in_provider") : null;
            } else {
                str = "";
            }
            boolean z = false;
            if (this.f13243e.size() <= 1 && (str == null || !str.equals("custom"))) {
                z = true;
            }
            this.f13246n = Boolean.valueOf(z);
        }
        return this.f13246n.booleanValue();
    }

    /* JADX INFO: renamed from: f */
    public final synchronized void m7965f(List list) {
        try {
            do0.m2306i(list);
            this.f13243e = new ArrayList(list.size());
            this.f13244f = new ArrayList(list.size());
            for (int i = 0; i < list.size(); i++) {
                wv2 wv2Var = (wv2) list.get(i);
                if (wv2Var.mo3643b().equals("firebase")) {
                    this.f13240b = (h83) wv2Var;
                } else {
                    this.f13244f.add(wv2Var.mo3643b());
                }
                this.f13243e.add((h83) wv2Var);
            }
            if (this.f13240b == null) {
                this.f13240b = (h83) this.f13243e.get(0);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m7966g(ArrayList arrayList) {
        if3 if3Var;
        if (arrayList.isEmpty()) {
            if3Var = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                cp1 cp1Var = (cp1) obj;
                if (cp1Var instanceof hx1) {
                    arrayList2.add((hx1) cp1Var);
                } else if (cp1Var instanceof bs2) {
                    arrayList3.add((bs2) cp1Var);
                }
            }
            if3Var = new if3(arrayList2, arrayList3);
        }
        this.f13250r = if3Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2903H(parcel, 1, this.f13239a, i, false);
        f40.m2903H(parcel, 2, this.f13240b, i, false);
        f40.m2904I(parcel, 3, this.f13241c, false);
        f40.m2904I(parcel, 4, this.f13242d, false);
        f40.m2907M(parcel, 5, this.f13243e, false);
        f40.m2905K(parcel, 6, this.f13244f);
        f40.m2904I(parcel, 7, this.f13245m, false);
        boolean zM7964e = m7964e();
        f40.m2915V(parcel, 8, 4);
        parcel.writeInt(zM7964e ? 1 : 0);
        f40.m2903H(parcel, 9, this.f13247o, i, false);
        boolean z = this.f13248p;
        f40.m2915V(parcel, 10, 4);
        parcel.writeInt(z ? 1 : 0);
        f40.m2903H(parcel, 11, this.f13249q, i, false);
        f40.m2903H(parcel, 12, this.f13250r, i, false);
        f40.m2907M(parcel, 13, this.f13251s, false);
        f40.m2926d0(parcel, iM2916W);
    }

    public va3(hm0 hm0Var, ArrayList arrayList) {
        do0.m2306i(hm0Var);
        hm0Var.m3763b();
        this.f13241c = hm0Var.f5067b;
        this.f13242d = "com.google.firebase.auth.internal.DefaultFirebaseUser";
        this.f13245m = "2";
        m7965f(arrayList);
    }
}
