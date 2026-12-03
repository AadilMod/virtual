package p000;

import android.content.ClipData;
import android.graphics.fonts.Font;
import android.view.ContentInfo;

/* JADX INFO: renamed from: w8 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0977w8 {
    /* JADX INFO: renamed from: h */
    public static /* synthetic */ Font.Builder m8177h(Font font) {
        return new Font.Builder(font);
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ ContentInfo.Builder m8181l(ClipData clipData, int i) {
        return new ContentInfo.Builder(clipData, i);
    }

    /* JADX INFO: renamed from: n */
    public static /* bridge */ /* synthetic */ ContentInfo m8183n(Object obj) {
        return (ContentInfo) obj;
    }
}
