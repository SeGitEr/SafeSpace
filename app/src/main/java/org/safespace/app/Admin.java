package org.safespace.app;
import android.app.admin.*; import android.content.*; import android.os.UserManager;
public class Admin extends DeviceAdminReceiver {
 @Override public void onProfileProvisioningComplete(Context c, Intent i) {
 DevicePolicyManager d=c.getSystemService(DevicePolicyManager.class); ComponentName a=new ComponentName(c,Admin.class);
 d.setPermissionPolicy(a,DevicePolicyManager.PERMISSION_POLICY_AUTO_DENY);
 d.addUserRestriction(a,UserManager.DISALLOW_CROSS_PROFILE_COPY_PASTE);
 d.setProfileEnabled(a);
 }
}