package p000;

import android.app.Notification;

/* JADX INFO: loaded from: classes.dex */
public final class js1 {

    /* JADX INFO: renamed from: a */
    public final String f6394a;

    /* JADX INFO: renamed from: b */
    public final int f6395b;

    /* JADX INFO: renamed from: c */
    public final Notification f6396c;

    public js1(String str, int i, Notification notification) {
        this.f6394a = str;
        this.f6395b = i;
        this.f6396c = notification;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotifyTask[packageName:");
        sb.append(this.f6394a);
        sb.append(", id:");
        return li2.m5070k(sb, this.f6395b, ", tag:null]");
    }
}
