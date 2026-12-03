package org.safespace.app;
import android.app.admin.*;import android.content.*;import android.os.UserManager;
public class Admin extends DeviceAdminReceiver {
 static boolean apply(Context c){DevicePolicyManager d=c.getSystemService(DevicePolicyManager.class);ComponentName a=new ComponentName(c,Admin.class);if(!d.isProfileOwnerApp(c.getPackageName()))return false;try{d.setPermissionPolicy(a,DevicePolicyManager.PERMISSION_POLICY_AUTO_DENY);d.addUserRestriction(a,UserManager.DISALLOW_CROSS_PROFILE_COPY_PASTE);d.setCrossProfileContactsSearchDisabled(a,true);d.setCrossProfileCallerIdDisabled(a,true);return true;}catch(Exception e){android.util.Log.e("SafeVault","Policy failed",e);return false;}}
 @Override public void onProfileProvisioningComplete(Context c,Intent i){apply(c);DevicePolicyManager d=c.getSystemService(DevicePolicyManager.class);if(d.isProfileOwnerApp(c.getPackageName()))d.setProfileEnabled(new ComponentName(c,Admin.class));}
}