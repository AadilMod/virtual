package com.aadil.virtual.data.model;

import p000.li2;
import p000.mb1;
import p000.q40;

/* JADX INFO: loaded from: classes.dex */
public final class UserData {
    private String email;
    private String name;

    /* JADX INFO: renamed from: pp */
    private String f1804pp;
    private String uid;

    public /* synthetic */ UserData(String str, String str2, String str3, String str4, int i, q40 q40Var) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4);
    }

    public static /* synthetic */ UserData copy$default(UserData userData, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = userData.uid;
        }
        if ((i & 2) != 0) {
            str2 = userData.name;
        }
        if ((i & 4) != 0) {
            str3 = userData.email;
        }
        if ((i & 8) != 0) {
            str4 = userData.f1804pp;
        }
        return userData.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.uid;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.email;
    }

    public final String component4() {
        return this.f1804pp;
    }

    public final UserData copy(String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        return new UserData(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserData)) {
            return false;
        }
        UserData userData = (UserData) obj;
        return mb1.m5298b(this.uid, userData.uid) && mb1.m5298b(this.name, userData.name) && mb1.m5298b(this.email, userData.email) && mb1.m5298b(this.f1804pp, userData.f1804pp);
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPp() {
        return this.f1804pp;
    }

    public final String getUid() {
        return this.uid;
    }

    public int hashCode() {
        return this.f1804pp.hashCode() + li2.m5063d(li2.m5063d(this.uid.hashCode() * 31, 31, this.name), 31, this.email);
    }

    public final void setEmail(String str) {
        str.getClass();
        this.email = str;
    }

    public final void setName(String str) {
        str.getClass();
        this.name = str;
    }

    public final void setPp(String str) {
        str.getClass();
        this.f1804pp = str;
    }

    public final void setUid(String str) {
        str.getClass();
        this.uid = str;
    }

    public String toString() {
        String str = this.uid;
        String str2 = this.name;
        String str3 = this.email;
        String str4 = this.f1804pp;
        StringBuilder sbM5074o = li2.m5074o("UserData(uid=", str, ", name=", str2, ", email=");
        sbM5074o.append(str3);
        sbM5074o.append(", pp=");
        sbM5074o.append(str4);
        sbM5074o.append(")");
        return sbM5074o.toString();
    }

    public UserData(String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.uid = str;
        this.name = str2;
        this.email = str3;
        this.f1804pp = str4;
    }

    public UserData() {
        this(null, null, null, null, 15, null);
    }
}
