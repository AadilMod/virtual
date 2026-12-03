package p000;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class cf1 implements h20 {

    /* JADX INFO: renamed from: a */
    public final boolean f1679a;

    /* JADX INFO: renamed from: b */
    public final Uri f1680b;

    /* JADX INFO: renamed from: c */
    public final ContentResolver f1681c;

    /* JADX INFO: renamed from: d */
    public Object f1682d;

    public cf1(ContentResolver contentResolver, Uri uri, boolean z) {
        this.f1681c = contentResolver;
        this.f1680b = uri;
        this.f1679a = z;
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo1384b(Object obj);

    /* JADX INFO: renamed from: c */
    public abstract Object mo1385c(ContentResolver contentResolver, Uri uri);

    @Override // p000.h20
    /* JADX INFO: renamed from: d */
    public final void mo250d() {
        Object obj = this.f1682d;
        if (obj != null) {
            try {
                mo1384b(obj);
            } catch (IOException unused) {
            }
        }
    }

    @Override // p000.h20
    /* JADX INFO: renamed from: e */
    public final void mo251e(oz1 oz1Var, g20 g20Var) {
        try {
            Object objMo1385c = mo1385c(this.f1681c, this.f1680b);
            this.f1682d = objMo1385c;
            g20Var.mo878f(objMo1385c);
        } catch (FileNotFoundException e) {
            Log.isLoggable("LocalUriFetcher", 3);
            g20Var.mo877c(e);
        }
    }

    @Override // p000.h20
    /* JADX INFO: renamed from: g */
    public final int mo252g() {
        return 1;
    }

    @Override // p000.h20
    public final void cancel() {
    }
}
