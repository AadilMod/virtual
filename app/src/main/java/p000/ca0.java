package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ca0 {

    /* JADX INFO: renamed from: b */
    public static final ca0 f1626b = new ca0(0);

    /* JADX INFO: renamed from: c */
    public static final ca0 f1627c = new ca0(1);

    /* JADX INFO: renamed from: d */
    public static final ca0 f1628d = new ca0(2);

    /* JADX INFO: renamed from: e */
    public static final ca0 f1629e = new ca0(3);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1630a;

    public /* synthetic */ ca0(int i) {
        this.f1630a = i;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m1367a(int i) {
        v61 v61Var = null;
        switch (this.f1630a) {
            case 0:
                if (i == 0) {
                    v61Var = da0.UNKNOWN_DISMISS_TYPE;
                } else if (i == 1) {
                    v61Var = da0.AUTO;
                } else if (i == 2) {
                    v61Var = da0.CLICK;
                } else if (i == 3) {
                    v61Var = da0.SWIPE;
                }
                return v61Var != null;
            case 1:
                if (i == 0) {
                    v61Var = ih0.UNKNOWN_EVENT_TYPE;
                } else if (i == 1) {
                    v61Var = ih0.IMPRESSION_EVENT_TYPE;
                } else if (i == 2) {
                    v61Var = ih0.CLICK_EVENT_TYPE;
                }
                return v61Var != null;
            case 2:
                if (i == 0) {
                    v61Var = zj0.UNSPECIFIED_FETCH_ERROR;
                } else if (i == 1) {
                    v61Var = zj0.SERVER_ERROR;
                } else if (i == 2) {
                    v61Var = zj0.CLIENT_ERROR;
                } else if (i == 3) {
                    v61Var = zj0.NETWORK_ERROR;
                }
                return v61Var != null;
            default:
                if (i == 0) {
                    v61Var = f72.UNSPECIFIED_RENDER_ERROR;
                } else if (i == 1) {
                    v61Var = f72.IMAGE_FETCH_ERROR;
                } else if (i == 2) {
                    v61Var = f72.IMAGE_DISPLAY_ERROR;
                } else if (i == 3) {
                    v61Var = f72.IMAGE_UNSUPPORTED_FORMAT;
                }
                return v61Var != null;
        }
    }
}
