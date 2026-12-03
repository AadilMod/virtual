package p000;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: loaded from: classes.dex */
public final class v51 implements w51 {

    /* JADX INFO: renamed from: a */
    public final InputContentInfo f13166a;

    public v51(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f13166a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // p000.w51
    /* JADX INFO: renamed from: c */
    public final ClipDescription mo7198c() {
        return this.f13166a.getDescription();
    }

    @Override // p000.w51
    /* JADX INFO: renamed from: d */
    public final Object mo7199d() {
        return this.f13166a;
    }

    @Override // p000.w51
    /* JADX INFO: renamed from: e */
    public final Uri mo7200e() {
        return this.f13166a.getContentUri();
    }

    @Override // p000.w51
    /* JADX INFO: renamed from: i */
    public final void mo7201i() {
        this.f13166a.requestPermission();
    }

    @Override // p000.w51
    /* JADX INFO: renamed from: j */
    public final Uri mo7202j() {
        return this.f13166a.getLinkUri();
    }

    public v51(Object obj) {
        this.f13166a = (InputContentInfo) obj;
    }
}
