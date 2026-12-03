package p000;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class yk1 implements h20 {

    /* JADX INFO: renamed from: d */
    public static final String[] f15008d = {"_data"};

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15009a;

    /* JADX INFO: renamed from: b */
    public final Object f15010b;

    /* JADX INFO: renamed from: c */
    public Object f15011c;

    public /* synthetic */ yk1(int i, Object obj, Object obj2) {
        this.f15009a = i;
        this.f15010b = obj;
        this.f15011c = obj2;
    }

    @Override // p000.h20
    /* JADX INFO: renamed from: a */
    public final Class mo249a() {
        switch (this.f15009a) {
            case 0:
                return File.class;
            case 1:
                return ((InterfaceC0315ek) this.f15011c).mo2742a();
            default:
                return InputStream.class;
        }
    }

    @Override // p000.h20
    public final void cancel() {
        int i = this.f15009a;
    }

    @Override // p000.h20
    /* JADX INFO: renamed from: d */
    public final void mo250d() {
        switch (this.f15009a) {
            case 0:
            case 1:
                break;
            default:
                try {
                    ((ByteArrayInputStream) this.f15011c).close();
                } catch (IOException unused) {
                    return;
                }
                break;
        }
    }

    @Override // p000.h20
    /* JADX INFO: renamed from: e */
    public final void mo251e(oz1 oz1Var, g20 g20Var) {
        int i = this.f15009a;
        Object obj = this.f15010b;
        switch (i) {
            case 0:
                Cursor cursorQuery = ((Context) obj).getContentResolver().query((Uri) this.f15011c, f15008d, null, null, null);
                String string = null;
                if (cursorQuery != null) {
                    try {
                        string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                        cursorQuery.close();
                    } catch (Throwable th) {
                        cursorQuery.close();
                        throw th;
                    }
                    break;
                }
                if (!TextUtils.isEmpty(string)) {
                    g20Var.mo878f(new File(string));
                    return;
                }
                g20Var.mo877c(new FileNotFoundException("Failed to find file path for: " + ((Uri) this.f15011c)));
                return;
            case 1:
                g20Var.mo878f(((InterfaceC0315ek) this.f15011c).mo2743n((byte[]) obj));
                return;
            default:
                try {
                    ByteArrayInputStream byteArrayInputStreamM155e = ae0.m155e((String) obj);
                    this.f15011c = byteArrayInputStreamM155e;
                    g20Var.mo878f(byteArrayInputStreamM155e);
                    return;
                } catch (IllegalArgumentException e) {
                    g20Var.mo877c(e);
                    return;
                }
        }
    }

    @Override // p000.h20
    /* JADX INFO: renamed from: g */
    public final int mo252g() {
        switch (this.f15009a) {
        }
        return 1;
    }

    public yk1(String str, ae0 ae0Var) {
        this.f15009a = 2;
        this.f15010b = str;
    }

    /* JADX INFO: renamed from: b */
    private final void m8871b() {
    }

    /* JADX INFO: renamed from: c */
    private final void m8872c() {
    }

    /* JADX INFO: renamed from: f */
    private final void m8873f() {
    }

    /* JADX INFO: renamed from: h */
    private final void m8874h() {
    }

    /* JADX INFO: renamed from: i */
    private final void m8875i() {
    }
}
