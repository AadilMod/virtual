package p000;

import com.aadil.virtual.helper.NativeBridge;

/* JADX INFO: renamed from: h */
/* JADX INFO: loaded from: classes.dex */
public final class C0405h {

    /* JADX INFO: renamed from: a */
    public final String f4757a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0405h(int i) {
        this("androidx.credentials.TYPE_ABORT_ERROR");
        switch (i) {
            case 1:
                this("androidx.credentials.TYPE_CONSTRAINT_ERROR");
                break;
            case 2:
                this("androidx.credentials.TYPE_DATA_CLONE_ERROR");
                break;
            case 3:
                this("androidx.credentials.TYPE_DATA_ERROR");
                break;
            case 4:
                this("androidx.credentials.TYPE_ENCODING_ERROR");
                break;
            case 5:
                this("androidx.credentials.TYPE_HIERARCHY_REQUEST_ERROR");
                break;
            case 6:
                this("androidx.credentials.TYPE_IN_USE_ATTRIBUTE_ERROR");
                break;
            case 7:
                this("androidx.credentials.TYPE_INVALID_CHARACTER_ERROR");
                break;
            case 8:
                this("androidx.credentials.TYPE_INVALID_MODIFICATION_ERROR");
                break;
            case 9:
                this("androidx.credentials.TYPE_INVALID_NODE_TYPE_ERROR");
                break;
            case 10:
                this("androidx.credentials.TYPE_INVALID_STATE_ERROR");
                break;
            case 11:
                this("androidx.credentials.TYPE_NAMESPACE_ERROR");
                break;
            case 12:
                this("androidx.credentials.TYPE_NETWORK_ERROR");
                break;
            case 13:
                this("androidx.credentials.TYPE_NO_MODIFICATION_ALLOWED_ERROR");
                break;
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                this("androidx.credentials.TYPE_NOT_ALLOWED_ERROR");
                break;
            case 15:
                this("androidx.credentials.TYPE_NOT_FOUND_ERROR");
                break;
            case 16:
                this("androidx.credentials.TYPE_NOT_READABLE_ERROR");
                break;
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                this("androidx.credentials.TYPE_NOT_SUPPORTED_ERROR");
                break;
            case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                this("androidx.credentials.TYPE_OPERATION_ERROR");
                break;
            case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                this("androidx.credentials.TYPE_OPT_OUT_ERROR");
                break;
            case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                this("androidx.credentials.TYPE_QUOTA_EXCEEDED_ERROR");
                break;
            case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                this("androidx.credentials.TYPE_READ_ONLY_ERROR");
                break;
            case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                this("androidx.credentials.TYPE_SECURITY_ERROR");
                break;
            case 23:
                this("androidx.credentials.TYPE_SYNTAX_ERROR");
                break;
            case 24:
                this("androidx.credentials.TYPE_TIMEOUT_ERROR");
                break;
            case 25:
                this("androidx.credentials.TYPE_TRANSACTION_INACTIVE_ERROR");
                break;
            case 26:
                this("androidx.credentials.TYPE_UNKNOWN_ERROR");
                break;
            case 27:
                this("androidx.credentials.TYPE_VERSION_ERROR");
                break;
            case 28:
                this("androidx.credentials.TYPE_WRONG_DOCUMENT_ERROR");
                break;
            default:
                break;
        }
    }

    public C0405h(String str) {
        this.f4757a = str;
    }
}
