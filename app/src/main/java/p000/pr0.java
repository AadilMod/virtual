package p000;

import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class pr0 {

    /* JADX INFO: renamed from: a */
    public final Uri f10452a;

    /* JADX INFO: renamed from: b */
    public final int f10453b;

    /* JADX INFO: renamed from: c */
    public final int f10454c;

    /* JADX INFO: renamed from: d */
    public final boolean f10455d;

    /* JADX INFO: renamed from: e */
    public final String f10456e;

    /* JADX INFO: renamed from: f */
    public final int f10457f;

    public pr0(String str, String str2) {
        this.f10452a = new Uri.Builder().scheme("systemfont").authority(str).build();
        this.f10453b = 0;
        this.f10454c = 400;
        this.f10455d = false;
        this.f10456e = str2;
        this.f10457f = 0;
    }

    public pr0(Uri uri, int i, int i2, boolean z, String str, int i3) {
        uri.getClass();
        this.f10452a = uri;
        this.f10453b = i;
        this.f10454c = i2;
        this.f10455d = z;
        this.f10456e = str;
        this.f10457f = i3;
    }
}
