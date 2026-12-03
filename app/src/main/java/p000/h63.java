package p000;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* JADX INFO: loaded from: classes.dex */
public final class h63 extends BasePendingResult {

    /* JADX INFO: renamed from: k */
    public final Status f4855k;

    public h63(Status status) {
        super(null);
        this.f4855k = status;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    /* JADX INFO: renamed from: b */
    public final g92 mo1501b(Status status) {
        return this.f4855k;
    }
}
