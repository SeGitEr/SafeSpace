package org.safespace.app;
import android.app.Activity; import android.app.admin.DevicePolicyManager; import android.content.Intent; import android.os.Bundle;
public class Provision extends Activity {
 @Override public void onCreate(Bundle b){super.onCreate(b); Intent result=new Intent(); String action=getIntent().getAction();
 if(DevicePolicyManager.ACTION_GET_PROVISIONING_MODE.equals(action)){result.putExtra(DevicePolicyManager.EXTRA_PROVISIONING_MODE,DevicePolicyManager.PROVISIONING_MODE_MANAGED_PROFILE);setResult(RESULT_OK,result);}
 else if(DevicePolicyManager.ACTION_ADMIN_POLICY_COMPLIANCE.equals(action)){setResult(Admin.apply(this)?RESULT_OK:RESULT_CANCELED);}
 else setResult(RESULT_CANCELED);finish();}
}