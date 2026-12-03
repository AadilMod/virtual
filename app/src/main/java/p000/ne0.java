package p000;

import android.text.Editable;

/* JADX INFO: loaded from: classes.dex */
public final class ne0 extends Editable.Factory {

    /* JADX INFO: renamed from: a */
    public static final Object f8405a = new Object();

    /* JADX INFO: renamed from: b */
    public static volatile ne0 f8406b;

    /* JADX INFO: renamed from: c */
    public static Class f8407c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = f8407c;
        return cls != null ? new ri2(cls, charSequence) : super.newEditable(charSequence);
    }
}
